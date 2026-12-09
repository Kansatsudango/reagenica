package kandango.reagenica.blockentity.slot;

import java.util.function.Predicate;

import net.neoforged.neoforge.transfer.item.ItemResource;

public record SlotPriorityRule(Predicate<ItemResource> matcher, int startSlot, int endSlot) {
  public static SlotPriorityRule single(Predicate<ItemResource> pred, int slot){
    return new SlotPriorityRule(pred,slot,slot+1);
  }
}
