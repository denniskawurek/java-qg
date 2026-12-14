package de.dkwr.infra;

import de.dkwr.domain.DiscountCalculator;

/** Minimal entry point. Infra may depend on domain, not the other way round. */
public final class ConsoleApp {

  private ConsoleApp() {}

  /**
   * Prints a discounted price.
   *
   * @param args optional: price in cents, percent, promo code
   */
  public static void main(String[] args) {
    int price = args.length > 0 ? Integer.parseInt(args[0]) : 100;
    int percent = args.length > 1 ? Integer.parseInt(args[1]) : 10;
    String promo = args.length > 2 ? args[2] : null;

    System.out.println(new DiscountCalculator().applyDiscount(price, percent, promo));
  }
}
