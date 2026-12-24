package pr11;

import java.util.concurrent.ExecutionException;

public final class Practice11 {
  private Practice11() {}

  public static void main(String[] args) {
    try {
      System.out.println("1. Печать из трёх потоков");
      FitnessPrinter.printMessages();

      System.out.println("2. Посещения фитнес-клуба");
      System.out.println("Эталон: " + CheckinCounter.EXPECTED);
      System.out.println("Без защиты: " + CheckinCounter.countUnsafe());
      System.out.println("synchronized: " + CheckinCounter.countSynchronized());
      System.out.println("AtomicInteger: " + CheckinCounter.countAtomic());

      System.out.println("3. Простые числа от 1 до " + PrimeCounter.LIMIT);
      int reference = PrimeCounter.countPrimes(1, PrimeCounter.LIMIT);
      int parallel = PrimeCounter.countParallel();
      System.out.println("Пул завершил работу.");
      System.out.println("Один поток: " + reference);
      System.out.println("Пул из 4 потоков: " + parallel);
      System.out.println("Результаты совпадают: " + (reference == parallel));
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println("Ожидание прервано.");
    } catch (ExecutionException e) {
      System.err.println("Ошибка вычисления: " + e.getCause());
    }
  }
}
