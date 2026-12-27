package kandango.reagenica.recipe;

import java.util.List;
import java.util.Optional;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaRecipeBookCategories;
import kandango.reagenica.registries.ReagenicaRecipes;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;

public class CrusherRecipe implements Recipe<CrusherRecipe.Input>{
  private final CommonInfo commonInfo;
  private final Ingredient ingredient;
  private final ItemStackTemplate result;
  public CrusherRecipe(CommonInfo info, Ingredient ingredient, ItemStackTemplate result){
    this.commonInfo = info;
    this.ingredient = ingredient;
    this.result = result;
  }
  public static final MapCodec<CrusherRecipe> CODEC =
    RecordCodecBuilder.mapCodec(instance ->
        instance.group(
            Recipe.CommonInfo.MAP_CODEC
                .forGetter(recipe -> recipe.commonInfo),
            Ingredient.CODEC
                .fieldOf("input")
                .forGetter(recipe -> recipe.ingredient),
            ItemStackTemplate.CODEC
                .fieldOf("result")
                .forGetter(recipe -> recipe.result)
        ).apply(instance, CrusherRecipe::new)
    );
  public static final StreamCodec<RegistryFriendlyByteBuf,CrusherRecipe> STREAM_CODEC = StreamCodec.composite(
    Recipe.CommonInfo.STREAM_CODEC,
    recipe -> recipe.commonInfo,
    Ingredient.CONTENTS_STREAM_CODEC,
    recipe -> recipe.ingredient,
    ItemStackTemplate.STREAM_CODEC,
    recipe -> recipe.result,
    CrusherRecipe::new
  );
  public static final RecipeSerializer<CrusherRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);
  @Override
  public ItemStack assemble(Input in) {
    return result.create();
  }
  public ItemStackTemplate peekResult(){
    return result;
  }
  public Ingredient getIngredient(){
    return ingredient;
  }

  @Override
  public RecipeSerializer<CrusherRecipe> getSerializer() {
    return SERIALIZER;
  }

  @Override
  public RecipeType<CrusherRecipe> getType() {
    return ReagenicaRecipes.CRUSHER.get();
  }

  @Override
  public String group() {
    return result.item().value().toString();
  }

  @Override
  public List<RecipeDisplay> display() {
    return List.of(
      new CrusherRecipeDisplay(
        ingredient.display(),
        new SlotDisplay.ItemStackSlotDisplay(result),
        new SlotDisplay.ItemSlotDisplay(ReagenicaBlocks.COOKING_POT.block().get().asItem())
      )
    );
  }

  @Override
  public boolean matches(Input input, Level lv) {
    return ingredient.test(input.stack);
  }

  @Override
  public PlacementInfo placementInfo() {
    return PlacementInfo.create(List.of(ingredient));
  }

  @Override
  public RecipeBookCategory recipeBookCategory() {
    return ReagenicaRecipeBookCategories.CRUSHER.get();
  }

  @Override
  public boolean showNotification() {
    return commonInfo.showNotification();
  }

  public static Optional<CrusherRecipe> getRecipe(RecipeManager manager, Input input){
    return manager.recipeMap().byType(ReagenicaRecipes.CRUSHER.get()).stream()
              .map(holder -> holder.value())
              .filter(recipe -> recipe.matches(input, null))
              .findAny();
  }
  
  public static class Input implements RecipeInput {
    private final ItemStack stack;
    public Input(ItemStack input){
      this.stack = input;
    }

    @Override
    public ItemStack getItem(int slot) {
      if(slot>0)throw new IndexOutOfBoundsException();
      return stack;
    }

    @Override
    public int size() {
      return 1;
    }
  }
}
