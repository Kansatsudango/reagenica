package kandango.reagenica.registries;

import java.util.List;
import java.util.function.Supplier;

import kandango.reagenica.Reagenica;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab.DisplayItemsGenerator;
import net.minecraft.world.item.CreativeModeTab.ItemDisplayParameters;
import net.minecraft.world.item.CreativeModeTab.Output;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaCreativeTabs {
  public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Reagenica.MODID);

  public static final DeferredHolder<CreativeModeTab, CreativeModeTab> REAGENICA = 
              CREATIVE_TABS.register("reagenica", 
              () -> CreativeModeTab.builder()
                      .title(Component.translatable("itemGroup.reagenica.chemistry"))
                      .icon(() -> ReagenicaItems.TESTTUBE.item().get().getDefaultInstance())
                      .displayItems(new TabItemGenerator(ReagenicaCreativeTabs.REAGENICA::key)).build()
                    
              );
  public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FOODS = 
              CREATIVE_TABS.register("foods", 
              () -> CreativeModeTab.builder()
                      .title(Component.translatable("itemGroup.reagenica.foods"))
                      .icon(() -> ReagenicaItems.NIKUJAGA.item().get().getDefaultInstance())
                      .displayItems(new TabItemGenerator(ReagenicaCreativeTabs.FOODS::key)).build()
                    
              );
  
  public static class TabItemGenerator implements DisplayItemsGenerator{
    private final Supplier<ResourceKey<CreativeModeTab>> key;
    private static final List<? extends List<? extends CreativeTabContent>> contents = List.of(
      ReagenicaItems.tabContents,
      ReagenicaBlocks.blockDatas,
      ReagenicaFluids.fluidDatas
    );
    public TabItemGenerator(Supplier<ResourceKey<CreativeModeTab>> key){
      this.key = key;
    }

    @Override
    public void accept(ItemDisplayParameters param, Output output) {
      contents.stream().flatMap(List::stream).filter(x -> x.matches(this.key.get()))
                .map(CreativeTabContent::getItem).forEach(output::accept);
    }
  }

  public static interface CreativeTabContent {
    public ItemStack getItem();
    public boolean matches(ResourceKey<CreativeModeTab> tab);
  }
}
