package kandango.reagenica.blockentity.data;

import net.minecraft.world.inventory.ContainerData;

public abstract class ReagenicaContainerData implements ContainerData{
  protected final int[] values;
  private final int size;

  public ReagenicaContainerData(int size){
    this.values = new int[size];
    this.size = size;
  }

  @Override
  public void set(int index, int value) {
    values[index] = value;
  }
  @Override
  public int getCount() {
    return size;
  }
}
