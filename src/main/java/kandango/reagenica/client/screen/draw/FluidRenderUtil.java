package kandango.reagenica.client.screen.draw;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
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

  public static void renderFluidCube(
        PoseStack poseStack,
        SubmitNodeCollector collector,
        FluidStack fluidStack,
        float x1, float y1, float z1,
        float x2, float y2, float z2,
        BlockAndTintGetter level,
        BlockPos pos,
        int light) {
    if (fluidStack.isEmpty()) return;
    FluidState fluidState = fluidStack.getFluid().defaultFluidState();
    if (x1 > x2) {
        float tmp = x2;
        x2 = x1;
        x1 = tmp;
    }
    if (y1 > y2) {
        float tmp = y2;
        y2 = y1;
        y1 = tmp;
    }
    if (z1 > z2) {
        float tmp = z2;
        z2 = z1;
        z1 = tmp;
    }

    FluidModel model = Minecraft.getInstance().getModelManager().getFluidStateModelSet().get(fluidState);
    TextureAtlasSprite sprite = model.stillMaterial().sprite();
    int color = getFluidColor(model, fluidStack, fluidState, level, pos);

    float a = ((color >>> 24) & 0xFF) / 255f;
    float r = ((color >>> 16) & 0xFF) / 255f;
    float g = ((color >>> 8) & 0xFF) / 255f;
    float b = (color & 0xFF) / 255f;

    final float minX = x1;
    final float minY = y1;
    final float minZ = z1;
    final float maxX = x2;
    final float maxY = y2;
    final float maxZ = z2;

    collector.submitCustomGeometry(
            poseStack,
            RenderTypes.entityTranslucent(sprite.atlasLocation()),
            (pose, buffer) -> {
                renderTop(buffer, pose, sprite, r, g, b, a,
                        minX, minZ, maxX, maxZ, maxY, light);

                renderBottom(buffer, pose, sprite, r, g, b, a,
                        minX, minZ, maxX, maxZ, minY, light);

                renderNorth(buffer, pose, sprite, r, g, b, a,
                        minX, minY, maxX, maxY, minZ, light);

                renderSouth(buffer, pose, sprite, r, g, b, a,
                        minX, minY, maxX, maxY, maxZ, light);

                renderWest(buffer, pose, sprite, r, g, b, a,
                        minZ, minY, maxZ, maxY, minX, light);

                renderEast(buffer, pose, sprite, r, g, b, a,
                        minZ, minY, maxZ, maxY, maxX, light);
            }
    );
  }

  public static void renderFlowingFluidCube(
      PoseStack poseStack,
      SubmitNodeCollector collector,
      FluidStack fluidStack,
        float x1, float y1, float z1,
        float x2, float y2, float z2,
      BlockAndTintGetter level,
      BlockPos pos,
      int light) {
    if (fluidStack.isEmpty()) return;
    FluidState fluidState = fluidStack.getFluid().defaultFluidState();
    if (x1 > x2) {
        float tmp = x2;
        x2 = x1;
        x1 = tmp;
    }
    if (y1 > y2) {
        float tmp = y2;
        y2 = y1;
        y1 = tmp;
    }
    if (z1 > z2) {
        float tmp = z2;
        z2 = z1;
        z1 = tmp;
    }
    FluidModel model = Minecraft.getInstance().getModelManager().getFluidStateModelSet().get(fluidState);

    TextureAtlasSprite still = model.stillMaterial().sprite();
    TextureAtlasSprite flowing = model.flowingMaterial().sprite();
    int color = getFluidColor(model, fluidStack, fluidState, level, pos);
    float a = ((color >>> 24) & 0xFF) / 255f;
    float r = ((color >>> 16) & 0xFF) / 255f;
    float g = ((color >>> 8) & 0xFF) / 255f;
    float b = (color & 0xFF) / 255f;
    final float minX = x1;
    final float minY = y1;
    final float minZ = z1;
    final float maxX = x2;
    final float maxY = y2;
    final float maxZ = z2;

    collector.submitCustomGeometry(
            poseStack,
            RenderTypes.entityTranslucent(still.atlasLocation()),
            (pose, buffer) -> {
                renderTop(buffer, pose, still, r, g, b, a,
                        minX, minZ, maxX, maxZ, maxY, light);

                renderBottom(buffer, pose, still, r, g, b, a,
                        minX, minZ, maxX, maxZ, minY, light);

                renderNorth(buffer, pose, flowing, r, g, b, a,
                        minX, minY, maxX, maxY, minZ, light);

                renderSouth(buffer, pose, flowing, r, g, b, a,
                        minX, minY, maxX, maxY, maxZ, light);

                renderWest(buffer, pose, flowing, r, g, b, a,
                        minZ, minY, maxZ, maxY, minX, light);

                renderEast(buffer, pose, flowing, r, g, b, a,
                        minZ, minY, maxZ, maxY, maxX, light);
            }
    );
  }

  private static int getFluidColor(
      FluidModel model,
      FluidStack fluidStack,
      FluidState fluidState,
      BlockAndTintGetter level,
      BlockPos pos) {
    FluidTintSource tint = model.fluidTintSource();
    if (tint == null) return -1;
    int color = tint.colorInWorld(fluidState, fluidState.createLegacyBlock(), level, pos);
    if (color == -1) {
      color = tint.colorAsStack(fluidStack);
    }
    if ((color >>> 24) == 0) {
      color |= 0xFF000000;
    }
    return color;
  }

  private static void vertex(
      VertexConsumer buffer,
      PoseStack.Pose pose,
      float x, float y, float z,
      float r, float g, float b, float a,
      float u, float v,
      int light,
      float nx, float ny, float nz) {
    buffer.addVertex(pose, x, y, z)
            .setColor(r, g, b, a)
            .setUv(u, v)
            .setOverlay(OverlayTexture.NO_OVERLAY)
            .setLight(light)
            .setNormal(pose, nx, ny, nz);
  }

  private static void renderQuad(
      VertexConsumer buffer,
      PoseStack.Pose pose,
      float r, float g, float b, float a,
      int light,
      float nx, float ny, float nz,
      float x1, float y1, float z1, float u1, float v1,
      float x2, float y2, float z2, float u2, float v2,
      float x3, float y3, float z3, float u3, float v3,
      float x4, float y4, float z4, float u4, float v4) {
    vertex(buffer, pose, x1, y1, z1, r, g, b, a, u1, v1, light, nx, ny, nz);
    vertex(buffer, pose, x2, y2, z2, r, g, b, a, u2, v2, light, nx, ny, nz);
    vertex(buffer, pose, x3, y3, z3, r, g, b, a, u3, v3, light, nx, ny, nz);
    vertex(buffer, pose, x4, y4, z4, r, g, b, a, u4, v4, light, nx, ny, nz);
  }

  private static void renderTop(
      VertexConsumer buffer, PoseStack.Pose pose, TextureAtlasSprite sprite,
      float r, float g, float b, float a,
      float minX, float minZ, float maxX, float maxZ, float y, int light
    ) {
    float u1 = sprite.getU0();
    float u2 = sprite.getU1();
    float v1 = sprite.getV1();
    float v2 = sprite.getV0();

    for (float x = minX; x < maxX; x += 1.0f) {
      for (float z = minZ; z < maxZ; z += 1.0f) {
        float mx = Math.min(x + 1.0f, maxX);
        float mz = Math.min(z + 1.0f, maxZ);
        float uu = u1 + (mx - x) * (u2 - u1);
        float vv = v1 + (mz - z) * (v2 - v1);

        renderQuad(buffer, pose, r, g, b, a, light, 0, 1, 0,
                x, y, mz, u1, v1,
                mx, y, mz, uu, v1,
                mx, y, z, uu, vv,
                x, y, z, u1, vv);
      }
    }
  }

  private static void renderBottom(
      VertexConsumer buffer, PoseStack.Pose pose, TextureAtlasSprite sprite,
      float r, float g, float b, float a,
      float minX, float minZ, float maxX, float maxZ, float y, int light
    ) {
    float u1 = sprite.getU0();
    float u2 = sprite.getU1();
    float v1 = sprite.getV1();
    float v2 = sprite.getV0();

    for (float x = minX; x < maxX; x += 1.0f) {
      for (float z = minZ; z < maxZ; z += 1.0f) {
        float mx = Math.min(x + 1.0f, maxX);
        float mz = Math.min(z + 1.0f, maxZ);
        float uu = u1 + (mx - x) * (u2 - u1);
        float vv = v1 + (mz - z) * (v2 - v1);

        renderQuad(buffer, pose, r, g, b, a, light, 0, -1, 0,
                x, y, mz, u1, v1,
                mx, y, mz, uu, v1,
                mx, y, z, uu, vv,
                x, y, z, u1, vv);
      }
    }
  }

  private static void renderNorth(
      VertexConsumer buffer, PoseStack.Pose pose, TextureAtlasSprite sprite,
      float r, float g, float b, float a,
      float minX, float minY, float maxX, float maxY, float z, int light
    ) {
    float u1 = sprite.getU0();
    float u2 = sprite.getU1();
    float v1 = sprite.getV1();
    float v2 = sprite.getV0();

    for (float x = minX; x < maxX; x += 1.0f) {
      for (float y = minY; y < maxY; y += 1.0f) {
        float mx = Math.min(x + 1.0f, maxX);
        float my = Math.min(y + 1.0f, maxY);
        float uu = u1 + (mx - x) * (u2 - u1);
        float vv = v1 + (my - y) * (v2 - v1);

        renderQuad(buffer, pose, r, g, b, a, light, 0, 0, -1,
                x, y, z, u1, v1,
                mx, y, z, uu, v1,
                mx, my, z, uu, vv,
                x, my, z, u1, vv);
      }
    }
  }

  private static void renderSouth(
      VertexConsumer buffer, PoseStack.Pose pose, TextureAtlasSprite sprite,
      float r, float g, float b, float a,
      float minX, float minY, float maxX, float maxY, float z, int light
  ) {
    float u1 = sprite.getU0();
    float u2 = sprite.getU1();
    float v1 = sprite.getV1();
    float v2 = sprite.getV0();
    for (float x = minX; x < maxX; x += 1.0f) {
      for (float y = minY; y < maxY; y += 1.0f) {
        float mx = Math.min(x + 1.0f, maxX);
        float my = Math.min(y + 1.0f, maxY);
        float uu = u1 + (mx - x) * (u2 - u1);
        float vv = v1 + (my - y) * (v2 - v1);

        renderQuad(buffer, pose, r, g, b, a, light, 0, 0, 1,
                mx, y, z, u1, v1,
                x, y, z, uu, v1,
                x, my, z, uu, vv,
                mx, my, z, u1, vv);
      }
    }
  }

  private static void renderWest(
      VertexConsumer buffer, PoseStack.Pose pose, TextureAtlasSprite sprite,
      float r, float g, float b, float a,
      float minZ, float minY, float maxZ, float maxY, float x, int light
    ) {
    float u1 = sprite.getU0();
    float u2 = sprite.getU1();
    float v1 = sprite.getV1();
    float v2 = sprite.getV0();

    for (float z = minZ; z < maxZ; z += 1.0f) {
      for (float y = minY; y < maxY; y += 1.0f) {
        float mz = Math.min(z + 1.0f, maxZ);
        float my = Math.min(y + 1.0f, maxY);
        float uu = u1 + (mz - z) * (u2 - u1);
        float vv = v1 + (my - y) * (v2 - v1);

        renderQuad(buffer, pose, r, g, b, a, light, -1, 0, 0,
                x, y, mz, u1, v1,
                x, y, z, uu, v1,
                x, my, z, uu, vv,
                x, my, mz, u1, vv);
      }
    }
  }

  private static void renderEast(
        VertexConsumer buffer, PoseStack.Pose pose, TextureAtlasSprite sprite,
        float r, float g, float b, float a,
        float minZ, float minY, float maxZ, float maxY, float x, int light
    ) {
    float u1 = sprite.getU0();
    float u2 = sprite.getU1();
    float v1 = sprite.getV1();
    float v2 = sprite.getV0();

    for (float z = minZ; z < maxZ; z += 1.0f) {
      for (float y = minY; y < maxY; y += 1.0f) {
        float mz = Math.min(z + 1.0f, maxZ);
        float my = Math.min(y + 1.0f, maxY);
        float uu = u1 + (mz - z) * (u2 - u1);
        float vv = v1 + (my - y) * (v2 - v1);

        renderQuad(buffer, pose, r, g, b, a, light, 1, 0, 0,
                x, y, z, u1, v1,
                x, y, mz, uu, v1,
                x, my, mz, uu, vv,
                x, my, z, u1, vv);
      }
    }
  }
}
