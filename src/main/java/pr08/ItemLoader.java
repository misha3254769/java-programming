package pr08;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ItemLoader {

  public static List<Item> load(Path path) throws IOException {

    List<String> lines = Files.readAllLines(path);

    List<Item> items = new ArrayList<>();

    for (String line : lines) {

      String[] parts = line.split(";", -1);

      if (parts.length != 4) {
        System.out.println("Некорректная строка: " + line);
        continue;
      }

      if (parts[0].isBlank() || parts[1].isBlank()) {
        System.out.println("Отсутствует название или редкость: " + line);
        continue;
      }

      try {
        Item item =
            new Item(
                parts[0].strip(),
                parts[1].strip(),
                Integer.parseInt(parts[2].strip()),
                Integer.parseInt(parts[3].strip()));

        items.add(item);
      } catch (NumberFormatException e) {
        System.out.println("Некорректное число в строке: " + line);
      }
    }

    return items;
  }
}
