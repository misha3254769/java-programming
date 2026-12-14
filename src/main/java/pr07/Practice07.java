package pr07;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Practice07 {
  public static void main(String[] args) {
    System.out.println("=== 1. Очередь упражнений ===");
    Queue<String> exercises = new Queue<>();
    exercises.enqueue("Planche");
    exercises.enqueue("Front Lever");
    exercises.enqueue("Handstand");

    System.out.println("Размер: " + exercises.size());
    System.out.println("Первый элемент: " + exercises.peek());
    System.out.println("Извлечённый элемент: " + exercises.dequeue());
    System.out.println("Следующий элемент: " + exercises.peek());
    System.out.println("Размер после извлечения: " + exercises.size());

    System.out.println("\n=== 2. Очередь чисел ===");
    Queue<Integer> repetitions = new Queue<>();
    repetitions.enqueue(10);
    repetitions.enqueue(15);
    System.out.println("Первый элемент: " + repetitions.dequeue());
    System.out.println("Второй элемент: " + repetitions.dequeue());
    System.out.println("Очередь пуста: " + repetitions.isEmpty());

    try {
      repetitions.dequeue();
    } catch (NoSuchElementException e) {
      System.out.println("Ошибка: извлечение из пустой очереди.");
    }

    System.out.println("\n=== 3. Wildcard и PECS ===");
    Queue<Number> numbers = new Queue<>();
    List<Integer> integers = List.of(10, 20, 30);
    List<Double> doubles = List.of(1.5, 2.5);
    numbers.enqueueAll(integers);
    numbers.enqueueAll(doubles);
    System.out.println("Размер Queue<Number>: " + numbers.size());

    List<Object> destination = new ArrayList<>();
    numbers.drainTo(destination);
    System.out.println("List<Object>: " + destination);
    System.out.println("Очередь пуста: " + numbers.isEmpty());

    System.out.println("\n=== 4. Обобщённый класс Pair ===");
    Pair<String, Integer> exercise = Pair.of("Pull-ups", 15);
    System.out.println(exercise.getFirst() + ": " + exercise.getSecond() + " повторений");
    Pair<String, Double> hold = new Pair<>("Planche", 5.5);
    System.out.println(hold.getFirst() + ": " + hold.getSecond() + " секунд");

    System.out.println("\n=== 5. Циклический сдвиг ===");
    List<String> program = List.of("Planche", "Front Lever", "Handstand", "Pull-ups", "Dips");
    System.out.println("Исходный список: " + program);
    System.out.println("Сдвиг вправо на 2: " + ListUtils.rotate(program, 2));
    System.out.println("Сдвиг влево на 1: " + ListUtils.rotate(program, -1));
    System.out.println("Исходный список не изменился: " + program);

    List<Integer> values = List.of(10, 20, 30, 40, 50);
    System.out.println("Числа: " + values);
    System.out.println("Сдвиг на 7: " + ListUtils.rotate(values, 7));
  }
}
