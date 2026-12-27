package kandango.reagenica.blockentity.electricity;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.function.Supplier;

import kandango.reagenica.registries.ReagenicaTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.energy.EnergyHandlerUtil;
import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public class ReagenicaElectricityManager {
  private static final int MAX_TRACE = 200;
  private final SimpleEnergyHandler energyHandler;
  private final EnergyPolicy policy;

  public ReagenicaElectricityManager(SimpleEnergyHandler energyHandler, EnergyPolicy policy) {
    this.energyHandler = energyHandler;
    this.policy = policy;
  }

  public SimpleEnergyHandler handler(){
    return this.energyHandler;
  }
  public EnergyPolicy policy(){
    return this.policy;
  }
  public int getAmount(){
    return this.energyHandler.getAmountAsInt();
  }

  public int sendEnergy(ServerLevel slv, BlockPos origin, Set<EnergyPolicy> policies, Direction... dir){
    return this.sendEnergyTo(findConnected(slv, origin, policies, dir));
  }

  public void generate(int amount){
    try(Transaction tx = Transaction.openRoot()){
      this.energyHandler.insert(amount, tx);
      tx.commit();
    }
  }
  public void consume(int amount){
    try(Transaction tx = Transaction.openRoot()){
      this.energyHandler.extract(amount, tx);
      tx.commit();
    }
  }

  protected Map<BlockPos, EnergyHandler> findConnected(ServerLevel slv, BlockPos origin, Set<EnergyPolicy> policies, Direction... dir){
    Map<BlockPos, EnergyHandler> machines = new HashMap<>();
    if(!slv.isLoaded(origin))return machines;
    Queue<BlockPos> queue = new ArrayDeque<>();
    Set<BlockPos> visited = new HashSet<>();
    visited.add(origin);
    for(Direction d : dir){
      BlockPos start = origin.relative(d);
      queue.add(start);
      visited.add(start);
    }
    int traced = 1;
    while (!queue.isEmpty() && traced < MAX_TRACE) {
      BlockPos current = queue.poll();
      for(Direction direction : Direction.values()){
        BlockPos next = current.relative(direction);
        if(visited.contains(next))continue;
        if(!slv.isLoaded(next))continue;

        BlockState state = slv.getBlockState(next);
        BlockEntity be = slv.getBlockEntity(next);
        if(be != null){
          if(be instanceof ReagenicaElectricMachine machine){
            EnergyPolicy policy = machine.getPolicy();
            if(!policies.contains(policy))continue;
          }
          EnergyHandler handler = slv.getCapability(Capabilities.Energy.BLOCK, next, state, be, direction.getOpposite());
          if(handler!=null){
            machines.put(next, handler);
            continue;
          }
        }
        if(state.is(ReagenicaTags.CONDUCTOR)){
          visited.add(next);
          queue.add(next);
          traced++;
        }
      }
    }
    return machines;
  }

  protected int sendEnergyTo(Map<BlockPos, EnergyHandler> machines){
    int amount = 0;
    for(EnergyHandler handler : machines.values()){
      try(Transaction tx = Transaction.openRoot()){
        int moved = EnergyHandlerUtil.move(this.energyHandler, handler, Integer.MAX_VALUE, tx);
        if(moved > 0){
          tx.commit();
          amount += moved;
        }
      }
    }
    return amount;
  }

  public EnergyHandler getCapability(Supplier<Direction> facing, Direction dir){
    if(policy==EnergyPolicy.BATTERY && facing==null) throw new NullPointerException("Facing must be nonNull when on Battery");
    return switch (policy) {
      case CONSUMER -> new InputOnlyEnergyHandler(energyHandler);
      case GENERATOR -> new ExtractOnlyEnergyHandler(energyHandler);
      case BATTERY -> facing.get() == dir ? new ExtractOnlyEnergyHandler(energyHandler)
                                          : new InputOnlyEnergyHandler(energyHandler);
    };
  }
}
