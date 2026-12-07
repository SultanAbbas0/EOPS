package eops.payment;

import java.math.BigDecimal;

/**
 * The outcome of one payment attempt. All fields are final, so a result never changes after it is
 * created.
 *
 * <p>Owner: Yazan.
 */
public class PaymentResult {
  private final boolean success;
  private final BigDecimal amount;
  private final String method;
  private final String message;

  /**
   * Creates a payment result.
   *
   * @param success true if the payment went through
   * @param amount the amount that was attempted
   * @param method name of the payment method used
   * @param message a short explanation, such as "Card declined"
   * @throws IllegalArgumentException if amount is null or negative, or method or message is null or
   *     blank
   */
  public PaymentResult(boolean success, BigDecimal amount, String method, String message) {
    // TODO(Yazan): throw IllegalArgumentException if amount is null or negative
    //  (amount.compareTo(BigDecimal.ZERO) < 0), or if method or message is null or blank.
    //  0.00 is fine.
    this.success = success;
    this.amount = amount;
    this.method = method;
    this.message = message;
  }

  /** Returns true if the payment went through. */
  public boolean isSuccess() {
    return success;
  }

  /** Returns the amount that was attempted. */
  public BigDecimal getAmount() {
    return amount;
  }

  /** Returns the name of the payment method used. */
  public String getMethod() {
    return method;
  }

  /** Returns a short explanation of the outcome. */
  public String getMessage() {
    return message;
  }
}
