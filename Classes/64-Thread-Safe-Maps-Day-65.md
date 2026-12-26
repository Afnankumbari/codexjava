<a id="lesson-64"></a>

## 64 - Thread-Safe Maps - Day 65

[← Previous](63-Iteration-and-Exceptions-Day-64.md) · [Class index](README.md) · [Next →](65-Mini-Project-E-Commerce-Day-66.md)

**📖 What is a thread-safe map?**

A thread-safe map allows multiple threads to use it while keeping its operations consistent.

Several safe calls can still interfere with one another. An **atomic operation** performs a change as one step from other threads' point of view.

**💡 Example** — Use `counts.merge("Java", 1, Integer::sum)` on a `ConcurrentHashMap` to update a count safely in one call.

# ☕ CF Thread Safe Maps day 65


**Two sellers read ₹10. One proposes ₹20 and the other ₹30. Can both updates succeed?** With ordinary `put`, both can succeed in sequence. With `replace(key, 10, newPrice)`, only the first can succeed while the price stays changed. And if the buyer saw ₹20 before the next update, the checkout policy decides what to charge.

> **Coverage** — These notes follow the available automatic captions from the Collections recap through the final checkout question. Playback buffered during the visual checks. The diagrams and product map reconstruct the spoken examples. Exact screen-only code remains unverified. The concurrency experiments are added practice, with console results from OpenJDK 21. All prices and product names are illustrative.

## 🟢 1. From yesterday's utility methods to thread safety

Sir greeted Saurabh and asked the class to recall fail-fast and fail-safe traversal, fixed-size lists and unmodifiable views. He then asked how to synchronize an existing HashMap.

| Requirement | API | What it does |
|---|---|---|
| Reverse a list | `Collections.reverse(list)` | Rearranges elements in place |
| Sort a list | `Collections.sort(list)` | Uses natural order unless a comparator is supplied |
| Keep the size fixed | `Arrays.asList(array)` | Permits replacement of existing positions |
| Restrict writes through a reference | `Collections.unmodifiableList(list)` | Provides a read-only view |
| Coordinate access to an existing map | `Collections.synchronizedMap(map)` | Returns a wrapper using a shared lock |

**Interview distinction.** Collection is an interface. Collections is a utility class. A read-only view can reflect edits made to its source. It gives no automatic coordination between threads.

### Program 1 · Who runs Hello World?

```java
class MainThread {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello from " + Thread.currentThread().getName());
        Thread customer = new Thread(
            () -> System.out.println("Order handled by " + Thread.currentThread().getName()),
            "customer-Akash");
        customer.start();
        customer.join();
        System.out.println("Finished");
    }
}
```

**Output**

```text
Hello from main
Order handled by customer-Akash
Finished
```

- A **thread** is a path of execution within a process. Threads have their own execution stacks and can share objects on the heap.
- The Java launcher starts the application and invokes main on the initial application thread, commonly named main. This explains messages beginning with `Exception in thread "main"`.
- A student asked where we wrote the code to create that thread. We supply the main method. The runtime handles its initial execution.
- The extra customer thread starts with `start()`. Calling `run()` directly would run the task on the caller. `join()` makes the caller wait until the worker finishes.

## 🛒 2. The product-price map

Sir started with a catalogue of roughly 10,000 products and later drew a larger example with 20,000. He imagined fetching prices from a database into application memory for fast searches.

**Reseller discussion.** A merchant can have a physical shop and also list stock on a marketplace.

Sir described offers of ₹1,80,000, ₹1,85,000 and ₹1,90,000 for the same phone.

He joked about receiving a stone instead of a phone and reminded students to acknowledge familiar concepts so the class could move forward.

### Program 2 · Reconstruct the product lookup

