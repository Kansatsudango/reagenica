package kandango.reagenica.blockentity.energy;

import java.util.Optional;

import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public final class ElectricityPower implements MachinePower{
  private final EnergyHandler handler;
  private final int energyAmount;
  public ElectricityPower(EnergyHandler handler, int energyAmount){
    this.handler = handler;
    this.energyAmount = energyAmount;
  }

  @Override
  public void consume() {
    try(Transaction tx = Transaction.openRoot()){
      handler.extract(energyAmount, tx);
      tx.commit();
    }
  }

  public static Optional<ElectricityPower> from(EnergyHandler handler, int requiredAmount){
    int amount = handler.getAmountAsInt();
    return amount >= requiredAmount ? Optional.of(new ElectricityPower(handler, amount)) : Optional.empty();
  }
}
