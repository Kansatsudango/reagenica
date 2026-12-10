package kandango.reagenica.generator;

import kandango.reagenica.generator.recipebuilder.CookingRecipeBuilder;
import kandango.reagenica.registries.ReagenicaItems;
import kandango.reagenica.registries.ReagenicaTags;
import kandango.reagenica.registries.ReagenicaItems.ReagenicaItemData;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import static kandango.reagenica.registries.ReagenicaItems.*;

public class ReagenicaRecipeProvider extends RecipeProvider{
  public ReagenicaRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
    super(recipeOutput, advancementOutput);
  }

  @Override
  protected void buildRecipes() {
    CookingRecipeBuilder.cooking(items, RecipeCategory.FOOD, item(ReagenicaItems.NIKUJAGA.item().get(), 2))
        .addIngredients(single(Items.CARROT), single(Items.POTATO), single(SOY_SAUCE), single(MIRIN))
        .addTag(ReagenicaTags.ONIONS).addTag(ReagenicaTags.BEEF_OR_PORK)
        .unlockedBy("mirin", has(MIRIN.item()))
        .save(output);
  }
  
  private ItemStackTemplate item(Item item, int count){
    return new ItemStackTemplate(item, count);
  }
  @SuppressWarnings("unused")
  private ItemStackTemplate item(Item item){
    return new ItemStackTemplate(item);
  }
  private Ingredient single(ReagenicaItemData<?> item){
    return Ingredient.of(item.item());
  }
  private Ingredient single(Item item){
    return Ingredient.of(item);
  }
}
