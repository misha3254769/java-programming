package pr01;

import java.util.Scanner;

public class Practice01 {

  public static void main(String[] args) {

    System.out.println("Практическая работа №1");
    System.out.println("Вариант: 17");
    System.out.println("Титов Михаил Вячеславович");
    System.out.println("Группа: БОМ31ПРИ");

    if (args.length == 7) {

      double radius = Double.parseDouble(args[0]);
      double length = Double.parseDouble(args[1]);

      double a = Double.parseDouble(args[2]);
      double b = Double.parseDouble(args[3]);

      double x = Double.parseDouble(args[4]);
      double y = Double.parseDouble(args[5]);
      double z = Double.parseDouble(args[6]);

      System.out.println("\nЗадача 7:");
      task07(radius);

      System.out.println("\nЗадача 14:");
      task14(length);

      System.out.println("\nЗадача 47:");
      task47(a, b);

      System.out.println("\nЗадача 52:");
      task52(x, y, z);

      return;
    }

    Scanner scanner = new Scanner(System.in);

    System.out.println("\nЗадача 7:");
    System.out.print("Введите радиус R: ");
    double radius = scanner.nextDouble();
    task07(radius);

    System.out.println("\nЗадача 14:");
    System.out.print("Введите длину окружности L: ");
    double length = scanner.nextDouble();
    task14(length);

    System.out.println("\nЗадача 47:");
    System.out.print("Введите первое число: ");
    double a = scanner.nextDouble();

    System.out.print("Введите второе число: ");
    double b = scanner.nextDouble();

    task47(a, b);

    System.out.println("\nЗадача 52:");
    System.out.print("Введите первое число: ");
    double x = scanner.nextDouble();

    System.out.print("Введите второе число: ");
    double y = scanner.nextDouble();

    System.out.print("Введите третье число: ");
    double z = scanner.nextDouble();

    task52(x, y, z);

    scanner.close();
  }

  // Задача №7
  // По заданному радиусу R найти длину окружности L и площадь круга S.
  public static void task07(double radius) {

    if (radius <= 0) {
      System.out.println("Ошибка: радиус должен быть больше нуля.");
      return;
    }

    double length = calculateCircleLength(radius);
    double area = calculateCircleArea(radius);

    System.out.println("Длина окружности L = " + length);
    System.out.println("Площадь круга S = " + area);
  }

  // Задача №14
  // По длине окружности L найти радиус R и площадь круга S.
  public static void task14(double length) {

    if (length <= 0) {
      System.out.println("Ошибка: длина окружности должна быть больше нуля.");
      return;
    }

    double radius = calculateRadius(length);
    double area = calculateCircleArea(radius);

    System.out.println("Радиус R = " + radius);
    System.out.println("Площадь круга S = " + area);
  }

  // Задача №47
  // Вывести порядковый номер меньшего из двух чисел.
  public static void task47(double a, double b) {

    int position = findSmallerNumberPosition(a, b);

    if (position == 0) {
      System.out.println("Числа равны.");
    } else {
      System.out.println("Порядковый номер меньшего числа: " + position);
    }
  }

  // Задача №52
  // Найти наименьшее из трех чисел.
  public static void task52(double a, double b, double c) {

    double min = findMinimum(a, b, c);

    System.out.println("Минимальное число: " + min);
  }

  public static double calculateCircleLength(double radius) {
    return 2 * Math.PI * radius;
  }

  public static double calculateCircleArea(double radius) {
    return Math.PI * radius * radius;
  }

  public static double calculateRadius(double length) {
    return length / (2 * Math.PI);
  }

  public static int findSmallerNumberPosition(double a, double b) {

    if (a < b) {
      return 1;
    }

    if (b < a) {
      return 2;
    }

    return 0;
  }

  public static double findMinimum(double a, double b, double c) {

    double min = a;

    if (b < min) {
      min = b;
    }

    if (c < min) {
      min = c;
    }

    return min;
  }
}
