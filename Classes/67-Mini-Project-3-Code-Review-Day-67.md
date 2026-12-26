<a id="lesson-67"></a>

## 67 - Mini Project 3 - Code Review - Day 67

[← Previous](66-Mini-Project-2-Demo-Review-Day-67.md) · [Class index](README.md) · [Next →](68-Mini-Project-3-Stream-API-Practice-Day-68.md)

**📖 What is a code review?**

A code review checks whether a program follows the requirements, handles unusual inputs and is easy to change.

Separate responsibilities. A cart stores selections. A checkout service checks the order and completes the purchase.

**💡 Example** — Try a missing product ID, a quantity of zero and a repeated product. Check the cart and stock after each test.

# ☕ Mini Project 3 day 67


**Core Java • E-commerce console project • Code review and interview preparation**

The most useful question from this review is simple. **Your program finds a product today. What will it do when the shop has two lakh products?** Sir asked students to follow their own code, justify their collection choices and show what a customer actually sees after each operation.

> **Source and scope** — The lecture sections follow the available YouTube auto-captions in order. Classroom exchanges are paraphrased. Some names, replies and screen-only details were unclear. I could not verify the editor frames. All code, diagrams, sample prices and console outputs below are reconstructed practice material. Interview answers and technical clarifications are added study notes.

## 1. 🎤 Opening demo — admin and customer menus

Sir asked the teams to focus, keep presentations around two and a half minutes and give at least one member of each team a chance to explain.

He asked for the whole screen when the code was difficult to follow and reminded others to avoid cross-talk.

Akash introduced an e-commerce application with two menus. His part involved order or inventory management. During the walkthrough he pointed out that he had missed customer login.

| Role | What to show | How to prove it works |
|---|---|---|
| Admin | Add, display, edit and delete products | Fetch the same ID again after each change |
| Customer | Register, log in, search and manage a cart | Show the active customer and their own items |
| Order management | Place, view and cancel an order | Show order ID, total, status and remaining stock |

**Registration** creates a customer account. **Authentication** checks who is trying to use it. **Authorization** decides whether that person may perform a particular operation.

Registering a customer alone does not establish who is using the menu.

### Why did you declare those objects static?

Sir pointed to several declarations, asked the presenter to remove `static`, save the file and inspect the cart code.

The presenter then undid the change.

The point was to trace the access that depended on those declarations.

**Interview definition** — A static field belongs to the class and is shared by its instances.

An instance field belongs to an individual object. A static method has no implicit `this` reference, so it needs an object reference to access an instance field.

```java
class App {
    private final Store store = new Store();
    private final CartService carts = new CartService(store);

    public static void main(String[] args) {
        App app = new App();
        System.out.println(app.store.products.size()); // 0
    }
}
```

1. Creating `App` builds an empty store.
2. The cart service receives that same store through its constructor.
3. `main` creates the application instance before accessing its fields.
4. Writing `store.products.size()` directly inside this static `main` would cause a compile-time error. Making every field static can hide the ownership problem.

**Eclipse tip from the review** — Save the relevant source files before diagnosing the red markers.

The instructor had the presenter save related classes and recheck the error.

Use **Ctrl+S** to save, **Ctrl+Z** to undo and **Ctrl+O** to find a member in the current Java file.

## 2. 🧩 Customer, cart item and product

Sir opened the customer model and asked the student to identify a **has-a relationship**.

The discussion connected the customer with cart items.

They then inspected quantity and product details such as ID, name, category, price and brand.

**Has-a relationship** means one object holds or refers to another object as part of its state. A customer can have a cart. A cart item represents a product selected in a particular quantity.

**Low-level design (LLD)** describes how classes, fields, methods and relationships work together to satisfy a requirement.

| Field | Where it belongs | Why |
|---|---|---|
| Product name, brand and current price | Product | Shared catalogue information |
| Available units | Product or inventory record | Stock available to the shop |
| Selected quantity | Cart item | Different customers can choose different amounts |
| Purchased quantity and unit price | Order line | The invoice must survive later catalogue edits |

**Quick check** — Rahul wants two keyboards.

Another customer wants one.

If `selectedQuantity` lives on the shared product, the second selection could overwrite Rahul’s choice.

Each cart needs its own quantity.

## 3. 🔎 Product search and the two-lakh-product question

The presenter described entering a product ID and using a getter.

Sir followed the call from the search menu to `findById` and asked everyone to suggest an improvement.

