package eops.order;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Stores all orders and finds them by id.
 *
 * <p>Uses a {@code Map} from order id to order.
 *
 * <p>Owner: Khalid.
 */
public class OrderRepository {
  private final Map<String, Order> orders = new HashMap<>();

  /**
   * Stores a new order.
   *
   * @param order the order to store
   * @throws IllegalArgumentException if order is null or an order with the same id exists
   */
  public void addOrder(Order order) {
    // TODO(Khalid): throw IllegalArgumentException if order is null or its id is
    // already in
    // the map (message "Duplicate order id: " + order.getId()). Otherwise put it in
    // the map.
    if (order == null) {
      throw new IllegalArgumentException("Order can't be NULL!");
    }

    if (orders.containsKey(order.getId())) {
      throw new IllegalArgumentException("Duplicate Order : " + order.getId());
    }

    orders.put(order.getId(), order);
  }

  /**
   * Finds an order by its id.
   *
   * @param id the order id
   * @return the order with that id
   * @throws IllegalArgumentException if no order has that id
   */
  public Order getOrder(String id) {
    // TODO(Khalid): return orders.get(id), but if that is null throw
    // new IllegalArgumentException("Unknown order id: " + id).
    Order order = orders.get(id);

    if (order == null) {
      throw new IllegalArgumentException("Unknown Order id : " + id);
    }

    return order;
  }

  /**
   * Returns every stored order.
   *
   * @return a read-only list of orders; empty if there are none
   */
  public List<Order> getAllOrders() {
    // TODO(Khalid): return List.copyOf(orders.values()). Never return null.
    return List.copyOf(orders.values());
  }
}
