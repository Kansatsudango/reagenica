package kandango.reagenica;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import kandango.reagenica.registries.ReagenicaBlockEntities;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaCreativeTabs;
import kandango.reagenica.registries.ReagenicaFluids;
import kandango.reagenica.registries.ReagenicaItems;
import kandango.reagenica.registries.ReagenicaMenus;
import kandango.reagenica.registries.ReagenicaRecipeBookCategories;
import kandango.reagenica.registries.ReagenicaRecipeDisplays;
import kandango.reagenica.registries.ReagenicaRecipeSerializers;
import kandango.reagenica.registries.ReagenicaRecipes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(Reagenica.MODID)
public class Reagenica {
  public static final String MODID = "reagenica";
  public static final Logger LOGGER = LoggerFactory.getLogger(MODID);

  public Reagenica(IEventBus modEventBus, ModContainer modContainer){
    LOGGER.info("Hello Neoforge!");
    ReagenicaBlocks.BLOCKS.register(modEventBus);
    ReagenicaBlocks.BLOCKITEMS.register(modEventBus);
    ReagenicaItems.ITEMS.register(modEventBus);
    ReagenicaFluids.FLUID_TYPES.register(modEventBus);
    ReagenicaFluids.BLOCKS.register(modEventBus);
    ReagenicaFluids.FLUIDS.register(modEventBus);
    ReagenicaCreativeTabs.CREATIVE_TABS.register(modEventBus);
    ReagenicaBlockEntities.BLOCK_ENTITIES.register(modEventBus);
    ReagenicaMenus.MENUS.register(modEventBus);
    ReagenicaRecipes.TYPES.register(modEventBus);
    ReagenicaRecipeSerializers.SERIALIZERS.register(modEventBus);
    ReagenicaRecipeBookCategories.RECIPE_BOOK_CATEGORIES.register(modEventBus);
    ReagenicaRecipeDisplays.RECIPE_DISPLAY_TYPES.register(modEventBus);
  }
}