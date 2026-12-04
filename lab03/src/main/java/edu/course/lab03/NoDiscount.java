package edu.course.lab03;

public final class NoDiscount implements DiscountPolicy {
  public double apply(double price) {
    if (price < 0) throw new IllegalArgumentException();
    return price;
  }
}
