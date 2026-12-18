package pr09;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class Practice09Test {

  @TempDir Path tempDir;

  @Test
  void testCopy() throws IOException {
    Path source = tempDir.resolve("source.txt");
    Path destination = tempDir.resolve("copy.txt");

    Files.writeString(source, "Hello world");

    FileUtils.copy(source, destination);

    assertEquals("Hello world", Files.readString(destination));
  }

  @Test
  void testCopyMissingFile() {
    Path source = tempDir.resolve("missing.txt");
    Path destination = tempDir.resolve("copy.txt");

    assertThrows(IOException.class, () -> FileUtils.copy(source, destination));
  }

  @Test
  void testCalculateStatistics() throws IOException {
    Path file = tempDir.resolve("text.txt");

    Files.write(file, List.of("Hello world", "Java"));

    FileStatistics statistics = FileUtils.calculateStatistics(file);

    assertEquals(2, statistics.getLines());
    assertEquals(3, statistics.getWords());
    assertEquals(15, statistics.getCharacters());
  }

  @Test
  void testFilterLines() throws IOException {
    Path source = tempDir.resolve("sms.log");
    Path output = tempDir.resolve("output.txt");

    Files.write(
        source, List.of("Urgent message", "Hello world", "URGENT call", "Call me urgently"));

    FileUtils.filterLines(source, output);

    assertEquals(List.of("Urgent message", "URGENT call"), Files.readAllLines(output));
  }

  @Test
  void testFindLogFiles() throws IOException {
    Path first = Files.createFile(tempDir.resolve("sms.log"));
    Path second = Files.createFile(tempDir.resolve("errors.log"));

    Files.createFile(tempDir.resolve("output.txt"));
    Files.createDirectory(tempDir.resolve("backup.log"));

    List<Path> result = FileUtils.findLogFiles(tempDir);

    assertEquals(2, result.size());
    assertTrue(result.contains(first));
    assertTrue(result.contains(second));
  }
}
