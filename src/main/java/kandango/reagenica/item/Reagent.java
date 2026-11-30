package kandango.reagenica.item;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;

public class Reagent extends Item{
  private final int color;
  private final Supplier<Fluid> lazyFluid;

  public Reagent(int color, Properties properties, Supplier<Fluid> fluid) {
    super(properties);
    this.color = color;
    this.lazyFluid = fluid;
  }
  public Reagent(int color, Properties properties){
    this(color, properties, null);
  }

  public static Function<Properties, Reagent> of(int color){
    return p -> new Reagent(color, p);
  }
  public static Function<Properties, Reagent> of(int color, Supplier<Fluid> fluid){
    return p -> new Reagent(color, p, fluid);
  }
  
  public int getColor(){
    return color;
  }

  public Optional<Fluid> getFluid(){
    return Optional.ofNullable(this.lazyFluid).map(Supplier::get);
  }
}
