package eops.payment;

import java.math.BigDecimal;

/**
 * A simulated credit card payment.
 *
 * <p>Team rule for the demo: a card number ending in 0000 always fails; any other card succeeds.
 *
 * <p>Owner: Yazan.
 */
public class CreditCardPayment implements PaymentMethod {
  private final String cardNumber;

  /**
   * Creates a credit card payment method.
   *
   * @param cardNumber the card number, not blank
   * @throws IllegalArgumentException if cardNumber is null or blank
   */
  public CreditCardPayment(String cardNumber) {
    if (cardNumber == null || cardNumber.isBlank()) {
      throw new IllegalArgumentException("Card number must not be blank");
    }
    this.cardNumber = cardNumber;
  }

  /**
   * Tries to pay by card. A card whose last 4 digits are 0000 is declined; any other card is
   * accepted. A declined card returns a failed result and never throws.
   *
   * @param amount the amount to pay, zero or more
   * @return a successful result, or a failed one with the message "Card declined"
   */
  @Override
  public PaymentResult pay(BigDecimal amount) {
    if (cardNumber.endsWith("0000")) {
      return new PaymentResult(false, amount, getMethodName(), "Card declined");
    }
    return new PaymentResult(true, amount, getMethodName(), "Paid by credit card");
  }

  /**
   * Returns the name of this payment method.
   *
   * @return "Credit card"
   */
  @Override
  public String getMethodName() {
    return "Credit card";
  }
}
