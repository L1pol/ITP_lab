package edu.course.lab04;

import java.util.Objects;

public final class SampleId {
  private final String dataset;
  private final int number;

  public SampleId(String dataset, int number) {
    if (dataset == null || dataset.isBlank() || number < 0) throw new IllegalArgumentException();
    this.dataset = dataset;
    this.number = number;
  }

  public String dataset() {
    return dataset;
  }

  public int number() {
    return number;
  }

  public boolean equals(Object other) {
    return other instanceof SampleId id && number == id.number && dataset.equals(id.dataset);
  }

  public int hashCode() {
    return Objects.hash(dataset, number);
  }
}
