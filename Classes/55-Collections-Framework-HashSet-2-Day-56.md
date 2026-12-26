<a id="lesson-55"></a>

## 55 - Collections Framework - HashSet 2 - Day 56

[← Previous](54-HashSet-2-Day-55.md) · [Class index](README.md) · [Next →](56-HashSet-and-Treeification-Day-57.md)

**📖 How do equals and hashCode work together?**

`equals()` defines when two objects count as equal. `hashCode()` gives an integer used in hash-based storage.

Equal objects must have the same hash code. Different objects can also share a hash code. Override both methods together.

**💡 Example** — If student ID defines equality, use the ID in both methods. Avoid changing it while the student is in a hash set.

# ☕ Collections Framework HashSet 2 Day 56


> **Recording check** — This upload appears to repeat Day 55. The duration, sequence of examples, classroom questions and closing discussion match. The notes below reuse the matching material. For fresh practice, go to Programs 11 and 12 at the end.

**Sir’s central question** — Suppose Bangalore and Delhi land in bucket 4. How does Java keep both cities, reject a second Bangalore and still find Delhi?

**Interview answer** — A HashSet uses a HashMap internally. A hash narrows the search to one bucket.

Within that bucket Java checks candidate keys for equality.

An equal key represents an existing member.

An unequal key can share the bucket.

This is why a collision does not automatically mean a duplicate.

> 📌 These notes follow the available auto-captions through the closing discussion. The player buffered. Six sampled previews included notes and an Eclipse editor, but fine text was unreadable. Programs and diagrams reconstruct the spoken examples or provide extra practice. Screen-only details may be missing. Discussions are paraphrased. Outputs were generated on OpenJDK 21.

**Practice** — Extract the ZIP. Run `java src/CityDemo.java` from the extracted folder or open `src` in Eclipse. Use JDK 21. Each program has its own output under `expected`. Program 8 needs an extra VM option. Keep the intentional compiler error in `compiler-lab` outside your regular source folder.

## 🟦 1. Recap and the first city example

Sir began by asking what a Set guarantees. The important word is **uniqueness**. Ordering and null handling depend on the implementation.

| Type | Interview definition | Iteration |
|---|---|---|
| `Set<E>` | An interface for a collection without duplicate elements | Depends on implementation |
| `HashSet<E>` | A hash-table-backed set that permits one null | No order guarantee |
| `LinkedHashSet<E>` | A hash-based set with links recording encounter order | Ordinary adds preserve insertion order |
| `TreeSet<E>` | A sorted set using natural ordering or a comparator | Sorted order |

**Student question** — What is the difference between Set and HashSet? Set defines the contract. HashSet is a concrete class that implements it. In `Set<String> cities = new HashSet<>();` the left side decides which methods the compiler allows and the right side creates the implementation.

### Program 1 · Reconstruct the opening demonstration

```java
import java.util.*;
class CityDemo {
    public static void main(String[] args) {
        Set<String> cities = new HashSet<>();
        for (String city : List.of("BLR", "Delhi", "Mumbai", "Ahmedabad",
                                   "Ahmedabad", "Hyderabad")) {
            boolean changed = cities.add(city);
            System.out.println(city + " " + changed + " size=" + cities.size());
        }
        System.out.println(cities);
    }
}
```

**Output**

```text
BLR true size=1
Delhi true size=2
Mumbai true size=3
Ahmedabad true size=4
Ahmedabad false size=4
Hyderabad true size=5
[Ahmedabad, Delhi, BLR, Mumbai, Hyderabad]
```

1. The input list keeps every attempt. The set stores distinct members.
2. The first Ahmedabad changes the set. The second returns `false` and leaves size at four.
3. Hyderabad is a different city. Even if it shared Ahmedabad’s bucket, both could survive.
4. The final print uses iteration order. Sir pointed out that Bangalore was added first but appeared elsewhere. Your output order can vary.

**Why unordered?** Bucket placement depends on the key’s hash and table length.

Ordinary HashSet does not keep a separate insertion sequence.

The iteration order may look stable across several runs.

That observation creates no guarantee.

## 🧮 2. Sir’s first sketch • Find a bucket without scanning every city

