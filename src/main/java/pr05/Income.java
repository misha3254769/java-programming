package pr05;

public class Income extends TaxRule implements Applicable, Reportable {

  public Income() {
    super("Подоходный налог");
  }

  @Override
  public double tax(double amount) {
    if (!Double.isFinite(amount) || amount < 0) {
      throw new IllegalArgumentException("Сумма должна быть неотрицательным числом.");
    }
    if (amount <= 100_000) {
      return amount * 0.13;
    }
    return 100_000 * 0.13 + (amount - 100_000) * 0.18;
  }

  @Override
  public double apply(double amount) {
    return tax(amount);
  }

  @Override
  public String report(double amount) {
    return getName() + ": " + tax(amount);
  }
}
