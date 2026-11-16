package pr05;

/** Роль: налоговое правило может подготовить отчёт */
public interface Reportable {

  String report(double amount);

  /** Печать отчёта по умолчанию, общая для всех реализаций. */
  default void printReport(double amount) {
    System.out.println(report(amount));
  }
}
