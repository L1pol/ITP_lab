package edu.course.lab07;

import java.util.*;
import java.util.stream.Collectors;

public final class DataAnalytics {
  public List<DataSample> byStatus(List<DataSample> samples, SampleStatus status) {
    return samples.stream().filter(s -> s.status() == status).toList();
  }

  public List<String> normalizedLabels(List<DataSample> samples) {
    return samples.stream().map(s -> s.label().strip().toUpperCase(Locale.ROOT)).sorted().toList();
  }

  public Map<String, Long> countBySource(List<DataSample> samples) {
    return samples.stream()
        .collect(Collectors.groupingBy(DataSample::source, Collectors.counting()));
  }

  public Optional<DataSample> largest(List<DataSample> samples) {
    return samples.stream().max(Comparator.comparingInt(DataSample::featureCount));
  }

  public List<DataSample> sorted(List<DataSample> samples) {
    return samples.stream()
        .sorted(Comparator.comparingInt(DataSample::featureCount).thenComparing(DataSample::id))
        .toList();
  }
}
