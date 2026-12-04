package kandango.reagenica.block.farming;

import kandango.reagenica.registries.ReagenicaBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class GrapeStemBlock extends Block{
  private static final VoxelShape SHAPE = Block.box(5,0,5,11,16,11);
  public static final BooleanProperty LEAVES = BooleanProperty.create("leaves");
  public GrapeStemBlock(Properties props) {
    super(props);
    this.registerDefaultState(this.defaultBlockState().setValue(LEAVES, false));
  }
  
  @Override
  protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> state){
    super.createBlockStateDefinition(state);
    state.add(LEAVES);
  }
  @Override
  public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
    BlockPos below = pos.below();
    BlockState belowState = level.getBlockState(below);
    return belowState.is(this) || belowState.is(BlockTags.SUPPORTS_BAMBOO);
  }
  
  public BlockState getBlockStateForLeaves(boolean leaves){
    return this.defaultBlockState().setValue(LEAVES, leaves);
  }

  @Override
  public BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction directionToNeighbour, BlockPos neighbourPos, BlockState neighbourState, RandomSource random) {
    if (!state.canSurvive(level, pos)) {
      return Blocks.AIR.defaultBlockState();
    }
    return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
  }

  @Override
  public void randomTick(BlockState state, ServerLevel slv, BlockPos pos, RandomSource random) {
    if(!slv.isAreaLoaded(pos, 1))return;
    super.randomTick(state, slv, pos, random);
    if(random.nextInt(6)==0){
      BlockPos abovepos = pos.above();
      BlockState above = slv.getBlockState(abovepos);
      if(above.isAir()){
        boolean isNotTooTall=false;
        for(int i=-4;i<0;i++){
          if(slv.getBlockState(pos.offset(0,i,0)).is(BlockTags.DIRT))isNotTooTall=true;
        }
        if(isNotTooTall){
          slv.setBlock(pos, this.getBlockStateForLeaves(false), UPDATE_CLIENTS);
          slv.setBlock(abovepos, this.getBlockStateForLeaves(true), UPDATE_ALL);
        }
      }else if(above.is(ReagenicaBlocks.PARGOLA.block())){
        slv.setBlock(abovepos, ReagenicaBlocks.GRAPE_PARGOLA.block().get().defaultBlockState(), UPDATE_ALL);
      }
    }
  }
  @Override
  public boolean propagatesSkylightDown(BlockState state) {
    return true;
  }
  @Override
  public VoxelShape getShape(BlockState state, BlockGetter getter, BlockPos pos, CollisionContext context) {
    return SHAPE;
  }
}
