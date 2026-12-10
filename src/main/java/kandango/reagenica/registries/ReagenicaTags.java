package kandango.reagenica.registries;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ReagenicaTags {
  public static final TagKey<Item> ONIONS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("reagenica", "onions"));
  public static final TagKey<Item> BEEF_OR_PORK = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("reagenica", "beef_or_pork"));
}
