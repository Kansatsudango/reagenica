package kandango.reagenica.registries;

import kandango.reagenica.Reagenica;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@EventBusSubscriber(modid = Reagenica.MODID)
public class ReagenicaCapabilities {
  public static void registerCapabilities(RegisterCapabilitiesEvent event) {

    event.registerBlockEntity(
        Capabilities.Item.BLOCK,
        ReagenicaBlockEntities.COOKING_POT.get(),
        (blockEntity, side) -> blockEntity.getItemHandler()
    );
}
}
