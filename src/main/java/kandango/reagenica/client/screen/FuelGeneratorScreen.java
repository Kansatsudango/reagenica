package kandango.reagenica.client.screen;

import kandango.reagenica.blockentity.FuelGeneratorBlockEntity;
import kandango.reagenica.client.screen.components.ArrowComponent;
import kandango.reagenica.client.screen.components.EnergyComponent;
import kandango.reagenica.client.screen.components.FireComponent;
import kandango.reagenica.menu.FuelGeneratorMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class FuelGeneratorScreen extends ReagenicaScreen<FuelGeneratorMenu> {
  public FuelGeneratorScreen(FuelGeneratorMenu menu, Inventory inv, Component title) {
    super(Identifier.fromNamespaceAndPath("reagenica", "textures/gui/container/fuel_generator.png"), menu, inv, title);
    addComponent(new ArrowComponent(menu::getProgress, menu::getMaxBurnTime, 80, 34, texture()));
    addComponent(new FireComponent(menu::getBurnTime, menu::getMaxBurnTime, 56, 25, texture()));
    addComponent(new EnergyComponent(menu::getEnergy, FuelGeneratorBlockEntity::getMaxStoreEnergy, 133, 37, texture()));
  }
}