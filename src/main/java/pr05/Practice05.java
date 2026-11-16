package pr05;

import java.util.Locale;

/** Практическая работа №5, вариант 17. */
public final class Practice05 {

  private Practice05() {}

  public static void main(String[] args) {
    // Для примеров запусков можно менять 150_000 на 100_000 или 500_000.
    final double amount = 150_000.0;
    final double threshold1 = 20_000.0;
    final double threshold2 = 40_000.0;

    TaxRule[] rules = {new VAT(), new Income(), new Luxury()};
    TaxService service = new TaxService(rules, amount);

    System.out.printf(Locale.ROOT, "Сумма для расчёта: %.2f%n", amount);
    System.out.printf(Locale.ROOT, "Через Applicable: %.2f%n", service.totalAppliedTax());

    // Calculation: анонимный класс и лямбда выполняют одинаковый алгоритм.
    Calculation anonymousCalculation =
        new Calculation() {
          @Override
          public double calculate(TaxRule rule) {
            return rule.tax(amount);
          }
        };
    Calculation lambdaCalculation = rule -> rule.tax(amount);

    double anonymousSum = service.sumWithCalculation(rules, anonymousCalculation);
    double lambdaSum = service.sumWithCalculation(rules, lambdaCalculation);

    System.out.printf(Locale.ROOT, "Анонимный класс: %.2f%n", anonymousSum);
    System.out.printf(Locale.ROOT, "Лямбда: %.2f%n", lambdaSum);
    System.out.println("Суммы совпадают: " + (Double.compare(anonymousSum, lambdaSum) == 0));

    // Захват локальных переменных (final / effectively final).
    Selection selection1 = rule -> rule.tax(amount) > threshold1;
    Selection selection2 = rule -> rule.tax(amount) > threshold2;

    System.out.printf(Locale.ROOT, "%n=== ПОРОГ %.2f ===%n", threshold1);
    service.printSelected(selection1);

    System.out.printf(Locale.ROOT, "%n=== ПОРОГ %.2f ===%n", threshold2);
    service.printSelected(selection2);

    // Ссылка на метод, совместимый с Runnable.run(): void, без аргументов.
    System.out.println();
    Runnable report = service::printReport;
    report.run();
  }
}