Sir first drew seven positions numbered 0–6 and assigned example destinations to BLR, Delhi and Ahmedabad.

He then switched to an eight-slot table.

Treat the first drawing as a sketch.

OpenJDK uses power-of-two table lengths.

With seven slots, a mask of six would leave some positions unreachable.

- **Hash code** is the integer returned by `hashCode()`. Equal objects must have the same hash. Distinct objects can share it.
- **Spread hash** mixes upper bits into lower bits so they can influence bucket selection even in a small table.
- **Bucket** is a table slot that can reference a group of entries.
- **Capacity** counts slots. **Size** counts elements stored across all slots.

### Program 2 · Extra calculation for the eight-slot sketch

```java
class CityBuckets {
    public static void main(String[] args) {
        for (String city : new String[]{"BLR", "Delhi", "Chennai", "Ahmedabad",
                                        "Ahmedabad", "Hyderabad", null}) {
            int h = city == null ? 0 : city.hashCode();
            int spread = h ^ (h >>> 16);
            System.out.println(city + " raw=" + h + " spread=" + spread
                               + " bucket=" + (spread & (8 - 1)));
        }
    }
}
```

**Output**

```text
BLR raw=65864 spread=65865 bucket=1
Delhi raw=65915436 spread=65915329 bucket=1
Chennai raw=-1887669656 spread=-1887634156 bucket=4
Ahmedabad raw=283762089 spread=283757888 bucket=0
Ahmedabad raw=283762089 spread=283757888 bucket=0
Hyderabad raw=694818116 spread=694828078 bucket=6
null raw=0 spread=0 bucket=0
```

**Dry run for BLR** — The raw hash is 65864.

Shifting right by 16 with zero fill gives 1. XOR produces 65865.

The mask `8 - 1` is binary `111`.

Keeping the last three bits gives **index 1**.

The same spread hash gives **9** with Day 54’s 16-slot table.

Sir’s arithmetic analogy was `x + y = z`. Keep both inputs fixed and the result repeats. The same key can move when capacity changes. The caption’s “percent” refers here to bitwise AND, written `&`.

**Student doubt** — Does the spread step change the basic explanation?

It changes the hash used for indexing.

Java still chooses a bucket and checks candidate keys.

Spreading cannot separate two identical raw hashes.

### Program 3 · Why does null go to zero?

```java
import java.util.*;
class NullCheck {
    public static void main(String[] args) {
        Set<String> cities = new HashSet<>();
        System.out.println(cities.add(null));
        System.out.println(cities.add(null));
        System.out.println(cities.add(""));
        System.out.println(cities.contains(null));
        System.out.println(cities.size());
    }
}
```

**Output**

```text
true
false
true
true
2
```

Calling a method on a null reference would throw `NullPointerException`.

The map handles null separately and uses hash zero.

The empty string also has hash zero.

They are distinct, so size reaches two. A second null is a duplicate.

## 🟩 3. The second sketch • What lives inside the array?

Sir asked the class to picture an eight-slot table. He assumed BLR goes to 4 and Chennai to 2. Then he introduced Delhi at 4. When he accidentally called Delhi “Chennai” again, a student corrected him. He joked about his fondness for Chennai and reminded the class to follow the logic even if an interviewer switches cities.

**Memory model** — A HashSet holds a map.

Each element becomes a map key.

The map uses the same dummy value, `PRESENT`, for every key.

In an ordinary chain each node holds a spread hash, key, value and next reference.

```mermaid
flowchart TD
    S["HashSet"] --> M["HashMap"]
    M --> T["Table of 8 slots"]
    T --> B["Slot 2"]
    T --> C["Slot 4"]
    B --> N["Chennai · next is null"]
    C --> L["BLR"]
    L -->|next| D["Delhi · next is null"]
    N --> P["Shared PRESENT"]
    L --> P
    D --> P
    style L fill:#bfdbfe,color:#111
    style D fill:#fde68a,color:#111
    style P fill:#bbf7d0,color:#111
```

**Read the picture** — Three keys occupy two slots.

Chennai and BLR are heads of separate chains. BLR and Delhi belong to the same chain.

