package eops.product;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * A product that the shop sells.
 *
 * <p>Owner: Sultan.
 */
public class Product {
  private final String id;
  private String name;
  private BigDecimal price;
  private String categoryId;

  /**
   * Creates a product.
   *
   * @param id unique product id, not blank
   * @param name product name, not blank
   * @param price price of one unit, zero or more
   * @param categoryId id of the category this product belongs to, not blank
   * @throws IllegalArgumentException if a text value is null or blank, or the price is null or
   *     negative
   */
  public Product(String id, String name, BigDecimal price, String categoryId) {
    if (id == null
        || id.isBlank()
        || name == null
        || name.isBlank()
        || categoryId == null
        || categoryId.isBlank()) {
      throw new IllegalArgumentException("Product id, name and categoryId must not be blank");
    }
    if (price == null || price.signum() < 0) {
      throw new IllegalArgumentException("Price must be zero or more");
    }
    this.id = id;
    this.name = name;
    this.price = price.setScale(2, RoundingMode.HALF_UP);
    this.categoryId = categoryId;
  }

  /** Returns the product id. */
  public String getId() {
    return id;
  }

  /** Returns the product name. */
  public String getName() {
    return name;
  }

  /** Returns the price of one unit, with 2 decimals. */
  public BigDecimal getPrice() {
    return price;
  }

  /** Returns the id of the category this product belongs to. */
  public String getCategoryId() {
    return categoryId;
  }

  /**
   * Changes the price of this product. Orders that already contain it keep their old price.
   *
   * @param price the new price, zero or more
   * @throws IllegalArgumentException if price is null or negative
   */
  public void setPrice(BigDecimal price) {
    if (price == null || price.signum() < 0) {
      throw new IllegalArgumentException("Price must be zero or more");
    }
    this.price = price.setScale(2, RoundingMode.HALF_UP);
  }
}
