package kandango.reagenica.client.screen;

import kandango.reagenica.Reagenica;
import kandango.reagenica.registries.ReagenicaMenus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(modid = Reagenica.MODID, value = Dist.CLIENT)
public class ReagenicaScreens {
  @SubscribeEvent
  public static void registerScreens(RegisterMenuScreensEvent event) {
    event.register(ReagenicaMenus.COOKING_POT_MENU.get(), CookingPotScreen::new);
    event.register(ReagenicaMenus.DRAFT_CHAMBER_MENU.get(), DraftChamberScreen::new);
    event.register(ReagenicaMenus.ONSEN_GENERATOR_MENU.get(), OnsenGeneratorScreen::new);
    event.register(ReagenicaMenus.FUEL_GENERATOR_MENU.get(), FuelGeneratorScreen::new);
    event.register(ReagenicaMenus.CRUSHER_MENU.get(), CrusherScreen::new);
    event.register(ReagenicaMenus.HEAT_FURNACE_MENU.get(), HeatFurnaceScreen::new);
  }
}
