package kandango.reagenica.recipe;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import kandango.reagenica.recipe.io.IngredientChecker;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaItems;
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
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;

public class CookingRecipe implements Recipe<CookingRecipe.Input>{
  private final CommonInfo commonInfo;
  private final List<Ingredient> ingredients;
  private final ItemStackTemplate result;
  private final boolean noBowl;
  public CookingRecipe(CommonInfo info, List<Ingredient> ingredients, ItemStackTemplate result, boolean noBowl){
    this.commonInfo = info;
    this.ingredients = ingredients;
    this.result = result;
    this.noBowl = noBowl;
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
                .forGetter(recipe -> recipe.result),

            Codec.BOOL
                .optionalFieldOf("no_bowl", false)
                .forGetter(recipe -> recipe.noBowl)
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
    ByteBufCodecs.BOOL,
        recipe -> recipe.noBowl,
    CookingRecipe::new
  );
  public static final RecipeSerializer<CookingRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);
  @Override
  public ItemStack assemble(Input in) {
    return result.create();
  }
  public ItemStackTemplate peekResult(){
    return result;
  }
  public List<Ingredient> getIngredients(){
    return ingredients;
  }
  public boolean requireBowl(){
    return !noBowl;
  }

  @SuppressWarnings("deprecation")
  public int testtubeCount(){
    return (int) ingredients.stream().flatMap(i -> i.getSingleItem().stream())
                    .map(h -> h.value())
                    .filter(i -> Optional.ofNullable(i.getCraftingRemainder())
                      .map(rm -> rm.item().value().equals(ReagenicaItems.TESTTUBE.item().get()))
                      .orElse(false)
                    )
                    .count();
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
    return result.item().value().toString();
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

  private int weight(){
    return ingredients.size();
  }

  public static Optional<CookingRecipe> getRecipe(RecipeManager manager, Input input){
    return manager.recipeMap().byType(ReagenicaRecipes.COOKING.get()).stream()
              .map(holder -> holder.value())
              .filter(recipe -> recipe.matches(input, null))
              .max(Comparator.comparingInt(recipe -> recipe.weight()));
  }
  
  public static class Input implements RecipeInput {
    private final List<ItemStack> stacks = new ArrayList<>(6);
    public Input(ItemStack... inputs){
      if(inputs.length > 6)throw new IllegalArgumentException("Input Item was too much");
      for(ItemStack stack : inputs){
        this.stacks.add(stack);
      }
    }
    public Input(List<ItemStack> inputs){
      this(inputs.toArray(ItemStack[]::new));
    }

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
