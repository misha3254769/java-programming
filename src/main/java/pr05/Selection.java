package pr05;

/** Условие отбора налоговых правил */
@FunctionalInterface
public interface Selection {

  boolean test(TaxRule rule);
}
