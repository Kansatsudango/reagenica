package kandango.reagenica.registries;

import kandango.reagenica.Reagenica;
import kandango.reagenica.menu.CookingPotMenu;
import kandango.reagenica.menu.CrusherMenu;
import kandango.reagenica.menu.DraftChamberMenu;
import kandango.reagenica.menu.FuelGeneratorMenu;
import kandango.reagenica.menu.HeatFurnaceMenu;
import kandango.reagenica.menu.OnsenGeneratorMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaMenus {
  public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU,Reagenica.MODID);

  public static final DeferredHolder<MenuType<?>,MenuType<CookingPotMenu>> COOKING_POT_MENU = 
    MENUS.register("cooking_pot", () -> IMenuTypeExtension.create(CookingPotMenu::new));
  public static final DeferredHolder<MenuType<?>,MenuType<DraftChamberMenu>> DRAFT_CHAMBER_MENU = 
    MENUS.register("draft_chamber", () -> IMenuTypeExtension.create(DraftChamberMenu::new));
  public static final DeferredHolder<MenuType<?>,MenuType<OnsenGeneratorMenu>> ONSEN_GENERATOR_MENU = 
    MENUS.register("onsen_generator", () -> IMenuTypeExtension.create(OnsenGeneratorMenu::new));
  public static final DeferredHolder<MenuType<?>,MenuType<FuelGeneratorMenu>> FUEL_GENERATOR_MENU = 
    MENUS.register("fuel_generator", () -> IMenuTypeExtension.create(FuelGeneratorMenu::new));
  public static final DeferredHolder<MenuType<?>,MenuType<CrusherMenu>> CRUSHER_MENU = 
    MENUS.register("crusher", () -> IMenuTypeExtension.create(CrusherMenu::new));
  public static final DeferredHolder<MenuType<?>,MenuType<HeatFurnaceMenu>> HEAT_FURNACE_MENU = 
    MENUS.register("heat_furnace", () -> IMenuTypeExtension.create(HeatFurnaceMenu::new));
}
