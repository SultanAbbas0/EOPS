package eops.discount;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Takes a fixed amount off the subtotal, but never more than the subtotal.
 *
 * <p>For example, 15.00 off a 100.00 order is 15.00 off; 150.00 off a 100.00 order is only 100.00
 * off.
 *
 * <p>Owner: Yazan.
 */
public class FixedAmountDiscount implements DiscountStrategy {
  private final BigDecimal amount;

  /**
   * Creates a fixed-amount discount.
   *
   * @param amount the amount to take off, zero or more
   * @throws IllegalArgumentException if amount is null or negative
   */
  public FixedAmountDiscount(BigDecimal amount) {
    if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("Discount amount must not be null or negative");
    }
    this.amount = amount;
  }

  /**
   * Returns the fixed amount, capped at the subtotal so the total never goes below 0.
   *
   * @param subtotal the order subtotal, zero or more
   * @return the smaller of the fixed amount and the subtotal, rounded to 2 decimals
   */
  @Override
  public BigDecimal calculateDiscount(BigDecimal subtotal) {
    return amount.min(subtotal).setScale(2, RoundingMode.HALF_UP);
  }
}
