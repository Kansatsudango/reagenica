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
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

public class ReagenicaBlockTagProvider extends BlockTagsProvider{
  public ReagenicaBlockTagProvider(PackOutput output, CompletableFuture<Provider> lookupProvider){
    super(output, lookupProvider, Reagenica.MODID);
    Reagenica.LOGGER.info("Reagenica BlockTag Provider Started");
  }

  @Override
  protected void addTags(Provider provider) {
    Set<TagKey<Block>> allTags = ReagenicaBlocks.blockDatas.stream().flatMap(data -> data.blockTags().stream()).collect(Collectors.toSet());
    for(TagKey<Block> tag : allTags){
      List<ResourceKey<Block>> blocks = ReagenicaBlocks.blockDatas.stream()
                                                        .filter(data -> data.blockTags().contains(tag))
                                                        .map(data -> data.block().key()).toList();
      this.tag(tag).addAll(blocks);
    }
  }
}
