package eops.order;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * One product line in an order: which product, how many, and the price per unit.
 *
 * <p>The unit price is saved when the item is created, so later price changes in the catalog do not
 * change orders that already exist.
 *
 * <p>Owner: Khalid.
 */
public class OrderItem {
  private final String productId;
  private int quantity;
  private final BigDecimal unitPrice;

  /**
   * Creates an order item.
   *
   * @param productId id of the product, not blank
   * @param quantity how many units, more than 0
   * @param unitPrice price of one unit at the time of ordering, zero or more
   * @throws IllegalArgumentException if productId is blank, quantity is 0 or less, or unitPrice is
   *     null or negative
   */
  public OrderItem(String productId, int quantity, BigDecimal unitPrice) {
    // TODO(Khalid): throw IllegalArgumentException if productId is null or blank,
    // quantity is 0 or less, or unitPrice is null or negative.
    if (productId == null || productId.isBlank()) {
      throw new IllegalArgumentException("Order Item productId cant be blank!");
    }

    if (quantity <= 0) {
      throw new IllegalArgumentException("Invalid quantity for product " + productId + "!");
    }

    if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("Invalid price for Product " + productId + "!");
    }

    this.productId = productId;
    this.quantity = quantity;
    this.unitPrice = unitPrice.setScale(2, RoundingMode.HALF_UP);
  }

  /** Returns the product id. */
  public String getProductId() {
    return productId;
  }

  /** Returns how many units are ordered. */
  public int getQuantity() {
    return quantity;
  }

  /** Returns the price of one unit, saved when the item was created. */
  public BigDecimal getUnitPrice() {
    return unitPrice;
  }

  /**
   * Changes how many units are ordered.
   *
   * @param quantity the new quantity, more than 0
   * @throws IllegalArgumentException if quantity is 0 or less
   */
  public void setQuantity(int quantity) {
    // TODO(Khalid): throw IllegalArgumentException if quantity is 0 or less,
    // otherwise store it.
    if (quantity <= 0) {
      throw new IllegalArgumentException("Invalid quantity for product " + productId + "!");
    }
    this.quantity = quantity;
  }

  /**
   * Returns the total for this line: unit price times quantity.
   *
   * @return the line total, rounded to 2 decimals
   */
  public BigDecimal getTotal() {
    // TODO(Khalid): return unitPrice.multiply(BigDecimal.valueOf(quantity))
    // rounded with setScale(2, RoundingMode.HALF_UP).
    return unitPrice.multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
  }
}
