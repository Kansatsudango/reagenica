package kandango.reagenica.generator;

import java.util.List;

import kandango.reagenica.worldgen.ReagenicaOreFeatures;
import kandango.reagenica.worldgen.ReagenicaOreFeatures.OreFeaturePack;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ReagenicaFeatureAdder {
  public static void addFeatures(GatherDataRegistryEntriesEvent event){
    ReagenicaOreFeatures.ORE_FEATURES.forEach(oreFeature -> {
      event.add(Registries.FEATURE, bootstrap -> ReagenicaFeatureAdder.addFeature(bootstrap, oreFeature));
      event.add(Registries.PLACED_FEATURE, bootstrap -> ReagenicaFeatureAdder.addPlacedFeature(bootstrap, oreFeature));
      event.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, bootstrap -> ReagenicaFeatureAdder.addBiomeMod(bootstrap, oreFeature));
    });
  }
  private static void addFeature(BootstrapContext<Feature> bootstrap, OreFeaturePack oreFeature){
    bootstrap.register(
      oreFeature.FEATURE,
      new OreFeature(
        List.of(
            new BlockReplacement(
              new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), 
              oreFeature.configs.stoneOre().get().defaultBlockState()
            ),
            new BlockReplacement(
              new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES),
              oreFeature.configs.deepslateOre().get().defaultBlockState()
            )
        ), oreFeature.configs.size()
      )
    );
  }
  private static void addPlacedFeature(BootstrapContext<PlacedFeature> bootstrap, OreFeaturePack oreFeature){
    HolderGetter<Feature> features = bootstrap.lookup(Registries.FEATURE);
    bootstrap.register(
      oreFeature.PLACED,
      new PlacedFeature(
        features.getOrThrow(oreFeature.FEATURE),
        List.of(
          CountPlacement.of(oreFeature.configs.count()),
          InSquarePlacement.spread(),
          HeightRangePlacement.triangle(
            VerticalAnchor.absolute(oreFeature.configs.bottomY()),
            VerticalAnchor.absolute(oreFeature.configs.topY())
          ),
          BiomeFilter.biome()
        )
      )
    );
  }
  private static void addBiomeMod(BootstrapContext<BiomeModifier> bootstrap, OreFeaturePack oreFeature){
    HolderGetter<Biome> biomes = bootstrap.lookup(Registries.BIOME);
    HolderGetter<PlacedFeature> placedFeatures = bootstrap.lookup(Registries.PLACED_FEATURE);
    bootstrap.register(
      oreFeature.BIOMEMODIFIER,
      new BiomeModifiers.AddFeaturesBiomeModifier(
        biomes.getOrThrow(Tags.Biomes.IS_OVERWORLD),
        HolderSet.direct(placedFeatures.getOrThrow(oreFeature.PLACED)),
        GenerationStep.Decoration.UNDERGROUND_ORES
      )
    );
  }
}