```java
import java.util.*;

class ProductPrices {
    public static void main(String[] args) {
        Map<String,Integer> prices = new HashMap<>();
        prices.put("iPhone 18", 180000);
        prices.put("Samsung S20", 45000);
        prices.put("LG", 24000);
        prices.put("Sony", 30000);
        System.out.println("Customer sees " + prices.get("iPhone 18"));
        Integer old = prices.put("iPhone 18", 185000);
        System.out.println("Previous " + old);
        System.out.println("Latest " + prices.get("iPhone 18"));
        System.out.println("Products " + prices.size());
    }
}
```

**Output**

```text
Customer sees 180000
Previous 180000
Latest 185000
Products 4
```

1. `Map<String,Integer>` associates product names with whole-rupee example prices. Java boxes the integer literals into Integer objects.
2. The first four puts create four mappings. A customer's get uses the product name as the key.
3. The seller's second put for the same phone returns the previous price and stores the replacement.
4. Size remains four. Changing a value leaves the key and its hash unchanged.

**Student — Are the 20,000 products actually 20,000 threads?** No.

Product count describes stored mappings.

Requests describe work.

Threads run the work. A server may reuse worker threads across requests. A login does not necessarily create a permanent thread.

Also, 20,000 mappings need not occupy 20,000 different buckets.

```mermaid
flowchart TD
    B["Customer · Akash or Surya"] --> R["Read task · get product"]
    S["Reseller or staff member"] --> W["Update task · put product and price"]
    R --> M["Shared product-price map"]
    W --> M
    M --> P["iPhone 18 · ₹1,80,000 becomes ₹1,85,000"]
    M --> O["Other products · Samsung, LG, Sony"]
    style M fill:#fde68a,color:#111
    style R fill:#bfdbfe,color:#111
    style W fill:#bbf7d0,color:#111
```

**Extra design point.** If two sellers own separate offers, use a key such as `OfferKey(productId, sellerId)`.

Two staff members editing the same offer still need conflict handling.

The single-key example deliberately models that second situation.

## 🔴 3. Race conditions · Explain the problem before naming the class

Sir asked the class to describe the danger in ordinary language first. A buyer sees one amount, a reseller changes it and the system may process an order using an outdated assumption.

Sir used breakfast while reading the newspaper, a phone call during breakfast and a message sent to the wrong person while watching reels to show overlapping activities.

**Race condition** — A correctness problem in which the result depends on the timing or order of operations that have not been coordinated sufficiently.

**Thread safety** — A component is thread-safe when it preserves its specified behaviour under concurrent use. A map can protect its own operations while a sequence such as read, calculate and write still loses an update.

**Important correction.** Concurrent reads alone can be fine. A fully constructed HashMap that is safely published and never modified can be shared for reading.

When threads also write, use suitable coordination.

The classroom joke about a free phone illustrates a feared business error.

Overlap alone does not predict a zero price.

### Program 3 · Extra lab — lose an update on a thread-safe map

```java
import java.util.*;
import java.util.concurrent.*;

class LostUpdate {
    public static void main(String[] args) throws Exception {
        Map<String,Integer> prices = Collections.synchronizedMap(new HashMap<>());
        prices.put("phone", 10);
        CyclicBarrier bothRead = new CyclicBarrier(2);
        ExecutorService workers = Executors.newFixedThreadPool(2);
        try {
            Callable<Void> raise = () -> {
                int seen = prices.get("phone");
                bothRead.await(5, TimeUnit.SECONDS);
                prices.put("phone", seen + 10);
                return null;
            };
            Future<Void> a = workers.submit(raise);
            Future<Void> b = workers.submit(raise);
            a.get();
            b.get();
            System.out.println("Expected 30, observed " + prices.get("phone"));
        } finally {
            workers.shutdownNow();
        }
    }
}
```

**Output**

```text
Expected 30, observed 20
```

**Why the result is reproducible.** The barrier forces both workers to finish reading before either can write.

The future calls wait for completion and report any worker failure.

The example uses a synchronized map so the problem can be isolated to the sequence of operations.

