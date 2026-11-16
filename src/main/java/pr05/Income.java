package pr05;

import java.util.Locale;

/** Прогрессивный налог: 13% до 100 000, 18% сверх */
public final class Income extends TaxRule implements Applicable, Reportable {

  private static final double LIMIT = 100_000.0;
  private static final double BASE_RATE = 0.13;
  private static final double HIGH_RATE = 0.18;

  public Income() {
    super("Подоходный налог");
  }

  @Override
  public double tax(double amount) {
    validateAmount(amount);
    if (amount <= LIMIT) {
      return amount * BASE_RATE;
    }
    return LIMIT * BASE_RATE + (amount - LIMIT) * HIGH_RATE;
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
