package kandango.reagenica.recipe;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import javax.annotation.Nullable;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import kandango.reagenica.recipe.io.IngredientChecker;
import kandango.reagenica.recipe.io.IngredientWithCount;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaRecipeBookCategories;
import kandango.reagenica.registries.ReagenicaRecipes;
import kandango.reagenica.registries.ReagenicaTags;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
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

public class DraftChamberRecipe implements Recipe<DraftChamberRecipe.Input>{
  private final CommonInfo commonInfo;
  private final List<IngredientWithCount> ingredients;
  private final Optional<Ingredient> catalyst;
  private final boolean requiresHeat;
  private final ItemStackTemplate result1;
  private final Optional<ItemStackTemplate> result2;
  private final Optional<String> group;
  public DraftChamberRecipe(CommonInfo info, List<IngredientWithCount> ingredients, Optional<Ingredient> catalyst, boolean heat, ItemStackTemplate r1, Optional<ItemStackTemplate> r2, @Nullable String group){
    this(info, ingredients, catalyst, heat, r1, r2, Optional.ofNullable(group));
  }
  public DraftChamberRecipe(CommonInfo info, List<IngredientWithCount> ingredients, Optional<Ingredient> catalyst, boolean heat, ItemStackTemplate r1, Optional<ItemStackTemplate> r2, Optional<String> group){
    Objects.requireNonNull(catalyst);
    Objects.requireNonNull(r2);
    Objects.requireNonNull(group);
    this.commonInfo = info;
    this.ingredients = ingredients;
    this.catalyst = catalyst;
    this.requiresHeat = heat;
    this.result1 = r1;
    this.result2 = r2;
    this.group = group;
  }
  public static final MapCodec<DraftChamberRecipe> CODEC =
    RecordCodecBuilder.mapCodec(instance ->
        instance.group(
            Recipe.CommonInfo.MAP_CODEC
                .forGetter(recipe -> recipe.commonInfo),

            IngredientWithCount.CODEC.listOf()
                .fieldOf("inputs")
                .forGetter(recipe -> recipe.ingredients),
            Ingredient.CODEC
                .optionalFieldOf("catalyst")
                .forGetter(recipe -> recipe.catalyst),
            Codec.BOOL
                .optionalFieldOf("requires_heat", false)
                .forGetter(recipe -> recipe.requiresHeat),

            ItemStackTemplate.CODEC
                .fieldOf("result1")
                .forGetter(recipe -> recipe.result1),
            ItemStackTemplate.CODEC
                .optionalFieldOf("result2")
                .forGetter(recipe -> recipe.result2),
            Codec.STRING
                .optionalFieldOf("group")
                .forGetter(recipe -> recipe.group)
        ).apply(instance, DraftChamberRecipe::new)
    );
  public static final StreamCodec<RegistryFriendlyByteBuf,DraftChamberRecipe> STREAM_CODEC = StreamCodec.composite(
    Recipe.CommonInfo.STREAM_CODEC,
    recipe -> recipe.commonInfo,
    IngredientWithCount.STREAM_CODEC.apply(
        ByteBufCodecs.collection(ArrayList::new)
    ),
    recipe -> recipe.ingredients,
    Ingredient.OPTIONAL_CONTENTS_STREAM_CODEC,
    recipe -> recipe.catalyst,
    ByteBufCodecs.BOOL,
        recipe -> recipe.requiresHeat,
    ItemStackTemplate.STREAM_CODEC,
    recipe -> recipe.result1,
    ByteBufCodecs.optional(ItemStackTemplate.STREAM_CODEC),
    recipe -> recipe.result2,
    ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8),
        recipe -> recipe.group,
    DraftChamberRecipe::new
  );
  public static final RecipeSerializer<DraftChamberRecipe> SERIALIZER = new RecipeSerializer<>(CODEC, STREAM_CODEC);
  @Override
  public ItemStack assemble(Input in) {
    return result1.create();
  }
  public ItemStackTemplate peekPrimaryResult(){
    return result1;
  }
  public Optional<ItemStackTemplate> peekSubResult(){
    return result2;
  }
  public List<IngredientWithCount> getIngredients(){
    return ingredients;
  }

  @Override
  public RecipeSerializer<DraftChamberRecipe> getSerializer() {
    return SERIALIZER;
  }

  @Override
  public RecipeType<DraftChamberRecipe> getType() {
    return ReagenicaRecipes.DRAFT_CHAMBER.get();
  }

  @Override
  public String group() {
    return group.orElseGet(() -> result1.item().value().toString());
  }

  @Override
  public List<RecipeDisplay> display() {
    HolderSet<Item> heats = requiresHeat ? BuiltInRegistries.ITEM.getOrThrow(ReagenicaTags.DRAFT_CHAMBER_HEATS) : HolderSet.empty();
    return List.of(
      new DraftChamberRecipeDisplay(
        ingredients.stream().map(ic -> ic.getIngredient().display()).toList(),
        catalyst.map(Ingredient::display),
        new SlotDisplay.TagSlotDisplay(heats),
        new SlotDisplay.ItemStackSlotDisplay(result1),
        result2.map(SlotDisplay.ItemStackSlotDisplay::new),
        new SlotDisplay.ItemSlotDisplay(ReagenicaBlocks.DRAFT_CHAMBER.block().get().asItem())
      )
    );
  }

  @Override
  public boolean matches(Input input, Level lv) {
    return this.catalyst.map(catalyst -> catalyst.test(input.catalyst)).orElse(true)
            && (this.requiresHeat ? input.heat.is(ReagenicaTags.DRAFT_CHAMBER_HEATS) : true)
            && IngredientChecker.of(ingredients).containsAll(input.stacks);
  }

  @Override
  public PlacementInfo placementInfo() {
    List<Optional<Ingredient>> ingredients = new ArrayList<>();
    ingredients.addAll(this.ingredients.stream().flatMap(IngredientWithCount::flatten).map(Optional::of).toList());
    ingredients.add(requiresHeat ? Optional.of(Ingredient.of(BuiltInRegistries.ITEM.getOrThrow(ReagenicaTags.DRAFT_CHAMBER_HEATS))) : Optional.empty());
    ingredients.add(catalyst);
    return PlacementInfo.createFromOptionals(ingredients);
  }

  @Override
  public RecipeBookCategory recipeBookCategory() {
    return ReagenicaRecipeBookCategories.DRAFT_CHAMBER.get();
  }

  @Override
  public boolean showNotification() {
    return commonInfo.showNotification();
  }

  private int weight(){
    return ingredients.size();
  }

  public static Optional<DraftChamberRecipe> getRecipe(RecipeManager manager, Input input){
    return manager.recipeMap().byType(ReagenicaRecipes.DRAFT_CHAMBER.get()).stream()
              .map(holder -> holder.value())
              .filter(recipe -> recipe.matches(input, null))
              .max(Comparator.comparingInt(recipe -> recipe.weight()));
  }
  
  public static class Input implements RecipeInput {
    private final List<ItemStack> stacks;
    private final ItemStack heat;
    private final ItemStack catalyst;
    public Input(ItemStack input, ItemStack input2, ItemStack heat, ItemStack catalyst){
      this.stacks = List.of(input, input2);
      this.heat = heat;
      this.catalyst = catalyst;
    }

    @Override
    public ItemStack getItem(int slot) {
      if(slot<2)return stacks.get(slot);
      else if(slot==2) return heat;
      else if(slot==3) return catalyst;
      else throw new IndexOutOfBoundsException();
    }

    @Override
    public int size() {
      return 4;
    }
  }
}