| Step | Worker A | Worker B | Stored price |
|---|---|---|---:|
| Start | — | — | 10 |
| Read | Saves 10 | Saves 10 | 10 |
| Calculate | 10 + 10 | 10 + 10 | 10 |
| First write | Stores 20 | Waiting to write | 20 |
| Second write | Finished | Stores 20 | 20 |

The two workers can swap roles and the result stays 20.

The business rule required **two increases**.

This differs from two sellers setting independent absolute prices, where the business must decide which proposal wins.

## 🔒 4. Collections.synchronizedMap

**Interview definition** — `Collections.synchronizedMap` wraps a map so that individual calls use the same lock. Use the returned wrapper for all access. Lock the wrapper while iterating over its views.

Sir compared the shared monitor to a single railway track. A local train can wait on a loop line while an express passes. The waiting train continues when the track is available.

**Student — Why keep separate read and write copies?** Sir asked who would bring the read copy up to date after ₹1,80,000 becomes ₹1,85,000.

Snapshot designs can work, but they need a publication strategy and a rule for how old the displayed price may be.

### Program 4 · Lock the complete operation

```java
import java.util.*;

class LockedPrices {
    public static void main(String[] args) throws InterruptedException {
        Map<String,Integer> prices = Collections.synchronizedMap(new HashMap<>());
        prices.put("phone", 10);
        Runnable raise = () -> {
            synchronized (prices) {
                int old = prices.get("phone");
                prices.put("phone", old + 10);
            }
        };
        Thread a = new Thread(raise);
        Thread b = new Thread(raise);
        a.start();
        b.start();
        a.join();
        b.join();
        synchronized (prices) {
            for (var entry : prices.entrySet()) System.out.println(entry);
        }
    }
}
```

**Output**

```text
phone=30
```

1. Keep the wrapper as the shared reference. Access through a retained raw HashMap reference would bypass its lock.
2. `synchronized (prices)` covers the read and write together. The same thread can enter the wrapper's synchronized methods while already holding that monitor. This property is called **reentrancy**.
3. The first worker reads 10 and writes 20. The second reads 20 and writes 30.
4. The final traversal shows locking the wrapper during iteration. When other threads can modify the map, synchronize on the returned map itself while traversing its views. The joins have already finished both workers here.

**Student — Does the first request always win?** Java intrinsic monitors provide no FIFO guarantee.

Neither arrival time nor thread priority establishes who gets the next turn.

If the business needs strict ordering, model it explicitly using a queue or version rules.

**Student — What is locked and what is blocked?** Sir used a locked room and a person waiting outside.

The thread holding the monitor has the lock. A competing thread waiting to enter that synchronized block is BLOCKED.

The wait depends on work inside the protected section and scheduling.

## 🟡 5. What happens when the catalogue grows?

Return to 20,000 products, thousands of customers and sellers changing prices.

While one wrapper call is in its critical section, a customer reading an unrelated Sony product through that same wrapper may have to wait.

Even two reads use the same monitor.

**Contention** occurs when multiple threads compete for a resource and some must wait.

With frequent requests, a single shared lock can reduce throughput.

Lock duration is the time spent in the protected operation. A synchronized map call does not automatically lock a customer's entire shopping session.

| Scenario | Shared wrapper | ConcurrentHashMap |
|---|---|---|
| Two ordinary reads | Same monitor serializes calls | Reads usually continue concurrently |
| Phone update and Sony read | Can contend on the same monitor | Read usually continues |
| Updates to independent keys | Serialized through one monitor | Can often continue independently |
| Two updates to one key | Individual calls serialized | Atomic per-key operations available |
| Several keys must change together | Cooperating callers can share an outer lock | Needs separate coordination for a multi-key invariant |

Sir mentioned sudden price changes during checkout and demand-based pricing. A pause in the user interface alone cannot establish that a Java monitor caused it.

Pricing services, network delay, inventory checks and business rules can also affect the result.

