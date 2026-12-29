package kandango.reagenica.blockentity.util;

import java.util.ArrayList;
import java.util.List;
import kandango.reagenica.recipe.io.IngredientWithCount;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.transfer.item.ItemResource;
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
  public static boolean insert(ItemStacksResourceHandler handler, int slot, ItemStack stackToAdd){
    if(stackToAdd.isEmpty())return true;
    ItemStack stackInSlot = ItemUtil.getStack(handler, slot);
    if(canInsert(handler, slot, stackToAdd)){
      int countInSlot = stackInSlot.count();
      int countToAdd = stackToAdd.count();
      handler.set(slot, ItemResource.of(stackToAdd), countInSlot + countToAdd);
      return true;
    }
    return false;
  }
  public static boolean insert(ItemStacksResourceHandler handler, int slot, ItemStackTemplate stackTemplate){
    return insert(handler, slot, stackTemplate.create());
  }
  public static void insertOrDrop(ItemStacksResourceHandler handler, int slot, ItemStack stackToAdd, ServerLevel slv, BlockPos pos){
    if(stackToAdd.isEmpty())return;
    ItemStack stackInSlot = ItemUtil.getStack(handler, slot);
    int countInSlot = stackInSlot.count();
    int countToAdd = stackToAdd.count();
    int maxCount = stackInSlot.getMaxStackSize();
    if(ItemStack.isSameItemSameComponents(stackInSlot, stackToAdd)){
      int count = countInSlot + countToAdd;
      if(count <= maxCount){
        handler.set(slot, ItemResource.of(stackToAdd), count);
      }else{
        handler.set(slot, ItemResource.of(stackToAdd), maxCount);
        int remain = count - maxCount;
        ItemStack stackToDrop = stackToAdd.copy();
        stackToDrop.setCount(remain);
        drop(stackToDrop, slv, pos);
      }
    }else{
      drop(stackToAdd.copy(), slv, pos);
    }
  }
  public static void drop(ItemStack stack, ServerLevel slv, BlockPos pos){
    ItemEntity item = new ItemEntity(slv, pos.getX()+0.5, pos.getY()+1, pos.getZ()+0.5, stack);
    slv.addFreshEntity(item);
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
  public static boolean consume(ItemStacksResourceHandler handler, int slot, int count){
    ItemStack stack = ItemUtil.getStack(handler, slot);
    int countInSlot = stack.getCount();
    if(countInSlot < count){
      return false;
    }else{
      int result = countInSlot - count;
      handler.set(slot, ItemResource.of(stack), result);
      return true;
    }
  }
}
