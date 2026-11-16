package pr05;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/** Модульные тесты практической №5 (JUnit 5). */
class Practice05Test {

  private static final double EPS = 1e-6;

  private static TaxRule[] createRules() {
    return new TaxRule[] {new VAT(), new Income(), new Luxury()};
  }

  @Test
  void taxFormulasMatchStudiedExamples() {
    assertEquals(30_000.0, new VAT().tax(150_000.0), EPS);
    assertEquals(22_000.0, new Income().tax(150_000.0), EPS);
    assertEquals(5_000.0, new Luxury().tax(150_000.0), EPS);

    assertEquals(13_000.0, new Income().tax(100_000.0), EPS);
    assertEquals(0.0, new Luxury().tax(100_000.0), EPS);
    assertEquals(85_000.0, new Income().tax(500_000.0), EPS);
    assertEquals(40_000.0, new Luxury().tax(500_000.0), EPS);
  }

  @Test
  void invalidAmountsAreRejected() {
    assertThrows(IllegalArgumentException.class, () -> new VAT().tax(-1));
    assertThrows(IllegalArgumentException.class, () -> new Income().tax(Double.NaN));
    assertThrows(IllegalArgumentException.class, () -> new Luxury().tax(Double.POSITIVE_INFINITY));
    assertThrows(IllegalArgumentException.class, () -> new TaxService(createRules(), -1));
  }

  @Test
  void defaultInterfaceMethodsWork() {
    Applicable vat = new VAT();
    Applicable luxury = new Luxury();
    assertTrue(vat.isTaxDue(100_000.0));
    assertFalse(luxury.isTaxDue(100_000.0));

    ByteArrayOutputStream output = new ByteArrayOutputStream();
    try (PrintStream stream = new PrintStream(output, true, StandardCharsets.UTF_8)) {
      PrintStream old = System.out;
      try {
        System.setOut(stream);
        Reportable reportable = new VAT();
        reportable.printReport(150_000.0);
      } finally {
        System.setOut(old);
      }
    }
    assertTrue(output.toString(StandardCharsets.UTF_8).contains("НДС: 30000.00"));
  }

  @Test
  void serviceSumsTaxesAndDoesNotRetainTemporarySum() {
    TaxService service = new TaxService(createRules(), 150_000.0);
    Applicable[] applicable = {new VAT(), new Income(), new Luxury()};

    assertEquals(57_000.0, service.sumTaxes(applicable, 150_000.0), EPS);
    assertEquals(57_000.0, service.sumTaxes(applicable, 150_000.0), EPS);
    assertEquals(57_000.0, service.totalAppliedTax(), EPS);
  }

  @Test
  void anonymousClassAndLambdaProduceSameSum() {
    TaxRule[] rules = createRules();
    TaxService service = new TaxService(rules, 150_000.0);
    final double amount = 150_000.0;

    Calculation anonymous =
        new Calculation() {
          @Override
          public double calculate(TaxRule rule) {
            return rule.tax(amount);
          }
        };
    Calculation lambda = rule -> rule.tax(amount);

    assertEquals(57_000.0, service.sumWithCalculation(rules, anonymous), EPS);
    assertEquals(57_000.0, service.sumWithCalculation(rules, lambda), EPS);
  }

  @Test
  void sumWithCalculationActuallyCallsPassedStrategy() {
    TaxRule[] rules = createRules();
    TaxService service = new TaxService(rules, 150_000.0);

    Calculation fixedCalculation = rule -> 100.0;
    assertEquals(300.0, service.sumWithCalculation(rules, fixedCalculation), EPS);
  }

  @Test
  void selectionSupportsTwoThresholdsAndEmptyResult() {
    TaxRule[] rules = createRules();
    final double amount = 150_000.0;
    final double threshold1 = 20_000.0;
    final double threshold2 = 40_000.0;

    Selection first = rule -> rule.tax(amount) > threshold1;
    Selection second = rule -> rule.tax(amount) > threshold2;

    int firstCount = 0;
    int secondCount = 0;
    for (TaxRule rule : rules) {
      if (first.test(rule)) {
        firstCount++;
      }
      if (second.test(rule)) {
        secondCount++;
      }
    }

    assertEquals(2, firstCount);
    assertEquals(0, secondCount);
  }

  @Test
  void runnableMethodReferencePrintsReport() {
    TaxService service = new TaxService(createRules(), 150_000.0);
    Runnable report = service::printReport;

    ByteArrayOutputStream output = new ByteArrayOutputStream();
    try (PrintStream stream = new PrintStream(output, true, StandardCharsets.UTF_8)) {
      PrintStream old = System.out;
      try {
        System.setOut(stream);
        report.run();
      } finally {
        System.setOut(old);
      }
    }

    String text = output.toString(StandardCharsets.UTF_8);
    assertTrue(text.contains("НДС: 30000.00"));
    assertTrue(text.contains("Подоходный налог: 22000.00"));
    assertTrue(text.contains("Налог на роскошь: 5000.00"));
    assertTrue(text.contains("ИТОГО: 57000.00"));
  }

  @Test
  void constructorCopiesArrayAndChecksInterfaces() {
    TaxRule[] rules = createRules();
    TaxService service = new TaxService(rules, 150_000.0);
    rules[0] = new Income(); // Подмена во внешнем массиве не меняет сервис.
    assertEquals(57_000.0, service.totalAppliedTax(), EPS);

    TaxRule incompleteRule =
        new TaxRule("Не реализует роли") {
          @Override
          public double tax(double amount) {
            return 0;
          }
        };
    assertThrows(
        IllegalArgumentException.class,
        () -> new TaxService(new TaxRule[] {incompleteRule}, 100.0));
  }
}