Someone suggested validation.

Sir redirected attention to the amount of work performed during the search.

**Validation** checks whether input satisfies a rule. **Time complexity** describes how the work grows as the input grows. A perfectly valid ID can still trigger an expensive search.

### Reconstructed first approach

```java
Product scan(List<Product> products, int id) {
    for (Product p : products) {
        if (p.id() == id) return p;
    }
    return null;
}
```

- The loop visits each product in sequence.
- `p.id()` reads the ID of the object already reached. It cannot jump to the requested product.
- A match ends the method immediately. A missing ID needs checking every element.

| Search in a list of 2,00,000 products | ID comparisons |
|---|---:|
| First item | 1 |
| Item at position 1,00,000 | 1,00,000 |
| Last item | 2,00,000 |
| Missing item | 2,00,000 |

For 100 unsuccessful searches, this loop can make **2 crore comparisons**. That is a count of comparisons, not a timing measurement.

### Improved approach used in the practice project

```java
final Map<Integer, Product> products = new LinkedHashMap<>();
Product findById(int id) { return products.get(id); }
boolean existsById(int id) { return products.containsKey(id); }
```

Store each product once using `products.put(p.id(), p)`.

The integer ID is the key. A hash-based map uses the key’s hash to locate a bucket and checks matching keys there. `LinkedHashMap` also preserves insertion order for the display menu.

| Operation | List scan | Hash-based ID map |
|---|---|---|
| Find an arbitrary ID | O(n) worst case | O(1) expected with well-distributed hashes |
| Display all products | O(n) | O(n) for this LinkedHashMap |
| Search by partial name without another index | Scan names | Scan names |
| Build an index from n existing products | No extra index | O(n) expected time and O(n) extra space |

**Interview traps**

- `list.get(42)` reads the 43rd position. Product 42 might have moved or been deleted.
- A map still performs a scan if you loop over `values()` to compare IDs.
- Rebuilding the map inside every search costs O(n) per request. Maintain it as products change.
- `put` can replace an existing value. Generate unique IDs or reject duplicates during creation.

**Sir’s advice** — A client may only ask for search.

The engineer must consider scale.

Even a comment explaining that a scan needs improvement as the catalogue grows shows that you considered performance.

He connected this review to the previous weeks of Collections lessons and challenged students to ask AI to review the actual method and its complexity.

The first presenter said connecting classes across packages had been difficult. Constructors and method calls helped the pieces fit together.

## 4. 🌐 Research assignment — how do search suggestions work?

Before the next demo, Sir asked the class to investigate how Google or Amazon can suggest phrases while a person types.

His example involved an iPhone and a colour.

He mentioned **Elasticsearch** and **Solr**.

He wanted a conceptual explanation before implementation.

### Added answer for the assignment

An **index** is a separate structure that helps locate matching information efficiently. A search system prepares searchable data ahead of time and keeps it updated as products change.

| User action | Useful structure | Example |
|---|---|---|
| Enter an exact ID | ID index | 42 maps to one product |
| Type the beginning of a word | Prefix index or trie | `iph` can lead to `iphone` |
| Enter multiple words | Inverted index | Find product IDs associated with each term |
| Select a brand or colour | Attribute filter | Keep grey models from the candidate set |

A **trie** stores strings by shared prefixes.

An **inverted index** maps a term to the documents containing it.

These are possible building blocks.

The lecture did not establish the private implementation of either company.

**Dry run** — Suppose `iphone` matches IDs 11, 14 and 18, while `grey` matches 14 and 22.

Requiring both terms leaves ID 14.

For autocomplete, a system might instead rank common phrases starting with the typed prefix and return only the top five suggestions.

Suggestions and full product results answer different questions.

## 5. 🔗 Second team — where is the customer’s order?

Sir followed the links between cart, cart item, customer and order.

The cart and order both appeared to contain items.

The missing explanation was how to start with a customer and find that customer’s orders.

He asked the presenter to revisit the relationships.

### Suggested design for the review

```mermaid
classDiagram
    Customer "1" --> "1" Cart : owns
    Cart "1" *-- "0..*" CartItem : contains
    CartItem --> Product : productId
    Customer "1" --> "0..*" Order : customerId
    Order "1" *-- "1..*" OrderLine : records
    OrderLine --> Product : original productId
```

**How the practice code represents this in memory**

