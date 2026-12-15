package pr08;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class ItemUtils {

  public static Map<String, List<Item>> groupByRarity(List<Item> items) {
    Map<String, List<Item>> groups = new LinkedHashMap<>();

    for (Item item : items) {
      String rarity = item.getRarity();

      if (!groups.containsKey(rarity)) {
        groups.put(rarity, new ArrayList<>());
      }

      List<Item> list = groups.get(rarity);
      list.add(item);
    }

    return groups;
  }

  public static Set<String> getUniqueNames(List<Item> items) {
    Set<String> names = new LinkedHashSet<>();

    for (Item item : items) {
      names.add(item.getName());
    }

    return names;
  }

  public static List<Item> getTop3Power(List<Item> items) {
    List<Item> sorted = new ArrayList<>(items);

    Comparator<Item> byPower = Comparator.comparingInt(Item::getPower).reversed();

    sorted.sort(byPower);

    int limit = Math.min(3, sorted.size());

    return sorted.subList(0, limit);
  }

  public static List<Item> filter(List<Item> items, Predicate<Item> condition) {
    List<Item> result = new ArrayList<>();

    for (Item item : items) {
      if (condition.test(item)) {
        result.add(item);
      }
    }

    return result;
  }

  public static void printReport(
      List<Item> items, Function<Item, String> formatter, Consumer<String> printer) {
    for (Item item : items) {
      printer.accept(formatter.apply(item));
    }
  }

  public static <T> double sum(List<T> values, Calculation<T> calculation) {
    double total = 0;

    for (T t : values) {
      total += calculation.calculate(t);
    }

    return total;
  }
}