## 🔵 6. ConcurrentHashMap before and after Java 8

**ConcurrentHashMap** is a thread-safe hash-based implementation of ConcurrentMap designed for concurrent retrievals and a high degree of update concurrency.

Java introduced it in Java 5.

It rejects null keys and values.

### The older segment model

Sir drew 20 buckets, B0 through B19, in four groups of five. A **segment** represented a separately lockable region containing several buckets.

The numbers below are a teaching model.

Actual segment counts and internal tables depended on the implementation and configuration.

```mermaid
flowchart TD
    M["Illustrative Java 7 map"] --> A["Segment 0 · B0 to B4"]
    M --> B["Segment 1 · B5 to B9"]
    M --> C["Segment 2 · B10 to B14"]
    M --> D["Segment 3 · B15 to B19"]
    A --> P["B3 · phone update"]
    A --> L["B1 · another writer may wait"]
    C --> S["B12 · independent update"]
    style A fill:#fecaca,color:#111
    style C fill:#bbf7d0,color:#111
```

If the phone update and an LG update need the same segment lock, the writers can contend even though their keys differ. A Sony update in a separate segment can proceed. **Correction for interviews** — even in the older implementation ordinary reads usually avoided the segment write lock.

The classroom statement that every buyer in a locked segment must wait was too broad.

### Java 8 onward · CAS and local coordination

Sir introduced compare-and-swap after explaining the limitation of segment locks. Modern OpenJDK removed the old fixed-segment update design. The phrase “no locking anywhere” is too strong.

```mermaid
flowchart TD
    A["put key and value"] --> B["Spread key hash and locate bin"]
    B --> C{"Empty bin?"}
    C -->|Yes| D{"CAS installs node?"}
    D -->|Yes| E["Update count"]
    D -->|No| B
    C -->|No| F{"Table being transferred here?"}
    F -->|Yes| G["Help transfer or follow new table"]
    G --> B
    F -->|No| H["Coordinate on bin and recheck"]
    H --> I["Update existing value or insert node"]
    style D fill:#bfdbfe,color:#111
    style H fill:#fde68a,color:#111
```

- **Empty bin.** A writer can attempt to install a node atomically if the slot is still empty.
- **Occupied bin.** Many update paths synchronize locally on a bin head and verify that the head is still current. Colliding keys can therefore contend.
- **Reads.** Ordinary get operations usually do not acquire the update monitor. A read can overlap a write.
- **Resizing.** A thread seeing a forwarding node can follow the new table. Update paths may help transfer entries.
- **Evidence from the practice environment.** Inspecting OpenJDK 21's `ConcurrentHashMap.putVal` bytecode showed both `casTabAt` and `monitorenter`. These are implementation details. The public contract is the part to rely on in application code.

**Student — Does the thread still use the product hash?** Yes.

Key hashing locates a bin.

The price is the value, so changing ₹10 to ₹30 does not change the product key's hash.

Resizing can change a bin index because the table length changes.

HashMap and ConcurrentHashMap share broad ideas such as hashing and tree bins, but their update and resize algorithms differ.

## 🧮 7. Compare-and-swap with the ₹10, ₹20, ₹30 example

**CAS** is an atomic operation that compares a memory location's current value with an expected value and replaces it only if they match.

In Java, `AtomicInteger.compareAndSet(expected, update)` returns true on success and false on a mismatch.

### Program 5 · Reproduce one ordering of the two sellers

```java
import java.util.concurrent.atomic.AtomicInteger;

class PriceCas {
    public static void main(String[] args) {
        AtomicInteger price = new AtomicInteger(10);
        int seller1 = price.get();
        int seller2 = price.get();
        System.out.println("T1 success " + price.compareAndSet(seller1, 20));
        System.out.println("T2 success " + price.compareAndSet(seller2, 30));
        System.out.println("Buyer sees " + price.get());
        int fresh = price.get();
        System.out.println("Approved retry " + price.compareAndSet(fresh, 30));
        System.out.println("Latest " + price.get());
    }
}
```

