package kandango.reagenica.client.screen;

import java.util.ArrayList;
import java.util.List;

import kandango.reagenica.client.screen.components.IScreenComponent;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.RecipeBookMenu;

public abstract class ReagenicaRecipeBookScreen<T extends RecipeBookMenu> extends AbstractRecipeBookScreen<T> {
  protected final List<IScreenComponent> components = new ArrayList<>();
  private final Identifier texture;
  public ReagenicaRecipeBookScreen(Identifier texture, RecipeBookComponent<?> recipeBookComponent, T menu, Inventory inventory, Component title) {
    super(menu, recipeBookComponent, inventory, title);
    this.texture = texture;
    this.inventoryLabelY = this.imageHeight - 94;
    this.titleLabelX = 8;
    this.titleLabelY = 6;
  }
  protected void addComponent(IScreenComponent component){
    this.components.add(component);
  }
  protected Identifier texture(){
    return texture;
  }

  @Override
  public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
    super.extractBackground(graphics,mouseX,mouseY,partialTick);
    graphics.blit(RenderPipelines.GUI_TEXTURED,texture,leftPos,topPos,0,0,imageWidth,imageHeight,256,256);
    components.forEach(component -> component.render(graphics, partialTick, mouseX, mouseY, topPos, leftPos));
    components.forEach(component -> component.tooltip(graphics, mouseX, mouseY, topPos, leftPos, font));
  }
}
