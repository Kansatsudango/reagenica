package kandango.reagenica.generator.recipebuilder;

import java.util.Optional;

import javax.annotation.Nullable;

import kandango.reagenica.recipe.HeatFurnaceRecipe;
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
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

public class HeatFurnaceRecipeBuilder implements RecipeBuilder{
  private final HolderGetter<Item> items;
  private Ingredient ingredient = null;
  private SizedFluidIngredient fluidIngredient;
  private final RecipeCategory category;
  private ItemStackTemplate result;
  private ItemStackTemplate byproduct;
  private FluidStackTemplate resultFluid;
  private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();
  private @Nullable String group;

  private HeatFurnaceRecipeBuilder(HolderGetter<Item> items, RecipeCategory category){
    this.items = items;
    this.category = category;
  }
  public static HeatFurnaceRecipeBuilder furnace(HolderGetter<Item> items, RecipeCategory category){
    return new HeatFurnaceRecipeBuilder(items, category);
  }

  public HeatFurnaceRecipeBuilder ingredient(Ingredient ingredient){
    if(this.ingredient != null)throw new IllegalStateException("Ingredient is already setted");
    this.ingredient = ingredient;
    return this;
  }
  public HeatFurnaceRecipeBuilder ingredient(TagKey<Item> tag) {
    return this.ingredient(Ingredient.of(this.items.getOrThrow(tag)));
  }
  public HeatFurnaceRecipeBuilder fluidIngredient(SizedFluidIngredient fluid){
    if(this.fluidIngredient != null) throw new IllegalStateException("Fluid Ingredient is already setted");
    this.fluidIngredient = fluid;
    return this;
  }
  public HeatFurnaceRecipeBuilder result(ItemStackTemplate stack){
    if(this.result != null) throw new IllegalStateException("Result Item is already setted");
    this.result = stack;
    return this;
  }
  public HeatFurnaceRecipeBuilder resultFluid(FluidStackTemplate stack){
    if(this.resultFluid != null) throw new IllegalStateException("Result Fluid is already setted");
    this.resultFluid = stack;
    return this;
  }
  public HeatFurnaceRecipeBuilder byproduct(ItemStackTemplate item){
    if(this.byproduct != null)throw new IllegalStateException("Byproduct is already setted");
    this.byproduct = item;
    return this;
  }

  @Override
  public @Nullable ResourceKey<Recipe<?>> defaultId() {
    Identifier id = 
      Optional.ofNullable(result)
        .map(RecipeBuilder::getDefaultRecipeId)
        .map(ResourceKey::identifier)
        .orElseGet(() -> Identifier.tryParse(resultFluid.fluid().getRegisteredName()));
    return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(id.getNamespace(), "heat_furnace/"+id.getPath()));
  }

  @Override
  public RecipeBuilder group(@Nullable String group) {
    this.group = group;
    return this;
  }

  @Override
  public void save(RecipeOutput output, ResourceKey<Recipe<?>> key) {
    if(ingredient==null)throw new IllegalStateException("Ingredient was empty");
    HeatFurnaceRecipe recipe = new HeatFurnaceRecipe(RecipeBuilder.createCraftingCommonInfo(true), ingredient, Optional.ofNullable(result), Optional.ofNullable(byproduct), Optional.ofNullable(fluidIngredient), Optional.ofNullable(resultFluid));
    output.accept(key, recipe, this.advancementBuilder.build(output, key, category));
  }

  @Override
  public RecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
    this.advancementBuilder.unlockedBy(name, criterion);
    return this;
  }
}