- `customers.get(7)` identifies customer 7.
- `carts.get(7)` returns a separate map. An entry `2 → 3` means three units of product 2.
- `Order.customerId()` stores the customer link. `history(7)` filters the saved orders by that ID. This scan is O(number of orders). A second customer-to-orders index could speed up frequent history requests.
- Each `OrderLine` copies the purchase-time name, ID, price and quantity. The product ID can remain in history even if the catalogue entry disappears.

**Why copy the cart?** If an order holds the same mutable list as the cart, clearing the cart can erase the order contents.

The example creates immutable line records and uses `List.copyOf(lines)`.

That method copies the list structure only.

Mutable elements would still need separate handling.

### Repository review — findById versus existsById

Sir asked about the type of the products collection, the complexity of a particular statement, the exception class and why two similar methods existed.

The presenter struggled to justify the difference.

| Method in this exercise | If ID 2 exists | If ID 99 is missing | When to call |
|---|---|---|---|
| `findById` | Product object | `null` | Need price, stock or name |
| `existsById` | `true` | `false` | Only need a yes or no |
| `product` | Product object | Throws `MissingItemException` | The operation needs a product |

**Sir’s AI review rule** — Be able to explain every method you submit, including generated code.

Two similar names deserve a clear explanation of their return values and callers.

If the caller needs the object, a single lookup followed by a missing-value check often suffices.

## 6. 🛒 Readability, checkout and cancellation

Another presenter explained admin product changes and customer shopping.

Sir asked about AI use.

The student said they had written the logic themselves.

Sir still asked them to make object creation and calculations easier for the next developer to read.

```java
// Compact version
lines.add(new OrderLine(p.id(), p.name(), p.price(), entry.getValue()));

// Alternative version for stepping through in the debugger
int quantity = entry.getValue();
OrderLine line = new OrderLine(p.id(), p.name(), p.price(), quantity);
lines.add(line);
```

Use **one** version. In the second version, pause before `add` and inspect the quantity, unit price and completed line. This change improves readability without changing the algorithm.

The student logged in, added a product, placed an order, displayed the total and tried cancellation.

Sir asked to reopen the orders view.

The item was visible, but how could a customer tell whether cancellation had succeeded?

**Print the status alongside the order.** A cancelled order still belongs in history. Displaying the items alone leaves the result unclear.

| Action | Stock | Cart quantity | Order history |
|---|---:|---:|---|
| Select two keyboards | 5 | 2 | Empty |
| Place order at ₹800 each | 3 | 0 | PLACED, ₹1,600 |
| Change catalogue price to ₹950 | 3 | 0 | PLACED, ₹1,600 |
| Cancel once | 5 | 0 | CANCELLED, ₹1,600 |
| Try cancellation again | 5 | 0 | Rejected, status unchanged |

The practice policy permits cancellation while placed or confirmed. It restores stock once. **Payment refunds are a separate feature** and are outside this simulation.

## 7. 💳 Payment review — what changes if we add a wallet?

Sir asked Suraj to explain the changes needed for a wallet option.

The discussion moved from the menu to the payment interface, cash on delivery, UPI and the caller of `pay`.

Sir repeatedly asked the presenter to follow references back to the point where an order is placed.

**Interface** — A Java interface defines a contract that implementations agree to fulfil.

**Runtime polymorphism** — When Java calls an overridden instance method through an interface reference, the runtime object decides which implementation executes.

**Open/Closed Principle** — Design stable business logic so new behaviour can be added through extensions with minimal changes to existing code.

### Reconstructed payment implementations

```java
interface Payment { boolean pay(long amount); }
class CashOnDelivery implements Payment {
    public boolean pay(long amount) { return true; } // accept COD request only
}
record Upi(boolean approved) implements Payment {
    public boolean pay(long amount) { return approved; }
}
class Wallet implements Payment {
    private long balance;
    Wallet(long balance) { this.balance = balance; }
    public boolean pay(long amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }
    long balance() { return balance; }
}
class PaymentDeclined extends ShopException {
    PaymentDeclined() { super("Payment declined"); }
}
```

1. `Payment` defines the operation. This exercise uses whole rupees as a `long`. For fractional prices use a consistent minor unit such as paise or an appropriate decimal representation.
2. `CashOnDelivery` accepts the COD request. Sir pointed out that a method always returning true has no failure path. Acceptance here does **not** mean money was collected.
3. `Upi` takes a simulated approval result so we can test a declined payment.
4. `Wallet` checks the available balance before deducting the amount.
5. `PaymentDeclined` lets the caller handle a refusal separately from a stock error.

