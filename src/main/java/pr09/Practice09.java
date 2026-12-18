package pr09;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Practice09 {

  private Practice09() {}

  public static void main(String[] args) {
    Path directory = Path.of("data/v17");
    Path source = directory.resolve("sms.log");
    Path copy = directory.resolve("sms-copy.log");
    Path output = directory.resolve("output.txt");

    try {
      System.out.println("=== Копирование файла ===");
      FileUtils.copy(source, copy);
      System.out.println("Файл скопирован: " + copy);

      System.out.println("\n=== Статистика файла ===");
      FileStatistics statistics = FileUtils.calculateStatistics(source);
      System.out.println(statistics);

      System.out.println("\n=== Фильтрация строк ===");
      FileUtils.filterLines(source, output);
      System.out.println("Фильтрация успешно завершена: " + output);

      System.out.println("\n=== Найденные .log файлы ===");
      List<Path> logFiles = FileUtils.findLogFiles(directory);

      for (Path path : logFiles) {
        System.out.println(path.getFileName());
      }

    } catch (IOException e) {
      System.out.println("Ошибка: " + e.getMessage());
    }
  }
}
