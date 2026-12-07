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
    //  Tip: compare BigDecimals with compareTo, not equals.
    this.percent = percent;
  }

  @Override
  public BigDecimal calculateDiscount(BigDecimal subtotal) {
    // TODO(Yazan): return subtotal * percent / 100, rounded with
    //  setScale(2, RoundingMode.HALF_UP).
    throw new UnsupportedOperationException("TODO");
  }
}
