package kandango.reagenica.blockentity.data;

public class ClientContainerData extends ReagenicaContainerData{

  public ClientContainerData(int size) {
    super(size);
  }

  @Override
  public int get(int index) {
    return values[index];
  }
  
}
