package edu.course.lab08;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.util.concurrent.*;
import org.junit.jupiter.api.Test;

class LabTest {
  @Test
  void preparation() throws Exception {
    ExecutorService pool = Executors.newFixedThreadPool(2);
    try {
      List<Future<Integer>> futures = new ArrayList<>();
      for (int n : List.of(10, 20, 30)) futures.add(pool.submit(() -> n));
      List<Integer> values = new ArrayList<>();
      for (Future<Integer> f : futures) values.add(f.get());
      assertEquals(List.of(10, 20, 30), values);
    } finally {
      pool.shutdown();
    }
    assertTrue(pool.isShutdown());
  }

  @Test
  void batch() throws Exception {
    BatchProcessor<double[], ChunkStats> processor = new BatchProcessor<>();
    List<double[]> chunks = List.of(new double[] {1, 3}, new double[0], new double[] {5});
    var function = new DataChunkFunction();
    var sequential = processor.processSequentially(chunks, function);
    ExecutorService pool = Executors.newFixedThreadPool(2);
    List<TaskResult<ChunkStats>> concurrent;
    try {
      concurrent = processor.processConcurrently(chunks, function, pool);
    } finally {
      pool.shutdown();
    }
    assertTrue(pool.isShutdown());
    assertEquals(3, concurrent.size());
    for (int i = 0; i < 3; i++) {
      assertEquals(i, concurrent.get(i).index());
      assertEquals(sequential.get(i).isSuccess(), concurrent.get(i).isSuccess());
    }
    assertEquals(2, concurrent.get(0).value().average());
    assertFalse(concurrent.get(1).isSuccess());
    assertEquals(5, concurrent.get(2).value().sum());
    assertEquals(1, chunks.get(0)[0]);
  }
}
