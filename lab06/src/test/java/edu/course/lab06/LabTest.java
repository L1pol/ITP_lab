package edu.course.lab06;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class LabTest {
  @Test
  void generics() {
    Box<String> box = new Box<>("a");
    box.set("b");
    assertEquals("b", box.get());
    assertEquals(3, new Box<>(3).get());
    Stack<Integer> stack = new Stack<>();
    assertTrue(stack.isEmpty());
    assertThrows(NoSuchElementException.class, stack::pop);
    stack.push(1);
    stack.push(2);
    assertEquals(2, stack.peek());
    assertEquals(2, stack.pop());
    assertEquals(1, stack.size());
    assertThrows(NullPointerException.class, () -> stack.push(null));
  }

  @Test
  void analytics() {
    var a = new DataSample("b", "cat", "camera", 2, SampleStatus.READY);
    var b = new DataSample("a", "dog", "sensor", 2, SampleStatus.NEW);
    var list = new ArrayList<>(List.of(a, b));
    var analytics = new DataAnalytics();
    assertEquals(1, analytics.countByStatus(list).get(SampleStatus.READY));
    assertEquals(Set.of("camera", "sensor"), analytics.uniqueSources(list));
    assertEquals(List.of(b, a), analytics.sortedByFeatureCount(list));
    assertEquals(List.of(a, b), list);
  }
}
