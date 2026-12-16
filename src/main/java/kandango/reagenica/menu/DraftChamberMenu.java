package kandango.reagenica.menu;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import kandango.reagenica.blockentity.handler.ReagenicaItemHandler;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.recipe.DraftChamberRecipe;
import kandango.reagenica.recipe.DraftChamberRecipe.Input;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaMenus;
import kandango.reagenica.registries.ReagenicaRecipeBookTypes;
import kandango.reagenica.registries.ReagenicaTags;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.recipebook.ServerPlaceRecipe;
import net.minecraft.recipebook.ServerPlaceRecipe.CraftingMenuAccess;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.StackedItemContents;
import net.minecraft.world.inventory.RecipeBookType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

public class DraftChamberMenu extends ReagenicaNoBEMenu implements CraftingMenuAccess<DraftChamberRecipe>{
  private static final List<SlotPriorityRule> rules = List.of(
      SlotPriorityRule.single(ir -> ir.is(ReagenicaTags.DRAFT_CHAMBER_HEATS), 2),
      SlotPriorityRule.single(ir -> ir.is(ReagenicaTags.CATALYSIS), 3)
    );
  // Client constructor
  public DraftChamberMenu(int id, Inventory inv, RegistryFriendlyByteBuf extraData) {
    this(id,inv,extraData.readBlockPos());
  }
  //Server constructor
  public DraftChamberMenu(int containerId, Inventory inv, BlockPos pos) {
    super(ReagenicaMenus.DRAFT_CHAMBER_MENU.get(), ReagenicaBlocks.DRAFT_CHAMBER.block().get(), 6, containerId, inv, pos);
  }

  @Override
  protected List<SlotPriorityRule> quickMoveRules() {
    return rules;
  }
  private boolean isItemValid(int slot, ItemResource resource){
    if(slot<2)return true;
    else if(slot==2)return resource.is(ReagenicaTags.DRAFT_CHAMBER_HEATS);
    else if(slot==3)return resource.is(ReagenicaTags.CATALYSIS);
    else return false;
  }

  @Override
  protected ItemStacksResourceHandler getHandler() {
    return new ReagenicaItemHandler(6, () -> {}, this::isItemValid, rules, List.of(4,5));
  }

  @Override
  protected void internalSlots(ItemStacksResourceHandler handler) {
    this.installSlot(handler, 56, 17);
    this.installSlot(handler, 56, 53);
    this.installSlot(handler, 79, 55);
    this.installSlot(handler, 97, 55);
    this.installSlot(handler, 123, 17);
    this.installSlot(handler, 123, 35);
  }
  public Stream<Slot> inputSlots(){
    return IntStream.range(0, 2).mapToObj(i -> getSlot(i));
  }
  public Slot heatSlot(){
    return getSlot(2);
  }
  public Slot catalystSlot(){
    return getSlot(3);
  }
  public Slot primaryOutputSlot(){
    return getSlot(4);
  }
  public Slot subOutputSlot(){
    return getSlot(5);
  }
  public boolean isInputSlot(Slot slot){
    return slot.getSlotIndex()<4;
  }
  @Override
  public void fillCraftSlotsStackedContents(StackedItemContents contents) {
    for(int i=0; i<4; i++){
      contents.accountStack(getSlot(i).getItem());
    }
  }
  @Override
  public RecipeBookType getRecipeBookType() {
    return ReagenicaRecipeBookTypes.DRAFT_CHAMBER;
  }
  @SuppressWarnings("unchecked")
  @Override
  public PostPlaceAction handlePlacement(boolean useMaxItems, boolean allowDroppingItemsToClear, RecipeHolder<?> recipeHolder, ServerLevel slv, Inventory inventory) {
    Recipe<?> resolvedRecipe = recipeHolder.value();
    if(resolvedRecipe instanceof DraftChamberRecipe){
      final List<Slot> inputSlots = List.of(this.slots.get(0), this.slots.get(1), heatSlot(), catalystSlot());
      return ServerPlaceRecipe.placeRecipe(this, 4, 1, inputSlots, inputSlots, inventory, (RecipeHolder<DraftChamberRecipe>)recipeHolder, useMaxItems, allowDroppingItemsToClear);
    }
    return PostPlaceAction.NOTHING;
  }
  @Override
  public void clearCraftingContent() {
    for(int i=0; i<4; i++){
      this.slots.get(i).set(ItemStack.EMPTY);
    }
  }
  @Override
  public boolean recipeMatches(RecipeHolder<DraftChamberRecipe> recipeHolder) {
    return recipeHolder.value().matches(new Input(this.slots.get(0).getItem(), this.slots.get(1).getItem(), this.slots.get(2).getItem(), this.slots.get(3).getItem()), level);
  }
  
}
