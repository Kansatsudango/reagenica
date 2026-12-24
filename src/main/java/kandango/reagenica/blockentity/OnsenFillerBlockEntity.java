package kandango.reagenica.blockentity;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;

import kandango.reagenica.registries.ReagenicaBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.ResourceHandlerUtil;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;
import net.neoforged.neoforge.transfer.resource.ResourceStack;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public class OnsenFillerBlockEntity extends BlockEntity implements ITickable{
  private final FluidStacksResourceHandler fluidHandler = new FluidStacksResourceHandler(1, 1200){
    @Override
    protected void onContentsChanged(int index, FluidStack previousContents) {
      onTankChange();
    }
  };
  public FluidStacksResourceHandler getTank(){return fluidHandler;}

  public OnsenFillerBlockEntity(BlockPos worldPosition, BlockState blockState) {
    super(ReagenicaBlockEntities.ONSEN_FILLER.get(), worldPosition, blockState);
  }

  @Override
  public void setChanged(){
    super.setChanged();
  }
  private void onTankChange(){
    this.setChanged();
    if (level != null && !level.isClientSide()) {
      level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
    }
  }

  @Override
  protected void loadAdditional(ValueInput input) {
    super.loadAdditional(input);
    fluidHandler.deserialize(input.childOrEmpty("fluids"));
  }

  @Override
  protected void saveAdditional(ValueOutput output) {
    super.saveAdditional(output);
    fluidHandler.serialize(output.child("fluids"));
  }

  @Override
  public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
    return saveWithoutMetadata(registries);
  }

  @Override
  public Packet<ClientGamePacketListener> getUpdatePacket() {
    return ClientboundBlockEntityDataPacket.create(this);
  }

  public FluidStack getFluidToRender(){
    return FluidUtil.getStack(fluidHandler, 0);
  }

  public void serverTick(ServerLevel level, BlockPos pos, BlockState state) {
    int capacity = this.fluidHandler.getCapacityAsInt(0, this.fluidHandler.getResource(0));
    int amount = this.fluidHandler.getAmountAsInt(0);
    int tankCapacityRemain = capacity - amount;
    boolean transferSuccess = false;
    if(tankCapacityRemain > 0){
      ResourceHandler<FluidResource> belowHandler = level.getCapability(Capabilities.Fluid.BLOCK, pos.below(), Direction.UP);
      if(belowHandler != null){
        try (Transaction tx = Transaction.openRoot()) {
          FluidResource current = this.fluidHandler.getResource(0);
          ResourceStack<FluidResource> moved =
                    ResourceHandlerUtil.moveFirst(belowHandler, this.fluidHandler,
                      fluid -> current.isEmpty() || current.equals(fluid), 100, tx);
          if (moved != null) {
            tx.commit();
            transferSuccess = true;
          }
        }
      }
    }
    if(isEnoughToFill(transferSuccess)){
      Fluid fluid = this.fluidHandler.getResource(0).getFluid();
      getBlockState().getOptionalValue(HorizontalDirectionalBlock.FACING).ifPresent(facing -> {
        fillWater(level, facing, fluid);
      });
    }
  }
  private boolean isEnoughToFill(boolean transferSucceed){
    int amount = this.fluidHandler.getAmountAsInt(0);
    // leaves 1mB to prevent blinking
    if(amount >= 1001) return true;
    if(!transferSucceed){
      // if transfer was stopping, drain all
      if(amount>=1000) return true;
    }
    return false;
  }
  private void fillWater(ServerLevel lv, Direction facing, Fluid fluid){
    final int MAX_BELOW = 16;
    if(facing==null)return;
    BlockPos startPos = worldPosition.relative(facing);
    BlockPos originPos = null;
    for(int i=1;i<MAX_BELOW;i++){
      BlockPos targetPos = startPos.below(i);
      if(isWall(lv.getBlockState(targetPos), fluid)){
        if(i>=2){
          originPos = targetPos.above();
          findLowestFillingPos(lv, originPos, fluid).ifPresent(pos -> placeSource(lv, pos, fluid));
        }
        break;
      }
    }
  }
  private void placeSource(ServerLevel lv, BlockPos pos, Fluid fluid){
    ResourceHandlerUtil.extractFirst(this.fluidHandler, f -> true, 1000, null);
    BlockState state = fluid.defaultFluidState().createLegacyBlock();
    lv.setBlock(pos, state, Block.UPDATE_ALL);
  }
  private boolean isWall(BlockState state, Fluid fillingFluid){
    FluidState fs = state.getFluidState();
    boolean is_same_fluid = (fs.getType().isSame(fillingFluid));
    boolean is_solid = isSolidBlock(state, fillingFluid);
    return !(is_same_fluid || !is_solid);
  }
  private Optional<BlockPos> findLowestFillingPos(ServerLevel lv, BlockPos origin, Fluid fluid){
    final int MAX_FLUID_VISIT = 1000;
    int watchdog = 0;
    int lowest_Y = 10000;
    Queue<BlockPos> queue = new ArrayDeque<>();
    Set<BlockPos> visited = new HashSet<>();
    BlockPos fillCandidatePos = null;
    queue.add(origin);
    visited.add(origin);
    while (!queue.isEmpty() && watchdog < MAX_FLUID_VISIT) {
      watchdog++;
      BlockPos pos = queue.poll();
      if(pos.getY() < lowest_Y){
        if(shouldFill(lv, pos, fluid)){
          lowest_Y = pos.getY();
          fillCandidatePos=pos;
        }
      }
      for(Direction dir : Direction.values()){
        BlockPos next = pos.relative(dir);
        if(visited.contains(next))continue;
        if(!lv.isLoaded(next))continue;
        if((next.getY() < worldPosition.getY()) && (isSameFluid(lv, next, fluid) 
            || (isSameFluid(lv, pos, fluid) && lv.getBlockState(next).isAir()))){
          queue.add(next);
          visited.add(next);
        }
      }
    }
    return Optional.ofNullable(fillCandidatePos);
  }
  private boolean shouldFill(ServerLevel lv, BlockPos pos, Fluid fillingFluid){
    BlockState state = lv.getBlockState(pos);
    FluidState fs = state.getFluidState();
    boolean is_air = state.isAir();
    boolean is_source = fs.isSourceOfType(fillingFluid);
    boolean is_same_fluid = isSameFluid(state, fillingFluid);
    boolean is_closed = isClosed(lv, pos, fillingFluid);
    return is_closed && (is_air || (!is_source && is_same_fluid));
  }
  private boolean isSameFluid(ServerLevel lv, BlockPos pos, Fluid fluid){
    return isSameFluid(lv.getBlockState(pos), fluid);
  }
  private boolean isSameFluid(BlockState state, Fluid fluid){
    FluidState fs = state.getFluidState();
    boolean answer = fs.getFluidType() == fluid.getFluidType();
    return answer;
  }
  private boolean isClosed(ServerLevel lv, BlockPos origin, Fluid fluid){
    final int MAX_SIZE = 201;
    int count = 0;
    Queue<BlockPos> queue = new ArrayDeque<>();
    Set<BlockPos> visited = new HashSet<>();
    queue.add(origin);
    visited.add(origin);
    while (!queue.isEmpty() && count < MAX_SIZE) {
      count++;
      BlockPos pos = queue.poll();
      for(Direction dir : Direction.Plane.HORIZONTAL){
        BlockPos next = pos.relative(dir);
        if(visited.contains(next))continue;
        if(!lv.isLoaded(next))continue;
        BlockState nextState = lv.getBlockState(next);
        if(isSameFluid(lv, next, fluid) || !isSolidBlock(nextState, fluid)){
          queue.add(next);
          visited.add(next);
        }
      }
    }
    return count < MAX_SIZE;
  }
  private boolean isSolidBlock(BlockState state, Fluid fluid){
    if(state.isAir())return false;
    if(state.canBeReplaced(fluid))return false;
    return true;
  }
}
