package pr03;

import java.util.List;

public class Practice03 {

  public static void main(String[] args) {
    MembershipStorage storage = new MembershipStorage();

    Membership m1 = new Membership("Michael", MembershipType.PREMIUM, 12, 24000);
    Membership m2 = new Membership("Mark", MembershipType.BASIC, 3, 4500);
    Membership m3 = new Membership("Sam", MembershipType.PREMIUM, 6, 12000);
    Membership m4 = new Membership("Alex", MembershipType.STANDARD, 1, 2500);

    storage.add(m1);
    storage.add(m2);
    storage.add(m3);
    storage.add(m4);

    System.out.println("=== ВСЕ АБОНЕМЕНТЫ ===");
    storage.printAll();

    System.out.println("=== ПОИСК ПО ТИПУ: PREMIUM ===");

    List<Membership> found = storage.findByType(MembershipType.PREMIUM);

    for (Membership membership : found) {
      System.out.println(membership);
      System.out.println();
    }

    System.out.println("=== ПРОВЕРКА РАВЕНСТВА ===");

    Membership copy = new Membership("Michael", MembershipType.PREMIUM, 12, 24000);

    System.out.println("m1.equals(copy): " + m1.equals(copy));
    System.out.println("Хеш-коды совпадают: " + (m1.hashCode() == copy.hashCode()));

    System.out.println("\n=== УДАЛЕНИЕ АБОНЕМЕНТА ===");

    boolean removed = storage.remove(m2);
    System.out.println("Абонемент удалён: " + removed);

    System.out.println("\n=== АБОНЕМЕНТЫ ПОСЛЕ УДАЛЕНИЯ ===");
    storage.printAll();
  }
}
