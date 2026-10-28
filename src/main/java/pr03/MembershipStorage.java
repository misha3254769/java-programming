package pr03;

import java.util.ArrayList;
import java.util.List;

public class MembershipStorage {

  private final List<Membership> memberships;

  public MembershipStorage() {
    memberships = new ArrayList<>();
  }

  public void add(Membership membership) {
    if (membership == null) {
      throw new IllegalArgumentException("Некорректный абонемент.");
    }

    memberships.add(membership);
  }

  public void printAll() {
    if (memberships.isEmpty()) {
      System.out.println("Список абонементов пуст.");
      return;
    }

    for (Membership membership : memberships) {
      System.out.println(membership);
      System.out.println();
    }
  }

  public List<Membership> findByType(MembershipType type) {
    if (type == null) {
      throw new IllegalArgumentException("Тип абонемента не может быть null.");
    }

    List<Membership> foundMemberships = new ArrayList<>();

    for (Membership membership : memberships) {
      if (membership.getType() == type) {
        foundMemberships.add(membership);
      }
    }

    return foundMemberships;
  }

  public boolean remove(Membership membership) {
    if (membership == null) {
      throw new IllegalArgumentException("Абонемент не может быть null.");
    }

    return memberships.remove(membership);
  }
}
