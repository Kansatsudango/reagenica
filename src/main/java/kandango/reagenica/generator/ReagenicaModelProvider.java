package kandango.reagenica.generator;

import kandango.reagenica.Reagenica;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaItems;
import kandango.reagenica.registries.ReagenicaBlocks.ReagenicaBlockData.ModelType;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.data.models.BlockModelGenerators.PlantType;
import net.minecraft.data.PackOutput;

public class ReagenicaModelProvider extends ModelProvider{
  public ReagenicaModelProvider(PackOutput output) {
    super(output, Reagenica.MODID);
    Reagenica.LOGGER.info("Reagenica Model Provider Started");
  }

  @Override
  protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
    itemModels.generateFlatItem(ReagenicaItems.TESTTUBE.get(), ModelTemplates.FLAT_ITEM);
    ReagenicaBlocks.blockDatas.forEach(entry -> {
      ModelType type = entry.model();
      switch (type) {
        case CUBE_ALL -> blockModels.createTrivialCube(entry.block().get());
        case CUBE_COLUMN -> blockModels.createRotatableColumn(entry.block().get());
        case CROSS -> blockModels.createCrossBlock(entry.block().get(), PlantType.TINTED);
        case DIRECTIONAL -> blockModels.createHorizontallyRotatedBlock(entry.block().get(), TexturedModel.ORIENTABLE_ONLY_TOP.updateTexture(mapping ->
          mapping
            .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(entry.block().get(), "_side"))
            .put(TextureSlot.FRONT, TextureMapping.getBlockTexture(entry.block().get(), "_front"))
            .put(TextureSlot.TOP, TextureMapping.getBlockTexture(entry.block().get(), "_top"))
          ));
      }
    });
  }
}
