package pr05;

/** Роль: налоговое правило можно применить к заданной сумме */
public interface Applicable {

  double apply(double amount);

  /** Дополнительное поведение по умолчанию. */
  default boolean isTaxDue(double amount) {
    return apply(amount) > 0;
  }
}
