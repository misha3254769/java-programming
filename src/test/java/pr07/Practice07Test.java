package pr07;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class Practice07Test {
  @Test
  void stringQueueUsesFifoOrder() {
    Queue<String> queue = new Queue<>();
    assertTrue(queue.isEmpty());
    queue.enqueue("Planche");
    queue.enqueue("Front Lever");

    assertFalse(queue.isEmpty());
    assertEquals(2, queue.size());
    assertEquals("Planche", queue.peek());
    assertEquals(2, queue.size());
    assertEquals("Planche", queue.dequeue());
    assertEquals("Front Lever", queue.dequeue());
    assertTrue(queue.isEmpty());
  }

  @Test
  void integerQueueUsesFifoOrder() {
    Queue<Integer> queue = new Queue<>();
    queue.enqueue(10);
    queue.enqueue(20);

    assertEquals(Integer.valueOf(10), queue.dequeue());
    assertEquals(Integer.valueOf(20), queue.peek());
    assertEquals(Integer.valueOf(20), queue.dequeue());
    assertEquals(0, queue.size());
  }

  @Test
  void emptyQueueThrowsUncheckedException() {
    Queue<String> queue = new Queue<>();
    assertThrows(NoSuchElementException.class, queue::dequeue);
    assertThrows(NoSuchElementException.class, queue::peek);
  }

  @Test
  void enqueueAllAcceptsSubtypes() {
    Queue<Number> queue = new Queue<>();
    List<Integer> integers = List.of(10, 20);
    List<Double> doubles = List.of(1.5, 2.5);
    queue.enqueueAll(integers);
    queue.enqueueAll(doubles);

    assertEquals(4, queue.size());
    assertEquals(Integer.valueOf(10), queue.dequeue());
    assertEquals(Integer.valueOf(20), queue.dequeue());
    assertEquals(Double.valueOf(1.5), queue.dequeue());
    assertEquals(Double.valueOf(2.5), queue.dequeue());
    assertEquals(List.of(10, 20), integers);
    assertTrue(queue.isEmpty());
  }

  @Test
  void drainToAcceptsSupertypeAndEmptiesQueue() {
    Queue<Integer> queue = new Queue<>();
    queue.enqueueAll(List.of(10, 20, 20));
    List<Number> destination = new ArrayList<>();
    destination.add(1.5);

    queue.drainTo(destination);

    assertEquals(List.of(1.5, 10, 20, 20), destination);
    assertTrue(queue.isEmpty());
    queue.drainTo(destination);
    assertEquals(4, destination.size());
  }

  @Test
  void drainToKeepsElementWhenAddThrows() {
    Queue<Integer> queue = new Queue<>();
    queue.enqueue(10);
    List<Number> destination = List.of();

    assertThrows(UnsupportedOperationException.class, () -> queue.drainTo(destination));
    assertEquals(1, queue.size());
    assertEquals(Integer.valueOf(10), queue.peek());
  }

  @Test
  void pairConstructorStoresBothValues() {
    Pair<String, Double> pair = new Pair<>("Planche", 5.5);
    assertEquals("Planche", pair.getFirst());
    assertEquals(Double.valueOf(5.5), pair.getSecond());
  }

  @Test
  void pairFactoryInfersTypes() {
    var pair = Pair.of("Pull-ups", 15);
    String name = pair.getFirst();
    Integer reps = pair.getSecond();
    assertEquals("Pull-ups", name);
    assertEquals(Integer.valueOf(15), reps);
  }

  @Test
  void rotateRightDoesNotChangeSource() {
    List<Integer> source = new ArrayList<>(List.of(1, 2, 3, 4, 5));
    List<Integer> result = ListUtils.rotate(source, 2);
    assertEquals(List.of(4, 5, 1, 2, 3), result);
    assertEquals(List.of(1, 2, 3, 4, 5), source);
    assertNotSame(source, result);
  }

  @Test
  void rotateLeftWorksWithStrings() {
    List<String> source = List.of("Planche", "Front Lever", "Handstand");
    assertEquals(List.of("Front Lever", "Handstand", "Planche"), ListUtils.rotate(source, -1));
  }

  @Test
  void rotateHandlesLargeAndFullShifts() {
    List<Integer> source = List.of(1, 2, 3, 4, 5);
    assertEquals(List.of(4, 5, 1, 2, 3), ListUtils.rotate(source, 7));
    assertEquals(List.of(3, 4, 5, 1, 2), ListUtils.rotate(source, -7));
    assertEquals(source, ListUtils.rotate(source, 5));
    assertEquals(source, ListUtils.rotate(source, 0));
    assertEquals(List.of(4, 5, 1, 2, 3), ListUtils.rotate(source, Integer.MAX_VALUE));
    assertEquals(List.of(4, 5, 1, 2, 3), ListUtils.rotate(source, Integer.MIN_VALUE));
  }

  @Test
  void rotateHandlesEmptyAndSingleElementLists() {
    List<Integer> empty = List.of();
    List<Integer> single = List.of(10);
    assertEquals(empty, ListUtils.rotate(empty, 3));
    assertNotSame(empty, ListUtils.rotate(empty, 3));
    assertEquals(single, ListUtils.rotate(single, -100));
  }
}
