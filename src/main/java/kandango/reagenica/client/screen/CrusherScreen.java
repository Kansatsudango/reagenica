package kandango.reagenica.client.screen;

import kandango.reagenica.blockentity.CrusherBlockEntity;
import kandango.reagenica.client.screen.components.ArrowComponent;
import kandango.reagenica.client.screen.components.EnergyComponent;
import kandango.reagenica.client.screen.recipebook.CrusherRecipeBookComponent;
import kandango.reagenica.menu.CrusherMenu;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class CrusherScreen extends ReagenicaRecipeBookScreen<CrusherMenu> {
  public CrusherScreen(CrusherMenu menu, Inventory inv, Component title) {
    super(Identifier.fromNamespaceAndPath("reagenica", "textures/gui/container/crusher.png"), new CrusherRecipeBookComponent(menu), menu, inv, title);
    addComponent(new ArrowComponent(menu::getProgress, () -> 200, 80, 34, texture()));
    addComponent(new EnergyComponent(menu::getEnergy, CrusherBlockEntity::getMaxStoreEnergy, 148, 59, texture()));
  }

  @Override
  protected ScreenPosition getRecipeBookButtonPosition() {
    return new ScreenPosition(leftPos+25, topPos+32);
  }
}