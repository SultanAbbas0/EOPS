package eops.discount;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Takes a percentage off the subtotal. For example, 10% of 100.00 is 10.00 off.
 *
 * <p>Owner: Yazan.
 */
public class PercentageDiscount implements DiscountStrategy {
  private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);

  private final BigDecimal percent;

  /**
   * Creates a percentage discount.
   *
   * @param percent the percentage, from 0 to 100
   * @throws IllegalArgumentException if percent is null, below 0 or above 100
   */
  public PercentageDiscount(BigDecimal percent) {
    if (percent == null
        || percent.compareTo(BigDecimal.ZERO) < 0
        || percent.compareTo(ONE_HUNDRED) > 0) {
      throw new IllegalArgumentException("Percent must be between 0 and 100");
    }
    this.percent = percent;
  }

  /**
   * Works out the discount as subtotal times percent divided by 100. Because the percent is at most
   * 100, the result is never more than the subtotal.
   *
   * @param subtotal the order subtotal, zero or more
   * @return how much to take off, rounded to 2 decimals
   */
  @Override
  public BigDecimal calculateDiscount(BigDecimal subtotal) {
    return subtotal.multiply(percent).divide(ONE_HUNDRED, 2, RoundingMode.HALF_UP);
  }
}
