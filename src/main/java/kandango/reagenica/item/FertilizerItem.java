package kandango.reagenica.item;

import javax.annotation.Nonnull;

import kandango.reagenica.block.farming.AdvancedFarmland;
import kandango.reagenica.registries.ReagenicaBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmlandBlock;
import net.minecraft.world.level.block.state.BlockState;

public class FertilizerItem extends Item{

  public FertilizerItem(Properties properties) {
    super(properties);
  }

  @Override
  public InteractionResult useOn(@Nonnull UseOnContext context){
    Level level = context.getLevel();
    BlockPos pos = context.getClickedPos();
    Player player = context.getPlayer();
    ItemStack itemStack = context.getItemInHand();
    BlockState clickedBlock = level.getBlockState(pos);
    BlockState clickedBlockBelow = level.getBlockState(pos.below());
    BlockPos farmpos = null;
    if(isFarm(clickedBlock.getBlock()))farmpos=pos;
    else if(isFarm(clickedBlockBelow.getBlock()))farmpos=pos.below();
    if(farmpos!=null){
      for(int x=-2;x<=2;x++){
        for(int z=-2;z<=2;z++){
          BlockPos currentpos = farmpos.offset(x,0,z);
          BlockState current = level.getBlockState(currentpos);
          if(isFarm(current.getBlock())){
            int moist = current.getOptionalValue(FarmlandBlock.MOISTURE).orElse(0);
            BlockState fertilized = ReagenicaBlocks.ADVANCED_FARMLAND.block().get().defaultBlockState().setValue(AdvancedFarmland.FERTILIZED, 3).setValue(AdvancedFarmland.MOISTURE, moist);
            level.setBlock(currentpos, fertilized, 3);
          }
          currentpos = currentpos.above();
          BlockState maycrop = level.getBlockState(currentpos);
          if(maycrop.getBlock() instanceof CropBlock crop){
            if(level instanceof ServerLevel slv){
              crop.performBonemeal(slv, level.getRandom(), currentpos, maycrop, BonemealSource.INTERACTION);
            }
          }
        }
      }
      if (player != null && !player.getAbilities().instabuild) {
        itemStack.shrink(1);
      }
      return InteractionResult.SUCCESS;
    }else{
      return InteractionResult.PASS;
    }
  }

  private boolean isFarm(Block block){
    return block == Blocks.FARMLAND || block == ReagenicaBlocks.ADVANCED_FARMLAND.block().get();
  }
  
}
