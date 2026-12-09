package eops.product;

/**
 * A product category, such as "Books" or "Electronics".
 *
 * <p>Owner: Sultan.
 */
public class Category {
  private final String id;
  private final String name;

  /**
   * Creates a category.
   *
   * @param id unique category id, not blank
   * @param name category name, not blank
   * @throws IllegalArgumentException if id or name is null or blank
   */
  public Category(String id, String name) {
    if (id == null || id.isBlank() || name == null || name.isBlank()) {
      throw new IllegalArgumentException("Category id and name must not be blank");
    }

    this.id = id;
    this.name = name;
  }

  /** Returns the category id. */
  public String getId() {
    return id;
  }

  /** Returns the category name. */
  public String getName() {
    return name;
  }
}
