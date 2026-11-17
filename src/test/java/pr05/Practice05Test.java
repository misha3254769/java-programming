package pr05;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Practice05Test {

  @Test
  void taxFormulas() {
    assertEquals(30_000.0, new VAT().tax(150_000), 0.001);
    assertEquals(22_000.0, new Income().tax(150_000), 0.001);
    assertEquals(5_000.0, new Luxury().tax(150_000), 0.001);
  }

  @Test
  void taxBoundaries() {
    assertEquals(0.0, new VAT().tax(0), 0.001);
    assertEquals(13_000.0, new Income().tax(100_000), 0.001);
    assertEquals(0.0, new Luxury().tax(100_000), 0.001);
    assertEquals(85_000.0, new Income().tax(500_000), 0.001);
    assertEquals(40_000.0, new Luxury().tax(500_000), 0.001);
  }

  @Test
  void rejectsIncorrectAmounts() {
    assertThrows(IllegalArgumentException.class, () -> new VAT().tax(-1));
    assertThrows(IllegalArgumentException.class, () -> new Income().tax(Double.NaN));
    assertThrows(IllegalArgumentException.class, () -> new Luxury().tax(Double.POSITIVE_INFINITY));
  }

  @Test
  void serviceSumsTaxesIndependently() {
    TaxRule[] rules = {new VAT(), new Income(), new Luxury()};
    Applicable[] applicable = {new VAT(), new Income(), new Luxury()};
    TaxService service = new TaxService(rules, 150_000);

    assertEquals(57_000.0, service.sumTaxes(applicable, 150_000), 0.001);
    assertEquals(57_000.0, service.sumTaxes(applicable, 150_000), 0.001);
  }

  @Test
  void anonymousClassAndLambdaAgree() {
    TaxRule[] rules = {new VAT(), new Income(), new Luxury()};
    TaxService service = new TaxService(rules, 150_000);
    final double amount = 150_000;

    Calculation anonymous =
        new Calculation() {
          @Override
          public double calculate(TaxRule rule) {
            return rule.tax(amount);
          }
        };
    Calculation lambda = rule -> rule.tax(amount);

    assertEquals(57_000.0, service.sumWithCalculation(rules, anonymous), 0.001);
    assertEquals(57_000.0, service.sumWithCalculation(rules, lambda), 0.001);
  }

  @Test
  void calculationIsPassedToService() {
    TaxRule[] rules = {new VAT(), new Income(), new Luxury()};
    TaxService service = new TaxService(rules, 150_000);
    Calculation fixed = rule -> 100;

    assertEquals(300.0, service.sumWithCalculation(rules, fixed), 0.001);
  }

  @Test
  void selectionUsesDifferentThresholds() {
    TaxRule[] rules = {new VAT(), new Income(), new Luxury()};
    final double amount = 150_000;
    final double threshold1 = 20_000;
    final double threshold2 = 40_000;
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
  void defaultMethodProducesReport() {
    Reportable reportable = new VAT();
    assertTrue(reportable.report(150_000).contains("30000.0"));
    reportable.printReport(150_000);
  }

  @Test
  void runnableInvokesServiceReport() {
    TaxRule[] rules = {new VAT(), new Income(), new Luxury()};
    TaxService service = new TaxService(rules, 150_000);
    Runnable report = service::printReport;
    report.run();
  }

  @Test
  void serviceRejectsInvalidArguments() {
    assertThrows(IllegalArgumentException.class, () -> new TaxService(null, 100));
    assertThrows(IllegalArgumentException.class, () -> new TaxService(new TaxRule[0], -1));
    assertThrows(IllegalArgumentException.class, () -> new TaxService(new TaxRule[] {null}, 100));
  }
}
