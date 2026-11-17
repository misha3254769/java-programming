package pr05;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
  }

  @Test
  void invalidAmounts() {
    assertThrows(IllegalArgumentException.class, () -> new VAT().tax(-1));
    assertThrows(IllegalArgumentException.class, () -> new Income().tax(Double.NaN));
  }

  @Test
  void repeatedSumIsCorrect() {
    TaxRule[] rules = {new VAT(), new Income(), new Luxury()};
    Applicable[] applicable = {new VAT(), new Income(), new Luxury()};
    TaxService service = new TaxService(rules, 150_000);

    assertEquals(57_000.0, service.sumTaxes(applicable, 150_000), 0.001);
    assertEquals(57_000.0, service.sumTaxes(applicable, 150_000), 0.001);
  }

  @Test
  void calculationLambdaWorks() {
    TaxRule[] rules = {new VAT(), new Income(), new Luxury()};
    TaxService service = new TaxService(rules, 150_000);
    Calculation calculation = rule -> rule.tax(150_000);
    Calculation fixed = rule -> 100;

    assertEquals(57_000.0, service.sumWithCalculation(rules, calculation), 0.001);
    assertEquals(300.0, service.sumWithCalculation(rules, fixed), 0.001);
  }

  @Test
  void selectionWithTwoThresholds() {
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
}