Empty slots hold null. A one-node chain has `next == null`.

No separate `java.util.LinkedList` object is allocated per slot.

### Program 4 · Make Sir’s assumed positions happen on purpose

This added teaching key forces the example hashes. Real String values use Program 2’s results.

```java
import java.util.*;
class ForcedCities {
    record City(String name) {
        @Override public int hashCode() {
            return name.equals("Chennai") ? 2 : 4;
        }
    }
    public static void main(String[] args) {
        Set<City> cities = new HashSet<>(8);
        for (String name : List.of("BLR", "Chennai", "Delhi", "BLR", "Delhi")) {
            boolean inserted = cities.add(new City(name));
            System.out.println(name + " inserted=" + inserted + " size=" + cities.size());
        }
        System.out.println(cities.contains(new City("Delhi")));
        System.out.println(cities.contains(new City("Mumbai")));
    }
}
```

**Output**

```text
BLR inserted=true size=1
Chennai inserted=true size=2
Delhi inserted=true size=3
BLR inserted=false size=3
Delhi inserted=false size=3
true
false
```

| Attempt | Bucket | What Java finds | Outcome |
|---|---|---|---|
| BLR | 4 | Empty slot | Create head node |
| Chennai | 2 | Empty slot | Create another head |
| Delhi | 4 | BLR has the same hash but a different name | Append Delhi |
| New BLR | 4 | Equal first key | Return false |
| New Delhi | 4 | BLR differs, Delhi matches | Return false |
| Find Mumbai | 4 | Neither key matches | Return false |

The record generates equality from the name. The overridden hash deliberately puts most cities together. This is useful for a lab and poor for a production city directory.

## 🔁 4. Internal working of add • The steps to explain aloud

1. `set.add(element)` delegates to the backing map with the element as key and `PRESENT` as value.
2. Calculate the spread hash, using zero for null.
3. Allocate the table if necessary. Compute `(length - 1) & spread`.
4. If the slot is empty, install a node. There is no stored key to compare.
5. If occupied, inspect the candidate’s stored hash. A different full hash rules out a match even when the bucket number is identical.
6. For matching hashes, the same reference is enough. Otherwise, for a non-null incoming key, Java can call `incoming.equals(stored)`.
7. If a match exists, keep the existing key. The map returns the old placeholder, so the set returns `false`.
8. If no match exists anywhere in the bin, insert the new entry, increase size and check growth. A new mapping returns null from the map, so the set returns `true`.

```mermaid
flowchart TD
    A["Select bucket"] --> B{"Candidate available?"}
    B -->|No| C["Insert and return true"]
    B -->|Yes| D{"Same full hash?"}
    D -->|No| E["Move to next node"]
    D -->|Yes| F{"Same reference or equal key?"}
    F -->|Yes| G["Return false"]
    F -->|No| E
    E --> B
    style C fill:#bbf7d0,color:#111
    style G fill:#fecaca,color:#111
```

This diagram covers ordinary chains. A tree bin uses a different search procedure.

### Program 5 · Student doubt — Does equals run against an empty bucket?

```java
import java.util.*;
class EqualsTrace {
    record Key(String label, int hash) {
        @Override public int hashCode() { return hash; }
        @Override public boolean equals(Object obj) {
            System.out.println("equals called by " + label);
            return obj instanceof Key k && hash == k.hash && label.equals(k.label);
        }
    }
    public static void main(String[] args) {
        Set<Key> set = new HashSet<>(8);
        Key first = new Key("BLR", 4);
        System.out.println("empty " + set.add(first));
        System.out.println("same reference " + set.add(first));
        System.out.println("equal copy " + set.add(new Key("BLR", 4)));
        System.out.println("same bucket only " + set.add(new Key("Pune", 12)));
        System.out.println("equal hash " + set.add(new Key("Delhi", 4)));
    }
}
```

**Output**

```text
empty true
same reference false
equals called by BLR
equal copy false
same bucket only true
equals called by Delhi
equal hash true
```

