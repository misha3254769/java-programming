package pr02;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Practice02Test {

  @Test
  void findDistanceReturnsCorrectDistance() {
    assertEquals(5.0, Practice02.findDistance(2.0, 7.0), 0.000001);
    assertEquals(5.0, Practice02.findDistance(7.0, 2.0), 0.000001);
  }

  @Test
  void findSumReturnsCorrectSum() {
    assertEquals(15L, Practice02.findSum(1, 5));
    assertEquals(0L, Practice02.findSum(-3, 3));
  }

  @Test
  void findKReturnsSmallestNumberWhoseSquareIsGreaterThanN() {
    assertEquals(3, Practice02.findK(8));
    assertEquals(4, Practice02.findK(9));
  }

  @Test
  void findsFirstMaximumAndLastMinimumPositions() {
    int[] nums = {5, 9, 2, 9, 2};

    assertEquals(2, Practice02.findFirstMaximumPosition(nums));
    assertEquals(5, Practice02.findLastMinimumPosition(nums));
  }

  @Test
  void arrayMethodsReturnCorrectResults() {
    int[] nums = {1, 2, 2, 3, 1};

    int[] reversed = Practice02.reverseArray(nums);

    assertArrayEquals(new int[] {1, 3, 2, 2, 1}, reversed);
    assertEquals(3, Practice02.countDistinctElements(nums));
  }
}
