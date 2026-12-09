package kandango.reagenica.blockentity;

import java.util.List;

import org.jspecify.annotations.Nullable;

import kandango.reagenica.blockentity.handler.ItemHandlerProvider;
import kandango.reagenica.blockentity.handler.ReagenicaItemHandler;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.menu.CookingPotMenu;
import kandango.reagenica.registries.ReagenicaBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

public class CookingPotBlockEntity extends BlockEntity implements MenuProvider, ItemHandlerProvider{
  public static final int slotCount = 10;
  public static final List<SlotPriorityRule> rules = List.of();
  public static final List<Integer> outputs = List.of(8, 9);
  public static boolean isValidItem(int slot, ItemResource resource){
    if(slot==7) return resource.is(Items.BOWL);
    else if(slot==8 || slot==9) return false;
    else return true;
  }
  private final ItemStacksResourceHandler itemHandler = new ReagenicaItemHandler(slotCount, this::setChanged, CookingPotBlockEntity::isValidItem, rules, outputs);
  public ItemStacksResourceHandler getHandler(){return itemHandler;}
  public static ItemStacksResourceHandler getFakeHandler(){
    return new ReagenicaItemHandler(slotCount, ReagenicaItemHandler.NOP, CookingPotBlockEntity::isValidItem, rules, outputs);
  }
  private int progress = 0;
  public int getProgress(){return progress;}
  private int fuel = 0;
  public int getFuel(){return fuel;}
  private int maxFuel = 0;
  public int getMaxFuel(){return maxFuel;}
  private final ContainerData containerData = new ContainerData() {
    @Override
    public int get(int index) {
      return switch (index) {
        case 0 -> progress;
        case 1 -> fuel;
        case 2 -> maxFuel;
        default -> 0;
      };
    }
    @Override
    public void set(int index, int value) {
      switch (index) {
        case 0 -> progress = value;
        case 1 -> fuel = value;
        case 2 -> maxFuel = value;
      }
    }
    @Override
    public int getCount() {
        return 3;
    }
  };
  public ContainerData getContainerData() {
    return containerData;
  }

  public CookingPotBlockEntity(BlockPos worldPosition, BlockState blockState) {
    super(ReagenicaBlockEntities.COOKING_POT.get(), worldPosition, blockState);
  }

  @Override
  protected void loadAdditional(ValueInput input) {
    super.loadAdditional(input);
    itemHandler.deserialize(input);
    this.progress = input.getIntOr("Progress", 0);
    this.fuel = input.getIntOr("Fuel", 0);
    this.maxFuel = input.getIntOr("MaxFuel", 0);
  }

  @Override
  protected void saveAdditional(ValueOutput output) {
    super.saveAdditional(output);
    itemHandler.serialize(output);
    output.putInt("Progress", progress);
    output.putInt("Fuel", fuel);
    output.putInt("MaxFuel", maxFuel);
  }

  public ResourceHandler<ItemResource> getItemHandler() {
    return itemHandler;
  }

  @Override
  public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inv, Player player) {
    return new CookingPotMenu(containerId, inv, this);
  }

  @Override
  public Component getDisplayName() {
    return Component.translatable("gui.reagenica.cooking_pot");
  }
  
}
