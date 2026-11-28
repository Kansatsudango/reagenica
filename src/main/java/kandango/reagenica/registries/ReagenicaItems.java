package kandango.reagenica.registries;

import kandango.reagenica.Reagenica;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaItems {
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Reagenica.MODID);

  public static final DeferredItem<Item> TESTTUBE = ITEMS.registerSimpleItem("testtube");
}
