package pr07;

import java.util.ArrayList;
import java.util.List;

public class ListUtils {
  public static <T> List<T> rotate(List<T> source, int k) {
    int n = source.size();

    if (n == 0) {
      return new ArrayList<>();
    }

    List<T> result = new ArrayList<>(source);

    for (int i = 0; i < n; i++) {
      int newIndex = Math.floorMod((long) i + k, n);
      result.set(newIndex, source.get(i));
    }

    return result;
  }
}
