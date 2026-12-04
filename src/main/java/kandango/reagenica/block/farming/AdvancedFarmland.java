package kandango.reagenica.block.farming;

import javax.annotation.Nonnull;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.util.TriState;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class AdvancedFarmland extends FarmlandBlock{
  public static final IntegerProperty FERTILIZED = IntegerProperty.create("fertilized",0,3);
  public AdvancedFarmland(BlockBehaviour.Properties props) {
    super(Blocks.DIRT, props);
    this.registerDefaultState(this.defaultBlockState().setValue(MOISTURE, 0).setValue(FERTILIZED, 3));
  }
  
  @Override
  protected void createBlockStateDefinition(@Nonnull StateDefinition.Builder<Block, BlockState> state){
    super.createBlockStateDefinition(state);
    state.add(FERTILIZED);
  }

  @Override 
  public TriState canSustainPlant(BlockState state, BlockGetter level, BlockPos soilPosition, Direction facing, BlockState plant) {
    return TriState.TRUE;
  }

  @Override
  public void randomTick(@Nonnull BlockState state, @Nonnull ServerLevel level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {
    super.randomTick(state, level, pos, random);
    if (!level.isAreaLoaded(pos, 1)) return; // Forge: prevent loading unloaded chunks when checking neighbor's light
    int chance = 1;
    BlockState abovestate = level.getBlockState(pos.above());
    if(abovestate.getBlock() instanceof AdvancedCropBlock){
      int age = abovestate.getOptionalValue(AdvancedCropBlock.AGE).orElse(0);
      if(age!=7)chance = 6;
    }
    if(random.nextInt(2000) < chance){
      int fertilizer = state.getValue(FERTILIZED);
      int moisture = state.getValue(MOISTURE);
      fertilizer -= 1;
      if(fertilizer<0){
        level.setBlock(pos, Blocks.FARMLAND.defaultBlockState().setValue(MOISTURE, moisture), 3);
      }else{
        level.setBlock(pos, this.defaultBlockState().setValue(FERTILIZED, fertilizer).setValue(MOISTURE, moisture), 2);
      }
    }
  }
}

