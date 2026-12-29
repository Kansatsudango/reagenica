package kandango.reagenica.registries;

import kandango.reagenica.Reagenica;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaRecipeBookCategories {
  public static final DeferredRegister<RecipeBookCategory> RECIPE_BOOK_CATEGORIES = DeferredRegister.create(Registries.RECIPE_BOOK_CATEGORY, Reagenica.MODID);

  public static final DeferredHolder<RecipeBookCategory,RecipeBookCategory> COOKING = 
    RECIPE_BOOK_CATEGORIES.register("cooking", RecipeBookCategory::new);
  public static final DeferredHolder<RecipeBookCategory,RecipeBookCategory> DRAFT_CHAMBER = 
    RECIPE_BOOK_CATEGORIES.register("draft_chamber", RecipeBookCategory::new);
  public static final DeferredHolder<RecipeBookCategory,RecipeBookCategory> CRUSHER = 
    RECIPE_BOOK_CATEGORIES.register("crusher", RecipeBookCategory::new);
  public static final DeferredHolder<RecipeBookCategory,RecipeBookCategory> HEAT_FURNACE = 
    RECIPE_BOOK_CATEGORIES.register("heat_furnace", RecipeBookCategory::new);
}
