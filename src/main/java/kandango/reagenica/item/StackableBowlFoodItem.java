package kandango.reagenica.item;

import net.minecraft.util.Prediction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class StackableBowlFoodItem extends Item{

  public StackableBowlFoodItem(Properties properties) {
    super(properties);
  }
  
  @Override
  public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity){
    super.finishUsingItem(stack, level, entity);
    if(entity instanceof Player player){
      if(!player.getAbilities().instabuild){
        ItemStack bowl = new ItemStack(Items.BOWL);
        if(!player.getInventory().add(bowl)){
          player.drop(bowl, false, Prediction.PREDICTED);
        }
      }
    }
    return stack;
  }
}
