package kandango.reagenica.blockentity;

import java.util.List;
import java.util.Optional;

import javax.annotation.Nullable;

import kandango.reagenica.blockentity.data.ReagenicaContainerData;
import kandango.reagenica.blockentity.electricity.EnergyPolicy;
import kandango.reagenica.blockentity.electricity.ReagenicaElectricityManager;
import kandango.reagenica.blockentity.energy.ElectricityPower;
import kandango.reagenica.blockentity.energy.FuelPower;
import kandango.reagenica.blockentity.energy.MachinePower;
import kandango.reagenica.blockentity.handler.CallbackSimpleEnergyHandler;
import kandango.reagenica.blockentity.handler.ItemHandlerProvider;
import kandango.reagenica.blockentity.handler.ReagenicaItemHandler;
import kandango.reagenica.blockentity.slot.ItemPredicates;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.blockentity.util.ReagenicaFluidUtils;
import kandango.reagenica.blockentity.util.ReagenicaFuelUtils;
import kandango.reagenica.blockentity.util.ReagenicaFuelUtils.ResolvedFuelData;
import kandango.reagenica.blockentity.util.ReagenicaItemUtils;
import kandango.reagenica.menu.HeatFurnaceMenu;
import kandango.reagenica.recipe.HeatFurnaceRecipe;
import kandango.reagenica.registries.ReagenicaBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.SlotProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;

public class HeatFurnaceBlockEntity extends BlockEntity implements MenuProvider, ItemHandlerProvider, SlotProvider, ITickable{
  public static final int slotCount = 8;
  private static final int ENERGY_TICK_UNIT = 10;
  public static final int MAX_PROGRESS = 200;
  private static final int MAX_STORE_ENERGY = 7000;
  public static int getMaxStoreEnergy(){return MAX_STORE_ENERGY;}
  public static final List<SlotPriorityRule> rules = List.of(
    SlotPriorityRule.single(ItemPredicates.isFuel, 1)
  );
  public static final List<Integer> outputs = List.of(2, 3, 5, 7);
  public static boolean isValidItem(int slot, ItemResource resource){
    if(slot==2 || slot==3 || slot==5 || slot==7) return false;
    else return true;
  }
  private final ItemStacksResourceHandler itemHandler = new ReagenicaItemHandler(slotCount, this::setChanged, HeatFurnaceBlockEntity::isValidItem, rules, outputs);
  public ItemStacksResourceHandler getHandler(){return itemHandler;}
  public static ItemStacksResourceHandler getFakeHandler(){
    return new ReagenicaItemHandler(slotCount, ReagenicaItemHandler.NOP, HeatFurnaceBlockEntity::isValidItem, rules, outputs);
  }
  private final ReagenicaElectricityManager energy = new ReagenicaElectricityManager(
                          new CallbackSimpleEnergyHandler(MAX_STORE_ENERGY, 200, this::setChanged), 
                          EnergyPolicy.CONSUMER);
  public EnergyHandler energyCapability(){
    return energy.getCapability(null, null);
  }
  private final FluidStacksResourceHandler fluidHandler = new FluidStacksResourceHandler(2, 8000){
    @Override
    protected void onContentsChanged(int index, FluidStack previousContents) {
      setChanged();
    }
  };
  public FluidStack getFluidStack(int index){
    return FluidUtil.getStack(fluidHandler, index);
  }
  private float progress = 0;
  public int getProgress(){return (int)progress;}
  private int fuel = 0;
  public int getFuel(){return fuel;}
  private float fuelSpeedMul = 1.0f;
  private int maxFuel = 0;
  public int getMaxFuel(){return maxFuel;}
  private boolean isChanged = true;
  private Optional<HeatFurnaceRecipe> cachedRecipe = Optional.empty();
  private final ContainerData containerData = new ReagenicaContainerData(4) {
    @Override
    public int get(int index){
      return switch (index) {
        case 0 -> getProgress();
        case 1 -> energy.getAmount();
        case 2 -> getFuel();
        case 3 -> getMaxFuel();
        default -> throw new IndexOutOfBoundsException();
      };
    }
  };
  public ContainerData getContainerData() {
    return containerData;
  }

  public HeatFurnaceBlockEntity(BlockPos worldPosition, BlockState blockState) {
    super(ReagenicaBlockEntities.HEAT_FURNACE.get(), worldPosition, blockState);
  }

  @Override
  public void setChanged(){
    super.setChanged();
    this.isChanged = true;
  }

