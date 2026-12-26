package kandango.reagenica.registries;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ReagenicaTags {
  public static final TagKey<Item> ONIONS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("reagenica", "onions"));
  public static final TagKey<Item> BEEF_OR_PORK = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("reagenica", "beef_or_pork"));
  public static final TagKey<Item> EDIBLE_MUSHROOMS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("reagenica", "edible_mushrooms"));
  public static final TagKey<Item> MEATS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("reagenica", "meats"));
  public static final TagKey<Item> VINEGARS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("reagenica", "vinegars"));
  public static final TagKey<Item> SEAWEEDS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("reagenica", "seaweeds"));
  public static final TagKey<Item> CATALYSIS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("reagenica", "catalysts"));
  public static final TagKey<Item> DRAFT_CHAMBER_HEATS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("reagenica", "draft_chamber_heats"));
  public static final TagKey<Item> STRONG_ACIDS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("reagenica", "strong_acids"));
  
  public static final TagKey<Block> CONDUCTOR = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("reagenica", "conductors"));
}
