package kandango.reagenica.menu;

import java.util.Objects;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

public class ItemResourceHandlerContainer implements Container {
  private final ItemStacksResourceHandler handler;

  /*
   * Mutable ItemStack instances returned by getItem().
   * snapshots stores the state when each instance was obtained.
   */
  private final ItemStack[] returnedStacks;
  private final ItemStack[] snapshots;

  public ItemResourceHandlerContainer(ItemStacksResourceHandler handler) {
    this.handler = handler;
    this.returnedStacks = new ItemStack[handler.size()];
    this.snapshots = new ItemStack[handler.size()];
  }

  @Override
  public int getContainerSize() {
    return handler.size();
  }

  /**
   * Returns a mutable cached ItemStack.
   * Changes are written back in setChanged().
   */
  @Override
  public ItemStack getItem(int slot) {
    Objects.checkIndex(slot, getContainerSize());

    ItemStack current = getStoredStack(slot);

    // Rebuild the cache if the underlying handler was modified externally.
    if (returnedStacks[slot] == null
        || snapshots[slot] == null
        || !ItemStack.matches(snapshots[slot], current)) {
      returnedStacks[slot] = current;
      snapshots[slot] = current.copy();
    }

    return returnedStacks[slot];
  }

  private ItemStack getStoredStack(int slot) {
    ItemResource resource = handler.getResource(slot);
    int amount = handler.getAmountAsInt(slot);
    return amount == 0 ? ItemStack.EMPTY : resource.toStack(amount);
  }

  @Override
  public void setItem(int slot, ItemStack stack) {
    Objects.checkIndex(slot, getContainerSize());

    handler.set(
      slot,
      ItemResource.of(stack),
      stack.getCount()
    );

    invalidateCache(slot);
  }

  /**
   * Writes back all modified cached stacks.
   */
  @Override
  public void setChanged() {
    for (int i = 0; i < getContainerSize(); i++) {
      ItemStack returned = returnedStacks[i];
      ItemStack snapshot = snapshots[i];

      if (returned != null
          && snapshot != null
          && !ItemStack.matches(returned, snapshot)) {
        handler.set(
          i,
          ItemResource.of(returned),
          returned.getCount()
        );

        invalidateCache(i);
      }
    }
  }

  private void invalidateCache(int slot) {
    returnedStacks[slot] = null;
    snapshots[slot] = null;
  }

  @Override
  public ItemStack removeItem(int slot, int amount) {
    Objects.checkIndex(slot, getContainerSize());

    setChanged();

    ItemStack stack = getStoredStack(slot).copy();
    ItemStack removed = stack.split(amount);

    setItem(slot, stack);

    return removed;
  }

  @Override
  public ItemStack removeItemNoUpdate(int slot) {
    Objects.checkIndex(slot, getContainerSize());

    setChanged();

    ItemStack stack = getStoredStack(slot);
    setItem(slot, ItemStack.EMPTY);

    return stack;
  }

  @Override
  public boolean isEmpty() {
    for (int i = 0; i < getContainerSize(); i++) {
      if (!getStoredStack(i).isEmpty()) {
        return false;
      }
    }
    return true;
  }

  @Override
  public boolean canPlaceItem(int slot, ItemStack stack) {
    return handler.isValid(slot, ItemResource.of(stack));
  }

  @Override
  public boolean stillValid(Player player) {
    return true;
  }

  @Override
  public void clearContent() {
    for (int i = 0; i < getContainerSize(); i++) {
      setItem(i, ItemStack.EMPTY);
    }
  }

  @Override
  public int getMaxStackSize() {
    return Item.ABSOLUTE_MAX_STACK_SIZE;
  }
}

