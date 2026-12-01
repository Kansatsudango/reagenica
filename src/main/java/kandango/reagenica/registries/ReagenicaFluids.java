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

  public static final ReagenicaFluidData<LiquidBlock> SULFURIC_ACID = ReagenicaFluidData.Builder.of("sulfuric_acid").color(0xFFDDAA22).build();

  public static final ReagenicaFluidData<LiquidBlock> CRUDE_OIL = ReagenicaFluidData.Builder.of("crude_oil").color(0xFF222222).opaque().build();

  public static final ReagenicaFluidData<OnsenFluidBlock> SIMPLE_HOTSPRING = ReagenicaFluidData.Builder
                                                          .of("simple_hotspring", (p, f) -> new OnsenFluidBlock(f, p))
                                                          .effect(new MobEffectInstance(MobEffects.REGENERATION, 60, 1))
                                                          .color(0xFFABCED8).build();
  public static final ReagenicaFluidData<OnsenFluidBlock> SULFUR_HOTSPRING = ReagenicaFluidData.Builder
                                                          .of("sulfur_hotspring", (p, f) -> new OnsenFluidBlock(f, p))
                                                          .effect(new MobEffectInstance(MobEffects.STRENGTH, 3600, 0))
                                                          .color(0xFFDCCB18).build();
  public static final ReagenicaFluidData<OnsenFluidBlock> IRON_HOTSPRING = ReagenicaFluidData.Builder
                                                          .of("iron_hotspring", (p, f) -> new OnsenFluidBlock(f, p))
                                                          .effect(new MobEffectInstance(MobEffects.RESISTANCE, 3600, 0))
                                                          .color(0xFFc37854).build();
  public static final ReagenicaFluidData<OnsenFluidBlock> CHLORIDE_HOTSPRING = ReagenicaFluidData.Builder
                                                          .of("chloride_hotspring", (p, f) -> new OnsenFluidBlock(f, p))
                                                          .effect(new MobEffectInstance(MobEffects.REGENERATION, 60, 1))
                                                          .color(0xFFC89932).build();
  public static final ReagenicaFluidData<OnsenFluidBlock> RADIOACTIVE_HOTSPRING = ReagenicaFluidData.Builder
                                                          .of("radioactive_hotspring", (p, f) -> new OnsenFluidBlock(f, p))
                                                          .effect(new MobEffectInstance(MobEffects.REGENERATION, 60, 1))
                                                          .color(0xFF7EBEA5).build();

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
      private Builder(String name, BiFunction<? super Block.Properties, ? super FlowingFluid, ? extends T> block){
        this.name = name;
        this.block = block;
        this.props = p -> p.descriptionId("fluid.reagenica."+this.name).density(100).viscosity(1500)
                            .temperature(310).canDrown(true).canSwim(true).isWaterLike(true).canExtinguish(true)
                            .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                            .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY);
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

      public ReagenicaFluidData<T> build(){
        DeferredHolder<FluidType, FluidType> type = FLUID_TYPES.register(name, id -> new FluidType(props.apply(FluidType.Properties.create())));
        DeferredHolder<Fluid, BaseFlowingFluid.Source> source = FLUIDS.register(name, () -> new ReagenicaFluid.Source(getFlowingFluidProperties(), Set.copyOf(effect)));
        DeferredHolder<Fluid, BaseFlowingFluid.Flowing> flow = FLUIDS.register("flowing_"+name, () -> new ReagenicaFluid.Flowing(getFlowingFluidProperties(), Set.copyOf(effect)));
        DeferredBlock<T> block = BLOCKS.registerBlock(name, p -> this.block.apply(p, source.get()), 
                                            () -> BlockBehaviour.Properties.of()
                                                  .liquid().noLootTable().noCollision().replaceable()
                                                  .sound(SoundType.EMPTY).strength(100)
                                                );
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
