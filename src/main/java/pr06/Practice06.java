package pr06;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Practice06 {

  public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
      boolean running = true;
      boolean debug = false;

      while (running) {
        try {
          System.out.println("=== Меню ===");
          System.out.println("sign");
          System.out.println("parseType");
          System.out.println("debug");
          System.out.println("exit");
          System.out.print("\nВведите команду: ");

          if (!scanner.hasNextLine()) {
            break;
          }
          String choice = scanner.nextLine();

          switch (choice) {
            case "sign":
              System.out.print("Введите срок: ");
              String input = scanner.nextLine();
              int months = Integer.parseInt(input);
              Membership membership1 = new Membership(months);

              writeLog("sign: " + membership1.getMonths() + " мес.");
              System.out.println("Абонемент оформлен на " + membership1.getMonths() + " мес.\n");
              break;

            case "parseType":
              System.out.println("\nДоступные типы абонементов:");
              System.out.println("1. Basic");
              System.out.println("2. Standard");
              System.out.println("3. Premium");

              System.out.print("\nВведите код типа: ");
              String type = scanner.nextLine();
              String result = parseType(type);

              writeLog("parseType: " + result);
              System.out.println("\nТип абонемента: " + result + "\n");
              break;

            case "debug":
              debug = !debug;
              System.out.println("Режим debug: " + (debug ? "включён" : "выключен") + "\n");
              break;

            case "exit":
              System.out.println("Завершение программы.\n");
              running = false;
              break;

            default:
              System.out.println("Такой команды нет.\n");
              break;
          }
        } catch (NumberFormatException e) {
          System.out.println("Ошибка: необходимо ввести целое число.\n");
          if (debug) {
            e.printStackTrace();
          }
        } catch (IllegalArgumentException e) {
          System.out.println("Ошибка: " + e.getMessage() + "\n");
          if (debug) {
            e.printStackTrace();
          }
        } catch (InvalidPlanException e) {
          System.out.println("Ошибка: " + e.getMessage() + "\n");
          if (debug) {
            e.printStackTrace();
          }
        } catch (IOException e) {
          System.out.println("Ошибка записи в log.txt: " + e.getMessage() + "\n");
          if (debug) {
            e.printStackTrace();
          }
        } catch (NoSuchElementException e) {
          System.out.println("Ввод завершён.");
          if (debug) {
            e.printStackTrace();
          }
          running = false;
        }
      }
    }
  }

  public static String parseType(String input) {
    int number;
    try {
      number = Integer.parseInt(input);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Необходимо ввести целое число.", e);
    }

    switch (number) {
      case 1:
        return "Basic";
      case 2:
        return "Standard";
      case 3:
        return "Premium";
      default:
        throw new IllegalArgumentException("Неверное значение.");
    }
  }

  private static void writeLog(String message) throws IOException {
    Files.writeString(
        Path.of("log.txt"),
        message + System.lineSeparator(),
        StandardCharsets.UTF_8,
        StandardOpenOption.CREATE,
        StandardOpenOption.APPEND);
  }
}
