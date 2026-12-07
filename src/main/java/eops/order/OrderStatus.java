package eops.order;

/**
 * The states an order can be in.
 *
 * <p>Allowed changes: CREATED can go to PAID, PAYMENT_FAILED or CANCELLED. PAYMENT_FAILED can go to
 * PAID, PAYMENT_FAILED or CANCELLED. PAID and CANCELLED are final.
 *
 * <p>Owner: Khalid.
 */
public enum OrderStatus {
  /** A new order. Items and the discount can still change. */
  CREATED,
  /** The order was paid. Final. */
  PAID,
  /** A payment attempt failed. The customer can try to pay again. */
  PAYMENT_FAILED,
  /** The order was cancelled. Final. */
  CANCELLED
}
