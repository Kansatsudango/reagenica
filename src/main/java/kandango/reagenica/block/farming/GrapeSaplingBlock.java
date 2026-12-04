package kandango.reagenica.block.farming;

import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.util.ShapeStream;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class GrapeSaplingBlock extends Block{
  private static final VoxelShape SHAPE = ShapeStream.create(3, 0, 3, 13, 16, 13).build();

  public GrapeSaplingBlock(Properties props) {
    super(props);
  }
  
  @Override
  public boolean propagatesSkylightDown(BlockState state) {
    return true;
  }
  @Override
  public VoxelShape getShape(BlockState state, BlockGetter getter, BlockPos pos, CollisionContext context) {
    return SHAPE;
  }

  @Override
  public void randomTick(BlockState state, ServerLevel slv, BlockPos pos, RandomSource rand) {
    if(!slv.isAreaLoaded(pos, 1))return;
    if (slv.getRawBrightness(pos, 0) >= 7) {
      if(rand.nextInt(4)==0){
        slv.setBlock(pos, ReagenicaBlocks.GRAPE_STEM.block().get().defaultBlockState().setValue(GrapeStemBlock.LEAVES, true), UPDATE_ALL);
      }
    }
  }
}
