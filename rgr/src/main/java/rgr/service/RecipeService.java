package rgr.service;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import rgr.model.Recipe;

public final class RecipeService {
  private final List<Recipe> recipes;

  public RecipeService(List<Recipe> recipes) {
    this.recipes = List.copyOf(recipes);
  }

  public List<Recipe> getAll() {
    return recipes;
  }

  public List<String> categories() {
    return recipes.stream().map(Recipe::getCategory).distinct().sorted().toList();
  }

  public static Set<String> ingredientsOf(String input) {
    Set<String> result = new HashSet<>();
    for (String word : input.split(",")) {
      if (!word.isBlank()) {
        result.add(word.strip().toLowerCase(Locale.ROOT));
      }
    }
    return result;
  }

  public static int matches(Recipe recipe, Set<String> available) {
    Set<String> common = new HashSet<>(recipe.getIngredients());
    common.retainAll(available);
    return common.size();
  }

  public List<Recipe> search(Set<String> available) {
    Comparator<Recipe> byMatches =
        Comparator.comparingInt((Recipe recipe) -> matches(recipe, available)).reversed();
    return recipes.stream()
        .filter(recipe -> matches(recipe, available) > 0)
        .sorted(byMatches.thenComparingInt(Recipe::getTime).thenComparing(Recipe::getName))
        .toList();
  }

  public List<Recipe> byTime(int minutes) {
    return recipes.stream()
        .filter(recipe -> recipe.getTime() <= minutes)
        .sorted(Comparator.comparingInt(Recipe::getTime))
        .toList();
  }

  public List<Recipe> top(String category, int n) {
    if (n < 1) {
      throw new IllegalArgumentException("N должно быть положительным");
    }
    return recipes.stream()
        .filter(recipe -> recipe.getCategory().equalsIgnoreCase(category.strip()))
        .sorted(Comparator.comparingInt(Recipe::getTime).thenComparing(Recipe::getName))
        .limit(n)
        .toList();
  }
}
