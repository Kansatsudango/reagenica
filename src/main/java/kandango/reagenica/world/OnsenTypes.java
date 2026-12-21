package kandango.reagenica.world;

import java.util.function.Supplier;

import javax.annotation.Nonnull;

import kandango.reagenica.registries.ReagenicaFluids;
import net.minecraft.core.BlockPos;
import net.minecraft.core.QuartPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import net.minecraft.world.level.material.Fluid;

public enum OnsenTypes {
  SIMPLE("simple", ReagenicaFluids.SIMPLE_HOTSPRING.fluid()::get),
  SULFUR("simple", ReagenicaFluids.SULFUR_HOTSPRING.fluid()::get),
  CHLORIDE("simple", ReagenicaFluids.CHLORIDE_HOTSPRING.fluid()::get),
  IRON("simple", ReagenicaFluids.IRON_HOTSPRING.fluid()::get),
  RADIOACTIVE("simple", ReagenicaFluids.RADIOACTIVE_HOTSPRING.fluid()::get)
  ;
  private final String nameKey;
  private final Supplier<Fluid> fluidObject;
  private OnsenTypes(String name, Supplier<Fluid> fluid){
    this.nameKey = name;
    this.fluidObject = fluid;
  }
  public Component getNameComponent(){
    return Component.translatable(fluidObject.get().getFluidType().getDescriptionId());
  }
  public Component getLoreComponent(){
    return Component.translatable("gui.reagenica.hotspring_lore_"+nameKey);
  }
  public Fluid getFluid(){
    return fluidObject.get();
  }
  public static OnsenTypes getOnsenTypeAt(@Nonnull ServerLevel lv, BlockPos pos){
    return getOnsenTypeFrom(getGeology(lv, pos));
  }
  public static Climate.TargetPoint getGeology(@Nonnull ServerLevel lv, BlockPos pos){
    RandomState randomState = lv.getChunkSource().randomState();
    Climate.Sampler sampler = randomState.createClimateSampler(SamplerContext.EMPTY_UNCACHED);
    int qx = QuartPos.fromBlock(pos.getX());
    int qy = QuartPos.fromBlock(pos.getY());
    int qz = QuartPos.fromBlock(pos.getZ());
    Climate.TargetPoint tp = sampler.sample(qx, qy, qz);
    return tp;
  }
  public static OnsenTypes getOnsenTypeFrom(Climate.TargetPoint tp){
    float continentalness = Climate.unquantizeCoord(tp.continentalness());
    float temperature = Climate.unquantizeCoord(tp.temperature());
    float humidity = Climate.unquantizeCoord(tp.humidity());
    float erosion = Climate.unquantizeCoord(tp.erosion());
    float weirdness = Climate.unquantizeCoord(tp.weirdness());

    if(continentalness < 0.0f && temperature < 0.65f){
      return OnsenTypes.CHLORIDE;
    }else if(erosion < -0.2 && weirdness>0){
      return OnsenTypes.SULFUR;
    }else if(continentalness>0.3 && erosion<-0.5 && weirdness<0){
      return OnsenTypes.RADIOACTIVE;
    }else if(continentalness>0.3 && humidity<0.3){
      return OnsenTypes.IRON;
    }else{
      return OnsenTypes.SIMPLE;
    }
  }
}
