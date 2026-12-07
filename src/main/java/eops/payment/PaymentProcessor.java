package eops.payment;

import eops.order.Order;

/**
 * Pays for an order with any payment method.
 *
 * <p>It only uses the {@link PaymentMethod} interface and never checks which class it was given.
 * That is the polymorphism: a new payment method works here without any change.
 *
 * <p>Owner: Yazan.
 */
public class PaymentProcessor {

  /**
   * Tries to pay for an order and updates its status.
   *
   * @param order the order to pay for
   * @param method how to pay
   * @return the outcome of the payment attempt
   * @throws IllegalArgumentException if order or method is null
   * @throws IllegalStateException if the order is already PAID or CANCELLED
   */
  public PaymentResult process(Order order, PaymentMethod method) {
    // TODO(Yazan): throw IllegalArgumentException if order or method is null.
    // TODO(Yazan): throw IllegalStateException if order.getStatus() is PAID or CANCELLED.
    //  Do this before calling pay(), so nothing is paid twice.
    // TODO(Yazan): result = method.pay(order.getFinalAmount()), also when it is 0.00.
    //  If result.isSuccess() set the order to OrderStatus.PAID, otherwise PAYMENT_FAILED.
    //  Return the result. Do not use instanceof.
    //  Add "import eops.order.OrderStatus;" at the top when you use OrderStatus.
    throw new UnsupportedOperationException("TODO");
  }
}
