package kandango.reagenica.recipe.io;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

public class IngredientChecker {
  private final List<? extends IngredientWithCount> ingredients;
  public IngredientChecker(List<? extends IngredientWithCount> ingredients){
    this.ingredients = ingredients;
  }

  public static IngredientChecker of(List<? extends IngredientWithCount> ingredients){
    return new IngredientChecker(ingredients);
  }
  public static IngredientChecker from(List<? extends Ingredient> ingredients){
    return new IngredientChecker(compress(ingredients));
  }

  public boolean containsAll(List<ItemStack> stacks){
    for(IngredientWithCount ingredient : ingredients){
      boolean match = stacks.stream().anyMatch(stack -> ingredient.test(stack));
      if(!match) return false;
    }
    return true;
  }

  private static List<IngredientWithCount> compress(List<? extends Ingredient> singleIngredients){
    Map<Ingredient, Integer> icMap = new HashMap<>();
    for(Ingredient ingredient : singleIngredients){
      icMap.compute(ingredient, (i, c) -> c==null?1:(c++));
    }
    return icMap.entrySet().stream().map(e -> new IngredientWithCount(e.getKey(), e.getValue())).toList();
  }
}
