package eops.order;

import eops.discount.DiscountStrategy;
import eops.product.Product;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * A customer order: a list of items, a status, and at most one discount.
 *
 * <p>Items and the discount can only change while the status is CREATED.
 *
 * <p>Example: 2 x 30.00 + 1 x 40.00 gives a subtotal of 100.00. With a 10% discount the final
 * amount is 90.00. If a fixed 150.00 discount is applied after that, it replaces the 10% one
 * (discounts never stack), it is capped at the subtotal (100.00 off), and the final amount is 0.00.
 *
 * <p>Owner: Khalid.
 */
public class Order {
  private final String id;
  private final List<OrderItem> items = new ArrayList<>();
  private final LocalDateTime createdAt = LocalDateTime.now();
  private OrderStatus status = OrderStatus.CREATED;
  private DiscountStrategy discount;

  /**
   * Creates an empty order with status CREATED.
   *
   * @param id unique order id, not blank
   * @throws IllegalArgumentException if id is null or blank
   */
  public Order(String id) {
    if (id == null || id.isBlank()) {
      throw new IllegalArgumentException("Order ID cant be blank!");
    }
    this.id = id;
  }

  /** Returns the order id. */
  public String getId() {
    return id;
  }

  /**
   * Adds a product to the order. If the product is already in the order, its quantity goes up
   * instead of adding a second line.
   *
   * @param product the product to add
   * @param quantity how many units, more than 0
   * @throws IllegalArgumentException if product is null or quantity is 0 or less
   * @throws IllegalStateException if the order is no longer CREATED
   */
  public void addItem(Product product, int quantity) {
    requiredCreated();
    if (product == null) {
      throw new IllegalArgumentException("Product can't be NULL!");
    }

    if (quantity <= 0) {
      throw new IllegalArgumentException("Invaid quantity for product " + product.getId() + "!");
    }
    for (OrderItem item : items) {
      if (item.getProductId().equals(product.getId())) {
        item.setQuantity(item.getQuantity() + quantity);
        return;
      }
    }
    items.add(new OrderItem(product.getId(), quantity, product.getPrice()));
  }

  /**
   * Changes the quantity of a product already in the order.
   *
   * @param productId id of the product
   * @param quantity the new quantity, more than 0
   * @throws IllegalArgumentException if the product is not in the order or quantity is invalid
   * @throws IllegalStateException if the order is no longer CREATED
   */
  public void updateQuantity(String productId, int quantity) {
    for (OrderItem item : items) {
      if (item.getProductId().equals(productId)) {
        item.setQuantity(quantity);
        return;
      }
    }

    throw new IllegalArgumentException("Product ID " + productId + " was NOT found!");
  }

  /**
   * Removes a product from the order.
   *
   * @param productId id of the product
   * @throws IllegalArgumentException if the product is not in the order
   * @throws IllegalStateException if the order is no longer CREATED
   */
  public void removeItem(String productId) {
    for (int i = 0; i < items.size(); i++) {
      if (items.get(i).getProductId().equals(productId)) {
        items.remove(i);
        return;
      }
    }
    // Throw IllegalArgumentException if there is none.
    throw new IllegalArgumentException("Product ID " + productId + " was NOT found!");
  }

  /**
   * Returns the items in the order, in the order they were added.
   *
   * @return a read-only list of items; empty if there are none
   */
  public List<OrderItem> getItems() {
    return List.copyOf(items);
  }

  /**
   * Returns the sum of all item totals, before any discount.
   *
   * @return the subtotal, rounded to 2 decimals; 0.00 for an empty order
   */
  public BigDecimal getSubtotal() {
    BigDecimal subTotal = BigDecimal.ZERO;

    for (OrderItem item : items) {
      subTotal = subTotal.add(item.getTotal());
    }

    // return it with setScale(2, RoundingMode.HALF_UP).
    return subTotal.setScale(2, RoundingMode.HALF_UP);
  }

  /**
   * Sets the discount for this order, replacing any earlier one. Discounts never stack.
   *
   * @param discount the discount to use, or null to remove the discount
   * @throws IllegalStateException if the order is no longer CREATED
   */
  public void applyDiscount(DiscountStrategy discount) {
    requiredCreated();

    this.discount = discount;
  }

  /**
   * Returns what the customer pays: subtotal minus discount, never below 0.
   *
   * @return the final amount, rounded to 2 decimals
   */
  public BigDecimal getFinalAmount() {
    BigDecimal subTotal = getSubtotal();
    if (discount == null) {
      return subTotal;
    }

    BigDecimal Total = subTotal.subtract(discount.calculateDiscount(subTotal));

    // If the result is below 0 use 0. Return it with setScale(2,
    // RoundingMode.HALF_UP).
    if (Total.compareTo(BigDecimal.ZERO) < 0) {
      Total = BigDecimal.ZERO;
    }

    return Total.setScale(2, RoundingMode.HALF_UP);
  }

  /** Returns the current status. */
  public OrderStatus getStatus() {
    return status;
  }

  /**
   * Changes the status. Only the changes listed in {@link OrderStatus} are allowed.
   *
   * @param status the new status
   * @throws IllegalArgumentException if status is null
   * @throws IllegalStateException if the change is not allowed, for example PAID to CREATED
   */
  public void setStatus(OrderStatus status) {
    if (status == null) {
      throw new IllegalArgumentException("Order status can't be NULL!");
    }
    if (this.status == OrderStatus.PAID
        || this.status == OrderStatus.CANCELLED
        || status == OrderStatus.CREATED) {
      throw new IllegalStateException("Invalid status transition for Order ID " + id + "!");
    }

    this.status = status;
  }

  /** Returns the date and time the order was created. */
  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  /**
   * Checks that items and the discount may still be changed.
   *
   * @throws IllegalStateException if the order is no longer in the CREATED status
   */
  private void requiredCreated() {
    if (status != OrderStatus.CREATED) {
      throw new IllegalStateException(
          "Order ID : " + id + " is now required and can only be changed in CREATED status!");
    }
  }
}
