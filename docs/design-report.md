# EOPS Phase 1 – Design Report (D3)

Length when exported: 3 to 5 pages. Each person writes the section for their own classes in
this file. Elias puts the final version together and saves it as a PDF, `docs/design-report.pdf`.
**The PDF is what we hand in.** (Easy way: paste this text into Google Docs or Word, fix the
layout, then **File → Download → PDF**.)

Team: Sultan, Khalid, Yazan, Elias.

## 1. Overview and architecture
The Extensible Order Processing System (EOPS) is a Java console application that manages products, categories, orders, discounts, and simulated payments.

The system is divided into five packages:

- eops.product: Manages products and categories.
- eops.order: Manages orders, order items, and order status.
- eops.discount: Handles different types of discounts.
- eops.payment: Handles payment methods and payment results.
- eops.app: Connects all parts of the system and displays the results.

Each package has its own responsibility. The Main class connects the different components and demonstrates how the system works. It is also the only class that prints to the console.

This design makes the system easier to maintain and extend in the future.

## 2. Products and categories (eops.product)

**The four classes.** The `eops.product` package holds the shop's products and their categories. `Product` is one item the shop sells: it has an id, a name, a price and the id of the category it belongs to. `Category` is a group of products, such as "Books" or "Electronics", with an id and a name. `ProductCatalog` stores every product and finds one by its id, and `CategoryRegistry` keeps the ids of all registered categories, so the program can check that a category exists before a product is added to it. A product stores only its category's id, not the `Category` object itself, so the two classes stay independent of each other.

**Validation.** Every object checks its input when it is created, so an invalid product or category can never exist. The `Product` constructor throws an `IllegalArgumentException` if the id, name or category id is null or blank, or if the price is null or negative (a price of zero is allowed). `Category` rejects a null or blank id or name in the same way. `setPrice` repeats the price check, so a product cannot get a bad price later either. The two storage classes check their input too: `ProductCatalog` rejects a null product, a duplicate product id, and an unknown id in `getProduct`, `updatePrice` and `removeProduct`, while `CategoryRegistry` rejects a null category and a duplicate category id.

**Prices.** Prices are stored as `BigDecimal` rather than `double`, because a `double` cannot hold amounts like 0.10 exactly and small errors would build up in totals. Every price is rounded to two decimals with `RoundingMode.HALF_UP`, both in the constructor and in `setPrice`, so `getPrice()` always returns a value such as 10.01 (an input of 10.005 is rounded up). `ProductCatalog.updatePrice` simply finds the product with `getProduct` and calls `setPrice`, so it reuses both the "unknown id" check and the price check instead of repeating them. Changing a product's price does not change orders that already contain it, because each `OrderItem` saves the unit price at the moment the product was added (see section 3).

**Collections.** `ProductCatalog` keeps its products in a `Map<String, Product>` (a `HashMap`) with the product id as the key. Finding a product by id is then a direct lookup instead of a search through a list, and `containsKey` makes it easy to reject a duplicate id before `put` would silently replace the old product. `CategoryRegistry` only needs to know which category ids exist, so it uses a `Set<String>` (a `HashSet`): a set never holds the same value twice, and `add` returns `false` when the id is already there, which is exactly the duplicate check it needs. Neither class ever hands out its own collection: `getAllProducts`, `getProductsByCategory` and `getCategoryIds` return read-only copies made with `List.copyOf` and `Set.copyOf`, so code outside the class cannot add or remove items and skip the checks above. Section 6 compares these choices with the other collections in the project.

## 3. Orders (eops.order)

The `eops.order` package consists of `Order`, `OrderItem`, `OrderStatus`, and `OrderRepository`. Together, they handle the creation and management of orders throughout the system.

When a product is added using `addItem()`, we first check whether it already exists in the order. If it does, we increase its quantity instead of creating another item. Each `OrderItem` stores the original unit price so that any later price changes in the product catalog do not affect existing orders. We can also change quantities using `updateQuantity()` or remove products using `removeItem()`.

The `getTotal()` method calculates the total price of an individual item by multiplying its unit price by its quantity. The `getSubtotal()` method then adds up these amounts. Discounts are assigned using `applyDiscount()`, and `getFinalAmount()` calculates the final amount after subtracting the discount, making sure it never goes below zero. We used `BigDecimal` with `HALF_UP` rounding to keep monetary values at two decimal places.

