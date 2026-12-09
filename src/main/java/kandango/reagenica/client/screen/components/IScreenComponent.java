package kandango.reagenica.client.screen.components;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public interface IScreenComponent {
  public void render(GuiGraphicsExtractor graphics, float partialTicks, int mouseX, int mouseY, int topPos, int leftPos);
  public void tooltip(GuiGraphicsExtractor graphics, int mouseX, int mouseY, int topPos, int leftPos, Font font);

  default boolean isMouseOver(int x, int y, int width, int height, int mouseX, int mouseY){
    return mouseX >= x && mouseX < x + width && mouseY >= y && mouseY < y + height;
  }
}