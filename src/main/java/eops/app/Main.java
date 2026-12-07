package eops.app;

import eops.payment.PaymentResult;

/**
 * Runs the Phase 1 demonstration in the console. This is the only class that prints.
 *
 * <p>Run it with: {@code mvn -q compile exec:java}
 *
 * <p>Owner: Elias.
 */
public class Main {

  /**
   * Runs the demo.
   *
   * @param args not used
   */
  public static void main(String[] args) {
    System.out.println("EOPS Phase 1 demo");

    // Sample data you can use (any values work, these keep the numbers easy to check):
    //  Categories: new Category("C1", "Books"), new Category("C2", "Electronics")
    //  Products:   new Product("P1", "Java Book", new BigDecimal("30.00"), "C1")
    //              new Product("P2", "Notebook", new BigDecimal("40.00"), "C1")
    //              new Product("P3", "Headphones", new BigDecimal("55.50"), "C2")
    //  Order "O1": 2 x P1 + 1 x P2 -> subtotal 100.00
    //  Discounts:  new PercentageDiscount(new BigDecimal("10")) -> final 90.00
    //              new FixedAmountDiscount(new BigDecimal("15.00")) -> final 85.00
    //  Method names of every class: README section "The names we use".

    // TODO(Elias): step 1. Create a CategoryRegistry and register at least 2 categories.
    // TODO(Elias): step 2. Create a ProductCatalog and add at least 3 products. Check
    //  registry.exists(categoryId) before adding each product. If it is false, print a message
    //  and skip that product (with the sample data it is always true).
    // TODO(Elias): step 3. Create an OrderRepository and an Order "O1", and add the order to it.
    // TODO(Elias): step 4. Add several products to the order with different quantities.
    //  Print each item of order.getItems() with its getters, for example:
    //  item.getProductId() + " x" + item.getQuantity() + " = " + item.getTotal()
    // TODO(Elias): step 5. Print the subtotal.
    // TODO(Elias): step 6. Apply a PercentageDiscount and print the final amount. Then apply a
    //  FixedAmountDiscount (it replaces the first one) and print the final amount again.
    // TODO(Elias): step 7. Make one PaymentProcessor and always pay through it:
    //  processor.process(order, new CreditCardPayment("4111111111110000"))
    //  (do not call pay() yourself; process() also updates the order status).
    //  Keep each result in a variable for step 8: r1 = the failed card (a), r2 = the working
    //  card (b), r3 = the bank transfer (c). E.g. PaymentResult r1 = processor.process(...);
    //  a) Card whose last 4 digits are 0000 -> fails, order becomes PAYMENT_FAILED.
    //  b) Pay the SAME order again with a working card, e.g. "4111111111111111" -> PAID.
    //     (Retrying after PAYMENT_FAILED is allowed.)
    //  c) Create a second order "O2" with 1 x P3 (subtotal 55.50), add it to the repository,
    //     and pay it with new BankTransferPayment("JO12345678").
    // TODO(Elias): step 8. Print every PaymentResult: printResult(r1), printResult(r2),
    //  printResult(r3).
    // TODO(Elias): step 9. Look up a product with catalog.getProduct(id) and an order with
    //  repository.getOrder(id), and print them with their getters, for example
    //  product.getName() + " " + product.getPrice() and order.getId() + " " + order.getStatus().
    // TODO(Elias): also show one rejected bad input, e.g. new Product("P9", "Bad",
    //  new BigDecimal("-1.00"), "C1") (Product's constructor rejects it), by catching the
    //  IllegalArgumentException and printing its message.
    // Tip: a step that uses a method nobody has written yet stops with
    //  UnsupportedOperationException("TODO"). Write all steps now, and put the ones that crash
    //  in comments (/* ... */) until that teammate's code is merged into main. Get it with
    //  git pull origin main. By Tue 8 Dec everything is merged, so the final demo has no step
    //  left in comments.
    // Tip: when a class name is red, click it and press Alt+Enter (IntelliJ) or Ctrl+.
    //  (VS Code / Codespaces) to add the import.
  }

  /**
   * Prints one payment result on a single line.
   *
   * @param result the result to print
   */
  private static void printResult(PaymentResult result) {
    // TODO(Elias): print the method, amount, success or failure, and message on one line,
    //  for example: "Credit card | 85.00 | FAILED | Card declined" (that is r1 with the sample
    //  data; r2 is the same with SUCCESS, r3 is "Bank transfer | 55.50 | SUCCESS | ...").
    //  Use result.getMethod(), getAmount(), isSuccess() and getMessage().
  }
}
