package edu.course.lab03;

public final class MeanCenteringNormalization implements NormalizationStrategy {
  public double[] normalize(double[] values) {
    if (values == null) throw new IllegalArgumentException();
    double[] result = values.clone();
    if (result.length == 0) return result;
    double sum = 0;
    for (double value : result) {
      if (!Double.isFinite(value)) throw new IllegalArgumentException();
      sum += value;
    }
    double mean = sum / result.length;
    for (int i = 0; i < result.length; i++) result[i] -= mean;
    return result;
  }
}
