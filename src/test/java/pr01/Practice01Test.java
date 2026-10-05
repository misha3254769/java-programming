package pr01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Practice01Test {

  @Test
  void calculateCircleLengthReturnsCorrectValue() {
    double result = Practice01.calculateCircleLength(5);

    assertEquals(10 * Math.PI, result, 0.000001);
  }

  @Test
  void calculateCircleAreaReturnsCorrectValue() {
    double result = Practice01.calculateCircleArea(5);

    assertEquals(25 * Math.PI, result, 0.000001);
  }

  @Test
  void calculateRadiusReturnsCorrectValue() {
    double result = Practice01.calculateRadius(10 * Math.PI);

    assertEquals(5.0, result, 0.000001);
  }

  @Test
  void findSmallerNumberPositionReturnsCorrectPosition() {
    assertEquals(1, Practice01.findSmallerNumberPosition(2, 5));
    assertEquals(2, Practice01.findSmallerNumberPosition(7, 3));
    assertEquals(0, Practice01.findSmallerNumberPosition(4, 4));
  }

  @Test
  void findMinimumReturnsSmallestNumber() {
    double result = Practice01.findMinimum(8, 3, 12);

    assertEquals(3.0, result, 0.000001);
  }
}
