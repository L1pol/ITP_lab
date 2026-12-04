package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class LabTest {
  @Test
  void discounts() {
    assertEquals(100, new PriceCalculator(new NoDiscount()).calculate(100));
    assertEquals(80, new PriceCalculator(new PercentDiscount(20)).calculate(100));
    assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(101));
  }

  @Test
  void normalization() {
    double[] data = {2, 4, 6};
    assertArrayEquals(
        new double[] {0, .5, 1}, new FeatureProcessor(new MinMaxNormalization()).process(data));
    assertArrayEquals(
        new double[] {-2, 0, 2},
        new FeatureProcessor(new MeanCenteringNormalization()).process(data));
    assertArrayEquals(new double[] {2, 4, 6}, data);
  }

  @Test
  void equalValues() {
    assertArrayEquals(
        new double[] {0, 0}, new MinMaxNormalization().normalize(new double[] {3, 3}));
    assertArrayEquals(new double[0], new MeanCenteringNormalization().normalize(new double[0]));
  }
}
