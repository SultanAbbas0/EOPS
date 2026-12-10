# EOPS – Extensible Order Processing System

PSUT Software Construction, Fall 2026/27. A Java console program that manages products and
categories, builds customer orders, applies discounts and simulates payments.

**Team**

| Name | Student ID |
| --- | --- |
| Sultan Abbas | 20250144 |
| Yazan Zarka | 20240989 |
| Elias Jamal Allatayfeh | 20240663 |
| Khalid Mohammed Al-Omari | 20240490 |

Repository: <https://github.com/SultanAbbas0/EOPS>

**New here?** Read this file from top to bottom once. If it's a lot, you can give it to an AI
assistant to explain and walk you through the set-up: see
[Getting help from an AI](#getting-help-from-an-ai).

| Package | Classes | Owner |
| --- | --- | --- |
| `eops.product` | `Product`, `Category`, `ProductCatalog`, `CategoryRegistry` | Sultan |
| `eops.order` | `Order`, `OrderItem`, `OrderStatus`, `OrderRepository` | Khalid |
| `eops.discount` | `DiscountStrategy`, `PercentageDiscount`, `FixedAmountDiscount` | Yazan |
| `eops.payment` | `PaymentMethod`, `PaymentResult`, `CreditCardPayment`, `BankTransferPayment`, `PaymentProcessor` | Yazan |
| `eops.app` | `Main` (the demo, the only class that prints) | Elias |

All 17 files already exist with the agreed names. Your job is to replace every
`// TODO(<your name>)` in your files with working code. The exact names of every class and
method are in [The names we use](#the-names-we-use) below.

### Who needs what from whom

Everyone can write their code **now**: all 17 files compile together, so you can call a
teammate's method before they have written it. You only wait on them to **run** that part.

| Who | Gets from | Gives to |
| --- | --- | --- |
| **Sultan** | Nobody. Start first. | Khalid: `Product` with `getId()` and `getPrice()`. Elias: `ProductCatalog`, `CategoryRegistry`. |
| **Khalid** | Sultan: `Product`. Yazan: `DiscountStrategy` (already written, it's an interface). | Yazan: `Order.getFinalAmount()`, `getStatus()`, `setStatus(...)`. Elias: `Order`, `OrderRepository`. |
| **Yazan** | Khalid: `Order.getFinalAmount()`, `getStatus()`, `setStatus(...)`. | Khalid: the two discounts. Elias: discounts, payments, `PaymentProcessor`. |
| **Elias** | Everyone: `Main` uses every class. | Nobody needs his code (but he needs everyone's). His pull request is merged last. |

Tip for Khalid: to test discounts before Yazan's are merged, use a made-up one that always takes
10 off (try it on an order of at least 10.00, since a real discount is never more than the
subtotal): `order.applyDiscount(subtotal -> new BigDecimal("10.00"));`. The `subtotal -> ...`
part is a **lambda**: a short way to write a `DiscountStrategy` on the spot. It works because
`DiscountStrategy` has only one method, `calculateDiscount`.

### Each person's checklist and documents

| Who | Checklist (GitHub issue) | Buddy who reads your pull request | Documents |
| --- | --- | --- | --- |
| **Sultan** | #1 | Khalid | D3 section 2 (and paste the collections table into section 6); D4 collections table with its 2 short answers |
| **Khalid** | #2 | Sultan | D2 UML diagram of the 16 classes in the four model packages; D3 section 3; his 2 rows in the D4 table |
| **Yazan** | #3 | Elias | D3 section 4 (about 1 page: the two interfaces, polymorphism, how a digital wallet fits in Phase 2) |
| **Elias** | #4 | Yazan | D3 sections 1, 5 and 7, then the whole report as a PDF; D5 AI note; D6 demo output; D7 final Javadoc check |

The D3 sections are the headings in `docs/design-report.md`. Your issue (the **Issues** tab)
has the full checklist.

## Getting help from an AI

You can give this README to an AI assistant (ChatGPT, Claude, Gemini, Copilot…) and let it
explain the project and guide you through the set-up. How:

1. Open a new chat with the AI.
2. Copy the prompt below, put **your name** in the first line, and send it.
3. Then paste this whole README (open `README.md` on GitHub, click the **Raw** button, select
   all and copy). If the AI asks for your issue or one of your files, paste that too.
   (An AI that can open the repo itself, like Copilot in Codespaces, can just read the files.)

```text
I am [YOUR NAME], one of 4 students (Sultan, Khalid, Yazan, Elias) on a Java course project
called EOPS. After this message I will paste the project's README.md. It is the only source of
truth for the project: our roles, deadlines, set-up, team rules and the exact class and method
names. Please:

1. Explain the project in 3-4 simple sentences.
2. Tell me MY part: my classes and package, my documents, my GitHub issue number, my buddy who
   reads my pull request, who I wait on, who waits on me, and my deadlines.
3. Walk me through the set-up ("Set up (once)", Option A Codespaces unless I say otherwise)
   ONE step at a time. Wait for me to say "done" before the next step. If I get an error,
   help me fix it before moving on.
4. Then show me how to find my TODOs (search "TODO(<my name>)"), and go through my files one
   at a time. I will paste each file. For each TODO, explain in simple words what it asks.
5. At the end, walk me through committing, pushing and opening my pull request, exactly as
   the README says ("Daily workflow" and "How your code gets into main").

Rules for you:
- Use simple words and short answers. Explain any new word the first time you use it.
- Follow the README exactly. Never rename a class, method or file, never change another
  person's files, and use the README's "Team rules for the code" and "The names we use".
- If the README does not answer something, say so and tell me to ask in the team group chat.
  Do not invent a rule.
- If you write code for me, explain every line so I can explain it myself in the demo, and
  remind me that our README has a "Use of AI" section where I must say how I used AI.
```

## Deadlines (Phase 1)

| Date | What |
| --- | --- |
| Mon 7 Dec | Classes written, pull request opened (everyone, Elias too) |
| Tue 8 Dec | Everything merged into `main`, the demo runs |
| Wed 9 Dec | Documents done (UML, report, collections table, README, demo output) |
| **Thu 10 Dec** | **Submit Phase 1** |

## Set up (once)

**Step 0:** Sultan invites you to the repo. Open the email from GitHub and click
**Accept invitation** (or open https://github.com/SultanAbbas0/EOPS/invitations while signed in). You can't see the repo until you do. (Sultan owns the repo, so he skips
this step.)

Your branch **already exists**: `sultan`, `khalid`, `yazan` or `elias`. You never create a
branch.

Everyone uses **Java 21** and **Maven 3.9**. The build stops with a message if you use another
Java version. Pick one option.

### Option A – GitHub Codespaces (nothing to install, recommended)

1. Open the repository on GitHub.
2. Top left there is a button that says **main**. Click it and pick **your name**.
3. Click **Code → Codespaces → Create codespace on _your name_**.
4. Wait 2–3 minutes. VS Code opens in the browser with Java 21, Maven and the Java extensions
   ready, already on your branch.

Every GitHub account gets free Codespaces hours each month. Stop the codespace when you finish
(**Code → Codespaces → … → Stop**) so it does not use your hours.

### Option B – IntelliJ IDEA on your laptop

1. Install **IntelliJ IDEA Community** (or Ultimate, free with your university email).
2. **File → New → Project from Version Control**, paste the repository URL, sign in to GitHub.
3. When IntelliJ asks for a JDK: **Download JDK → version 21 → Eclipse Temurin**.
4. IntelliJ sees `pom.xml` and loads the project. Maven is built into IntelliJ.
5. Bottom right, click the branch name (**main**) → **origin/_your name_** → **Checkout**.
6. Google Java Style: download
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

### How your code gets into `main`

1. Push your finished classes to your branch.
2. On GitHub: **Pull requests → New pull request**, base: `main`, compare: _your branch_ →
   **Create pull request**.
3. **Your buddy reads it first** and leaves comments: Khalid reads Sultan's, Sultan reads
   Khalid's, Elias reads Yazan's, Yazan reads Elias's. Fix what they find and push again.
4. **Sultan approves and merges.** For Khalid, Yazan and Elias, only Sultan's approval unlocks
   the merge. Sultan's own pull request: Khalid reads it, then Sultan merges it himself. GitHub
   lets the repo owner merge without an approval, because nobody can approve their own.
5. Order: Sultan, Khalid and Yazan are merged first. Elias opens his pull request on Mon 7 Dec
   like everyone, but **Sultan merges it last**, because `Main` uses everyone's classes.

### Your checklist

Your checklist is **your issue on GitHub** (the **Issues** tab, the one with your name).
Tick its boxes as you finish. That is what the whole team sees.

Rules GitHub enforces:

- Nobody can push to `main` directly. Code reaches `main` only through a pull request that
  **Sultan approves** (he is the code owner in `.github/CODEOWNERS`). The one exception is
  Sultan's own pull request: Khalid reads it, then Sultan merges it himself (step 4 above).
- If you push new commits after Sultan approves, he has to approve again.
- No branch can be deleted or force-pushed, so nobody can wipe anyone's work.
- Push only to **your own** branch. To change someone else's code, ask them or open a pull
  request into their branch.

GitHub builds the code (the **Actions** tab): a green tick means it compiles and the style is
right, a red cross means something is broken (click it to see what). If no tick or cross
appears next to a pull request, start the check by hand: **Actions → Build → Run workflow** →
pick the branch → **Run workflow**.

## Commands

| What | Command |
| --- | --- |
| Compile | `mvn compile` |
| Run the demo | `mvn -q compile exec:java` (`-q` hides Maven's own messages, so you only see what `Main` prints) |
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

## Trying your code

- **Does it compile?** Run `mvn compile` in the terminal. `BUILD SUCCESS` means yes.
- **Does it work?** You may put a `System.out.println(...)` anywhere while you test, but
  **delete it before your pull request** (only `Main` prints in the final code). To try your
  class before `Main` is written, put a few test lines at the top of `Main.main` on your own
  branch, run `mvn -q compile exec:java`, and delete them again before your pull request.
- **Imports:** when a class name is red, click it, then press **Alt+Enter** (IntelliJ) or
  **Ctrl+.** (VS Code / Codespaces) and pick **Import**.

## Java cheat sheet

**Money (`BigDecimal`).** You can't use `+ - * /` or `<` `>` on `BigDecimal`. Use methods.
Each one gives back a **new** number and leaves `a` unchanged, so always keep the result
(`a = a.setScale(...)`, `return a.add(b)`). A line like `a.setScale(...);` on its own does nothing.

```java
import java.math.BigDecimal;
import java.math.RoundingMode;

BigDecimal a = new BigDecimal("30.00");          // make one from text, never from a double
BigDecimal b = BigDecimal.valueOf(2);            // make one from an int

a.add(b);                                        // a + b
a.subtract(b);                                   // a - b
a.multiply(b);                                   // a * b
a.divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);  // a / 100, 2 decimals
a = a.setScale(2, RoundingMode.HALF_UP);         // round to 2 decimals (29.995 -> 30.00)
a.min(b);                                        // the smaller of the two

a.compareTo(BigDecimal.ZERO) < 0                 // a < 0  (is it negative?)
a.compareTo(b) > 0                               // a > b
```

`HALF_UP` is normal school rounding: 0.5 and above goes up.

**Blank text.** "Blank" means null, empty or only spaces:

```java
if (id == null || id.isBlank()) {
  throw new IllegalArgumentException("Product id must not be blank");
}
```

**Read-only copies.** `List.copyOf(items)` makes a copy nobody can change (`Set.copyOf(...)`
does the same for a set). Return that, not your own list, so other classes can't add or remove
things behind your back.

**Checking text.** `cardNumber.endsWith("0000")` is `true` when the text ends with those 4
characters. `text.isBlank()` is `true` when it is empty or only spaces.

**Helper method.** A small private method you write once and call from several places:

```java
private void requireCreated() {
  if (status != OrderStatus.CREATED) {
    throw new IllegalStateException("Order " + id + " can no longer be changed");
  }
}
```

## Words you'll see

| Word | Meaning |
| --- | --- |
| Repository (repo) | The project folder on GitHub, with its full history. |
| Branch | Your own copy of the code to work on. Yours has your name. |
| Commit / push | Save a step locally / send your saved steps to GitHub. |
| Pull request (PR) | Asking for your branch to be added to `main`. People read and approve it there. |
| Merge | Adding a pull request's code into `main`. Only Sultan can approve it. |
| CODEOWNERS | The file that tells GitHub Sultan must approve every pull request. |
| Codespaces | VS Code running in your browser, already set up with Java 21 and Maven. |
| Issue | A to-do page on GitHub (the **Issues** tab). Each of us has one with a checklist. |
| Collaborator | Someone invited to the repo who can push to it. |
| Actions | GitHub's robot that builds the code after each push or pull request (the **Actions** tab). Green tick = OK, red cross = broken. |
| Force-push | Overwriting the history on GitHub with `git push --force`. Blocked here, so work can't be lost. |
| Maven (`mvn`) | The tool that compiles and runs the project, the same way on every computer. |
| Spotless | The Maven plugin that formats code in Google Java Style (`mvn spotless:apply`). |
| Javadoc | The `/** ... */` comment above a class or method saying what it does. |
| Interface | A list of methods a class promises to have, like `PaymentMethod`. |
| Polymorphism | One call, different behaviour: `method.pay(amount)` works for a card or a transfer. |
| Phase 2 | The next part of the course project, after this one (tests, a digital wallet). Not due now. |
| The brief | The course's Project Description PDF (on the course page; every student can download it). It lists D1–D7 and the grading. |
| List / Set / Map | Java collections. `List`: items in order (`ArrayList`). `Set`: no duplicates (`HashSet`). `Map`: finds a value by its key, like product id → product (`HashMap`). |
| Exception, throw | `throw new IllegalArgumentException("message")` stops the method and reports an error. `@throws` in Javadoc says when that happens. |
| enum | A fixed list of values, like `OrderStatus`: `CREATED`, `PAID`, `PAYMENT_FAILED`, `CANCELLED`. |
| instanceof | Java's way to ask "is this object a `CreditCardPayment`?". We never use it: the interface already covers every payment type. |
| Lambda (`x -> ...`) | A short way to write an object of a one-method interface on the spot. |
| Google Java Style | Google's formatting rules: 2-space indent, braces on the same line, `OrderItem` for classes, `orderItems` for variables. `mvn spotless:apply` does it for you. |
| UML class diagram | A drawing of the classes (boxes with fields and methods) and the lines between them. |
| JUnit | The testing tool for Phase 2. Not needed now. |
| `private` / `final` | `private`: only this class can use the field or method. `final`: the field is set once, in the constructor, and never changes. |
| Repository (Java class) | A class that stores objects and finds them by id, like `OrderRepository`. Not the same as the GitHub repo. |
| `LocalDateTime` | Java's date-and-time type (already imported in `Order.java`). `LocalDateTime.now()` gives the current time. |
| `@param`, `@return`, `{@link X}` | Javadoc tags: one parameter, what the method gives back, a clickable link to class `X`. |
| draw.io (`.drawio`) | A free diagram tool: app.diagrams.net in the browser, or the Draw.io extension in VS Code. |

## Team rules for the code

- Money is `BigDecimal`, always rounded with `setScale(2, RoundingMode.HALF_UP)`.
- Bad input (null, blank, negative, unknown id): throw `IllegalArgumentException`.
- An action not allowed in the order's current status: throw `IllegalStateException`.
- Order status: `CREATED → PAID | PAYMENT_FAILED | CANCELLED`, `PAYMENT_FAILED → PAID | PAYMENT_FAILED | CANCELLED`.
  `PAID` and `CANCELLED` are final. (`PAYMENT_FAILED → PAYMENT_FAILED` is not a typo: it means a
  second payment attempt that also failed.)
- Adding a product that is already in the order adds to its quantity. The line keeps the unit
  price it got the first time.
- An order has at most one discount; a new one replaces the old one, and
  `applyDiscount(null)` removes it. A discount never takes the total below 0.
- Items and the discount can change only while the order is `CREATED` (not after
  `PAYMENT_FAILED` either). Otherwise `addItem`, `updateQuantity`, `removeItem` and
  `applyDiscount` (also with `null`) throw `IllegalStateException`.
- `ProductCatalog` does not check categories. `Main` registers the categories first and checks
  `registry.exists(categoryId)` before adding a product. `getProductsByCategory` returns an
  empty list for an unknown category.
- A card or account number whose **last 4 digits are `0000`** fails (for example
  `4111111111110000`). Numbers are written without spaces. Any other non-blank number works:
  there is no length or digit check. A failed payment returns `success = false` and does not
  throw. (A **blank** card or account number is different: it is bad input, so the constructor
  throws `IllegalArgumentException` before any payment is tried.)
- An order whose final amount is 0.00 is still paid normally through `process()`.
- `new PaymentResult(...)` throws `IllegalArgumentException` if the amount is null or negative,
  or the method or message is null or blank. An amount of 0.00 is fine.
- Methods that return a list or set return `List.copyOf(...)` / `Set.copyOf(...)`, never `null`.
- Error messages say what was wrong and include the id, for example
  `"Duplicate product id: P1"` or `"Unknown order id: O9"`. When a constructor or an add
  method gets a null or blank value, there is no id to show, so name the class and field
  instead: `"Product id must not be blank"`, `"Category name must not be blank"`,
  `"Product price must not be null or negative"`, `"Product must not be null"`,
  `"Duplicate order id: O1"`. For any other class and field use the same pattern, for example
  `"Order id must not be blank"` or `"Percent must be between 0 and 100"`: the exact words don't
  matter, as long as the message says which class and field were wrong. A lookup shows the id as
  it is, so `getProduct(null)` gives `"Unknown product id: null"`. `removeProduct` uses the
  same message as `getProduct`.
- Only `eops.app.Main` prints to the console. To print a product, order or item, `Main` uses
  the getters, for example `item.getProductId() + " x" + item.getQuantity() + " = " + item.getTotal()`.
- Javadoc on every public class and method. Google Java Style.

## The names we use

Every class and method in Phase 1. Use these exact names so the four parts fit together. Do not
change a name on your own: ask in the group chat first. Money is always `BigDecimal`, ids are
always `String` (for example `"P1"`, `"C1"`, `"O1"`).

```java
// eops.product (Sultan)
class Product
  Product(String id, String name, BigDecimal price, String categoryId)   // null or negative price throws
  String getId()
  String getName()
  BigDecimal getPrice()
  String getCategoryId()
  void setPrice(BigDecimal price)

class Category
  Category(String id, String name)
  String getId()
  String getName()

class ProductCatalog
  ProductCatalog()                                     // empty catalog
  void addProduct(Product product)
  Product getProduct(String id)                        // IllegalArgumentException if unknown
  List<Product> getAllProducts()
  void updatePrice(String id, BigDecimal newPrice)
  void removeProduct(String id)
  List<Product> getProductsByCategory(String categoryId)

class CategoryRegistry
  CategoryRegistry()                                   // no categories yet
  void registerCategory(Category category)
  boolean exists(String categoryId)
  Set<String> getCategoryIds()

// eops.order (Khalid)
enum OrderStatus { CREATED, PAID, PAYMENT_FAILED, CANCELLED }

class OrderItem
  OrderItem(String productId, int quantity, BigDecimal unitPrice)
  String getProductId()
  int getQuantity()
  BigDecimal getUnitPrice()
  void setQuantity(int quantity)
  BigDecimal getTotal()                                // unit price x quantity

class Order
  Order(String id)                                     // starts as CREATED, no items
  String getId()
  void addItem(Product product, int quantity)
  void updateQuantity(String productId, int quantity)
  void removeItem(String productId)
  List<OrderItem> getItems()
  BigDecimal getSubtotal()                             // before discount
  void applyDiscount(DiscountStrategy discount)        // replaces any earlier one; null removes it
  BigDecimal getFinalAmount()                          // after discount, never below 0
  OrderStatus getStatus()
  void setStatus(OrderStatus status)
  LocalDateTime getCreatedAt()

class OrderRepository
  OrderRepository()                                    // no orders yet
  void addOrder(Order order)
  Order getOrder(String id)                            // IllegalArgumentException if unknown
  List<Order> getAllOrders()

// eops.discount (Yazan)
interface DiscountStrategy
  BigDecimal calculateDiscount(BigDecimal subtotal)    // how much to take off

class PercentageDiscount implements DiscountStrategy
  PercentageDiscount(BigDecimal percent)               // 0 to 100

class FixedAmountDiscount implements DiscountStrategy
  FixedAmountDiscount(BigDecimal amount)               // 0 or more; calculateDiscount caps it at the subtotal

// eops.payment (Yazan)
interface PaymentMethod
  PaymentResult pay(BigDecimal amount)                 // never throws for a declined payment
  String getMethodName()                               // "Credit card" or "Bank transfer"

class PaymentResult
  PaymentResult(boolean success, BigDecimal amount, String method, String message)
  boolean isSuccess()
  BigDecimal getAmount()
  String getMethod()
  String getMessage()

class CreditCardPayment implements PaymentMethod
  CreditCardPayment(String cardNumber)                 // last 4 digits 0000 = declined

class BankTransferPayment implements PaymentMethod
  BankTransferPayment(String accountNumber)            // last 4 digits 0000 = rejected

class PaymentProcessor
  PaymentProcessor()
  PaymentResult process(Order order, PaymentMethod method)
      // throws IllegalStateException if the order is already PAID or CANCELLED;
      // otherwise pays order.getFinalAmount() and sets the order to PAID or PAYMENT_FAILED

// eops.app (Elias)
class Main
  static void main(String[] args)
  private static void printResult(PaymentResult result)
```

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
| D2 | UML class diagram of the 16 classes in `product`, `order`, `discount` and `payment` (the whole team's, Khalid draws it) | `docs/uml/` | Khalid |
| D3 | Design report, 3–5 pages: write it in `docs/design-report.md`, hand in the PDF | `docs/design-report.pdf` | Everyone, put together by Elias |
| D4 | Collection usage table, plus 2 short answers | `docs/collections-table.md` | Sultan (Khalid fills his 2 rows) |
| D5 | This README, with the AI use note | `README.md` | Elias |
| D6 | Demo console output | `evidence/execution-results/` | Elias |
| D7 | Javadoc and Google Java Style | all code | Everyone, final check by Elias: every public class and method has a `/** ... */` comment, and `mvn spotless:apply` has been run |

## Use of AI

The repository skeleton (folders, build files, and the starter classes with their `TODO`
comments) was generated with the help of Claude (Anthropic). The class names and rules were
agreed by the team. Claude was also used at the end to check the merged work: formatting the
code in Google Java Style, checking the UML diagram against the code and tidying its layout,
running the final Javadoc and style checks, saving the demo output, and turning the design
report into a PDF.

How each of us used AI tools while writing our classes and documents:

- **Sultan:** I used Claude (Anthropic) to guide me step by step through writing and testing
  the `eops.product` classes, and to draft my design report section and collection table
  answers, which I reviewed and approved before adding them.
- **Khalid:** I used ChatGPT to assist with debugging the Order package, providing an initial
  UML Class Diagram template, and improving code quality.
- **Elias:** I used AI to help me understand the project idea, its requirements and my assigned
  responsibilities. I also used it for basic guidance on submitting my work through GitHub and
  for help writing and understanding parts of the `Main` class that I found difficult.
- **Yazan:** I used Claude (Anthropic) to write and test my `eops.discount` and `eops.payment`
  classes and my design report section 4.
