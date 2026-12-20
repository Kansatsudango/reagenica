package kandango.reagenica.block;

import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;

public class OnsenFluidBlock extends LiquidBlock{
  private final Supplier<? extends MultifaceBlock> yunohana;

  public OnsenFluidBlock(FlowingFluid fluid, Properties properties, Supplier<? extends MultifaceBlock> yunohana) {
    super(fluid, properties);
    this.yunohana = yunohana;
  }

  @Override
  protected boolean isRandomlyTicking(BlockState state) {
    return true;
  }
  
  @Override
  public void animateTick(BlockState state, Level lv, BlockPos pos, RandomSource random) {
    if(!lv.isClientSide())return;
    if(random.nextFloat()<0.1f){
      double x = pos.getX() + random.nextDouble();
      double y = pos.getY() + 1.0D;
      double z = pos.getZ() + random.nextDouble();
      lv.addParticle(ParticleTypes.CLOUD, x, y, z, 0.0, 0.02, 0.0);
    }
  }
  @Override
  public void randomTick(BlockState state, ServerLevel lv, BlockPos pos, RandomSource random) {
    for(int x=-1;x<=1;x++){
      for(int z=-1;z<=1;z++){
        if(random.nextInt(80)!=0)continue;
        BlockPos yunohanapos = pos.offset(x, 1, z);
        if(lv.isEmptyBlock(yunohanapos)){
          MultifaceBlock yunohanaBlock = yunohana.get();
          BlockState yunohanastate = yunohanaBlock.defaultBlockState();
          boolean hadBlockNearby=false;
          for(Direction dir : Direction.values()){
            BlockPos rel = yunohanapos.relative(dir);
            BlockState relState = lv.getBlockState(rel);
            if(relState.isFaceSturdy(lv, rel, dir.getOpposite())){
              yunohanastate = yunohanastate.setValue(MultifaceBlock.getFaceProperty(dir), true);
              hadBlockNearby=true;
            }else{
              yunohanastate = yunohanastate.setValue(MultifaceBlock.getFaceProperty(dir), false);
            }
          }
          if(hadBlockNearby){
            lv.setBlock(yunohanapos, yunohanastate, Block.UPDATE_ALL);
          }
        }
      }
    }
  }
}
