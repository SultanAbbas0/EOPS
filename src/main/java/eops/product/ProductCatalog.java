package eops.product;

import java.math.BigDecimal;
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
    // TODO(Sultan): throw IllegalArgumentException("Product must not be null") if product is null.
    // TODO(Sultan): throw IllegalArgumentException if products already contains its id
    //  (products.containsKey(...)), message: "Duplicate product id: " + product.getId().
    //  Otherwise put it in the map.
  }

  /**
   * Finds a product by its id.
   *
   * @param id the product id
   * @return the product with that id
   * @throws IllegalArgumentException if no product has that id
   */
  public Product getProduct(String id) {
    // TODO(Sultan): return products.get(id), but if that is null throw
    //  new IllegalArgumentException("Unknown product id: " + id).
    throw new UnsupportedOperationException("TODO");
  }

  /**
   * Returns every product in the catalog.
   *
   * @return a read-only list of all products; empty if there are none
   */
  public List<Product> getAllProducts() {
    // TODO(Sultan): return List.copyOf(products.values()). Never return null.
    throw new UnsupportedOperationException("TODO");
  }

  /**
   * Changes the price of a product.
   *
   * @param id the product id
   * @param newPrice the new price, zero or more
   * @throws IllegalArgumentException if no product has that id, or the price is invalid
   */
  public void updatePrice(String id, BigDecimal newPrice) {
    // TODO(Sultan): find the product with getProduct(id), then call setPrice(newPrice) on it.
  }

  /**
   * Removes a product from the catalog.
   *
   * @param id the product id
   * @throws IllegalArgumentException if no product has that id
   */
  public void removeProduct(String id) {
    // TODO(Sultan): throw IllegalArgumentException if the id is not in the map,
    //  with the same message as getProduct ("Unknown product id: " + id); otherwise remove it.
  }

  /**
   * Returns the products in one category.
   *
   * @param categoryId the category id
   * @return a read-only list of the products in that category; empty if there are none or the
   *     category is unknown
   */
  public List<Product> getProductsByCategory(String categoryId) {
    // TODO(Sultan): loop over products.values(), keep the ones whose getCategoryId() equals
    //  categoryId, and return them as List.copyOf(...). Never return null.
    throw new UnsupportedOperationException("TODO");
  }
}
