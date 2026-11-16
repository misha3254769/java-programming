package pr05;

import java.util.Locale;

/** НДС: 20% переданной суммы */
public final class VAT extends TaxRule implements Applicable, Reportable {

  private static final double RATE = 0.20;

  public VAT() {
    super("НДС");
  }

  @Override
  public double tax(double amount) {
    validateAmount(amount);
    return amount * RATE;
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
