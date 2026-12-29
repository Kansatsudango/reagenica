package kandango.reagenica.registries;

import kandango.reagenica.Reagenica;
import kandango.reagenica.recipe.CookingRecipeDisplay;
import kandango.reagenica.recipe.CrusherRecipeDisplay;
import kandango.reagenica.recipe.DraftChamberRecipeDisplay;
import kandango.reagenica.recipe.HeatFurnaceRecipeDisplay;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaRecipeDisplays {
  public static final DeferredRegister<RecipeDisplay.Type<?>> RECIPE_DISPLAY_TYPES = DeferredRegister.create(Registries.RECIPE_DISPLAY, Reagenica.MODID);

  public static final DeferredHolder<RecipeDisplay.Type<?>,RecipeDisplay.Type<CookingRecipeDisplay>> COOKING = 
    RECIPE_DISPLAY_TYPES.register(
      "cooking",
      () -> new RecipeDisplay.Type<>(
          CookingRecipeDisplay.CODEC,
          CookingRecipeDisplay.STREAM_CODEC
      )
    );
  public static final DeferredHolder<RecipeDisplay.Type<?>,RecipeDisplay.Type<DraftChamberRecipeDisplay>> DRAFT_CHAMBER = 
    RECIPE_DISPLAY_TYPES.register(
      "draft_chamber",
      () -> new RecipeDisplay.Type<>(
          DraftChamberRecipeDisplay.CODEC,
          DraftChamberRecipeDisplay.STREAM_CODEC
      )
    );
  public static final DeferredHolder<RecipeDisplay.Type<?>,RecipeDisplay.Type<CrusherRecipeDisplay>> CRUSHER = 
    RECIPE_DISPLAY_TYPES.register(
      "crusher",
      () -> new RecipeDisplay.Type<>(
          CrusherRecipeDisplay.CODEC,
          CrusherRecipeDisplay.STREAM_CODEC
      )
    );
  public static final DeferredHolder<RecipeDisplay.Type<?>,RecipeDisplay.Type<HeatFurnaceRecipeDisplay>> HEAT_FURNACE = 
    RECIPE_DISPLAY_TYPES.register(
      "heat_furnace",
      () -> new RecipeDisplay.Type<>(
          HeatFurnaceRecipeDisplay.CODEC,
          HeatFurnaceRecipeDisplay.STREAM_CODEC
      )
    );
}
