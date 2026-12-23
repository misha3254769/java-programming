package pr10;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import pr08.Item;

class Practice10Test {

  private final Item weak = new Item("Стальной меч", "Обычный", 20, 50);
  private final Item medium = new Item("Эльфийский меч", "Редкий", 50, 235);
  private final Item strong = new Item("Даэдрический меч", "Редкий", 80, 1250);
  private final List<Item> items = List.of(weak, medium, strong);

  @TempDir Path tempDir;

  @Test
  void testGetPowerfulItemNames() {
    assertEquals(
        List.of("Даэдрический меч", "Эльфийский меч"), ItemAnalytics.getPowerfulItemNames(items));
  }

  @Test
  void testGetAveragePower() {
    assertEquals(50.0, ItemAnalytics.getAveragePower(items), 0.001);
    assertEquals(0.0, ItemAnalytics.getAveragePower(List.of()), 0.001);
  }

  @Test
  void testHasPowerfulItems() {
    assertTrue(ItemAnalytics.hasPowerfulItems(items));
    assertFalse(ItemAnalytics.hasPowerfulItems(List.of(weak)));
    assertFalse(ItemAnalytics.hasPowerfulItems(List.of()));
  }

  @Test
  void testGroupByRarity() {
    Map<String, List<Item>> groups = ItemAnalytics.groupByRarity(items);

    assertEquals(2, groups.size());
    assertEquals(List.of(weak), groups.get("Обычный"));
    assertEquals(List.of(medium, strong), groups.get("Редкий"));
  }

  @Test
  void testFindBestAndReport() {
    Item best = ItemAnalytics.findBest(items).orElseThrow();

    assertEquals(strong, best);
    assertEquals("Даэдрический меч | Сила: 80", ItemAnalytics.getBestItemReport(items));
    assertTrue(ItemAnalytics.findBest(List.of()).isEmpty());
    assertEquals("Нет данных", ItemAnalytics.getBestItemReport(List.of()));
    assertThrows(
        NoSuchElementException.class, () -> ItemAnalytics.findBest(List.of()).orElseThrow());
  }

  @Test
  void testGetCraftCompletionDate() {
    LocalDate craftDate = LocalDate.of(2026, 12, 28);

    assertEquals(LocalDate.of(2027, 1, 4), ItemAnalytics.getCraftCompletionDate(craftDate));
  }

  @Test
  void testCountNonEmptyLines() throws IOException {
    Path path = tempDir.resolve("items.txt");
    Files.write(
        path, List.of("Стальной меч;Обычный;20;50", "", "   ", "Эльфийский меч;Редкий;50;235"));

    assertEquals(2L, ItemAnalytics.countNonEmptyLines(path));
  }
}
