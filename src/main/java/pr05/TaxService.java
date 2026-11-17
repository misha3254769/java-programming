package pr05;

public class TaxService {

  private final TaxRule[] rules;
  private final double amount;

  public TaxService(TaxRule[] rules, double amount) {
    if (rules == null || !Double.isFinite(amount) || amount < 0) {
      throw new IllegalArgumentException("Некорректные данные для расчёта.");
    }
    for (TaxRule rule : rules) {
      if (rule == null) {
        throw new IllegalArgumentException("Массив содержит пустое налоговое правило.");
      }
    }
    this.rules = rules;
    this.amount = amount;
  }

  public double sumTaxes(Applicable[] rules, double amount) {
    if (rules == null || !Double.isFinite(amount) || amount < 0) {
      throw new IllegalArgumentException("Некорректные данные для расчёта.");
    }
    double sum = 0;
    for (Applicable rule : rules) {
      if (rule == null) {
        throw new IllegalArgumentException("Массив содержит пустое налоговое правило.");
      }
      sum += rule.apply(amount);
    }
    return sum;
  }

  public void printReports(Reportable[] rules, double amount) {
    if (rules == null || !Double.isFinite(amount) || amount < 0) {
      throw new IllegalArgumentException("Некорректные данные для отчёта.");
    }
    for (Reportable rule : rules) {
      if (rule == null) {
        throw new IllegalArgumentException("Массив содержит пустое налоговое правило.");
      }
      rule.printReport(amount);
    }
  }

  public double sumWithCalculation(TaxRule[] rules, Calculation calculation) {
    if (rules == null || calculation == null) {
      throw new IllegalArgumentException("Массив и алгоритм должны быть заданы.");
    }
    double sum = 0;
    for (TaxRule rule : rules) {
      if (rule == null) {
        throw new IllegalArgumentException("Массив содержит пустое налоговое правило.");
      }
      sum += calculation.calculate(rule);
    }
    return sum;
  }

  public void printSelected(TaxRule[] rules, Selection selection, double amount) {
    if (rules == null || selection == null || !Double.isFinite(amount) || amount < 0) {
      throw new IllegalArgumentException("Некорректные данные для отбора.");
    }
    boolean found = false;
    for (TaxRule rule : rules) {
      if (rule == null) {
        throw new IllegalArgumentException("Массив содержит пустое налоговое правило.");
      }
      if (selection.test(rule)) {
        found = true;
        System.out.println(rule.getName() + ": " + rule.tax(amount));
      }
    }
    if (!found) {
      System.out.println("Налоги, удовлетворяющие условию, не найдены.");
    }
  }

  public void printReport() {
    System.out.println("Отчёт для суммы " + amount + ":");
    double sum = 0;
    for (TaxRule rule : rules) {
      if (rule instanceof Reportable reportable) {
        reportable.printReport(amount);
      }
      sum += rule.tax(amount);
    }
    System.out.println("Итого: " + sum);
  }
}
