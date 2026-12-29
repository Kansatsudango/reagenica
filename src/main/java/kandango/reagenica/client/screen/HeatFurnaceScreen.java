package kandango.reagenica.client.screen;

import kandango.reagenica.blockentity.HeatFurnaceBlockEntity;
import kandango.reagenica.client.screen.components.ArrowComponent;
import kandango.reagenica.client.screen.components.EnergyComponent;
import kandango.reagenica.client.screen.components.FireComponent;
import kandango.reagenica.client.screen.components.TankComponent;
import kandango.reagenica.client.screen.recipebook.HeatFurnaceRecipeBookComponent;
import kandango.reagenica.menu.HeatFurnaceMenu;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class HeatFurnaceScreen extends ReagenicaRecipeBookScreen<HeatFurnaceMenu> {
  public HeatFurnaceScreen(HeatFurnaceMenu menu, Inventory inv, Component title) {
    super(Identifier.fromNamespaceAndPath("reagenica", "textures/gui/container/heat_furnace.png"), new HeatFurnaceRecipeBookComponent(menu), menu, inv, title);
    addComponent(new ArrowComponent(menu::getProgress, () -> HeatFurnaceBlockEntity.MAX_PROGRESS, 79, 23, texture()));
    addComponent(new EnergyComponent(menu::getEnergy, HeatFurnaceBlockEntity::getMaxStoreEnergy, 84, 59, texture()));
    addComponent(new FireComponent(menu::getFuel, menu::getMaxFuel, 56, 42, texture()));
    addComponent(new TankComponent(menu::getInputFluid, 8000, 26, 30));
    addComponent(new TankComponent(menu::getResultFluid, 8000, 135, 30));
  }

  @Override
  protected ScreenPosition getRecipeBookButtonPosition() {
    return new ScreenPosition(leftPos+146, topPos+4);
  }
}