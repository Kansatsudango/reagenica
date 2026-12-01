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
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaItems {
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Reagenica.MODID);
  public static final List<ReagenicaItemData<? extends Item>> itemDatas = new ArrayList<>();

  public static final ReagenicaItemData<Item> TESTTUBE = ReagenicaItemData.Builder.of("testtube").build();
  public static final ReagenicaItemData<Reagent> WATER = ReagenicaItemData.Builder.of("water", Reagent.of(0xFF1212A0, () -> Fluids.WATER))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> DISTILLED_WATER_TUBE = ReagenicaItemData.Builder.of("distilled_water", Reagent.of(0xFF4848C0, () -> ReagenicaFluids.DISTILLED_WATER.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> HYDROCHLORIC_ACID = ReagenicaItemData.Builder.of("hydrochloric_acid", Reagent.of(0xFF4CAF50, () -> ReagenicaFluids.HYDROCHLORIC_ACID.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SODIUM_HYDROXIDE = ReagenicaItemData.Builder.of("sodium_hydroxide", Reagent.of(0xFF2196F3, () -> ReagenicaFluids.SODIUM_HYDROXIDE.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SALT_WATER = ReagenicaItemData.Builder.of("salt_water", Reagent.of(0xFFb0e0e6, () -> ReagenicaFluids.SALT_WATER.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SULFURIC_ACID = ReagenicaItemData.Builder.of("sulfuric_acid", Reagent.of(0xFFDDAA22, () -> ReagenicaFluids.SULFURIC_ACID.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> DILUTE_SULFURIC_ACID = ReagenicaItemData.Builder.of("dilute_sulfuric_acid", Reagent.of(0xFFDDCF7C, () -> ReagenicaFluids.DILUTE_SULFURIC_ACID.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NITRIC_ACID = ReagenicaItemData.Builder.of("nitric_acid", Reagent.of(0xFFFFC014))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NITROUS_ACID = ReagenicaItemData.Builder.of("nitrous_acid", Reagent.of(0xFFf2aa98))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> MIXED_ACID = ReagenicaItemData.Builder.of("mixed_acid", Reagent.of(0xFFffa500))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> AQUA_REGIA = ReagenicaItemData.Builder.of("aqua_regia", Reagent.of(0xFFFA8072, () -> ReagenicaFluids.AQUA_REGIA.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> GOLD_SOLUTION = ReagenicaItemData.Builder.of("gold_solution", Reagent.of(0xFFffd700, () -> ReagenicaFluids.GOLD_SOLUTION.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SILVER_SOLUTION = ReagenicaItemData.Builder.of("silver_solution", Reagent.of(0xFF87cefa, () -> ReagenicaFluids.SILVER_SOLUTION.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PLATINUM_SOLUTION = ReagenicaItemData.Builder.of("platinum_solution", Reagent.of(0xFFdda0dd, () -> ReagenicaFluids.PLATINUM_SOLUTION.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SODIUM_PEROXIDE_MELT = ReagenicaItemData.Builder.of("sodium_peroxide_melt", Reagent.of(0xFFdcd8c4))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> IRIDIUM_SOLUTION = ReagenicaItemData.Builder.of("iridium_solution", Reagent.of(0xFFbde07d))
                                                              .model(ItemModelType.REAGENT_FLUID).rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Reagent> IRIDIUM_SOLUTION_NEU = ReagenicaItemData.Builder.of("iridium_solution_neu", Reagent.of(0xFFe2dc7f))
                                                              .model(ItemModelType.REAGENT_FLUID).rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Reagent> ALUMINA_MELT = ReagenicaItemData.Builder.of("alumina_melt", Reagent.of(0xFFcc9988, () -> ReagenicaFluids.ALUMINA_MELT.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SODIUM_CHLORIDE_MELT = ReagenicaItemData.Builder.of("sodium_chloride_melt", Reagent.of(0xFFcdd69e, () -> ReagenicaFluids.SODIUM_CHLORIDE_MELT.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> BIOETHANOL = ReagenicaItemData.Builder.of("bioethanol", Reagent.of(0xffffddbb, () -> ReagenicaFluids.BIOETHANOL.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ETHANOL = ReagenicaItemData.Builder.of("ethanol", Reagent.of(0xFFDDDDDD, () -> ReagenicaFluids.ETHANOL.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> METHANOL = ReagenicaItemData.Builder.of("methanol", Reagent.of(0xFFCCCCCC))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PHOSPHORIC_ACID = ReagenicaItemData.Builder.of("phosphoric_acid", Reagent.of(0xFFFFA07A, () -> ReagenicaFluids.PHOSPHORIC_ACID.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> DIAMMONIUM_PHOSPHATE = ReagenicaItemData.Builder.of("diammonium_phosphate", Reagent.of(0xFFF9D284))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> COPPER_SULFATE = ReagenicaItemData.Builder.of("copper_sulfate", Reagent.of(0xFF00AAFF, () -> ReagenicaFluids.COPPER_SULFATE.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SODIUM_SULFATE = ReagenicaItemData.Builder.of("sodium_sulfate", Reagent.of(0xFF20B2AA))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> CRUDE_OIL = ReagenicaItemData.Builder.of("crude_oil", Reagent.of(0xFF222222, () -> ReagenicaFluids.CRUDE_OIL.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> DIESEL_FUEL = ReagenicaItemData.Builder.of("diesel_fuel", Reagent.of(0xFF00ff7f, () -> ReagenicaFluids.DIESEL_FUEL.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NAPHTHA = ReagenicaItemData.Builder.of("naphtha", Reagent.of(0xFFFFFF00, () -> ReagenicaFluids.NAPHTHA.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> BENZENE = ReagenicaItemData.Builder.of("benzene", Reagent.of(0xFF808080, () -> ReagenicaFluids.BENZENE.fluid().get()))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NITROBENZENE = ReagenicaItemData.Builder.of("nitrobenzene", Reagent.of(0xFFFFD733))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ANILINIUM_CHLORIDE = ReagenicaItemData.Builder.of("anilinium_chloride", Reagent.of(0xFFADFF2F))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ANILINE = ReagenicaItemData.Builder.of("aniline", Reagent.of(0xFF9ACD32))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> DIMETHYLANILINE = ReagenicaItemData.Builder.of("dimethylaniline", Reagent.of(0xFF9bba4c))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> BENZENEDIAZONIUM_CHLORIDE = ReagenicaItemData.Builder.of("benzenediazonium_chloride", Reagent.of(0xFFeacb31))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> RED_AZO = ReagenicaItemData.Builder.of("red_azo_dye", Reagent.of(0xFFff0582))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ORANGE_AZO = ReagenicaItemData.Builder.of("p_phenylazophenol", Reagent.of(0xFFeacb31))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> YELLOW_AZO = ReagenicaItemData.Builder.of("yellow_azo_dye", Reagent.of(0xFFfff200))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> GREEN_AZO = ReagenicaItemData.Builder.of("green_azo_dye", Reagent.of(0xFF17e800))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> BLUE_AZO = ReagenicaItemData.Builder.of("blue_azo_dye", Reagent.of(0xFF00ffd8))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PURPLE_AZO = ReagenicaItemData.Builder.of("purple_azo_dye", Reagent.of(0xFFc300ff))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PHENOL = ReagenicaItemData.Builder.of("phenol", Reagent.of(0xFF8E8EFF))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NITROPHENOL = ReagenicaItemData.Builder.of("nitrophenol", Reagent.of(0xFFf2bd8c))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> AMINOPHENOL = ReagenicaItemData.Builder.of("aminophenol", Reagent.of(0xFFeddc89))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> BENZENE_DISULFONIC = ReagenicaItemData.Builder.of("benzene_disulfonic", Reagent.of(0xFFeac175))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> RESORCINOL = ReagenicaItemData.Builder.of("resorcinol", Reagent.of(0xFFc0e8e5))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NITROANILINE = ReagenicaItemData.Builder.of("nitroaniline", Reagent.of(0xFFf7e75b))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> CYCLOHEXANE = ReagenicaItemData.Builder.of("cyclohexane", Reagent.of(0xFFD3D3D3))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ADIPIC_ACID = ReagenicaItemData.Builder.of("adipic_acid", Reagent.of(0xFFFFB7B7))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ADIPAMIDE = ReagenicaItemData.Builder.of("adipamide", Reagent.of(0xFFFFCCFF))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> HEXAMETHYLENE_DIAMINE = ReagenicaItemData.Builder.of("hexamethylene_diamine", Reagent.of(0xFFD1FFFF))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SLAG_SOLUTION = ReagenicaItemData.Builder.of("slag_solution", Reagent.of(0xFF333333))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ANODE_SOLUTION = ReagenicaItemData.Builder.of("anode_solution", Reagent.of(0xFF333333))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PROTEIN_EXTRACT_ACID = ReagenicaItemData.Builder.of("protein_extract_acid", Reagent.of(0xFFFF7F50))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PROTEIN_EXTRACT_NEU = ReagenicaItemData.Builder.of("protein_extract_neu", Reagent.of(0xFFFFd710))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> MEDIUM_AGAR = ReagenicaItemData.Builder.of("medium_agar", Reagent.of(0xFFFFd700))
                                                              .model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> CHLORINE = ReagenicaItemData.Builder.of("chlorine", Reagent.of(0xFFB8D200, () -> ReagenicaFluids.CHLORINE.fluid().get()))
                                                              .model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> HYDROGEN_CHLORIDE = ReagenicaItemData.Builder.of("hydrogen_chloride", Reagent.of(0xFF90BC00, () -> ReagenicaFluids.HYDROGEN_CHLORIDE.fluid().get()))
                                                              .model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> OXYGEN = ReagenicaItemData.Builder.of("oxygen", Reagent.of(0xFFfef4f4, () -> ReagenicaFluids.OXYGEN.fluid().get()))
                                                              .model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> HYDROGEN = ReagenicaItemData.Builder.of("hydrogen", Reagent.of(0xFFdddddd, () -> ReagenicaFluids.HYDROGEN.fluid().get()))
                                                              .model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> NITROGEN = ReagenicaItemData.Builder.of("nitrogen", Reagent.of(0xFFf0faff, () -> ReagenicaFluids.NITROGEN.fluid().get()))
                                                              .model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> NITROGEN_DIOXIDE = ReagenicaItemData.Builder.of("nitrogen_dioxide", Reagent.of(0xFFdb9a20))
                                                              .model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> NITROGEN_MONOXIDE = ReagenicaItemData.Builder.of("nitrogen_monoxide", Reagent.of(0xFFdd6f21))
                                                              .model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> NITROUS_OXIDE = ReagenicaItemData.Builder.of("nitrous_oxide", Reagent.of(0xFFde8f40))
                                                              .model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> ETHYLENE = ReagenicaItemData.Builder.of("ethylene", Reagent.of(0xFFcccccc, () -> ReagenicaFluids.ETHYLENE.fluid().get()))
                                                              .model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> CHLOROETHYLENE = ReagenicaItemData.Builder.of("chloroethylene", Reagent.of(0xFFa7bc60))
                                                              .model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> AMMONIA = ReagenicaItemData.Builder.of("ammonia", Reagent.of(0xFF83ccd2, () -> ReagenicaFluids.AMMONIA.fluid().get()))
                                                              .model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> COPPER_POWDER = ReagenicaItemData.Builder.of("copper_powder", Reagent.of(0xFFBB5535))
                                                              .model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> COPPER_OXIDE_REAGENT = ReagenicaItemData.Builder.of("copperoxide_reagent", Reagent.of(0xFF302833))
                                                              .model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> AGAR = ReagenicaItemData.Builder.of("agar", Reagent.of(0xFFF0F8FF))
                                                              .model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> SODIUM_NITRITE = ReagenicaItemData.Builder.of("sodium_nitrite", Reagent.of(0xFFede9b8))
                                                              .model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> SODIUM_PEROXIDE = ReagenicaItemData.Builder.of("sodium_peroxide", Reagent.of(0xFFdcd8c4))
                                                              .model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> AMMONIUM_HEXACHLOROIRIDATE = ReagenicaItemData.Builder.of("ammonium_hexachloroiridate", Reagent.of(0xFF6b3e1d))
                                                              .model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> IRIDIUM_DIOXIDE = ReagenicaItemData.Builder.of("iridium_dioxide", Reagent.of(0xFF26120a))
                                                              .model(ItemModelType.REAGENT_POWDER).rarity(Rarity.UNCOMMON).build();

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
      public Builder<I> rarity(Rarity rarity){
        return properties(p -> p.rarity(rarity));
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
