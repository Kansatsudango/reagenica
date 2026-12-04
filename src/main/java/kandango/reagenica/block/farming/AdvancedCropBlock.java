package kandango.reagenica.block.farming;

import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.CommonHooks;

public class AdvancedCropBlock extends CropBlock{
  private final Supplier<ItemLike> seed;
  public AdvancedCropBlock(BlockBehaviour.Properties props, Supplier<ItemLike> seed) {
    super(props);
    this.seed = seed;
  }
  
  protected ItemLike getBaseSeedId(){
    return seed.get();
  }

  // Based on net.minecraft.world.level.block.CropBlock#randomTick
  //@SuppressWarnings("deprecation")
  @Override
  protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
    if (level.isAreaLoaded(pos, 1)) {
      if (level.getRawBrightness(pos, 0) >= 9) {
        int age = this.getAge(state);
        if (age < this.getMaxAge()) {
          float growthSpeed = getGrowthSpeed(state, level, pos);
          if (CommonHooks.canCropGrow(level, pos, state, random.nextInt((int)(25.0F / growthSpeed) + 1) == 0)) {
            level.setBlock(pos, this.getStateForAge(age + 1), 2);
            CommonHooks.fireCropGrowPost(level, pos, state);
          }
        }
      }

    }
  }
  protected float modifySpeed(float origin, BlockPos pos, BlockGetter getter){
    float ans = origin;
    BlockPos blockpos = pos.below();
    BlockState blockstate = getter.getBlockState(blockpos);
    if(blockstate.hasProperty(AdvancedFarmland.FERTILIZED)){
      int fertilizedLevel = blockstate.getValue(AdvancedFarmland.FERTILIZED);
      ans += (float)fertilizedLevel/5.0f;
    }else{
      ans /= 3;
    }
    return ans;
  }
}
