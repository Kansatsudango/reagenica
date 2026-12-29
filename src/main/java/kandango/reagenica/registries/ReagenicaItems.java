package kandango.reagenica.registries;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import kandango.reagenica.Reagenica;
import kandango.reagenica.item.ColoredPowderItem;
import kandango.reagenica.item.FertilizerItem;
import kandango.reagenica.item.Reagent;
import kandango.reagenica.item.StackableBowlFoodItem;
import kandango.reagenica.registries.ReagenicaItems.ReagenicaItemData.ItemModelType;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ReagenicaItems {
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Reagenica.MODID);
  public static final List<ReagenicaItemData<? extends Item>> itemDatas = new ArrayList<>();
  public static final List<ReagenicaCreativeTabs.CreativeTabContent> tabContents = new ArrayList<>();

  public static final ReagenicaItemData<Item> TESTTUBE = ReagenicaItemData.Builder.of("testtube").build();
  public static final ReagenicaItemData<Reagent> WATER = ReagenicaItemData.Builder.of("water", Reagent.of(0xFF1212A0, () -> Fluids.WATER)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> DISTILLED_WATER_TUBE = ReagenicaItemData.Builder.of("distilled_water", Reagent.of(0xFF4848C0, () -> ReagenicaFluids.DISTILLED_WATER.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> HYDROCHLORIC_ACID = ReagenicaItemData.Builder.of("hydrochloric_acid", Reagent.of(0xFF4CAF50, () -> ReagenicaFluids.HYDROCHLORIC_ACID.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SODIUM_HYDROXIDE = ReagenicaItemData.Builder.of("sodium_hydroxide", Reagent.of(0xFF2196F3, () -> ReagenicaFluids.SODIUM_HYDROXIDE.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SALT_WATER = ReagenicaItemData.Builder.of("salt_water", Reagent.of(0xFFb0e0e6, () -> ReagenicaFluids.SALT_WATER.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SULFURIC_ACID = ReagenicaItemData.Builder.of("sulfuric_acid", Reagent.of(0xFFDDAA22, () -> ReagenicaFluids.SULFURIC_ACID.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> DILUTE_SULFURIC_ACID = ReagenicaItemData.Builder.of("dilute_sulfuric_acid", Reagent.of(0xFFDDCF7C, () -> ReagenicaFluids.DILUTE_SULFURIC_ACID.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NITRIC_ACID = ReagenicaItemData.Builder.of("nitric_acid", Reagent.of(0xFFFFC014)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NITROUS_ACID = ReagenicaItemData.Builder.of("nitrous_acid", Reagent.of(0xFFf2aa98)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> MIXED_ACID = ReagenicaItemData.Builder.of("mixed_acid", Reagent.of(0xFFffa500)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> AQUA_REGIA = ReagenicaItemData.Builder.of("aqua_regia", Reagent.of(0xFFFA8072, () -> ReagenicaFluids.AQUA_REGIA.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> GOLD_SOLUTION = ReagenicaItemData.Builder.of("gold_solution", Reagent.of(0xFFffd700, () -> ReagenicaFluids.GOLD_SOLUTION.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SILVER_SOLUTION = ReagenicaItemData.Builder.of("silver_solution", Reagent.of(0xFF87cefa, () -> ReagenicaFluids.SILVER_SOLUTION.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PLATINUM_SOLUTION = ReagenicaItemData.Builder.of("platinum_solution", Reagent.of(0xFFdda0dd, () -> ReagenicaFluids.PLATINUM_SOLUTION.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SODIUM_PEROXIDE_MELT = ReagenicaItemData.Builder.of("sodium_peroxide_melt", Reagent.of(0xFFdcd8c4)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> IRIDIUM_SOLUTION = ReagenicaItemData.Builder.of("iridium_solution", Reagent.of(0xFFbde07d)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Reagent> IRIDIUM_SOLUTION_NEU = ReagenicaItemData.Builder.of("iridium_solution_neu", Reagent.of(0xFFe2dc7f)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Reagent> ALUMINA_MELT = ReagenicaItemData.Builder.of("alumina_melt", Reagent.of(0xFFcc9988, () -> ReagenicaFluids.ALUMINA_MELT.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SODIUM_CHLORIDE_MELT = ReagenicaItemData.Builder.of("sodium_chloride_melt", Reagent.of(0xFFcdd69e, () -> ReagenicaFluids.SODIUM_CHLORIDE_MELT.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> BIOETHANOL = ReagenicaItemData.Builder.of("bioethanol", Reagent.of(0xffffddbb, () -> ReagenicaFluids.BIOETHANOL.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ETHANOL = ReagenicaItemData.Builder.of("ethanol", Reagent.of(0xFFDDDDDD, () -> ReagenicaFluids.ETHANOL.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> METHANOL = ReagenicaItemData.Builder.of("methanol", Reagent.of(0xFFCCCCCC)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PHOSPHORIC_ACID = ReagenicaItemData.Builder.of("phosphoric_acid", Reagent.of(0xFFFFA07A, () -> ReagenicaFluids.PHOSPHORIC_ACID.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> DIAMMONIUM_PHOSPHATE = ReagenicaItemData.Builder.of("diammonium_phosphate", Reagent.of(0xFFF9D284)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> COPPER_SULFATE = ReagenicaItemData.Builder.of("copper_sulfate", Reagent.of(0xFF00AAFF, () -> ReagenicaFluids.COPPER_SULFATE.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SODIUM_SULFATE = ReagenicaItemData.Builder.of("sodium_sulfate", Reagent.of(0xFF20B2AA)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> CRUDE_OIL = ReagenicaItemData.Builder.of("crude_oil", Reagent.of(0xFF222222, () -> ReagenicaFluids.CRUDE_OIL.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> DIESEL_FUEL = ReagenicaItemData.Builder.of("diesel_fuel", Reagent.of(0xFF00ff7f, () -> ReagenicaFluids.DIESEL_FUEL.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NAPHTHA = ReagenicaItemData.Builder.of("naphtha", Reagent.of(0xFFFFFF00, () -> ReagenicaFluids.NAPHTHA.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> BENZENE = ReagenicaItemData.Builder.of("benzene", Reagent.of(0xFF808080, () -> ReagenicaFluids.BENZENE.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NITROBENZENE = ReagenicaItemData.Builder.of("nitrobenzene", Reagent.of(0xFFFFD733)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ANILINIUM_CHLORIDE = ReagenicaItemData.Builder.of("anilinium_chloride", Reagent.of(0xFFADFF2F)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ANILINE = ReagenicaItemData.Builder.of("aniline", Reagent.of(0xFF9ACD32)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> DIMETHYLANILINE = ReagenicaItemData.Builder.of("dimethylaniline", Reagent.of(0xFF9bba4c)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> BENZENEDIAZONIUM_CHLORIDE = ReagenicaItemData.Builder.of("benzenediazonium_chloride", Reagent.of(0xFFeacb31)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> RED_AZO = ReagenicaItemData.Builder.of("red_azo_dye", Reagent.of(0xFFff0582)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ORANGE_AZO = ReagenicaItemData.Builder.of("p_phenylazophenol", Reagent.of(0xFFeacb31)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> YELLOW_AZO = ReagenicaItemData.Builder.of("yellow_azo_dye", Reagent.of(0xFFfff200)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> GREEN_AZO = ReagenicaItemData.Builder.of("green_azo_dye", Reagent.of(0xFF17e800)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> BLUE_AZO = ReagenicaItemData.Builder.of("blue_azo_dye", Reagent.of(0xFF00ffd8)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PURPLE_AZO = ReagenicaItemData.Builder.of("purple_azo_dye", Reagent.of(0xFFc300ff)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PHENOL = ReagenicaItemData.Builder.of("phenol", Reagent.of(0xFF8E8EFF)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NITROPHENOL = ReagenicaItemData.Builder.of("nitrophenol", Reagent.of(0xFFf2bd8c)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> AMINOPHENOL = ReagenicaItemData.Builder.of("aminophenol", Reagent.of(0xFFeddc89)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> BENZENE_DISULFONIC = ReagenicaItemData.Builder.of("benzene_disulfonic", Reagent.of(0xFFeac175)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> RESORCINOL = ReagenicaItemData.Builder.of("resorcinol", Reagent.of(0xFFc0e8e5)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> NITROANILINE = ReagenicaItemData.Builder.of("nitroaniline", Reagent.of(0xFFf7e75b)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> CYCLOHEXANE = ReagenicaItemData.Builder.of("cyclohexane", Reagent.of(0xFFD3D3D3)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ADIPIC_ACID = ReagenicaItemData.Builder.of("adipic_acid", Reagent.of(0xFFFFB7B7)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ADIPAMIDE = ReagenicaItemData.Builder.of("adipamide", Reagent.of(0xFFFFCCFF)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> HEXAMETHYLENE_DIAMINE = ReagenicaItemData.Builder.of("hexamethylene_diamine", Reagent.of(0xFFD1FFFF)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> SLAG_SOLUTION = ReagenicaItemData.Builder.of("slag_solution", Reagent.of(0xFF333333)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> ANODE_SOLUTION = ReagenicaItemData.Builder.of("anode_solution", Reagent.of(0xFF333333)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PROTEIN_EXTRACT_ACID = ReagenicaItemData.Builder.of("protein_extract_acid", Reagent.of(0xFFFF7F50)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> PROTEIN_EXTRACT_NEU = ReagenicaItemData.Builder.of("protein_extract_neu", Reagent.of(0xFFFFd710)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> MEDIUM_AGAR = ReagenicaItemData.Builder.of("medium_agar", Reagent.of(0xFFFFd700)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).build();
  public static final ReagenicaItemData<Reagent> CHLORINE = ReagenicaItemData.Builder.of("chlorine", Reagent.of(0xFFB8D200, () -> ReagenicaFluids.CHLORINE.fluid().get())).model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> HYDROGEN_CHLORIDE = ReagenicaItemData.Builder.of("hydrogen_chloride", Reagent.of(0xFF90BC00, () -> ReagenicaFluids.HYDROGEN_CHLORIDE.fluid().get())).model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> OXYGEN = ReagenicaItemData.Builder.of("oxygen", Reagent.of(0xFFfef4f4, () -> ReagenicaFluids.OXYGEN.fluid().get())).model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> HYDROGEN = ReagenicaItemData.Builder.of("hydrogen", Reagent.of(0xFFdddddd, () -> ReagenicaFluids.HYDROGEN.fluid().get())).model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> NITROGEN = ReagenicaItemData.Builder.of("nitrogen", Reagent.of(0xFFf0faff, () -> ReagenicaFluids.NITROGEN.fluid().get())).model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> NITROGEN_DIOXIDE = ReagenicaItemData.Builder.of("nitrogen_dioxide", Reagent.of(0xFFdb9a20)).model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> NITROGEN_MONOXIDE = ReagenicaItemData.Builder.of("nitrogen_monoxide", Reagent.of(0xFFdd6f21)).model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> NITROUS_OXIDE = ReagenicaItemData.Builder.of("nitrous_oxide", Reagent.of(0xFFde8f40)).model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> ETHYLENE = ReagenicaItemData.Builder.of("ethylene", Reagent.of(0xFFcccccc, () -> ReagenicaFluids.ETHYLENE.fluid().get())).model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> CHLOROETHYLENE = ReagenicaItemData.Builder.of("chloroethylene", Reagent.of(0xFFa7bc60)).model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> AMMONIA = ReagenicaItemData.Builder.of("ammonia", Reagent.of(0xFF83ccd2, () -> ReagenicaFluids.AMMONIA.fluid().get())).model(ItemModelType.REAGENT_GAS).build();
  public static final ReagenicaItemData<Reagent> COPPER_POWDER = ReagenicaItemData.Builder.of("copper_powder", Reagent.of(0xFFBB5535)).model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> COPPER_OXIDE_REAGENT = ReagenicaItemData.Builder.of("copperoxide_reagent", Reagent.of(0xFF302833)).model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> AGAR = ReagenicaItemData.Builder.of("agar", Reagent.of(0xFFF0F8FF)).model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> SODIUM_NITRITE = ReagenicaItemData.Builder.of("sodium_nitrite", Reagent.of(0xFFede9b8)).model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> SODIUM_PEROXIDE = ReagenicaItemData.Builder.of("sodium_peroxide", Reagent.of(0xFFdcd8c4)).model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> AMMONIUM_HEXACHLOROIRIDATE = ReagenicaItemData.Builder.of("ammonium_hexachloroiridate", Reagent.of(0xFF6b3e1d)).model(ItemModelType.REAGENT_POWDER).build();
  public static final ReagenicaItemData<Reagent> IRIDIUM_DIOXIDE = ReagenicaItemData.Builder.of("iridium_dioxide", Reagent.of(0xFF26120a)).model(ItemModelType.REAGENT_POWDER).rarity(Rarity.UNCOMMON).build();

  public static final ReagenicaItemData<Item> EASY_TORCH = ReagenicaItemData.Builder.of("easy_torch").properties(p -> p.durability(32)).build();
  public static final ReagenicaItemData<Item> ALCHOHOL_LAMP = ReagenicaItemData.Builder.of("alchohol_lamp").properties(p -> p.durability(512)).build();
  
  public static final ReagenicaItemData<Item> RAW_LEAD = ReagenicaItemData.Builder.of("raw_lead").build();
  public static final ReagenicaItemData<Item> RAW_CHALCOPYRITE = ReagenicaItemData.Builder.of("raw_chalcopyrite").build();
  public static final ReagenicaItemData<Item> RAW_BAUXITE = ReagenicaItemData.Builder.of("raw_bauxite").build();
  public static final ReagenicaItemData<Item> RAW_APATITE = ReagenicaItemData.Builder.of("raw_apatite").build();
  public static final ReagenicaItemData<Item> OIL_SAND = ReagenicaItemData.Builder.of("oilsand").build();
  public static final ReagenicaItemData<Item> RAW_IRIDIUM = ReagenicaItemData.Builder.of("raw_iridium").rarity(Rarity.UNCOMMON).build();

  public static final ReagenicaItemData<Item> POWDER_LEAD = ReagenicaItemData.Builder.of("powder_lead").build();
  public static final ReagenicaItemData<Item> POWDER_CHALCOPYRITE = ReagenicaItemData.Builder.of("powder_chalcopyrite").build();
  public static final ReagenicaItemData<Item> POWDER_BAUXITE = ReagenicaItemData.Builder.of("powder_bauxite").build();
  public static final ReagenicaItemData<Item> POWDER_APATITE = ReagenicaItemData.Builder.of("powder_apatite").build();
  public static final ReagenicaItemData<Item> POWDER_GOLD_ORE = ReagenicaItemData.Builder.of("powder_gold_ore").build();
  public static final ReagenicaItemData<Item> POWDER_IRON_ORE = ReagenicaItemData.Builder.of("powder_iron_ore").build();
  public static final ReagenicaItemData<Item> POWDER_IRIDIUM = ReagenicaItemData.Builder.of("powder_iridium_ore").rarity(Rarity.UNCOMMON).build();
  
  public static final ReagenicaItemData<Item> LEAD_INGOT = ReagenicaItemData.Builder.of("lead_ingot").build();
  public static final ReagenicaItemData<Item> REFINED_COPPER_INGOT = ReagenicaItemData.Builder.of("refined_copper_ingot").build();
  public static final ReagenicaItemData<Item> ALUMINIUM_INGOT = ReagenicaItemData.Builder.of("aluminium_ingot").build();
  public static final ReagenicaItemData<Item> SILVER_INGOT = ReagenicaItemData.Builder.of("silver_ingot").rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Item> PLATINUM_INGOT = ReagenicaItemData.Builder.of("platinum_ingot").rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Item> URANIUM_INGOT = ReagenicaItemData.Builder.of("uranium_ingot").build();
  public static final ReagenicaItemData<Item> IRRADIATED_URANIUM_INGOT = ReagenicaItemData.Builder.of("neutron_irradiated_uranium").build();
  public static final ReagenicaItemData<Item> COBALT_INGOT = ReagenicaItemData.Builder.of("cobalt_ingot").build();
  public static final ReagenicaItemData<Item> PLUTONIUM_INGOT = ReagenicaItemData.Builder.of("plutonium_ingot").build();
  public static final ReagenicaItemData<Item> REINFORCED_INGOT = ReagenicaItemData.Builder.of("reinforced_ingot").build();
  public static final ReagenicaItemData<Item> SODIUM_INGOT = ReagenicaItemData.Builder.of("sodium_ingot").build();
  public static final ReagenicaItemData<Item> IRIDIUM_INGOT = ReagenicaItemData.Builder.of("iridium_ingot").rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Item> PINK_GOLD_INGOT = ReagenicaItemData.Builder.of("pink_gold_ingot").build();

  public static final ReagenicaItemData<ColoredPowderItem> IRON_OXIDE =ReagenicaItemData.Builder.of("iron_oxide", p -> new ColoredPowderItem(p, 0xFF8B0000)).model(ItemModelType.INDUSTRY_POWDER).build();
  public static final ReagenicaItemData<ColoredPowderItem> COPPER_OXIDE =ReagenicaItemData.Builder.of("copper_oxide", p -> new ColoredPowderItem(p, 0xFF222222)).model(ItemModelType.INDUSTRY_POWDER).build();
  public static final ReagenicaItemData<ColoredPowderItem> LEAD_OXIDE =ReagenicaItemData.Builder.of("lead_oxide", p -> new ColoredPowderItem(p, 0xFFf9c89b)).model(ItemModelType.INDUSTRY_POWDER).build();
  public static final ReagenicaItemData<ColoredPowderItem> ALUMINIUM_HYDROXIDE =ReagenicaItemData.Builder.of("aluminium_hydroxide", p -> new ColoredPowderItem(p, 0xFFEEEEEE)).model(ItemModelType.INDUSTRY_POWDER).build();
  public static final ReagenicaItemData<ColoredPowderItem> ALUMINA =ReagenicaItemData.Builder.of("alumina", p -> new ColoredPowderItem(p, 0xFFFAF0E6)).model(ItemModelType.INDUSTRY_POWDER).build();
  public static final ReagenicaItemData<ColoredPowderItem> SALT =ReagenicaItemData.Builder.of("salt", p -> new ColoredPowderItem(p, 0xFFF0F8FF)).model(ItemModelType.INDUSTRY_POWDER).build();
  public static final ReagenicaItemData<ColoredPowderItem> CALCIUM_SULFATE =ReagenicaItemData.Builder.of("calcium_sulfate", p -> new ColoredPowderItem(p,0xFFFFFFE0)).model(ItemModelType.INDUSTRY_POWDER).build();
  public static final ReagenicaItemData<ColoredPowderItem> SULFUR =ReagenicaItemData.Builder.of("sulfur", p -> new ColoredPowderItem(p, 0xFFF2EA13)).model(ItemModelType.INDUSTRY_POWDER).build();
  public static final ReagenicaItemData<Item> POWDER_CRYOLITE = ReagenicaItemData.Builder.of("powder_cryolite").build();
  public static final ReagenicaItemData<Item> ALUMINA_WITH_CRYOLITE = ReagenicaItemData.Builder.of("alumina_with_cryolite").build();
  public static final ReagenicaItemData<Item> WOOD_CHIPS = ReagenicaItemData.Builder.of("wood_chips").build();
  public static final ReagenicaItemData<Item> URANIUM_NUGGET = ReagenicaItemData.Builder.of("uranium_nugget").build();
  public static final ReagenicaItemData<Item> COBALT_NUGGET = ReagenicaItemData.Builder.of("cobalt_nugget").build();
  public static final ReagenicaItemData<Item> PLUTONIUM_NUGGET = ReagenicaItemData.Builder.of("plutonium_nugget").rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Item> IRIDIUM_NUGGET = ReagenicaItemData.Builder.of("pure_iridium_powder").rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Item> ANODE_SLIME = ReagenicaItemData.Builder.of("anode_slime").build();
  public static final ReagenicaItemData<Item> SLAG = ReagenicaItemData.Builder.of("slag").build();
  public static final ReagenicaItemData<Item> ALUMINIUM_CATALYST = ReagenicaItemData.Builder.of("aluminium_catalyst").durability(256).build();
  public static final ReagenicaItemData<Item> COPPER_CATALYST = ReagenicaItemData.Builder.of("copper_catalyst").durability(128).build();
  public static final ReagenicaItemData<Item> PHOSPHORIC_ACID_CATALYST = ReagenicaItemData.Builder.of("phosphoric_acid_catalyst").durability(128).build();
  public static final ReagenicaItemData<Item> PLATINUM_CATALYST = ReagenicaItemData.Builder.of("platinum_catalyst").durability(5120).rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Item> TRACE_SILVER = ReagenicaItemData.Builder.of("trace_silver").build();
  public static final ReagenicaItemData<Item> SILVER_NUGGET = ReagenicaItemData.Builder.of("silver_nugget").build();
  public static final ReagenicaItemData<Item> TRACE_PLATINUM = ReagenicaItemData.Builder.of("trace_platinum").build();
  public static final ReagenicaItemData<Item> PLATINUM_NUGGET = ReagenicaItemData.Builder.of("platinum_nugget").build();
  public static final ReagenicaItemData<Item> POLYETHYLENE = ReagenicaItemData.Builder.of("polyethylene").build();
  public static final ReagenicaItemData<Item> PVC = ReagenicaItemData.Builder.of("pvc").build();
  public static final ReagenicaItemData<Item> NYLON_PELLET = ReagenicaItemData.Builder.of("nylon_pellet").build();
  public static final ReagenicaItemData<Item> NYLON_STRING = ReagenicaItemData.Builder.of("nylon_string").build();
  public static final ReagenicaItemData<Item> COPPER_FILTER = ReagenicaItemData.Builder.of("copper_filter").durability(40).build();
  public static final ReagenicaItemData<Item> SILVER_FILTER = ReagenicaItemData.Builder.of("silver_filter").durability(600).rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Item> PLATINUM_FILTER = ReagenicaItemData.Builder.of("platinum_filter").durability(2400).rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Item> CARBON_FILTER = ReagenicaItemData.Builder.of("carbon_filter").durability(256).build();
  public static final ReagenicaItemData<Item> GEOLOGIST_ROD = ReagenicaItemData.Builder.of("geologist_rod").marker().build();
  public static final ReagenicaItemData<Item> KAGURASUZU = ReagenicaItemData.Builder.of("kagurasuzu").marker().build();
  public static final ReagenicaItemData<Item> IRIDIUM_UPGRADE_STH = ReagenicaItemData.Builder.of("iridium_upgrade_smithing_template").marker().build();
  public static final ReagenicaItemData<Item> CRYSTAL_DETECTOR_BASE = ReagenicaItemData.Builder.of("crystal_detector_base").marker().build();
  public static final ReagenicaItemData<Item> AQUAMARINE_DETECTOR = ReagenicaItemData.Builder.of("crystal_detector_aquamarine").marker().build();
  public static final ReagenicaItemData<Item> EMERALD_DETECTOR = ReagenicaItemData.Builder.of("crystal_detector_emerald").marker().build();
  public static final ReagenicaItemData<Item> RED_BERYL_DETECTOR = ReagenicaItemData.Builder.of("crystal_detector_red_beryl").marker().build();
  public static final ReagenicaItemData<Item> CITRINE_DETECTOR = ReagenicaItemData.Builder.of("crystal_detector_citrine").marker().build();
  public static final ReagenicaItemData<Item> ROSE_QUARTZ_DETECTOR = ReagenicaItemData.Builder.of("crystal_detector_rose_quartz").marker().build();
  public static final ReagenicaItemData<Item> MORION_DETECTOR = ReagenicaItemData.Builder.of("crystal_detector_morion").marker().build();
  public static final ReagenicaItemData<Item> LAPISQUARTZ_DETECTOR = ReagenicaItemData.Builder.of("crystal_detector_lapisquartz").marker().build();
  public static final ReagenicaItemData<Item> PERIDOT_DETECTOR = ReagenicaItemData.Builder.of("crystal_detector_peridot").marker().build();
  
  public static final ReagenicaItemData<Item> URANIUM_FUEL_ROD = ReagenicaItemData.Builder.of("uranium_fuel_rod").durability(3600).rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Item> MOX_FUEL_ROD = ReagenicaItemData.Builder.of("mox_fuel_rod").durability(1800).rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Item> DEPLETED_FUEL_ROD = ReagenicaItemData.Builder.of("depleted_fuel_rod").build();
  public static final ReagenicaItemData<Item> COBALT_CAPSULE = ReagenicaItemData.Builder.of("cobalt_capsule").rarity(Rarity.UNCOMMON).durability(256).build();
  public static final ReagenicaItemData<Item> PLUTONIUM_PELLET = ReagenicaItemData.Builder.of("plutonium_pellet").properties(p -> p.stacksTo(1)).build();
  public static final ReagenicaItemData<Item> MOX_FUEL = ReagenicaItemData.Builder.of("mox_fuel").rarity(Rarity.UNCOMMON).build();
  public static final ReagenicaItemData<Item> SMOKY_QUARTZ = ReagenicaItemData.Builder.of("smoky_quartz").build();

  public static final ReagenicaItemData<Item> COPPER_ELECTRODE = ReagenicaItemData.Builder.of("copper_electrode").durability(60).build();
  public static final ReagenicaItemData<Item> REFINED_COPPER_ELECTRODE = ReagenicaItemData.Builder.of("refined_copper_electrode").durability(256).build();
  public static final ReagenicaItemData<Item> CARBON_ELECTRODE = ReagenicaItemData.Builder.of("carbon_electrode").durability(256).build();
  public static final ReagenicaItemData<Item> GOLD_ELECTRODE = ReagenicaItemData.Builder.of("gold_electrode").durability(128).build();
  public static final ReagenicaItemData<Item> PLATINUM_ELECTRODE = ReagenicaItemData.Builder.of("platinum_electrode").durability(2560).rarity(Rarity.RARE).build();
  public static final ReagenicaItemData<Item> THIN_PLATINUM_ELECTRODE = ReagenicaItemData.Builder.of("thin_platinum_electrode").durability(768).rarity(Rarity.RARE).build();

  public static final ReagenicaItemData<Item> ORE_BAG = ReagenicaItemData.Builder.of("ore_bag").marker().build();
  public static final ReagenicaItemData<Item> CRYSTAL_BAG = ReagenicaItemData.Builder.of("crystal_bag").marker().build();
  public static final ReagenicaItemData<Item> FARMING_BAG = ReagenicaItemData.Builder.of("farming_bag").marker().build();
  public static final ReagenicaItemData<Item> NYLON_BAG = ReagenicaItemData.Builder.of("nylon_bag").marker().build();
  public static final ReagenicaItemData<Item> PLATINUM_BAG = ReagenicaItemData.Builder.of("platinum_bag").marker().build();
  public static final ReagenicaItemData<Item> IRIDIUM_BAG = ReagenicaItemData.Builder.of("iridium_bag").rarity(Rarity.UNCOMMON).marker().build();
  public static final ReagenicaItemData<FertilizerItem> FERTILIZER = ReagenicaItemData.Builder.of("fertilizer", FertilizerItem::new).build();
  public static final ReagenicaItemData<Item> PHOSPHO_FERTILIZER = ReagenicaItemData.Builder.of("phospho_fertilizer").marker().build();
  public static final ReagenicaItemData<Item> MUSHROOM_FERTILIZER = ReagenicaItemData.Builder.of("mushroom_fertilizer").marker().build();
  public static final ReagenicaItemData<Item> HYDRANGEA_CREATOR = ReagenicaItemData.Builder.of("hydrangea_creator").marker().build();
  public static final ReagenicaItemData<Item> MINEWIPE = ReagenicaItemData.Builder.of("minewipe").marker().build();
  public static final ReagenicaItemData<Item> SILVER_ARROW = ReagenicaItemData.Builder.of("silver_arrow").marker().build();
  public static final ReagenicaItemData<Item> SILVER_BOW = ReagenicaItemData.Builder.of("silver_bow").marker().build();
  public static final ReagenicaItemData<Item> LAMP_LINKER = ReagenicaItemData.Builder.of("lamp_linker").marker().build();
  public static final ReagenicaItemData<Item> ONSEN_DETECTER = ReagenicaItemData.Builder.of("geological_surveyor").marker().build();
  public static final ReagenicaItemData<Item> UV_LAMP = ReagenicaItemData.Builder.of("uv_lamp").durability(256).build();
  public static final ReagenicaItemData<Item> ETHANOL_FUEL = ReagenicaItemData.Builder.of("ethanol_fuel_pellet").build();

  public static final ReagenicaItemData<Item> COAL_COMPASS = ReagenicaItemData.Builder.of("location_compass_coal").marker().build();
  public static final ReagenicaItemData<Item> IRON_COMPASS = ReagenicaItemData.Builder.of("location_compass_iron").marker().build();
  public static final ReagenicaItemData<Item> GOLD_COMPASS = ReagenicaItemData.Builder.of("location_compass_gold").marker().build();
  public static final ReagenicaItemData<Item> LAPIS_COMPASS = ReagenicaItemData.Builder.of("location_compass_lapis").marker().build();
  public static final ReagenicaItemData<Item> REDSTONE_COMPASS = ReagenicaItemData.Builder.of("location_compass_redstone").marker().build();
  public static final ReagenicaItemData<Item> EMERALD_COMPASS = ReagenicaItemData.Builder.of("location_compass_emerald").marker().build();
  public static final ReagenicaItemData<Item> DIAMOND_COMPASS = ReagenicaItemData.Builder.of("location_compass_diamond").marker().build();
  public static final ReagenicaItemData<Item> LEAD_COMPASS = ReagenicaItemData.Builder.of("location_compass_lead").marker().build();
  public static final ReagenicaItemData<Item> AQUAMARINE_AMULET = ReagenicaItemData.Builder.of("aquamarine_amulet").marker().build();
  public static final ReagenicaItemData<Item> EMERALD_AMULET = ReagenicaItemData.Builder.of("emerald_amulet").marker().build();
  public static final ReagenicaItemData<Item> CITRINE_AMULET = ReagenicaItemData.Builder.of("citrine_amulet").marker().build();
  public static final ReagenicaItemData<Item> RED_BERYL_AMULET = ReagenicaItemData.Builder.of("red_beryl_amulet").marker().build();
  public static final ReagenicaItemData<Item> PERIDOT_AMULET = ReagenicaItemData.Builder.of("peridot_amulet").marker().build();
  public static final ReagenicaItemData<Item> ROSE_QUARTZ_AMULET = ReagenicaItemData.Builder.of("rose_quartz_amulet").marker().build();
  public static final ReagenicaItemData<Item> MORION_AMULET = ReagenicaItemData.Builder.of("morion_amulet").marker().build();
  public static final ReagenicaItemData<Item> LAPISQUARTZ_AMULET = ReagenicaItemData.Builder.of("lapisquartz_amulet").marker().build();
  public static final ReagenicaItemData<Item> CRATER_MAP_KIT = ReagenicaItemData.Builder.of("crater_map_book").marker().build();
  public static final ReagenicaItemData<Item> VOLCANO_MAP_KIT = ReagenicaItemData.Builder.of("volcano_map_book").marker().build();

  public static final ReagenicaItemData<Item> FILLET_KNIFE = ReagenicaItemData.Builder.of("fillet_knife").properties(p -> p.sword(ToolMaterial.IRON, 4.0f, 1.6f)).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  static {
    tabContents.add(new StackInCreativeTab(() -> ReagenicaBlocks.ONION.item().get().getDefaultInstance(), ReagenicaCreativeTabs.FOODS::key));
  }
  public static final ReagenicaItemData<Item> PURPLE_ONION = ReagenicaItemData.Builder.of("purple_onion").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  static {
    tabContents.add(new StackInCreativeTab(() -> ReagenicaBlocks.RICE.item().get().getDefaultInstance(), ReagenicaCreativeTabs.FOODS::key));
    tabContents.add(new StackInCreativeTab(() -> ReagenicaBlocks.SOYBEANS.item().get().getDefaultInstance(), ReagenicaCreativeTabs.FOODS::key));
    tabContents.add(new StackInCreativeTab(() -> ReagenicaBlocks.CORN.item().get().getDefaultInstance(), ReagenicaCreativeTabs.FOODS::key));
    tabContents.add(new StackInCreativeTab(() -> ReagenicaBlocks.TOMATO.item().get().getDefaultInstance(), ReagenicaCreativeTabs.FOODS::key));
    tabContents.add(new StackInCreativeTab(() -> ReagenicaBlocks.MIZUNA.item().get().getDefaultInstance(), ReagenicaCreativeTabs.FOODS::key));
  }
  public static final ReagenicaItemData<Item> GINKGO_NUTS = ReagenicaItemData.Builder.of("ginkgo_nuts").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> FIG = ReagenicaItemData.Builder.of("fig").food(3, 0.3f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> GRAPE = ReagenicaItemData.Builder.of("grape").food(3, 0.3f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> SODIUM_NITRITE_FOOD = ReagenicaItemData.Builder.of("sodium_nitrite_food_additive").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> KOJI = ReagenicaItemData.Builder.of("koji").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> MISO = ReagenicaItemData.Builder.of("miso").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Reagent> SOY_SAUCE = ReagenicaItemData.Builder.of("soy_sauce", Reagent.of(0xFF431606, () -> ReagenicaFluids.SOY_SAUCE.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Reagent> COOKING_SAKE = ReagenicaItemData.Builder.of("cooking_sake", Reagent.of(0xFFFFFFE0, () -> ReagenicaFluids.COOKING_SAKE.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Reagent> MIRIN = ReagenicaItemData.Builder.of("mirin", Reagent.of(0xFFF8E58C, () -> ReagenicaFluids.MIRIN.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Reagent> WINE = ReagenicaItemData.Builder.of("wine", Reagent.of(0xFF59006b, () -> ReagenicaFluids.WINE.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Reagent> RICE_VINEGAR = ReagenicaItemData.Builder.of("rice_vinegar", Reagent.of(0xFFe0bc67, () -> ReagenicaFluids.RICE_VINEGAR.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Reagent> FRUIT_VINEGAR = ReagenicaItemData.Builder.of("fruit_vinegar", Reagent.of(0xFFc93264, () -> ReagenicaFluids.FRUIT_VINEGAR.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Reagent> MILK = ReagenicaItemData.Builder.of("milk", Reagent.of(0xFFFFFFFF)).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Reagent> COOKING_OIL = ReagenicaItemData.Builder.of("cooking_oil", Reagent.of(0xFFf8cb60, () -> ReagenicaFluids.COOKING_OIL.fluid().get())).returns(TESTTUBE.item::get).model(ItemModelType.REAGENT_FLUID).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> TEMPURA_KOROMO = ReagenicaItemData.Builder.of("tempura_koromo").durability(64).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> BATTER = ReagenicaItemData.Builder.of("batter_and_bread_crumbs").durability(64).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  
  public static final ReagenicaItemData<Item> IKURA = ReagenicaItemData.Builder.of("ikura").food(4, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> TARAKO = ReagenicaItemData.Builder.of("tarako").food(4, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> MENTAIKO = ReagenicaItemData.Builder.of("mentaiko").food(6, 0.8f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> SALMON_FLAKE = ReagenicaItemData.Builder.of("salmon_flake").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> DOUGH = ReagenicaItemData.Builder.of("dough").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> NOODLE = ReagenicaItemData.Builder.of("noodle").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> MAYONNAISE = ReagenicaItemData.Builder.of("mayonnaise").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> APPLE_JAM = ReagenicaItemData.Builder.of("apple_jam").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> BERRY_JAM = ReagenicaItemData.Builder.of("berry_jam").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> FIG_JAM = ReagenicaItemData.Builder.of("fig_jam").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();

  public static final ReagenicaItemData<StackableBowlFoodItem> GOHAN = ReagenicaItemData.Builder.of("gohan", StackableBowlFoodItem::new).food(5, 0.8f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> ONION_SOUP = ReagenicaItemData.Builder.of("onion_soup", StackableBowlFoodItem::new).food(6, 0.8f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> BEANS_SOUP = ReagenicaItemData.Builder.of("beans_soup", StackableBowlFoodItem::new).food(6, 0.8f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> TOMATO_SOUP = ReagenicaItemData.Builder.of("tomato_soup", StackableBowlFoodItem::new).food(6, 0.8f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> CORN_SOUP = ReagenicaItemData.Builder.of("corn_soup", StackableBowlFoodItem::new).food(6, 0.8f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> POT_AU_FEU = ReagenicaItemData.Builder.of("pot_au_feu", StackableBowlFoodItem::new).food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> SEASONED_GOHAN = ReagenicaItemData.Builder.of("seasoned_gohan", StackableBowlFoodItem::new).food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> MAITAKE_SALMON_GOHAN = ReagenicaItemData.Builder.of("maitake_salmon_gohan", StackableBowlFoodItem::new).food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> MATSUTAKE_GOHAN = ReagenicaItemData.Builder.of("matsutake_gohan", StackableBowlFoodItem::new).food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> NIKUJAGA = ReagenicaItemData.Builder.of("nikujaga", StackableBowlFoodItem::new).food(10, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> CHIKUZENNI = ReagenicaItemData.Builder.of("chikuzenni", StackableBowlFoodItem::new).food(10, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> MISO_SOUP = ReagenicaItemData.Builder.of("miso_soup", StackableBowlFoodItem::new).food(5, 0.8f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> OYAKODON = ReagenicaItemData.Builder.of("oyakodon", StackableBowlFoodItem::new).food(10, 0.8f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> CREAM_STEW = ReagenicaItemData.Builder.of("cream_stew", StackableBowlFoodItem::new).food(7, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> PORK_ONION = ReagenicaItemData.Builder.of("pork_onion", StackableBowlFoodItem::new).food(8, 1.0f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> PORK_MISO = ReagenicaItemData.Builder.of("pork_miso_grill", StackableBowlFoodItem::new).food(8, 1.0f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> CHICKEN_SAUTE = ReagenicaItemData.Builder.of("chicken_saute", StackableBowlFoodItem::new).food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> CHICKEN_POTATO = ReagenicaItemData.Builder.of("chicken_saute_with_potato", StackableBowlFoodItem::new).food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> BEEF_STEW = ReagenicaItemData.Builder.of("beef_stew", StackableBowlFoodItem::new).food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> MEAT_WINE = ReagenicaItemData.Builder.of("meat_wine", StackableBowlFoodItem::new).food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> MEATSAUCE_PASTA = ReagenicaItemData.Builder.of("meatsauce_spaghetti", StackableBowlFoodItem::new).food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> MINESTRONE = ReagenicaItemData.Builder.of("minestrone", StackableBowlFoodItem::new).food(7, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> SIMMERED_MIZUNA = ReagenicaItemData.Builder.of("simmered_mizuna_and_mushroom", StackableBowlFoodItem::new).food(8, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> SALMON_MARINADE = ReagenicaItemData.Builder.of("salmon_marinade", StackableBowlFoodItem::new).food(7, 0.8f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> NANBANZUKE = ReagenicaItemData.Builder.of("nanbanzuke", StackableBowlFoodItem::new).food(7, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> CANDIED_FIG = ReagenicaItemData.Builder.of("candied_fig", StackableBowlFoodItem::new).food(6, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> CHAWANMUSHI = ReagenicaItemData.Builder.of("chawanmushi", StackableBowlFoodItem::new).food(8, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> FIG_AND_MEAT_SAUTE = ReagenicaItemData.Builder.of("fig_and_meat_saute", StackableBowlFoodItem::new).food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> GINKGO_GOHAN = ReagenicaItemData.Builder.of("ginkgo_gohan", StackableBowlFoodItem::new).food(7, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> GARDEN_SALAD = ReagenicaItemData.Builder.of("garden_salad", StackableBowlFoodItem::new).food(10, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<StackableBowlFoodItem> FRUIT_SALAD = ReagenicaItemData.Builder.of("fruit_salad", StackableBowlFoodItem::new).food(10, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> ROASTED_SOYBEANS = ReagenicaItemData.Builder.of("roasted_soybeans").food(5, 0.5f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> ROASTED_GINKGO = ReagenicaItemData.Builder.of("roasted_ginkgo").food(5, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> COOKED_ONION = ReagenicaItemData.Builder.of("cooked_onion").food(5, 0.5f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> POPCORN = ReagenicaItemData.Builder.of("popcorn").food(5, 0.5f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> COOKED_MATSUTAKE = ReagenicaItemData.Builder.of("cooked_matsutake").food(5, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> CORN_BREAD = ReagenicaItemData.Builder.of("corn_bread").food(7, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> RAISIN_BREAD = ReagenicaItemData.Builder.of("raisin_bread").food(7, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> NORI = ReagenicaItemData.Builder.of("nori").food(2, 0.3f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> ONIGIRI_SALT = ReagenicaItemData.Builder.of("onigiri_salt").food(6, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> ONIGIRI_SALMON = ReagenicaItemData.Builder.of("onigiri_salmon").food(7, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> ONIGIRI_MENTAI = ReagenicaItemData.Builder.of("onigiri_mentai").food(8, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> ONIGIRI_TUNAMAYO = ReagenicaItemData.Builder.of("onigiri_tunamayo").food(8, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> ONIGIRI_SOYSAUCE = ReagenicaItemData.Builder.of("onigiri_soysauce").food(7, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> ONIGIRI_MISO = ReagenicaItemData.Builder.of("onigiri_miso").food(7, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> FUGUSASHI = ReagenicaItemData.Builder.of("fugusashi").food(5, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> SUMESHI = ReagenicaItemData.Builder.of("sumeshi").food(5, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> SUSHI = ReagenicaItemData.Builder.of("sushi").food(6, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> SUSHI_SALMON = ReagenicaItemData.Builder.of("sushi_salmon").food(6, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> SUSHI_SEABREAM = ReagenicaItemData.Builder.of("sushi_seabream").food(6, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> SUSHI_PUFFERFISH = ReagenicaItemData.Builder.of("sushi_fugu").food(6, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> SUSHI_IKURA = ReagenicaItemData.Builder.of("ikura_gunkan").food(6, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> SUSHI_CORN = ReagenicaItemData.Builder.of("mayocorn_gunkan").food(6, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> SOYSAUCE_BOWL = ReagenicaItemData.Builder.of("soysauce_bowl").durability(32).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> PIZZA_MARGHERITA = ReagenicaItemData.Builder.of("pizza_margherita").food(9, 0.5f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> PIZZA_CORN = ReagenicaItemData.Builder.of("pizza_corn").food(9, 0.5f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> SAUSAGE = ReagenicaItemData.Builder.of("sausage").food(6, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> CARROT_STICK_WITH_MISOMAYO = ReagenicaItemData.Builder.of("carrot_stick_with_misomayo").food(5, 0.6f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> APPLE_DRINK = ReagenicaItemData.Builder.of("apple_vinegar_drink").food(6, 0.4f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> BERRY_DRINK = ReagenicaItemData.Builder.of("berry_vinegar_drink").food(6, 0.4f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> FIG_DRINK = ReagenicaItemData.Builder.of("fig_vinegar_drink").food(6, 0.4f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> RICE_DOUGH = ReagenicaItemData.Builder.of("rice_dough").creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> DANGO_MITARASHI = ReagenicaItemData.Builder.of("dango_mitarashi").food(6, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> DANGO_SANSHOKU = ReagenicaItemData.Builder.of("dango_sanshoku").food(6, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> DANGO_KINAKO = ReagenicaItemData.Builder.of("dango_kinako").food(6, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> TONKATSU = ReagenicaItemData.Builder.of("tonkatsu").food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> RAW_TONKATSU = ReagenicaItemData.Builder.of("raw_tonkatsu").food(2, 0.2f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> FRIED_COD = ReagenicaItemData.Builder.of("fried_cod").food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> RAW_FRIED_COD = ReagenicaItemData.Builder.of("raw_fried_cod").food(2, 0.2f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> FRIED_SALMON = ReagenicaItemData.Builder.of("fried_salmon").food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> RAW_FRIED_SALMON = ReagenicaItemData.Builder.of("raw_fried_salmon").food(2, 0.2f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> PUMPKIN_TEMPURA = ReagenicaItemData.Builder.of("pumpkin_tempura").food(8, 0.7f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> RAW_PUMPKIN_TEMPURA = ReagenicaItemData.Builder.of("raw_pumpkin_tempura").food(2, 0.2f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> KAKIAGE = ReagenicaItemData.Builder.of("kakiage").food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> RAW_KAKIAGE = ReagenicaItemData.Builder.of("raw_kakiage").food(2, 0.2f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> MAITAKE_TEMPURA = ReagenicaItemData.Builder.of("maitake_tempura").food(8, 0.9f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();
  public static final ReagenicaItemData<Item> RAW_MAITAKE_TEMPURA = ReagenicaItemData.Builder.of("raw_maitake_tempura").food(2, 0.2f).creativeTab(ReagenicaCreativeTabs.FOODS::key).build();

  public static final ReagenicaItemData<Item> FLUIDJAR = ReagenicaItemData.Builder.of("fluid_jar").marker().build();
  public static final ReagenicaItemData<Item> DEBUG_ROD = ReagenicaItemData.Builder.of("debug_rod").marker().build();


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
      INDUSTRY_POWDER,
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
      public Builder<I> properties(UnaryOperator<Item.Properties> newprops){
        this.props = this.props.andThen(newprops)::apply;
        return this;
      }
      public Builder<I> rarity(Rarity rarity){
        return properties(p -> p.rarity(rarity));
      }
      public Builder<I> durability(int d){
        return properties(p -> p.durability(d));
      }
      public Builder<I> food(FoodProperties d){
        return properties(p -> p.food(d));
      }
      public Builder<I> returns(Supplier<? extends Item> item){
        return properties(p -> p.craftRemainder(item.get()));
      }
      public Builder<I> food(int nutrition, float saturationmod){
        return food(new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturationmod).build());
      }
      public Builder<I> marker(){
        return this;
      }

      @SuppressWarnings("unchecked")
      public ReagenicaItemData<I> build(){
        ReagenicaItemData<I> data;
        if(this.item == null){
          DeferredItem<Item> item = ITEMS.registerSimpleItem(name, this.props);
          data = (ReagenicaItemData<I>)new ReagenicaItemData<>(item, tab, type, tags);
        }else{
          DeferredItem<I> item = ITEMS.registerItem(name, this.item, this.props);
          data = new ReagenicaItemData<>(item, tab, type, tags);
        }
        itemDatas.add(data);
        tabContents.add(data);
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
  public static record StackInCreativeTab(
    Supplier<ItemStack> stack,
    Supplier<ResourceKey<CreativeModeTab>> tab
  ) implements ReagenicaCreativeTabs.CreativeTabContent {
    @Override
    public ItemStack getItem() {
      return this.stack.get();
    }

    @Override
    public boolean matches(ResourceKey<CreativeModeTab> tab) {
      return this.tab.get().equals(tab);
    }
  }
}
