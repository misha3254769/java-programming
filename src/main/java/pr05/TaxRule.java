package pr05;

/** Базовый класс налогового правила */
public abstract class TaxRule {

  private final String name;

  protected TaxRule(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Название налога не может быть пустым.");
    }
    this.name = name;
  }

  public String getName() {
    return name;
  }

  /** Рассчитывает налог для заданной суммы. */
  public abstract double tax(double amount);

  protected static void validateAmount(double amount) {
    if (!Double.isFinite(amount) || amount < 0) {
      throw new IllegalArgumentException("Сумма должна быть конечным неотрицательным числом.");
    }
  }
}
