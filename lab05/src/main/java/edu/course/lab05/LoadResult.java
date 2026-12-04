package edu.course.lab05;

import java.util.List;

public record LoadResult(List<DataSample> samples, List<ValidationError> errors) {
  public LoadResult {
    samples = List.copyOf(samples);
    errors = List.copyOf(errors);
  }
}
