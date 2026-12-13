package kandango.reagenica.menu;

import java.util.List;
import java.util.Objects;

import kandango.reagenica.blockentity.CookingPotBlockEntity;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaMenus;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ResourceHandlerSlot;

public class CookingPotMenu extends ReagenicaBlockEntityMenu<CookingPotBlockEntity>{
  private final ContainerData data;

  // Client constructor
  public CookingPotMenu(int id, Inventory inv, RegistryFriendlyByteBuf extraData) {
    this(id,inv,null,new SimpleContainerData(3),inv.player.level(),extraData.readBlockPos());
  }

  // Server constructor
  public CookingPotMenu(int id, Inventory inv, CookingPotBlockEntity be) {
    this(id,inv,be,be.getContainerData(),Objects.requireNonNull(be.getLevel()),be.getBlockPos());
  }
  private CookingPotMenu(int id,Inventory inv,CookingPotBlockEntity be,ContainerData data,Level level,BlockPos pos) {
    super(
        ReagenicaMenus.COOKING_POT_MENU.get(),
        id,inv,be,data,level,pos,
        ReagenicaBlocks.COOKING_POT.block().get()
    );
    this.data = data;
  }

  public int getBurnTime() {
    return data.get(1);
  }
  public int getMaxBurnTime() {
    return data.get(2);
  }
  public int getProgress() {
    return data.get(0);
  }
  @Override
  protected List<SlotPriorityRule> quickMoveRules() {
    return CookingPotBlockEntity.rules;
  }

  @Override
  protected void internalSlots(ItemStacksResourceHandler handler) {
    this.addSlot(new ResourceHandlerSlot(handler, handler::set, 0, 27, 17));
    this.addSlot(new ResourceHandlerSlot(handler, handler::set, 1, 45, 17));
    this.addSlot(new ResourceHandlerSlot(handler, handler::set, 2, 63, 17));
    this.addSlot(new ResourceHandlerSlot(handler, handler::set, 3, 27, 35));
    this.addSlot(new ResourceHandlerSlot(handler, handler::set, 4, 45, 35));
    this.addSlot(new ResourceHandlerSlot(handler, handler::set, 5, 63, 35));
    this.addSlot(new ResourceHandlerSlot(handler, handler::set, 6, 28, 60));
    this.addSlot(new ResourceHandlerSlot(handler, handler::set, 7, 120, 59));
    this.addSlot(new ResourceHandlerSlot(handler, handler::set, 8, 87, 59));
    this.addSlot(new ResourceHandlerSlot(handler, handler::set, 9, 120, 33));
  }

  @Override
  protected ItemStacksResourceHandler getCloneHandler() {
    return CookingPotBlockEntity.getFakeHandler();
  }
  
}
