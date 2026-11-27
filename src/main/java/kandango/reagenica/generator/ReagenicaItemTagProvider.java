package kandango.reagenica.generator;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import kandango.reagenica.Reagenica;
import kandango.reagenica.registries.ReagenicaBlocks;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

public class ReagenicaItemTagProvider extends ItemTagsProvider{
  public ReagenicaItemTagProvider(PackOutput output, CompletableFuture<Provider> lookupProvider){
    super(output, lookupProvider, Reagenica.MODID);
    Reagenica.LOGGER.info("Reagenica ItemTag Provider Started");
  }

  @Override
  protected void addTags(Provider provider) {
    Set<TagKey<Item>> allTags = ReagenicaBlocks.blockDatas.stream().flatMap(data -> data.itemTags().stream()).collect(Collectors.toSet());
    for(TagKey<Item> tag : allTags){
      List<ResourceKey<Item>> items = ReagenicaBlocks.blockDatas.stream()
                                                        .filter(data -> data.itemTags().contains(tag))
                                                        .map(data -> data.item().key()).toList();
      this.tag(tag).addAll(items);
    }
  }
}
