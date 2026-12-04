package edu.course.lab05;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class LabTest {
  @TempDir Path temp;

  @Test
  void numbers() throws Exception {
    Path p = temp.resolve("n.txt");
    Files.write(p, List.of("10", "bad", "20"), StandardCharsets.UTF_8);
    assertEquals(3, Files.readAllLines(p, StandardCharsets.UTF_8).size());
    assertThrows(NumberFormatException.class, () -> Integer.parseInt("bad"));
  }

  @Test
  void mixed() throws Exception {
    Path p = temp.resolve("samples.txt");
    Files.write(
        p,
        List.of(
            "id;label;source;featureCount;status",
            "S1;кот;camera;2;READY",
            "S2;dog;camera;bad;NEW",
            "S3;;camera;2;NEW",
            "S4;dog;camera;3;UNKNOWN",
            "too;few",
            "S5;dog;camera;3;NEW"),
        StandardCharsets.UTF_8);
    LoadResult result = new SampleFileLoader().load(p);
    assertEquals(2, result.samples().size());
    assertEquals(4, result.errors().size());
    assertEquals(3, result.errors().get(0).lineNumber());
    assertEquals("кот", result.samples().get(0).label());
  }

  @Test
  void missing() {
    DataLoadingException e =
        assertThrows(
            DataLoadingException.class, () -> new SampleFileLoader().load(temp.resolve("missing")));
    assertNotNull(e.getCause());
  }
}
