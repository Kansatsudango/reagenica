package kandango.reagenica.menu;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import kandango.reagenica.blockentity.handler.ReagenicaItemHandler;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.menu.slot.ResultSlot;
import kandango.reagenica.recipe.DraftChamberRecipe;
import kandango.reagenica.recipe.DraftChamberRecipe.Input;
import kandango.reagenica.recipe.io.IngredientWithCount;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaMenus;
import kandango.reagenica.registries.ReagenicaRecipeBookTypes;
import kandango.reagenica.registries.ReagenicaTags;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.recipebook.ServerPlaceRecipe;
import net.minecraft.recipebook.ServerPlaceRecipe.CraftingMenuAccess;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.StackedItemContents;
import net.minecraft.world.inventory.RecipeBookType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemUtil;

public class DraftChamberMenu extends ReagenicaNoBEMenu implements CraftingMenuAccess<DraftChamberRecipe>{
  private static final List<SlotPriorityRule> rules = List.of(
      SlotPriorityRule.single(ir -> ir.is(ReagenicaTags.DRAFT_CHAMBER_HEATS), 2),
      SlotPriorityRule.single(ir -> ir.is(ReagenicaTags.CATALYSIS), 3)
    );
  private final ItemStacksResourceHandler handler;
  private Optional<DraftChamberRecipe> currentRecipe;
  // Client constructor
  public DraftChamberMenu(int id, Inventory inv, RegistryFriendlyByteBuf extraData) {
    this(id,inv,extraData.readBlockPos());
  }
  //Server constructor
  public DraftChamberMenu(int containerId, Inventory inv, BlockPos pos) {
    super(ReagenicaMenus.DRAFT_CHAMBER_MENU.get(), ReagenicaBlocks.DRAFT_CHAMBER.block().get(), 6, containerId, inv, pos);
    this.handler = new ReagenicaItemHandler(6, () -> {if(!this.placingRecipe){updateRecipe();}}, DraftChamberMenu::isItemValid, rules, List.of(4,5));
    this.container = new ItemResourceHandlerContainer(handler);
    initSlots(inv, handler);
  }
  private boolean placingRecipe;

  @Override
  protected List<SlotPriorityRule> quickMoveRules() {
    return rules;
  }
  private static boolean isItemValid(int slot, ItemResource resource){
    if(slot<2)return true;
    else if(slot==2)return resource.is(ReagenicaTags.DRAFT_CHAMBER_HEATS);
    else if(slot==3)return resource.is(ReagenicaTags.CATALYSIS);
    else return false;
  }

  @Override
  protected ItemStacksResourceHandler getHandler() {
    return handler;
  }

