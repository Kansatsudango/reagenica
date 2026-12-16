package kandango.reagenica.generator.recipebuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;

import kandango.reagenica.recipe.DraftChamberRecipe;
import kandango.reagenica.recipe.io.IngredientWithCount;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;

public class DraftChamberRecipeBuilder implements RecipeBuilder{
  private final HolderGetter<Item> items;
  private final List<IngredientWithCount> ingredients = new ArrayList<>();
  private Optional<Ingredient> catalyst = Optional.empty();
  private final RecipeCategory category;
  private final ItemStackTemplate result1;
  private final Optional<ItemStackTemplate> result2;
  private boolean requiresHeat = false;
  private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();
  private @Nullable String group;

  private DraftChamberRecipeBuilder(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result1, Optional<ItemStackTemplate> result2){
    this.items = items;
    this.category = category;
    this.result1 = result1;
    this.result2 = result2;
  }
  public static DraftChamberRecipeBuilder reaction(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result){
    return new DraftChamberRecipeBuilder(items, category, result, Optional.empty());
  }
  public static DraftChamberRecipeBuilder reaction(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result1, ItemStackTemplate result2){
    return new DraftChamberRecipeBuilder(items, category, result1, Optional.of(result2));
  }

  public DraftChamberRecipeBuilder addIngredient(IngredientWithCount ingredient){
    this.ingredients.add(ingredient);
    if(this.ingredients.size() > 2)throw new IllegalStateException();
    return this;
  }
  public DraftChamberRecipeBuilder addIngredients(IngredientWithCount... ingredient){
    for(IngredientWithCount i : ingredient){
      this.addIngredient(i);
    }
    return this;
  }
  public DraftChamberRecipeBuilder addTag(TagKey<Item> tag, int count) {
    return this.addIngredient(new IngredientWithCount(Ingredient.of(this.items.getOrThrow(tag)), count));
  }
  public DraftChamberRecipeBuilder requiresHeat() {
    this.requiresHeat = true;
    return this;
  }
  public DraftChamberRecipeBuilder catalyst(Ingredient catalyst) {
    this.catalyst = Optional.of(catalyst);
    return this;
  }

  @Override
  public @Nullable ResourceKey<Recipe<?>> defaultId() {
    ResourceKey<Recipe<?>> original = RecipeBuilder.getDefaultRecipeId(this.result1);
    Identifier id = original.identifier();
    return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(id.getNamespace(), "draft_chambers/"+id.getPath()));
  }

  @Override
  public RecipeBuilder group(@Nullable String group) {
    this.group = group;
    return this;
  }

  @Override
  public void save(RecipeOutput output, ResourceKey<Recipe<?>> key) {
    DraftChamberRecipe recipe = new DraftChamberRecipe(RecipeBuilder.createCraftingCommonInfo(true), ingredients, catalyst, requiresHeat, result1, result2, group);
    output.accept(key, recipe, this.advancementBuilder.build(output, key, category));
  }

  @Override
  public RecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
    this.advancementBuilder.unlockedBy(name, criterion);
    return this;
  }
}
