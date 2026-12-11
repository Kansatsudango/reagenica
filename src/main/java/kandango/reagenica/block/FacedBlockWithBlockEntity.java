package kandango.reagenica.block;

import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;

import javax.annotation.Nonnull;

import org.jspecify.annotations.Nullable;

import kandango.reagenica.blockentity.ITickable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class FacedBlockWithBlockEntity<T extends BlockEntity> extends Block implements EntityBlock{
  private final BiFunction<? super BlockPos, ? super BlockState, ? extends T> beSupplier;
  private final Optional<Map<Direction,VoxelShape>> directionalShape;
  private final Optional<VoxelShape> singleShape;
  public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
  public static final BooleanProperty LIT = BlockStateProperties.LIT;

  public FacedBlockWithBlockEntity(Properties properties, Map<Direction,VoxelShape> shape, BiFunction<? super BlockPos, ? super BlockState, ? extends T> blockEntity) {
    super(properties);
    this.beSupplier = blockEntity;
    this.registerDefaultState(this.defaultBlockState().setValue(FACING, Direction.NORTH).setValue(LIT, false));
    this.directionalShape = Optional.of(shape);
    this.singleShape = Optional.empty();
  }
  public FacedBlockWithBlockEntity(Properties properties, VoxelShape shape, BiFunction<? super BlockPos, ? super BlockState, ? extends T> blockEntity) {
    super(properties);
    this.beSupplier = blockEntity;
    this.registerDefaultState(this.defaultBlockState().setValue(FACING, Direction.NORTH).setValue(LIT, false));
    this.directionalShape = Optional.empty();
    this.singleShape = Optional.of(shape);
  }

  @Override 
  protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
    if (!level.isClientSide()) {
      var blockEntity = level.getBlockEntity(pos);
      if (blockEntity instanceof MenuProvider provider && player instanceof ServerPlayer sp) {
        sp.openMenu(provider, pos);
      }
    }
    return InteractionResult.SUCCESS;
  }
  @Override
  public @Nullable T newBlockEntity(BlockPos pos, BlockState state) {
    return beSupplier.apply(pos, state);
  }
  @Override
  public BlockState getStateForPlacement(BlockPlaceContext context) {
    return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(LIT, false);
  }

  @Override
  protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
    builder.add(FACING);
    builder.add(LIT);
  }
  @Override
  public boolean propagatesSkylightDown(BlockState state) {
    return true;
  }
  @Override
  public <U extends BlockEntity> BlockEntityTicker<U> getTicker(Level level, BlockState blockState, BlockEntityType<U> type) {
    return (Level lv, BlockPos pos, BlockState state, U be) -> {
      if(lv instanceof ServerLevel slv && be instanceof ITickable tickable){
        tickable.serverTick(slv, pos, blockState);
      }
    };
  }
  
  @Override
  public VoxelShape getShape(@Nonnull BlockState state, @Nonnull BlockGetter getter, @Nonnull BlockPos pos, @Nonnull CollisionContext context) {
    return directionalShape.map(s -> s.get(state.getValue(FACING))).or(() -> singleShape).orElse(Shapes.block());
  }
}
