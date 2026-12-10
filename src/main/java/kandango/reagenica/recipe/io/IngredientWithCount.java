package kandango.reagenica.recipe.io;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public class IngredientWithCount{
  private final Ingredient ingredient;
  private final int count;
  public IngredientWithCount(Ingredient ing, int count){
    this.ingredient=ing;
    this.count=count;
  }

  public Ingredient getIngredient(){
    return ingredient;
  }
  public int getCount(){
    return count;
  }
  public boolean test(ItemStack stack){
    return ingredient.test(stack) && stack.getCount()>=this.count;
  }
}
