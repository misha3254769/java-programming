package pr08;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Practice08 {
  public static void main(String[] args) {
    Path path = Path.of(args.length > 0 ? args[0] : "src/main/resources/pr08/items.txt");

    try {
      List<Item> items = ItemLoader.load(path);
      System.out.println("=== 1. Загрузка предметов ===");
      System.out.println("Всего предметов: " + items.size());

      System.out.println("\n=== 2. Группировка по редкости ===");
      Map<String, List<Item>> groups = ItemUtils.groupByRarity(items);
      for (Map.Entry<String, List<Item>> entry : groups.entrySet()) {
        System.out.println(entry.getKey() + " (" + entry.getValue().size() + "):");
        for (Item item : entry.getValue()) {
          System.out.println("  " + item);
        }
      }

      System.out.println("\n=== 3. Уникальные названия ===");
      Set<String> names = ItemUtils.getUniqueNames(items);
      System.out.println(names);
      System.out.println("Всего предметов: " + items.size());
      System.out.println("Уникальных названий: " + names.size());
      System.out.println("Повторных записей по названию: " + (items.size() - names.size()));

      System.out.println("\n=== 4. Топ-3 по силе ===");
      List<Item> top = ItemUtils.getTop3Power(items);
      for (int i = 0; i < top.size(); i++) {
        System.out.println((i + 1) + ". " + top.get(i));
      }

      System.out.println("\n=== 5. Фильтрация и отчёт ===");
      Predicate<Item> powerful = item -> item.getPower() > 12;
      Predicate<Item> extremelyPowerful = item -> item.getPower() > 100;
      List<Item> filtered = ItemUtils.filter(items, powerful);
      List<Item> emptyResult = ItemUtils.filter(items, extremelyPowerful);
      Function<Item, String> formatter = item -> item.getName() + " | Сила: " + item.getPower();
      Consumer<String> printer = System.out::println;

      System.out.println("Сила > 12: " + filtered.size() + " предметов");
      ItemUtils.printReport(filtered, formatter, printer);
      System.out.println("Сила > 100: " + emptyResult.size() + " предметов");
      ItemUtils.printReport(emptyResult, formatter, printer);
      if (emptyResult.isEmpty()) {
        System.out.println("Нет подходящих предметов.");
      }

      System.out.println("\n=== 6. Суммарная сила ===");
      Calculation<Item> power = item -> item.getPower();
      System.out.println("Все предметы: " + ItemUtils.sum(items, power));
      System.out.println("Сила > 12: " + ItemUtils.sum(filtered, power));
      System.out.println("Сила > 100: " + ItemUtils.sum(emptyResult, power));
    } catch (IOException e) {
      System.out.println("Ошибка чтения файла: " + e.getMessage());
    }
  }
}
