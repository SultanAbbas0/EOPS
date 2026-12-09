package eops.payment;

import eops.order.Order;
import eops.order.OrderStatus;

/**
 * Pays for an order with any payment method.
 *
 * <p>It only uses the {@link PaymentMethod} interface and never checks which class it was given.
 * That is the polymorphism: a new payment method works here without any change.
 *
 * <p>Owner: Yazan.
 */
public class PaymentProcessor {

  /** Creates a payment processor. It keeps no state, so one processor can pay many orders. */
  public PaymentProcessor() {}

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
    if (order == null) {
      throw new IllegalArgumentException("Order must not be null");
    }
    if (method == null) {
      throw new IllegalArgumentException("Payment method must not be null");
    }
    OrderStatus status = order.getStatus();
    if (status == OrderStatus.PAID || status == OrderStatus.CANCELLED) {
      throw new IllegalStateException("Order " + order.getId() + " is already " + status);
    }
    PaymentResult result = method.pay(order.getFinalAmount());
    order.setStatus(result.isSuccess() ? OrderStatus.PAID : OrderStatus.PAYMENT_FAILED);
    return result;
  }
}
