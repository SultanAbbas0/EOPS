# EOPS Phase 1 – Design Report (D3)

Length when exported: 3 to 5 pages. Each person writes the section for their own classes in
this file. Elias puts the final version together and saves it as a PDF, `docs/design-report.pdf`.
**The PDF is what we hand in.** (Easy way: paste this text into Google Docs or Word, fix the
layout, then **File → Download → PDF**.)

Team: Sultan, Khalid, Yazan, Elias.

## 1. Overview and architecture

<!-- TODO(Elias): about half a page. What EOPS does, the 5 packages
(eops.product, eops.order, eops.discount, eops.payment, eops.app) and what each one is for.
Say that only eops.app prints, and that the other packages hold the logic. -->

## 2. Products and categories (eops.product)

<!-- TODO(Sultan): about half a page. Product, Category, ProductCatalog, CategoryRegistry.
How products are stored and found by id, how prices are validated and rounded,
why ProductCatalog uses a Map and CategoryRegistry uses a Set. -->

## 3. Orders (eops.order)

<!-- TODO(Khalid): about half a page. Order, OrderItem, OrderStatus, OrderRepository.
How items are added (same product adds quantity), why the unit price is saved in OrderItem,
how subtotal and final amount are worked out, the allowed status changes. -->

The `eops.order` package consists of `Order`, `OrderItem`, `OrderStatus`, and `OrderRepository`. Together, they handle the creation and management of orders throughout the system.

When a product is added using `addItem()`, we first check whether it already exists in the order. If it does, we increase its quantity instead of creating another item. Each `OrderItem` stores the original unit price so that any later price changes in the product catalog do not affect existing orders. We can also change quantities using `updateQuantity()` or remove products using `removeItem()`.

The `getTotal()` method calculates the total price of an individual item by multiplying its unit price by its quantity. The `getSubtotal()` method then adds up these amounts. Discounts are assigned using `applyDiscount()`, and `getFinalAmount()` calculates the final amount after subtracting the discount, making sure it never goes below zero. We used `BigDecimal` with `HALF_UP` rounding to keep monetary values at two decimal places.

Every order starts with the `CREATED` status. Through `setStatus()`, an order can move from `CREATED` to `PAID`, `PAYMENT_FAILED`, or `CANCELLED`. If a payment fails, the order can become `PAID`, remain `PAYMENT_FAILED` after another failed attempt, or become `CANCELLED`. Once an order is paid or cancelled, its status cannot be changed. We also added a private helper method, `requiredCreated()`, to make sure that items and discounts can only be modified while the order is in the `CREATED` state.

For storing orders, we used a `HashMap` in `OrderRepository`, with the order ID as the key. The `addOrder()` method checks for duplicate IDs, while `getOrder()` retrieves a specific order by its ID. Finally, both `getAllOrders()` and `getItems()` use `List.copyOf()` to prevent direct modification of the returned lists.

## 4. Discounts, payments and polymorphism (eops.discount, eops.payment)

<!-- TODO(Yazan): about 1 page. DiscountStrategy and PaymentMethod interfaces,
how Order and PaymentProcessor only use the interface (no instanceof),
why a failed payment returns success = false instead of throwing,
and how a DigitalWalletPayment could be added in Phase 2 without changing PaymentProcessor. -->


## 5. Encapsulation and validation

<!-- TODO(Elias): about half a page. Private fields, getters, final fields,
returning List.copyOf / Set.copyOf instead of the real collection,
IllegalArgumentException for bad input and IllegalStateException for a wrong order state. -->

## 6. Use of collections

See [collections-table.md](collections-table.md) (D4).

<!-- TODO(Sultan): paste the final table here too (the PDF must contain it). -->

## 7. Decisions on tricky cases

<!-- TODO(Elias): copy the team's decisions from the README section "Team rules for the code"
(rounding, exceptions, status changes, discounts replace and are capped, 0000 fails, ...)
and write one sentence on why we chose each. -->