- No trace appears before the first insertion. Sir asked the student to step back and identify which object Java could possibly compare against in an empty slot.
- Reusing `first` passes the reference check. An equal copy needs a content comparison.
- Both `4 & 7` and `12 & 7` give 4. Pune has a different stored hash, so Java skips equality against BLR.
- Delhi has hash 4. The trace identifies Delhi as the caller. The classroom shorthand compared the existing element to the new one. Proper equals implementations are symmetric.

**Another doubt** — If the same element comes again, does Java create a second chain? The original node stays. A duplicate creates no additional entry. Two unequal keys can share the same chain.

**Why can hashes repeat?** A student pointed out that an int has limited space.

There are only 2³² possible int patterns and vastly more possible strings.

Collisions are expected.

An application can also define its own hash function, as Program 4 did.

There is no fixed probability that applies to every workload.

## 🔎 5. Student discussion • How do we retrieve the right city?

A student asked whether two entries at the same index might confuse the caller. Sir asked Shreya to imagine designing a paid `get("BLR")` method. If the caller already supplied BLR and the set holds only cities, what extra information would it return?

| Question | Appropriate operation | Result |
|---|---|---|
| Is BLR supported? | `cities.contains("BLR")` | boolean |
| What is the third city in a list? | `list.get(2)` | Element at position 2 |
| What weather report belongs to BLR? | `reports.get("BLR")` | Associated value or null |
| How do I display all cities? | Enhanced for loop | Visit each member |

**Compiler exercise** — Try this separately. The compiler diagnostic is in the ZIP.

```text
class Lab1 {
    public static void main(String[] args) {
        java.util.Set<String> cities = new java.util.HashSet<>();
        cities.add("BLR");
        System.out.println(cities.get(4));
    }
}
```

A Set exposes no positional `get`.

Buckets can be empty, hold multiple entries or change after growth.

To print the query if present, use `if (cities.contains(city)) System.out.println(city);`.

If you need a stored customer object by ID, a map is usually a better model.

### Program 6 · Count comparisons when searching a chain

```java
import java.util.*;
class SearchChain {
    static int comparisons;
    record City(String name) {
        @Override public int hashCode() { return 4; }
        @Override public boolean equals(Object obj) {
            comparisons++;
            return obj instanceof City c && name.equals(c.name);
        }
    }
    public static void main(String[] args) {
        Set<City> cities = new HashSet<>();
        for (String name : List.of("Delhi", "Chennai", "BLR"))
            cities.add(new City(name));
        for (String name : List.of("Delhi", "BLR", "Pune")) {
            comparisons = 0;
            boolean found = cities.contains(new City(name));
            System.out.println(name + " found=" + found + " checks=" + comparisons);
        }
        System.out.println(cities.remove(new City("Delhi")));
        System.out.println(cities.size());
        System.out.println(cities.contains(new City("BLR")));
    }
}
```

**Output**

```text
Delhi found=true checks=1
BLR found=true checks=3
Pune found=false checks=3
true
2
true
```

**Dry run** — Every key has hash 4.

Resetting the counter removes the comparisons made during insertion.

Delhi matches immediately. BLR matches after Delhi and Chennai fail.

Pune reaches the end with no match.

Removing the head makes Chennai the first node, and BLR remains reachable.

### ⏱️ Interview follow-up • Is it O(1) or O(n)?

Sir described interviews as two-way conversations. Start with the usual case, then explain what happens if the interviewer places 100 entries in one chain.

| Work | Cost under the stated assumptions |
|---|---|
| Compute an index from a ready hash | O(1) |
| Add, contains or remove with well-distributed hashes | Expected O(1), amortized for add |
| Walk a chain of k entries | O(k) worst case |
| Walk a chain containing all n entries | O(n) worst case |
| Read size | O(1) |
| Iterate through the entire set | O(capacity + size) |

These estimates assume cheap equality and hashing. A long String or complex key can add work.

**Modern Java clarification** — OpenJDK 21 can convert a crowded chain to a red-black tree.

In ordinary successive insertions, adding a ninth entry to a chain of eight can request conversion.

Below 64 slots, the implementation tries growing the table first. A tree can give logarithmic lookup when keys can be ordered effectively.

Avoid promising O(log n) for every equal-hash key type.

## 🧱 6. Why use links inside a bucket? How is size counted?

