package eops.discount;

import java.math.BigDecimal;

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
    // TODO(Yazan): throw IllegalArgumentException if amount is null or negative.
    this.amount = amount;
  }

  @Override
  public BigDecimal calculateDiscount(BigDecimal subtotal) {
    // TODO(Yazan): return the smaller of amount and subtotal (amount.min(subtotal)),
    //  rounded with setScale(2, RoundingMode.HALF_UP).
    throw new UnsupportedOperationException("TODO");
  }
}
