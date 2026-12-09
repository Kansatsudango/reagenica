package kandango.reagenica.client.screen;

import java.util.ArrayList;
import java.util.List;

import kandango.reagenica.client.screen.components.ArrowComponent;
import kandango.reagenica.client.screen.components.FireComponent;
import kandango.reagenica.client.screen.components.IScreenComponent;
import kandango.reagenica.menu.CookingPotMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class CookingPotScreen extends AbstractContainerScreen<CookingPotMenu> {
  private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("reagenica", "textures/gui/container/cooking_pot.png");
  private final List<IScreenComponent> components = new ArrayList<>();

  public CookingPotScreen(CookingPotMenu menu,Inventory inv,Component title) {
    super(menu, inv, title, 176, 165);
    this.inventoryLabelY = this.imageHeight - 94;
    this.titleLabelX = 8;
    this.titleLabelY = 6;
    components.add(new ArrowComponent(menu::getProgress, () -> 200, 89, 31, TEXTURE));
    components.add(new FireComponent(menu::getBurnTime, menu::getMaxBurnTime, 45, 58, TEXTURE));
  }

  @Override
  public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
    super.extractBackground(graphics,mouseX,mouseY,partialTick);
    graphics.blit(RenderPipelines.GUI_TEXTURED,TEXTURE,leftPos,topPos,0,0,imageWidth,imageHeight,256,256);
    components.forEach(component -> component.render(graphics, partialTick, mouseX, mouseY, topPos, leftPos));
  }

  @Override
  protected void extractLabels(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
    graphics.text(this.font, this.title, 8, 6, 0xFF404040, false);
  }
}