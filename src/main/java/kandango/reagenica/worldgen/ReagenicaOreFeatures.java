package kandango.reagenica.worldgen;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import kandango.reagenica.Reagenica;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import static kandango.reagenica.registries.ReagenicaBlocks.*;

public final class ReagenicaOreFeatures {
  public static final List<OreFeaturePack> ORE_FEATURES = new ArrayList<>();
  public static final OreFeaturePack OILSAND = OreFeaturePack.of("oilsand", new OreFeaturePack.OreConfigs(8, 10, 90, -20, OILSAND_ORE.block()::get, DEEPSLATE_OILSAND_ORE.block()::get));
  public static final OreFeaturePack CHALCOPYRITE = OreFeaturePack.of("chalcopyrite", new OreFeaturePack.OreConfigs(10, 9, 60, -60, CHALCOPYRITE_ORE.block()::get, DEEPSLATE_CHALCOPYRITE_ORE.block()::get));
  public static final OreFeaturePack APATITE = OreFeaturePack.of("apatite", new OreFeaturePack.OreConfigs(6, 20, 140, -20, APATITE_ORE.block()::get, DEEPSLATE_APATITE_ORE.block()::get));
  public static final OreFeaturePack BAUXITE = OreFeaturePack.of("bauxite", new OreFeaturePack.OreConfigs(4, 7, 56, -30, BAUXITE_ORE.block()::get, DEEPSLATE_BAUXITE_ORE.block()::get));
  public static final OreFeaturePack LEAD = OreFeaturePack.of("lead", new OreFeaturePack.OreConfigs(7, 14, 14, -100, LEAD_ORE.block()::get, DEEPSLATE_LEAD_ORE.block()::get));

  private ReagenicaOreFeatures() {}
  public static class OreFeaturePack {
    public final ResourceKey<Feature> FEATURE;
    public final ResourceKey<PlacedFeature> PLACED;
    public final ResourceKey<BiomeModifier> BIOMEMODIFIER;
    public final OreConfigs configs;

    private OreFeaturePack(String name, OreConfigs configs){
      this.FEATURE = ResourceKey.create(Registries.FEATURE,Identifier.fromNamespaceAndPath(Reagenica.MODID, name));
      this.PLACED = ResourceKey.create(Registries.PLACED_FEATURE,Identifier.fromNamespaceAndPath(Reagenica.MODID, name));
      this.BIOMEMODIFIER = ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS,Identifier.fromNamespaceAndPath(Reagenica.MODID, name));
      this.configs = configs;
    }
    public static OreFeaturePack of(String name, OreConfigs configs){
      OreFeaturePack pack = new OreFeaturePack(name, configs);
      ORE_FEATURES.add(pack);
      return pack;
    }

    public static record OreConfigs(
      int size, 
      int count, 
      int topY, 
      int bottomY, 
      Supplier<Block> stoneOre,
      Supplier<Block> deepslateOre
    ) {
    }
  }
}