### Where exactly does polymorphism happen?

```java
    Order place(int customer) {
        return place(customer, new CashOnDelivery());
    }
    Order place(int customer, Payment payment) {
        List<OrderLine> lines = carts.lines(customer);
        if (lines.isEmpty()) throw new InvalidOrderException();
        long total = carts.total(lines);
        // Validate every line before changing any inventory.
        for (OrderLine line : lines) {
            Product p = db.product(line.productId());
            if (p.stock() < line.quantity()) throw new OutOfStockException(p);
        }
        if (!payment.pay(total)) throw new PaymentDeclined();
        for (OrderLine line : lines) {
            Product p = db.product(line.productId());
            db.stock(p.id(), p.stock() - line.quantity());
        }
        int id = db.save(customer, lines, total);
        carts.cart(customer).clear();
        return db.order(id);
    }
```

- `place(customer)` delegates to a default COD option for the existing console menu.
- The overload receives a `Payment` object. Choosing between overloaded method signatures happens at compile time.
- `payment.pay(total)` is the **runtime dispatch** point. Pass `new Wallet(2000)` and Java runs `Wallet.pay`.
- To offer wallet payment interactively, add a menu choice and supply the customer’s existing wallet. Creating a fresh wallet on every checkout would reset the balance. The ZIP exercises wallet and UPI through `Workshop`. The interactive menu retains COD.

```mermaid
flowchart TD
    A[Read cart and calculate total] --> B{Nonempty and enough stock?}
    B -- No --> C[Reject before payment]
    B -- Yes --> D[Call payment.pay]
    D --> E{Accepted?}
    E -- No --> F[Keep cart and stock unchanged]
    E -- Yes --> G[Reduce stock and save order]
    G --> H[Clear cart and return order]
    style C fill:#ffd6d6,color:#222
    style F fill:#ffedbb,color:#222
    style H fill:#c2f5d4,color:#222
```

**Engineering clarification** — This is a single-threaded in-memory exercise.

It assumes saving succeeds after payment. A production checkout needs a plan for concurrent stock changes, repeated requests and payment success followed by order failure.

## 8. ⚠️ Login state and custom exceptions

Sir asked the team to create a customer, log in and try the login option again. The menu still offered login without clearly explaining the active session.

**Session state** is the information the application keeps about the current interaction, such as the logged-in customer ID. A menu can show the active name, offer logout and prevent a second login from silently switching the cart.

### When does InvalidQuantityException occur?

The class traced the exception back to the product-add operation.

The spoken answer mentioned a quantity below zero.

The screen condition was unclear.

The practice version rejects **zero and negative values** because adding an item should increase the quantity.

```java
    void add(int customer, int id, int units) {
        if (units <= 0) throw new InvalidQuantityException();
        var cart = cart(customer);
        Product p = db.product(id);
        int q = Math.addExact(cart.getOrDefault(id,0), units);
        if (q > p.stock()) throw new OutOfStockException(p);
        cart.put(id,q);
    }
```

- Check the input before changing the cart.
- Resolve the customer’s cart and requested product.
- Read the current quantity, using zero if the product is absent.
- Add the new units with overflow checking. Compare the **combined** quantity with available stock.
- Save only after the checks succeed.

**Dry run** — Stock is 5. The cart already has 3. Adding another 3 would produce 6, so `OutOfStockException` is thrown and the cart stays at 3. Checking only the incoming 3 would miss the problem.

**Custom exception** — An application-defined exception represents a specific failure that callers can identify and handle.

In this project `InvalidQuantityException` extends `ShopException`, which extends `RuntimeException`.

**Eclipse exercise** — Select the exception class name and use **References → Project**. A declaration tells you what the class is. A usage such as `throw new InvalidQuantityException()` tells you when execution reaches it.

Sir reminded students to watch these repeated navigation steps during other teams’ presentations.

## 9. 🗣️ Student experiences and the final shopping demo

With time running short, Sir asked others to share what they learned. Several students had written individual classes before and found connecting them harder than writing the methods.

| Student experience | What to practise |
|---|---|
| Unable to call methods across packages | Check imports, class visibility, method visibility and the instance used for the call |
| Difficulty connecting layers | Trace one product ID from input to storage and back |
| Confusion about constructor dependencies | Pass the same store to the cart and order services |
| Unclear when to throw a custom exception | Write the invalid business case first |
| Debugging finally made sense | Predict the next method and inspect the actual arguments |
| Encountered a null pointer | Check the lookup result before dereferencing it |

