package edu.course.lab08;

public final class DataChunkFunction implements TaskFunction<double[], ChunkStats> {
  public ChunkStats apply(double[] values) {
    if (values == null || values.length == 0) throw new IllegalArgumentException("Empty chunk");
    double sum = 0;
    for (double value : values) {
      if (!Double.isFinite(value)) throw new IllegalArgumentException("Invalid number");
      sum += value;
    }
    return new ChunkStats(sum, sum / values.length);
  }
}
