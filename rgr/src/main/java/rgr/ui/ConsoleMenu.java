package rgr.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;
import rgr.model.Recipe;
import rgr.service.RecipeService;

public final class ConsoleMenu {
  private final RecipeService service;
  private final Scanner scanner;

  public ConsoleMenu(RecipeService service, Scanner scanner) {
    this.service = service;
    this.scanner = scanner;
  }

  private String read(String prompt) {
    System.out.print(prompt + " ");
    String input = scanner.nextLine().strip();
    if (input.isEmpty()) {
      throw new IllegalArgumentException("Пустой ввод.");
    }
    return input;
  }

  private int positive(String prompt) {
    int value = Integer.parseInt(read(prompt));
    if (value <= 0) {
      throw new IllegalArgumentException("Введите число больше нуля.");
    }
    return value;
  }

  private void print(List<Recipe> recipes, Set<String> available) {
    if (recipes.isEmpty()) {
      System.out.println("Подходящих рецептов нет.");
    }
    for (Recipe recipe : recipes) {
      System.out.println(recipe);
      if (!available.isEmpty()) {
        List<String> missing = new ArrayList<>(recipe.getIngredients());
        missing.removeAll(available);
        System.out.println(
            "  Совпало: "
                + RecipeService.matches(recipe, available)
                + " из "
                + recipe.getIngredients().size());
        System.out.println(
            missing.isEmpty()
                ? "  Все продукты есть."
                : "  Не хватает: " + String.join(", ", missing));
      }
    }
  }

  public void run() {
    while (true) {
      System.out.println("\n=== Каталог рецептов ===");
      System.out.println("1. Все рецепты\n2. Поиск по ингредиентам\n3. По времени");
      System.out.println("4. Самые быстрые в категории\n5. Категории\n0. Выход");
      try {
        switch (read("Выбор:")) {
          case "1":
            print(service.getAll(), Set.of());
            break;
          case "2":
            Set<String> available = RecipeService.ingredientsOf(read("Продукты через запятую:"));
            print(service.search(available), available);
            break;
          case "3":
            print(service.byTime(positive("Максимум минут:")), Set.of());
            break;
          case "4":
            System.out.println(String.join(", ", service.categories()));
            String category = read("Категория:");
            print(service.top(category, positive("Количество рецептов:")), Set.of());
            break;
          case "5":
            System.out.println(String.join(", ", service.categories()));
            break;
          case "0":
            return;
          default:
            System.out.println("Неизвестная команда.");
        }
      } catch (NumberFormatException e) {
        System.out.println("Ожидается целое число.");
      } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
      } catch (NoSuchElementException e) {
        return;
      }
    }
  }
}
