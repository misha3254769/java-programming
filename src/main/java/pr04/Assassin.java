package pr04;

public class Assassin extends Character {

  private final int stealth;

  public Assassin(String name, int level, int health, int stealth) {
    super(name, level, health);
    if (stealth < 0 || stealth > 100) {
      throw new IllegalArgumentException("Скрытность должна быть от 0 до 100.");
    }
    this.stealth = stealth;
  }

  @Override
  public void act() {
    System.out.println(getName() + " атакует из тени (скрытность: " + stealth + ").");
  }
}
