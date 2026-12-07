# EOPS – Extensible Order Processing System

PSUT Software Construction, Fall 2026/27. A Java console program that manages products and
categories, builds customer orders, applies discounts and simulates payments.

Team: **Sultan, Khalid, Yazan, Elias**

| Package | Classes | Owner |
| --- | --- | --- |
| `eops.product` | `Product`, `Category`, `ProductCatalog`, `CategoryRegistry` | Sultan |
| `eops.order` | `Order`, `OrderItem`, `OrderStatus`, `OrderRepository` | Khalid |
| `eops.discount` | `DiscountStrategy`, `PercentageDiscount`, `FixedAmountDiscount` | Yazan |
| `eops.payment` | `PaymentMethod`, `PaymentResult`, `CreditCardPayment`, `BankTransferPayment`, `PaymentProcessor` | Yazan |
| `eops.app` | `Main` (the demo, the only class that prints) | Elias |

All 17 files already exist with the agreed names. Your job is to replace every
`// TODO(<your name>)` in your files with working code.

## Deadlines (Phase 1)

| Date | What |
| --- | --- |
| Mon 7 Dec | Classes written, pull request opened |
| Tue 8 Dec | Everything merged into `main`, the demo runs |
| Wed 9 Dec | Documents done (UML, report, collections table, README, demo output) |
| **Thu 10 Dec** | **Submit Phase 1** |

## Set up (once)

Everyone uses **Java 21** and **Maven 3.9**. The build stops with a message if you use another
Java version. Pick one option.

### Option A – GitHub Codespaces (nothing to install, recommended)

1. Open the repository on GitHub.
2. Click **Code → Codespaces → Create codespace on main**.
3. Wait 2–3 minutes. VS Code opens in the browser with Java 21, Maven and the Java extensions
   ready, configured from `.devcontainer/devcontainer.json`.

Every GitHub account gets free Codespaces hours each month. Stop the codespace when you finish
(**Code → Codespaces → … → Stop**) so it does not use your hours.

### Option B – IntelliJ IDEA on your laptop

1. Install **IntelliJ IDEA Community** (or Ultimate, free with your university email).
2. **File → New → Project from Version Control**, paste the repository URL, sign in to GitHub.
3. When IntelliJ asks for a JDK: **Download JDK → version 21 → Eclipse Temurin**.
4. IntelliJ sees `pom.xml` and loads the project. Maven is built into IntelliJ.
5. Google Java Style: download
   [intellij-java-google-style.xml](https://raw.githubusercontent.com/google/styleguide/gh-pages/intellij-java-google-style.xml),
   then **Settings → Editor → Code Style → ⚙ → Import Scheme → IntelliJ IDEA code style XML**.
   Format a file with **Ctrl+Alt+L**.

(VS Code with the "Dev Containers" extension and Docker also works: open the folder and click
**Reopen in Container**.)

## Daily workflow

Each person works on their own branch: `sultan`, `khalid`, `yazan`, `elias`.

```bash
git switch sultan          # your branch (use your own name)
git pull                   # get the latest version of your branch
# ...write code, fill your TODOs...
git add .
git commit -m "Implement ProductCatalog"
git push
```

Get your teammates' finished work from `main` into your branch:

```bash
git switch sultan
git pull origin main
```

When your classes are done, open a **pull request** from your branch into `main` on GitHub.
Reviews: **Sultan ↔ Khalid**, **Yazan ↔ Elias**. Sultan merges into `main`.

Rules GitHub enforces:

- Nobody can push to `main` directly. Code reaches `main` only through a pull request that
  **Sultan approves** (he is the code owner in `.github/CODEOWNERS`).
- If you push new commits after Sultan approves, he has to approve again.
- No branch can be deleted or force-pushed, so nobody can wipe anyone's work.
- Push only to **your own** branch. To change someone else's code, ask them or open a pull
  request into their branch.

Every push is built on GitHub (the **Actions** tab). A green tick means it compiles.

## Commands

| What | Command |
| --- | --- |
| Compile | `mvn compile` |
| Run the demo | `mvn -q compile exec:java` |
| Run the tests (Phase 2) | `mvn test` |
| Format all code in Google Java Style | `mvn spotless:apply` |
| Check the style only | `mvn spotless:check` |

In IntelliJ you can also right-click `Main.java` → **Run 'Main.main()'**.

## Finding your TODOs

- IntelliJ: **View → Tool Windows → TODO**.
- VS Code / Codespaces: the **Todo Tree** icon in the left bar.
- Anywhere: search for `TODO(Sultan)`, `TODO(Khalid)`, `TODO(Yazan)` or `TODO(Elias)`.

A method that still says `throw new UnsupportedOperationException("TODO")` is not written yet.
Delete that line when you write the real code.

## Team rules for the code

- Money is `BigDecimal`, always rounded with `setScale(2, RoundingMode.HALF_UP)`.
- Bad input (null, blank, negative, unknown id): throw `IllegalArgumentException`.
- An action not allowed in the order's current status: throw `IllegalStateException`.
- Order status: `CREATED → PAID | PAYMENT_FAILED | CANCELLED`, `PAYMENT_FAILED → PAID | PAYMENT_FAILED | CANCELLED`.
  `PAID` and `CANCELLED` are final.
- Adding a product that is already in the order adds to its quantity.
- An order has at most one discount; a new one replaces the old one. A discount never takes the
  total below 0.
- A card or account number ending in `0000` fails. A failed payment returns `success = false`
  and does not throw.
- Methods that return a list or set return `List.copyOf(...)` / `Set.copyOf(...)`, never `null`.
- Only `eops.app.Main` prints to the console.
- Javadoc on every public class and method. Google Java Style.

## Project layout

```text
EOPS/
├── pom.xml                         build file (Java 21, JUnit 5, style plugin)
├── src/main/java/eops/
│   ├── product/                    Sultan
│   ├── order/                      Khalid
│   ├── discount/                   Yazan
│   ├── payment/                    Yazan
│   └── app/Main.java               Elias
├── src/test/java/eops/             JUnit tests (Phase 2)
├── docs/
│   ├── design-report.md            D3 design report
│   ├── collections-table.md        D4 collection usage table
│   └── uml/                        D2 class diagram
├── evidence/execution-results/     D6 demo output
├── .devcontainer/                  shared Codespaces / Dev Container setup
└── .github/                        build check and pull request checklist
```

## Phase 1 deliverables

| No. | What | Where | Owner |
| --- | --- | --- | --- |
| D1 | Java code that compiles and runs | `src/main/java` | Everyone |
| D2 | UML class diagram | `docs/uml/` | Khalid |
| D3 | Design report, 3–5 pages | `docs/design-report.md` | Everyone, put together by Elias |
| D4 | Collection usage table | `docs/collections-table.md` | Sultan |
| D5 | This README, with the AI use note | `README.md` | Elias |
| D6 | Demo console output | `evidence/execution-results/` | Elias |
| D7 | Javadoc and Google Java Style | all code | Everyone, final check by Elias |

## Use of AI

The repository skeleton (folders, build files, and the starter classes with their `TODO`
comments) was generated with the help of Claude (Anthropic). The class names and rules were
agreed by the team.

<!-- TODO(Elias): ask each teammate how they used AI tools while writing their classes and
documents, and add one honest line per person here before submission. -->
