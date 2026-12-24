package pr11;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public final class PrimeCounter {
  public static final int LIMIT = 55_000;
  private static final int SEGMENTS = 5;
  private static final int POOL_SIZE = 4;

  private PrimeCounter() {}

  public static boolean isPrime(int number) {
    if (number < 2) {
      return false;
    }
    for (int divisor = 2; (long) divisor * divisor <= number; divisor++) {
      if (number % divisor == 0) {
        return false;
      }
    }
    return true;
  }

  public static int countPrimes(int start, int end) {
    int count = 0;
    for (int number = start; number <= end; number++) {
      if (isPrime(number)) {
        count++;
      }
    }
    return count;
  }

  public static int countParallel() throws InterruptedException, ExecutionException {
    int total = 0;
    int size = LIMIT / SEGMENTS;
    List<Future<Integer>> results = new ArrayList<>();

    try (ExecutorService pool = Executors.newFixedThreadPool(POOL_SIZE)) {
      for (int i = 0; i < SEGMENTS; i++) {
        int start = i * size + 1;
        int end = (i == SEGMENTS - 1) ? LIMIT : (i + 1) * size;
        Callable<Integer> task = () -> countPrimes(start, end);
        results.add(pool.submit(task));
      }

      for (Future<Integer> future : results) {
        total += future.get();
      }
    }
    return total;
  }
}
