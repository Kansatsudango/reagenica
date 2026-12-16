package kandango.reagenica.client.screen;

import kandango.reagenica.client.screen.components.ArrowComponent;
import kandango.reagenica.client.screen.components.FireComponent;
import kandango.reagenica.client.screen.recipebook.CookingRecipeBookComponent;
import kandango.reagenica.menu.CookingPotMenu;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class CookingPotScreen extends ReagenicaRecipeBookScreen<CookingPotMenu> {
  public CookingPotScreen(CookingPotMenu menu, Inventory inv, Component title) {
    super(Identifier.fromNamespaceAndPath("reagenica", "textures/gui/container/cooking_pot.png"), new CookingRecipeBookComponent(menu), menu, inv, title);
    addComponent(new ArrowComponent(menu::getProgress, () -> 200, 89, 31, texture()));
    addComponent(new FireComponent(menu::getBurnTime, menu::getMaxBurnTime, 45, 58, texture()));
  }

  @Override
  protected ScreenPosition getRecipeBookButtonPosition() {
    return new ScreenPosition(leftPos+143, topPos+29);
  }
}