package kandango.reagenica.recipe;

import java.util.ArrayList;
import java.util.List;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import kandango.reagenica.recipe.io.IngredientChecker;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaRecipeBookCategories;
import kandango.reagenica.registries.ReagenicaRecipes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;

public class CookingRecipe implements Recipe<CookingRecipe.Input>{
  private final CommonInfo commonInfo;
  private final List<Ingredient> ingredients;
  private final ItemStackTemplate result;
  public CookingRecipe(CommonInfo info, List<Ingredient> ingredients, ItemStackTemplate result){
    this.commonInfo = info;
    this.ingredients = ingredients;
    this.result = result;
  }
  public static final MapCodec<CookingRecipe> CODEC =
    RecordCodecBuilder.mapCodec(instance ->
        instance.group(
            Recipe.CommonInfo.MAP_CODEC
                .forGetter(recipe -> recipe.commonInfo),

            Ingredient.CODEC.listOf()
                .fieldOf("inputs")
                .forGetter(recipe -> recipe.ingredients),

            ItemStackTemplate.CODEC
                .fieldOf("result")
                .forGetter(recipe -> recipe.result)
        ).apply(instance, CookingRecipe::new)
    );
  public static final StreamCodec<RegistryFriendlyByteBuf,CookingRecipe> STREAM_CODEC = StreamCodec.composite(
    Recipe.CommonInfo.STREAM_CODEC,
    recipe -> recipe.commonInfo,
    Ingredient.CONTENTS_STREAM_CODEC.apply(
        ByteBufCodecs.collection(ArrayList::new)
    ),
    recipe -> recipe.ingredients,
    ItemStackTemplate.STREAM_CODEC,
    recipe -> recipe.result,
    CookingRecipe::new
  );
  public static final RecipeSerializer<CookingRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);
  @Override
  public ItemStack assemble(Input in) {
    return result.create();
  }

  @Override
  public RecipeSerializer<CookingRecipe> getSerializer() {
    return SERIALIZER;
  }

  @Override
  public RecipeType<CookingRecipe> getType() {
    return ReagenicaRecipes.COOKING.get();
  }

  @Override
  public String group() {
    return "cooking";
  }

  @Override
  public List<RecipeDisplay> display() {
    return List.of(
      new CookingRecipeDisplay(
        ingredients.stream().map(Ingredient::display).toList(),
        new SlotDisplay.ItemStackSlotDisplay(result),
        new SlotDisplay.ItemSlotDisplay(ReagenicaBlocks.COOKING_POT.block().get().asItem())
      )
    );
  }

  @Override
  public boolean matches(Input input, Level lv) {
    return IngredientChecker.from(ingredients).containsAll(input.stacks);
  }

  @Override
  public PlacementInfo placementInfo() {
    return PlacementInfo.create(ingredients);
  }

  @Override
  public RecipeBookCategory recipeBookCategory() {
    return ReagenicaRecipeBookCategories.COOKING.get();
  }

  @Override
  public boolean showNotification() {
    return commonInfo.showNotification();
  }
  
  public static class Input implements RecipeInput {
    private List<ItemStack> stacks = new ArrayList<>(6);
    @Override
    public ItemStack getItem(int slot) {
      return stacks.get(slot);
    }

    @Override
    public int size() {
      return 6;
    }
  }
}
