package kandango.reagenica.registries;

import kandango.reagenica.Reagenica;
import kandango.reagenica.recipe.CookingRecipe;
import kandango.reagenica.recipe.CrusherRecipe;
import kandango.reagenica.recipe.DraftChamberRecipe;
import kandango.reagenica.recipe.HeatFurnaceRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaRecipeSerializers {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
        DeferredRegister.create(Registries.RECIPE_SERIALIZER, Reagenica.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<CookingRecipe>> COOKING =
        SERIALIZERS.register("cooking", () -> CookingRecipe.SERIALIZER);
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<DraftChamberRecipe>> DRAFT_CHAMBER =
        SERIALIZERS.register("draft_chamber", () -> DraftChamberRecipe.SERIALIZER);
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<CrusherRecipe>> CRUSHER =
        SERIALIZERS.register("crusher", () -> CrusherRecipe.SERIALIZER);
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<HeatFurnaceRecipe>> HEAT_FURNACE =
        SERIALIZERS.register("heat_furnace", () -> HeatFurnaceRecipe.SERIALIZER);
}
