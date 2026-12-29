package kandango.reagenica.registries;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import kandango.reagenica.Reagenica;
import kandango.reagenica.block.Andon;
import kandango.reagenica.block.BlockShapes;
import kandango.reagenica.block.BlockWithBlockEntity;
import kandango.reagenica.block.CableBlock;
import kandango.reagenica.block.DraftChamberBlock;
import kandango.reagenica.block.FacedBlockWithBlockEntity;
import kandango.reagenica.block.HolidayTree;
import kandango.reagenica.block.ReagenicaMushroomBlock;
import kandango.reagenica.block.farming.AdvancedCropBlock;
import kandango.reagenica.block.farming.AdvancedFarmland;
import kandango.reagenica.block.farming.GrapeBlock;
import kandango.reagenica.block.farming.GrapePargolaBlock;
import kandango.reagenica.block.farming.GrapeSaplingBlock;
import kandango.reagenica.block.farming.GrapeStemBlock;
import kandango.reagenica.block.farming.PargolaBlock;
import kandango.reagenica.blockentity.CookingPotBlockEntity;
import kandango.reagenica.blockentity.CrusherBlockEntity;
import kandango.reagenica.blockentity.FuelGeneratorBlockEntity;
import kandango.reagenica.blockentity.HeatFurnaceBlockEntity;
import kandango.reagenica.blockentity.OnsenFillerBlockEntity;
import kandango.reagenica.blockentity.OnsenGeneratorBlockEntity;
import kandango.reagenica.registries.ReagenicaBlocks.ReagenicaBlockData.LootType;
import kandango.reagenica.registries.ReagenicaBlocks.ReagenicaBlockData.ModelType;
import kandango.reagenica.registries.ReagenicaBlocks.ReagenicaBlockData.RequiredToolTier;
import kandango.reagenica.registries.ReagenicaBlocks.ReagenicaBlockData.Tool;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.Shapes;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaBlocks {
  public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Reagenica.MODID);
  public static final DeferredRegister.Items BLOCKITEMS = DeferredRegister.createItems(Reagenica.MODID);
  public static final List<ReagenicaBlockData<? extends Block>> blockDatas = new ArrayList<>();

  public static final ReagenicaBlockData<Block> INITIAL_BLOCK = ReagenicaBlockData.Builder.of("initial_block").properties(p -> p.strength(1.0f)).tool(Tool.PICKAXE).build();
  public static final ReagenicaBlockData<PargolaBlock> PARGOLA = ReagenicaBlockData.Builder.of("pargola", PargolaBlock::new).properties(p -> p.strength(0.3f).noOcclusion()).tool(Tool.AXE).model(ModelType.EXTERNAL).build();
  public static final ReagenicaBlockData<GrapePargolaBlock> GRAPE_PARGOLA = ReagenicaBlockData.Builder.of("grape_pargola", GrapePargolaBlock::new).properties(p -> p.strength(0.5f).noOcclusion().randomTicks()).tool(Tool.AXE).loot(new LootType.Other(ReagenicaBlocks.PARGOLA.item())).model(ModelType.EXTERNAL).build();
  public static final ReagenicaBlockData<GrapeStemBlock> GRAPE_STEM = ReagenicaBlockData.Builder.of("grape_stem", GrapeStemBlock::new).properties(p -> p.strength(0.8f).noOcclusion().randomTicks()).tool(Tool.AXE).model(ModelType.EXTERNAL).loot(new LootType.None()).build();
  public static final ReagenicaBlockData<GrapeSaplingBlock> GRAPE_SAPLING = ReagenicaBlockData.Builder.of("grape_sapling", GrapeSaplingBlock::new).properties(p -> p.instabreak().randomTicks().noOcclusion().sound(SoundType.GRASS)).model(ModelType.CROSS).loot(new LootType.Crop(() -> ReagenicaItems.GRAPE.item().get(), Optional.of(() -> ReagenicaBlocks.GRAPE_SAPLING.item().get()), 0.05f)).build();
  public static final ReagenicaBlockData<GrapeBlock> GRAPE_CROP = ReagenicaBlockData.Builder.of("grape_crop", GrapeBlock::new).properties(p -> p.instabreak().randomTicks().noOcclusion().noCollision()).creativeTab(null).model(ModelType.EXTERNAL).loot(new LootType.External()).build();
  public static final ReagenicaBlockData<MultifaceBlock> YUNOHANA_WHITE = ReagenicaBlockData.Builder.of("yunohana_white", MultifaceBlock::new).properties(p -> p.instabreak().noOcclusion().noCollision()).model(ModelType.YUNOHANA).build();
  public static final ReagenicaBlockData<MultifaceBlock> YUNOHANA_SPOTTED = ReagenicaBlockData.Builder.of("yunohana_spotted", MultifaceBlock::new).properties(p -> p.instabreak().noOcclusion().noCollision()).model(ModelType.YUNOHANA).build();
  public static final ReagenicaBlockData<MultifaceBlock> YUNOHANA_RED = ReagenicaBlockData.Builder.of("yunohana_red", MultifaceBlock::new).properties(p -> p.instabreak().noOcclusion().noCollision()).model(ModelType.YUNOHANA).build();
  public static final ReagenicaBlockData<MultifaceBlock> YUNOHANA_YELLOW = ReagenicaBlockData.Builder.of("yunohana_yellow", MultifaceBlock::new).properties(p -> p.instabreak().noOcclusion().noCollision()).model(ModelType.YUNOHANA).build();
  public static final ReagenicaBlockData<MultifaceBlock> YUNOHANA_DARK_YELLOW = ReagenicaBlockData.Builder.of("yunohana_dark_yellow", MultifaceBlock::new).properties(p -> p.instabreak().noOcclusion().noCollision()).model(ModelType.YUNOHANA).build();

  public static final ReagenicaBlockData<FacedBlockWithBlockEntity<CookingPotBlockEntity>> COOKING_POT = ReagenicaBlockData.Builder.of("cooking_pot", p -> new FacedBlockWithBlockEntity<>(p, BlockShapes.COOKING_POT, CookingPotBlockEntity::new)).properties(p -> p.strength(1.0f).noOcclusion()).tool(Tool.PICKAXE).model(ModelType.EXTERNAL).build();
  public static final ReagenicaBlockData<DraftChamberBlock> DRAFT_CHAMBER = ReagenicaBlockData.Builder.of("draft_chamber", DraftChamberBlock::new).properties(p -> p.strength(1.0f).noOcclusion()).tool(Tool.PICKAXE).model(ModelType.EXTERNAL).build();

  public static final ReagenicaBlockData<FacedBlockWithBlockEntity<FuelGeneratorBlockEntity>> FUEL_GENERATOR = ReagenicaBlockData.Builder.of("fuel_generator", p -> new FacedBlockWithBlockEntity<>(p, Shapes.block(), FuelGeneratorBlockEntity::new)).properties(p -> p.strength(1.0f).noOcclusion()).tool(Tool.PICKAXE).model(ModelType.DIRECTIONAL).build();
  public static final ReagenicaBlockData<CableBlock> COPPER_CABLE = ReagenicaBlockData.Builder.of("copper_cable", CableBlock::new).properties(p -> p.strength(0.1f).noOcclusion().sound(SoundType.WOOL)).model(ModelType.EXTERNAL).build();
  public static final ReagenicaBlockData<FacedBlockWithBlockEntity<CrusherBlockEntity>> CRUSHER = ReagenicaBlockData.Builder.of("crusher", p -> new FacedBlockWithBlockEntity<>(p, Shapes.block(), CrusherBlockEntity::new)).properties(p -> p.strength(1.0f).noOcclusion()).tool(Tool.PICKAXE).model(ModelType.DIRECTIONAL).build();
  public static final ReagenicaBlockData<FacedBlockWithBlockEntity<HeatFurnaceBlockEntity>> HEAT_FURNACE = ReagenicaBlockData.Builder.of("heat_furnace", p -> new FacedBlockWithBlockEntity<>(p, Shapes.block(), HeatFurnaceBlockEntity::new)).properties(p -> p.strength(1.0f).noOcclusion()).tool(Tool.PICKAXE).model(ModelType.EXTERNAL).build();

  public static final ReagenicaBlockData<BlockWithBlockEntity<OnsenGeneratorBlockEntity>> ONSEN_GENERATOR = ReagenicaBlockData.Builder.of("hotspring_miner", p -> new BlockWithBlockEntity<>(p, OnsenGeneratorBlockEntity::new)).properties(p -> p.strength(1.0f).noOcclusion()).tool(Tool.PICKAXE).model(ModelType.TOPBOTTOM).build();
  public static final ReagenicaBlockData<FacedBlockWithBlockEntity<OnsenFillerBlockEntity>> ONSEN_FILLER_WOOD = ReagenicaBlockData.Builder.of("spring_outlet_wood", p -> new FacedBlockWithBlockEntity<>(p, BlockShapes.ONSEN_WOOD, OnsenFillerBlockEntity::new)).properties(p -> p.strength(1.0f).noOcclusion()).tool(Tool.AXE).model(ModelType.EXTERNAL).build();
  public static final ReagenicaBlockData<FacedBlockWithBlockEntity<OnsenFillerBlockEntity>> ONSEN_FILLER_STONE = ReagenicaBlockData.Builder.of("spring_outlet_stone", p -> new FacedBlockWithBlockEntity<>(p, BlockShapes.ONSEN_STONE, OnsenFillerBlockEntity::new)).properties(p -> p.strength(1.0f).noOcclusion()).tool(Tool.PICKAXE).model(ModelType.EXTERNAL).build();
  
  public static final ReagenicaBlockData<HolidayTree> HOLIDAY_TREE = ReagenicaBlockData.Builder.of("holiday_tree", HolidayTree::new).properties(p -> p.mapColor(MapColor.COLOR_GREEN).strength(0.8F).sound(SoundType.WOOD).noOcclusion()).tool(Tool.AXE).model(ModelType.EXTERNAL).build();
  public static final ReagenicaBlockData<Andon> ANDON = ReagenicaBlockData.Builder.of("andon", Andon::new).properties(Andon::props).tool(Tool.AXE).model(ModelType.EXTERNAL).build();
  
  public static final ReagenicaBlockData<Block> CRYOLITE = ReagenicaBlockData.Builder.of("cryolite").properties(p -> p.strength(1.2f).sound(SoundType.CALCITE)).tool(Tool.PICKAXE).blockTags(BlockTags.TRAIL_RUINS_REPLACEABLE).build();
  
  private static final UnaryOperator<BlockBehaviour.Properties> stoneOresProps = p -> p.mapColor(MapColor.STONE).strength(3.0f, 6.0f).sound(SoundType.STONE).requiresCorrectToolForDrops();
  private static final UnaryOperator<BlockBehaviour.Properties> deepslateOresProps = p -> p.mapColor(MapColor.DEEPSLATE).strength(4.5f, 6.0f).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops();
  public static final ReagenicaBlockData<DropExperienceBlock> OILSAND_ORE = ReagenicaBlockData.Builder.of("oilsand_ore", p -> new DropExperienceBlock(UniformInt.of(1,2), p)).properties(stoneOresProps).tool(Tool.PICKAXE).loot(new LootType.Ore(ReagenicaItems.OIL_SAND.item(),1,3)).blockAndItemTags(BlockItemTags.ORES).build();
  public static final ReagenicaBlockData<DropExperienceBlock> DEEPSLATE_OILSAND_ORE = ReagenicaBlockData.Builder.of("deepslate_oilsand_ore", p -> new DropExperienceBlock(UniformInt.of(1,2), p)).properties(deepslateOresProps).tool(Tool.PICKAXE).loot(new LootType.Ore(ReagenicaItems.OIL_SAND.item(),1,3)).blockAndItemTags(BlockItemTags.ORES).build();
  public static final ReagenicaBlockData<DropExperienceBlock> APATITE_ORE = ReagenicaBlockData.Builder.of("apatite_ore", p -> new DropExperienceBlock(UniformInt.of(1,2), p)).properties(stoneOresProps).tool(Tool.PICKAXE).loot(new LootType.Ore(ReagenicaItems.RAW_APATITE.item(),1,3)).blockAndItemTags(BlockItemTags.ORES).build();
  public static final ReagenicaBlockData<DropExperienceBlock> DEEPSLATE_APATITE_ORE = ReagenicaBlockData.Builder.of("deepslate_apatite_ore", p -> new DropExperienceBlock(UniformInt.of(1,2), p)).properties(deepslateOresProps).tool(Tool.PICKAXE).loot(new LootType.Ore(ReagenicaItems.RAW_APATITE.item(),1,3)).blockAndItemTags(BlockItemTags.ORES).build();
  public static final ReagenicaBlockData<Block> CHALCOPYRITE_ORE = ReagenicaBlockData.Builder.of("chalcopyrite_ore").properties(stoneOresProps).tool(Tool.PICKAXE).loot(new LootType.Ore(ReagenicaItems.RAW_CHALCOPYRITE.item(),2,3)).miningLevel(RequiredToolTier.STONE).blockAndItemTags(BlockItemTags.ORES).build();
  public static final ReagenicaBlockData<Block> DEEPSLATE_CHALCOPYRITE_ORE = ReagenicaBlockData.Builder.of("deepslate_chalcopyrite_ore").properties(deepslateOresProps).tool(Tool.PICKAXE).loot(new LootType.Ore(ReagenicaItems.RAW_CHALCOPYRITE.item(),2,3)).miningLevel(RequiredToolTier.STONE).blockAndItemTags(BlockItemTags.ORES).build();
  public static final ReagenicaBlockData<Block> BAUXITE_ORE = ReagenicaBlockData.Builder.of("bauxite_ore").properties(stoneOresProps).tool(Tool.PICKAXE).loot(new LootType.Ore(ReagenicaItems.RAW_BAUXITE.item(),1,1)).blockAndItemTags(BlockItemTags.ORES).miningLevel(RequiredToolTier.STONE).build();
  public static final ReagenicaBlockData<Block> DEEPSLATE_BAUXITE_ORE = ReagenicaBlockData.Builder.of("deepslate_bauxite_ore").properties(deepslateOresProps).tool(Tool.PICKAXE).loot(new LootType.Ore(ReagenicaItems.RAW_BAUXITE.item(),1,1)).miningLevel(RequiredToolTier.STONE).blockAndItemTags(BlockItemTags.ORES).build();
  public static final ReagenicaBlockData<Block> LEAD_ORE = ReagenicaBlockData.Builder.of("lead_ore").properties(stoneOresProps).tool(Tool.PICKAXE).loot(new LootType.Ore(ReagenicaItems.RAW_LEAD.item(),1,2)).blockAndItemTags(BlockItemTags.ORES).miningLevel(RequiredToolTier.IRON).build();
  public static final ReagenicaBlockData<Block> DEEPSLATE_LEAD_ORE = ReagenicaBlockData.Builder.of("deepslate_lead_ore").properties(deepslateOresProps).tool(Tool.PICKAXE).loot(new LootType.Ore(ReagenicaItems.RAW_LEAD.item(),1,2)).miningLevel(RequiredToolTier.IRON).blockAndItemTags(BlockItemTags.ORES).build();
  public static final ReagenicaBlockData<Block> IRIDIUM_ORE = ReagenicaBlockData.Builder.of("iridium_ore").properties(deepslateOresProps).tool(Tool.PICKAXE).loot(new LootType.Ore(ReagenicaItems.RAW_IRIDIUM.item(),1,1)).miningLevel(RequiredToolTier.DIAMOND).blockAndItemTags(BlockItemTags.ORES).build();
  public static final ReagenicaBlockData<AdvancedFarmland> ADVANCED_FARMLAND = ReagenicaBlockData.Builder
                                                                .of("advanced_farmland", AdvancedFarmland::new)
                                                                .properties(p -> BlockBehaviour.Properties.ofFullCopy(Blocks.FARMLAND))
                                                                .tool(Tool.SHOVEL)
                                                                .loot(new LootType.Other(Blocks.DIRT::asItem))
                                                                .model(ModelType.FARMLAND)
                                                                .blockTags(BlockTags.SUPPORTS_VEGETATION)
                                                                .build();

  private static final UnaryOperator<BlockBehaviour.Properties> cropsProps = p -> p.mapColor(MapColor.GRASS).noCollision().noOcclusion().instabreak().sound(SoundType.CROP).randomTicks();                                                           
  public static final ReagenicaBlockData<AdvancedCropBlock> ONION = ReagenicaBlockData.Builder
                                                                .of("onion", p -> new AdvancedCropBlock(p, ReagenicaBlocks.ONION::item))
                                                                .loot(new LootType.Crop(() -> ReagenicaBlocks.ONION.item().get(), Optional.of(() -> ReagenicaItems.PURPLE_ONION.item().get()), 0.00224719f))
                                                                .blockTags(BlockTags.CROPS, BlockTags.MAINTAINS_FARMLAND)
                                                                .properties(cropsProps).model(ModelType.CROP).build();
  public static final ReagenicaBlockData<AdvancedCropBlock> RICE = ReagenicaBlockData.Builder
                                                                .of("rice", p -> new AdvancedCropBlock(p, ReagenicaBlocks.RICE::item))
                                                                .loot(new LootType.Crop(() -> ReagenicaBlocks.RICE.item().get(), Optional.empty(), 0))
                                                                .blockTags(BlockTags.CROPS, BlockTags.MAINTAINS_FARMLAND)
                                                                .properties(cropsProps).model(ModelType.CROP).build();
  public static final ReagenicaBlockData<AdvancedCropBlock> SOYBEANS = ReagenicaBlockData.Builder
                                                                .of("soybeans", p -> new AdvancedCropBlock(p, ReagenicaBlocks.SOYBEANS::item))
                                                                .loot(new LootType.Crop(() -> ReagenicaBlocks.SOYBEANS.item().get(), Optional.empty(), 0))
                                                                .blockTags(BlockTags.CROPS, BlockTags.MAINTAINS_FARMLAND)
                                                                .properties(cropsProps).model(ModelType.CROP).build();
  public static final ReagenicaBlockData<AdvancedCropBlock> CORN = ReagenicaBlockData.Builder
                                                                .of("corn", p -> new AdvancedCropBlock(p, ReagenicaBlocks.CORN::item))
                                                                .loot(new LootType.Crop(() -> ReagenicaBlocks.CORN.item().get(), Optional.empty(), 0))
                                                                .blockTags(BlockTags.CROPS, BlockTags.MAINTAINS_FARMLAND)
                                                                .properties(cropsProps).model(ModelType.CROP).build();
  public static final ReagenicaBlockData<AdvancedCropBlock> TOMATO = ReagenicaBlockData.Builder
                                                                .of("tomato", p -> new AdvancedCropBlock(p, ReagenicaBlocks.TOMATO::item))
                                                                .loot(new LootType.Crop(() -> ReagenicaBlocks.TOMATO.item().get(), Optional.empty(), 0))
                                                                .blockTags(BlockTags.CROPS, BlockTags.MAINTAINS_FARMLAND)
                                                                .properties(cropsProps).model(ModelType.CROP).build();
  public static final ReagenicaBlockData<AdvancedCropBlock> MIZUNA = ReagenicaBlockData.Builder
                                                                .of("mizuna", p -> new AdvancedCropBlock(p, ReagenicaBlocks.MIZUNA::item))
                                                                .loot(new LootType.Crop(() -> ReagenicaBlocks.MIZUNA.item().get(), Optional.empty(), 0))
                                                                .blockTags(BlockTags.CROPS, BlockTags.MAINTAINS_FARMLAND)
                                                                .properties(cropsProps).model(ModelType.CROP).build();
  private static final UnaryOperator<BlockBehaviour.Properties> mushroomProps = p -> p.noCollision().noOcclusion().instabreak().sound(SoundType.CROP).randomTicks();
  public static final ReagenicaBlockData<ReagenicaMushroomBlock> BROWN_BISPORUS = ReagenicaBlockData.Builder
                                                                .of("brown_bisporus", ReagenicaMushroomBlock::new)
                                                                .properties(mushroomProps).mapColor(MapColor.COLOR_BROWN)
                                                                .model(ModelType.CROSS).build();
  public static final ReagenicaBlockData<ReagenicaMushroomBlock> WHITE_BISPORUS = ReagenicaBlockData.Builder
                                                                .of("white_bisporus", ReagenicaMushroomBlock::new)
                                                                .properties(mushroomProps).mapColor(MapColor.SNOW)
                                                                .model(ModelType.CROSS).build();
  public static final ReagenicaBlockData<ReagenicaMushroomBlock> GRIFOLA_FRONDOSA = ReagenicaBlockData.Builder
                                                                .of("grifola_frondosa", ReagenicaMushroomBlock::new)
                                                                .properties(mushroomProps).mapColor(MapColor.COLOR_BROWN)
                                                                .model(ModelType.CROSS).build();
  public static final ReagenicaBlockData<ReagenicaMushroomBlock> TRICHOLOMA_MATSUTAKE = ReagenicaBlockData.Builder
                                                                .of("tricholoma_matsutake", ReagenicaMushroomBlock::new)
                                                                .properties(mushroomProps).mapColor(MapColor.COLOR_BROWN)
                                                                .model(ModelType.CROSS).build();
  public static final ReagenicaBlockData<ReagenicaMushroomBlock> MUSHROOM_RED = ReagenicaBlockData.Builder
                                                                .of("bioluminescence_red_mushroom", ReagenicaMushroomBlock::new)
                                                                .properties(mushroomProps).mapColor(MapColor.COLOR_RED)
                                                                .model(ModelType.CROSS).build();
  public static final ReagenicaBlockData<ReagenicaMushroomBlock> MUSHROOM_BLUE = ReagenicaBlockData.Builder
                                                                .of("bioluminescence_blue_mushroom", ReagenicaMushroomBlock::new)
                                                                .properties(mushroomProps).mapColor(MapColor.COLOR_BLUE)
                                                                .model(ModelType.CROSS).build();
  public static final ReagenicaBlockData<ReagenicaMushroomBlock> MUSHROOM_GREEN = ReagenicaBlockData.Builder
                                                                .of("bioluminescence_green_mushroom", ReagenicaMushroomBlock::new)
                                                                .properties(mushroomProps).mapColor(MapColor.COLOR_GREEN)
                                                                .model(ModelType.CROSS).build();
  public static final ReagenicaBlockData<ReagenicaMushroomBlock> MUSHROOM_PURPLE = ReagenicaBlockData.Builder
                                                                .of("bioluminescence_purple_mushroom", ReagenicaMushroomBlock::new)
                                                                .properties(mushroomProps).mapColor(MapColor.COLOR_PURPLE)
                                                                .model(ModelType.CROSS).build();
  public static final ReagenicaBlockData<ReagenicaMushroomBlock> MUSHROOM_GLOWING = ReagenicaBlockData.Builder
                                                                .of("bioluminescence_mushroom", ReagenicaMushroomBlock::new)
                                                                .properties(mushroomProps).mapColor(MapColor.COLOR_LIGHT_GREEN)
                                                                .model(ModelType.CROSS).build();
                                                                


  public static record ReagenicaBlockData<T extends Block>(
    DeferredBlock<T> block, 
    DeferredItem<BlockItem> item, 
    Optional<Supplier<ResourceKey<CreativeModeTab>>> tab, 
    ModelType model, 
    LootType loot, 
    Set<TagKey<Block>> blockTags, 
    Set<TagKey<Item>> itemTags
  ) implements ReagenicaCreativeTabs.CreativeTabContent {
    public static class Builder<B extends Block>{
      private final String name;
      private Supplier<ResourceKey<CreativeModeTab>> tab;
      private ModelType model;
      private LootType loot;
      private Tool properTool;
      private UnaryOperator<BlockBehaviour.Properties> props;
      private Function<BlockBehaviour.Properties, B> block;
      private Supplier<? extends BlockItem> item;
      private RequiredToolTier requiredToolTier;
      private Set<TagKey<Block>> blockTags;
      private Set<TagKey<Item>> itemTags;
      private Builder(String name){
        this(name, null, null);
      }
      private Builder(String name, Function<BlockBehaviour.Properties, B> block){
        this(name, block, null);
      }
      private Builder(String name, Function<BlockBehaviour.Properties, B> block, Supplier<? extends BlockItem> item){
        this.name = name;
        this.tab = ReagenicaCreativeTabs.REAGENICA::key;
        this.model = ModelType.CUBE_ALL;
        this.loot = new LootType.Self();
        this.props = p -> p;
        this.block = block;
        this.item = item;
        this.requiredToolTier = RequiredToolTier.NONE;
        this.properTool = Tool.NONE;
        this.blockTags = new HashSet<>();
        this.itemTags = new HashSet<>();
      }

      public static Builder<Block> of(String name){
        return new Builder<>(name);
      }
      public static <X extends Block> Builder<X> of(String name, Function<BlockBehaviour.Properties, X> blockSupplier){
        return new Builder<>(name, blockSupplier);
      }
      public static <X extends Block> Builder<X> of(String name, Function<BlockBehaviour.Properties, X> blockSupplier, Supplier<? extends BlockItem> itemSupplier){
        Objects.requireNonNull(blockSupplier);
        return new Builder<>(name, blockSupplier, itemSupplier);
      }

      public Builder<B> creativeTab(Supplier<? extends ResourceKey<CreativeModeTab>> tab){
        this.tab = tab==null ? null : tab::get;
        return this;
      }
      public Builder<B> model(ModelType type){
        this.model = type;
        return this;
      }
      public Builder<B> loot(LootType type){
        this.loot = type;
        return this;
      }
      public Builder<B> tool(Tool tool){
        this.properTool = tool;
        return this;
      }
      public Builder<B> miningLevel(RequiredToolTier tier){
        this.requiredToolTier = tier;
        return this;
      }
      public Builder<B> mapColor(MapColor color){
        this.properties(p -> p.mapColor(color));
        return this;
      }
      @SafeVarargs
      public final Builder<B> blockTags(TagKey<Block>... tags){
        for(TagKey<Block> tag : tags){
          this.blockTags.add(tag);
        }
        return this;
      }
      @SafeVarargs
      public final Builder<B> itemTags(TagKey<Item>... tags){
        for(TagKey<Item> tag : tags){
          this.itemTags.add(tag);
        }
        return this;
      }
      @SafeVarargs
      public final Builder<B> blockAndItemTags(BlockItemTagId... tags){
        for(BlockItemTagId tagPair : tags){
          this.blockTags.add(tagPair.block());
          this.itemTags.add(tagPair.item());
        }
        return this;
      }
      public Builder<B> properties(UnaryOperator<BlockBehaviour.Properties> props){
        this.props = this.props.andThen(props)::apply;
        return this;
      }
      @SuppressWarnings("unchecked")
      public ReagenicaBlockData<B> build(){
        this.properTool.nativeTag().ifPresent(blockTags::add);
        this.requiredToolTier.nativeTag().ifPresent(blockTags::add);
        ReagenicaBlockData<B> data;
        if(this.block == null){
          DeferredBlock<Block> block = BLOCKS.registerSimpleBlock(name, props);
          DeferredItem<BlockItem> item = BLOCKITEMS.registerSimpleBlockItem(block);
          data = (ReagenicaBlockData<B>) new ReagenicaBlockData<>(block, item, Optional.ofNullable(tab), this.model, this.loot, Set.copyOf(this.blockTags), Set.copyOf(this.itemTags));
        }else if(this.item == null){
          DeferredBlock<B> block = BLOCKS.registerBlock(name, this.block, props);
          DeferredItem<BlockItem> item = BLOCKITEMS.registerSimpleBlockItem(block);
          data = new ReagenicaBlockData<>(block, item, Optional.ofNullable(tab), model, loot, Set.copyOf(this.blockTags), Set.copyOf(this.itemTags));
        }else{
          DeferredBlock<B> block = BLOCKS.registerBlock(name, this.block, props);
          DeferredItem<BlockItem> item = BLOCKITEMS.registerItem(name, p -> this.item.get());
          data = new ReagenicaBlockData<>(block, item, Optional.ofNullable(tab), model, loot, Set.copyOf(this.blockTags), Set.copyOf(this.itemTags));
        }
        blockDatas.add(data);
        return data;
      }
    }

    public static enum ModelType {
      CUBE_ALL,
      CUBE_COLUMN,
      CROSS,
      DIRECTIONAL,
      TOPBOTTOM,
      CROP,
      FARMLAND,
      YUNOHANA,
      EXTERNAL
    }
    public static enum Tool {
      NONE(null),
      PICKAXE(BlockTags.MINEABLE_WITH_PICKAXE),
      AXE(BlockTags.MINEABLE_WITH_AXE),
      SHOVEL(BlockTags.MINEABLE_WITH_SHOVEL),
      HOE(BlockTags.MINEABLE_WITH_HOE);
      private final TagKey<Block> nativeTag;
      private Tool(TagKey<Block> tag){
        this.nativeTag = tag;
      }
      public Optional<TagKey<Block>> nativeTag(){
        return Optional.ofNullable(this.nativeTag);
      }
    }
    public static enum RequiredToolTier {
      NONE(null),
      STONE(BlockTags.NEEDS_STONE_TOOL),
      IRON(BlockTags.NEEDS_IRON_TOOL),
      DIAMOND(BlockTags.NEEDS_DIAMOND_TOOL);
      private final TagKey<Block> nativeTag;
      private RequiredToolTier(TagKey<Block> tag){
        this.nativeTag = tag;
      }
      public Optional<TagKey<Block>> nativeTag(){
        return Optional.ofNullable(this.nativeTag);
      }
    }
    public static sealed interface LootType {
      public record Self() implements LootType{}
      public record SilkTouchOnly() implements LootType{}
      public record None() implements LootType{}
      public record Ore(Supplier<? extends Item> item, int min, int max) implements LootType{}
      public record Other(Supplier<? extends Item> item) implements LootType{}
      public record Leaf(Supplier<SaplingBlock> sapling, Optional<Supplier<? extends Item>> other) implements LootType{}
      public record Crop(Supplier<? extends Item> item, Optional<Supplier<? extends Item>> rare, float chance) implements LootType{}
      public record External() implements LootType{}
    }
    @Override
    public boolean matches(ResourceKey<CreativeModeTab> tab) {
      return this.tab.map(sup -> sup.get().equals(tab)).orElse(false);
    }
    @Override 
    public ItemStack getItem(){
      return this.item.toStack();
    }
  }
}
