package edu.course.lab04;

public record DataSample(String id, String label) {
  public DataSample {
    if (id == null || id.isBlank() || label == null || label.isBlank())
      throw new IllegalArgumentException();
  }
}
