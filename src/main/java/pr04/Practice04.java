package pr04;

public class Practice04 {

  public static void main(String[] args) {
    Character[] characters = {
      new Warrior("Михаил", 10, 150, 40),
      new Mage("Марк", 12, 90, 200),
      new Assassin("Сэм", 8, 110, 85),
      new Warrior("Борис", 6, 130, 25),
      new Mage("Дин", 9, 95, 150),
      new Assassin("Тень", 11, 100, 95)
    };

    System.out.println("=== ИНФОРМАЦИЯ И ДЕЙСТВИЯ ПЕРСОНАЖЕЙ ===");
    for (Character character : characters) {
      System.out.println(character.info());
      character.act();
      System.out.println();
    }

    System.out.println("=== СПЕЦИАЛЬНАЯ ПРОВЕРКА ПЕРСОНАЖА ===");
    inspectMage(characters[1]); // Маг
    inspectMage(characters[0]); // Воин
  }

  private static void inspectMage(Character character) {
    if (character instanceof Mage mage) {
      System.out.println(mage.getName() + " - маг. Запас маны: " + mage.getMana() + ".");
    } else {
      System.out.println(character.getName() + " - не маг.");
    }
  }
}
