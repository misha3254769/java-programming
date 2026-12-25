package rgr.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.logging.Logger;
import java.util.stream.Stream;
import rgr.model.Recipe;

public final class RecipeLoader {
  private static final Logger LOG = Logger.getLogger(RecipeLoader.class.getName());

  private RecipeLoader() {}

  private static List<Recipe> readFile(Path file) throws IOException {
    String name = file.getFileName().toString();
    String category = name.substring(0, name.length() - 4);
    List<Recipe> recipes = new ArrayList<>();
    int number = 0;
    for (String line : Files.readAllLines(file)) {
      number++;
      if (line.isBlank()) {
        continue;
      }
      try {
        recipes.add(RecipeParser.parse(line, category));
      } catch (IllegalArgumentException e) {
        LOG.warning(name + ", строка " + number + ": " + e.getMessage());
      }
    }
    LOG.info(Thread.currentThread().getName() + " | " + name + " | рецептов: " + recipes.size());
    return recipes;
  }

  public static List<Recipe> load(Path directory) throws IOException, InterruptedException {
    List<Path> files;
    try (Stream<Path> paths = Files.list(directory)) {
      files =
          paths
              .filter(Files::isRegularFile)
              .filter(path -> path.toString().endsWith(".txt"))
              .sorted()
              .toList();
    }
    List<Callable<List<Recipe>>> tasks = new ArrayList<>();
    for (Path file : files) {
      tasks.add(() -> readFile(file));
    }
    List<Recipe> catalog = new ArrayList<>();
    try (ExecutorService pool = Executors.newFixedThreadPool(4)) {
      List<Future<List<Recipe>>> results = pool.invokeAll(tasks);
      for (int i = 0; i < results.size(); i++) {
        try {
          catalog.addAll(results.get(i).get());
        } catch (ExecutionException e) {
          LOG.severe("Сбой чтения " + files.get(i) + ": " + e.getCause());
        }
      }
    }
    return catalog;
  }
}
