package kandango.reagenica.block;

import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;

import javax.annotation.Nonnull;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class FacedBlockWithBlockEntity<T extends BlockEntity> extends BlockWithBlockEntity<T>{
  private final Optional<Map<Direction,VoxelShape>> directionalShape;
  private final Optional<VoxelShape> singleShape;
  public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
  public static final BooleanProperty LIT = BlockStateProperties.LIT;

  public FacedBlockWithBlockEntity(Properties properties, Map<Direction,VoxelShape> shape, BiFunction<? super BlockPos, ? super BlockState, ? extends T> blockEntity) {
    super(properties, blockEntity);
    this.registerDefaultState(this.defaultBlockState().setValue(FACING, Direction.NORTH).setValue(LIT, false));
    this.directionalShape = Optional.of(shape);
    this.singleShape = Optional.empty();
  }
  public FacedBlockWithBlockEntity(Properties properties, VoxelShape shape, BiFunction<? super BlockPos, ? super BlockState, ? extends T> blockEntity) {
    super(properties, blockEntity);
    this.registerDefaultState(this.defaultBlockState().setValue(FACING, Direction.NORTH).setValue(LIT, false));
    this.directionalShape = Optional.empty();
    this.singleShape = Optional.of(shape);
  }

  public void setLit(BlockState state, boolean lit){
    state.getOptionalValue(LIT).filter(current -> current != lit).ifPresent(_ -> {
      state.setValue(LIT, lit);
    });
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
  public VoxelShape getShape(@Nonnull BlockState state, @Nonnull BlockGetter getter, @Nonnull BlockPos pos, @Nonnull CollisionContext context) {
    return directionalShape.map(s -> s.get(state.getValue(FACING))).or(() -> singleShape).orElse(Shapes.block());
  }
  @Override
  public BlockState rotate(@Nonnull BlockState state, @Nonnull Rotation rotation) {
    return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
  }

  @SuppressWarnings("deprecation")
  @Override
  public BlockState mirror(@Nonnull BlockState state, @Nonnull Mirror mirror) {
    return state.rotate(mirror.getRotation(state.getValue(FACING)));
  }
}
