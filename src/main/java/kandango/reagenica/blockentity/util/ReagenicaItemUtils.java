package kandango.reagenica.blockentity.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import kandango.reagenica.Reagenica;
import kandango.reagenica.recipe.io.IngredientWithCount;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStackResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;

public class ReagenicaItemUtils {
  public static boolean canInsert(ItemStacksResourceHandler handler, int slot, ItemStack stackToAdd){
    ItemStack stackInSlot = ItemUtil.getStack(handler, slot);
    if(stackInSlot.isEmpty() || stackToAdd.isEmpty())return true;
    if(ItemStack.isSameItemSameComponents(stackInSlot, stackToAdd)){
      int countInSlot = stackInSlot.count();
      int countToAdd = stackToAdd.count();
      int maxCount = stackInSlot.getMaxStackSize();
      return countInSlot+countToAdd <= maxCount;
    }else{
      return false;
    }
  }
  public static boolean canInsert(ItemStacksResourceHandler handler, int slot, ItemStackTemplate stackToAdd){
    return canInsert(handler, slot, (ItemStack)stackToAdd.create());
  }
  public static boolean consumeAll(ItemStacksResourceHandler handler, int startslot, int endslot, Iterable<IngredientWithCount> ingredients){
    if(!(startslot < endslot)) throw new IllegalArgumentException();
    final List<ItemStack> stacks = new ArrayList<>(endslot-startslot);
    for(int i=startslot; i<endslot; i++){
      stacks.add(ItemUtil.getStack(handler, i));
    }
    boolean failed = false;
    for(IngredientWithCount ingredientWithCount : ingredients){
      Ingredient ingredient = ingredientWithCount.getIngredient();
      int remained = ingredientWithCount.getCount();
      for(ItemStack stack : stacks){
        if(ingredient.test(stack)){
          int count = stack.getCount();
          if(count >= remained){
            stack.shrink(remained);
            remained = 0;
            break;
          }else{
            stack.shrink(count);
            remained -= count;
            continue;
          }
        }
      }
      if(remained!=0)failed=true;
    }
    for(int i=startslot; i<endslot; i++){
      ItemStack stack = stacks.get(i-startslot);
      handler.set(i, ItemResource.of(stack), stack.getCount());
    }
    return !failed;
  }
  public static boolean consumeAlls(ItemStacksResourceHandler handler, int startslot, int endslot, Iterable<Ingredient> ingredients){
    return consumeAll(handler, startslot, endslot, IngredientWithCount.compress(ingredients));
  }
}
