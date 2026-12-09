package kandango.reagenica.client.screen.components;

import java.util.function.Supplier;

import kandango.reagenica.util.ChemiMath;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public class FireComponent implements IScreenComponent{
  private final int x;
  private final int y;
  private final int fx;
  private final int fy;
  private final Supplier<Integer> progress;
  private final Supplier<Integer> max;
  private final Identifier texture;
  private final int texture_x;
  private final int texture_y;

  public FireComponent(Supplier<Integer> progress, Supplier<Integer> maxProgress, int x, int y, Identifier texture){
    this(progress, maxProgress, x, y, 176, 0, texture, 256, 256);
  }
  public FireComponent(Supplier<Integer> progress, Supplier<Integer> maxProgress, int x, int y, int fx, int fy, Identifier texture, int tx_x, int tx_y){
    this.progress=progress;
    this.max = maxProgress;
    this.x=x;
    this.y=y;
    this.fx=fx;
    this.fy=fy;
    this.texture = texture;
    this.texture_x = tx_x;
    this.texture_y = tx_y;
  }

  @Override
  public void render(GuiGraphicsExtractor graphics, float partialTicks, int mouseX, int mouseY, int topPos, int leftPos) {
    int fireheight = fireHeight(progress.get(), max.get());
    graphics.blit(RenderPipelines.GUI_TEXTURED, texture, leftPos+x, topPos+y+14-fireheight, fx, fy+14-fireheight, 14, fireheight, texture_x, texture_y);
  }
  private static int fireHeight(int remain, int max){
    if(remain==0){
      return 0;
    }else if(max<=0 || remain>max){// should not reach though
      return 14;
    }else{
      int h = ChemiMath.ceilDiv(12*remain,max);
      return Math.min(h+1, 14);
    }
  }

  @Override
  public void tooltip(GuiGraphicsExtractor graphics, int mouseX, int mouseY, int topPos, int leftPos, Font font) {
  }
  
}

