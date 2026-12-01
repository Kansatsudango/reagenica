package kandango.reagenica.client;

import kandango.reagenica.Reagenica;
import kandango.reagenica.registries.ReagenicaFluids;
import kandango.reagenica.registries.ReagenicaFluids.ReagenicaFluidData;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;

@EventBusSubscriber(modid = Reagenica.MODID, value = Dist.CLIENT)
public class FluidModelRegisterHandler {
  private static final Material WATER_STILL = new Material(Identifier.withDefaultNamespace("block/water_still"));
  private static final Material WATER_FLOWING = new Material(Identifier.withDefaultNamespace("block/water_flow"));
  private static final Material WATER_OVERLAY = new Material(Identifier.withDefaultNamespace("block/water_overlay"));
  private static final Material OPAQUE_WATER_STILL = new Material(Identifier.fromNamespaceAndPath(Reagenica.MODID,"block/opaque_water_still"));
  private static final Material OPAQUE_WATER_FLOWING = new Material(Identifier.fromNamespaceAndPath(Reagenica.MODID,"block/opaque_water_flow"));

  @SubscribeEvent 
  public static void registerFluidModels(RegisterFluidModelsEvent event) {
    for(ReagenicaFluidData<?> data : ReagenicaFluids.fluidDatas){
      if(data.isTranslucent()){
        event.register(new FluidModel.Unbaked(WATER_STILL, WATER_FLOWING, WATER_OVERLAY, state -> data.color()), data.fluid(), data.flowing());
      }else{
        event.register(new FluidModel.Unbaked(OPAQUE_WATER_STILL, OPAQUE_WATER_FLOWING, WATER_OVERLAY, state -> data.color()), data.fluid(), data.flowing());
      }
    }
  }
}
