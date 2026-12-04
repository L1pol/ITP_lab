package edu.course.lab04;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class LabTest {
  @Test
  void keys() {
    SampleId first = new SampleId("cats", 1), same = new SampleId("cats", 1);
    SampleRegistry registry = new SampleRegistry();
    registry.put(first, new DataSample("a", "cat"));
    assertEquals("cat", registry.get(same).label());
    registry.put(same, new DataSample("b", "dog"));
    assertEquals(1, registry.size());
    assertEquals("dog", registry.delete(first).label());
    assertEquals(0, registry.size());
  }

  @Test
  void collision() {
    SampleId a = new SampleId("Aa", 1), b = new SampleId("BB", 1);
    assertEquals(a.hashCode(), b.hashCode());
    SampleRegistry registry = new SampleRegistry();
    registry.put(a, new DataSample("a", "one"));
    registry.put(b, new DataSample("b", "two"));
    assertEquals(2, registry.size());
    assertFalse(a.equals(null));
    assertFalse(a.equals("Aa"));
  }

  @Test
  void books() {
    Map<Book, Integer> map = new HashMap<>();
    map.put(new Book("1", "A"), 5);
    assertEquals(5, map.get(new Book("1", "B")));
    assertNotEquals(new Book("1", "A"), new Book("2", "A"));
  }
}
