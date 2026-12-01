package kandango.reagenica.item;

import net.minecraft.world.item.Item;

public class ColoredPowderItem extends Item{
  private final int color;

  public ColoredPowderItem(Properties properties, int color) {
    super(properties);
    this.color = color;
  }

  public int getColor(){
    return color;
  }
  
}
