package kandango.reagenica.blockentity.slot;

import java.util.function.Predicate;

import net.minecraft.core.component.DataComponents;
import net.neoforged.neoforge.transfer.item.ItemResource;

public class ItemPredicates {
  public static final Predicate<ItemResource> isFuel = ir -> ir.has(DataComponents.COOKING_FUEL);
}
