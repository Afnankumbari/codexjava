<a id="lesson-66"></a>

## 66 - Mini Project 2 - Demo Review - Day 67

[← Previous](65-Mini-Project-E-Commerce-Day-66.md) · [Class index](README.md) · [Next →](67-Mini-Project-3-Code-Review-Day-67.md)

**📖 Why check stock again at checkout?**

**Validation** means checking whether a request follows the business rules. Stock can change after a customer adds an item to a cart.

If carts do not reserve stock, check availability again when the order is placed. Protect the check and update from competing purchases.

**💡 Example** — There are 10 phones. One buyer purchases 2. Only 8 remain, so the next order for 10 cannot be filled in full.

# ☕ Mini Project 2 demo day 67

[Run the practice shop](#lesson-66-run)

**Ten phones in stock. One customer adds two to a cart. Another adds ten. Is the store already oversold?** No. In the business model Sir chose, the cart records interest. The stock count changes only after a successful purchase. The store must check availability again at checkout.

> **Source and scope** — These notes follow the available YouTube auto-captions through the final hash-collision question. Playback buffered during screen checks. I could not verify screen-only code, exact console prompts or every student name. The conversations are paraphrased. The Java examples come from an independently written practice shop extended from Day 66. This is the **Mini Project 2 demo** recording, separate from the other Day 67 video titled Mini Project 3.

## 🎤 1. What Sir wanted from each presenter

Sir asked for a short walkthrough, usually two to three minutes and at most about four.

Students reported different levels of completion, including roughly 70–80% and 90%.

He was willing to review incomplete work.

The point was to explain what the developer had learned.

| Question | A concrete answer to prepare |
|---|---|
| How did you approach the project? | Trace one request from console input to a service and its stored data. |
| What was difficult? | Identify a specific link, such as finding the right customer's cart after login. |
| What did you learn? | Explain one assumption you changed after testing. |
| What would you improve? | Reproduce a bug and describe how you would verify the fix. |

**Presentation habits.** Start the application before your turn, prepare the screen share, enlarge the editor font and keep a small data set ready. Sir joked that even at the end of a working day, “my system isn't ready” would not resolve a demo problem.

## 🔎 2. First walkthrough · How does the customer find a laptop?

The first application opened with Admin, Customer and Exit.

Some products were loaded at startup.

Sir immediately asked the student to use the search option.

He liked seeing name search because a shopper usually knows the product name before knowing the internal ID.

Then he tried a shorter part of the word.

The student had implemented exact matching.

| Input | Exact match for Laptop | Partial name search in the practice data |
|---|---|---|
| Laptop | Yes | Laptop Air and Laptop Pro |
| lap | No | Both laptops |
| LaP | No | Both laptops after case normalization |
| xyz | No | Empty result |
| Blank text | Ambiguous | Console rejects it before searching |

**Interview definition.** A partial match accepts a search term contained within the target text.

Case-insensitive matching first normalizes both sides consistently.

Keep ID lookup for an exact selection after showing matches.

### Practice code · Name, category, brand and price filters

```java
List<Product> search(String field, String term, long min, long max) {
    Rules.check(min >= 0 && max >= min, "Invalid price range");
    List<Product> found = new ArrayList<>();
    for (Product p : products.values()) {
        String value = switch (field) {
            case "name" -> p.name();
            case "category" -> p.category();
            case "brand" -> p.brand();
            case "range" -> "";
            default -> throw new ShopException("Unknown filter");
        };
        if (value.toLowerCase(Locale.ROOT).contains(term.toLowerCase(Locale.ROOT))
            && p.price() >= min && p.price() <= max) found.add(p);
    }
    return found;
}
```

1. Reject invalid ranges before scanning. Both price endpoints are included.
2. Read products from the map's values view. The field choice selects the property to test.
3. Normalize the text with Locale.ROOT. The range-only console option passes an empty term so the price limits decide the result.
4. Add every matching product to the result. Stopping at the first match would hide the second laptop.

**Output from the review checks**

```text
Match Laptop Air
Match Laptop Pro
```

With P products, this visits P records. Text matching adds work proportional to the strings being searched. Direct ID lookup in a well-distributed hash map is expected O(1).

### The first student's repository and exceptions

The student described a HashMap with an Integer customer ID and Customer object, plus ArrayLists for products and orders. Sir initially heard “class not found” and the student clarified **CustomerNotFoundException**. The other examples were **InsufficientStockException** and **ProductNotFoundException**.

**Main challenge.** The student found it difficult to connect a customer to multiple services. Editing a cart and some nested menu actions still needed attention. Sir also asked about comments. Document why a rule exists, especially a rule such as “adding to cart does not reserve stock.”

```mermaid
flowchart TD
    M["Main · one application session"] --> S["Store · shared in-memory data"]
    M --> C["CartService"]
    M --> O["OrderService"]
    C --> S
    O --> C
    O --> S
    S --> P["Products by ID"]
    S --> U["Customers and carts by customer ID"]
    S --> H["Orders by order ID"]
    style S fill:#bfdbfe,color:#111
    style C fill:#bbf7d0,color:#111
    style O fill:#fde68a,color:#111
```

**Dependency injection** means supplying an object with the collaborators it needs. In the practice shop Main constructs one Store and passes that reference to both services.

```java
private final Store db = new Store();
private final CartService carts = new CartService(db);
private final OrderService orders = new OrderService(db, carts);
```

The first line creates shared state.

The second gives cart operations access to it.

The third lets checkout use that same store and cart service.

Constructing a fresh Store inside every service would leave one service unable to see another's changes.

## 🧾 3. Second walkthrough · Sorting, roles and finding an exception

A student described preloading test data in a static block, checking an email suffix to choose admin access and exposing product management, customer lists, order lists and logout.

Search covered ID, name, category, brand and price range.

**Design correction.** An email ending in an admin-looking domain is not proof of authorization. A real application should authenticate the account and use a trusted role assignment.

The practice shop has role menus for local learning only.

It has no authentication.

Sir asked for an ascending price sort and then descending order.

The second direction was missing.

The student also discussed a possible delivery charge based on distance, mentioning a five-kilometre example and ₹20.

The captions do not establish a complete delivery formula.

The practice shop leaves delivery pricing out.

### Practice code · Both sort directions

```java
List<Product> sorted(boolean descending) {
    List<Product> result = new ArrayList<>(products.values());
    Comparator<Product> byPrice = Comparator.comparingLong(Product::price);
    if (descending) byPrice = byPrice.reversed();
    result.sort(byPrice.thenComparingInt(Product::id));
    return result;
}
```

- Copy the references into a separate list so sorting leaves the original catalogue order intact.
- Compare numeric prices. Reverse only the price comparator when requested.
- Use ascending product ID to break price ties consistently. Sorting costs O(P log P) in the general case and the new list uses O(P) space.
- In the seeded data, ascending starts with Mouse at ₹500. Descending starts with Laptop Pro at ₹90,000.

### Sir's Eclipse demonstration · Find the throw site

When Sir asked where an order exception was thrown, the presenter could not immediately find the call. Sir suggested using references instead of memorizing every file.

1. Open the exception class and select its class name. Use **References → Project** or **References → Workspace** in the Java editor.
2. Inspect the search results and open the reference inside the order placement method.
3. Put a breakpoint on the throw statement. Reproduce the error with an empty cart.
4. Check the call stack. Follow the exception back to the console handler and read the message.
5. Use **Ctrl+L** to jump to a line in the current editor. During the class, Sir also asked students to jump directly to service methods and a sorting section. Line numbers vary between projects.

**Practice code**

```java
List<OrderLine> lines = carts.lines(customer);
if (lines.isEmpty()) throw new InvalidOrderException();
```

The exception extends ShopException.

Main catches that family and prints the message.

Register a customer, select `place` with an empty cart and enter `yes` to reach this check in the practice version.

Expected message is `Rejected: Empty cart`.

## 👤 4. Third walkthrough · Guests and Java version compatibility

A presenter added a guest option.

Visitors could browse and add products before registration.

Placing or paying for an order required a customer identity.

That distinction leads to a design question. **When the guest becomes a customer, what happens to the existing cart?**

The reference solution offers an explicit transfer to a registered customer ID. This models the data transfer only. In a real application the destination would come from a verified login session.

```mermaid
flowchart TD
    G["Guest browses and adds items"] --> R["Select a registered customer"]
    R --> V["Check every combined quantity"]
    V --> Q{"All within available stock?"}
    Q -->|No| F["Reject · keep both carts unchanged"]
    Q -->|Yes| T["Apply validated quantities"]
    T --> C["Clear guest cart"]
    C --> P["Review customer cart and confirm"]
    style F fill:#fecaca,color:#111
    style C fill:#bbf7d0,color:#111
```

**Failure example.** The registered cart has two phones.

The guest cart has one mouse and nine phones.

Stock is ten phones.

The combined phone quantity would be eleven.

GuestCart.transfer first builds a temporary map.

It rejects the entire transfer before adding even the mouse.

Both original carts survive.

### Why did you use Java 21?

Sir asked which language feature the presenter needed.

The first answer was that an older project setup had produced an error.

Sir pointed out the newer switch syntax and asked what would happen if the customer required Java 8.

| Feature in the reference code | Compatibility note |
|---|---|
| Arrow switch rules and switch expressions | Standard since Java 14. Java 8 needs older switch syntax or if/else. |
| Local variable `var` | Standard since Java 10. Use explicit local types for Java 8. |
| Records | Standard since Java 16. Java 8 needs conventional classes. |
| List.copyOf | Available since Java 10. An unmodifiable wrapper around a fresh copy is an alternative for older targets. |

**Interview answer.** “I built and tested this exercise on JDK 21. It uses records and switch expressions. If the deployment target were Java 8, I would replace the unsupported features and compile against that target.” Arrow syntax by itself does not need Java 21.

Sir's wider point was portability.

Check the required runtime, editor compiler settings and actual error before changing the project version. A successful run on one laptop is only one compatibility test.

## 📦 5. The main bug · When should inventory change?

A student described two users competing for ten items and had trouble deciding whether to deduct stock at cart entry.

Sir expanded the example to 100 iPhones.

Someone may leave a phone in a cart for fifteen days.

Deducting immediately could prevent a ready buyer from completing a purchase.

**Inventory** is the available stock tracked by the store. **Cart quantity** is the quantity a particular shopper wants. **Reservation** is a separate commitment to hold stock for a limited period.

This class uses carts without reservations.

### The rule Sir wanted

- At cart entry, validate that the requested quantity is positive and that the customer's combined quantity is within currently available stock.
- Keep inventory unchanged when adding to a cart. Different customers can request the same available items.
- At checkout, recheck every item. After successful payment confirmation in this exercise, reduce stock and create the order. Failed or declined checkout must leave the cart and stock intact.
- A “last four rooms available” style message describes shared availability. It does not guarantee those rooms to every visitor.

### Dry run from the two-customer test

| Event | A's cart | B's cart | Physical stock | Result |
|---|---:|---:|---:|---|
| Initial state | 0 | 0 | 10 | Ready |
| A adds two | 2 | 0 | 10 | Accepted |
| B adds ten | 2 | 10 | 10 | Accepted |
| B completes purchase | 2 | 0 | 0 | Order created |
| A tries to buy | 2 | 0 | 0 | Rejected, cart retained |
| B cancels before shipment | 2 | 0 | 10 | Restored once under the reference policy |

### Practice code · Validate before deducting

```java
Order place(int customer) {
    List<OrderLine> lines = carts.lines(customer);
    if (lines.isEmpty()) throw new InvalidOrderException();
    long total = carts.total(lines);
    for (OrderLine line : lines) {
        Product p = db.product(line.productId());
        if (p.stock() < line.quantity()) throw new OutOfStockException(p);
    }
    for (OrderLine line : lines) {
        Product p = db.product(line.productId());
        db.stock(p.id(), p.stock() - line.quantity());
    }
    int id = db.save(customer, lines, total);
    carts.cart(customer).clear();
    return db.order(id);
}
```

1. Read the current cart and reject empty checkout. The console calls this method only after the user types `yes` at a simulated payment prompt.
2. Compute the order total using the displayed quantities and prices.
3. Validate **all** lines. If the mouse is unavailable, the customer must not lose stock from an earlier phone line.
4. Deduct stock only after validation, save the order and clear the successful cart. Historical order lines preserve their purchase prices.
5. The two loops together still take O(L) expected time for L cart lines with well-distributed product IDs.

**Production distinction.** This is a single-threaded console exercise.

The payment prompt simulates approval and moves no money. A real checkout needs coordination across stock and payment, such as an expiring reservation and a consistent confirmation or release process.

Two simultaneous requests could otherwise both pass a separate stock check.

## 🧰 6. Mid-class reviews · Debugging, validation and design choices

One student had completed mainly the admin side after struggling with the flow for two days and asking seniors for help.

Sir reviewed the model, repository and service folders and encouraged the student to continue.

Another presenter discussed initial product loading and the difficulty of sharing services across menus.

**Logging discussion.** Sir asked why there were few diagnostic prints.

Students pointed out that too much output buried the menu. A useful compromise for practice is to keep prompts readable, report rejected input clearly and inspect intermediate state with breakpoints.

Avoid logging credentials.

### Can you reproduce ProductNameException?

A student described an exception for a missing product name.

When asked to show it, the interface displayed a general required-fields warning.

That raised a good question.

Did the custom exception actually execute?

| Test | What to inspect |
|---|---|
| Enter spaces for the name | Trimming turns spaces into an empty string. Check whether the console returns before constructing Product. |
| Pass null directly in a unit test | Console typing produces strings. The literal text “null” is different from a Java null reference. |
| Set a breakpoint at the throw | Verify the exact branch and exception type. A similar message alone proves little. |
| Test the update path too | A valid create screen does not prove a later update validates its input. |

**Practice implementation** — the Product record's constructor checks for a blank or null name and throws ProductNameException. A separate price and stock check rejects price ≤ 0 and stock < 0. Zero stock is permitted.

### OOP questions during review

- **Encapsulation** keeps state and behaviour together and controls invalid changes. Private fields help. A public setter accepting every value still permits invalid state.
- **Overloading** means methods have the same name and different parameter lists. A presenter described order creation through a cart and a direct route. Two differently named methods alone do not show overloading.
- **Overriding** means a subclass supplies a compatible implementation of an inherited instance method. Sir asked the presenter to locate an actual example. Do not claim a concept just because a class exists.
- **Dummy data service** initializes example records so a reviewer can test without entering every item. A separate `DemoData.load(db)` makes that setup visible in the practice shop.

### Why LinkedList for orders?

One presenter used LinkedList for order creation and discussed the last order ID.

Sir asked what advantage it offered if orders were only appended.

This was a request for evidence behind a design decision.

| Requirement | Suitable choice | Reason |
|---|---|---|
| Append and scan history | ArrayList | Amortized O(1) append and O(1) indexed reads |
| Look up a specific order ID and retain insertion order | LinkedHashMap | Expected O(1) lookup and predictable encounter order |
| Insert or remove at an already located list position | LinkedList with ListIterator | Neighbour links can be adjusted without shifting an array |
| Keep a unique ID across deletions in this running demo | Independent increasing counter | Reusing size + 1 can duplicate a surviving ID |

The practice shop uses a LinkedHashMap for orders. A customer history query scans N orders in O(N). If that becomes a bottleneck, a separate customer-to-order index is a possible improvement.

## 🗂️ 7. Repository review and exception handling

Another student explained the console-to-service flow, an in-memory database and a customer repository.

Sir asked for references to methods such as existsById and findByEmail.

Some appeared unused.

Search call sites and check intended behaviour before keeping or removing a method.

| Layer | Responsibility | Example from the practice shop |
|---|---|---|
| Console | Parse input, display prompts, catch errors | Main |
| Model | Represent state and validate basic invariants | Product, Customer, OrderLine, Order |
| Business service | Coordinate operations and enforce rules | CartService, OrderService, GuestCart |
| Repository or store | Retain and get data by ID | Store combines storage and simple catalogue operations |
| Exception | Explain a rejected request | InvalidOrderException, ProductNameException, OutOfStockException |

A later student described customer registration, email lookup, address changes, login and a customer ID associated with a list of cart items.

Sir asked why the main class name began with a lowercase letter and suggested renaming it.

Use UpperCamelCase for class names and lowerCamelCase for methods.

Use the IDE's Rename refactoring so references change too.

**Student difficulty — How do I associate one customer with several items?** The class discussed a list per customer.

The reference solution uses an inner map so repeated additions update one quantity.

```java
final Map<Integer,Map<Integer,Integer>> carts = new HashMap<>();
```

The outer key is customer ID.

The inner key is product ID.

The inner value is the requested quantity.

Customer 1 can have product 1 with quantity 2 while customer 2 independently has product 1 with quantity 10.

**Exception discussion.** Sir traced a login call, asked where CustomerNotFoundException came from and why IllegalArgumentException was thrown.

IllegalArgumentException is a standard unchecked Java exception for an inappropriate method argument. A custom business exception can express a more specific domain failure.

Catching an exception and calling getMessage displays its explanation.

It does not correct invalid data.

The ZIP uses ID selection rather than implementing a login system.

**Iterator question.** Enhanced for and a plain Iterator both support sequential reading from an Iterable.

Use an explicit iterator when you need a supported operation such as iterator.remove.

Choose the simpler loop for a read-only traversal.

## 🧪 8. Final demos · The price update that exposed a bug

Sir asked one presenter to create a product, then update its price to 90.

The discussion also mentioned the ID.

The exact screen result was unclear. A good regression test is to verify that only the requested field changes.

The final presenter started with a mental model of what a model, service and repository meant.

The example included kitchen products such as a mixer and juicer.

Sir tried a negative price of **−120**.

The discussion exposed a missing boundary check.

The presenter had built the successful flow first and was identifying failure cases afterwards.

| Test case | Expected behaviour in the reference shop |
|---|---|
| Product 5 starts at ₹3,500. Enter −120. | Reject. Product 5 still costs ₹3,500. |
| Enter 0 for price | Reject under the chosen positive-price rule. |
| Update price to 90 | Preserve product ID 5, brand, category and stock. |
| Change stock to 0 | Keep product visible and reject a positive purchase. |
| Enter a nonexistent product ID | Show a missing-product error without exiting the menu. |
| Select no at payment prompt | Keep cart and inventory unchanged. |

**Positive testing** checks valid requests. **Negative testing** checks invalid requests and verifies that state remains correct. **Boundary testing** examines the limit and values immediately around it. For available quantity 10, try 9, 10 and 11. Also try −1 and 0.

## 🤝 9. Closing advice and the hash-collision question

Sir counted roughly ten completed projects and paired students who had finished with classmates who needed help.

He asked students to work as a team, accept help without ego and prepare for another review.

He connected this to a senior developer's responsibility to deliver personal work while helping juniors.

During several presentations he asked about confidence and lessons learned, beyond technical features.

**Final student question.** An interviewer asked how to prevent hash collisions and mentioned Robin Hood hashing or double hashing. The student wanted more than a load-factor answer.

**An interview-ready response**

> A collision occurs when distinct keys land in the same bucket. We can reduce collisions by using well-distributed hashes and appropriate table sizing. Stable keys and a correct equals/hashCode contract keep lookups reliable. We cannot promise collision-free hashing for arbitrary keys in a finite table. I would clarify whether the question is about using Java HashMap or designing a hash table.

- **Equal keys must have equal hash codes.** Different keys may have the same hash. Immutable keys prevent accidental changes to equality-relevant state. Immutability by itself does not improve distribution.
- **Capacity and resizing** can separate keys with different hashes. Keys with identical full hashes still collide after resizing.
- **Java HashMap** stores colliding entries in a bin, using chains and, in suitable conditions, tree bins.
- **Double hashing** uses a second hash to select the probing step in an open-addressed table. **Robin Hood hashing** can displace an entry with a shorter probe distance to reduce differences in probe lengths. These are collision-resolution strategies. Java HashMap does not offer them as configuration switches.

### Extra experiment · Two different keys, one hash

```java
Map<String,Integer> map = new HashMap<>();
map.put("Aa",1);
map.put("BB",2);
System.out.println("Hash " + "Aa".hashCode() + ", keys " + map.size());
```

For these two-character strings, `31 × 65 + 97 = 2112` and `31 × 66 + 66 = 2112`. Their text differs, so both mappings survive. This test is included in Review.java.

<a id="lesson-66-run"></a>

## 💻 10. Run the Day 67 practice shop

This standalone extension of the Day 66 project uses Core Java and collections.

It starts with six example products.

New features include guest browsing and cart transfer, both price-sort directions, clearer exceptions and checks for the scenarios from the demos.

No database, payment gateway, identity verification or persistent storage is included.

Data resets on exit.

Extract the ZIP, open a terminal at its root and use JDK 21.

```sh
javac -d out @sources.txt
java -cp out shop.Checks
java -cp out shop.Review
java -cp out shop.Main
```

In Eclipse, create a Java 21 project and copy `src/shop` into its source folder.

Run Main, Checks or Review as a Java Application.

The two test runners cover **26 earlier checks and 19 review checks**.

### Actual review output

```text
Match Laptop Air
Match Laptop Pro
Updated Product[id=5, name=Mixer Juicer, category=Kitchen, price=90, stock=6, brand=Demo]
In carts 2 and 10, available 10
iPhone 16 has only 0 available
Hash 2112, keys 2
19 review checks passed
```

### Try the live demo

Enter one answer per prompt. The application returns to the role selector after each operation.

| Demonstration | Inputs in order |
|---|---|
| Find laptops without knowing the ID | guest → name → lap |
| Show most expensive first | guest → desc |
| Put two phones in the guest cart | guest → add → 1 → 2 |
| Register the first customer | customer → 0 → Afnan → Pune |
| Transfer the guest basket | guest → transfer → 1 |
| Decline simulated payment | customer → 1 → place → no |
| Check stock remains 10 | admin → id → 1 |
| Approve purchase | customer → 1 → place → yes |
| Check stock is 8 | admin → id → 1 |
| Reject a negative price | admin → price → 5 → -120 |
| Inspect the unchanged product | admin → id → 5 |
| Finish | exit |

Type the regular keyboard minus sign for `-120`.

The file demo.txt contains a scripted sequence without the optional sort step.

The file output.txt contains its captured console output.

The separate review.txt file contains the automated review results.

### A short demo script to practise in your own words

> I started by separating the console, business rules and storage. My first challenge was making sure every service used the same customer and cart data. I can show that with two customers requesting the same stock. Adding to a cart leaves inventory unchanged. At checkout I validate every line before deducting anything. I also tested a negative price and checked that the existing record survived. For a production version, I would add authenticated sessions and coordinate inventory updates across simultaneous purchases.

Use only claims you can show yourself. A strong final rehearsal is to reproduce one failure, explain the rule, show the responsible method and verify the stored state afterwards.

**Further reading** · [HashMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashMap.html) · [Comparator](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Comparator.html) · [Java language changes](https://docs.oracle.com/en/java/javase/21/language/java-language-changes.html)

---

[← Previous](65-Mini-Project-E-Commerce-Day-66.md) · [Class index](README.md) · [Next →](67-Mini-Project-3-Code-Review-Day-67.md)
