package pr09;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class FileUtils {
  public static void copy(Path src, Path dst) throws IOException {
    if (!Files.exists(src)) {
      throw new IOException("Исходный файл не найден: " + src);
    }

    Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
  }

  public static FileStatistics calculateStatistics(Path path) throws IOException {
    List<String> lines = Files.readAllLines(path);

    long lineCount = lines.size();
    long wordCount = 0;
    long characterCount = 0;

    for (String line : lines) {
      characterCount += line.length();

      if (!line.isBlank()) {
        String[] words = line.strip().split("\\s+");
        wordCount += words.length;
      }
    }

    return new FileStatistics(lineCount, wordCount, characterCount);
  }

  public static void filterLines(Path src, Path dst) throws IOException {
    List<String> lines = Files.readAllLines(src);
    List<String> filtred = new ArrayList<>();

    Pattern pattern = Pattern.compile("\\burgent\\b", Pattern.CASE_INSENSITIVE);

    for (String line : lines) {
      if (pattern.matcher(line).find()) filtred.add(line);
    }

    Files.write(dst, filtred);
  }

  public static List<Path> findLogFiles(Path directory) throws IOException {
    try (Stream<Path> paths = Files.list(directory)) {
      return paths
          .filter(path -> Files.isRegularFile(path))
          .filter(path -> path.getFileName().toString().endsWith(".log"))
          .toList();
    }
  }
}
