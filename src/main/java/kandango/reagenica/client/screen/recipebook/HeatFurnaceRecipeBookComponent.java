package kandango.reagenica.client.screen.recipebook;

import java.util.List;
import java.util.Optional;

import kandango.reagenica.menu.HeatFurnaceMenu;
import kandango.reagenica.recipe.HeatFurnaceRecipeDisplay;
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

public class HeatFurnaceRecipeBookComponent extends RecipeBookComponent<HeatFurnaceMenu>{
  private static final WidgetSprites FILTER_BUTTON_SPRITES = new WidgetSprites(Identifier.withDefaultNamespace("recipe_book/filter_enabled"), Identifier.withDefaultNamespace("recipe_book/filter_disabled"), Identifier.withDefaultNamespace("recipe_book/filter_enabled_highlighted"), Identifier.withDefaultNamespace("recipe_book/filter_disabled_highlighted"));
  private static final Component ONLY_CRAFTABLES_TOOLTIP = Component.translatable("gui.recipebook.toggleRecipes.craftable");

  public HeatFurnaceRecipeBookComponent(HeatFurnaceMenu menu) {
    super(menu, List.of(new TabInfo(new ItemStack(ReagenicaItems.LEAD_INGOT.item().get()), Optional.empty(), ReagenicaRecipeBookCategories.HEAT_FURNACE.get())));
  }

  @Override
  protected void fillGhostRecipe(GhostSlots ghostSlots, RecipeDisplay recipe, ContextMap context) {
    if(recipe instanceof HeatFurnaceRecipeDisplay display){
      Slot inputSlot = menu.inputSlots().findFirst().orElseThrow();
      ghostSlots.setInput(inputSlot, context, display.ingredient());
      display.mayResult().ifPresent(d -> ghostSlots.setResult(menu.outputSlot(), context, d));
      display.byproduct().ifPresent(d -> ghostSlots.setResult(menu.byproductSlot(), context, d));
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
    return slot.getSlotIndex() == 0;
  }

  @Override
  protected void selectMatchingRecipes(RecipeCollection collection, StackedItemContents contents) {
    collection.selectRecipes(contents, _ -> true);
  }
  
}
