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
    // TODO(Yazan): throw IllegalArgumentException if accountNumber is null or blank.
    //  Any other text is accepted: no length or digit check.
    //  This is bad input, checked once here. It is NOT a rejected transfer: a rejected
    //  transfer happens later in pay() and never throws.
    this.accountNumber = accountNumber;
  }

  @Override
  public PaymentResult pay(BigDecimal amount) {
    // TODO(Yazan): if accountNumber.endsWith("0000"), return a failed PaymentResult with a
    //  message like "Transfer rejected". Otherwise return a successful result.
    //  Never throw for a rejected transfer.
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public String getMethodName() {
    return "Bank transfer";
  }
}
