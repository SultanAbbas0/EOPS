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
    if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("Payment result amount must not be null or negative");
    }
    if (method == null || method.isBlank()) {
      throw new IllegalArgumentException("Payment result method must not be blank");
    }
    if (message == null || message.isBlank()) {
      throw new IllegalArgumentException("Payment result message must not be blank");
    }
    this.success = success;
    this.amount = amount;
    this.method = method;
    this.message = message;
  }

  /**
   * Returns true if the payment went through.
   *
   * @return true for a successful payment, false for a declined or rejected one
   */
  public boolean isSuccess() {
    return success;
  }

  /**
   * Returns the amount that was attempted.
   *
   * @return the amount, zero or more
   */
  public BigDecimal getAmount() {
    return amount;
  }

  /**
   * Returns the name of the payment method used.
   *
   * @return the method name, such as "Credit card"
   */
  public String getMethod() {
    return method;
  }

  /**
   * Returns a short explanation of the outcome.
   *
   * @return the message, such as "Card declined"
   */
  public String getMessage() {
    return message;
  }
}
