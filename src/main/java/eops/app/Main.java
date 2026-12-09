
package eops.app;

import eops.discount.FixedAmountDiscount;
import eops.discount.PercentageDiscount;
import eops.order.Order;
import eops.order.OrderItem;
import eops.order.OrderRepository;
import eops.payment.BankTransferPayment;
import eops.payment.CreditCardPayment;
import eops.payment.PaymentProcessor;
import eops.payment.PaymentResult;
import eops.product.Category;
import eops.product.CategoryRegistry;
import eops.product.Product;
import eops.product.ProductCatalog;
import java.math.BigDecimal;
/**
 * Runs the Phase 1 demonstration in the console.
 * Connects products, orders, discounts and payments.
 *
 * Owner: Elias.
 */
public class Main {
/**
 * Runs the EOPS Phase 1 demo.
 *
 * @param args command-line arguments, not used
 */
  public static void main(String[] args) {

    System.out.println("EOPS Phase 1 demo");

    CategoryRegistry registry = new CategoryRegistry();

    registry.registerCategory(new Category("C1", "Books"));
    registry.registerCategory(new Category("C2", "Electronics"));

    ProductCatalog catalog = new ProductCatalog();

    Product p1 = new Product("P1", "Java Book", new BigDecimal("30.00"), "C1");
    Product p2 = new Product("P2", "Notebook", new BigDecimal("40.00"), "C1");
    Product p3 = new Product("P3", "Headphones", new BigDecimal("55.50"), "C2");

    Product[] products = {p1, p2, p3};

    for (Product product : products) {
      if (registry.exists(product.getCategoryId())) {
        catalog.addProduct(product);
        System.out.println("Added product: " + product.getName());
      } else {
        System.out.println("Unknown category: " + product.getCategoryId());
      }
    }

    OrderRepository repository = new OrderRepository();

    Order order = new Order("O1");
    repository.addOrder(order);

    order.addItem(p1, 2);
    order.addItem(p2, 1);

    System.out.println("\nOrder O1:");

    for (OrderItem item : order.getItems()) {
      System.out.println(
          item.getProductId() + " x" + item.getQuantity() + " = " + item.getTotal());
    }

    System.out.println("Subtotal: " + order.getSubtotal());

    order.applyDiscount(new PercentageDiscount(new BigDecimal("10")));

    System.out.println("After percentage discount: " + order.getFinalAmount());

    order.applyDiscount(new FixedAmountDiscount(new BigDecimal("15.00")));

    System.out.println("After fixed discount: " + order.getFinalAmount());

    PaymentProcessor processor = new PaymentProcessor();

    PaymentResult r1 =
        processor.process(order, new CreditCardPayment("4111111111110000"));

    System.out.println("\nStatus after failed payment: " + order.getStatus());

    PaymentResult r2 =
        processor.process(order, new CreditCardPayment("4111111111111111"));

    System.out.println("Status after successful payment: " + order.getStatus());

    Order order2 = new Order("O2");

    order2.addItem(p3, 1);
    repository.addOrder(order2);

    PaymentResult r3 =
        processor.process(order2, new BankTransferPayment("JO12345678"));

    System.out.println("\nPayment results:");

    printResult(r1);
    printResult(r2);
    printResult(r3);

    System.out.println("\nProduct lookup:");

    Product foundProduct = catalog.getProduct("P1");

    System.out.println(foundProduct.getName() + " " + foundProduct.getPrice());

    System.out.println("\nOrder lookup:");

    Order foundOrder = repository.getOrder("O1");

    System.out.println(foundOrder.getId() + " " + foundOrder.getStatus());

    System.out.println("\nBad input example:");

    try {
      new Product("P9", "Bad", new BigDecimal("-1.00"), "C1");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  /**
   * Prints one payment result on a single line.
   *
   * @param result the result to print
   */
  private static void printResult(PaymentResult result) {

    String status = result.isSuccess() ? "SUCCESS" : "FAILED";

    System.out.println(
        result.getMethod()
            + " | "
            + result.getAmount()
            + " | "
            + status
            + " | "
            + result.getMessage());
  }
}

