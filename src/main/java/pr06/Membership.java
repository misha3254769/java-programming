package pr06;

public class Membership {

  private final int months;

  public Membership(int months) throws InvalidPlanException {
    if (months < 1 || months > 24) {
      throw new InvalidPlanException("Недопустимый срок.");
    }

    this.months = months;
  }

  public int getMonths() {
    return months;
  }
}
