package kandango.reagenica.menu;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import kandango.reagenica.blockentity.FuelGeneratorBlockEntity;
import kandango.reagenica.blockentity.data.ClientContainerData;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaMenus;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

public class FuelGeneratorMenu extends ReagenicaBlockEntityMenu<FuelGeneratorBlockEntity>{
  private final ContainerData data;
  // Client constructor
  public FuelGeneratorMenu(int id, Inventory inv, RegistryFriendlyByteBuf extraData) {
    this(id,inv,null,new ClientContainerData(3),inv.player.level(),extraData.readBlockPos());
  }

  // Server constructor
  public FuelGeneratorMenu(int id, Inventory inv, FuelGeneratorBlockEntity be) {
    this(id,inv,be,be.getContainerData(),Objects.requireNonNull(be.getLevel()),be.getBlockPos());
  }
  private FuelGeneratorMenu(int id,Inventory inv, FuelGeneratorBlockEntity be, ContainerData data, Level level,BlockPos pos) {
    super(
        ReagenicaMenus.FUEL_GENERATOR_MENU.get(),
        id,inv,be,Optional.of(data),level,pos,
        ReagenicaBlocks.FUEL_GENERATOR.block().get()
    );
    this.data = data;
  }
  public int getBurnTime() {
    return data.get(0);
  }
  public int getMaxBurnTime() {
    return data.get(1);
  }
  public int getProgress(){
    return getMaxBurnTime() - getBurnTime();
  }
  public int getEnergy() {
    return data.get(2);
  }

  @Override
  protected ItemStacksResourceHandler getCloneHandler() {
    return FuelGeneratorBlockEntity.getFakeHandler();
  }

  @Override
  protected List<SlotPriorityRule> quickMoveRules() {
    return FuelGeneratorBlockEntity.rules;
  }

  @Override
  protected void internalSlots(ItemStacksResourceHandler handler) {
    this.installSlot(56, 42);
  }
  
}
