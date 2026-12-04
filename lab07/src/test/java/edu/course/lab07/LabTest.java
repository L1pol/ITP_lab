package edu.course.lab07;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.util.stream.*;
import org.junit.jupiter.api.Test;

class LabTest {
  @Test
  void preparation() {
    var input = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
    var copy = List.copyOf(input);
    var result =
        input.stream()
            .filter(s -> !s.isEmpty())
            .map(String::toUpperCase)
            .sorted(Comparator.comparingInt(String::length).thenComparing(s -> s))
            .toList();
    assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
    assertEquals(copy, input);
  }

  @Test
  void analytics() {
    var a = new DataSample("b", " cat ", "camera", 2, SampleStatus.READY);
    var b = new DataSample("a", "dog", "camera", 4, SampleStatus.NEW);
    var list = List.of(a, b);
    var d = new DataAnalytics();
    assertEquals(List.of(a), d.byStatus(list, SampleStatus.READY));
    assertEquals(List.of("CAT", "DOG"), d.normalizedLabels(list));
    assertEquals(2L, d.countBySource(list).get("camera"));
    assertEquals(b, d.largest(list).orElseThrow());
    assertTrue(d.largest(List.of()).isEmpty());
    assertEquals(List.of(a, b), d.sorted(list));
  }
}
