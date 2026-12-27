package kandango.reagenica.menu;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

import kandango.reagenica.blockentity.CrusherBlockEntity;
import kandango.reagenica.blockentity.data.ClientContainerData;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.recipe.CrusherRecipe;
import kandango.reagenica.recipe.CrusherRecipe.Input;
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
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

public class CrusherMenu extends ReagenicaBlockEntityRecipeMenu<CrusherBlockEntity> implements CraftingMenuAccess<CrusherRecipe>{
  private final ContainerData data;
  // Client constructor
  public CrusherMenu(int id, Inventory inv, RegistryFriendlyByteBuf extraData) {
    this(id,inv,null,new ClientContainerData(2),inv.player.level(),extraData.readBlockPos());
  }

  // Server constructor
  public CrusherMenu(int id, Inventory inv, CrusherBlockEntity be) {
    this(id,inv,be,be.getContainerData(),Objects.requireNonNull(be.getLevel()),be.getBlockPos());
  }
  private CrusherMenu(int id,Inventory inv, CrusherBlockEntity be, ContainerData data, Level level,BlockPos pos) {
    super(
        ReagenicaMenus.CRUSHER_MENU.get(),
        id,inv,be,data,level,pos,
        ReagenicaBlocks.CRUSHER.block().get()
    );
    this.data = data;
  }
  public int getProgress() {
    return data.get(0);
  }
  public int getEnergy() {
    return data.get(1);
  }

  public Stream<Slot> inputSlots(){
    return Stream.of(this.slots.get(0));
  }
  public Slot outputSlot(){
    return this.slots.get(1);
  }

  @Override
  protected ItemStacksResourceHandler getCloneHandler() {
    return CrusherBlockEntity.getFakeHandler();
  }

  @Override
  protected List<SlotPriorityRule> quickMoveRules() {
    return CrusherBlockEntity.rules;
  }

  @Override
  protected void internalSlots(ItemStacksResourceHandler handler) {
    this.installSlot(56, 35);
    this.installSlot(116, 35);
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
    if(resolvedRecipe instanceof CrusherRecipe){
      final List<Slot> inputSlots = inputSlots().toList();
      return ServerPlaceRecipe.placeRecipe(this, 3, 2, inputSlots, inputSlots, inventory, (RecipeHolder<CrusherRecipe>)recipeHolder, useMaxItems, allowDroppingItemsToClear);
    }
    return PostPlaceAction.NOTHING;
  }

  @Override
  public void clearCraftingContent() {
    this.getSlot(0).set(ItemStack.EMPTY);
  }

  @Override
  public boolean recipeMatches(RecipeHolder<CrusherRecipe> recipeHolder) {
    return recipeHolder.value().matches(new Input(this.getSlot(0).getItem()), level);
  }
  
}
