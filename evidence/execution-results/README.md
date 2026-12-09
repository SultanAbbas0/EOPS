# Proof the demo runs (D6)

Owner: Elias.

[`phase1-demo-output.txt`](phase1-demo-output.txt) is the console output of the Phase 1 demo
(`eops.app.Main`), run on the merged `main` branch with Java 21 on 9 Dec 2026. It shows products
being added, an order with a subtotal and two discounts, a failed then a successful card payment,
a bank transfer, a product and an order found by id, and one rejected bad input.

To produce it again, run this from the EOPS folder (where `pom.xml` is):

    mvn -q compile exec:java > evidence/execution-results/phase1-demo-output.txt

In Windows PowerShell use instead:

    mvn -q compile exec:java | Out-File -Encoding utf8 evidence/execution-results/phase1-demo-output.txt
