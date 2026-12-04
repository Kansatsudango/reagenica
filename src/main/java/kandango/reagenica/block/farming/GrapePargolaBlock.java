package kandango.reagenica.block.farming;

import kandango.reagenica.registries.ReagenicaBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class GrapePargolaBlock extends Block{
  public static final int MAX_SPREAD = 7;
  private static final VoxelShape SHAPE = Block.box(0,0,0,16,8,16);
  public GrapePargolaBlock(Properties props) {
    super(props);
  }

  @Override
  public void randomTick(BlockState state, ServerLevel slv, BlockPos pos, RandomSource random) {
    if(!slv.isAreaLoaded(pos, 8))return;
    if(isValidToSpread(slv, pos)){
      if(random.nextInt(10)==0){
        Direction dir = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        BlockPos nextPos = pos.relative(dir);
        if(slv.getBlockState(nextPos).is(ReagenicaBlocks.PARGOLA.block())){
          slv.setBlock(nextPos, ReagenicaBlocks.GRAPE_PARGOLA.block().get().defaultBlockState(), UPDATE_ALL);
        }
      }
    }
    if(random.nextInt(20)==0){
      BlockPos below = pos.below();
      if(slv.getBlockState(below).isAir()){
        slv.setBlock(below, ReagenicaBlocks.GRAPE_CROP.block().get().defaultBlockState(), UPDATE_ALL);
      }
    }
  }
  private boolean isValidToSpread(ServerLevel slv, BlockPos pos){
    for(int x=-7;x<=7;x++){
      for(int z=-7;z<=7;z++){
        if(Math.abs(x) + Math.abs(z) > 7)continue;
        BlockPos lookforStem = pos.offset(x, -1, z);
        BlockState stateInCheck = slv.getBlockState(lookforStem);
        if(stateInCheck.is(ReagenicaBlocks.GRAPE_STEM.block()))return true;
      }
    }
    return false;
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
