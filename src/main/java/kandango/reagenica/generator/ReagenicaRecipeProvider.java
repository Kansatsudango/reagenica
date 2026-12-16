package kandango.reagenica.generator;

import kandango.reagenica.generator.recipebuilder.CookingRecipeBuilder;
import kandango.reagenica.generator.recipebuilder.DraftChamberRecipeBuilder;
import kandango.reagenica.recipe.io.IngredientWithCount;
import kandango.reagenica.registries.ReagenicaBlocks.ReagenicaBlockData;
import kandango.reagenica.registries.ReagenicaTags;
import kandango.reagenica.registries.ReagenicaItems.ReagenicaItemData;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;

import static kandango.reagenica.registries.ReagenicaItems.*;
import static kandango.reagenica.registries.ReagenicaBlocks.*;
import static net.minecraft.world.item.Items.*;

public class ReagenicaRecipeProvider extends RecipeProvider{
  public ReagenicaRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
    super(recipeOutput, advancementOutput);
  }
  
  protected  ItemStackTemplate item(Item item, int count){
    return new ItemStackTemplate(item, count);
  }
  protected  ItemStackTemplate item(ReagenicaItemData<?> item, int count){
    return new ItemStackTemplate(item.item(), count);
  }
  protected  ItemStackTemplate item(Item item){
    return new ItemStackTemplate(item);
  }
  protected ItemStackTemplate item(ReagenicaItemData<?> item){
    return new ItemStackTemplate(item.item());
  }
  protected Ingredient single(ReagenicaItemData<?> item){
    return Ingredient.of(item.item());
  }
  protected Ingredient single(ReagenicaBlockData<?> block){
    return Ingredient.of(block.item());
  }
  protected Ingredient single(Item item){
    return Ingredient.of(item);
  }
  protected IngredientWithCount single(ReagenicaItemData<?> item, int count){
    return new IngredientWithCount(Ingredient.of(item.item()), count);
  }
  protected IngredientWithCount single(ReagenicaBlockData<?> block, int count){
    return new IngredientWithCount(Ingredient.of(block.item()), count);
  }
  protected IngredientWithCount single(Item item, int count){
    return new IngredientWithCount(Ingredient.of(item), count);
  }
  protected  ItemStackTemplate testtube(int count){
    return item(TESTTUBE, count);
  }
  protected  IngredientWithCount itesttube(int count){
    return single(TESTTUBE, count);
  }

  @Override
  protected void buildRecipes() {
    cookingRecipes();
    reactionRecipes();
  }
  private void cookingRecipes(){
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(APPLE_JAM))
      .addIngredients(single(APPLE), single(SUGAR)).noBowl()
      .unlockedBy("apple", has(APPLE))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(BEANS_SOUP, 2))
      .addIngredients(single(CARROT), single(SOYBEANS), single(SALT))
      .unlockedBy("soybean", has(SOYBEANS.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(BEEF_STEW, 2))
      .addIngredients(single(CARROT), single(POTATO), single(BEEF), single(WINE))
      .addTag(ReagenicaTags.ONIONS).addTag(ReagenicaTags.EDIBLE_MUSHROOMS)
      .unlockedBy("wine", has(WINE.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(CANDIED_FIG, 2))
      .addIngredients(single(SUGAR), single(FIG), single(FRUIT_VINEGAR))
      .unlockedBy("fig", has(FIG.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(CHAWANMUSHI, 2))
      .addIngredients(single(EGG), single(ROASTED_GINKGO), single(CHICKEN), single(SOY_SAUCE), single(MIRIN))
      .addTag(ReagenicaTags.EDIBLE_MUSHROOMS)
      .unlockedBy("ginkgo", has(ROASTED_GINKGO.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(CHICKEN_POTATO, 2))
      .addIngredients(single(CHICKEN), single(POTATO), single(SOY_SAUCE), single(MIRIN))
      .unlockedBy("mirin", has(MIRIN.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(CHICKEN_SAUTE, 2))
      .addIngredients(single(CHICKEN), single(SOY_SAUCE), single(MIRIN))
      .addTag(ReagenicaTags.ONIONS)
      .unlockedBy("mirin", has(MIRIN.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(CHIKUZENNI, 2))
      .addIngredients(single(CARROT), single(CHICKEN), single(SOY_SAUCE), single(MIRIN))
      .addTag(ReagenicaTags.EDIBLE_MUSHROOMS)
      .unlockedBy("mirin", has(MIRIN.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(CORN_SOUP, 2))
      .addIngredients(single(CORN), single(MILK))
      .unlockedBy("corn", has(CORN.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(CREAM_STEW, 2))
      .addIngredients(single(CARROT), single(POTATO), single(CHICKEN), single(MILK))
      .unlockedBy("chicken", has(CHICKEN))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(DANGO_KINAKO, 2))
      .addIngredients(single(RICE_DOUGH), single(ROASTED_SOYBEANS), single(SUGAR), single(STICK)).noBowl()
      .unlockedBy("rice_dough", has(RICE_DOUGH.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(DANGO_MITARASHI, 2))
      .addIngredients(single(RICE_DOUGH), single(SOY_SAUCE), single(MIRIN), single(STICK)).noBowl()
      .unlockedBy("rice_dough", has(RICE_DOUGH.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(DANGO_SANSHOKU, 2))
      .addIngredients(single(RICE_DOUGH), single(SHORT_GRASS), single(CHERRY_LEAVES), single(STICK)).noBowl()
      .unlockedBy("rice_dough", has(RICE_DOUGH.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(FIG_AND_MEAT_SAUTE, 2))
      .addIngredients(single(FIG), single(SALT))
      .addTag(ReagenicaTags.MEATS).addTag(ReagenicaTags.VINEGARS)
      .unlockedBy("fig", has(FIG.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(FIG_JAM))
      .addIngredients(single(FIG), single(SUGAR)).noBowl()
      .unlockedBy("fig", has(FIG.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(GINKGO_GOHAN, 2))
      .addIngredients(single(RICE), single(RICE), single(SOY_SAUCE), single(ROASTED_GINKGO))
      .unlockedBy("roasted_ginkgo", has(ROASTED_GINKGO.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(GOHAN))
      .addIngredients(single(RICE))
      .unlockedBy("rice", has(RICE.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(MAITAKE_SALMON_GOHAN, 2))
      .addIngredients(single(RICE), single(RICE), single(SOY_SAUCE), single(MIRIN), single(SALMON))
      .addTag(ReagenicaTags.EDIBLE_MUSHROOMS)
      .unlockedBy("rice", has(RICE.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(MATSUTAKE_GOHAN, 2))
      .addIngredients(single(RICE), single(RICE), single(SOY_SAUCE), single(MIRIN), single(TRICHOLOMA_MATSUTAKE))
      .unlockedBy("rice", has(RICE.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(MEAT_WINE, 2))
      .addIngredients(single(WINE))
      .addTag(ReagenicaTags.MEATS)
      .unlockedBy("wine", has(WINE.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(MEATSAUCE_PASTA, 2))
      .addIngredients(single(NOODLE), single(TOMATO))
      .addTag(ReagenicaTags.MEATS)
      .unlockedBy("noodle", has(NOODLE.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(MINESTRONE, 2))
      .addIngredients(single(TOMATO), single(TOMATO), single(CARROT), single(POTATO), single(SALT))
      .addTag(ReagenicaTags.ONIONS)
      .unlockedBy("tomato", has(TOMATO.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(MISO_SOUP, 2))
      .addIngredients(single(MISO))
      .addTag(ReagenicaTags.SEAWEEDS)
      .unlockedBy("miso", has(MISO.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(NANBANZUKE, 2))
      .addIngredients(single(COD), single(WHEAT), single(SUGAR), single(CARROT))
      .addTag(ReagenicaTags.ONIONS).addTag(ReagenicaTags.VINEGARS)
      .unlockedBy("cod", has(COD))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(NIKUJAGA, 2))
      .addIngredients(single(CARROT), single(POTATO), single(SOY_SAUCE), single(MIRIN))
      .addTag(ReagenicaTags.ONIONS).addTag(ReagenicaTags.BEEF_OR_PORK)
      .unlockedBy("mirin", has(MIRIN.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(ONION_SOUP, 2))
      .addIngredients(single(CARROT), single(SALT))
      .addTag(ReagenicaTags.ONIONS)
      .unlockedBy("onion", has(ONION.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(OYAKODON, 2))
      .addIngredients(single(EGG), single(CHICKEN), single(SOY_SAUCE), single(MIRIN))
      .unlockedBy("oyakodon", has(MIRIN.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(PIZZA_CORN, 2))
      .addIngredients(single(DOUGH), single(CORN)).noBowl()
      .unlockedBy("corn", has(CORN.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(PIZZA_MARGHERITA, 2))
      .addIngredients(single(DOUGH), single(TOMATO), single(MILK)).noBowl()
      .unlockedBy("tomato", has(TOMATO.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(PORK_MISO, 2))
      .addIngredients(single(PORKCHOP), single(MISO), single(MIRIN))
      .addTag(ReagenicaTags.ONIONS)
      .unlockedBy("miso", has(MISO.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(PORK_ONION, 2))
      .addIngredients(single(PORKCHOP), single(SOY_SAUCE), single(MIRIN))
      .addTag(ReagenicaTags.ONIONS)
      .unlockedBy("mirin", has(MIRIN.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(POT_AU_FEU, 2))
      .addIngredients(single(CARROT), single(POTATO), single(SALT))
      .addTag(ReagenicaTags.ONIONS).addTag(ReagenicaTags.MEATS)
      .unlockedBy("onion", has(ONION.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(SAUSAGE, 4))
      .addIngredients(single(SODIUM_NITRITE_FOOD), single(SALT))
      .addTag(ReagenicaTags.MEATS)
      .unlockedBy("nitrite", has(SODIUM_NITRITE.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(SEASONED_GOHAN, 2))
      .addIngredients(single(RICE), single(RICE), single(SOY_SAUCE), single(MIRIN), single(CARROT), single(CHICKEN))
      .unlockedBy("mirin", has(MIRIN.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(SIMMERED_MIZUNA, 2))
      .addIngredients(single(MIZUNA), single(SOY_SAUCE), single(MIRIN))
      .addTag(ReagenicaTags.EDIBLE_MUSHROOMS)
      .unlockedBy("mizuna", has(MIZUNA.item()))
      .save(output);
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(TOMATO_SOUP, 2))
      .addIngredients(single(TOMATO), single(SALT))
      .unlockedBy("tomato", has(TOMATO.item()))
      .save(output);
  }
  private void reactionRecipes(){
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(ADIPIC_ACID), item(AMMONIA))
      .addIngredients(single(ADIPAMIDE, 1), itesttube(1))
      .unlockedBy("adipamide", has(ADIPAMIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(PHENOL), item(NITROGEN))
      .addIngredients(single(BENZENEDIAZONIUM_CHLORIDE, 1), single(DISTILLED_WATER_TUBE, 1))
      .unlockedBy("bdc", has(BENZENEDIAZONIUM_CHLORIDE.item()))
      .save(output);
  }
}