Every order starts with the `CREATED` status. Through `setStatus()`, an order can move from `CREATED` to `PAID`, `PAYMENT_FAILED`, or `CANCELLED`. If a payment fails, the order can become `PAID`, remain `PAYMENT_FAILED` after another failed attempt, or become `CANCELLED`. Once an order is paid or cancelled, its status cannot be changed. We also added a private helper method, `requiredCreated()`, to make sure that items and discounts can only be modified while the order is in the `CREATED` state.

For storing orders, we used a `HashMap` in `OrderRepository`, with the order ID as the key. The `addOrder()` method checks for duplicate IDs, while `getOrder()` retrieves a specific order by its ID. Finally, both `getAllOrders()` and `getItems()` use `List.copyOf()` to prevent direct modification of the returned lists.

## 4. Discounts, payments and polymorphism (eops.discount, eops.payment)

The `eops.discount` and `eops.payment` packages are both built around one small interface each.
The rest of the system only ever talks to those interfaces, never to the classes behind them.

**The two interfaces.** `DiscountStrategy` has a single method,
`BigDecimal calculateDiscount(BigDecimal subtotal)`, which says how much to take off a subtotal.
It has two implementations. `PercentageDiscount` takes a percentage between 0 and 100 (for
example 10% of 100.00 is 10.00), and `FixedAmountDiscount` takes a fixed amount but never more
than the subtotal (150.00 off a 100.00 order is only 100.00 off). `PaymentMethod` has two methods,
`PaymentResult pay(BigDecimal amount)` and `String getMethodName()`. It also has two
implementations: `CreditCardPayment` and `BankTransferPayment`. Each payment returns a
`PaymentResult`, an object that cannot change after it is created and that holds whether the
payment went through, the amount, the method name and a short message.

**Polymorphism: one call, different behaviour.** `Order` stores its discount as a
`DiscountStrategy` field. In `getFinalAmount()` it calls `discount.calculateDiscount(subtotal)`
without knowing whether the object is a percentage or a fixed amount, and Java runs the right
version at run time. In the same way, `PaymentProcessor.process(order, method)` takes a
`PaymentMethod` and calls `method.pay(order.getFinalAmount())`. It never uses `instanceof` and
never checks which class it was given: it only reads `result.isSuccess()` and sets the order to
`PAID` or `PAYMENT_FAILED`. Because `DiscountStrategy` has only one method, a discount can even be
written on the spot as a lambda, for example `subtotal -> new BigDecimal("10.00")`, which is
useful for testing `Order` on its own.

Each class still checks its own input when it is created. `PercentageDiscount` rejects a percent
that is null, below 0 or above 100, `FixedAmountDiscount` rejects a null or negative amount, and
the two payment classes reject a blank card or account number. All of these throw
`IllegalArgumentException`, so a bad object can never be built. `PaymentProcessor` throws
`IllegalStateException` if the order is already `PAID` or `CANCELLED`, and it does this check
before calling `pay()`, so an order can never be paid twice. All amounts are `BigDecimal`, rounded
with `setScale(2, RoundingMode.HALF_UP)`.

**Why a failed payment does not throw.** A declined card or a rejected transfer is a normal,
expected result of trying to pay. It is not a programming mistake. So `pay()` returns a
`PaymentResult` with `success = false` and a message such as `"Card declined"` or
`"Transfer rejected"` (in our simulation, any number whose last 4 digits are `0000` fails). This
lets `PaymentProcessor` treat success and failure the same way: it sets the status from the result
and hands the result back, and `Main` prints it. The customer can then try again, because
`PAYMENT_FAILED` can still move to `PAID`. Exceptions are kept for real errors: bad input
(`IllegalArgumentException`) and an action that is not allowed in the order's current state
(`IllegalStateException`).

**Adding a digital wallet in Phase 2.** Because `PaymentProcessor` depends only on the
`PaymentMethod` interface, a new way to pay is one new class and nothing else changes:

