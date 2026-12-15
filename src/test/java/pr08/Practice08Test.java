package pr08;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class Practice08Test {
  @TempDir Path tempDir;

  @Test
  void loaderReadsItemsAndSkipsMalformedRows() throws IOException {
    Path path = tempDir.resolve("items.txt");
    Files.writeString(
        path,
        "Железный меч;Обычный;7;25\n"
            + "Некорректная строка\n"
            + "Стальной меч;Обычный;8;45\n");

    List<Item> items = ItemLoader.load(path);

    assertEquals(2, items.size());
    assertEquals("Железный меч", items.get(0).getName());
    assertEquals(7, items.get(0).getPower());
    assertEquals("Стальной меч", items.get(1).getName());
  }

  @Test
  void groupsItemsByRarity() {
    Item iron = new Item("Железный меч", "Обычный", 7, 25);
    Item steel = new Item("Стальной меч", "Обычный", 8, 45);
    Item glass = new Item("Стеклянный меч", "Редкий", 12, 410);

    Map<String, List<Item>> groups = ItemUtils.groupByRarity(List.of(iron, steel, glass));

    assertEquals(2, groups.size());
    assertEquals(List.of(iron, steel), groups.get("Обычный"));
    assertEquals(List.of(glass), groups.get("Редкий"));
  }

  @Test
  void uniqueNamesIgnoreDuplicates() {
    List<Item> items =
        List.of(
            new Item("Меч", "Обычный", 7, 25),
            new Item("Топор", "Редкий", 12, 100),
            new Item("Меч", "Редкий", 15, 200));

    assertEquals(Set.of("Меч", "Топор"), ItemUtils.getUniqueNames(items));
  }

  @Test
  void topThreeAreDescending() {
    Item iron = new Item("Железный меч", "Обычный", 7, 25);
    Item nightingale = new Item("Соловьиный клинок", "Легендарный", 18, 1500);
    Item razor = new Item("Бритва Мерунеса", "Легендарный", 15, 1800);
    Item dawnbreaker = new Item("Сияние Рассвета", "Легендарный", 20, 2000);
    List<Item> items = List.of(iron, nightingale, razor, dawnbreaker);

    assertEquals(List.of(dawnbreaker, nightingale, razor), ItemUtils.getTop3Power(items));
  }

  @Test
  void filterAndSum() {
    Item iron = new Item("Железный меч", "Обычный", 7, 25);
    Item glass = new Item("Стеклянный меч", "Редкий", 12, 410);
    Item ebony = new Item("Эбонитовый меч", "Эпический", 13, 720);
    List<Item> items = List.of(iron, glass, ebony);
    Predicate<Item> condition = item -> item.getPower() > 12;
    Calculation<Item> power = item -> item.getPower();

    List<Item> filtered = ItemUtils.filter(items, condition);
    List<Item> empty = ItemUtils.filter(items, item -> item.getPower() > 100);

    assertEquals(List.of(ebony), filtered);
    assertTrue(empty.isEmpty());
    assertEquals(32.0, ItemUtils.sum(items, power), 0.000001);
    assertEquals(13.0, ItemUtils.sum(filtered, power), 0.000001);
    assertEquals(0.0, ItemUtils.sum(empty, power), 0.000001);
  }

  @Test
  void reportAppliesFormatterAndConsumer() {
    List<Item> items =
        List.of(
            new Item("Железный меч", "Обычный", 7, 25),
            new Item("Стальной меч", "Обычный", 8, 45));
    Function<Item, String> formatter = item -> item.getName() + " | Сила: " + item.getPower();
    List<String> lines = new ArrayList<>();
    Consumer<String> printer = lines::add;

    ItemUtils.printReport(items, formatter, printer);

    assertEquals(List.of("Железный меч | Сила: 7", "Стальной меч | Сила: 8"), lines);
  }
}
