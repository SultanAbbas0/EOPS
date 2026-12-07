package eops.discount;

import java.math.BigDecimal;

/**
 * Takes a percentage off the subtotal. For example, 10% of 100.00 is 10.00 off.
 *
 * <p>Owner: Yazan.
 */
public class PercentageDiscount implements DiscountStrategy {
  private final BigDecimal percent;

  /**
   * Creates a percentage discount.
   *
   * @param percent the percentage, from 0 to 100
   * @throws IllegalArgumentException if percent is null, below 0 or above 100
   */
  public PercentageDiscount(BigDecimal percent) {
    // TODO(Yazan): throw IllegalArgumentException if percent is null, below 0 or above 100.
    //  Tip: compare BigDecimals with compareTo, not < or >:
    //  percent.compareTo(BigDecimal.ZERO) < 0 means "below 0",
    //  percent.compareTo(BigDecimal.valueOf(100)) > 0 means "above 100".
    this.percent = percent;
  }

  @Override
  public BigDecimal calculateDiscount(BigDecimal subtotal) {
    // TODO(Yazan): the discount is subtotal times percent, divided by 100 (once), rounded to
    //  2 decimals. Example: 100.00 and 10 gives 10.00. In Java this is the whole line:
    //  return subtotal.multiply(percent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    //  (add: import java.math.RoundingMode;). See "Java cheat sheet" in the README.
    throw new UnsupportedOperationException("TODO");
  }
}
