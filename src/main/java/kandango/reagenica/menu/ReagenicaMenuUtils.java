package kandango.reagenica.menu;

import java.util.List;

import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.item.ItemResource;

public class ReagenicaMenuUtils {
  static ItemStack quickMoveStackFunc(AbstractContainerMenu menu, MoveFunction moveItemStackTo, int slotcount, Player player, int index, List<SlotPriorityRule> rules) {
    if (index < 0 || index >= menu.slots.size()) {
      return ItemStack.EMPTY;
    }
    ItemStack originalStack = ItemStack.EMPTY;
    Slot slot = menu.slots.get(index);

    if (slot.hasItem() && slot.mayPickup(player)) {
      ItemStack currentStack = slot.getItem();
      originalStack = currentStack.copy();

      int playerInventoryStart = slotcount;
      int playerInventoryEnd = playerInventoryStart + 27;
      int hotbarStart = playerInventoryEnd;
      int hotbarEnd = hotbarStart + 9;

      if (index < slotcount) {
        if (!moveItemStackTo.apply(currentStack, playerInventoryStart, hotbarEnd, true)) {
          return ItemStack.EMPTY;
        }
      } else {
        boolean moved = false;
        for (SlotPriorityRule rule : rules) {
          if (rule.matcher().test(ItemResource.of(currentStack))) {
            moved = moveItemStackTo.apply(currentStack, rule.startSlot(), rule.endSlot(),false);
            if (moved) {
              break;
            }
          }
        }

        if (!moved && !moveItemStackTo.apply(currentStack, 0, slotcount, false)) {
          return ItemStack.EMPTY;
        }
      }

      if (currentStack.isEmpty()) {
        slot.set(ItemStack.EMPTY);
      } else {
        slot.setChanged();
      }
    }

    return originalStack;
  }

  @FunctionalInterface
  public static interface MoveFunction {
    boolean apply(ItemStack itemStack, int startSlot, int endSlot, boolean backwards);
  }
}
