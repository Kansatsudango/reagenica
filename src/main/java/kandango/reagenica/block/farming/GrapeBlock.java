package kandango.reagenica.block.farming;

import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaItems;
import kandango.reagenica.util.ShapeStream;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class GrapeBlock extends Block{
  public static final IntegerProperty AGE = BlockStateProperties.AGE_3;
  private static final VoxelShape SHAPE_SMALL = ShapeStream.create(5, 8, 5, 11, 16, 11).build();
  private static final VoxelShape SHAPE_LARGE = ShapeStream.create(3, 3, 3, 13, 16, 13).build();

  public GrapeBlock(Properties properties) {
    super(properties);
  }
  
  @Override
  public boolean propagatesSkylightDown(BlockState state) {
    return true;
  }
  @Override
  public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
    BlockPos above = pos.above();
    BlockState abovestate = level.getBlockState(above);
    return abovestate.is(ReagenicaBlocks.GRAPE_PARGOLA.block());
  }
  @Override
  public VoxelShape getShape(BlockState state, BlockGetter getter, BlockPos pos, CollisionContext context) {
    Vec3 vec3 = state.getOffset(pos);
    return state.getOptionalValue(AGE).map(age -> age==3).orElse(false) ? SHAPE_LARGE.move(vec3.x, vec3.y, vec3.z) : SHAPE_SMALL.move(vec3.x, vec3.y, vec3.z);
  }
  @Override
  public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData, Player player) {
    return ReagenicaItems.GRAPE.item().toStack();
  }
  @Override
  public BlockState getStateForPlacement(BlockPlaceContext context) {
    return this.defaultBlockState().setValue(AGE, 0);
  }
  @Override
  protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
    builder.add(AGE);
  }

  @Override
  public void randomTick(BlockState state, ServerLevel slv, BlockPos pos, RandomSource rand) {
    if(!slv.isAreaLoaded(pos, 1))return;
    if (slv.getRawBrightness(pos, 0) >= 9) {
      int i = this.getAge(state);
      if (i < this.getMaxAge()) {
        if (rand.nextInt(16) == 0) {
          slv.setBlock(pos, this.getStateForAge(i + 1), 2);
        }
      }
    }
  }
  public int getAge(BlockState state){
    return state.getOptionalValue(AGE).orElse(0);
  }
  public int getMaxAge(){
    return 3;
  }
  public BlockState getStateForAge(int age) {
    return this.defaultBlockState().setValue(AGE, age);
  }
}

