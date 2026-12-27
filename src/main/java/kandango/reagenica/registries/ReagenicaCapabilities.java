package kandango.reagenica.registries;

import kandango.reagenica.Reagenica;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@EventBusSubscriber(modid = Reagenica.MODID)
public class ReagenicaCapabilities {
  @SubscribeEvent
  public static void registerCapabilities(RegisterCapabilitiesEvent event) {

    event.registerBlockEntity(
      Capabilities.Item.BLOCK,
      ReagenicaBlockEntities.COOKING_POT.get(),
      (blockEntity, side) -> blockEntity.getItemHandler()
    );
    event.registerBlockEntity(
      Capabilities.Fluid.BLOCK,
      ReagenicaBlockEntities.ONSEN_GENERATOR.get(),
      (blockEntity, side) -> blockEntity.getTank()
    );
    event.registerBlockEntity(
      Capabilities.Energy.BLOCK,
      ReagenicaBlockEntities.FUEL_GENERATOR.get(),
      (blockEntity, side) -> blockEntity.energyCapability()
    );
    event.registerBlockEntity(
      Capabilities.Energy.BLOCK,
      ReagenicaBlockEntities.CRUSHER.get(),
      (blockEntity, side) -> blockEntity.energyCapability()
    );
  }
}
