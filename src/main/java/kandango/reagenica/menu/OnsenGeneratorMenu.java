package kandango.reagenica.menu;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import kandango.reagenica.Reagenica;
import kandango.reagenica.blockentity.OnsenGeneratorBlockEntity;
import kandango.reagenica.blockentity.slot.SlotPriorityRule;
import kandango.reagenica.registries.ReagenicaBlocks;
import kandango.reagenica.registries.ReagenicaMenus;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;

public class OnsenGeneratorMenu extends ReagenicaBlockEntityMenu<OnsenGeneratorBlockEntity>{
  // Client constructor
  public OnsenGeneratorMenu(int id, Inventory inv, RegistryFriendlyByteBuf extraData) {
    this(id,inv,null,inv.player.level(),extraData.readBlockPos());
  }

  // Server constructor
  public OnsenGeneratorMenu(int id, Inventory inv, OnsenGeneratorBlockEntity be) {
    this(id,inv,be,Objects.requireNonNull(be.getLevel()),be.getBlockPos());
  }
  private OnsenGeneratorMenu(int id,Inventory inv, OnsenGeneratorBlockEntity be, Level level,BlockPos pos) {
    super(
        ReagenicaMenus.ONSEN_GENERATOR_MENU.get(),
        id,inv,be,Optional.empty(),level,pos,
        ReagenicaBlocks.ONSEN_GENERATOR.block().get()
    );
    Reagenica.LOGGER.info("Side: {}, Fluid: {}",level.isClientSide(), getSidedBlockEntity(OnsenGeneratorBlockEntity.class).map(b -> FluidUtil.getStack(b.getTank(), 0).toString()).orElse("Failed to fetch"));
  }

  public FluidStack getFluidStackInTank(){
    return getSidedBlockEntity(OnsenGeneratorBlockEntity.class)
              .map(b -> FluidUtil.getStack(b.getTank(), 0))
              .orElse(FluidStack.EMPTY);
  }

  @Override
  protected ItemStacksResourceHandler getCloneHandler() {
    return OnsenGeneratorBlockEntity.getFakeHandler();
  }

  @Override
  protected List<SlotPriorityRule> quickMoveRules() {
    return OnsenGeneratorBlockEntity.rules;
  }

  @Override
  protected void internalSlots(ItemStacksResourceHandler handler) {
    this.installSlot(98, 18);
    this.installSlot(98, 50);
  }
  
}
