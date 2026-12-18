package kandango.reagenica.menu;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.jspecify.annotations.Nullable;

import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.RecipeBookMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

public abstract class ReagenicaNoBEMenu extends RecipeBookMenu{
  protected final Level level;
  protected final Player player;
  private final Optional<BlockPos> pos;
  private final Optional<Block> block;
  private final int slotCount;
  protected ItemResourceHandlerContainer container;
  private int nextSlot = 0;

  protected ReagenicaNoBEMenu(@Nullable MenuType<?> menuType, Block block, int slotCount, int containerId, Inventory inv, BlockPos pos) {
    this(menuType, Optional.of(block), slotCount, containerId, inv, Optional.of(pos));
  }
  protected ReagenicaNoBEMenu(@Nullable MenuType<?> menuType, int slotCount, int containerId, Inventory inv) {
    this(menuType, Optional.empty(), slotCount, containerId, inv, Optional.empty());
  }
  private ReagenicaNoBEMenu(@Nullable MenuType<?> menuType, Optional<Block> block, int slotCount, int containerId, Inventory inv, Optional<BlockPos> pos) {
    super(menuType, containerId);
    this.block = block;
    this.slotCount = slotCount;
    this.player = inv.player;
    this.level = player.level();
    this.pos = pos;
  }

  @Override
  public ItemStack quickMoveStack(Player player, int index) {
    return ReagenicaMenuUtils.quickMoveStackFunc(this, this::moveItemStackTo, slotCount, player, index, quickMoveRules());
  }
  protected abstract List<SlotPriorityRule> quickMoveRules();

  protected abstract ItemStacksResourceHandler getHandler();

  protected void initSlots(Inventory inv, ItemStacksResourceHandler handler) {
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

  protected abstract void internalSlots(ItemStacksResourceHandler handler);
  protected void installSlot(ItemStacksResourceHandler handler, int x, int y){
    if(this.nextSlot >= this.slotCount)throw new IllegalStateException("Slot number mismatch");
    if(this.container==null)throw new IllegalStateException("Container not initialized");
    this.addSlot(new Slot(container, nextSlot, x, y));
    this.nextSlot++;
  }
  protected void installSlot(Function<Integer, ? extends Slot> slotSupplier){
    if(this.nextSlot >= this.slotCount)throw new IllegalStateException("Slot number mismatch");
    this.addSlot(slotSupplier.apply(this.nextSlot));
    this.nextSlot++;
  }

  @Override
  public boolean stillValid(Player player) {
    return pos.map(pos -> (level.getBlockState(pos).is(block.orElseThrow()) && isInDistance(8.0, player, pos)))
              .orElse(true);
  }
  private boolean isInDistance(double distance, Player player, BlockPos pos){
    return player.distanceToSqr(pos.getX()+0.5, pos.getY()+0.5, pos.getZ()+0.5) <= distance*distance;
  }
  protected int inv_start(){
    return 84;
  }
  protected int hotbar_start(){
    return inv_start()+58;
  }

  protected void returnItem(ItemStack stack, ServerPlayer sp){
    if(stack.isEmpty())return;
    sp.addItem(stack);
    if(!stack.isEmpty()){
      sp.drop(stack, false, Prediction.SERVER_ONLY);
    }
  }
  
}
