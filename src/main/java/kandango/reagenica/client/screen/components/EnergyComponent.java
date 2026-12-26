package kandango.reagenica.client.screen.components;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;
import kandango.reagenica.util.ChemiMath;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class EnergyComponent implements IScreenComponent{
  private final int x;
  private final int y;
  private final int fx;
  private final int fy;
  private final IntSupplier energy;
  private final IntSupplier max;
  private final Identifier texture;
  private final int texture_x;
  private final int texture_y;

  public EnergyComponent(IntSupplier energy, IntSupplier maxProgress, int x, int y, Identifier texture){
    this(energy, maxProgress, x, y, 176, 33, texture, 256, 256);
  }
  public EnergyComponent(IntSupplier energy, IntSupplier maxProgress, int x, int y, int fx, int fy, Identifier texture, int tx_x, int tx_y){
    this.energy=energy;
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
    int energyheight = energyHeight(energy.getAsInt(), max.getAsInt());
    graphics.blit(RenderPipelines.GUI_TEXTURED, texture, leftPos+x, topPos+y+16-energyheight, fx, fy+16-energyheight, 14, energyheight, texture_x, texture_y);
  }
  private static int energyHeight(int remain, int max){
    if(remain==0){
      return 0;
    }else if(max<=0 || remain>max){// should not reach though
      return 16;
    }else{
      int h = ChemiMath.ceilDiv(16*remain,max);
      return Math.min(h, 16);
    }
  }

  @Override
  public void tooltip(GuiGraphicsExtractor graphics, int mouseX, int mouseY, int topPos, int leftPos, Font font) {
    if(!isMouseOver(leftPos+x, topPos+y, 3, 16, mouseX, mouseY))return;
    List<Component> toolTips = new ArrayList<>();
    toolTips.add(Component.literal(this.energy.getAsInt() + " FE"));
    graphics.setComponentTooltipForNextFrame(font, toolTips, mouseX, mouseY);
  }
  
}