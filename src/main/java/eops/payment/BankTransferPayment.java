package eops.payment;

import java.math.BigDecimal;

/**
 * A simulated bank transfer payment.
 *
 * <p>Team rule for the demo: an account number ending in 0000 always fails; any other account
 * succeeds.
 *
 * <p>Owner: Yazan.
 */
public class BankTransferPayment implements PaymentMethod {
  private final String accountNumber;

  /**
   * Creates a bank transfer payment method.
   *
   * @param accountNumber the bank account number, not blank
   * @throws IllegalArgumentException if accountNumber is null or blank
   */
  public BankTransferPayment(String accountNumber) {
    if (accountNumber == null || accountNumber.isBlank()) {
      throw new IllegalArgumentException("Account number must not be blank");
    }
    this.accountNumber = accountNumber;
  }

  /**
   * Tries to pay by bank transfer. An account whose last 4 digits are 0000 is rejected; any other
   * account is accepted. A rejected transfer returns a failed result and never throws.
   *
   * @param amount the amount to pay, zero or more
   * @return a successful result, or a failed one with the message "Transfer rejected"
   */
  @Override
  public PaymentResult pay(BigDecimal amount) {
    if (accountNumber.endsWith("0000")) {
      return new PaymentResult(false, amount, getMethodName(), "Transfer rejected");
    }
    return new PaymentResult(true, amount, getMethodName(), "Paid by bank transfer");
  }

  /**
   * Returns the name of this payment method.
   *
   * @return "Bank transfer"
   */
  @Override
  public String getMethodName() {
    return "Bank transfer";
  }
}
