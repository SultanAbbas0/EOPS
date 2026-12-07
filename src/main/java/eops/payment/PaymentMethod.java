package eops.payment;

import java.math.BigDecimal;

/**
 * A simulated way to pay. No real bank or card network is contacted.
 *
 * <p>In Phase 2 a digital wallet will be added as one more class that implements this interface,
 * without changing {@link PaymentProcessor}.
 *
 * <p>Owner: Yazan.
 */
public interface PaymentMethod {

  /**
   * Tries to pay an amount of 0 or more (PaymentProcessor never passes a negative one). A declined
   * payment returns a result with success = false; it never throws.
   *
   * @param amount the amount to pay
   * @return the outcome of the payment attempt
   */
  PaymentResult pay(BigDecimal amount);

  /** Returns a readable name for this payment method, such as "Credit card". */
  String getMethodName();
}
