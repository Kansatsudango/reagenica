package kandango.reagenica.client.screen.components;

import java.util.function.Supplier;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class ArrowComponent implements IScreenComponent{
  private final int x;
  private final int y;
  private final Supplier<Integer> progress;
  private final Supplier<Integer> max;
  private final Identifier texture;
  private final int texture_x;
  private final int texture_y;

  public ArrowComponent(Supplier<Integer> progress, Supplier<Integer> maxProgress, int x, int y, Identifier texture){
    this(progress, maxProgress, x, y, texture, 256, 256);
  }
  public ArrowComponent(Supplier<Integer> progress, Supplier<Integer> maxProgress, int x, int y, Identifier texture, int tx_x, int tx_y){
    this.progress=progress;
    this.max = maxProgress;
    this.x=x;
    this.y=y;
    this.texture = texture;
    this.texture_x = tx_x;
    this.texture_y = tx_y;
  }

  @Override
  public void render(GuiGraphicsExtractor graphics, float partialTicks, int mouseX, int mouseY, int topPos, int leftPos) {
    final int prog = progress.get();
    final int maxprog = max.get();
    int arrowlength = Mth.clamp(24*prog/(maxprog!=0 ? maxprog : 1), 0, 24);
    graphics.blit(RenderPipelines.GUI_TEXTURED, texture, leftPos+x, topPos+y, 176, 14, arrowlength, 16, texture_x, texture_y);
  }

  @Override
  public void tooltip(GuiGraphicsExtractor graphics, int mouseX, int mouseY, int topPos, int leftPos, Font font) {
  }
}
