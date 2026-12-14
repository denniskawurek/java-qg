package de.dkwr.domain;

import org.jspecify.annotations.Nullable;

/** Calculates discounted prices. */
public class DiscountCalculator {

  /**
   * Applies a percentage discount to a price. VIP promo codes get an extra 10 percent, capped at
   * 100 percent.
   *
   * @param priceCents the regular price in cents, must not be negative
   * @param percent the discount in percent, between 0 and 100
   * @param promoCode an optional promo code
   * @return the discounted price in cents
   */
  public int applyDiscount(int priceCents, int percent, @Nullable String promoCode) {
    if (priceCents < 0 || percent < 0 || percent > 100) {
      throw new IllegalArgumentException("Invalid input");
    }
    int effective = "VIP".equals(promoCode) ? Math.min(100, percent + 10) : percent;
    return priceCents - (priceCents * effective) / 100;
  }
}
