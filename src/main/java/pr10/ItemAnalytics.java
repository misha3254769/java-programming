package pr10;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import pr08.Item;

public class ItemAnalytics {

  private ItemAnalytics() {}

  public static List<String> getPowerfulItemNames(List<Item> items) {
    return items.stream()
        .filter(item -> item.getPower() >= 50)
        .map(Item::getName)
        .sorted()
        .toList();
  }

  public static double getAveragePower(List<Item> items) {
    return items.stream().mapToInt(Item::getPower).average().orElse(0.0);
  }

  public static boolean hasPowerfulItems(List<Item> items) {
    return items.stream().anyMatch(item -> item.getPower() >= 50);
  }

  public static Map<String, List<Item>> groupByRarity(List<Item> items) {
    return items.stream().collect(Collectors.groupingBy(Item::getRarity));
  }

  public static Optional<Item> findBest(List<Item> items) {
    return items.stream().max(Comparator.comparingInt(Item::getPower));
  }

  public static String getBestItemReport(List<Item> items) {
    return findBest(items)
        .map(item -> item.getName() + " | Сила: " + item.getPower())
        .orElse("Нет данных");
  }

  public static LocalDate getCraftCompletionDate(LocalDate craftDate) {
    return craftDate.plusDays(7);
  }

  public static long countNonEmptyLines(Path path) throws IOException {
    try (Stream<String> lines = Files.lines(path)) {
      return lines.filter(line -> !line.isBlank()).count();
    }
  }
}
