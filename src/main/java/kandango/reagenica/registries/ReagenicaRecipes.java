package kandango.reagenica.registries;

import kandango.reagenica.Reagenica;
import kandango.reagenica.recipe.CookingRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaRecipes {
    public static final DeferredRegister<RecipeType<?>> TYPES =DeferredRegister.create(Registries.RECIPE_TYPE,Reagenica.MODID);

    public static final DeferredHolder<RecipeType<?>,RecipeType<CookingRecipe>> COOKING = 
      TYPES.register(
        "cooking",
        () -> new RecipeType<CookingRecipe>() {}
      );
}
