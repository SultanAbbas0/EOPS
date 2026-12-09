package eops.product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Stores the shop's products and finds them by id.
 *
 * <p>Uses a {@code Map} from product id to product, so finding a product by id is instant and each
 * id appears only once.
 *
 * <p>Owner: Sultan.
 */
public class ProductCatalog {
  private final Map<String, Product> products = new HashMap<>();

  /**
   * Adds a product to the catalog.
   *
   * @param product the product to add
   * @throws IllegalArgumentException if product is null or a product with the same id exists
   */
  public void addProduct(Product product) {
    if (product == null) {
      throw new IllegalArgumentException("Product must not be null");
    }
    if (products.containsKey(product.getId())) {
      throw new IllegalArgumentException("Duplicate product id: " + product.getId());
    }
    products.put(product.getId(), product);
  }

  /**
   * Finds a product by its id.
   *
   * @param id the product id
   * @return the product with that id
   * @throws IllegalArgumentException if no product has that id
   */
  public Product getProduct(String id) {
    Product product = products.get(id);
    if (product == null) {
      throw new IllegalArgumentException("Unknown product id: " + id);
    }
    return product;
  }

  /**
   * Returns every product in the catalog.
   *
   * @return a read-only list of all products; empty if there are none
   */
  public List<Product> getAllProducts() {
    return List.copyOf(products.values());
  }

  /**
   * Changes the price of a product.
   *
   * @param id the product id
   * @param newPrice the new price, zero or more
   * @throws IllegalArgumentException if no product has that id, or the price is invalid
   */
  public void updatePrice(String id, BigDecimal newPrice) {
    getProduct(id).setPrice(newPrice);
  }

  /**
   * Removes a product from the catalog.
   *
   * @param id the product id
   * @throws IllegalArgumentException if no product has that id
   */
  public void removeProduct(String id) {
    if (!products.containsKey(id)) {
      throw new IllegalArgumentException("Unknown product id: " + id);
    }
    products.remove(id);
  }

  /**
   * Returns the products in one category.
   *
   * @param categoryId the category id
   * @return a read-only list of the products in that category; empty if there are none or the
   *     category is unknown
   */
  public List<Product> getProductsByCategory(String categoryId) {
    List<Product> result = new ArrayList<>();
    for (Product product : products.values()) {
      if (product.getCategoryId().equals(categoryId)) {
        result.add(product);
      }
    }
    return List.copyOf(result);
  }
}