```java
public class DigitalWalletPayment implements PaymentMethod {
  private final String walletId;

  public DigitalWalletPayment(String walletId) {
    if (walletId == null || walletId.isBlank()) {
      throw new IllegalArgumentException("Wallet id must not be blank");
    }
    this.walletId = walletId;
  }

  @Override
  public PaymentResult pay(BigDecimal amount) {
    // e.g. check the wallet balance; return success = false if it is too low
    return new PaymentResult(true, amount, getMethodName(), "Paid by digital wallet");
  }

  @Override
  public String getMethodName() {
    return "Digital wallet";
  }
}
```

`Main` would then call `processor.process(order, new DigitalWalletPayment("W1"))`.
`PaymentProcessor`, `Order` and the other payment classes stay exactly as they are. The system is
open for new payment methods but closed for changes to the code that already works (the
Open/Closed Principle). The same holds for discounts: a new rule such as "buy 2, get 1 free" would
be one more class that implements `DiscountStrategy`, and `Order` would not change.


## 5. Encapsulation and validation
Encapsulation is used to protect the internal data of the system. Fields are kept private and accessed through getters and controlled setters.

Validation is used to prevent incorrect data and operations. For example:

- Product prices cannot be negative or null.
- IDs cannot be empty.
- Duplicate IDs in repositories and catalogs are rejected.
- Order item quantities must be greater than zero.
- Order items and discounts can only be modified when the order status is CREATED.

IllegalArgumentException is used for invalid input, while IllegalStateException is used for operations that are not allowed in the current state.

Collections are returned as read-only copies to protect the internal collections from direct modification.

## 6. Use of collections

The project uses four collections, one in each class that stores many objects. The full table is also in [collections-table.md](collections-table.md) (D4).

| Collection | Class and field | What it stores | Why this collection | Main operations |
| --- | --- | --- | --- | --- |
| `Map<String, Product>` (`HashMap`) | `ProductCatalog.products` | Products by product id | Every product has a unique id and is always looked up by it, so we used a HashMap with the product id as the key. This finds a product directly instead of searching through all of them, and containsKey lets us reject a duplicate id before put would overwrite the old product. | put, get, containsKey, remove, values |
| `Set<String>` (`HashSet`) | `CategoryRegistry.categoryIds` | Registered category ids | We only need to know which category ids exist, and the same id must never be registered twice, so we used a HashSet. A set refuses duplicates by itself (add returns false when the id is already there), and contains checks quickly whether a category exists. | add, contains |
| `List<OrderItem>` (`ArrayList`) | `Order.items` | The lines of one order, in order added | We chose ArrayList because the number of items in an order can change. It keeps items in the order they were added and makes it easy to add, remove, and go through them. | add, remove, loop |
| `Map<String, Order>` (`HashMap`) | `OrderRepository.orders` | Orders by order id | Since every order has a unique ID, we used a HashMap to store orders by their IDs. This makes finding an order and checking for duplicates easier without having to search through every order. | put, get, containsKey, values |

**Why a `Map` and not a `List` for the product catalog?** With a `List`, finding a product by its id would mean looping through every product until the ids match, which gets slower as the catalog grows, and nothing would stop two products with the same id from being added. A `Map` uses the id as the key, so `get` finds the product directly and `containsKey` tells us at once whether the id is already taken. Since the catalog is almost always used to look up products by id, a `Map` fits that job better.

**Why a `Set` and not a `List` for category ids?** A `List` allows the same value more than once, so we would have to call `contains` before every `add` ourselves, and `contains` on a list checks every element one by one. A `HashSet` rejects duplicates by itself and its `contains` check is fast no matter how many categories there are. We never need the category ids in a particular order or by position, so a `Set` gives up nothing a `List` would offer.

## 7. Decisions on tricky cases
Some decisions were made to handle special cases in the system:

- When the same product is added to an order again, its quantity is increased.
- When a product price changes, existing order items keep their original unit price.
- Applying a new discount replaces the previous discount.
- Applying a null discount removes the current discount.
- The final order amount cannot be negative.
- If a payment fails, the customer can try again.
- Paid or cancelled orders cannot be paid again.
- Products with unknown categories are not added to the catalog by Main.
- BigDecimal is used for money calculations with two decimal places and HALF_UP rounding.

These decisions help prevent errors and make the system more consistent.
