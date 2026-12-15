package kandango.reagenica.blockentity;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;

import kandango.reagenica.blockentity.handler.ItemHandlerProvider;
import kandango.reagenica.blockentity.handler.ReagenicaItemHandler;
import kandango.reagenica.blockentity.slot.ItemPredicates;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.blockentity.util.ReagenicaFuelUtils;
import kandango.reagenica.blockentity.util.ReagenicaItemUtils;
import kandango.reagenica.blockentity.util.ReagenicaFuelUtils.ResolvedFuelData;
import kandango.reagenica.menu.CookingPotMenu;
import kandango.reagenica.recipe.CookingRecipe;
import kandango.reagenica.registries.ReagenicaBlockEntities;
import kandango.reagenica.registries.ReagenicaItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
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
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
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
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;

public class CookingPotBlockEntity extends BlockEntity implements MenuProvider, ItemHandlerProvider, SlotProvider, ITickable{
  public static final int slotCount = 10;
  public static final List<SlotPriorityRule> rules = List.of(
    SlotPriorityRule.single(ItemPredicates.isFuel.and(ir -> !ir.is(Items.STICK)), 6),
    SlotPriorityRule.single(ir -> ir.is(Items.BOWL), 7)
  );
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
  private float progress = 0;
  public int getProgress(){return (int)progress;}
  private int fuel = 0;
  public int getFuel(){return fuel;}
  private float fuelSpeedMul = 1.0f;
  private int maxFuel = 0;
  public int getMaxFuel(){return maxFuel;}
  private boolean isChanged = true;
  private Optional<CookingRecipe> cachedRecipe = Optional.empty();
  private final ContainerData containerData = new ContainerData() {
    @Override
    public int get(int index) {
      return switch (index) {
        case 0 -> getProgress();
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
  public void setChanged(){
    super.setChanged();
    this.isChanged = true;
  }

  @Override
  protected void loadAdditional(ValueInput input) {
    super.loadAdditional(input);
    itemHandler.deserialize(input);
    this.progress = input.getFloatOr("Progress", 0.0f);
    this.fuelSpeedMul = input.getFloatOr("FuelSpeed", 0.0f);
    this.fuel = input.getIntOr("Fuel", 0);
    this.maxFuel = input.getIntOr("MaxFuel", 0);
  }

  @Override
  protected void saveAdditional(ValueOutput output) {
    super.saveAdditional(output);
    itemHandler.serialize(output);
    output.putFloat("Progress", progress);
    output.putFloat("FuelSpeed", fuelSpeedMul);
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

  public void serverTick(ServerLevel level, BlockPos pos, BlockState state) {
    if(isChanged){
      this.cachedRecipe = CookingRecipe.getRecipe(level.recipeAccess(), new CookingRecipe.Input(
        ItemUtil.getStack(itemHandler, 0),
        ItemUtil.getStack(itemHandler, 1),
        ItemUtil.getStack(itemHandler, 2),
        ItemUtil.getStack(itemHandler, 3),
        ItemUtil.getStack(itemHandler, 4),
        ItemUtil.getStack(itemHandler, 5)
      )).filter(r -> !r.requireBowl() || (itemHandler.getAmountAsInt(7) >= r.peekResult().count()));
    }
    this.isChanged = false;
    this.cachedRecipe.ifPresent(recipe -> {
      if(canInsert(recipe)){
        if(this.fuel <= 0){
          ResolvedFuelData fueldata = ReagenicaFuelUtils.consumeAsFuel(itemHandler, 6, createLootContext(level));
          this.fuel = fueldata.burnTime();
          this.maxFuel = fueldata.burnTime()==0 ? 100 : fueldata.burnTime();
          this.fuelSpeedMul = fueldata.speedMultiplier();
        }
        if(this.fuel>0){
          this.progress += this.fuelSpeedMul;
          if(this.progress >= 200.0f){
            this.progress = 0.0f;
            cook(level, recipe);
          }
        }
      }
    });
    if(this.fuel<=0 || this.cachedRecipe.isEmpty()){
      if(this.progress>0){
        this.progress-=4;
        if(this.progress<0)this.progress=0;
      }
    }
    if(this.fuel>0){
      level.sendParticles(ParticleTypes.FLAME,
        worldPosition.getX() + 0.5,
        worldPosition.getY() + 0.13,
        worldPosition.getZ() + 0.5,
        1,0.2,0,0.2,0.0);
      this.fuel--;
    }
  }
  public boolean canInsert(CookingRecipe recipe){
    ItemStackTemplate dinner = recipe.peekResult();
    ItemStack testtube = new ItemStack(ReagenicaItems.TESTTUBE.item().get(), recipe.testtubeCount());
    return ReagenicaItemUtils.canInsert(itemHandler, 9, dinner) 
            && ReagenicaItemUtils.canInsert(itemHandler, 8, testtube);
  }
  public void cook(ServerLevel slv, CookingRecipe recipe){
    ItemStackTemplate dinner = recipe.peekResult();
    ItemStack testtube = new ItemStack(ReagenicaItems.TESTTUBE.item().get(), recipe.testtubeCount());
    ReagenicaItemUtils.consumeAlls(itemHandler, 0, 6, recipe.getIngredients());
    if(recipe.requireBowl())ReagenicaItemUtils.consume(itemHandler, 7, dinner.count());
    ReagenicaItemUtils.insert(itemHandler, 9, dinner.create());
    ReagenicaItemUtils.insertOrDrop(itemHandler, 8, testtube, slv, this.worldPosition);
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
