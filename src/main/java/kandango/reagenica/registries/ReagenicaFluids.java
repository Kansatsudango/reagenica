package kandango.reagenica.registries;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

import kandango.reagenica.Reagenica;
import kandango.reagenica.block.OnsenFluidBlock;
import kandango.reagenica.fluid.ReagenicaFluid;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ReagenicaFluids {
  public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, Reagenica.MODID);
  public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID,Reagenica.MODID);
  public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Reagenica.MODID);

  public static final List<ReagenicaFluidData<?>> fluidDatas = new ArrayList<>();

  public static final ReagenicaFluidData<LiquidBlock> BIOETHANOL = ReagenicaFluidData.Builder.of("bioethanol").color(0x99ffddbb).build();
  public static final ReagenicaFluidData<LiquidBlock> SULFURIC_ACID = ReagenicaFluidData.Builder.of("sulfuric_acid").color(0xFFDDAA22).build();
  public static final ReagenicaFluidData<LiquidBlock> DILUTE_SULFURIC_ACID = ReagenicaFluidData.Builder.of("dilute_sulfuric_acid").color(0xFFDDCF7C).build();
  public static final ReagenicaFluidData<LiquidBlock> SODIUM_HYDROXIDE = ReagenicaFluidData.Builder.of("sodium_hydroxide").color(0xFF2196F3).build();
  public static final ReagenicaFluidData<LiquidBlock> HYDROCHLORIC_ACID = ReagenicaFluidData.Builder.of("hydrochloric_acid").color(0xFF4CAF50).build();
  public static final ReagenicaFluidData<LiquidBlock> ETHANOL = ReagenicaFluidData.Builder.of("ethanol").color(0xFFDCDcdc).build();
  public static final ReagenicaFluidData<LiquidBlock> PHOSPHORIC_ACID = ReagenicaFluidData.Builder.of("phosphoric_acid").color(0xFFFAA07A).build();
  public static final ReagenicaFluidData<LiquidBlock> COPPER_SULFATE = ReagenicaFluidData.Builder.of("copper_sulfate").color(0xcc0099ff).build();
  public static final ReagenicaFluidData<LiquidBlock> SOY_SAUCE = ReagenicaFluidData.Builder.of("soy_sauce").opaque().color(0xdd431606).build();
  public static final ReagenicaFluidData<LiquidBlock> SALT_WATER = ReagenicaFluidData.Builder.of("salt_water").color(0xddb0e0e6).build();
  public static final ReagenicaFluidData<LiquidBlock> DISTILLED_WATER = ReagenicaFluidData.Builder.of("distilled_water").color(0xcc5599ff).build();
  public static final ReagenicaFluidData<LiquidBlock> HEATED_WATER = ReagenicaFluidData.Builder.of("heated_water").color(0xccfff0f5).build();
  public static final ReagenicaFluidData<LiquidBlock> AQUA_REGIA = ReagenicaFluidData.Builder.of("aqua_regia").color(0xccfa8072).build();
  public static final ReagenicaFluidData<LiquidBlock> ALUMINA_MELT = ReagenicaFluidData.Builder.of("alumina_melt").opaque().color(0x33cc9988).build();
  public static final ReagenicaFluidData<LiquidBlock> SODIUM_CHLORIDE_MELT = ReagenicaFluidData.Builder.of("sodium_chloride_melt").color(0x339ea66f).build();
  public static final ReagenicaFluidData<LiquidBlock> GOLD_SOLUTION = ReagenicaFluidData.Builder.of("gold_solution").color(0xbbffd700).build();
  public static final ReagenicaFluidData<LiquidBlock> SILVER_SOLUTION = ReagenicaFluidData.Builder.of("silver_solution").color(0xbb87cefa).build();
  public static final ReagenicaFluidData<LiquidBlock> PLATINUM_SOLUTION = ReagenicaFluidData.Builder.of("platinum_solution").color(0xbbdda0dd).build();
  public static final ReagenicaFluidData<LiquidBlock> COOKING_SAKE = ReagenicaFluidData.Builder.of("cooking_sake").color(0xFFFFFFE0).build();
  public static final ReagenicaFluidData<LiquidBlock> MIRIN = ReagenicaFluidData.Builder.of("mirin").color(0xFFF8E58C).build();
  public static final ReagenicaFluidData<LiquidBlock> RICE_VINEGAR = ReagenicaFluidData.Builder.of("rice_vinegar").color(0xFFe0bc67).build();
  public static final ReagenicaFluidData<LiquidBlock> FRUIT_VINEGAR = ReagenicaFluidData.Builder.of("fruit_vinegar").color(0xFFc93264).build();
  public static final ReagenicaFluidData<LiquidBlock> WINE = ReagenicaFluidData.Builder.of("wine").color(0xFF59006b).build();
  public static final ReagenicaFluidData<LiquidBlock> COOKING_OIL = ReagenicaFluidData.Builder.of("cooking_oil").color(0xfff8cb60).build();
  public static final ReagenicaFluidData<LiquidBlock> CRUDE_OIL = ReagenicaFluidData.Builder.of("crude_oil").opaque().color(0xFF333333).build();
  public static final ReagenicaFluidData<LiquidBlock> DIESEL_FUEL = ReagenicaFluidData.Builder.of("diesel_fuel").color(0xCC00ff7f).build();
  public static final ReagenicaFluidData<LiquidBlock> NAPHTHA = ReagenicaFluidData.Builder.of("naphtha").color(0xCCFFFF00).build();
  public static final ReagenicaFluidData<LiquidBlock> ETHYLENE = ReagenicaFluidData.Builder.of("ethylene").color(0xCCDCDCDC).build();
  public static final ReagenicaFluidData<LiquidBlock> BENZENE = ReagenicaFluidData.Builder.of("benzene").color(0xCC808080).build();
  public static final ReagenicaFluidData<LiquidBlock> AMMONIA = ReagenicaFluidData.Builder.of("ammonia").color(0xCC83ccd2).build();
  public static final ReagenicaFluidData<LiquidBlock> HYDROGEN = ReagenicaFluidData.Builder.of("hydrogen").color(0xCCdddddd).build();
  public static final ReagenicaFluidData<LiquidBlock> OXYGEN = ReagenicaFluidData.Builder.of("oxygen").color(0xCCffe4e1).build();
  public static final ReagenicaFluidData<LiquidBlock> NITROGEN = ReagenicaFluidData.Builder.of("nitrogen").color(0xCCf0faff).build();
  public static final ReagenicaFluidData<LiquidBlock> CHLORINE = ReagenicaFluidData.Builder.of("chlorine").color(0xCCB8D200).build();
  public static final ReagenicaFluidData<LiquidBlock> HYDROGEN_CHLORIDE = ReagenicaFluidData.Builder.of("hydrogen_chloride").color(0xCC90BC00).build();

  public static final ReagenicaFluidData<OnsenFluidBlock> SIMPLE_HOTSPRING = ReagenicaFluidData.Builder
                                                          .of("simple_hotspring", (p, f) -> new OnsenFluidBlock(f, p, ReagenicaBlocks.YUNOHANA_WHITE.block()::get))
                                                          .effect(new MobEffectInstance(MobEffects.REGENERATION, 60, 1))
                                                          .color(0xFFABCED8).randomTick().build();
  public static final ReagenicaFluidData<OnsenFluidBlock> SULFUR_HOTSPRING = ReagenicaFluidData.Builder
                                                          .of("sulfur_hotspring", (p, f) -> new OnsenFluidBlock(f, p, ReagenicaBlocks.YUNOHANA_YELLOW.block()::get))
                                                          .effect(new MobEffectInstance(MobEffects.STRENGTH, 3600, 0))
                                                          .color(0xFFDCCB18).randomTick().build();
  public static final ReagenicaFluidData<OnsenFluidBlock> IRON_HOTSPRING = ReagenicaFluidData.Builder
                                                          .of("iron_hotspring", (p, f) -> new OnsenFluidBlock(f, p, ReagenicaBlocks.YUNOHANA_RED.block()::get))
                                                          .effect(new MobEffectInstance(MobEffects.RESISTANCE, 3600, 0))
                                                          .color(0xFFc37854).randomTick().build();
  public static final ReagenicaFluidData<OnsenFluidBlock> CHLORIDE_HOTSPRING = ReagenicaFluidData.Builder
                                                          .of("chloride_hotspring", (p, f) -> new OnsenFluidBlock(f, p, ReagenicaBlocks.YUNOHANA_SPOTTED.block()::get))
                                                          .effect(new MobEffectInstance(MobEffects.REGENERATION, 60, 1))
                                                          .color(0xFFC89932).randomTick().build();
  public static final ReagenicaFluidData<OnsenFluidBlock> RADIOACTIVE_HOTSPRING = ReagenicaFluidData.Builder
                                                          .of("radioactive_hotspring", (p, f) -> new OnsenFluidBlock(f, p, ReagenicaBlocks.YUNOHANA_DARK_YELLOW.block()::get))
                                                          .effect(new MobEffectInstance(MobEffects.REGENERATION, 60, 1))
                                                          .color(0xFF7EBEA5).randomTick().build();

  public static record ReagenicaFluidData<T extends LiquidBlock>(
    DeferredHolder<FluidType, FluidType> type, 
    DeferredHolder<Fluid, BaseFlowingFluid.Source> fluid,
    DeferredHolder<Fluid, BaseFlowingFluid.Flowing> flowing,
    DeferredBlock<T> block,
    DeferredItem<BucketItem> bucket,
    int color,
    boolean isTranslucent
  ) implements ReagenicaCreativeTabs.CreativeTabContent {
    public static class Builder<T extends LiquidBlock>{
      private final String name;
      private UnaryOperator<FluidType.Properties> props;
      private final BiFunction<? super BlockBehaviour.Properties, ? super FlowingFluid, ? extends T> block;
      BaseFlowingFluid.Properties bff_props = null;
      private int color;
      private boolean translucent = true;
      private Set<MobEffectInstance> effect = new HashSet<>();
      private UnaryOperator<BlockBehaviour.Properties> blockProperties;
      private Builder(String name, BiFunction<? super Block.Properties, ? super FlowingFluid, ? extends T> block){
        this.name = name;
        this.block = block;
        this.props = p -> p.descriptionId("fluid.reagenica."+this.name).density(100).viscosity(1500)
                            .temperature(310).canDrown(true).canSwim(true).isWaterLike(true).canExtinguish(true)
                            .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                            .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY);
        this.blockProperties = p -> p.liquid().noLootTable().noCollision().replaceable()
                                                  .sound(SoundType.EMPTY).strength(100);
      }

      public static Builder<LiquidBlock> of(String name){
        return new Builder<>(name, (p, b) -> new LiquidBlock(b, p));
      }
      public static <X extends LiquidBlock> Builder<X> of(String name, BiFunction<? super Block.Properties, ? super FlowingFluid, X> block){
        return new Builder<>(name, block);
      }

      public Builder<T> props(UnaryOperator<FluidType.Properties> props){
        this.props = this.props.andThen(props)::apply;
        return this;
      }
      public Builder<T> color(int color){
        this.color = color;
        return this;
      }
      public Builder<T> opaque(){
        this.translucent = false;
        return this;
      }
      public Builder<T> effect(MobEffectInstance... effects){
        for(MobEffectInstance ef : effects){
          this.effect.add(ef);
        }
        return this;
      }
      public Builder<T> randomTick(){
        this.blockProperties = this.blockProperties.andThen(p -> p.randomTicks())::apply;
        return this;
      }

      public ReagenicaFluidData<T> build(){
        DeferredHolder<FluidType, FluidType> type = FLUID_TYPES.register(name, id -> new FluidType(props.apply(FluidType.Properties.create())));
        DeferredHolder<Fluid, BaseFlowingFluid.Source> source = FLUIDS.register(name, () -> new ReagenicaFluid.Source(getFlowingFluidProperties(), Set.copyOf(effect)));
        DeferredHolder<Fluid, BaseFlowingFluid.Flowing> flow = FLUIDS.register("flowing_"+name, () -> new ReagenicaFluid.Flowing(getFlowingFluidProperties(), Set.copyOf(effect)));
        DeferredBlock<T> block = BLOCKS.registerBlock(name, p -> this.block.apply(p, source.get()), this.blockProperties);
        this.bff_props = new BaseFlowingFluid.Properties(type, source, flow).block(block);
        DeferredItem<BucketItem> bucket = ReagenicaItems.ITEMS.registerItem(name+"_bucket", p -> new BucketItem(source.get(), p), () -> new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET));
        ReagenicaFluidData<T> data = new ReagenicaFluidData<>(type, source, flow, block, bucket, color, translucent);
        fluidDatas.add(data);
        return data;
      }

      private BaseFlowingFluid.Properties getFlowingFluidProperties(){
        if(this.bff_props == null) throw new IllegalStateException("Fluid Property initialize failed");
        return this.bff_props;
      }
    }

    @Override
    public ItemStack getItem() {
      return this.bucket.toStack();
    }

    @Override
    public boolean matches(ResourceKey<CreativeModeTab> tab) {
      return tab.equals(ReagenicaCreativeTabs.REAGENICA.keyOrNull());
    }
  }
}
