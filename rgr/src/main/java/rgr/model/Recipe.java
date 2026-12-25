package rgr.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class Recipe {
  private final String name;
  private final List<String> ingredients;
  private final int time;
  private final String category;

  public Recipe(String name, List<String> ingredients, int time, String category) {
    if (name == null || name.isBlank() || category == null || category.isBlank()) {
      throw new IllegalArgumentException("Нужно название блюда и категория");
    }
    if (time <= 0) {
      throw new IllegalArgumentException("Время должно быть положительным");
    }
    if (ingredients == null || ingredients.isEmpty()) {
      throw new IllegalArgumentException("Нет ингредиентов");
    }
    List<String> cleaned = new ArrayList<>();
    for (String ingredient : ingredients) {
      if (ingredient == null || ingredient.isBlank()) {
        throw new IllegalArgumentException("Пустой ингредиент");
      }
      String value = ingredient.strip().toLowerCase(Locale.ROOT);
      if (!cleaned.contains(value)) {
        cleaned.add(value);
      }
    }
    this.name = name.strip();
    this.ingredients = List.copyOf(cleaned);
    this.time = time;
    this.category = category.strip();
  }

  public String getName() {
    return name;
  }

  public List<String> getIngredients() {
    return ingredients;
  }

  public int getTime() {
    return time;
  }

  public String getCategory() {
    return category;
  }

  @Override
  public String toString() {
    return name
        + " | "
        + category
        + " | "
        + time
        + " мин.\n  Состав: "
        + String.join(", ", ingredients);
  }
}
