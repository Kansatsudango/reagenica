package kandango.reagenica.client.screen;

import kandango.reagenica.client.screen.recipebook.DraftChamberRecipeBookComponent;
import kandango.reagenica.menu.DraftChamberMenu;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class DraftChamberScreen extends ReagenicaRecipeBookScreen<DraftChamberMenu> {
  public DraftChamberScreen(DraftChamberMenu menu, Inventory inv, Component title) {
    super(Identifier.fromNamespaceAndPath("reagenica", "textures/gui/draft_chamber.png"), new DraftChamberRecipeBookComponent(menu), menu, inv, title);
  }

  @Override
  protected ScreenPosition getRecipeBookButtonPosition() {
    return new ScreenPosition(leftPos+143, topPos+29);
  }
}