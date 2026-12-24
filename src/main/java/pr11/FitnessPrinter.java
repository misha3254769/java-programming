package pr11;

public final class FitnessPrinter {
  private FitnessPrinter() {}

  public static void printMessages() throws InterruptedException {
    Thread[] threads = new Thread[3];

    Runnable task =
        () -> {
          for (int i = 1; i <= 12; i++) {
            System.out.println("fitness#" + Thread.currentThread().getName() + "#" + i);
          }
        };

    for (int i = 0; i < threads.length; i++) {
      threads[i] = new Thread(task, "printer-" + i);
      threads[i].start();
    }

    for (Thread thread : threads) {
      thread.join();
    }
  }
}
