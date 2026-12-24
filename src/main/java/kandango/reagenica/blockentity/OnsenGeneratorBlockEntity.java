package kandango.reagenica.blockentity;

import java.util.List;
import org.jspecify.annotations.Nullable;

import kandango.reagenica.blockentity.handler.ItemHandlerProvider;
import kandango.reagenica.blockentity.handler.ReagenicaItemHandler;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.menu.OnsenGeneratorMenu;
import kandango.reagenica.registries.ReagenicaBlockEntities;
import kandango.reagenica.world.OnsenTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.SlotProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public class OnsenGeneratorBlockEntity extends BlockEntity implements MenuProvider, ItemHandlerProvider, SlotProvider, ITickable{
  public static final int slotCount = 2;
  public static final List<SlotPriorityRule> rules = List.of(
  );
  public static final List<Integer> outputs = List.of();
  public static boolean isValidItem(int slot, ItemResource resource){
    return true;
  }
  private final ItemStacksResourceHandler itemHandler = new ReagenicaItemHandler(slotCount, this::setChanged, OnsenGeneratorBlockEntity::isValidItem, rules, outputs);
  public ItemStacksResourceHandler getHandler(){return itemHandler;}
  public static ItemStacksResourceHandler getFakeHandler(){
    return new ReagenicaItemHandler(slotCount, ReagenicaItemHandler.NOP, OnsenGeneratorBlockEntity::isValidItem, rules, outputs);
  }
  private final FluidStacksResourceHandler fluidHandler = new FluidStacksResourceHandler(1, 8000){
    @Override
    protected void onContentsChanged(int index, FluidStack previousContents) {
      onTankChange();
    }
  };
  public FluidStacksResourceHandler getTank(){return fluidHandler;}
  public static FluidStacksResourceHandler getFakeTank(){
    return new FluidStacksResourceHandler(1, 8000);
  }
  private int turbo = 0;

  public OnsenGeneratorBlockEntity(BlockPos worldPosition, BlockState blockState) {
    super(ReagenicaBlockEntities.ONSEN_GENERATOR.get(), worldPosition, blockState);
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
    itemHandler.deserialize(input.childOrEmpty("items"));
    fluidHandler.deserialize(input.childOrEmpty("fluids"));
    this.turbo = input.getIntOr("Turbo", 0);
  }

  @Override
  protected void saveAdditional(ValueOutput output) {
    super.saveAdditional(output);
    itemHandler.serialize(output.child("items"));
    fluidHandler.serialize(output.child("fluids"));
    output.putInt("Turbo", this.turbo);
  }

  @Override
  public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
    return saveWithoutMetadata(registries);
  }

  @Override
  public Packet<ClientGamePacketListener> getUpdatePacket() {
    return ClientboundBlockEntityDataPacket.create(this);
  }

  public ResourceHandler<ItemResource> getItemHandler() {
    return itemHandler;
  }

  @Override
  public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inv, Player player) {
    return new OnsenGeneratorMenu(containerId, inv, this);
  }

  @Override
  public Component getDisplayName() {
    return Component.translatable("gui.reagenica.onsen_generator");
  }

  public void serverTick(ServerLevel level, BlockPos pos, BlockState state) {
    final OnsenTypes type = OnsenTypes.getOnsenTypeAt(level, pos);
    try (Transaction root = Transaction.openRoot()) {
      int amount = turbo>0?100:2;
      this.fluidHandler.insert(FluidResource.of(type.getFluid()), amount, root);
      root.commit();
    }
    if(turbo>0)turbo--;
  }
  @Override
  public @Nullable SlotAccess getSlot(int slot) {
    if(slot < 0 || slot >= itemHandler.size())return null;
    else return SlotAccess.of(
          () -> ItemUtil.getStack(itemHandler, slot),
          stack -> itemHandler.set(slot, ItemResource.of(stack), stack.count())
        );
  }
}
