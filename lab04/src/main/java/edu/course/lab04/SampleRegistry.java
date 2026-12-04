package edu.course.lab04;

import java.util.HashMap;

public final class SampleRegistry {
  private final HashMap<SampleId, DataSample> samples = new HashMap<>();

  public DataSample put(SampleId id, DataSample sample) {
    return samples.put(
        java.util.Objects.requireNonNull(id), java.util.Objects.requireNonNull(sample));
  }

  public DataSample get(SampleId id) {
    return samples.get(id);
  }

  public DataSample delete(SampleId id) {
    return samples.remove(id);
  }

  public boolean contains(SampleId id) {
    return samples.containsKey(id);
  }

  public int size() {
    return samples.size();
  }
}
