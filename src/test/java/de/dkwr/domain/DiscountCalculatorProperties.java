package de.dkwr.domain;

import static org.junit.jupiter.api.Assertions.assertTrue;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;

class DiscountCalculatorProperties {

  private final DiscountCalculator calc = new DiscountCalculator();

  @Property
  void vipDiscountNeverCostsMoreThanStandardDiscount(
      @ForAll @IntRange(min = 0, max = 1_000_000) int price,
      @ForAll @IntRange(min = 0, max = 100) int percent) {

    int regular = calc.applyDiscount(price, percent, null);
    int vip = calc.applyDiscount(price, percent, "VIP");

    assertTrue(vip >= 0 && vip <= regular);
  }

  @Property
  void discountedPriceNeverExceedsOriginalPrice(
      @ForAll @IntRange(min = 0, max = 1_000_000) int price,
      @ForAll @IntRange(min = 0, max = 100) int percent) {

    int result = calc.applyDiscount(price, percent, null);

    assertTrue(result >= 0 && result <= price);
  }
}
