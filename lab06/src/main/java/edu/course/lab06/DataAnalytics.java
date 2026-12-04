package edu.course.lab06;

import java.util.*;

public final class DataAnalytics {
  public Map<SampleStatus, Integer> countByStatus(List<DataSample> samples) {
    Map<SampleStatus, Integer> result = new EnumMap<>(SampleStatus.class);
    for (DataSample sample : samples) result.merge(sample.status(), 1, Integer::sum);
    return result;
  }

  public Set<String> uniqueSources(List<DataSample> samples) {
    Set<String> result = new HashSet<>();
    for (DataSample sample : samples) result.add(sample.source());
    return result;
  }

  public List<DataSample> sortedByFeatureCount(List<DataSample> samples) {
    List<DataSample> result = new ArrayList<>(samples);
    result.sort(Comparator.comparingInt(DataSample::featureCount).thenComparing(DataSample::id));
    return result;
  }
}
