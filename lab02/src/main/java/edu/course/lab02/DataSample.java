package edu.course.lab02;


public final class DataSample {
  private final String id, label;
  private SampleStatus status;
  private final double[] features;

  public DataSample(String id, String label, SampleStatus status, double[] features) {
    if (id == null
        || id.isBlank()
        || label == null
        || label.isBlank()
        || status == null
        || features == null) throw new IllegalArgumentException();
    for (double value : features) if (!Double.isFinite(value)) throw new IllegalArgumentException();
    this.id = id;
    this.label = label;
    this.status = status;
    this.features = features.clone();
  }

  public String id() {
    return id;
  }

  public String label() {
    return label;
  }

  public SampleStatus status() {
    return status;
  }

  public double[] features() {
    return features.clone();
  }

  public void changeStatus(SampleStatus status) {
    if (status == null) throw new IllegalArgumentException();
    this.status = status;
  }

  public boolean isReady() {
    return status == SampleStatus.READY;
  }

  public double averageFeature() {
    if (features.length == 0) throw new IllegalStateException();
    double sum = 0;
    for (double v : features) sum += v;
    return sum / features.length;
  }
}