A student suggested using ArrayList in each bucket.

Sir asked what happens if a long bin loses its first element.

An array-backed list normally shifts later references. A chain can reconnect neighbours after the relevant node and predecessor are known.

An array can also need a larger allocation as it grows.

**Added engineering context** — Both designs are possible.

Arrays can have better memory locality. A chain can reuse the entry’s own next field.

Java’s ordinary bin needs no extra list container.

Searching for a node can still be linear.

### Program 7 · Extra lab for Sir’s ten-node question

Sir asked what would happen if Chennai arrived after ten entries. This small model deliberately keeps a plain chain so you can trace every comparison without JDK tree conversion.

```java
class TenNodes {
    record Node(String city, Node next) {}
    static Node head;
    static int size;
    static void add(String city) {
        int checks = 0;
        for (Node p = head; p != null; p = p.next()) {
            checks++;
            if (city.equals(p.city())) {
                System.out.println("duplicate checks=" + checks + " size=" + size);
                return;
            }
        }
        head = new Node(city, head);
        size++;
        if (size >= 11) System.out.println("added checks=" + checks + " size=" + size);
    }
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) add("City" + i);
        add("Chennai");
        add("Chennai");
        add("City1");
    }
}
```

**Output**

```text
added checks=10 size=11
duplicate checks=1 size=11
duplicate checks=11 size=11
```

Each node stores a city and the previous head.

The loop follows next references.

An early return prevents a duplicate.

After ten failed comparisons Chennai becomes member eleven.

This model inserts at the front, so the next Chennai matches immediately.

City1 is now at the tail. **One occupied bucket can hold eleven members.**

## 📈 7. The seven-slot question • When does capacity increase?

A student asked how Java handles 75% of seven.

Sir suggested starting with 16 or 32 so the threshold is easier to see.

The missing detail is the difference between a requested capacity and an allocated table length.

- **Load factor** is the configured ratio used to determine the ordinary growth threshold. The default is 0.75.
- **Threshold** is the size limit used by the ordinary resize check. Growth normally occurs when a successful insertion makes size exceed it.
- **Resize** creates a larger table and distributes the existing entries across it.

### Program 8 · Inspect actual OpenJDK 21 fields

Run `java --add-opens=java.base/java.util=ALL-UNNAMED src/CapacityLab.java`.

In Eclipse put `--add-opens=java.base/java.util=ALL-UNNAMED` under Run Configurations → Arguments → VM arguments for this lab only.

Private fields are implementation details.

```java
import java.util.*;
import java.lang.reflect.Field;
class CapacityLab {
    static Object read(Object obj, String name) throws Exception {
        Field f = obj.getClass().getDeclaredField(name);
        f.setAccessible(true);
        return f.get(obj);
    }
    public static void main(String[] args) throws Exception {
        for (int request : new int[]{7, 16}) {
            Set<Integer> set = new HashSet<>(request);
            Object map = read(set, "map");
            int limit = request == 7 ? 6 : 12;
            for (int i = 1; i <= limit + 1; i++) {
                set.add(i);
                if (i == limit) set.add(i);
                if (i == 1 || i >= limit) {
                    Object[] table = (Object[]) read(map, "table");
                    System.out.println("requested=" + request + " size=" + set.size()
                        + " slots=" + table.length + " threshold=" + read(map, "threshold"));
                }
            }
        }
    }
}
```

**Output**

```text
requested=7 size=1 slots=8 threshold=6
requested=7 size=6 slots=8 threshold=6
requested=7 size=7 slots=16 threshold=12
requested=16 size=1 slots=16 threshold=12
requested=16 size=12 slots=16 threshold=12
requested=16 size=13 slots=32 threshold=24
```

**What settles the question?** Mathematically, 7 × 0.75 is 5.25.

OpenJDK rounds a request of 7 up to 8 slots on first allocation.

The actual threshold is 8 × 0.75 = 6. A duplicate at size six changes nothing.

The seventh distinct integer grows the table to 16.

With a request of 16, the thirteenth distinct integer grows it to 32.

**Debugging exercise from class**

