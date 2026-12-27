package kandango.reagenica.blockentity;

import java.util.List;
import java.util.Optional;

import javax.annotation.Nullable;

import kandango.reagenica.blockentity.data.ReagenicaContainerData;
import kandango.reagenica.blockentity.electricity.EnergyPolicy;
import kandango.reagenica.blockentity.electricity.ReagenicaElectricityManager;
import kandango.reagenica.blockentity.handler.CallbackSimpleEnergyHandler;
import kandango.reagenica.blockentity.handler.ItemHandlerProvider;
import kandango.reagenica.blockentity.handler.ReagenicaItemHandler;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.blockentity.util.ReagenicaItemUtils;
import kandango.reagenica.menu.CrusherMenu;
import kandango.reagenica.recipe.CrusherRecipe;
import kandango.reagenica.registries.ReagenicaBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.SlotProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;

public class CrusherBlockEntity extends BlockEntity implements MenuProvider, ItemHandlerProvider, SlotProvider, ITickable{
  public static final int slotCount = 2;
  private static final int ENERGY_TICK_UNIT = 12;
  private static final int MAX_PROGRESS = 200;
  private static final int MAX_STORE_ENERGY = 7000;
  public static int getMaxStoreEnergy(){return MAX_STORE_ENERGY;}
  public static final List<SlotPriorityRule> rules = List.of();
  public static final List<Integer> outputs = List.of(1);
  public static boolean isValidItem(int slot, ItemResource resource){
    if(slot==1) return false;
    else return true;
  }
  private final ItemStacksResourceHandler itemHandler = new ReagenicaItemHandler(slotCount, this::setChanged, CrusherBlockEntity::isValidItem, rules, outputs);
  public ItemStacksResourceHandler getHandler(){return itemHandler;}
  public static ItemStacksResourceHandler getFakeHandler(){
    return new ReagenicaItemHandler(slotCount, ReagenicaItemHandler.NOP, CrusherBlockEntity::isValidItem, rules, outputs);
  }
  private final ReagenicaElectricityManager energy = new ReagenicaElectricityManager(
                          new CallbackSimpleEnergyHandler(MAX_STORE_ENERGY, 200, this::setChanged), 
                          EnergyPolicy.CONSUMER);
  public EnergyHandler energyCapability(){
    return energy.getCapability(null, null);
  }
  private int progress = 0;
  public int getProgress(){return progress;}
  private boolean isChanged = true;
  private Optional<CrusherRecipe> cachedRecipe = Optional.empty();
  private final ContainerData containerData = new ReagenicaContainerData(2) {
    @Override
    public int get(int index){
      return switch (index) {
        case 0 -> progress;
        case 1 -> energy.getAmount();
        default -> throw new IndexOutOfBoundsException();
      };
    }
  };
  public ContainerData getContainerData() {
    return containerData;
  }

  public CrusherBlockEntity(BlockPos worldPosition, BlockState blockState) {
    super(ReagenicaBlockEntities.CRUSHER.get(), worldPosition, blockState);
  }

  @Override
  public void setChanged(){
    super.setChanged();
    this.isChanged = true;
  }

  @Override
  protected void loadAdditional(ValueInput input) {
    super.loadAdditional(input);
    itemHandler.deserialize(input);
    this.progress = input.getIntOr("Progress", 0);
  }

  @Override
  protected void saveAdditional(ValueOutput output) {
    super.saveAdditional(output);
    itemHandler.serialize(output);
    output.putFloat("Progress", progress);
  }

  public ResourceHandler<ItemResource> getItemHandler() {
    return itemHandler;
  }

  @Override
  public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inv, Player player) {
    return new CrusherMenu(containerId, inv, this);
  }

  @Override
  public Component getDisplayName() {
    return Component.translatable("gui.reagenica.crusher");
  }

  public void serverTick(ServerLevel level, BlockPos pos, BlockState state) {
    if(isChanged){
      this.cachedRecipe = CrusherRecipe.getRecipe(level.recipeAccess(), new CrusherRecipe.Input(
        ItemUtil.getStack(itemHandler, 0)
      )).filter(this::canInsert);
    }
    this.isChanged = false;
    if(energy.getAmount() >= ENERGY_TICK_UNIT){
      this.cachedRecipe.ifPresent(recipe -> {
        if(canInsert(recipe)){
          energy.consume(ENERGY_TICK_UNIT);
          this.progress++;
          if(this.progress >= MAX_PROGRESS){
            this.progress = 0;
            ItemStack result = recipe.peekResult().create();
            ReagenicaItemUtils.insert(itemHandler, 1, result);
            ReagenicaItemUtils.consume(itemHandler, 0, 1);
          }
        }
      });
    }
    if(this.cachedRecipe.isEmpty()){
      this.progress = Math.max(0, this.progress-4);
    }
  }
  private boolean canInsert(CrusherRecipe recipe){
    ItemStack stack = recipe.peekResult().create();
    return ReagenicaItemUtils.canInsert(itemHandler, 1, stack);
  }
  @Override
  public @Nullable SlotAccess getSlot(int slot) {
    if(slot < 0 || slot >= itemHandler.size())return null;
    else return SlotAccess.of(
          () -> ItemUtil.getStack(itemHandler, slot),
          stack -> itemHandler.set(slot, ItemResource.of(stack), stack.count())
        );
  }
}
