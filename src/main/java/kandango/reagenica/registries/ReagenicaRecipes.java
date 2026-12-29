package kandango.reagenica.registries;

import kandango.reagenica.Reagenica;
import kandango.reagenica.recipe.CookingRecipe;
import kandango.reagenica.recipe.CrusherRecipe;
import kandango.reagenica.recipe.DraftChamberRecipe;
import kandango.reagenica.recipe.HeatFurnaceRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaRecipes {
  public static final DeferredRegister<RecipeType<?>> TYPES =DeferredRegister.create(Registries.RECIPE_TYPE,Reagenica.MODID);

  public static final DeferredHolder<RecipeType<?>,RecipeType<CookingRecipe>> COOKING = 
        TYPES.register("cooking", () -> new RecipeType<CookingRecipe>(){});
  public static final DeferredHolder<RecipeType<?>,RecipeType<DraftChamberRecipe>> DRAFT_CHAMBER = 
        TYPES.register("draft_chamber", () -> new RecipeType<DraftChamberRecipe>() {});
  public static final DeferredHolder<RecipeType<?>,RecipeType<CrusherRecipe>> CRUSHER = 
        TYPES.register("crusher", () -> new RecipeType<CrusherRecipe>() {});
  public static final DeferredHolder<RecipeType<?>,RecipeType<HeatFurnaceRecipe>> HEAT_FURNACE = 
        TYPES.register("heat_furnace", () -> new RecipeType<HeatFurnaceRecipe>() {});
}
