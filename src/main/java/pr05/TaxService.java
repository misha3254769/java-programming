package pr05;

import java.util.Locale;
import java.util.Objects;

/** Сервис полиморфной обработки налоговых правил */
public final class TaxService {

  private final TaxRule[] rules;
  private final Applicable[] applicableRules;
  private final Reportable[] reportableRules;
  private final double amount;

  public TaxService(TaxRule[] rules, double amount) {
    Objects.requireNonNull(rules, "Массив правил не может быть null.");
    TaxRule.validateAmount(amount);

    this.rules = rules.clone();
    this.amount = amount;
    this.applicableRules = new Applicable[rules.length];
    this.reportableRules = new Reportable[rules.length];

    for (int i = 0; i < this.rules.length; i++) {
      TaxRule rule = Objects.requireNonNull(this.rules[i], "Правило не может быть null.");
      if (!(rule instanceof Applicable applicable) || !(rule instanceof Reportable reportable)) {
        throw new IllegalArgumentException("Правило должно реализовать Applicable и Reportable.");
      }
      applicableRules[i] = applicable;
      reportableRules[i] = reportable;
    }
  }

  /** Суммирование через массив интерфейсного типа Applicable[]. */
  public double sumTaxes(Applicable[] values, double amount) {
    Objects.requireNonNull(values, "Массив налогов не может быть null.");
    TaxRule.validateAmount(amount);

    double sum = 0;
    for (Applicable applicable : values) {
      sum += Objects.requireNonNull(applicable).apply(amount);
    }
    return sum;
  }

  /** Сумма налогов, заранее подготовленных при создании сервиса. */
  public double totalAppliedTax() {
    return sumTaxes(applicableRules, amount);
  }

  /** Выполнение переданной стратегии Calculation над массивом. */
  public double sumWithCalculation(TaxRule[] values, Calculation calculation) {
    Objects.requireNonNull(values, "Массив правил не может быть null.");
    Objects.requireNonNull(calculation, "Алгоритм расчёта не может быть null.");

    double sum = 0;
    for (TaxRule rule : values) {
      sum += calculation.calculate(Objects.requireNonNull(rule));
    }
    return sum;
  }

  /** Печать отчётов через массив интерфейсного типа Reportable[]. */
  public void printReports(Reportable[] values, double amount) {
    Objects.requireNonNull(values, "Массив отчётов не может быть null.");
    TaxRule.validateAmount(amount);

    for (Reportable reportable : values) {
      Objects.requireNonNull(reportable).printReport(amount);
    }
  }

  /** Отбор по переданной стратегии Selection. */
  public void printSelected(Selection selection) {
    Objects.requireNonNull(selection, "Условие отбора не может быть null.");

    boolean found = false;
    for (TaxRule rule : rules) {
      if (selection.test(rule)) {
        System.out.printf(Locale.ROOT, "  %s: %.2f%n", rule.getName(), rule.tax(amount));
        found = true;
      }
    }
    if (!found) {
      System.out.println("  Налоги, удовлетворяющие условию, не найдены.");
    }
  }

  /** Метод без параметров для Runnable и ссылки service::printReport. */
  public void printReport() {
    System.out.printf(Locale.ROOT, "=== ОТЧЁТ ДЛЯ СУММЫ %.2f ===%n", amount);
    printReports(reportableRules, amount);
    System.out.printf(Locale.ROOT, "ИТОГО: %.2f%n", totalAppliedTax());
  }
}