One student described user input going to a service, validation and then a repository.

The discussion mentioned a database as a possible storage destination.

This exercise stores data in Java collections and loses it when the application exits.

**Dependency injection** means a class receives the objects it depends on from outside. **Constructor injection** supplies them when the object is created.

```java
Store db = new Store();
CartService cart = new CartService(db);
OrderService orders = new OrderService(db, cart);
```

The first line creates the shared data.

The second gives the cart service access to it.

The third gives the order service both dependencies.

If each service created its own empty store, a product added by one service could be missing from another.

### Final demo sequence

1. The presenter displayed products and demonstrated an update involving sugar.
2. Sir asked how to verify the change. The presenter searched again to show the updated result.
3. The presenter moved to the customer menu and demonstrated login with customer ID and password. The welcome message showed a customer name.
4. They searched electronics and added a laptop and wireless keyboard with quantities. The cart showed the products and total.
5. Sir asked who Rahul Sharma was. The exchange appeared to refer to demo data. They then demonstrated removing an item. The exact removed item was unclear in the captions.
6. The presenter reflected on planning the flow, passing objects between classes, static and instance methods, debugging and null-pointer errors.

**Sir’s takeaway** — Read the requirement document before creating packages and classes.

Think through the feature as a developer.

For example, an update needs a way to verify the change and a cancellation needs a visible result.

## 10. 🛠️ Closing discussion — layers, debugging and Scanner

A student initially thought one product class should contain everything related to products. Building the project helped them see why the model, repository and service have different jobs.

**Single Responsibility Principle** — A class should have one primary reason to change.

| Layer | Responsibility | Example reason to change |
|---|---|---|
| Driver or menu | Input and presentation | Menu wording changes |
| Model | Represents domain state | Product needs a brand |
| Service | Applies business rules | Cancellation deadline changes |
| Repository | Stores and gets records | Storage changes from a map to a database |

The practice `Store` combines several repository operations for simplicity. A larger application could separate product, customer and order repositories.

### Debugging drill

Sir asked about breakpoints and function keys. These are standard Eclipse Java shortcuts for practice.

| Key | Action | Try it here |
|---|---|---|
| Ctrl+Shift+B | Toggle breakpoint | Pause on `payment.pay(total)` |
| F5 | Step Into | Enter the selected payment implementation |
| F6 | Step Over | Execute a statement and stay in the current method |
| F7 | Step Return | Finish the current method and return to the caller |
| F8 | Resume | Run to the next breakpoint or termination |

### Why did input stop working after returning from another class?

A student described closing a scanner inside a second class and getting an exception on return.

Closing a `Scanner` also closes its underlying source when that source is closeable.

With `System.in`, other menu code may still need that same input.

```java
static void readChoice(java.util.Scanner input) {
    String choice = input.nextLine();
    System.out.println("Selected " + choice);
    // The caller owns input. Leave it open here.
}
```

Create one scanner in the driver and pass it to helpers.

Reading a closed scanner can throw `IllegalStateException`.

Reading from exhausted input with `nextLine()` can throw `NoSuchElementException`.

The exact exception in the student's editor was unavailable.

Other students described understanding the project skeleton, package structure and how concepts they had studied separately fit together.

Sir ended by encouraging regular attendance and consistent coding practice.

## 11. 🧪 Run the reconstructed workshop

The companion ZIP includes the source, this README, sample menu input and captured outputs. Use a JDK with Java 17 or later. Tested with OpenJDK 21. Run from the extracted folder.

```sh
javac -d out @sources.txt
java -cp out shop.Workshop
java -cp out shop.Checks
java -cp out shop.Review
java -cp out shop.Main
```

In Eclipse, create a Java project, copy the `shop` folder under `src` and run `Workshop.java` as a Java Application.

Run `Main.java` separately for the interactive console.

The console uses demo customer IDs and does not implement the presenter’s password login.

### Complete workshop driver

