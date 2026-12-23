package pr10;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import pr08.Item;
import pr08.ItemLoader;

public class Practice10 {

  private Practice10() {}

  public static void main(String[] args) {
    Path path = Path.of("src/main/resources/pr10/items.txt");

    try {
      List<Item> items = ItemLoader.load(path);
      System.out.println("=== Загрузка предметов ===");
      System.out.println("Всего предметов: " + items.size());

      System.out.println("\n=== Предметы с силой >= 50 ===");
      List<String> powerfulNames = ItemAnalytics.getPowerfulItemNames(items);
      powerfulNames.forEach(System.out::println);

      System.out.println("\n=== Средняя сила ===");
      System.out.printf("%.2f%n", ItemAnalytics.getAveragePower(items));

      System.out.println("\n=== Наличие сильных предметов ===");
      System.out.println(ItemAnalytics.hasPowerfulItems(items));

      System.out.println("\n=== Группировка по редкости ===");
      Map<String, List<Item>> groups = ItemAnalytics.groupByRarity(items);
      for (Map.Entry<String, List<Item>> entry : groups.entrySet()) {
        System.out.println(entry.getKey() + ":");
        for (Item item : entry.getValue()) {
          System.out.println("  " + item);
        }
      }

      System.out.println("\n=== Лучший предмет: исходный список ===");
      printBestResult(items);

      System.out.println("\n=== Лучший предмет: пустой список ===");
      printBestResult(List.of());

      System.out.println("\n=== Дата крафта ===");
      LocalDate craftDate = LocalDate.now();
      System.out.println("Начало крафта: " + craftDate);
      System.out.println("Окончание крафта: " + ItemAnalytics.getCraftCompletionDate(craftDate));

      System.out.println("\n=== Потоковое чтение файла ===");
      System.out.println("Непустых строк: " + ItemAnalytics.countNonEmptyLines(path));

    } catch (IOException e) {
      System.out.println("Ошибка чтения файла: " + e.getMessage());
    }
  }

  private static void printBestResult(List<Item> items) {
    System.out.println("Отчёт (map + orElse): " + ItemAnalytics.getBestItemReport(items));

    try {
      Item best =
          ItemAnalytics.findBest(items)
              .orElseThrow(
                  () -> new NoSuchElementException("Нет данных для выбора лучшего предмета"));
      System.out.println("Предмет (orElseThrow): " + best);
    } catch (NoSuchElementException e) {
      System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
    }
  }
}
