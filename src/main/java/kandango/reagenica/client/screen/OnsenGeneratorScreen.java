package kandango.reagenica.client.screen;

import kandango.reagenica.client.screen.components.TankComponent;
import kandango.reagenica.menu.OnsenGeneratorMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class OnsenGeneratorScreen extends ReagenicaScreen<OnsenGeneratorMenu>{
  public OnsenGeneratorScreen(OnsenGeneratorMenu menu, Inventory inventory, Component title) {
    super(Identifier.fromNamespaceAndPath("reagenica", "textures/gui/container/tank.png"), menu, inventory, title);
    addComponent(new TankComponent(menu::getFluidStackInTank, 8000, 62, 18));
  }
  
}
