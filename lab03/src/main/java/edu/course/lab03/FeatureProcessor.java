package edu.course.lab03;

public final class FeatureProcessor {
  private final NormalizationStrategy strategy;

  public FeatureProcessor(NormalizationStrategy strategy) {
    this.strategy = java.util.Objects.requireNonNull(strategy);
  }

  public double[] process(double[] values) {
    return strategy.normalize(values);
  }
}
