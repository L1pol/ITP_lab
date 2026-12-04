package edu.course.lab03;

public final class MinMaxNormalization implements NormalizationStrategy {
  public double[] normalize(double[] values) {
    if (values == null) throw new IllegalArgumentException();
    double[] result = values.clone();
    if (result.length == 0) return result;
    double min = result[0], max = result[0];
    for (double value : result) {
      if (!Double.isFinite(value)) throw new IllegalArgumentException();
      min = Math.min(min, value);
      max = Math.max(max, value);
    }
    for (int i = 0; i < result.length; i++)
      result[i] = max == min ? 0 : (result[i] - min) / (max - min);
    return result;
  }
}
