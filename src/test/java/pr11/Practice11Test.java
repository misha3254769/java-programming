package pr11;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.junit.jupiter.api.Test;

class Practice11Test {
  @Test
  void testPrinter() throws InterruptedException {
    PrintStream original = System.out;
    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    try (PrintStream output = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
      System.setOut(output);
      FitnessPrinter.printMessages();
    } finally {
      System.setOut(original);
    }

    List<String> lines = buffer.toString(StandardCharsets.UTF_8).lines().toList();
    assertEquals(36, lines.size());
    for (int i = 0; i < 3; i++) {
      for (int j = 1; j <= 12; j++) {
        assertTrue(lines.contains("fitness#printer-" + i + "#" + j));
      }
    }
  }

  @Test
  void testSynchronizedCounter() throws InterruptedException {
    assertEquals(200_000, CheckinCounter.countSynchronized());
  }

  @Test
  void testAtomicCounter() throws InterruptedException {
    assertEquals(200_000, CheckinCounter.countAtomic());
  }

  @Test
  void testIsPrime() {
    assertFalse(PrimeCounter.isPrime(1));
    assertTrue(PrimeCounter.isPrime(2));
    assertTrue(PrimeCounter.isPrime(17));
    assertFalse(PrimeCounter.isPrime(49));
  }

  @Test
  void testInclusiveRange() {
    assertEquals(4, PrimeCounter.countPrimes(2, 7));
    assertEquals(1, PrimeCounter.countPrimes(13, 13));
    assertEquals(0, PrimeCounter.countPrimes(8, 10));
  }

  @Test
  void testParallelCount() throws InterruptedException, ExecutionException {
    int reference = PrimeCounter.countPrimes(1, 55_000);
    assertEquals(5590, reference);
    assertEquals(reference, PrimeCounter.countParallel());
  }
}
