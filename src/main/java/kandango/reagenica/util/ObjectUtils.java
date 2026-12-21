package kandango.reagenica.util;

import java.util.Optional;

public class ObjectUtils {
  public static <T> Optional<T> safeCast(Object object, Class<T> clazz){
    return clazz.isInstance(object) ? Optional.of(clazz.cast(object)) : Optional.empty();
  }
}
