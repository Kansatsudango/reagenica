package kandango.reagenica.blockentity.energy;

import java.util.Optional;

public class FuelPower implements MachinePower{
  public static final FuelPower INSTANCE = new FuelPower();
  public static final Optional<FuelPower> INSTANCE_OPTIONAL = Optional.of(INSTANCE);
  @Override
  public void consume() {
  }
}
