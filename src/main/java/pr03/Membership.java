package pr03;

import java.util.Objects;

public class Membership {

  private final String client;
  private final MembershipType type;
  private final int months;
  private final int price;

  public Membership(String client, MembershipType type, int months, int price) {
    if (client == null || client.isBlank()) {
      throw new IllegalArgumentException("Имя клиента не может быть пустым.");
    }

    if (type == null) {
      throw new IllegalArgumentException("Тип абонемента не может быть null.");
    }

    if (months <= 0 || months > 12) {
      throw new IllegalArgumentException("Некорректный срок абонемента.");
    }

    if (price < 0) {
      throw new IllegalArgumentException("Некорректная стоимость.");
    }

    this.client = client;
    this.type = type;
    this.months = months;
    this.price = price;
  }

  public String getClient() {
    return client;
  }

  public MembershipType getType() {
    return type;
  }

  public int getMonths() {
    return months;
  }

  public int getPrice() {
    return price;
  }

  @Override
  public String toString() {
    return "Клиент: "
        + client
        + "\nТип абонемента: "
        + type
        + "\nСрок: "
        + months
        + " месяцев"
        + "\nСтоимость: "
        + price
        + " руб.";
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }

    if (!(obj instanceof Membership other)) {
      return false;
    }

    return client.equals(other.client)
        && type == other.type
        && months == other.months
        && price == other.price;
  }

  @Override
  public int hashCode() {
    return Objects.hash(client, type, months, price);
  }
}
