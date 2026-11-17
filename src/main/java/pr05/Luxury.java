package pr05;

public class Luxury extends TaxRule implements Applicable, Reportable {

  public Luxury() {
    super("Налог на роскошь");
  }

  @Override
  public double tax(double amount) {
    if (!Double.isFinite(amount) || amount < 0) {
      throw new IllegalArgumentException("Сумма должна быть неотрицательным числом.");
    }
    if (amount > 100_000) {
      return (amount - 100_000) * 0.10;
    }
    return 0;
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
