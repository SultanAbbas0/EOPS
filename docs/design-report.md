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

<!-- TODO(Sultan): about half a page. Product, Category, ProductCatalog, CategoryRegistry.
How products are stored and found by id, how prices are validated and rounded,
why ProductCatalog uses a Map and CategoryRegistry uses a Set. -->

## 3. Orders (eops.order)

<!-- TODO(Khalid): about half a page. Order, OrderItem, OrderStatus, OrderRepository.
How items are added (same product adds quantity), why the unit price is saved in OrderItem,
how subtotal and final amount are worked out, the allowed status changes. -->

## 4. Discounts, payments and polymorphism (eops.discount, eops.payment)

<!-- TODO(Yazan): about 1 page. DiscountStrategy and PaymentMethod interfaces,
how Order and PaymentProcessor only use the interface (no instanceof),
why a failed payment returns success = false instead of throwing,
and how a DigitalWalletPayment could be added in Phase 2 without changing PaymentProcessor. -->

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

See [collections-table.md](collections-table.md) (D4).

<!-- TODO(Sultan): paste the final table here too (the PDF must contain it). -->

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
