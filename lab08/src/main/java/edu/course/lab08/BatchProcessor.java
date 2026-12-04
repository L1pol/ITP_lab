package edu.course.lab08;

import java.util.*;
import java.util.concurrent.*;

public final class BatchProcessor<T, R> {
  public List<TaskResult<R>> processSequentially(List<T> inputs, TaskFunction<T, R> function) {
    Objects.requireNonNull(inputs);
    Objects.requireNonNull(function);
    List<TaskResult<R>> results = new ArrayList<>();
    for (int i = 0; i < inputs.size(); i++) {
      try {
        results.add(TaskResult.success(i, function.apply(inputs.get(i))));
      } catch (Exception error) {
        results.add(TaskResult.failure(i, error));
      }
    }
    return results;
  }

  public List<TaskResult<R>> processConcurrently(
      List<T> inputs, TaskFunction<T, R> function, ExecutorService executor)
      throws InterruptedException {
    Objects.requireNonNull(inputs);
    Objects.requireNonNull(function);
    Objects.requireNonNull(executor);
    List<Future<TaskResult<R>>> futures = new ArrayList<>();
    for (int i = 0; i < inputs.size(); i++) {
      final int index = i;
      final T input = inputs.get(i);
      futures.add(
          executor.submit(
              () -> {
                try {
                  return TaskResult.success(index, function.apply(input));
                } catch (Exception error) {
                  return TaskResult.failure(index, error);
                }
              }));
    }
    List<TaskResult<R>> results = new ArrayList<>();
    try {
      for (Future<TaskResult<R>> future : futures) {
        try {
          results.add(future.get());
        } catch (ExecutionException error) {
          throw new IllegalStateException(error.getCause());
        }
      }
    } catch (InterruptedException error) {
      for (Future<?> future : futures) future.cancel(true);
      Thread.currentThread().interrupt();
      throw error;
    }
    return results;
  }
}
