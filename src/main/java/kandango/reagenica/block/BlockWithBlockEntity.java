package kandango.reagenica.block;

import java.util.function.BiFunction;

import org.jspecify.annotations.Nullable;

import kandango.reagenica.blockentity.ITickable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class BlockWithBlockEntity<T extends BlockEntity> extends Block implements EntityBlock{
  private final BiFunction<? super BlockPos, ? super BlockState, ? extends T> beSupplier;

  public BlockWithBlockEntity(Properties properties, BiFunction<? super BlockPos, ? super BlockState, ? extends T> blockEntity) {
    super(properties);
    this.beSupplier = blockEntity;
  }

  @Override 
  protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
    if (!level.isClientSide()) {
      var blockEntity = level.getBlockEntity(pos);
      if (blockEntity instanceof MenuProvider provider && player instanceof ServerPlayer sp) {
        sp.openMenu(provider, pos);
      }
    }
    return InteractionResult.SUCCESS;
  }
  @Override
  public @Nullable T newBlockEntity(BlockPos pos, BlockState state) {
    return beSupplier.apply(pos, state);
  }
  @Override
  public <U extends BlockEntity> BlockEntityTicker<U> getTicker(Level level, BlockState blockState, BlockEntityType<U> type) {
    return (Level lv, BlockPos pos, BlockState state, U be) -> {
      if(lv instanceof ServerLevel slv && be instanceof ITickable tickable){
        tickable.serverTick(slv, pos, blockState);
      }
    };
  }
}
