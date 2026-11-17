package pr05;

public interface Reportable {

  String report(double amount);

  default void printReport(double amount) {
    System.out.println(report(amount));
  }
}
