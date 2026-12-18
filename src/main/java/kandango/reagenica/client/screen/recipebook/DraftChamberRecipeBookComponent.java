package kandango.reagenica.client.screen.recipebook;

import java.util.List;
import java.util.Optional;

import kandango.reagenica.menu.DraftChamberMenu;
import kandango.reagenica.recipe.DraftChamberRecipeDisplay;
import kandango.reagenica.registries.ReagenicaItems;
import kandango.reagenica.registries.ReagenicaRecipeBookCategories;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.screens.recipebook.GhostSlots;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.entity.player.StackedItemContents;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.display.RecipeDisplay;

public class DraftChamberRecipeBookComponent extends RecipeBookComponent<DraftChamberMenu>{
  private static final WidgetSprites FILTER_BUTTON_SPRITES = new WidgetSprites(Identifier.withDefaultNamespace("recipe_book/filter_enabled"), Identifier.withDefaultNamespace("recipe_book/filter_disabled"), Identifier.withDefaultNamespace("recipe_book/filter_enabled_highlighted"), Identifier.withDefaultNamespace("recipe_book/filter_disabled_highlighted"));
  private static final Component ONLY_CRAFTABLES_TOOLTIP = Component.translatable("gui.recipebook.toggleRecipes.craftable");

  public DraftChamberRecipeBookComponent(DraftChamberMenu menu) {
    super(menu, List.of(new TabInfo(new ItemStack(ReagenicaItems.HYDROCHLORIC_ACID.item().get()), Optional.empty(), ReagenicaRecipeBookCategories.DRAFT_CHAMBER.get())));
  }

  @Override
  protected void fillGhostRecipe(GhostSlots ghostSlots, RecipeDisplay recipe, ContextMap context) {
    if(recipe instanceof DraftChamberRecipeDisplay display){
      List<Slot> inputSlots = menu.inputSlots().toList();
      int countLimit = Math.min(inputSlots.size(), display.ingredients().size());
      for(int i=0; i<countLimit; i++){
        ghostSlots.setInput(inputSlots.get(i), context, display.ingredients().get(i));
      }
      ghostSlots.setInput(menu.heatSlot(), context, display.heat());
      display.catalyst().ifPresent(catalyst -> ghostSlots.setInput(menu.catalystSlot(), context, catalyst));
      ghostSlots.setResult(menu.primaryOutputSlot(), context, display.result());
      display.result2().ifPresent(r2 -> ghostSlots.setResult(menu.subOutputSlot(), context, r2));
    }
  }

  @Override
  protected WidgetSprites getFilterButtonTextures() {
    return FILTER_BUTTON_SPRITES;
  }

  @Override
  protected Component getRecipeFilterName() {
    return ONLY_CRAFTABLES_TOOLTIP;
  }

  @Override
  protected boolean isCraftingSlot(Slot slot) {
    return menu.isInputSlot(slot);
  }

  @Override
  protected void selectMatchingRecipes(RecipeCollection collection, StackedItemContents contents) {
    collection.selectRecipes(contents, _ -> true);
  }
  
}
