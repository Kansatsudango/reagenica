package kandango.reagenica.generator;

import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

public class GeneratorEventListener {

  public static void gatherClientData(GatherDataEvent.Client event) {
    event.createProvider(ReagenicaModelProvider::new);
    event.createProvider(ReagenicaBlockTagProvider::new);
    event.createProvider(ReagenicaItemTagProvider::new);
  }

  public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
    event.lootTable(
      new LootTableProvider.SubProviderEntry(
          ReagenicaBlockLootProvider::new,
          LootContextParamSets.BLOCK
      )
    );
  }
  
}
