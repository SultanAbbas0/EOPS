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
    // TODO(Yazan): throw IllegalArgumentException if cardNumber is null or blank.
    //  Any other text is accepted: no length or digit check.
    //  This is bad input, checked once here. It is NOT a declined payment: a declined
    //  payment happens later in pay() and never throws.
    this.cardNumber = cardNumber;
  }

  @Override
  public PaymentResult pay(BigDecimal amount) {
    // TODO(Yazan): if cardNumber.endsWith("0000") (its last 4 digits), return
    //  new PaymentResult(false, amount, getMethodName(), "Card declined").
    //  Otherwise return a successful result with a message like "Paid by credit card".
    //  Never throw for a declined card.
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public String getMethodName() {
    return "Credit card";
  }
}
