# UML class diagram (D2)

Owner: Khalid.

The class diagram of the 16 classes and interfaces in the `product`, `order`, `discount` and
`payment` packages (the whole team's), drawn in draw.io
(https://app.diagrams.net). It shows every field and method, the "implements" arrows for
`DiscountStrategy` and `PaymentMethod`, and which class holds which (`ProductCatalog` holds
`Product`s, `Order` holds `OrderItem`s, `OrderRepository` holds `Order`s).

Files:
- `EOPS-ClassDiagram.drawio`: the editable file (open it in draw.io)
- `EOPS-ClassDiagram.png`: the picture that goes in the report

If you change the `.drawio` file, export it again over the `.png` (draw.io: **File → Export as →
PNG**), so the two always match.
