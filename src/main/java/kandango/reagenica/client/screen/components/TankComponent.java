package kandango.reagenica.client.screen.components;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

import kandango.reagenica.client.screen.draw.FluidRenderUtil;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.fluids.FluidStack;

public class TankComponent implements IScreenComponent{
  private final int x;
  private final int y;
  private final int width;
  private final int height;
  private final Supplier<FluidStack> stack;
  private final IntSupplier maxAmount;

  public TankComponent(Supplier<FluidStack> stack, int max, int x, int y){
    this(stack, () -> max, x, y, 16, 48);
  }
  public TankComponent(Supplier<FluidStack> stack, int max, int x, int y, int width, int height){
    this(stack, () -> max, x, y, width, height);
  }
  public TankComponent(Supplier<FluidStack> stack, IntSupplier max, int x, int y, int width, int height){
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
    this.stack = stack;
    this.maxAmount = max;
  }
  @Override
  public void render(GuiGraphicsExtractor graphics, float partialTicks, int mouseX, int mouseY, int topPos, int leftPos) {
    FluidRenderUtil.renderFluidInGui(graphics, stack.get(), leftPos+x, topPos+y, width, height, maxAmount.getAsInt());
  }
  @Override
  public void tooltip(GuiGraphicsExtractor graphics, int mouseX, int mouseY, int topPos, int leftPos, Font font) {
    if(!isMouseOver(leftPos+x, topPos+y, width, height, mouseX, mouseY))return;
    List<Component> toolTips = new ArrayList<>();
    FluidStack fluidStack = stack.get();
    if(fluidStack.isEmpty()){
      toolTips.add(Component.literal("Empty"));
    }else{
      toolTips.add(fluidStack.getHoverName());
      toolTips.add(Component.literal(fluidStack.getAmount() + " mB"));
    }
    graphics.setComponentTooltipForNextFrame(font, toolTips, mouseX, mouseY);
  }
}