**Output**

```text
T1 success true
T2 success false
Buyer sees 20
Approved retry true
Latest 30
```

This single-threaded replay fixes the ordering so you can see the exact comparison. It models the CAS idea with AtomicInteger. It does not claim every map price update uses this primitive directly.

| Action | Expected | Current before | Proposal | Result |
|---|---:|---:|---:|---|
| Both sellers read | — | 10 | — | Each remembers 10 |
| T1 attempts update | 10 | 10 | 20 | Success |
| T2 attempts update | 10 | 20 | 30 | Fails, current stays 20 |
| Buyer T3 reads | — | 20 | — | Receives 20 |
| T2 rereads and retries with approval | 20 | 20 | 30 | Success in this replay |

**Reverse the order.** In Sir's second explanation, Namdev finishes first and changes 10 to 30. The competing attempt expecting 10 now fails. The faster proposal can be either one.

**Sir's aircraft analogy.** A pilot approaching a runway can notice a last-minute problem and go around.

Similarly, a failed comparison tells the caller that its original assumption no longer holds.

Recheck the situation before trying again.

### Questions raised during the CAS explanation

- **Can both threads read 10?** Yes. What matters is that the comparison and replacement form one atomic action. With no intervening reset to 10, both competing updates cannot succeed using the same expected 10.
- **Is comparison done before and after the write?** The original read gives the expectation. The atomic comparison occurs as part of the conditional update. A separate check followed by an ordinary assignment leaves a race.
- **Does thread 100 wait for the previous 99?** A CAS attempt has no numbered queue. It can fail immediately on mismatch. Repeated retries can still cost time and individual progress is not guaranteed.
- **Can CPUs really run two threads at the same time?** Yes, different cores can execute in parallel. A single core can also interleave tasks. Atomicity for a shared location gives competing updates an observable order.
- **Is a failed CAS automatically retried?** A single compareAndSet returns false. A caller or higher-level algorithm decides whether to retry, recompute, reject or ask for confirmation.
- **Does the highest proposed price win?** No. Neither the thread scheduler nor CAS understands the seller's business goal. A higher price wins only if the application implements that rule.

### Program 6 · Extra lab with two real competing writers

```java
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

class CompetingWriters {
    public static void main(String[] args) throws Exception {
        AtomicInteger price = new AtomicInteger(10);
        CyclicBarrier ready = new CyclicBarrier(2);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            Future<Boolean> a = pool.submit(() -> {
                int old = price.get();
                ready.await(5, TimeUnit.SECONDS);
                return price.compareAndSet(old, 20);
            });
            Future<Boolean> b = pool.submit(() -> {
                int old = price.get();
                ready.await(5, TimeUnit.SECONDS);
                return price.compareAndSet(old, 30);
            });
            boolean first = a.get(), second = b.get();
            if (first == second || price.get() != (first ? 20 : 30))
                throw new AssertionError("Unexpected result");
            System.out.println("Exactly one update succeeded");
            System.out.println("Final price " + price.get());
        } finally {
            pool.shutdownNow();
        }
    }
}
```

**Output**

```text
Exactly one update succeeded
Final price 30
```

The barrier ensures both read 10. The assertion verifies that exactly one succeeds and the stored price matches that winner. The printed price can legitimately be **20 or 30** on another run.

## 🧰 8. Choose a map operation that expresses the business rule

The following are additional backend practice examples. Each solves a different version of the class problem.

| Requirement | Operation | Meaning |
|---|---|---|
| Publish a value regardless of previous price | `put(k,v)` | An existing mapping may be overwritten |
| Insert only if missing | `putIfAbsent(k,v)` | A competing insertion can win |
| Update only an expected price | `replace(k,old,new)` | Reports whether the conditional replacement succeeded |
| Add a delta | `merge(k,delta,Integer::sum)` | Combines with the current value atomically on ConcurrentHashMap |
| Recalculate from current state | `compute(k,fn)` | Applies one atomic remapping for the key |

