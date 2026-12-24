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
  public static final VoxelShape HOLIDAY_TREE = ShapeStream.create(6,0,6,10,2,10)
                                                     .add(7,2,7,9,3,9)
                                                     .add(3,3,3,13,5,13)
                                                     .add(4,5,4,12,8,12)
                                                     .add(5,8,5,11,11,11)
                                                     .add(6,11,6,10,14,10)
                                                     .add(7,14,7,9,16,9)
                                                     .build();
}
