package kandango.reagenica.block;

import java.util.Map;

import kandango.reagenica.util.ShapeStream;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BlockShapes {
  public static final Map<Direction,VoxelShape> COOKING_POT = ShapeStream.create(1, 0, 1, 15, 2, 15)
                                                                      .add(3, 2, 3, 13, 11, 13)
                                                                      .add(1, 9, 6, 3, 10, 10)
                                                                      .add(13, 9, 6, 15, 10, 10)
                                                                      .createRots(Direction.values());
}
