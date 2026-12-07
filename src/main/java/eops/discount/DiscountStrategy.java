package eops.discount;

import java.math.BigDecimal;

/**
 * A way of working out how much to take off an order's subtotal.
 *
 * <p>{@code Order} only ever uses this interface, so new kinds of discount can be added later
 * without changing {@code Order}.
 *
 * <p>Owner: Yazan.
 */
public interface DiscountStrategy {

  /**
   * Works out the discount for a subtotal.
   *
   * @param subtotal the order subtotal, zero or more
   * @return how much to take off, rounded to 2 decimals; never more than the subtotal
   */
  BigDecimal calculateDiscount(BigDecimal subtotal);
}