1. Open ForcedCities and stop on `cities.add(new City(name))`.
2. In Eclipse Variables, disable Show Logical Structure if you only see a compact set of members.
3. Step over with F6. Expand `cities → map → table`. Inspect slot 4 after BLR, then slot 2 after Chennai.
4. After Delhi, open `table[4].next.key`. Verify that Delhi is reachable through BLR.
5. Compare `size` and the chain before and after both duplicate attempts. Check the shared placeholder under `value`.
6. Switch to EqualsTrace. Put a breakpoint inside `equals` and predict which calls reach it.

## 🌤️ 8. Is HashSet compulsory in a project?

Sir joked that air and water are compulsory and everything else depends on the requirement. A student wanted to print the city after checking membership.

Sir explained that the boolean usually controls a decision.

In a weather application, first decide whether the city is supported, then fetch the weather elsewhere.

### Program 9 · Weather application reconstruction

```java
import java.util.*;
class WeatherDemo {
    public static void main(String[] args) {
        Set<String> allowed = new HashSet<>(List.of("BLR", "Delhi", "Chennai"));
        Map<String, String> reports = Map.of("BLR", "Cloudy", "Delhi", "Sunny");
        for (String city : List.of("BLR", "Pune", "Chennai")) {
            if (!allowed.contains(city)) {
                System.out.println(city + " unsupported");
                continue;
            }
            System.out.println(city + " " + reports.getOrDefault(city, "report pending"));
        }
    }
}
```

**Output**

```text
BLR Cloudy
Pune unsupported
Chennai report pending
```

The reports are invented test data. BLR passes the membership check and has a report.

Pune fails the check and skips the lookup.

Chennai is allowed even though its report has not arrived.

This distinction explains why the example uses two collections.

When every supported city always has a report, `reports.containsKey(city)` may be enough.

## 🔤 9. Final student question • Is lowercase blr a duplicate or an update?

### Program 10 · Same reference, equal copy and different case

```java
import java.util.*;
class CaseCheck {
    public static void main(String[] args) {
        String original = new String("BLR");
        String copy = new String("BLR");
        System.out.println(original == copy);
        System.out.println(original.equals(copy));
        Set<String> exact = new HashSet<>();
        Set<String> normalized = new HashSet<>();
        for (String city : List.of(original, copy, "blr", " BLR ")) {
            boolean a = exact.add(city);
            boolean b = normalized.add(city.strip().toUpperCase(Locale.ROOT));
            System.out.println("[" + city + "] exact=" + a + " normalized=" + b);
        }
        System.out.println(exact.size() + " / " + normalized.size());
    }
}
```

**Output**

```text
false
true
[BLR] exact=true normalized=true
[BLR] exact=false normalized=false
[blr] exact=true normalized=false
[ BLR ] exact=true normalized=false
3 / 1
```

1. The two String objects have different identities. Their text is equal, so the second insertion fails.
2. Lowercase blr differs from uppercase BLR under String equality. Adding it creates a new member and leaves BLR unchanged.
3. The spaces in the last input are part of the original text.
4. The added normalization example strips surrounding whitespace and uses a consistent case before insertion. Apply the same rule to lookup and removal if the requirement treats those variations as identical.

**Key interview point** — A different Java object can still be a duplicate. A different spelling can represent a new member.

State the business rule first, then explain how your equality and hash code implement it.

Avoid changing fields used by those methods while the object is stored.

## 🎤 10. Sir’s closing revision challenge

Sir asked students to practise explaining the sequence aloud, volunteer to present it, and write code for doubts that remained unclear.

He connected the same hashing idea to HashMap, LinkedHashMap, HashSet and LinkedHashSet.

| Operation | HashSet | HashMap |
|---|---|---|
| Store data | `add(city)` | `put(city, report)` |
| Equal key arrives | Existing member stays, returns false | Replaces mapped value, returns previous value |
| Check membership | `contains(city)` | `containsKey(city)` |
| Retrieve associated information | No separate user value | `get(city)` |
| Count | Distinct elements | Distinct keys |

### Answer to practise aloud

