package pr11;

import java.util.concurrent.atomic.AtomicInteger;

public final class CheckinCounter {
  private static final int THREADS = 8;
  private static final int ITERATIONS = 25_000;
  public static final int EXPECTED = THREADS * ITERATIONS;

  private int checkins;
  private final AtomicInteger atomicCheckins = new AtomicInteger();

  private void incrementUnsafe() {
    checkins++;
  }

  private synchronized void incrementSync() {
    checkins++;
  }

  private static void runWorkers(Runnable increment) throws InterruptedException {
    Thread[] workers = new Thread[THREADS];
    Runnable task =
        () -> {
          for (int i = 0; i < ITERATIONS; i++) {
            increment.run();
          }
        };

    for (int i = 0; i < workers.length; i++) {
      workers[i] = new Thread(task, "turnstile-" + i);
      workers[i].start();
    }

    for (Thread worker : workers) {
      worker.join();
    }
  }

  public static int countUnsafe() throws InterruptedException {
    CheckinCounter counter = new CheckinCounter();
    runWorkers(counter::incrementUnsafe);
    return counter.checkins;
  }

  public static int countSynchronized() throws InterruptedException {
    CheckinCounter counter = new CheckinCounter();
    runWorkers(counter::incrementSync);
    return counter.checkins;
  }

  public static int countAtomic() throws InterruptedException {
    CheckinCounter counter = new CheckinCounter();
    runWorkers(counter.atomicCheckins::incrementAndGet);
    return counter.atomicCheckins.get();
  }
}
