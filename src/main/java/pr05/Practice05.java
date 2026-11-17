package pr05;

public class Practice05 {

  public static void main(String[] args) {
    VAT vat = new VAT();
    Income income = new Income();
    Luxury luxury = new Luxury();

    TaxRule[] rules = {vat, income, luxury};
    Applicable[] applicableRules = {vat, income, luxury};
    Reportable[] reportableRules = {vat, income, luxury};

    final double amount = 150_000;
    final double threshold1 = 20_000;
    final double threshold2 = 40_000;

    TaxService service = new TaxService(rules, amount);

    System.out.println("Сумма налогов: " + service.sumTaxes(applicableRules, amount));
    System.out.println("Отчёты через Reportable:");
    service.printReports(reportableRules, amount);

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

    System.out.println("Анонимный класс: " + anonymousSum);
    System.out.println("Лямбда: " + lambdaSum);
    System.out.println("Суммы совпадают: " + (anonymousSum == lambdaSum));

    Selection selection1 = rule -> rule.tax(amount) > threshold1;
    Selection selection2 = rule -> rule.tax(amount) > threshold2;

    System.out.println("Порог: " + threshold1);
    service.printSelected(rules, selection1, amount);

    System.out.println("Порог: " + threshold2);
    service.printSelected(rules, selection2, amount);

    Runnable report = service::printReport;
    report.run();
  }
}