### Program 7 · Reject a stale proposal

```java
import java.util.concurrent.*;

class ConditionalPrice {
    public static void main(String[] args) {
        ConcurrentMap<String,Integer> prices = new ConcurrentHashMap<>();
        prices.putIfAbsent("phone", 10);
        System.out.println(prices.replace("phone", 10, 20));
        System.out.println(prices.replace("phone", 10, 30));
        System.out.println(prices.get("phone"));
    }
}
```

**Output**

```text
true
false
20
```

The first replacement sees 10 and succeeds.

The second still expects 10 and fails.

At the API level this is an atomic conditional operation.

Calling `get`, checking the result in an if statement and calling `put` separately does not give the same guarantee.

### Program 8 · Apply both increases without losing either

```java
import java.util.concurrent.*;

class AtomicIncrease {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<String,Integer> prices = new ConcurrentHashMap<>();
        prices.put("phone", 10);
        Runnable raise = () -> prices.merge("phone", 10, Integer::sum);
        Thread a = new Thread(raise);
        Thread b = new Thread(raise);
        a.start();
        b.start();
        a.join();
        b.join();
        if (prices.get("phone") != 30) throw new AssertionError();
        System.out.println("After both increases " + prices.get("phone"));
    }
}
```

**Output**

```text
After both increases 30
```

Compare Program 3. Here the first operation changes 10 to 20. The other merges its delta into 20 and produces 30. Either execution order gives the same sum. Keep compute and merge callbacks short because other updates can wait while a calculation runs.

### Program 9 · Extra map traversal practice from Day 64

```java
import java.util.*;
import java.util.concurrent.*;

class CatalogueView {
    public static void main(String[] args) {
        ConcurrentHashMap<String,Integer> products = new ConcurrentHashMap<>();
        products.put("LG", 24000);
        products.put("Sony", 30000);
        var it = products.entrySet().iterator();
        products.put("Samsung", 45000);
        Set<String> seen = new TreeSet<>();
        while (it.hasNext()) seen.add(it.next().getKey());
        System.out.println("Visited " + seen);
        System.out.println("Final " + new TreeSet<>(products.keySet()));
    }
}
```

**Output**

```text
Visited [LG, Samsung, Sony]
Final [LG, Samsung, Sony]
```

The iterator is **weakly consistent**.

It may see Samsung and is allowed to miss it.

The sorted sets make the output readable.

ConcurrentHashMap itself does not promise sorted traversal. A single traversal is unsuitable when a report needs a guaranteed point-in-time snapshot.

## 💬 9. Buyer T3, garbage collection and checkout

**Student — If ₹30 is the new price, why did T3 see ₹20?** At the instant of the read, ₹20 could have been the latest completed update. A later price change does not rewrite an Integer value that the buyer's code has already retrieved. A concurrent read overlapping an update may observe the previous or new value.

**Student — What happens to the previous object during garbage collection?** Synchronization alone does not determine lifetime.

An ordinary map strongly references its keys and values.

Replacing a value removes that particular reference to the old value.

If another object or local variable still strongly references it, it remains reachable.

Eligibility for collection does not promise immediate reclamation.

**Student — Why can several people edit one product?** Sir suggested multiple staff members at a reseller.

Two edits might concern price or description.

Who is authorized, what counts as a valid price and how to resolve conflicting edits are separate application decisions.

**Student — Is pending order confirmation evidence of CAS failure?** No. A waiting screen alone cannot identify a cause.

Payment, inventory and external services may also be involved. A thread-safe in-memory map cannot guarantee that an order is saved after a crash.

### Program 10 · Extra checkout exercise with an offer version

Sir closed with two possible policies. A shop might honour the quoted amount for a period. A flight-booking service might ask the customer to accept a change during the booking window.

