package pr07;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;

public class Queue<T> {
  private final Deque<T> elements = new ArrayDeque<>();

  public void enqueue(T value) {
    elements.addLast(value);
  }

  public T dequeue() {
    return elements.removeFirst();
  }

  public T peek() {
    return elements.getFirst();
  }

  public int size() {
    return elements.size();
  }

  public boolean isEmpty() {
    return elements.isEmpty();
  }

  public void enqueueAll(Collection<? extends T> source) {
    for (T t : source) {
      enqueue(t);
    }
  }

  public void drainTo(Collection<? super T> destination) {
    while (!isEmpty()) {
      destination.add(peek());
      dequeue();
    }
  }
}
