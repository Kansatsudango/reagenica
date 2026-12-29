package kandango.reagenica.blockentity.util;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;

public class ReagenicaFuelUtils {
  public static ResolvedFuelData consumeAsFuel(ItemStacksResourceHandler handler, int slot, LootContext context){
    ItemStack stack = ItemUtil.getStack(handler, slot);
    if(stack.isEmpty())return ResolvedFuelData.NULL;
    int burntime = ResolvableInt.getFromItem(stack, DataComponents.COOKING_FUEL, CookingFuel::burnTime, context, 0);
    float speed = ResolvableFloat.getFromItem(stack, DataComponents.COOKING_FUEL, CookingFuel::speedMultiplier, context, 1.0F);
    if(burntime>0){
      ItemStackTemplate remainder = stack.getCraftingRemainder();
      if(remainder!=null && stack.count()==1){
        handler.set(slot, ItemResource.of(remainder), remainder.count());
      }else{
        handler.set(slot, ItemResource.of(stack), stack.count()-1);
      }
      return new ResolvedFuelData(burntime, speed);
    }else{
      return ResolvedFuelData.NULL;
    }
  }
  public record ResolvedFuelData(int burnTime, float speedMultiplier) {
    static final ResolvedFuelData NULL = new ResolvedFuelData(0, 1.0f);
    public boolean isPresent(){
      return this != NULL;
    }
  }
}
