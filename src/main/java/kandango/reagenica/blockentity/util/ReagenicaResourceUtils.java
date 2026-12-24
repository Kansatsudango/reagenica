package kandango.reagenica.blockentity.util;

import java.util.function.Supplier;

import net.neoforged.neoforge.transfer.resource.Resource;

public class ReagenicaResourceUtils {
  public static <T extends Resource> T orGet(T prime, Supplier<? extends T> other){
    return prime.isEmpty() ? other.get() : prime;
  }
}
