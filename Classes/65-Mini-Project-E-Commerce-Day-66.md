<a id="lesson-65"></a>

## 65 - Mini Project - E-Commerce - Day 66

[← Previous](64-Thread-Safe-Maps-Day-65.md) · [Class index](README.md) · [Next →](66-Mini-Project-2-Demo-Review-Day-67.md)

**📖 What is an e-commerce cart?**

A **product** is an item for sale. **Stock** is the quantity available. A **cart** records what a customer wants to buy.

A cart entry connects a product to a requested quantity. Decide when stock should change and apply that rule consistently.

**💡 Example** — Two books at ₹150 each give a line total of ₹300. Add all line totals to get the cart total.

# ☕ Mini Project day 66

[Jump to the assignment](#lesson-65-project) · [Run the shop](#lesson-65-run)

**Two parts of the class** — First, students practised introductions and Core Java interview questions.

Then Sir assigned the first console project, an e-commerce application using collections for all storage.

> I followed the available auto-captions through the closing discussion. The video buffered during screen checks, so the exact handout, package tree and screen-only fields remain unverified. The mock answers below are edited for technical accuracy. The ZIP contains an independently written Java 21 solution. Sir asked students to design and code their own version before using outside help. Try the assignment and test cases before opening the solution.

## 🎤 1. Opening mock interview

Sir arranged students in groups of four, then used the benches because of projector glare.

Students took turns asking and answering.

Online participants were asked to turn on their cameras.

He wanted direct feedback without anyone taking a question personally.

Saying that you do not know is acceptable.

**Student — Are interviews virtual or in person?** Sir compared it to choosing a train, bus or flight.

The employer decides the format. A student in Odisha asked about calls from Noida or Mumbai.

Confirm the mode and location with the recruiter before planning travel.

**Student — How many threads can a process have?** A thread is a path of execution within a process. A program can create more software threads than the machine can run simultaneously.

The scheduler shares available processors. CPU cores, hardware thread support, memory and workload all matter.

Sir used phones at different price points as a processing-power analogy.

### A short introduction for a fresher

Sir stopped the first introduction to bring the focus back to work, technology and the current project.

Several students practised introductions using experience-based roles.

Use only experience you actually have.

> I’m Afnan, a 2026 Computer Science graduate preparing for Java backend roles. I’m practising Core Java, collections and exception handling through a console shopping application. My current focus is keeping cart quantities, orders and stock consistent.

After implementing it yourself, replace the last line with a feature you can demonstrate.

Record your introduction, listen for filler, then try again.

Sir suggested comparing the first recording with the tenth.

## 🧠 2. First round · Concurrency, cloning and hashing

### What is CAS? How does it relate to a race condition?

**Compare-and-swap** atomically replaces a value only if the current value matches the expected value. A **race condition** occurs when correctness depends on the timing of competing operations.

If two buyers both read stock 1 before either deducts it, both might be promised the last item.

| Map | Interview answer |
|---|---|
| HashMap | A hash-based map without built-in coordination for concurrent writes. Allows a null key and null values. |
| Collections.synchronizedMap | A wrapper that coordinates ordinary calls using a shared monitor. Lock the wrapper for a compound action when all callers follow that protocol. |
| ConcurrentHashMap | Thread-safe map with usually non-blocking reads and atomic operations such as compute. Rejects null keys and values. |

Older ConcurrentHashMap implementations used segments for writes.

Modern OpenJDK combines CAS with local synchronization.

Protecting an individual mapping does not make a multi-product checkout atomic.

### Deep copy versus shallow copy

Sir used an Employee containing an Address. A **shallow copy** creates a new outer object and shares nested references. A **deep copy** also copies the mutable nested state that must be independent.

```mermaid
flowchart TD
    A["Original employee"] --> X["Address · Bengaluru"]
    B["Shallow copy"] --> X
    C["Deep copy"] --> Y["Independent address · Bengaluru"]
    style X fill:#fde68a,color:#111
    style Y fill:#bbf7d0,color:#111
```

Change the original address's city to Pune.

The shallow copy observes Pune.

The independent copy retains Bengaluru.

In the shop, an old order must preserve its purchase price.

We capture immutable OrderLine records instead of looking up the current catalogue price when displaying history.

### How does HashSet.add work?

1. HashSet delegates to a backing HashMap. The element becomes a key and a shared dummy object represents presence.
2. The map spreads the key's hash and chooses a bucket. In OpenJDK a common index expression is `(capacity - 1) & hash`.
3. A matching hash and an identical or equal key show an existing member. The set returns false. Otherwise it inserts the member and returns true.
4. **HashMap.put** returns the previous value and replaces it for an existing key. A null result can also mean no prior mapping.

**The two-benches question.** Imagine every student is a different object but everyone returns the same hash. A collision alone does not establish equality.

Searching a chain of k entries can cost O(k).

Repeating that across n inserts can take O(n²).

Tree bins can improve lookup with suitable ordering.

Avoid promising O(log n) for every set of colliding keys.

**Contract.** Logically equal objects must have equal hash codes.

The reverse implication is false.

Override equals alone and equal objects may reach different buckets.

Override hashCode alone and separate objects can still compare unequal by identity inside one bucket. A stable product ID is a simple map key.

**Constructor follow-up.** The discussion mixed overloading and overriding.

Overload selection happens at compile time.

An overridable instance method called by a parent constructor can dispatch to a child method before child fields have been initialized.

Avoid that dependency.

## 🟠 3. Next rounds · Collections and OOP

| Question | Short answer with a follow-up |
|---|---|
| Memory leak versus OutOfMemoryError? | A leak retains objects the program no longer needs. The collector cannot reclaim reachable objects. An allocation failure can also result from a very large legitimate workload. |
| ArrayList versus LinkedList? | ArrayList gives O(1) indexed reads. Middle insertion shifts elements. LinkedList can relink in O(1) at an already located position, but locating an arbitrary index can cost O(n). |
| What happens when a backing array fills? | ArrayList can allocate a larger array and copy existing references. A plain Java array has fixed length. |
| Iterator versus ListIterator? | Iterator moves forward. ListIterator supports both directions and positional operations on lists. |
| What is fail-fast iteration? | Unexpected structural edits may trigger ConcurrentModificationException. Detection is best effort, even in a single thread. |
| list.remove versus iterator.remove? | Direct removal can invalidate an active iterator. Supported iterator removal deletes its last returned item and updates traversal state. |
| How does TreeSet find duplicates? | Natural ordering or a comparator yields zero for equivalent elements. A negative result orders the first item earlier. |
| HashSet versus TreeSet? | Choose HashSet for fast membership checks without ordering. Choose TreeSet for sorted traversal or range operations. LinkedHashSet preserves insertion order. |
| Can TreeSet accept null or a custom Person? | Natural ordering rejects null. A null-aware comparator can allow it. A non-comparable Person needs an appropriate comparator. |
| Why rehash? | Growth changes the bucket mask. Redistributing entries lets them use more of the enlarged table. OpenJDK can reuse stored hashes. |

**Load-factor dry run.** For a normally distributed HashMap with capacity 16 and load factor 0.75, the usual threshold is 12.

Adding a thirteenth distinct key normally grows it to 32.

Hash 24 goes from index 8 to 24 because the mask changes from 15 to 31.

Load factor concerns mapping count relative to capacity.

It does not measure occupied buckets.

### The Set reference question

An online participant asked whether a Set reference can hold a HashMap. The class explored two different meanings.

- `Set<String> s = new HashMap<>();` fails. HashMap does not implement Set.
- `Set<String> ids = map.keySet();` is valid. This is a backed view of the keys.
- `Set<Map<String,Integer>> group = new HashSet<>();` can contain a map as an element. Avoid changing its contents while it is a hash-based set member because its hash can change.

**How do you iterate a Map?** Map belongs to the Collections Framework and has a separate hierarchy from Iterable.

Use `for (var entry : map.entrySet())` when you need both key and value.

The cart service uses this exact pattern.

### Rapid questions from the next bench

- **Interface** — A contract exposing operations that implementations provide. Polymorphism lets callers use that contract with different implementations.
- **Open/Closed Principle** — Design for extension while limiting changes to working code. A future discount rule could implement a PricingPolicy interface. This is an extension idea.
- **Collections** — A utility class with static operations such as sort, reverse and binarySearch. Collection is an interface.
- **final** — A final class cannot be extended. A final method cannot be overridden. A final variable cannot be reassigned after initialization. A final reference may still point to a mutable object. An interface cannot be declared final.
- **Closed-academy scenario** — Preserve the last 100 alumni with `List.copyOf(alumni)` if membership must stay fixed. `Collections.unmodifiableList(alumni)` gives a read-only view that still reflects changes through the source. Neither deep-copies mutable students.

## 📦 4. Serialization, errors and the closing mock

**Serialization** converts object state into a byte stream. **Deserialization** reconstructs objects from a representation.

Sir compared an object leaving its JVM heap to taking a fish out of water. A memory reference in one process cannot act as a usable reference in another process.

Serialized bytes and compiled Java bytecode serve different purposes.

**transient** excludes a field from default Java object serialization.

On ordinary deserialization an excluded String can be null and an int can be zero.

Sir mentioned sensitive fields as an example.

Excluding one field is not a complete data protection strategy.

The assigned shop stores data only in memory.

| Interview prompt | Answer |
|---|---|
| ClassNotFoundException | Checked exception commonly seen when an explicit load such as Class.forName cannot find a class. |
| NoClassDefFoundError | Linkage error when the JVM needs a class definition it cannot obtain. A prior initialization failure can also cause it. |
| String equality | equals compares text. Reference == checks whether references denote the same object. |
| Disadvantage of inheritance | Tight coupling can make changes to a parent affect its children. A cart contains products through associations. It need not extend Product. |
| throw versus throws | throw raises a particular throwable. throws declares exceptions a method can propagate. |
| Immutable class | Prevent uncontrolled mutation, initialize state during construction and defensively copy mutable inputs and outputs. A record alone gives shallow immutability. |
| CopyOnWriteArrayList | An iterator reads an earlier array snapshot. Mutating operations such as add publish a replacement array, which makes frequent writes costly. |
| Null in concurrent maps | ConcurrentHashMap disallows null keys and values. A null get result unambiguously represents absence at that read. |

**Classroom advice.** Sir asked for one-line answers first, then reasons when asked.

He joked that the notes could last until 2047.

He asked people to listen instead of talking over each other and gave students who were hesitant another chance to introduce themselves.

- **Interview anxiety.** Start mocks while learning. Bring specific problems to class. Sir warned against hidden assistance in interviews and described candidates surprised by rejection after apparently answering every question.
- **Experience levels.** A student asked whether two-year and four-year candidates receive entirely different questions. Sir said fundamentals often repeat. More experienced candidates may need deeper examples of trade-offs, ownership and failures.
- **Offers.** Sir discussed people with similar experience receiving different offers and used a humorous college analogy about repeated chasing. His compensation examples were anecdotes. Follow an agreed recruiter timeline and avoid treating a particular salary or selection time as guaranteed.
- **Consistency.** He urged returning students to attend regularly, practise the introduction daily and prepare alongside the coursework.

<a id="lesson-65-project"></a>

## 🛒 5. The assignment · Build an in-memory shopping application

Sir chose e-commerce because an interviewer and candidate can both understand the domain. A backend usually loads data from storage, processes it in memory and serves the request.

This exercise keeps the entire lifecycle in Java collections.

**Class constraints** — Console input and output, Core Java, OOP, collections, exception handling, business exceptions and meaningful names.

Skip Stream API for this exercise.

No JDBC, MySQL, Spring Boot, GUI or file-based application storage.

All data disappears when the program exits.

| Module | Required behaviour | Reference code |
|---|---|---|
| Product management | Create, list, search by ID, name or category, update price and quantity, delete | Store and Main |
| Customer management | Register, view details, search by ID, update address, list customers for admin | Store |
| Search | Find by name, category, brand and price range | Store.search |
| Shopping cart | Separate cart per customer, add, remove, increase, decrease, view and total | CartService |
| Orders | Unique ID, checkout, clear successful cart, detail, history and cancellation | OrderService |
| Inventory | Reject insufficient stock, decrease quantity after valid orders | Store and OrderService |

**Vocabulary for interviews**

- **CRUD** means create, read, update and delete. Product administration shows all four.
- **Inventory** means the units available for sale. Cart quantity describes a customer's requested units.
- **Business exception** signals a violated domain rule, such as an attempt to purchase 11 units when only 10 exist.
- **Layered architecture** separates interaction, business decisions and data access. In this small application Store combines in-memory storage with simple catalogue operations.
- **Single responsibility** means a component has a focused reason to change. The customer menu can call several services. One module need not equal one class.

## 📝 6. Paper design before coding

Sir asked students to spend one or two hours understanding the requirements.

Start by drawing one successful purchase, then add a failed purchase.

Pick the admin or customer module first, whichever helps you understand the flow.

```mermaid
flowchart TD
    M["Console · Main"] --> A["Admin commands"]
    M --> C["Customer commands"]
    A --> S["Store · products and customers"]
    C --> S
    C --> K["CartService · quantities and totals"]
    C --> O["OrderService · checkout and cancellation"]
    A --> O
    O --> K
    K --> S
    O --> S
    style M fill:#bfdbfe,color:#111
    style S fill:#bbf7d0,color:#111
    style O fill:#fde68a,color:#111
```

| Data | Chosen structure | Reason |
|---|---|---|
| Product ID → Product | LinkedHashMap | Expected O(1) ID lookup with predictable display order |
| Customer ID → Customer | LinkedHashMap | Unique IDs and registration order |
| Customer ID → cart | HashMap | Each customer owns a separate inner map |
| Product ID → requested units | LinkedHashMap inside each cart | Adding the same ID increases quantity without a duplicate row |
| Order ID → Order | LinkedHashMap | Direct lookup and chronological insertion order |
| Order lines | List.copyOf applied to a list of immutable OrderLine records | Later cart or price changes cannot rewrite previous purchase details |

**Models in the solution.** Product stores ID, name, category, whole-rupee price, available quantity and brand.

Customer stores ID, name and address.

Order holds ID, customer ID, line items, total and status.

The precise customer fields, seed data, prices and menu commands are implementation choices because the displayed handout was unavailable.

**Complexity.** With P products, L distinct cart lines and N orders, ID lookup averages O(1), an unindexed catalogue filter scans O(P), checkout costs O(L) on average and customer history scans O(N).

If history searches dominate later, consider indexing order IDs by customer.

## 🧮 7. Walk through a purchase

**Class example** — Stock is 10 iPhones. A buyer requests two. Stock should become 8. An order for 11 should be rejected. Below, ₹80,000 is an illustrative price.

| Step | Cart | Available stock | Order state |
|---|---|---:|---|
| Register customer 1 | Empty | 10 | None |
| Add product 1 twice | 2 × ₹80,000 | 10 | None |
| Show total | ₹1,60,000 | 10 | None |
| Confirm purchase | Empty | 8 | Order 1 PLACED |
| Cancel before shipping | Empty | 10 | Order 1 CANCELLED |
| Try to cancel again | Empty | 10 | Rejected |

### Cart quantity logic from the reference solution

```java
void add(int customer, int id, int units) {
    Rules.check(units > 0, "Quantity must be positive");
    var cart = cart(customer);
    Product p = db.product(id);
    int q = Math.addExact(cart.getOrDefault(id,0), units);
    if (q > p.stock()) throw new OutOfStockException(p);
    cart.put(id,q);
}
```

1. Reject zero or negative units before touching the cart.
2. Resolve the customer and product. Unknown IDs raise a business error.
3. A missing product starts at quantity zero. Add the requested units to the existing amount. addExact also catches integer overflow.
4. Compare the **combined** quantity with stock. A customer who has 8 and adds 3 cannot bypass the limit of 10.
5. Save only the validated quantity. The reference solution reserves no inventory until checkout.

### Checkout logic from OrderService

```java
Order place(int customer) {
    List<OrderLine> lines = carts.lines(customer);
    Rules.check(!lines.isEmpty(), "Empty cart");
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

**Why two loops?** Imagine two phones and a mouse in the cart.

Someone changes mouse stock to zero.

Deducting the phones first would leave stock reduced after a failed checkout.

The first loop checks every line before the second changes any quantity.

Only then is the order saved and the cart cleared.

This implementation handles one console command at a time.

Its validation protects against the tested business failures. A concurrent production service would also need transaction or concurrency control across inventory, orders and cart updates.

### Order lifecycle

```mermaid
stateDiagram-v2
    [*] --> PLACED
    PLACED --> CONFIRMED
    CONFIRMED --> SHIPPED
    SHIPPED --> DELIVERED
    PLACED --> CANCELLED
    CONFIRMED --> CANCELLED
    DELIVERED --> [*]
    CANCELLED --> [*]
```

**Reference policies** — Admin advances one stage at a time.

Cancellation is allowed before shipping and restores stock once. A buyer must own the order.

Deletion is blocked while an item belongs to a cart or cancellable order.

Checkout shows the current price for confirmation.

Search is case-insensitive with inclusive price limits. IDs increase during a run.

Roles are menu options with no authentication.

These choices complete details that the spoken brief leaves open.

## 🧪 8. Tests to demonstrate

| Try this | Expected result |
|---|---|
| Enter invalid text for a number | Console explains the problem and returns to the role prompt |
| Register two customers, add a product for the first | Second cart stays empty |
| Add 11 when stock is 10 | OutOfStockException with available units |
| Order from an empty cart | Business rejection, no order |
| Reduce one product's stock after it enters a multi-item cart | Checkout fails with no partial deduction and cart intact |
| Change the catalogue price after purchase | Original order still shows the purchase price |
| Cancel someone else's order or cancel twice | Rejected, stock unchanged |
| Purchase exactly the remaining stock | Purchase succeeds and stock reaches zero |
| Ship an order and attempt cancellation | Rejected under the selected policy |

**What business exception did you create?** A concise answer after implementing the feature yourself is “I used OutOfStockException when the requested quantity exceeded available inventory. I checked at cart entry and again at checkout because stock can change. I also tested a failed second line to ensure the first product remained unchanged.”

<a id="lesson-65-run"></a>

## 💻 9. Run the reference project

Extract the ZIP. From its root, use **JDK 21**. The source list works in Windows Command Prompt, PowerShell and a Unix terminal.

```sh
javac -d out @sources.txt
java -cp out shop.Checks
java -cp out shop.Main
```

In Eclipse, create a Java 21 project and copy the extracted `src/shop` folder under the project's src directory.

Run Main.java or Checks.java as a Java Application.

Models.java groups the small package-private records, status and exception types.

**The test runner prints** `26 checks passed`. For the interactive demo, enter one answer per prompt. Each command returns to the role selection. Use lowercase command names.

| Goal | Inputs in order |
|---|---|
| Register | customer → 0 → Afnan → Bengaluru |
| View products | customer → 1 → all |
| Add two phones | customer → 1 → add → 1 → 2 |
| Confirm checkout | customer → 1 → place → yes |
| Check remaining stock | admin → id → 1 |
| Cancel | customer → 1 → cancel → 1 |
| Verify restored stock | admin → id → 1 |
| Finish | exit |

**Selected output from the tested demo**

```text
Customer[id=1, name=Afnan, address=Bengaluru]
Total INR 160000
Order[id=1, customerId=1, lines=[OrderLine[productId=1, name=iPhone 16, price=80000, quantity=2]], total=160000, status=PLACED]
Product[id=1, name=iPhone 16, category=Phone, price=80000, stock=8, brand=Apple]
Product[id=1, name=iPhone 16, category=Phone, price=80000, stock=10, brand=Apple]
```

The ZIP includes demo.txt and output.txt as test fixtures.

The application itself reads console input and keeps all business records in collections.

It begins with two sample products.

Sir's 100-product example illustrated scale.

## 📋 10. Sir's closing instructions

- **Where should I start?** Read the brief, identify the actors and sketch how one request travels between classes. A rough paper design is enough to begin. Sir expected students to move beyond isolated one-class exercises and connect several classes.
- **How long should I estimate?** The class suggested 8 to 40 working hours. Sir took the midpoint of 24 hours, using eight hours per working day. This was a classroom estimate. He wanted a first draft and clarity on the approach by the end of that day, followed by weekend work and a demo.
- **What counts as a demo?** Show a customer registering, finding products, adding items, purchasing and cancelling. Then show a failure and explain the state before and after. Be ready to defend your collection choices.
- **How much help should I take?** Sir encouraged students to ask for guidance when stuck, use AI sparingly for ideas and write their own code. He joked about empty seats after the assignment and reminded everyone that avoiding the task only delays the difficulty.
- **Team habits.** He offered follow-up help, said he would share the requirements document and asked the group to keep noise low so others could work. His larger point was that the e-commerce domain would stay familiar as the technology changed.

**Final revision prompt** — Close the reference project.

Sketch Product, Customer, Cart and Order from memory.

Explain how your design prevents overselling, protects previous order totals and rejects a repeated cancellation.

Then implement one path yourself.

---

[← Previous](64-Thread-Safe-Maps-Day-65.md) · [Class index](README.md) · [Next →](66-Mini-Project-2-Demo-Review-Day-67.md)
