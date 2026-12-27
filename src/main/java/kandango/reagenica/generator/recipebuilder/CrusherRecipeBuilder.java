package kandango.reagenica.generator.recipebuilder;

import javax.annotation.Nullable;

import kandango.reagenica.recipe.CrusherRecipe;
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

public class CrusherRecipeBuilder implements RecipeBuilder{
  private final HolderGetter<Item> items;
  private Ingredient ingredient = null;
  private final RecipeCategory category;
  private final ItemStackTemplate result;
  private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();
  private @Nullable String group;

  private CrusherRecipeBuilder(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result){
    this.items = items;
    this.category = category;
    this.result = result;
  }
  public static CrusherRecipeBuilder crusher(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result){
    return new CrusherRecipeBuilder(items, category, result);
  }

  public CrusherRecipeBuilder ingredient(Ingredient ingredient){
    if(this.ingredient != null)throw new IllegalStateException("Ingredient is already setted");
    this.ingredient = ingredient;
    return this;
  }
  public CrusherRecipeBuilder addTag(TagKey<Item> tag) {
    return this.ingredient(Ingredient.of(this.items.getOrThrow(tag)));
  }

  @Override
  public @Nullable ResourceKey<Recipe<?>> defaultId() {
    ResourceKey<Recipe<?>> original = RecipeBuilder.getDefaultRecipeId(this.result);
    Identifier id = original.identifier();
    return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(id.getNamespace(), "crusher/"+id.getPath()));
  }

  @Override
  public RecipeBuilder group(@Nullable String group) {
    this.group = group;
    return this;
  }

  @Override
  public void save(RecipeOutput output, ResourceKey<Recipe<?>> key) {
    if(ingredient==null)throw new IllegalStateException("Ingredient was empty");
    CrusherRecipe recipe = new CrusherRecipe(RecipeBuilder.createCraftingCommonInfo(true), ingredient, result);
    output.accept(key, recipe, this.advancementBuilder.build(output, key, category));
  }

  @Override
  public RecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
    this.advancementBuilder.unlockedBy(name, criterion);
    return this;
  }
}
