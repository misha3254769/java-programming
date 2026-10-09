package pr02;

import java.util.Scanner;

public class Practice02 {

  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    System.out.println("Практическая работа №2");
    System.out.println("Вариант: 17");
    System.out.println("Титов Михаил Вячеславович");
    System.out.println("Группа: БОМ31ПРИ\n");

    while (true) {
      System.out.println("===== МЕНЮ =====");
      System.out.println("1. Задача 60");
      System.out.println("2. Задача 77");
      System.out.println("3. Задача 117");
      System.out.println("4. Задача 147");
      System.out.println("5. Задача 177");
      System.out.println("6. Задача 217");
      System.out.println("0. Выход");
      System.out.print("Выберите действие: ");

      int action = scanner.nextInt();

      switch (action) {
        case 1:
          task60(scanner);
          break;

        case 2:
          task77(scanner);
          break;

        case 3:
          task117(scanner);
          break;

        case 4:
          task147(scanner);
          break;

        case 5:
          task177(scanner);
          break;

        case 6:
          task217(scanner);
          break;

        case 0:
          scanner.close();
          return;

        default:
          System.out.println("Выберите существующее действие.");
          break;
      }

      System.out.println();
    }
  }

  // Задача №60
  // На числовой оси расположены три точки A, B, C.
  // Определить, какая из точек B или C расположена ближе к A,
  // и вывести эту точку и расстояние от нее до A.
  public static void task60(Scanner scanner) {

    System.out.println("\nЗадача 60:");
    System.out.print("Введите точку A: ");
    double a = scanner.nextDouble();

    System.out.print("Введите точку B: ");
    double b = scanner.nextDouble();

    System.out.print("Введите точку C: ");
    double c = scanner.nextDouble();

    double distanceAB = findDistance(a, b);
    double distanceAC = findDistance(a, c);

    if (distanceAB < distanceAC) {
      System.out.println("Ближайшая точка: B = " + b);
      System.out.println("Расстояние до A: " + distanceAB);
    } else if (distanceAC < distanceAB) {
      System.out.println("Ближайшая точка: C = " + c);
      System.out.println("Расстояние до A: " + distanceAC);
    } else {
      System.out.println("Точки B и C находятся на одинаковом расстоянии от A.");
      System.out.println("Расстояние до A: " + distanceAB);
    }
  }

  // Задача №77
  // Известны два целых числа A и B (A < B).
  // Найти сумму всех целых чисел от A до B включительно.
  public static void task77(Scanner scanner) {

    System.out.println("\nЗадача 77:");
    System.out.print("Введите первое число A: ");
    int a = scanner.nextInt();

    System.out.print("Введите второе число B: ");
    int b = scanner.nextInt();

    if (a >= b) {
      System.out.println("Должно выполняться условие A < B.");
      return;
    }

    long sum = findSum(a, b);

    System.out.println("Сумма чисел от A до B: " + sum);
  }

  // Задача №117
  // Известно целое число N (> 0).
  // Найти наименьшее целое положительное число K,
  // квадрат которого превосходит N: K^2 > N.
  // Функцию извлечения квадратного корня не использовать.
  public static void task117(Scanner scanner) {

    System.out.println("\nЗадача 117:");
    System.out.print("Введите целое положительное число N: ");
    int n = scanner.nextInt();

    if (n <= 0) {
      System.out.println("N должно быть положительным.");
      return;
    }

    int k = findK(n);

    System.out.println("Наименьшее число K, при котором K^2 > N: " + k);
  }

  // Задача №147
  // Известно целое число N и набор из N целых чисел.
  // Найти номера первого максимального и последнего минимального элемента
  // из данного набора и вывести их в указанном порядке.
  public static void task147(Scanner scanner) {

    System.out.println("\nЗадача 147:");
    System.out.print("Введите целое положительное число N: ");
    int n = scanner.nextInt();

    if (n <= 0) {
      System.out.println("N должно быть положительным.");
      return;
    }

    int[] nums = new int[n];

    for (int i = 0; i < n; i++) {
      System.out.print("Введите " + (i + 1) + " элемент массива: ");
      nums[i] = scanner.nextInt();
    }

    printArray("\nПолученный массив: ", nums);

    System.out.println(
        "Номер первого максимального элемента массива: " + findFirstMaximumPosition(nums));

    System.out.println(
        "Номер последнего минимального элемента массива: " + findLastMinimumPosition(nums));
  }

  // Задача №177
  // Пользователь вводит массив размера N.
  // Вывести его элементы в обратном порядке.
  public static void task177(Scanner scanner) {

    System.out.println("\nЗадача 177:");
    System.out.print("Введите целое положительное число N: ");
    int n = scanner.nextInt();

    if (n <= 0) {
      System.out.println("N должно быть положительным.");
      return;
    }

    int[] nums = new int[n];

    for (int i = 0; i < n; i++) {
      System.out.print("Введите " + (i + 1) + " элемент массива: ");
      nums[i] = scanner.nextInt();
    }

    printArray("\nПолученный массив: ", nums);

    int[] reversedNums = reverseArray(nums);

    printArray("Массив в обратном порядке: ", reversedNums);
  }

  // Задача №217
  // Дан целочисленный массив размера N.
  // Найти количество различных элементов в данном массиве.
  public static void task217(Scanner scanner) {

    System.out.println("\nЗадача 217:");
    System.out.print("Введите целое положительное число N: ");
    int n = scanner.nextInt();

    if (n <= 0) {
      System.out.println("N должно быть положительным.");
      return;
    }

    int[] nums = new int[n];

    for (int i = 0; i < n; i++) {
      System.out.print("Введите " + (i + 1) + " элемент массива: ");
      nums[i] = scanner.nextInt();
    }

    printArray("\nПолученный массив: ", nums);

    System.out.println("Количество различных элементов в массиве: " + countDistinctElements(nums));
  }

  public static double findDistance(double a, double other) {
    return Math.abs(a - other);
  }

  public static long findSum(int a, int b) {

    long sum = 0;

    for (int i = a; i <= b; i++) {
      sum += i;
    }

    return sum;
  }

  public static int findK(int n) {

    int k = 1;

    while ((long) k * k <= n) {
      k++;
    }

    return k;
  }

  public static int findFirstMaximumPosition(int[] nums) {

    int max = nums[0];
    int firstMaxPosition = 1;

    for (int i = 1; i < nums.length; i++) {
      if (nums[i] > max) {
        max = nums[i];
        firstMaxPosition = i + 1;
      }
    }

    return firstMaxPosition;
  }

  public static int findLastMinimumPosition(int[] nums) {

    int min = nums[0];
    int lastMinPosition = 1;

    for (int i = 1; i < nums.length; i++) {
      if (nums[i] <= min) {
        min = nums[i];
        lastMinPosition = i + 1;
      }
    }

    return lastMinPosition;
  }

  public static int[] reverseArray(int[] nums) {

    int n = nums.length;
    int[] reversedNums = new int[n];

    for (int i = 0; i < n; i++) {
      reversedNums[i] = nums[n - i - 1];
    }

    return reversedNums;
  }

  public static int countDistinctElements(int[] nums) {

    int n = nums.length;
    int count = 0;

    for (int i = 0; i < n; i++) {
      boolean alreadyExists = false;

      for (int j = 0; j < i; j++) {
        if (nums[i] == nums[j]) {
          alreadyExists = true;
          break;
        }
      }

      if (!alreadyExists) {
        count++;
      }
    }

    return count;
  }

  public static void printArray(int[] nums) {

    for (int i = 0; i < nums.length; i++) {
      if (i > 0) {
        System.out.print(" | ");
      }

      System.out.print(nums[i]);
    }

    System.out.println();
  }

  public static void printArray(String message, int[] nums) {
    System.out.print(message);
    printArray(nums);
  }
}
