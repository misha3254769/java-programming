package pr06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class Practice06Test {

  @Test
  void validMembership() throws InvalidPlanException {
    assertEquals(12, new Membership(12).getMonths());
    assertEquals(1, new Membership(1).getMonths());
    assertEquals(24, new Membership(24).getMonths());
  }

  @Test
  void invalidMembership() {
    assertThrows(InvalidPlanException.class, () -> new Membership(0));
    assertThrows(InvalidPlanException.class, () -> new Membership(25));
  }

  @Test
  void validTypes() {
    assertEquals("Basic", Practice06.parseType("1"));
    assertEquals("Standard", Practice06.parseType("2"));
    assertEquals("Premium", Practice06.parseType("3"));
  }

  @Test
  void invalidTypeCode() {
    assertThrows(IllegalArgumentException.class, () -> Practice06.parseType("0"));
    assertThrows(IllegalArgumentException.class, () -> Practice06.parseType("4"));
  }

  @Test
  void invalidTypeFormat() {
    assertThrows(IllegalArgumentException.class, () -> Practice06.parseType("abc"));
    assertThrows(IllegalArgumentException.class, () -> Practice06.parseType(""));
  }
}
