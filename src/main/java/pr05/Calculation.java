package pr05;

/** Алгоритм вычисления результата по налоговому правилу */
@FunctionalInterface
public interface Calculation {

  double calculate(TaxRule rule);
}
