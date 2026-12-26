package kandango.reagenica.blockentity.electricity;

import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

public class InputOnlyEnergyHandler implements EnergyHandler{
  private final EnergyHandler handler;

  public InputOnlyEnergyHandler(EnergyHandler handler){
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
    return handler.insert(amount, transaction);
  }

  @Override
  public int extract(int amount, TransactionContext transaction) {
    return 0;
  }
  
}
