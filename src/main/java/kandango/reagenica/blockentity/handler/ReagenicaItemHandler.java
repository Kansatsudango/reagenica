package kandango.reagenica.blockentity.handler;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiPredicate;

import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.TransactionContext;

public class ReagenicaItemHandler extends ItemStacksResourceHandler{
  public static final Runnable NOP = () -> {};
  private final List<SlotPriorityRule> rules;
  private final Set<Integer> ruledSlots;
  private final List<Integer> outputs;
  private final Runnable onChange;
  private final BiPredicate<? super Integer, ? super ItemResource> isValidItem; 

  public ReagenicaItemHandler(int slots, Runnable onChange, BiPredicate<? super Integer, ? super ItemResource> isValidItem, List<SlotPriorityRule> rules, List<Integer> outputs){
    super(slots);
    this.rules = rules;
    this.outputs = outputs;
    this.onChange = onChange;
    this.isValidItem = isValidItem;
    Set<Integer> rs = new HashSet<>();
    for(SlotPriorityRule rule : rules){
      for(int i = rule.startSlot(); i<rule.endSlot(); i++){
        rs.add(i);
      }
    }
    this.ruledSlots = Set.copyOf(rs);
  }

  @Override 
  protected void onContentsChanged(int slot, ItemStack stack){
    onChange.run();
  }

  @Override 
  public boolean isValid(int slot, ItemResource resource){
    return isValidItem.test(slot, resource);
  }
  
  @Override
  public int insert(ItemResource resource, int amount, TransactionContext transaction) {
    int total = 0;
    boolean isRuledItem = false;
    for(SlotPriorityRule rule : rules){
      if(rule.matcher().test(resource)){
        isRuledItem = true;
        for(int i=rule.startSlot(); i<rule.endSlot(); i++){
          int inserted = this.insert(i, resource, amount-total, transaction);
          total += inserted;
          if(total >= amount)return total;
        }
      }
    }
    if(isRuledItem) return total;
    for(int i=0; i<size(); i++){
      if(ruledSlots.contains(i))continue;
      int inserted = this.insert(i, resource, amount-total, transaction);
      total += inserted;
      if(total>=amount)return total;
    }
    return total;
  }

  @Override
  public int extract(ItemResource resource, int amount, TransactionContext transaction) {
    if(outputs.isEmpty()){
      return super.extract(resource, amount, transaction);
    }else{
      int total = 0;
      for(int i : outputs){
        int extracted = extract(i, resource, amount-total, transaction);
        total += extracted;
        if(total >= amount) break;
      }
      return total;
    }
  }
}
