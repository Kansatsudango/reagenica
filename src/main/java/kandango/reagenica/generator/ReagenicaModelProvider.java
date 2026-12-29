package kandango.reagenica.generator;

import java.util.List;
import java.util.stream.Stream;

import kandango.reagenica.Reagenica;
import kandango.reagenica.item.ColoredPowderItem;
import kandango.reagenica.item.Reagent;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaItems;
import kandango.reagenica.registries.ReagenicaBlocks.ReagenicaBlockData;
import kandango.reagenica.registries.ReagenicaBlocks.ReagenicaBlockData.ModelType;
import kandango.reagenica.registries.ReagenicaFluids;
import kandango.reagenica.registries.ReagenicaItems.ReagenicaItemData.ItemModelType;
import net.minecraft.client.color.item.Constant;
import net.minecraft.client.color.item.Dye;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Holder;
import net.minecraft.client.data.models.BlockModelGenerators.PlantType;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class ReagenicaModelProvider extends ModelProvider{
  public ReagenicaModelProvider(PackOutput output) {
    super(output, Reagenica.MODID);
    Reagenica.LOGGER.info("Reagenica Model Provider Started");
  }

  @Override
  protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
    ReagenicaBlocks.blockDatas.forEach(entry -> {
      ModelType type = entry.model();
      switch (type) {
        case CUBE_ALL -> blockModels.createTrivialCube(entry.block().get());
        case CUBE_COLUMN -> blockModels.createRotatableColumn(entry.block().get());
        case CROSS -> blockModels.createCrossBlockWithDefaultItem(entry.block().get(), PlantType.TINTED);
        case TOPBOTTOM -> blockModels.createTrivialBlock(entry.block().get(), TexturedModel.CUBE_BOTTOM_TOP);
        case DIRECTIONAL -> blockModels.createHorizontallyRotatedBlock(entry.block().get(), TexturedModel.ORIENTABLE_ONLY_TOP.updateTexture(mapping ->
          mapping
            .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(entry.block().get(), "_side"))
            .put(TextureSlot.FRONT, TextureMapping.getBlockTexture(entry.block().get(), "_front"))
            .put(TextureSlot.TOP, TextureMapping.getBlockTexture(entry.block().get(), "_top"))
          ));
        case CROP -> blockModels.createCropBlock(entry.block().get(), BlockStateProperties.AGE_7, 0,0,1,1,2,2,2,3);
        case FARMLAND -> blockModels.createFarmland(entry.block().get(), ofVanilla("block/dirt"), ofVanilla("block/dirt"), ModelTemplates.CUBE_BOTTOM_TOP_INDENTED);
        case YUNOHANA -> {this.createYunohanaLike(blockModels, entry);}
        case EXTERNAL -> {}
      }
    });
    ReagenicaFluids.fluidDatas.forEach(entry -> {
      blockModels.createNonTemplateModelBlock(entry.block().get());
    });

    final Identifier TESTTUBE = Identifier.fromNamespaceAndPath("reagenica", "item/testtube");
    final Identifier REAGENT_PAPER = Identifier.fromNamespaceAndPath("reagenica", "item/reagent_paper");
    final Identifier TESTTUBE_LIQUID = Identifier.fromNamespaceAndPath("reagenica", "item/liquid_in_tube");
    final Identifier TESTTUBE_GAS = Identifier.fromNamespaceAndPath("reagenica", "item/gas_in_tube");
    final Identifier POWDER_ON_PAPER = Identifier.fromNamespaceAndPath("reagenica", "item/powder_on_paper");
    ReagenicaItems.itemDatas.forEach(entry -> {
      ItemModelType type = entry.model();
      switch (type) {
        case FLAT -> itemModels.generateFlatItem(entry.item().get(), ModelTemplates.FLAT_ITEM);
        case REAGENT_FLUID -> generateReagentItem(itemModels, (Reagent)entry.item().get(), TESTTUBE, TESTTUBE_LIQUID);
        case REAGENT_GAS -> generateReagentItem(itemModels, (Reagent)entry.item().get(), TESTTUBE, TESTTUBE_GAS);
        case REAGENT_POWDER -> generateReagentItem(itemModels, (Reagent)entry.item().get(), REAGENT_PAPER, POWDER_ON_PAPER);
        case INDUSTRY_POWDER -> generateIndustrialPowder(itemModels, (ColoredPowderItem)entry.item().get());
        case TINTED -> itemModels.generateItemWithTintedBaseLayer(entry.item().get(), 0);
      }
    });

    ReagenicaFluids.fluidDatas.forEach(entry -> {
      itemModels.generateFlatItem(entry.bucket().get(), ModelTemplates.FLAT_ITEM);
    });

  }

  private void generateReagentItem(ItemModelGenerators itemModels, Reagent item, Identifier base, Identifier tinted){
    Identifier model = itemModels.generateLayeredItem(item, new Material(base), new Material(tinted));
    itemModels.itemModelOutput.accept(item, ItemModelUtils.tintedModel(model, ItemModelGenerators.BLANK_LAYER, new Constant(item.getColor())));
  }
  public void generateIndustrialPowder(ItemModelGenerators itemModels, ColoredPowderItem item) {
    Material layer = new Material(Identifier.fromNamespaceAndPath(modId, "item/powder_industrial"));
    Identifier model = ModelLocationUtils.getModelLocation(item);
    ModelTemplates.FLAT_ITEM.create(model,TextureMapping.layer0(layer),itemModels.modelOutput);
    itemModels.itemModelOutput.accept(item,ItemModelUtils.tintedModel(model,new Dye(item.getColor())));
}
  private void createYunohanaLike(BlockModelGenerators blockModels, ReagenicaBlockData<? extends Block> blockData) {
    blockModels.createMultifaceBlockStates(blockData.block().get());
    Identifier itemModel = blockModels.createFlatItemModel(blockData.item().get());
    blockModels.registerSimpleItemModel(blockData.block().get(), itemModel);
    ReagenicaRawModelJsonWriter.createMultifaceModel(blockModels, blockData.block().get());
  }

  @SuppressWarnings("unused")
  private Material ofMod(String path){
    Identifier id = Identifier.fromNamespaceAndPath("reagenica", path);
    return new Material(id);
  }
  private Material ofVanilla(String path){
    Identifier id = Identifier.fromNamespaceAndPath("minecraft", path);
    return new Material(id);
  }

  protected Stream<? extends Holder<Block>> getKnownBlocks() {
    List<Holder<Block>> blocks = ReagenicaBlocks.blockDatas.stream().filter(d -> !d.model().equals(ModelType.EXTERNAL)).map(d -> d.block().getDelegate()).toList();
    List<Holder<Block>> fluidBlocks = ReagenicaFluids.fluidDatas.stream().map(d -> d.block().getDelegate()).toList();
    return List.of(blocks, fluidBlocks).stream().flatMap(List::stream);
  }

  protected Stream<? extends Holder<Item>> getKnownItems() {
    List<Holder<Item>> blockItems = ReagenicaBlocks.blockDatas.stream().filter(d -> !d.model().equals(ModelType.EXTERNAL)).map(d -> d.item().getDelegate()).toList();
    List<Holder<Item>> items = ReagenicaItems.itemDatas.stream().map(d -> d.item().getDelegate()).toList();
    return List.of(blockItems, items).stream().flatMap(List::stream);
  }
}
