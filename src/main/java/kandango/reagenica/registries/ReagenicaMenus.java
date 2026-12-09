package kandango.reagenica.registries;

import kandango.reagenica.Reagenica;
import kandango.reagenica.menu.CookingPotMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaMenus {
  public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU,Reagenica.MODID);

  public static final DeferredHolder<MenuType<?>,MenuType<CookingPotMenu>> COOKING_POT_MENU = MENUS.register(
        "cooking_pot",
        () -> IMenuTypeExtension.create(CookingPotMenu::new)
    );
}
