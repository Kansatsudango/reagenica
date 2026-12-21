package kandango.reagenica.menu;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;

import kandango.reagenica.blockentity.handler.ItemHandlerProvider;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.util.ObjectUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

public abstract class ReagenicaBlockEntityMenu<T extends BlockEntity & ItemHandlerProvider> extends AbstractContainerMenu{
  protected final Optional<T> be;
  protected final Level level;
  private final BlockPos pos;
  private final Block block;
  private final int slotCount;
  protected ItemResourceHandlerContainer container;
  private int nextSlot = 0;
  protected ReagenicaBlockEntityMenu(@Nullable MenuType<?> menuType, int id, Inventory inv, @Nullable T be, Optional<ContainerData> data, Level level, BlockPos pos, Block block) {
    super(menuType, id);
    this.be = Optional.ofNullable(be);
    this.level = level;
    this.pos = pos;
    this.block = block;
    this.slotCount = getHandler().size();
    data.ifPresent(d -> this.addDataSlots(d));
    this.container = new ItemResourceHandlerContainer(getHandler());
    initSlots(inv, getHandler());
  }

  @Override
  public final ItemStack quickMoveStack(Player player, int index) {
    return ReagenicaMenuUtils.quickMoveStackFunc(this, this::moveItemStackTo, slotCount, player, index, quickMoveRules());
  }

  protected ItemStacksResourceHandler getHandler(){
    return be.map(x -> x.getHandler()).orElseGet(this::getCloneHandler);
  }
  protected abstract ItemStacksResourceHandler getCloneHandler();

  protected abstract List<SlotPriorityRule> quickMoveRules();

  protected Optional<T> getSidedBlockEntity(Class<T> clazz){
    return be.or(() -> ObjectUtils.safeCast(level.getBlockEntity(pos), clazz));
  }

  @Override
  public boolean stillValid(Player player) {
    return level.getBlockState(pos).is(this.block) && isInDistance(8.0, player, pos);
  }
  private boolean isInDistance(double distance, Player player, BlockPos pos){
    return player.distanceToSqr(pos.getX()+0.5, pos.getY()+0.5, pos.getZ()+0.5) <= distance*distance;
  }

  private void initSlots(Inventory inv, ItemStacksResourceHandler handler) {
    internalSlots(handler);
    for (int row = 0; row < 3; ++row) {
      for (int col = 0; col < 9; ++col) {
        this.addSlot(new Slot(
            inv,
            col + row * 9 + 9,
            8 + col * 18,
            inv_start() + row * 18
        ));
      }
    }

    for (int col = 0; col < 9; ++col) {
      this.addSlot(new Slot(
          inv,
          col,
          8 + col * 18,
          hotbar_start()
      ));
    }
  }
  protected void installSlot(int x, int y){
    if(this.nextSlot >= this.slotCount)throw new IllegalStateException("Slot number mismatch: " + this.nextSlot + "/" +this.slotCount);
    this.addSlot(new Slot(container, nextSlot, x, y));
    this.nextSlot++;
  }

  protected abstract void internalSlots(ItemStacksResourceHandler handler);
  protected int inv_start(){
    return 84;
  }
  protected int hotbar_start(){
    return inv_start()+58;
  }
  
}
