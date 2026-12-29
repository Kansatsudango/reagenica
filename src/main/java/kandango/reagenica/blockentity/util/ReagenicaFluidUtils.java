package kandango.reagenica.blockentity.util;

import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public class ReagenicaFluidUtils {
  public static boolean canInsert(ResourceHandler<FluidResource> handler, int index, FluidStack fluid){
    if(fluid.isEmpty()) return true;
    FluidResource insertResource = FluidResource.of(fluid);
    int capacity = handler.getCapacityAsInt(index, insertResource);
    int amount = handler.getAmountAsInt(index);
    if(amount + fluid.amount() <= capacity){
      FluidResource resource = handler.getResource(index);
      if(resource.isEmpty())return true;
      return resource.equals(insertResource);
    }else{
      return false;
    }
  }
  public static boolean insert(ResourceHandler<FluidResource> handler, int index, FluidStack fluid){
    try(Transaction tx = Transaction.openRoot()){
      int amountToInsert = fluid.getAmount();
      int amountInserted = handler.insert(index, FluidResource.of(fluid), amountToInsert, tx);
      if(amountInserted == amountToInsert){
        tx.commit();
        return true;
      }else{
        return false;
      }
    }
  }
  public static boolean insert(ResourceHandler<FluidResource> handler, int index, FluidStackTemplate fluidTemplate){
    return insert(handler, index, fluidTemplate.create());
  }
  public static boolean consume(ResourceHandler<FluidResource> handler, int index, int amount){
    try(Transaction tx = Transaction.openRoot()){
      FluidResource resource = handler.getResource(index);
      if(resource.isEmpty())return false;
      int amountDrained = handler.extract(index, resource, amount, tx);
      if(amountDrained == amount){
        tx.commit();
        return true;
      }else{
        return false;
      }
    }
  }
}
