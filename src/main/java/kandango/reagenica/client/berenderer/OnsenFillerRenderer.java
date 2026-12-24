package kandango.reagenica.client.berenderer;

import java.util.Collection;
import java.util.List;

import com.mojang.blaze3d.vertex.PoseStack;

import kandango.reagenica.block.FacedBlockWithBlockEntity;
import kandango.reagenica.blockentity.OnsenFillerBlockEntity;
import kandango.reagenica.client.screen.draw.FluidRenderUtil;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.util.ChemiGeometry;
import kandango.reagenica.util.ObjectUtils;
import kandango.reagenica.util.ChemiGeometry.Space;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.fluids.FluidStack;

public class OnsenFillerRenderer implements BlockEntityRenderer<OnsenFillerBlockEntity, OnsenFillerRenderer.OnsenFillerRenderState>{
  public OnsenFillerRenderer(BlockEntityRendererProvider.Context ctx){}

  @Override
  public OnsenFillerRenderState createRenderState(){
    return new OnsenFillerRenderState();
  }

  @Override
  public void extractRenderState(OnsenFillerBlockEntity blockEntity, OnsenFillerRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
    BlockEntityRenderState.extractBase(blockEntity, state, breakProgress);
    BlockState blockState = blockEntity.getBlockState();
    state.fluid = blockEntity.getFluidToRender();
    state.level = ObjectUtils.safeCast(blockEntity.getLevel(), ClientLevel.class).orElse(null);
    state.facing = blockState.getValueOrElse(FacedBlockWithBlockEntity.FACING, Direction.NORTH);
    state.flows = blockState.is(ReagenicaBlocks.ONSEN_FILLER_WOOD.block()) ? FLOWS_WOOD : FLOWS_STONE;
  }

  @Override
  public  void submit(OnsenFillerRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera){
    FluidStack fluid = state.fluid;
    if(fluid.isEmpty())return;
    ClientLevel level = state.level;
    if(level == null)return;
    BlockPos pos = state.blockPos;
    Direction rotation = state.facing;
    poseStack.pushPose();
    Collection<ChemiGeometry> waters = state.flows;
    for(ChemiGeometry cube : waters){
      ChemiGeometry place = cube.rotate(rotation).flush();
      Space start = place.getLeastPole();
      Space end = place.getMostPole();
      FluidRenderUtil.renderFlowingFluidCube(poseStack, collector, fluid, start.fx(), start.fy(), start.fz(), end.fx(), end.fy(), end.fz(), level, pos, state.lightCoords);
    }
    poseStack.popPose();
  }
  public static final List<ChemiGeometry> FLOWS_STONE = List.of(
                  ChemiGeometry.createPix(5, 2.01, 2, 9, 3, 8),
                  ChemiGeometry.createPix(4, 1.01, -2, 12, 3, 3),
                  ChemiGeometry.createPix(4, -2, -2, 12, 1.01, -0.5));
  
  public static final List<ChemiGeometry> FLOWS_WOOD = List.of(
                  ChemiGeometry.createPix(3, 7.01, -2, 13, 8, 13),
                  ChemiGeometry.createPix(4, -2, -2, 12, 7.01, -0.5));

  public static class OnsenFillerRenderState extends BlockEntityRenderState{
    FluidStack fluid;
    ClientLevel level;
    Direction facing;
    List<ChemiGeometry> flows;
  }
}