> I used a HashSet to check which cities our application supports. It stores each city as a key in a backing HashMap. Java computes a spread hash and uses the table length to select a bucket. An empty bucket accepts a new node. In an occupied bucket, Java checks matching hashes and then reference identity or equality. An equal key makes add return false. A different key can share the bucket. Contains follows the same lookup process. Basic operations usually take constant time with good hash distribution, but collisions can increase the work.

### Quick self-test

- [ ] Draw BLR and Delhi in slot 4 with Chennai in slot 2. Explain why size is three.
- [ ] Explain why an empty bucket does not need an equals call.
- [ ] Predict the result of inserting a different object with equal content.
- [ ] Explain how hashes 4 and 12 can share a bucket without an equals call.
- [ ] Calculate when a request for seven slots first grows in Program 8.
- [ ] Explain why an unsupported city and a missing weather report are different outcomes.

**Technical references** · [Java 21 HashSet](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashSet.html) · [OpenJDK HashSet implementation](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/HashSet.java) · [OpenJDK HashMap implementation](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/HashMap.java)

## 🧪 11. Extra practice • Can the set lose sight of its own member?

These two labs extend the lecture for interview practice. They were added for this README.

### Program 11 · A mutable key

Predict the three results after changing the ID. Can the set contain one element while `contains` returns false for that same reference?

```java
import java.util.*;
class MutableKey {
    static final class Customer {
        int id;
        Customer(int id) { this.id = id; }
        public int hashCode() { return id; }
        public boolean equals(Object o) {
            return o instanceof Customer c && id == c.id;
        }
    }
    public static void main(String[] args) {
        Set<Customer> customers = new HashSet<>();
        Customer c = new Customer(4);
        customers.add(c);
        System.out.println(customers.contains(c));
        c.id = 5;
        System.out.println(customers.size());
        System.out.println(customers.contains(c));
        System.out.println(customers.remove(c));
        c.id = 4;
        System.out.println(customers.remove(c));
    }
}
```

**Output**

```text
true
1
false
false
true
```

| Step | What happened in this run |
|---|---|
| Add ID 4 | A node stores the original spread hash in bucket 4 |
| Change ID to 5 | The object changes. The table receives no instruction to move the node |
| Search or remove | The new lookup starts in bucket 5 and misses the original entry |
| Restore ID 4 | The lookup reaches the original entry and removal succeeds |

**Interview takeaway** — Changing equality-relevant fields while an object belongs to a set makes its behaviour unspecified.

This run illustrates one possible failure.

Use a stable immutable ID.

If a change is essential, remove the entry before changing it and check whether reinsertion succeeds.

### Program 12 · What happens to a collision after resizing?

Day 55’s example used hashes 4 and 12. Find the first capacity where these two small integers stop sharing a bucket.

```java
import java.util.*;
class SplitBucket {
    static int slot(int key, int length) {
        return (key ^ (key >>> 16)) & (length - 1);
    }
    public static void main(String[] args) {
        Set<Integer> ids = new HashSet<>(8);
        for (int id : new int[]{4, 12, 1, 2, 3, 5}) ids.add(id);
        System.out.println("size before = " + ids.size());
        for (int length : new int[]{8, 16}) {
            if (length == 16) ids.add(6);
            System.out.println("length " + length + " slots "
                + slot(4, length) + " and " + slot(12, length));
            System.out.println(ids.contains(4) + " " + ids.contains(12));
        }
    }
}
```

**Output**

```text
size before = 6
length 8 slots 4 and 4
true true
length 16 slots 4 and 12
true true
```

1. The first six unique integers reach the usual threshold for eight slots. Both 4 and 12 end in the same three bits, `100`.
2. Adding 6 brings size to seven. With this input, OpenJDK 21 grows the table to 16.
3. The new mask keeps four bits. Now `0100` and `1100` select different buckets. Membership survives the split.
4. The helper calculates predicted slots. Program 8 shows how to inspect actual table lengths.

**Follow-up** — Would growing the table separate two unequal objects with exactly the same spread hash? No. Both use the same mask at every capacity, so Java still needs a key comparison.

---

[← Previous](54-HashSet-2-Day-55.md) · [Class index](README.md) · [Next →](56-HashSet-and-Treeification-Day-57.md)
