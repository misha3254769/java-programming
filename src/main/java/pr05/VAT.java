package pr05;

public class VAT extends TaxRule implements Applicable, Reportable {

  public VAT() {
    super("НДС");
  }

  @Override
  public double tax(double amount) {
    if (!Double.isFinite(amount) || amount < 0) {
      throw new IllegalArgumentException("Сумма должна быть неотрицательным числом.");
    }
    return amount * 0.20;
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
