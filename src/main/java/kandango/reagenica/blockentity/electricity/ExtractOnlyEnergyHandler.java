package kandango.reagenica.blockentity.electricity;

import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

public class ExtractOnlyEnergyHandler implements EnergyHandler{
  private final EnergyHandler handler;

  public ExtractOnlyEnergyHandler(EnergyHandler handler){
    this.handler = handler;
  }

  @Override
  public long getAmountAsLong() {
    return handler.getAmountAsLong();
  }

  @Override
  public long getCapacityAsLong() {
    return handler.getCapacityAsLong();
  }

  @Override
  public int insert(int amount, TransactionContext transaction) {
    return 0;
  }

  @Override
  public int extract(int amount, TransactionContext transaction) {
    return handler.extract(amount, transaction);
  }
  
}
