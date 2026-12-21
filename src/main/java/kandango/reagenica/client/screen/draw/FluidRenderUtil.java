package kandango.reagenica.client.screen.draw;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.neoforge.client.fluid.FluidTintSource;
import net.neoforged.neoforge.fluids.FluidStack;

public class FluidRenderUtil {
  public static void renderFluidInGui(
      GuiGraphicsExtractor graphics,
      FluidStack fluid,
      int x,
      int y,
      int width,
      int height,
      int capacity) {
    if (fluid.isEmpty() || capacity <= 0) return;

    int scaledHeight = (int) (
      fluid.getAmount() / (float) capacity * height
    );
    if (scaledHeight <= 0) return;

    Minecraft minecraft = Minecraft.getInstance();

    FluidState fluidState = fluid.getFluid().defaultFluidState();

    // FluidModelからStill Textureを取得
    FluidModel fluidModel = minecraft.getModelManager()
            .getFluidStateModelSet()
            .get(fluidState);

    TextureAtlasSprite sprite = fluidModel.stillMaterial().sprite();

    // FluidTintSourceから色を取得
    FluidTintSource tintSource = fluidModel.fluidTintSource();

    int color = tintSource == null
            ? -1
            : tintSource.colorAsStack(fluid);

    int yBottom = y + height;

    // 液体全体の描画範囲をクリッピング
    graphics.enableScissor(x ,yBottom - scaledHeight, x + width, yBottom);

    for (int i = 0; i < scaledHeight; i += 16) {
      for (int j = 0; j < width; j += 16) {
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED,sprite,x + j,yBottom - i - 16,16,16,color);
      }
    }

    graphics.disableScissor();
  }
}
