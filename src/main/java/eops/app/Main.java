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

    // TODO(Elias): step 1. Create a CategoryRegistry and register at least 2 categories.
    // TODO(Elias): step 2. Create a ProductCatalog and add at least 3 products. Check
    //  registry.exists(categoryId) before adding each product.
    // TODO(Elias): step 3. Create an OrderRepository and an Order, and add the order to it.
    // TODO(Elias): step 4. Add several products to the order with different quantities.
    //  Print each item.
    // TODO(Elias): step 5. Print the subtotal.
    // TODO(Elias): step 6. Apply a PercentageDiscount and print the final amount. Then apply a
    //  FixedAmountDiscount (it replaces the first one) and print the final amount again.
    // TODO(Elias): step 7. Pay with a card ending in 0000 to show a failed payment, then pay
    //  again with a CreditCardPayment that works. Use a second order to show a
    //  BankTransferPayment. Use one PaymentProcessor for all payments.
    // TODO(Elias): step 8. Print every PaymentResult with printResult.
    // TODO(Elias): step 9. Look up a product with catalog.getProduct(id) and an order with
    //  repository.getOrder(id), and print them.
    // TODO(Elias): also show one rejected bad input, e.g. a negative price, by catching the
    //  IllegalArgumentException and printing its message.
    // Tip: IntelliJ adds the imports for you (Alt+Enter on a red class name).
  }

  /**
   * Prints one payment result on a single line.
   *
   * @param result the result to print
   */
  private static void printResult(PaymentResult result) {
    // TODO(Elias): print the method, amount, success or failure, and message.
  }
}
