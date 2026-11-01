package pr04;

public class Warrior extends Character {

  private final int armor;

  public Warrior(String name, int level, int health, int armor) {
    super(name, level, health);
    if (armor < 0) {
      throw new IllegalArgumentException("Броня не может быть отрицательной.");
    }
    this.armor = armor;
  }

  @Override
  public void act() {
    System.out.println(name + " атакует мечом и защищается бронёй (" + armor + ").");
  }
}
