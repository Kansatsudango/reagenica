package kandango.reagenica.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;

public interface ITickable {
  public void serverTick(ServerLevel level, BlockPos pos, BlockState state);
}
