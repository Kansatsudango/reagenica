package kandango.reagenica.menu.slot;

import java.util.function.BiConsumer;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.IndexModifier;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;

public class ResultSlot extends ResourceHandlerSlot{
  private final BiConsumer<? super ServerPlayer, ? super ItemStack> callbackOnTake;
  private final AbstractContainerMenu menu;

  public ResultSlot(BiConsumer<? super ServerPlayer, ? super ItemStack> callbackOnTake, AbstractContainerMenu menu, ItemStacksResourceHandler handler, IndexModifier<ItemResource> slotModifier, int index, int x, int y) {
    super(handler, slotModifier, index, x, y);
    this.menu = menu;
    this.callbackOnTake = callbackOnTake;
  }
  @Override
  public boolean mayPlace(ItemStack stack) {
    return false;
  }

  @Override
  public void onTake(Player player, ItemStack stack) {
    super.onTake(player, stack);
    if(player instanceof ServerPlayer sp){
      callbackOnTake.accept(sp, stack);
    }
  }

  @Override
  public boolean mayPickup(Player player) {
    ItemStack displayed = getItem();
    ItemStack carried = menu.getCarried();
    if(displayed.isEmpty())return false;
    if(carried.isEmpty())return true;
    return ItemStack.isSameItemSameComponents(displayed, carried) && carried.getCount() + displayed.getCount() <= carried.getMaxStackSize();
  }
  @Override
  public ItemStack remove(int amount) {
    ItemStack stack = getItem();
    if (stack.isEmpty()) {
      return ItemStack.EMPTY;
    }
    set(ItemStack.EMPTY);
    return stack;
  }
}
