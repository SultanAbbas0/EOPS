package eops.product;

import java.util.HashSet;
import java.util.Set;

/**
 * Keeps the ids of all registered categories.
 *
 * <p>Uses a {@code Set} because a category id must never appear twice.
 *
 * <p>Owner: Sultan.
 */
public class CategoryRegistry {
  private final Set<String> categoryIds = new HashSet<>();

  /**
   * Registers a new category.
   *
   * @param category the category to register
   * @throws IllegalArgumentException if category is null or its id is already registered
   */
  public void registerCategory(Category category) {
    if (category == null) {
      throw new IllegalArgumentException("Category must not be null");
    }
    if (!categoryIds.add(category.getId())) {
      throw new IllegalArgumentException("Duplicate category id: " + category.getId());
    }
  }

  /**
   * Tells whether a category id is registered.
   *
   * @param categoryId the category id to look for
   * @return true if it is registered
   */
  public boolean exists(String categoryId) {
    return categoryIds.contains(categoryId);
  }

  /**
   * Returns all registered category ids.
   *
   * @return a read-only set of ids; empty if none are registered
   */
  public Set<String> getCategoryIds() {
    return Set.copyOf(categoryIds);
  }
}
