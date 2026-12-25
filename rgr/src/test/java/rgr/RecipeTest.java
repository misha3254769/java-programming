package rgr;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import rgr.io.RecipeLoader;
import rgr.io.RecipeParser;
import rgr.model.Recipe;
import rgr.service.RecipeService;

class RecipeTest {
  private final Recipe omelet = RecipeParser.parse("Омлет;15;яйца,сыр", "Завтраки");
  private final Recipe toast = RecipeParser.parse("Тост;5;хлеб,сыр", "Завтраки");
  private final Recipe salad = RecipeParser.parse("Салат;10;огурцы,лук", "Салаты");
  private final RecipeService service = new RecipeService(List.of(omelet, toast, salad));

  @Test
  void parseAndNormalize() {
    Recipe r = RecipeParser.parse(" Тост ;5; Сыр,сыр, хлеб", "Завтраки");
    assertEquals("Тост", r.getName());
    assertEquals(List.of("сыр", "хлеб"), r.getIngredients());
    assertEquals(5, r.getTime());
  }

  @Test
  void rejectBadLines() {
    for (String s :
        List.of(
            "Тост", "Тост;пять;сыр", "Тост;0;сыр", ";5;сыр", "Тост;5;яйца,", "Тост;5;сыр;лишнее")) {
      assertThrows(IllegalArgumentException.class, () -> RecipeParser.parse(s, "Завтраки"));
    }
  }

  @Test
  void searchByIntersection() {
    Set<String> input = RecipeService.ingredientsOf(" ЯЙЦА, сыр,сыр");
    assertEquals(List.of(omelet, toast), service.search(input));
    assertEquals(2, RecipeService.matches(omelet, input));
    assertEquals(2, input.size());
  }

  @Test
  void noMatches() {
    assertTrue(service.search(Set.of("рис")).isEmpty());
  }

  @Test
  void inclusiveTime() {
    assertEquals(List.of(toast, salad), service.byTime(10));
  }

  @Test
  void fastestInCategory() {
    assertEquals(List.of(toast), service.top("завтраки", 1));
    assertEquals(List.of(toast, omelet), service.top("Завтраки", 8));
    assertThrows(IllegalArgumentException.class, () -> service.top("Салаты", 0));
  }

  @Test
  void breakTiesByName() {
    Recipe a = RecipeParser.parse("А;5;хлеб", "Завтраки");
    assertEquals(List.of(a, toast), new RecipeService(List.of(toast, a)).top("Завтраки", 2));
  }

  @Test
  void mergeFiles(@TempDir Path dir) throws Exception {
    Files.write(dir.resolve("Супы.txt"), List.of("Суп;20;рис", "ошибка", "Борщ;60;свёкла"));
    Files.writeString(dir.resolve("Салаты.txt"), "Салат;10;морковь");
    Files.writeString(dir.resolve("notes.log"), "Сок;1;яблоко");
    List<Recipe> loaded = RecipeLoader.load(dir);
    assertEquals(3, loaded.size());
    assertEquals(List.of("Салаты", "Супы"), new RecipeService(loaded).categories());
  }

  @Test
  void unreadableTextDoesNotLoseOtherCategories(@TempDir Path dir) throws Exception {
    Files.write(dir.resolve("Ошибка.txt"), new byte[] {(byte) 0xff});
    Files.writeString(dir.resolve("Супы.txt"), "Суп;20;рис");
    assertEquals("Суп", RecipeLoader.load(dir).getFirst().getName());
  }

  @Test
  void emptyDirectory(@TempDir Path dir) throws Exception {
    assertTrue(RecipeLoader.load(dir).isEmpty());
  }
}
