package pr04;

public class Character {

  protected final String name;
  protected final int level;
  protected final int health;

  public Character(String name, int level, int health) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Имя персонажа не может быть пустым.");
    }
    if (level <= 0) {
      throw new IllegalArgumentException("Уровень должен быть положительным.");
    }
    if (health <= 0) {
      throw new IllegalArgumentException("Здоровье должно быть положительным.");
    }

    this.name = name;
    this.level = level;
    this.health = health;
  }

  public String getName() {
    return name;
  }

  public final String info() {
    return getClass().getSimpleName()
        + ": "
        + name
        + ", уровень: "
        + level
        + ", здоровье: "
        + health;
  }

  public void act() {
    System.out.println(name + " ничего не делает.");
  }
}
