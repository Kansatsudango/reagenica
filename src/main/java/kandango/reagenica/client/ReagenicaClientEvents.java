package kandango.reagenica.client;

import kandango.reagenica.Reagenica;
import kandango.reagenica.client.berenderer.OnsenFillerRenderer;
import kandango.reagenica.registries.ReagenicaBlockEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = Reagenica.MODID,value = Dist.CLIENT)
public class ReagenicaClientEvents {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(
                ReagenicaBlockEntities.ONSEN_FILLER.get(),
                OnsenFillerRenderer::new
        );
    }
}