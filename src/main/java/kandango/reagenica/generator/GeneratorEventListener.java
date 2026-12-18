package kandango.reagenica.generator;

import kandango.reagenica.Reagenica;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = Reagenica.MODID, value = Dist.CLIENT)
public class GeneratorEventListener {

  @SubscribeEvent 
  public static void gatherClientData(GatherDataEvent.Client event) {
    event.createProvider(ReagenicaModelProvider::new);
    event.createProvider(ReagenicaBlockTagProvider::new);
    event.createProvider(ReagenicaItemTagProvider::new);
  }

  @SubscribeEvent 
  public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
    event.lootTable(
      new LootTableProvider.SubProviderEntry(
          ReagenicaBlockLootProvider::new,
          LootContextParamSets.BLOCK
      )
    );
    event.recipe(ReagenicaRecipeProvider::new);
    ReagenicaFeatureAdder.addFeatures(event);
  }
  
}