The following example chooses reconfirmation.

```java
import java.util.concurrent.*;

class Checkout {
    record OfferKey(String product, String seller) {}
    record Quote(int rupees, int version) {}
    public static void main(String[] args) {
        var offers = new ConcurrentHashMap<OfferKey, Quote>();
        var key = new OfferKey("iPhone 18", "Seller A");
        offers.put(key, new Quote(180000, 1));
        Quote cart = offers.get(key);
        offers.replace(key, cart, new Quote(185000, 2));
        Quote current = offers.get(key);
        System.out.println("Cart " + cart.rupees());
        System.out.println("Current " + current.rupees());
        if (cart.version() != current.version()) {
            System.out.println("Price changed. Ask for confirmation.");
        } else {
            System.out.println("Quote unchanged at this check.");
        }
    }
}
```

**Output**

```text
Cart 180000
Current 185000
Price changed. Ask for confirmation.
```

1. The composite key identifies a specific seller's offer. The immutable quote keeps amount and version together.
2. The cart keeps the first quote. Replacing the mapping publishes a different quote with version 2.
3. Reading again detects a different version. A version can also detect a change from 10 to 20 and back to 10, which a price-only comparison might miss.
4. This example stops at the prompt. Another update could occur after the check. In a multi-server application, validate the expected version and record the order atomically in the authoritative storage system. A map in one JVM cannot enforce a rule across all servers.

## 🎤 10. Interview revision sheet

Sir suggested writing the synchronized-map comparison on one sheet and revising it often. He wanted candidates to explain **why** each approach was introduced before naming implementation details.

| Feature | HashMap | Collections.synchronizedMap over HashMap | ConcurrentHashMap |
|---|---|---|---|
| Built-in thread safety | No | Yes, through the wrapper | Yes |
| Read behaviour | Safe for shared read-only use after safe publication | Uses common monitor | Usually non-blocking |
| Update coordination | Caller responsible | One shared monitor | CAS and local coordination in modern OpenJDK |
| Null keys and values | One null key, null values allowed | Same as underlying HashMap | Neither allowed |
| Iteration | Fail-fast on a best-effort basis | Hold wrapper lock throughout traversal when shared with writers | Weakly consistent |
| Typical choice | Local data | Simple shared state with low contention | Many concurrent lookups and independent key updates |

**A spoken answer you can practise**

> I would first check whether the map changes after publication. A read-only catalogue may only need a safely published HashMap. With shared updates, a synchronized wrapper is simple, but unrelated calls compete for one monitor. ConcurrentHashMap usually lets reads continue during updates and offers atomic operations such as merge and conditional replace. I would choose the operation based on whether the business wants to accumulate changes or reject a stale edit.

**Five checks before the next class**

1. Explain why Program 3 ends at 20 even though each individual map call is synchronized.
2. Name the object you lock when iterating a synchronized map.
3. Draw two independent keys sharing a segment or bucket and explain which writers might contend.
4. Change Program 5 so the ₹30 seller goes first. Predict both boolean results.
5. Explain to a customer why the cart amount could differ from the current price without assuming data corruption.

**Run the ZIP** — Extract it, open a terminal in the extracted folder and run `java src/LostUpdate.java` with JDK 21.

Compare it with `java src/LockedPrices.java` and `java src/AtomicIncrease.java`.

Each file runs independently.

The expected folder contains observed console output.

Programs 6 and 9 show outcomes that can vary.

**Reference links** · [Java 21 ConcurrentHashMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ConcurrentHashMap.html) · [Collections synchronized wrappers](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Collections.html) · [AtomicInteger](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/atomic/AtomicInteger.html) · [OpenJDK 21 implementation](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/concurrent/ConcurrentHashMap.java)

---

[← Previous](63-Iteration-and-Exceptions-Day-64.md) · [Class index](README.md) · [Next →](65-Mini-Project-E-Commerce-Day-66.md)
