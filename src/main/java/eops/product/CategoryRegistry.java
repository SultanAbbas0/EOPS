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
    // TODO(Sultan): throw IllegalArgumentException if category is null.
    // TODO(Sultan): categoryIds.add(...) returns false when the id is already there.
    //  In that case throw
    //  new IllegalArgumentException("Duplicate category id: " + category.getId()).
  }

  /**
   * Tells whether a category id is registered.
   *
   * @param categoryId the category id to look for
   * @return true if it is registered
   */
  public boolean exists(String categoryId) {
    // TODO(Sultan): return whether categoryIds contains categoryId.
    throw new UnsupportedOperationException("TODO");
  }

  /**
   * Returns all registered category ids.
   *
   * @return a read-only set of ids; empty if none are registered
   */
  public Set<String> getCategoryIds() {
    // TODO(Sultan): return Set.copyOf(categoryIds). Never return the field itself.
    throw new UnsupportedOperationException("TODO");
  }
}
