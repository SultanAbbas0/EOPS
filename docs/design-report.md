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
