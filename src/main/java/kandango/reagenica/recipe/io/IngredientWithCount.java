package kandango.reagenica.recipe.io;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
  public static List<IngredientWithCount> compress(Iterable<? extends Ingredient> singleIngredients){
    Map<Ingredient, Integer> icMap = new HashMap<>();
    for(Ingredient ingredient : singleIngredients){
      icMap.compute(ingredient, (i, c) -> c==null?1:(c++));
    }
    return icMap.entrySet().stream().map(e -> new IngredientWithCount(e.getKey(), e.getValue())).toList();
  }
}
