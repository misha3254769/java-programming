package rgr;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;
import rgr.io.RecipeLoader;
import rgr.model.Recipe;
import rgr.service.RecipeService;
import rgr.ui.ConsoleMenu;


public final class Main {
  private static final Logger LOG = Logger.getLogger(Main.class.getName());

  private Main() {}
  
  public static void main(String[] args) {
    LOG.info("Запуск каталога");
    try (Scanner scanner = new Scanner(System.in)) {
      Path directory = Path.of(args.length == 0 ? "src/main/resources/rgr" : args[0]);
      List<Recipe> recipes = RecipeLoader.load(directory);
      if (recipes.isEmpty()) {
        LOG.warning("Нет рецептов. Проверьте каталог " + directory);
        return;
      }
      System.out.println("Загружено рецептов: " + recipes.size());
      new ConsoleMenu(new RecipeService(recipes), scanner).run();
    } catch (IOException | IllegalArgumentException e) {
      LOG.severe("Не удалось открыть каталог: " + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      LOG.severe("Загрузка прервана");
    } finally {
      LOG.info("Работа завершена");
    }
  }
}
