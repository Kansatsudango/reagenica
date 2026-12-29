package kandango.reagenica.menu;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import kandango.reagenica.blockentity.HeatFurnaceBlockEntity;
import kandango.reagenica.blockentity.data.ClientContainerData;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.recipe.HeatFurnaceRecipe;
import kandango.reagenica.recipe.HeatFurnaceRecipe.Input;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaMenus;
import kandango.reagenica.registries.ReagenicaRecipeBookTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.recipebook.ServerPlaceRecipe;
import net.minecraft.recipebook.ServerPlaceRecipe.CraftingMenuAccess;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.StackedItemContents;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.RecipeBookType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

public class HeatFurnaceMenu extends ReagenicaBlockEntityRecipeMenu<HeatFurnaceBlockEntity> implements CraftingMenuAccess<HeatFurnaceRecipe>{
  private final ContainerData data;
  // Client constructor
  public HeatFurnaceMenu(int id, Inventory inv, RegistryFriendlyByteBuf extraData) {
    this(id,inv,null,new ClientContainerData(4),inv.player.level(),extraData.readBlockPos());
  }

  // Server constructor
  public HeatFurnaceMenu(int id, Inventory inv, HeatFurnaceBlockEntity be) {
    this(id,inv,be,be.getContainerData(),Objects.requireNonNull(be.getLevel()),be.getBlockPos());
  }
  private HeatFurnaceMenu(int id,Inventory inv, HeatFurnaceBlockEntity be, ContainerData data, Level level,BlockPos pos) {
    super(
        ReagenicaMenus.HEAT_FURNACE_MENU.get(),
        id,inv,be,data,level,pos,
        ReagenicaBlocks.HEAT_FURNACE.block().get()
    );
    this.data = data;
  }
  public int getProgress() {
    return data.get(0);
  }
  public int getEnergy() {
    return data.get(1);
  }
  public int getFuel() {
    return data.get(2);
  }
  public int getMaxFuel() {
    return data.get(3);
  }
  public FluidStack getInputFluid(){
    return this.getSidedBlockEntity(HeatFurnaceBlockEntity.class).map(b -> b.getFluidStack(0)).orElse(FluidStack.EMPTY);
  }
  public FluidStack getResultFluid(){
    return this.getSidedBlockEntity(HeatFurnaceBlockEntity.class).map(b -> b.getFluidStack(1)).orElse(FluidStack.EMPTY);
  }

  public Stream<Slot> inputSlots(){
    return Stream.of(this.slots.get(0));
  }
  public Slot outputSlot(){
    return this.slots.get(2);
  }
  public Slot byproductSlot(){
    return this.slots.get(3);
  }

  @Override
  protected ItemStacksResourceHandler getCloneHandler() {
    return HeatFurnaceBlockEntity.getFakeHandler();
  }

  @Override
  protected List<SlotPriorityRule> quickMoveRules() {
    return HeatFurnaceBlockEntity.rules;
  }

  @Override
  protected void internalSlots(ItemStacksResourceHandler handler) {
    this.installSlot(56, 23);
    this.installSlot(56, 59);
    this.installSlot(109, 24);
    this.installSlot(109, 48);
    this.installSlot(5, 30);
    this.installSlot(5, 62);
    this.installSlot(155, 30);
    this.installSlot(155, 62);
  }

  @Override
  public void fillCraftSlotsStackedContents(StackedItemContents contents) {
    contents.accountStack(getSlot(0).getItem());
  }

  @Override
  public RecipeBookType getRecipeBookType() {
    return ReagenicaRecipeBookTypes.CRUSHER;
  }

  @SuppressWarnings("unchecked")
  @Override
  public PostPlaceAction handlePlacement(boolean useMaxItems, boolean allowDroppingItemsToClear, RecipeHolder<?> recipeHolder, ServerLevel slv, Inventory inventory) {
    Recipe<?> resolvedRecipe = recipeHolder.value();
    if(resolvedRecipe instanceof HeatFurnaceRecipe){
      final List<Slot> inputSlots = inputSlots().toList();
      return ServerPlaceRecipe.placeRecipe(this, 3, 2, inputSlots, inputSlots, inventory, (RecipeHolder<HeatFurnaceRecipe>)recipeHolder, useMaxItems, allowDroppingItemsToClear);
    }
    return PostPlaceAction.NOTHING;
  }

  @Override
  public void clearCraftingContent() {
    this.getSlot(0).set(ItemStack.EMPTY);
  }

  @Override
  public boolean recipeMatches(RecipeHolder<HeatFurnaceRecipe> recipeHolder) {
    return recipeHolder.value().matches(new Input(this.getSlot(0).getItem(), this.getSidedBlockEntity(HeatFurnaceBlockEntity.class).map(b -> b.getFluidStack(0)).orElse(FluidStack.EMPTY)), level);
  }
  
}
