package pr05;

import java.util.Locale;

/** Налог на роскошь: 10% только с части сверх 100 000 */
public final class Luxury extends TaxRule implements Applicable, Reportable {

  private static final double THRESHOLD = 100_000.0;
  private static final double RATE = 0.10;

  public Luxury() {
    super("Налог на роскошь");
  }

  @Override
  public double tax(double amount) {
    validateAmount(amount);
    return amount > THRESHOLD ? (amount - THRESHOLD) * RATE : 0.0;
  }

  @Override
  public double apply(double amount) {
    return tax(amount);
  }

  @Override
  public String report(double amount) {
    return String.format(Locale.ROOT, "%s: %.2f", getName(), tax(amount));
  }
}
