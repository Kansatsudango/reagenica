package kandango.reagenica.blockentity;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.jspecify.annotations.Nullable;

import kandango.reagenica.block.FacedBlockWithBlockEntity;
import kandango.reagenica.blockentity.data.ReagenicaContainerData;
import kandango.reagenica.blockentity.electricity.EnergyPolicy;
import kandango.reagenica.blockentity.electricity.ReagenicaElectricityManager;
import kandango.reagenica.blockentity.handler.CallbackSimpleEnergyHandler;
import kandango.reagenica.blockentity.handler.ItemHandlerProvider;
import kandango.reagenica.blockentity.handler.ReagenicaItemHandler;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.blockentity.util.ReagenicaFuelUtils;
import kandango.reagenica.blockentity.util.ReagenicaFuelUtils.ResolvedFuelData;
import kandango.reagenica.menu.FuelGeneratorMenu;
import kandango.reagenica.registries.ReagenicaBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.SlotProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;

public class FuelGeneratorBlockEntity extends BlockEntity implements MenuProvider, ItemHandlerProvider, SlotProvider, ITickable{
  public static final int slotCount = 1;
  private static final int MAX_STORE_ENERGY = 3000;
  public static int getMaxStoreEnergy(){return MAX_STORE_ENERGY;}
  public static final List<SlotPriorityRule> rules = List.of();
  public static final List<Integer> outputs = List.of();
  private final ItemStacksResourceHandler itemHandler = new ReagenicaItemHandler(slotCount, this::setChanged, (_,_)->true, rules, outputs);
  public ItemStacksResourceHandler getHandler(){return itemHandler;}
  public static ItemStacksResourceHandler getFakeHandler(){
    return new ReagenicaItemHandler(slotCount, ReagenicaItemHandler.NOP, (_,_)->true, rules, outputs);
  }
  private final ReagenicaElectricityManager energy = new ReagenicaElectricityManager(
                          new CallbackSimpleEnergyHandler(MAX_STORE_ENERGY, 200, this::setChanged), 
                          EnergyPolicy.GENERATOR);
  public EnergyHandler energyCapability(){
    return energy.getCapability(null, null);
  }
  private int fuel = 0;
  public int getFuel(){return fuel;}
  private float fuelSpeedMul = 1.0f;
  private int maxFuel = 0;
  public int getMaxFuel(){return maxFuel;}
  private final ContainerData containerData = new ReagenicaContainerData(3) {
    @Override
    public int get(int index) {
      return switch (index) {
        case 0 -> fuel;
        case 1 -> maxFuel;
        case 2 -> energy.getAmount();
        default -> throw new IndexOutOfBoundsException();
      };
    }
  };
  public ContainerData getContainerData() {
    return containerData;
  }

  public FuelGeneratorBlockEntity(BlockPos worldPosition, BlockState blockState) {
    super(ReagenicaBlockEntities.FUEL_GENERATOR.get(), worldPosition, blockState);
  }

  @Override
  protected void loadAdditional(ValueInput input) {
    super.loadAdditional(input);
    itemHandler.deserialize(input);
    energy.handler().deserialize(input);
    this.fuelSpeedMul = input.getFloatOr("FuelSpeed", 0.0f);
    this.fuel = input.getIntOr("Fuel", 0);
    this.maxFuel = input.getIntOr("MaxFuel", 0);
  }

  @Override
  protected void saveAdditional(ValueOutput output) {
    super.saveAdditional(output);
    itemHandler.serialize(output);
    energy.handler().serialize(output);
    output.putFloat("FuelSpeed", fuelSpeedMul);
    output.putInt("Fuel", fuel);
    output.putInt("MaxFuel", maxFuel);
  }

  public ResourceHandler<ItemResource> getItemHandler() {
    return itemHandler;
  }

  @Override
  public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inv, Player player) {
    return new FuelGeneratorMenu(containerId, inv, this);
  }

  @Override
  public Component getDisplayName() {
    return Component.translatable("gui.reagenica.fuel_generator");
  }

  public void serverTick(ServerLevel level, BlockPos pos, BlockState state) {
    boolean lit = false;
    if(this.fuel <= 0){
      ResolvedFuelData fueldata = ReagenicaFuelUtils.consumeAsFuel(itemHandler, 0, createLootContext(level));
      this.fuel = fueldata.burnTime();
      this.maxFuel = fueldata.burnTime()==0 ? 100 : fueldata.burnTime();
      this.fuelSpeedMul = fueldata.speedMultiplier();
    }
    if(this.fuel>0){
      lit=true;
      this.fuel--;
      this.energy.generate(10);
    }else{
      this.maxFuel = 0;
    }
    if(state.getBlock() instanceof FacedBlockWithBlockEntity machine){
      machine.setLit(state, lit);
    }
    this.energy.sendEnergy(level, pos, Set.of(EnergyPolicy.CONSUMER, EnergyPolicy.BATTERY), Direction.values());
  }
  @Override
  public @Nullable SlotAccess getSlot(int slot) {
    if(slot < 0 || slot >= itemHandler.size())return null;
    else return SlotAccess.of(
          () -> ItemUtil.getStack(itemHandler, slot),
          stack -> itemHandler.set(slot, ItemResource.of(stack), stack.count())
        );
  }

  private LootContext createLootContext(ServerLevel level){
    LootParams params = new LootParams.Builder(level)
        .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(worldPosition))
        .withParameter(LootContextParams.BLOCK_STATE, getBlockState())
        .withParameter(LootContextParams.BLOCK_ENTITY, this)
        .withParameter(LootContextParams.CONTAINER, this)
        .create(LootContextParamSets.CONTAINER_PROCESS);
    return new LootContext.Builder(params)
        .create(Optional.empty());

  }
}