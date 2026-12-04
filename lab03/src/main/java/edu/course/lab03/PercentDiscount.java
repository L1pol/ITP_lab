package edu.course.lab03;

public final class PercentDiscount implements DiscountPolicy {
  private final double percent;

  public PercentDiscount(double percent) {
    if (percent < 0 || percent > 100) throw new IllegalArgumentException();
    this.percent = percent;
  }

  public double apply(double price) {
    if (price < 0) throw new IllegalArgumentException();
    return price * (100 - percent) / 100;
  }
}
