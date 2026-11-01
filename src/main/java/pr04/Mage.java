package pr04;

public class Mage extends Character {

  private final int mana;

  public Mage(String name, int level, int health, int mana) {
    super(name, level, health);
    if (mana < 0) {
      throw new IllegalArgumentException("Мана не может быть отрицательной.");
    }
    this.mana = mana;
  }

  public int getMana() {
    return mana;
  }

  @Override
  public void act() {
    System.out.println(getName() + " применяет заклинание (мана: " + mana + ").");
  }
}