```java
public class Workshop {
    static int checks;
    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
        checks++;
    }
    public static void main(String[] args) {
        Store db = new Store();
        CartService cart = new CartService(db);
        OrderService orders = new OrderService(db, cart);
        int user = db.register("Rahul Sharma", "Bengaluru").id();
        db.create("Laptop", "Electronics", 40000, 3, "Example");
        int key = db.create("Wireless Keyboard", "Electronics", 800, 5, "Example").id();
        check(db.existsById(key) && db.findById(key).price()==800);
        check(!db.existsById(99) && db.findById(99)==null);
        for (Product p : db.search("category","electronics",0,Long.MAX_VALUE))
            System.out.println(p.id()+" "+p.name());
        for (int q : new int[]{0,-1}) {
            try { cart.add(user,key,q); throw new AssertionError(); }
            catch (InvalidQuantityException e) { check(cart.cart(user).isEmpty()); }
        }
        cart.add(user,1,1);
        cart.add(user,key,2);
        System.out.println("Cart "+cart.total(cart.lines(user)));
        cart.remove(user,1);
        Wallet wallet = new Wallet(2000);
        for (Payment method : new Payment[]{new Upi(false), new Wallet(900)}) {
            try { orders.place(user,method); throw new AssertionError(); }
            catch (PaymentDeclined e) {
                check(db.product(key).stock()==5 && cart.cart(user).get(key)==2 && db.orders.isEmpty());
                System.out.println(e.getMessage()+" | stock 5 | cart intact");
            }
        }
        Order o = orders.place(user,wallet);
        check(wallet.balance()==400 && o.total()==1600 && cart.cart(user).isEmpty());
        check(db.product(key).stock()==3);
        System.out.println(o.status()+" | total "+o.total()+" | wallet "+wallet.balance());
        db.price(key,950);
        check(o.lines().get(0).price()==800);
        orders.cancel(user,o.id());
        Order saved = orders.history(user).get(0);
        check(saved.status()==Status.CANCELLED && db.product(key).stock()==5);
        System.out.println(saved.status()+" | stock "+db.product(key).stock()+" | original total "+saved.total());
        System.out.println(checks+" workshop checks passed");
    }
}
```

### Captured output

```text
1 Laptop
2 Wireless Keyboard
Cart 41600
Payment declined | stock 5 | cart intact
Payment declined | stock 5 | cart intact
PLACED | total 1600 | wallet 400
CANCELLED | stock 5 | original total 1600
10 workshop checks passed
```

**Follow the numbers**

1. Product 2 exists. Product 99 is missing. The program checks both repository methods.
2. The electronics search lists both products. Two invalid additions leave the cart empty.
3. ₹40,000 + 2 × ₹800 gives ₹41,600. Removing the laptop leaves ₹1,600.
4. Simulated UPI refusal and a ₹900 wallet both fail. Neither attempt creates an order.
5. A ₹2,000 wallet pays ₹1,600. ₹400 remains and stock drops from 5 to 3.
6. Changing the price to ₹950 leaves the old order at ₹1,600. Cancellation restores stock to 5. This exercise does not refund the wallet.

**Verification** — 10 workshop checks, 26 core checks and 19 earlier review checks passed.

See `Workshop.txt`, `Checks.txt` and `Review.txt`.

The separate `Main.txt` shows a scripted console run using `demo.txt`.

## 12. 🎯 Interview revision

**How would you explain this project in an interview?**

“I built a console shopping application using Core Java collections. I indexed products by ID, kept each customer’s cart separate and copied purchase details into order lines. My checkout validates stock and calls a payment interface. I tested failed payments, cart preservation, price changes and cancellation.”

Use that answer after implementing and running those features yourself.

**Why does a search by ID differ from a search by name?** An ID identifies one record and works as a map key. A partial name can match many products and may need a separate text index.

**Why is a service useful?** It gives a business rule one clear home. Both a console menu and another caller can use the same checkout validation.

**Why keep cancelled orders?** A customer needs to see what happened. A stored status also helps prevent repeated stock restoration.

**How would you prove the code is yours to maintain?** Trace a request, explain the collection and complexity, show a failure case, and change one rule while keeping the other tests passing.

### ✅ Practice before the next class

- [ ] Explain the two-lakh-product example without opening the code.
- [ ] Draw the customer, cart and order relationships from memory.
- [ ] Step into the same `pay` call with two different implementations.
- [ ] Add a test where a customer tries to cancel another customer’s order.
- [ ] Explain how you would track a refund separately from cancellation.
- [ ] Show the app in two and a half minutes, including one failure and its recovery.

---

[← Previous](66-Mini-Project-2-Demo-Review-Day-67.md) · [Class index](README.md) · [Next →](68-Mini-Project-3-Stream-API-Practice-Day-68.md)
