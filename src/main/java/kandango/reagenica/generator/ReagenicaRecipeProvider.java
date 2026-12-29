package kandango.reagenica.generator;

import kandango.reagenica.generator.recipebuilder.CookingRecipeBuilder;
import kandango.reagenica.generator.recipebuilder.CrusherRecipeBuilder;
import kandango.reagenica.generator.recipebuilder.DraftChamberRecipeBuilder;
import kandango.reagenica.generator.recipebuilder.HeatFurnaceRecipeBuilder;
import kandango.reagenica.recipe.io.IngredientWithCount;
import kandango.reagenica.registries.ReagenicaBlocks.ReagenicaBlockData;
import kandango.reagenica.registries.ReagenicaFluids.ReagenicaFluidData;
import kandango.reagenica.registries.ReagenicaFluids;
import kandango.reagenica.registries.ReagenicaItems;
import kandango.reagenica.registries.ReagenicaTags;
import kandango.reagenica.registries.ReagenicaItems.ReagenicaItemData;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.neoforged.neoforge.fluids.crafting.FluidIngredient;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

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
  protected ItemStackTemplate testtube(int count){
    return item(TESTTUBE, count);
  }
  protected IngredientWithCount itesttube(int count){
    return single(TESTTUBE, count);
  }
  protected FluidStackTemplate fluid(Fluid fluid, int amount){
    return new FluidStackTemplate(fluid, amount);
  } 
  protected FluidStackTemplate fluid(ReagenicaFluidData<?> fluid, int amount){
    return new FluidStackTemplate(fluid.fluid().getDelegate(), amount);
  }
  protected SizedFluidIngredient fluidIng(Fluid fluid, int amount){
    return new SizedFluidIngredient(FluidIngredient.of(fluid), amount);
  }
  protected SizedFluidIngredient fluidIng(ReagenicaFluidData<?> fluid, int amount){
    return new SizedFluidIngredient(FluidIngredient.of(fluid.fluid().getDelegate().value()), amount);
  }

  @Override
  protected void buildRecipes() {
    cookingRecipes();
    reactionRecipes();
    crusherRecipes();
    heatFurnaceRecipes();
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
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(ADIPAMIDE), testtube(1))
      .addIngredients(single(ADIPIC_ACID, 1), single(AMMONIA, 1))
      .requiresHeat()
      .unlockedBy("adipic_acid", has(ADIPIC_ACID.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(ADIPIC_ACID), item(NITROUS_OXIDE))
      .addIngredients(single(CYCLOHEXANE, 1), single(NITRIC_ACID, 1))
      .unlockedBy("cyclohexane", has(CYCLOHEXANE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(AGAR), testtube(1))
      .addIngredients(single(WATER, 1), single(KELP, 1))
      .requiresHeat()
      .unlockedBy("kelp", has(KELP))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(AMINOPHENOL), testtube(1))
      .addIngredients(single(NITROPHENOL, 1), single(HYDROCHLORIC_ACID, 1))
      .unlockedBy("nitrophenol", has(NITROPHENOL.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(AMMONIUM_HEXACHLOROIRIDATE), testtube(2))
      .addIngredients(single(IRIDIUM_SOLUTION_NEU, 1), single(AMMONIA, 1))
      .unlockedBy("iridium", has(POWDER_IRIDIUM.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(ANILINIUM_CHLORIDE), testtube(1))
      .addIngredients(single(NITROBENZENE, 1), single(HYDROCHLORIC_ACID, 1))
      .unlockedBy("nitrobenzene", has(NITROBENZENE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(ANILINE), testtube(1))
      .addIngredients(single(ANILINIUM_CHLORIDE, 1), single(SODIUM_HYDROXIDE, 1))
      .unlockedBy("anilinium", has(ANILINIUM_CHLORIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(ANODE_SOLUTION))
      .addIngredients(single(ANODE_SLIME, 1))
      .addTag(ReagenicaTags.STRONG_ACIDS, 1)
      .requiresHeat()
      .unlockedBy("anode_slime", has(ANODE_SLIME.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(AQUA_REGIA, 4))
      .addIngredients(single(HYDROCHLORIC_ACID, 3), single(NITRIC_ACID, 1))
      .unlockedBy("nitric_acid", has(NITRIC_ACID.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(ALUMINIUM_HYDROXIDE), testtube(1))
      .addIngredients(single(POWDER_BAUXITE, 1), single(SODIUM_HYDROXIDE, 1))
      .unlockedBy("bauxite", has(POWDER_BAUXITE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(BENZENE_DISULFONIC), testtube(1))
      .addIngredients(single(BENZENE, 1), single(SULFURIC_ACID, 1))
      .unlockedBy("benzene", has(BENZENE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(BENZENEDIAZONIUM_CHLORIDE), testtube(1))
      .addIngredients(single(ANILINIUM_CHLORIDE, 1), single(NITROUS_ACID, 1))
      .unlockedBy("anilinium", has(ANILINIUM_CHLORIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(BLUE_AZO,2 ))
      .addIngredients(single(BENZENEDIAZONIUM_CHLORIDE, 1), single(RESORCINOL, 1))
      .unlockedBy("bdc", has(BENZENEDIAZONIUM_CHLORIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(CHLORINE), item(WATER))
      .addIngredients(single(HYDROGEN_CHLORIDE, 2))
      .catalyst(single(COPPER_CATALYST))
      .unlockedBy("hcl", has(HYDROGEN_CHLORIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(CHLOROETHYLENE), item(HYDROGEN_CHLORIDE))
      .addIngredients(single(CHLORINE, 1), single(ETHYLENE, 1))
      .unlockedBy("ethylene", has(ETHYLENE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(COPPER_SULFATE))
      .addIngredients(single(COPPER_OXIDE_REAGENT, 1), single(SULFURIC_ACID, 1))
      .unlockedBy("sulfuric_acid", has(SULFURIC_ACID.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(CYCLOHEXANE, 2))
      .addIngredients(single(BENZENE, 1), single(HYDROGEN, 1))
      .catalyst(single(ALUMINIUM_CATALYST))
      .unlockedBy("benzene", has(BENZENE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(DIAMMONIUM_PHOSPHATE, 3))
      .addIngredients(single(PHOSPHORIC_ACID, 1), single(AMMONIA, 2))
      .unlockedBy("ammonia", has(AMMONIA.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(DIMETHYLANILINE), testtube(1))
      .addIngredients(single(ANILINE, 1), single(METHANOL, 1))
      .catalyst(single(ALUMINIUM_CATALYST))
      .unlockedBy("aniline", has(ANILINE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(ETHANOL), testtube(1))
      .addIngredients(single(ETHYLENE, 1), single(DISTILLED_WATER_TUBE, 1))
      .catalyst(single(PHOSPHORIC_ACID_CATALYST))
      .requiresHeat()
      .unlockedBy("ethylene", has(ETHYLENE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(ETHYLENE), testtube(3))
      .addIngredients(single(CRUDE_OIL, 4))
      .requiresHeat()
      .unlockedBy("oil", has(CRUDE_OIL.item()))
      .save(output, path("draft_chambers", "ethylene_oil"));
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(ETHYLENE), testtube(1))
      .addIngredients(single(ETHANOL, 1), single(SULFURIC_ACID, 1))
      .requiresHeat()
      .unlockedBy("ethanol", has(ETHANOL.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(GOLD_SOLUTION))
      .addIngredients(single(POWDER_GOLD_ORE, 4), single(AQUA_REGIA, 1))
      .unlockedBy("powder_gold", has(POWDER_GOLD_ORE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(GREEN_AZO, 2))
      .addIngredients(single(BENZENEDIAZONIUM_CHLORIDE, 1), single(AMINOPHENOL, 1))
      .unlockedBy("bdc", has(BENZENEDIAZONIUM_CHLORIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(HEXAMETHYLENE_DIAMINE), testtube(1))
      .addIngredients(single(ADIPAMIDE, 1), single(HYDROGEN, 1))
      .requiresHeat()
      .unlockedBy("adipamide", has(ADIPAMIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(HYDROCHLORIC_ACID), testtube(1))
      .addIngredients(single(HYDROGEN_CHLORIDE, 1), single(WATER, 1))
      .unlockedBy("hcl", has(HYDROGEN_CHLORIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(HYDROCHLORIC_ACID, 2))
      .addIngredients(single(HYDROGEN_CHLORIDE, 1), single(DISTILLED_WATER_TUBE, 1))
      .unlockedBy("hcl", has(HYDROGEN_CHLORIDE.item()))
      .save(output, path("draft_chamber", "hydrochloric_acid_pure"));
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(HYDROGEN_CHLORIDE, 1))
      .addIngredients(single(SALT, 1), single(SULFURIC_ACID, 1))
      .unlockedBy("sulfuric_acid", has(SULFURIC_ACID.item()))
      .save(output, path("draft_chamber", "hydrogen_chloride_another"));
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(HYDROGEN_CHLORIDE, 2))
      .addIngredients(single(CHLORINE, 1), single(HYDROGEN, 1))
      .catalyst(single(UV_LAMP))
      .unlockedBy("chlorine", has(CHLORINE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(IRIDIUM_DIOXIDE))
      .addIngredients(single(AMMONIUM_HEXACHLOROIRIDATE, 1))
      .requiresHeat()
      .unlockedBy("iridium", has(POWDER_IRIDIUM.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(IRIDIUM_SOLUTION_NEU), testtube(1))
      .addIngredients(single(IRIDIUM_SOLUTION, 1), single(HYDROCHLORIC_ACID, 1))
      .unlockedBy("iridium", has(POWDER_IRIDIUM.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(IRIDIUM_SOLUTION))
      .addIngredients(single(POWDER_IRIDIUM, 1), single(SODIUM_PEROXIDE_MELT, 1))
      .unlockedBy("iridium", has(POWDER_IRIDIUM.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(METHANOL))
      .addIngredients(single(CHARCOAL, 1), single(TESTTUBE, 1))
      .requiresHeat()
      .unlockedBy("charcoal", has(CHARCOAL))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(MIXED_ACID, 4))
      .addIngredients(single(SULFURIC_ACID, 3), single(NITRIC_ACID, 1))
      .unlockedBy("nitric_acid", has(NITRIC_ACID.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(NITRIC_ACID), item(NITROGEN_MONOXIDE))
      .addIngredients(single(NITROGEN_DIOXIDE, 2), single(DISTILLED_WATER_TUBE, 1))
      .unlockedBy("no2", has(NITROGEN_DIOXIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(NITROANILINE), testtube(1))
      .addIngredients(single(ANILINE, 1), single(MIXED_ACID, 1))
      .unlockedBy("mixed_acid", has(MIXED_ACID.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(NITROBENZENE, 2), testtube(1))
      .addIngredients(single(BENZENE, 1), single(MIXED_ACID, 1))
      .unlockedBy("mixed_acid", has(MIXED_ACID.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(NITROGEN_DIOXIDE), testtube(1))
      .addIngredients(single(AMMONIA, 1), single(OXYGEN, 1))
      .requiresHeat()
      .catalyst(single(PLATINUM_CATALYST))
      .unlockedBy("ammonia", has(AMMONIA.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(NITROPHENOL), testtube(1))
      .addIngredients(single(PHENOL, 1), single(MIXED_ACID, 1))
      .unlockedBy("mixed_acid", has(MIXED_ACID.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(NITROUS_ACID, 2))
      .addIngredients(single(NITRIC_ACID, 1), single(NITROGEN_MONOXIDE, 1))
      .unlockedBy("nitric_acid", has(NITRIC_ACID.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(NYLON_PELLET), testtube(2))
      .addIngredients(single(ADIPIC_ACID, 1), single(HEXAMETHYLENE_DIAMINE, 1))
      .unlockedBy("adipic_acid", has(ADIPIC_ACID.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(ORANGE_AZO, 2))
      .addIngredients(single(BENZENEDIAZONIUM_CHLORIDE, 1), single(PHENOL, 1))
      .unlockedBy("bdc", has(BENZENEDIAZONIUM_CHLORIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(PHENOL), item(NITROGEN))
      .addIngredients(single(BENZENEDIAZONIUM_CHLORIDE, 1), single(DISTILLED_WATER_TUBE, 1))
      .unlockedBy("bdc", has(BENZENEDIAZONIUM_CHLORIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(PHOSPHORIC_ACID), item(CALCIUM_SULFATE, 4))
      .addIngredients(single(POWDER_APATITE, 4), single(SULFURIC_ACID, 1))
      .unlockedBy("apatite", has(POWDER_APATITE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(POLYETHYLENE, 4), testtube(1))
      .addIngredients(single(ETHYLENE, 1))
      .catalyst(single(COPPER_CATALYST))
      .unlockedBy("ethylene", has(ETHYLENE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(POLYETHYLENE, 8), testtube(1))
      .addIngredients(single(ETHYLENE, 1))
      .catalyst(single(ALUMINIUM_CATALYST))
      .unlockedBy("ethylene", has(ETHYLENE.item()))
      .save(output, path("draft_chamber", "polyethylene_high"));
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(PURPLE_AZO, 2))
      .addIngredients(single(BENZENEDIAZONIUM_CHLORIDE, 1), single(NITROANILINE, 1))
      .unlockedBy("bdc", has(BENZENEDIAZONIUM_CHLORIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(PVC, 4), testtube(1))
      .addIngredients(single(CHLOROETHYLENE, 1))
      .catalyst(single(COPPER_CATALYST))
      .unlockedBy("chloroethylene", has(CHLOROETHYLENE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(PVC, 4), testtube(1))
      .addIngredients(single(CHLOROETHYLENE, 1))
      .catalyst(single(ALUMINIUM_CATALYST))
      .unlockedBy("chloroethylene", has(CHLOROETHYLENE.item()))
      .save(output, path("draft_chamber", "pvc_high"));
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(RED_AZO, 2))
      .addIngredients(single(BENZENEDIAZONIUM_CHLORIDE, 1), single(DIMETHYLANILINE, 1))
      .unlockedBy("bdc", has(BENZENEDIAZONIUM_CHLORIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(RESORCINOL), item(SODIUM_SULFATE))
      .addIngredients(single(BENZENE_DISULFONIC, 1), single(SODIUM_HYDROXIDE, 1))
      .unlockedBy("bds", has(BENZENE_DISULFONIC.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(SALT_WATER))
      .addIngredients(single(SALT, 1), single(WATER, 1))
      .unlockedBy("salt", has(SALT.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(SLAG_SOLUTION))
      .addIngredients(single(SLAG, 4))
      .addTag(ReagenicaTags.STRONG_ACIDS, 1)
      .requiresHeat()
      .unlockedBy("slag", has(SLAG.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(SODIUM_NITRITE), testtube(2))
      .addIngredients(single(NITROUS_ACID, 1), single(SODIUM_HYDROXIDE, 1))
      .unlockedBy("nitrous_acid", has(NITROUS_ACID.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(SODIUM_PEROXIDE_MELT))
      .addIngredients(single(SODIUM_PEROXIDE, 1), single(TESTTUBE, 1))
      .requiresHeat()
      .unlockedBy("sodium_peroxide", has(SODIUM_PEROXIDE.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(SODIUM_PEROXIDE), testtube(1))
      .addIngredients(single(OXYGEN, 1), single(SODIUM_INGOT, 1))
      .requiresHeat()
      .unlockedBy("sodium", has(SODIUM_INGOT.item()))
      .save(output);
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(SULFURIC_ACID, 1), item(IRON_NUGGET, 1))
      .addIngredients(single(WATER, 1), single(RAW_CHALCOPYRITE, 1))
      .requiresHeat()
      .unlockedBy("chalcopyrite", has(RAW_CHALCOPYRITE.item()))
      .save(output, path("draft_chamber", "sulfuric_acid_ch"));
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(SULFURIC_ACID, 1))
      .addIngredients(single(WATER, 1), single(COAL, 1))
      .requiresHeat()
      .unlockedBy("coal", has(COAL))
      .save(output, path("draft_chamber", "sulfuric_acid_co"));
    DraftChamberRecipeBuilder.reaction(items, RecipeCategory.MISC, item(YELLOW_AZO, 2))
      .addIngredients(single(BENZENEDIAZONIUM_CHLORIDE, 1), single(ANILINE, 1))
      .unlockedBy("bdc", has(BENZENEDIAZONIUM_CHLORIDE.item()))
      .save(output);
  }
  private void crusherRecipes(){
    CrusherRecipeBuilder.crusher(items, RecipeCategory.MISC, item(POWDER_APATITE))
      .ingredient(single(RAW_APATITE))
      .unlockedBy("apatite", has(RAW_APATITE.item()))
      .save(output);
    CrusherRecipeBuilder.crusher(items, RecipeCategory.MISC, item(POWDER_BAUXITE))
      .ingredient(single(RAW_BAUXITE))
      .unlockedBy("bauxite", has(RAW_BAUXITE.item()))
      .save(output);
    CrusherRecipeBuilder.crusher(items, RecipeCategory.MISC, item(POWDER_CHALCOPYRITE))
      .ingredient(single(RAW_CHALCOPYRITE))
      .unlockedBy("chalcopyrite", has(RAW_CHALCOPYRITE.item()))
      .save(output);
    CrusherRecipeBuilder.crusher(items, RecipeCategory.MISC, item(POWDER_CRYOLITE))
      .ingredient(single(CRYOLITE))
      .unlockedBy("apatite", has(RAW_APATITE.item()))
      .save(output);
    CrusherRecipeBuilder.crusher(items, RecipeCategory.MISC, item(POWDER_GOLD_ORE))
      .ingredient(single(RAW_GOLD))
      .unlockedBy("gold", has(RAW_GOLD))
      .save(output);
    CrusherRecipeBuilder.crusher(items, RecipeCategory.MISC, item(GRAVEL))
      .ingredient(single(COBBLESTONE))
      .unlockedBy("cobblestone", has(COBBLESTONE))
      .save(output);
    CrusherRecipeBuilder.crusher(items, RecipeCategory.MISC, item(POWDER_IRIDIUM))
      .ingredient(single(RAW_IRIDIUM))
      .unlockedBy("iridium", has(RAW_IRIDIUM.item()))
      .save(output);
    CrusherRecipeBuilder.crusher(items, RecipeCategory.MISC, item(POWDER_IRON_ORE, 2))
      .ingredient(single(RAW_IRON))
      .unlockedBy("iron", has(RAW_IRON))
      .save(output);
    CrusherRecipeBuilder.crusher(items, RecipeCategory.MISC, item(POWDER_LEAD, 2))
      .ingredient(single(RAW_LEAD))
      .unlockedBy("lead", has(RAW_LEAD.item()))
      .save(output);
    CrusherRecipeBuilder.crusher(items, RecipeCategory.MISC, item(SAND))
      .ingredient(single(GRAVEL))
      .unlockedBy("gravel", has(GRAVEL))
      .save(output);
    CrusherRecipeBuilder.crusher(items, RecipeCategory.MISC, item(WOOD_CHIPS))
      .addTag(ItemTags.PLANKS)
      .unlockedBy("planks", has(ItemTags.PLANKS))
      .save(output);
  }
  private void heatFurnaceRecipes(){
    HeatFurnaceRecipeBuilder.furnace(items, RecipeCategory.MISC)
      .ingredient(single(ALUMINA_WITH_CRYOLITE))
      .resultFluid(fluid(ReagenicaFluids.ALUMINA_MELT, 100))
      .unlockedBy("alumina_cryolite", has(ALUMINA_WITH_CRYOLITE.item()))
      .save(output);
    HeatFurnaceRecipeBuilder.furnace(items, RecipeCategory.MISC)
      .ingredient(single(POWDER_CHALCOPYRITE))
      .result(item(IRON_OXIDE)).byproduct(item(COPPER_OXIDE))
      .fluidIngredient(fluidIng(Fluids.WATER, 100))
      .resultFluid(fluid(ReagenicaFluids.SULFURIC_ACID, 100))
      .unlockedBy("powder_chalcopyrite", has(POWDER_CHALCOPYRITE.item()))
      .save(output, path("heat_furnace", "chalcopyrite_oxide"));
    HeatFurnaceRecipeBuilder.furnace(items, RecipeCategory.MISC)
      .ingredient(single(COPPER_INGOT))
      .result(item(COPPER_OXIDE))
      .unlockedBy("copper", has(COPPER_INGOT))
      .save(output);
    HeatFurnaceRecipeBuilder.furnace(items, RecipeCategory.MISC)
      .ingredient(single(POWDER_IRON_ORE))
      .result(item(IRON_OXIDE))
      .unlockedBy("iron", has(POWDER_IRON_ORE.item()))
      .save(output);
    HeatFurnaceRecipeBuilder.furnace(items, RecipeCategory.MISC)
      .ingredient(single(POWDER_LEAD))
      .result(item(LEAD_OXIDE)).byproduct(item(URANIUM_NUGGET))
      .fluidIngredient(fluidIng(Fluids.WATER, 100))
      .resultFluid(fluid(ReagenicaFluids.SULFURIC_ACID, 100))
      .unlockedBy("powder_lead", has(POWDER_LEAD.item()))
      .save(output);
    HeatFurnaceRecipeBuilder.furnace(items, RecipeCategory.MISC)
      .ingredient(single(SALT))
      .resultFluid(fluid(ReagenicaFluids.SODIUM_CHLORIDE_MELT, 100))
      .unlockedBy("salt", has(SALT.item()))
      .save(output);
    HeatFurnaceRecipeBuilder.furnace(items, RecipeCategory.MISC)
      .ingredient(single(ReagenicaItems.SULFUR))
      .fluidIngredient(fluidIng(Fluids.WATER, 100))
      .resultFluid(fluid(ReagenicaFluids.SULFURIC_ACID, 100))
      .unlockedBy("sulfur", has(ReagenicaItems.SULFUR.item()))
      .save(output);
  }
  private ResourceKey<Recipe<?>> path(String category, String name){
    return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath("reagenica", category + "/" + name));
  }
}
