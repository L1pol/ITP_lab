package edu.course.lab03;

public final class PriceCalculator {
  private final DiscountPolicy policy;

  public PriceCalculator(DiscountPolicy policy) {
    this.policy = java.util.Objects.requireNonNull(policy);
  }

  public double calculate(double price) {
    return policy.apply(price);
  }
}
