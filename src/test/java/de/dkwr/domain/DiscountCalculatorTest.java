package de.dkwr.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class DiscountCalculatorTest {

  private final DiscountCalculator calc = new DiscountCalculator();

  @Test
  void appliesRegularDiscountWithoutPromo() {
    assertEquals(90, calc.applyDiscount(100, 10, null));
  }

  @Test
  void appliesExtraTenPercentForVipPromo() {
    assertEquals(80, calc.applyDiscount(100, 10, "VIP"));
  }

  @Test
  void capsVipDiscountAtOneHundredPercent() {
    assertEquals(0, calc.applyDiscount(100, 95, "VIP"));
  }

  @Test
  void ignoresUnknownPromoCode() {
    assertEquals(90, calc.applyDiscount(100, 10, "OTHER"));
  }

  @Test
  void acceptsBoundaryValues() {
    assertEquals(0, calc.applyDiscount(0, 0, null));
    assertEquals(0, calc.applyDiscount(100, 100, null));
    assertEquals(100, calc.applyDiscount(100, 0, null));
  }

  @Test
  void rejectsNegativePrice() {
    assertThrows(IllegalArgumentException.class, () -> calc.applyDiscount(-1, 10, null));
  }

  @Test
  void rejectsNegativePercent() {
    assertThrows(IllegalArgumentException.class, () -> calc.applyDiscount(100, -1, null));
  }

  @Test
  void rejectsPercentAboveOneHundred() {
    assertThrows(IllegalArgumentException.class, () -> calc.applyDiscount(100, 101, null));
  }
}