  @Override
  protected void internalSlots(ItemStacksResourceHandler handler) {
    this.installSlot(handler, 56, 17);
    this.installSlot(handler, 56, 53);
    this.installSlot(handler, 79, 55);
    this.installSlot(handler, 97, 55);
    this.installSlot(i -> new ResultSlot((p,s) -> this.react(p, s, true), this, handler, handler::set, i, 123, 17));
    this.installSlot(i -> new ResultSlot((p,s) -> this.react(p, s, false), this, handler, handler::set, i, 123, 35));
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
    if(resolvedRecipe instanceof DraftChamberRecipe recipe){
      int primaryIngredientCount = recipe.getIngredients().get(0).getCount();
      int secondaryIngredientCount = recipe.getIngredients().size()==2 ? recipe.getIngredients().get(1).getCount() : 0;
      Slot slot0 = this.slots.get(0);
      Slot slot1 = this.slots.get(1);
      List<Slot> virtualSlots = new ArrayList<>();
      for(int i=0; i<primaryIngredientCount; i++){
        virtualSlots.add(slot0);
      }
      for(int i=0; i<secondaryIngredientCount; i++){
        virtualSlots.add(slot1);
      }
      virtualSlots.add(heatSlot());
      virtualSlots.add(catalystSlot());
      return ServerPlaceRecipe.placeRecipe(this, 4, 1, virtualSlots, virtualSlots, inventory, (RecipeHolder<DraftChamberRecipe>)recipeHolder, useMaxItems, allowDroppingItemsToClear);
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
    return recipeHolder.value().matches(stuffInput(), level);
  }

  private Input stuffInput(){
    return new Input(this.slots.get(0).getItem(), this.slots.get(1).getItem(), this.slots.get(2).getItem(), this.slots.get(3).getItem());
  }

  public ItemStack quickMoveStack(Player player, int slotIndex) {
    Slot slot = this.slots.get(slotIndex);
    if (slot != null && slot.hasItem()) {
      ItemStack stack = slot.getItem();
      ItemStack original = stack.copy();
      if (slotIndex == 4 || slotIndex == 5) {
        if (!this.moveItemStackTo(stack, 6, 42, true)) {
          return ItemStack.EMPTY;
        }
        slot.onQuickCraft(stack, original);
      } else if (slotIndex < 6) {
        if (!moveItemStackTo(stack, 6, 42, true)) {
          return ItemStack.EMPTY;
        }
      } else {
        if (!moveItemStackTo(stack, 0, 4, false)) {
          return ItemStack.EMPTY;
        }
      }

      if (stack.isEmpty()) {
        slot.setByPlayer(ItemStack.EMPTY);
      } else {
        slot.setChanged();
      }

      if (stack.getCount() == original.getCount()) {
        return ItemStack.EMPTY;
      }

      slot.onTake(player, stack);
      return original;
    }
    return ItemStack.EMPTY;
  }

  private void updateRecipe() {
    placingRecipe=true;
    try{
      if (level instanceof ServerLevel slv){
        currentRecipe = DraftChamberRecipe.getRecipe(slv.recipeAccess(), stuffInput());
        if (currentRecipe.isPresent()) {
          DraftChamberRecipe recipe = currentRecipe.get();

          ItemStackTemplate primary = recipe.peekPrimaryResult();
          handler.set(4, ItemResource.of(primary.item()), primary.count());
          recipe.peekSubResult().ifPresentOrElse(secondary -> {
            handler.set(5, ItemResource.of(secondary.item()), secondary.count());
          }, () -> {
            handler.set(5, ItemResource.EMPTY, 0);
          });
        } else {
          handler.set(4, ItemResource.EMPTY, 0);
          handler.set(5, ItemResource.EMPTY, 0);
        }
        broadcastChanges();
      }
    }finally{
      placingRecipe=false;
    }
  }

  private void react(ServerPlayer sp, ItemStack taken, boolean isPrimarySlot){
    updateRecipe();
    if(this.currentRecipe.isEmpty())return;
    int index = isPrimarySlot ? 4 : 5;
    int otherIndex = 9-index;
    ItemStack stackInOther = ItemUtil.getStack(handler, otherIndex);
    if(!stackInOther.isEmpty()){
      player.getInventory().add(stackInOther);
      if(!stackInOther.isEmpty()){
        player.drop(stackInOther, false, Prediction.PREDICTED);
      }
    }
    consume();
  }

  private void consume(){
    DraftChamberRecipe recipe = currentRecipe.orElseThrow();
    List<IngredientWithCount> ingredients = recipe.getIngredients();
    boolean inverted = !ingredients.get(0).test(ItemUtil.getStack(handler, 0));
    int primaryIngredientSlot = inverted?1:0;
    int secondaryIngredientSlot = 1-primaryIngredientSlot;
    ItemStack stackInPrimary = ItemUtil.getStack(handler, primaryIngredientSlot);
    ItemStack stackInSecondary = ItemUtil.getStack(handler, secondaryIngredientSlot);
    int primaryAfter = stackInPrimary.count() - recipe.getIngredients().get(0).getCount();
    handler.set(primaryIngredientSlot, primaryAfter==0 ? ItemResource.EMPTY : ItemResource.of(stackInPrimary), primaryAfter);
    if(ingredients.size()==2){
      int secondaryAfter = stackInSecondary.count() - recipe.getIngredients().get(1).getCount();
      handler.set(secondaryIngredientSlot, secondaryAfter==0 ? ItemResource.EMPTY : ItemResource.of(stackInSecondary), secondaryAfter);
    }
  }
  @Override
  public void removed(Player player) {
    super.removed(player);
    if (player instanceof ServerPlayer sp) {
      IntStream.of(0,1,2,3).mapToObj(i -> ItemUtil.getStack(handler, i)).forEach(stack -> returnItem(stack, sp));
    }
}
}
