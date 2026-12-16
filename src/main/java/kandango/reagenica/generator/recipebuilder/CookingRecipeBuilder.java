package kandango.reagenica.generator.recipebuilder;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.Nullable;

import kandango.reagenica.recipe.CookingRecipe;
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

public class CookingRecipeBuilder implements RecipeBuilder{
  private final HolderGetter<Item> items;
  private final List<Ingredient> ingredients = new ArrayList<>();
  private final RecipeCategory category;
  private final ItemStackTemplate result;
  private boolean noBowl = false;
  private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();
  private @Nullable String group;

  private CookingRecipeBuilder(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result){
    this.items = items;
    this.category = category;
    this.result = result;
  }
  public static CookingRecipeBuilder cooking(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result){
    return new CookingRecipeBuilder(items, category, result);
  }

  public CookingRecipeBuilder addIngredient(Ingredient ingredient){
    this.ingredients.add(ingredient);
    return this;
  }
  public CookingRecipeBuilder addIngredients(Ingredient... ingredient){
    for(Ingredient i : ingredient){
      this.addIngredient(i);
    }
    return this;
  }
  public CookingRecipeBuilder addTag(TagKey<Item> tag) {
    return this.addIngredient(Ingredient.of(this.items.getOrThrow(tag)));
  }
  public CookingRecipeBuilder noBowl() {
    this.noBowl = true;
    return this;
  }

  @Override
  public @Nullable ResourceKey<Recipe<?>> defaultId() {
    ResourceKey<Recipe<?>> original = RecipeBuilder.getDefaultRecipeId(this.result);
    Identifier id = original.identifier();
    return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(id.getNamespace(), "cooking/"+id.getPath()));
  }

  @Override
  public RecipeBuilder group(@Nullable String group) {
    this.group = group;
    return this;
  }

  @Override
  public void save(RecipeOutput output, ResourceKey<Recipe<?>> key) {
    CookingRecipe recipe = new CookingRecipe(RecipeBuilder.createCraftingCommonInfo(true), ingredients, result, noBowl);
    output.accept(key, recipe, this.advancementBuilder.build(output, key, category));
  }

  @Override
  public RecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
    this.advancementBuilder.unlockedBy(name, criterion);
    return this;
  }
}
