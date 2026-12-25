package rgr.io;

import java.util.Arrays;
import rgr.model.Recipe;

public final class RecipeParser {
  private RecipeParser() {}

  public static Recipe parse(String line, String category) {
    String[] fields = line.split(";", -1);
    if (fields.length != 3) {
      throw new IllegalArgumentException("Ожидаются три поля через ;");
    }
    try {
      int minutes = Integer.parseInt(fields[1].strip());
      return new Recipe(fields[0], Arrays.asList(fields[2].split(",", -1)), minutes, category);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Время должно быть целым числом", e);
    }
  }
}
