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
  public static final Map<Direction,VoxelShape> ONSEN_STONE = ShapeStream.create(1, 0, 0, 15, 1, 15)
                                                                      .add(1, 1, 3, 15, 10, 13)
                                                                      .createRots(Direction.Plane.HORIZONTAL);
  public static final Map<Direction,VoxelShape> ONSEN_WOOD = ShapeStream.create(3, 0, 4, 13, 6, 12)
                                                                      .add(2, 6, 0, 14, 10, 14)
                                                                      .add(2,10,5,14,11,14)
                                                                      .createRots(Direction.Plane.HORIZONTAL);
}
