package kandango.reagenica.registries;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import kandango.reagenica.Reagenica;
import kandango.reagenica.item.Reagent;
import kandango.reagenica.registries.ReagenicaItems.ReagenicaItemData.ItemModelType;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaItems {
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Reagenica.MODID);
  public static final List<ReagenicaItemData<? extends Item>> itemDatas = new ArrayList<>();

  public static final ReagenicaItemData<Item> TESTTUBE = ReagenicaItemData.Builder.of("testtube").build();
  public static final ReagenicaItemData<Reagent> WATER = ReagenicaItemData.Builder.of("water", Reagent.of(0xFF1212A0, () -> Fluids.WATER))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SULFURIC_ACID = ReagenicaItemData.Builder.of("sulfuric_acid", Reagent.of(0xFFDDAA22))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> HYDROCHLORIC_ACID = ReagenicaItemData.Builder.of("hydrochloric_acid", Reagent.of(0xFF4CAF50))
                                                              .model(ItemModelType.REAGENT_FLUID).build();

  public static record ReagenicaItemData<T extends Item>(
    DeferredItem<T> item,
    Supplier<ResourceKey<CreativeModeTab>> tab, 
    ItemModelType model,
    Set<TagKey<Item>> tags
  ) implements ReagenicaCreativeTabs.CreativeTabContent {
    public static enum ItemModelType{
      FLAT,
      REAGENT_FLUID,
      REAGENT_GAS,
      REAGENT_POWDER,
      TINTED
    }
    public static class Builder<I extends Item> {
      private final String name;
      private Supplier<ResourceKey<CreativeModeTab>> tab;
      private final Function<Item.Properties, ? extends I> item;
      private ItemModelType type;
      private Set<TagKey<Item>> tags;
      private UnaryOperator<Item.Properties> props;
      private Builder(String name, Function<Item.Properties, ? extends I> item){
        this.name = name;
        this.item = item;
        this.tab = ReagenicaCreativeTabs.REAGENICA::key;
        this.type = ItemModelType.FLAT;
        this.tags = new HashSet<>();
        this.props = p -> p;
      }
      private Builder(String name){
        this(name, null);
      }

      public static Builder<Item> of(String name){
        return new Builder<>(name);
      }
      public static <X extends Item> Builder<X> of(String name, Function<Item.Properties, ? extends X> item){
        return new Builder<>(name, item);
      }

      public Builder<I> creativeTab(Supplier<? extends ResourceKey<CreativeModeTab>> tab){
        this.tab = tab::get;
        return this;
      }
      public Builder<I> model(ItemModelType type){
        this.type = type;
        return this;
      }
      @SafeVarargs 
      public final Builder<I> tags(TagKey<Item>... tags){
        for(TagKey<Item> tag : tags){
          this.tags.add(tag);
        }
        return this;
      }
      public Builder<I> properties(UnaryOperator<Item.Properties> props){
        this.props = this.props.andThen(props)::apply;
        return this;
      }

      @SuppressWarnings("unchecked")
      public ReagenicaItemData<I> build(){
        ReagenicaItemData<I> data;
        if(this.item == null){
          DeferredItem<Item> item = ITEMS.registerSimpleItem(name);
          data = (ReagenicaItemData<I>)new ReagenicaItemData<>(item, tab, type, tags);
        }else{
          DeferredItem<I> item = ITEMS.registerItem(name, this.item);
          data = new ReagenicaItemData<>(item, tab, type, tags);
        }
        itemDatas.add(data);
        return data;
      }

    }
    @Override
    public ItemStack getItem() {
      return this.item.toStack();
    }
    @Override
    public boolean matches(ResourceKey<CreativeModeTab> tab) {
      return this.tab.get().equals(tab);
    }
  }
}
