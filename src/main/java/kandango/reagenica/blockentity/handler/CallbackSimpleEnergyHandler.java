package kandango.reagenica.blockentity.handler;

import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;

public class CallbackSimpleEnergyHandler extends SimpleEnergyHandler{
  private final Runnable callback;
  public CallbackSimpleEnergyHandler(int capacity, int maxExtract, Runnable callback){
    super(capacity, maxExtract);
    this.callback = callback;
  }

  @Override
  protected void onEnergyChanged(int previousAmount) {
    callback.run();
  }
}
