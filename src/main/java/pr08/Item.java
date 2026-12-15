package pr08;

public class Item {
  private final String name;
  private final String rarity;
  private final int power;
  private final int price;

  public Item(String name, String rarity, int power, int price) {
    this.name = name;
    this.rarity = rarity;
    this.power = power;
    this.price = price;
  }

  public String getName() {
    return name;
  }

  public String getRarity() {
    return rarity;
  }

  public int getPower() {
    return power;
  }

  public int getPrice() {
    return price;
  }

  @Override
  public String toString() {
    return name + " | " + rarity + " | Сила: " + power + " | Цена: " + price;
  }
}