  @Override
  protected void loadAdditional(ValueInput input) {
    super.loadAdditional(input);
    itemHandler.deserialize(input.childOrEmpty("items"));
    fluidHandler.deserialize(input.childOrEmpty("fluids"));
    this.progress = input.getIntOr("Progress", 0);
    this.fuelSpeedMul = input.getFloatOr("FuelSpeed", 0.0f);
    this.fuel = input.getIntOr("Fuel", 0);
    this.maxFuel = input.getIntOr("MaxFuel", 0);
  }

  @Override
  protected void saveAdditional(ValueOutput output) {
    super.saveAdditional(output);
    itemHandler.serialize(output.child("items"));
    fluidHandler.serialize(output.child("fluids"));
    output.putFloat("Progress", progress);
    output.putFloat("FuelSpeed", fuelSpeedMul);
    output.putInt("Fuel", fuel);
    output.putInt("MaxFuel", maxFuel);
  }
  @Override
  public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
    return saveWithoutMetadata(registries);
  }

  @Override
  public Packet<ClientGamePacketListener> getUpdatePacket() {
    return ClientboundBlockEntityDataPacket.create(this);
  }

  public ResourceHandler<ItemResource> getItemHandler() {
    return itemHandler;
  }

  @Override
  public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inv, Player player) {
    return new HeatFurnaceMenu(containerId, inv, this);
  }

  @Override
  public Component getDisplayName() {
    return Component.translatable("gui.reagenica.heat_furnace");
  }

  public void serverTick(ServerLevel level, BlockPos pos, BlockState state) {
    if(isChanged){
      this.cachedRecipe = HeatFurnaceRecipe.getRecipe(level.recipeAccess(), new HeatFurnaceRecipe.Input(
        ItemUtil.getStack(itemHandler, 0), FluidUtil.getStack(fluidHandler, 0)
      )).filter(this::canInsert);
    }
    this.isChanged = false;
    this.cachedRecipe.ifPresent(recipe -> {
      if(canInsert(recipe)){
        if(this.fuel <= 0){
          ResolvedFuelData fueldata = ReagenicaFuelUtils.consumeAsFuel(itemHandler, 6, createLootContext(level));
          if(fueldata.isPresent()){
            this.fuel = fueldata.burnTime();
            this.maxFuel = fueldata.burnTime()==0 ? 100 : fueldata.burnTime();
            this.fuelSpeedMul = fueldata.speedMultiplier();
          }
        }
        Optional<? extends MachinePower> power = this.fuel>0 ? FuelPower.INSTANCE_OPTIONAL : ElectricityPower.from(this.energy.handler(), ENERGY_TICK_UNIT);
        power.ifPresent(powerSource -> {
          powerSource.consume();
          this.progress++;
          if(this.progress >= MAX_PROGRESS){
            this.progress=0;
            ReagenicaItemUtils.consume(itemHandler, 0, 1);
            recipe.getFluidIngredient().map(SizedFluidIngredient::amount)
                  .ifPresent(amount -> ReagenicaFluidUtils.consume(fluidHandler, 0, amount));
            HeatFurnaceRecipe.Products products = recipe.peekResult();
            products.product().ifPresent(stack -> ReagenicaItemUtils.insert(itemHandler, 2, stack));
            products.byproduct().ifPresent(stack -> ReagenicaItemUtils.insert(itemHandler, 2, stack));
            products.resultFluid().ifPresent(stack -> ReagenicaFluidUtils.insert(fluidHandler, 0, stack));
          }
        });
      }
    });
    if(this.fuel > 0)this.fuel--;
    if(this.cachedRecipe.isEmpty()){
      if(this.progress > 0) this.progress = Math.max(0, this.progress - 4);
    }
  }
  private boolean canInsert(HeatFurnaceRecipe recipe){
    HeatFurnaceRecipe.Products products = recipe.peekResult();
    ItemStack resultStack = products.product().map(ItemStackTemplate::create).orElse(ItemStack.EMPTY);
    ItemStack byprpduct = products.byproduct().map(ItemStackTemplate::create).orElse(ItemStack.EMPTY);
    FluidStack fluid = products.resultFluid().map(FluidStackTemplate::create).orElse(FluidStack.EMPTY);
    return ReagenicaItemUtils.canInsert(itemHandler, 2, resultStack)
            && ReagenicaItemUtils.canInsert(itemHandler, 3, byprpduct)
            && ReagenicaFluidUtils.canInsert(fluidHandler, 0, fluid);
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
