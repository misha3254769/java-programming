package pr05;

public abstract class TaxRule {

  private final String name;

  public TaxRule(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Название налога не может быть пустым.");
    }
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public abstract double tax(double amount);
}
