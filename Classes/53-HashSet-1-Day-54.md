<a id="lesson-53"></a>

## 53 - HashSet 1 - Day 54

[← Previous](52-LinkedList-1-Day-53.md) · [Class index](README.md) · [Next →](54-HashSet-2-Day-55.md)

**📖 What is a HashSet?**

A `HashSet` stores unique elements. It does not promise a particular order when you read them.

It uses a `HashMap` internally. The elements act as keys. Adding an equal element again returns false.

**💡 Example** — Add `"Java"`, `"SQL"` and `"Java"`. The size is 2, whichever item you see first.

# ☕ HashSet 1 day 54


**Classroom puzzle** — You add BLR twice. How can Java spot the second BLR without comparing it with every city? And why does the calculator show **8** when the debugger shows **9**?

**Interview answer** — A `HashSet` stores unique elements using a backing `HashMap`.

The element’s hash helps locate a bucket.

Inside that bucket Java checks for an equal key.

Adding an existing element returns `false` and leaves the set unchanged.

With well-distributed hashes, basic operations take expected constant time.

> 📌 These notes follow the available auto-captions from opening recap through closing questions. I checked previews of the classroom sketch, calculator and editor. Playback buffered and the previews were too small to confirm every line. The code and diagrams are reconstructions or labelled extra practice. The discussions are paraphrased. All displayed program outputs were generated on OpenJDK 21. Implementation details can vary across JDKs.

**Run the examples** — Extract the ZIP and open `src` in Eclipse, or run `java src/CitySet.java` from the extracted folder with JDK 21.

Each file runs independently.

The `expected` folder contains sample outputs.

HashSet iteration order can differ.

The separate `compiler-lab` contains an intentional mistake.

## 🟦 1. Opening recap • Which collection matches the requirement?

Sir started by asking what a List guarantees.

Someone described it as an ordered set.

The distinction matters because a **List** is an ordered collection with positions, and ordinary implementations like ArrayList and LinkedList allow repeated elements.

**Set** is a collection that contains no duplicate elements. Adding an element already present leaves its membership unchanged. A Set has no positional `get(int)` method.

| Requirement | Choose | What to remember |
|---|---|---|
| Keep repeat visits and read by position | ArrayList | Indexed reads are O(1) |
| Keep repeats and edit at either end | LinkedList | Doubly linked nodes |
| Keep unique cities, any iteration order | HashSet | No order guarantee |
| Keep unique cities in first-seen order | LinkedHashSet | Ordinary repeat adds keep the original position |
| Keep unique cities sorted | TreeSet | Natural order or a comparator decides uniqueness |

**Sir’s design advice** — When a requirement says “unique”, make uniqueness part of the collection’s job. A list can hold only distinct values if every writer checks first. A Set enforces the rule through its API.

```mermaid
flowchart TD
    C["Collection"] --> L["List"]
    C --> S["Set"]
    L --> A["ArrayList"]
    L --> B["LinkedList"]
    S --> H["HashSet"]
    H --> K["LinkedHashSet"]
    S --> T["TreeSet via NavigableSet"]
    style S fill:#bbf7d0,color:#111
    style H fill:#bfdbfe,color:#111
```

This simplified family tree omits intermediate types. **HashMap** belongs to the Map family. HashSet uses a map internally.

## 🏙️ 2. Sir’s city program • What happened to Bangalore?

### Program 1 · Classroom reconstruction

```java
import java.util.*;
class CitySet {
    public static void main(String[] args) {
        Set<String> cities = new HashSet<>();
        for (String city : List.of("BLR", "Chennai", "Delhi", "BLR",
                                   "Ahmedabad", "Chandigarh")) {
            boolean added = cities.add(city);
            System.out.println(city + " -> " + added + ", size " + cities.size());
        }
        System.out.println(cities);
    }
}
```

**Output**

```text
BLR -> true, size 1
Chennai -> true, size 2
Delhi -> true, size 3
BLR -> false, size 3
Ahmedabad -> true, size 4
Chandigarh -> true, size 5
[Ahmedabad, Delhi, Chennai, Chandigarh, BLR]
```

**Read the code**

1. `Set<String>` declares the operations available to the caller. `new HashSet<>()` selects the implementation.
2. The input list preserves all six attempts, including both occurrences of BLR.
3. `add` returns a boolean. Save it before inspecting the size so you can see exactly which attempt changed the set.
4. The final print iterates over the set. A different order is valid.

| Attempt | Input | Result | Size | Explanation |
|---|---|---|---|---|
| 1 | BLR | true | 1 | First insertion |
| 2 | Chennai | true | 2 | New city |
| 3 | Delhi | true | 3 | New city |
| 4 | BLR | false | 3 | Existing BLR remains |
| 5 | Ahmedabad | true | 4 | New city |
| 6 | Chandigarh | true | 5 | New city |

**Student observation** — Bangalore printed once. Was the original removed? No. The second attempt did not add another entry. Another student noticed that the first input did not necessarily print first.

**Unordered** means the API makes no promise about iteration order. It does not mean Java shuffles the set every time. The same output on ten runs still gives no guarantee for the next run.

### 🧪 Program 2 · Extra comparison using identical input

```java
import java.util.*;
class OrderCheck {
    public static void main(String[] args) {
        var input = List.of("BLR", "Chennai", "Delhi", "BLR", "Ahmedabad");
        System.out.println(new ArrayList<>(input));
        System.out.println(new HashSet<>(input));
        System.out.println(new LinkedHashSet<>(input));
        System.out.println(new TreeSet<>(input));
    }
}
```

**Output**

```text
[BLR, Chennai, Delhi, BLR, Ahmedabad]
[Ahmedabad, Delhi, Chennai, BLR]
[BLR, Chennai, Delhi, Ahmedabad]
[Ahmedabad, BLR, Chennai, Delhi]
```

Read each line against the requirement.

The list keeps five values.

Each set keeps four.

LinkedHashSet remembers the first insertion of BLR.

TreeSet compares strings in their natural, case-sensitive order.

## 🔍 3. Why use hashing to prevent duplicates?

Sir kept asking **why** the developers chose this design. A student recognised hashing. Sir then asked everyone to design a collection without knowing about hashing.

### Program 3 · Recreate the check-before-add idea

```java
import java.util.*;
class ManualUnique {
    public static void main(String[] args) {
        List<String> seen = new ArrayList<>();
        int comparisons = 0;
        for (String city : List.of("BLR", "Chennai", "Delhi", "BLR")) {
            boolean found = false;
            for (String old : seen) {
                comparisons++;
                if (old.equals(city)) {
                    found = true;
                    break;
                }
            }
            if (!found) seen.add(city);
            System.out.println(seen + " comparisons so far = " + comparisons);
        }
    }
}
```

**Output**

```text
[BLR] comparisons so far = 0
[BLR, Chennai] comparisons so far = 1
[BLR, Chennai, Delhi] comparisons so far = 3
[BLR, Chennai, Delhi] comparisons so far = 4
```

- The first city meets an empty list. Chennai needs one comparison. Delhi needs two. The repeated BLR matches immediately, adding one more comparison.
- `break` stops the inner loop. `found` prevents the outer loop from appending a duplicate.
- For n distinct inputs, the total is `0 + 1 + … + (n − 1) = n(n − 1)/2` comparisons. At 10,000 distinct entries that is **49,995,000** comparisons.
- One list membership test can cost O(n). Building this whole list can cost O(n²). A well-distributed HashSet typically takes O(n) total for n additions, assuming constant-cost hashing and equality.

### Sir’s imaginary buckets

Suppose BLR always goes to slot 3 and Chennai always goes to slot 7. A repeated BLR can go straight to 3, even with thousands of other entries.

These numbers illustrated the design.

The debugger calculation comes later.

**Bucket** — A location in a hash table that can hold entries assigned to the same index. Finding a nonempty bucket alone cannot tell you that an element is a duplicate.

**Hashing** — Computing a value from a key and using it to narrow the search to a bucket. In this class the key is the set element.

**Interview refinement** — Ordinary HashSet keeps no separate insertion-order chain.

LinkedHashSet adds links to preserve order and still offers expected constant-time basic operations.

Fast lookup and predictable iteration can coexist.

## 🧩 4. Where does hashCode come from?

**`hashCode()`** is a method declared by `Object` that returns a signed 32-bit integer used by hash-based collections. Classes such as String override it. The result may be positive, negative or zero.

### Program 4 · Sir’s repeat and uppercase experiment

```java
class StringHashes {
    public static void main(String[] args) {
        for (String city : new String[]{"BLR", "BLR", "Chennai", "CHENNAI", "Delhi"})
            System.out.println(city + " = " + city.hashCode());
        String copy = new String("BLR");
        System.out.println(copy == "BLR");
        System.out.println(copy.equals("BLR"));
        System.out.println(copy.hashCode() == "BLR".hashCode());
    }
}
```

**Output**

```text
BLR = 65864
BLR = 65864
Chennai = -1887669656
CHENNAI = 1460627048
Delhi = 65915436
false
true
true
```

**Student doubt** — Does uppercase Chennai produce the same result?

String equality is case-sensitive.

These two spellings produce different hashes in this run.

In general, unequal strings can share a hash.

**Extra dry run** — For BLR, start at zero and repeatedly multiply by 31 and add the next UTF-16 code unit.

| Character | Calculation | Running value |
|---|---|---|
| B | 31 × 0 + 66 | 66 |
| L | 31 × 66 + 76 | 2,122 |
| R | 31 × 2,122 + 82 | 65,864 |

The last three prints separate identity from content. `new String` creates a different object with the same text. Equal strings must have equal hashes.

### Program 5 · Sir’s Person exercise with an added solution

```java
import java.util.*;
class PersonCheck {
    static class Person {
        final int id;
        Person(int id) { this.id = id; }
    }
    record PersonKey(int id) {}
    public static void main(String[] args) {
        Person p = new Person(101);
        Person q = new Person(101);
        System.out.println(p.equals(q));
        System.out.println(p.hashCode() == p.hashCode());
        System.out.println(new HashSet<>(List.of(p, q)).size());
        PersonKey a = new PersonKey(101);
        PersonKey b = new PersonKey(101);
        System.out.println(a.equals(b));
        System.out.println(a.hashCode() == b.hashCode());
        System.out.println(new HashSet<>(List.of(a, b)).size());
    }
}
```

**Output**

```text
false
true
2
true
true
1
```

1. Two `new Person` expressions create separate objects. Inherited `Object.equals` compares identity. Equal IDs alone do not change that.
2. Calling `hashCode` twice on p checks consistency. In Eclipse inspect `p.hashCode()` and `q.hashCode()` in Expressions. Their actual values can vary and may even coincide.
3. Both ordinary objects survive because they are unequal. A hash collision would still leave them unequal.
4. The added record uses its ID component for equality and hashing. Both records represent the same key, so only one survives.

**Three rules to say in an interview**

- Equal objects **must** have equal hash codes.
- Equal hash codes **do not prove** equality. Compare the keys.
- During a run, a hash must remain consistent while the information used for equality remains unchanged. Arbitrary object hashes need not repeat across JVM launches.

> ⚠️ The class initially used “unique hash” as shorthand. The later collision question is exactly why the word **unique** is unsafe here. Override `equals` and `hashCode` together when defining business equality.

## 🧮 5. Inside the debugger • Why did BLR land at 9?

Sir returned to the original set and asked why Bangalore went to 9 instead of 3 or 5. Two inputs matter here. The key provides a hash, and the current table length decides which bits select a bucket.

- **Capacity** is the number of bucket slots in the backing table. The default starting table length is 16, with indices 0 through 15.
- **Size** counts distinct elements. Several entries can share a single bucket.
- **Lazy allocation** means a fresh default OpenJDK 21 HashSet has a backing map, but its table normally appears on the first insertion.
- **Spread hash** mixes high bits into the low bits before selecting a bucket. This helps when keys differ mainly in higher bits.

### Program 6 · Reproduce the calculator and debugger

```java
class BucketMath {
    static int spread(Object key) {
        if (key == null) return 0;
        int h = key.hashCode();
        return h ^ (h >>> 16);
    }
    public static void main(String[] args) {
        for (String s : new String[]{"BLR", "Bangalore", "Chennai", "Delhi", null}) {
            int h = s == null ? 0 : s.hashCode();
            int mixed = spread(s);
            System.out.printf("%s raw=%d low=%d spread=%d bucket16=%d bucket128=%d%n",
                              s, h, h & 15, mixed, mixed & 15, mixed & 127);
        }
    }
}
```

**Output**

```text
BLR raw=65864 low=8 spread=65865 bucket16=9 bucket128=73
Bangalore raw=103869311 low=15 spread=103869775 bucket16=15 bucket128=79
Chennai raw=-1887669656 low=8 spread=-1887634156 bucket16=4 bucket128=20
Delhi raw=65915436 low=12 spread=65915329 bucket16=1 bucket128=65
null raw=0 low=0 spread=0 bucket16=0 bucket128=0
```

### Solve BLR by hand

| Step | Expression | Result | Meaning |
|---|---|---|---|
| 1 | `"BLR".hashCode()` | 65864 | Raw String hash |
| 2 | `16 - 1` | 15 | Mask with four low bits set |
| 3 | `65864 & 15` | 8 | Calculator result before spreading |
| 4 | `65864 >>> 16` | 1 | Upper half moved down, zeros inserted on the left |
| 5 | `65864 ^ 1` | 65865 | XOR flips the last bit here |
| 6 | `65865 & 15` | **9** | Actual bucket at capacity 16 |
| 7 | `65865 & 127` | **73** | Bucket at capacity 128 |

**The three symbols Sir wanted students to revisit**

| Inputs | AND `&` | XOR `^` |
|---|---|---|
| 0, 0 | 0 | 0 |
| 0, 1 | 0 | 1 |
| 1, 0 | 0 | 1 |
| 1, 1 | 1 | 0 |

- `>>> 16` is an unsigned right shift by 16 bit positions. Java fills the vacated left positions with zeros.
- With length 16, the mask 15 is binary `1111`. The low four bits of 65864 are `1000`. Mixing in 1 changes them to `1001`, which equals 9.
- The caption sounds like “percent” in places. The operation demonstrated here is **bitwise AND**. `hash % 15` cannot produce 15 for a positive hash. The mask `hash & 15` can.
- This mask works because the table length is a power of two. An initial request of 100 in OpenJDK 21 results in a 128-slot table on first insertion. Using 99 as the mask would give the wrong model.

**Chennai discrepancy** — The instructor referred to the fifth position. Exact `"Chennai"` gives **index 4**, the fifth slot when counting from one. The preview cannot establish the exact spelling or counting convention used. Likewise, `"BLR"` and `"Bangalore"` are different strings. Reproduce the example with the exact characters shown in Program 6.

**Version clarification** — Treat the raw mask as a teaching experiment.

Older Java implementations also mixed hash bits.

The two-step calculation above describes the OpenJDK 21 implementation.

The Set interface does not prescribe a formula.

### 🔬 Eclipse walkthrough

1. Break on `boolean added = cities.add(city)` in Program 1. Inspect `cities` before the first add.
2. In Variables, turn off **Show Logical Structure** if Eclipse hides the fields. Expand `map` and then `table`.
3. Step over with F6. Look at `table[9]` and expand `key`, `hash`, `value` and `next`. The stored hash is the mixed value.
4. Continue to the second BLR. Compare size and the existing key before and after that call. The size stays at three.
5. The compact list of elements shown in a collection viewer skips empty buckets. Its display position does not reveal a bucket number.

## 🛒 6. Real-world question • What makes a product unique?

A student challenged the example of unique products.

Names can repeat, so should the ID define uniqueness?

Sir’s answer was to ask for the requirement.

For a customer report the relevant identifier might be customer ID.

For a catalogue it might be SKU.

Program code normally calls `add` and lets the collection do the calculation.

### Program 7 · Added backend solution with explicit equality

```java
import java.util.*;
class Products {
    static final class Product {
        final int id;
        final String name;
        Product(int id, String name) { this.id = id; this.name = name; }
        @Override public boolean equals(Object obj) {
            return obj instanceof Product other && id == other.id;
        }
        @Override public int hashCode() { return Integer.hashCode(id); }
    }
    public static void main(String[] args) {
        Set<Product> products = new HashSet<>();
        System.out.println(products.add(new Product(7, "Pen")));
        System.out.println(products.add(new Product(7, "Blue Pen")));
        System.out.println(products.add(new Product(8, "Pen")));
        System.out.println(products.size());
        for (Product p : products)
            if (p.id == 7) System.out.println(p.name);
    }
}
```

**Output**

```text
true
false
true
2
Pen
```

**Walkthrough** — The constructor saves both fields. `instanceof` checks the other object’s type and rejects null.

Equality compares IDs.

Hashing uses exactly that same ID.

The renamed product with ID 7 is rejected, so the stored name remains Pen. A second Pen with ID 8 is accepted.

**Design tip** — Keep the ID immutable. If a key’s hash changes while it is in a set, a lookup can start in the wrong bucket. For a report containing only IDs, use `Set<Integer>`. For a catalogue where a new name should replace the old one, use `Map<Integer, Product>` and `put`.

## 🟪 7. Null, the backing map and the path of add

Sir asked the class to calculate an index independently, then introduced null.

You cannot call a method on null.

The backing map handles it separately with hash zero.

At any allocated power-of-two capacity, its bucket is zero.

### Program 8 · Null and another key in bucket zero

```java
import java.util.*;
class NullBucket {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        System.out.println(set.add(null));
        System.out.println(set.add(null));
        System.out.println(set.add(""));
        System.out.println(set.size());
        System.out.println(set.contains(null));
        System.out.println(set.remove(null));
        System.out.println(set.contains(""));
    }
}
```

**Output**

```text
true
false
true
2
true
true
true
```

The second null is a duplicate. The empty string also has hash zero. It is a real String unequal to null, so both coexist. Removing null leaves the empty string in place.

### What did the debugger reveal?

A HashSet stores each element as a **key** in a backing HashMap.

All entries use a shared placeholder value, commonly named `PRESENT`.

The map needs a value even though the public set API only cares about membership.

```mermaid
flowchart TD
    S["HashSet"] --> M["Backing HashMap"]
    M --> T["Table with 16 slots"]
    T --> A["Bucket 0 · null key"]
    A -->|next| B["Empty string key"]
    T --> C["Bucket 9 · BLR key"]
    A --> P["Shared PRESENT object"]
    B --> P
    C --> P
    style M fill:#bfdbfe,color:#111
    style P fill:#fde68a,color:#111
```

The diagram combines two exercises to show the memory relationships. Only occupied slots are drawn.

```mermaid
flowchart TD
    A["add element"] --> B["Compute spread hash or zero"]
    B --> C["Select bucket"]
    C --> D{"Matching key found?"}
    D -->|Yes| E["Keep key and return false"]
    D -->|No| F["Insert key with PRESENT"]
    F --> G["Increase size and check resize"]
    G --> H["Return true"]
    style E fill:#fecaca,color:#111
    style H fill:#bbf7d0,color:#111
```

**Extra detail** — A matching entry has the same stored hash and either the same key reference or an equal key.

The backing map returns the previous value when it finds an existing key.

Since the shared placeholder is non-null, HashSet can distinguish an old mapping from a fresh insertion. `contains` and `remove` follow the same bucket-selection idea.

**Classroom aside** — Sir teased the CS students about remembering binary, AND and XOR after graduation.

His practical advice was to explain the purpose of the formula first.

If the shifts feel unfamiliar, trace one small input by hand before memorising symbols.

## 🚆 8. Closing doubts • How can two objects share a bucket?

A student noticed the contradiction in calling every hash unique.

Sir compared shared buckets to two RAC passengers sharing a berth.

Two different keys can end up together.

The key comparison decides whether they represent the same element.

### Program 9 · Two distinct collision cases

```java
import java.util.*;
class CollisionCheck {
    public static void main(String[] args) {
        System.out.println("FB".hashCode() + " " + "Ea".hashCode());
        System.out.println("FB".equals("Ea"));
        Set<String> words = new HashSet<>();
        for (String s : List.of("FB", "Ea", new String("FB")))
            System.out.println(words.add(s));
        System.out.println(words.size());
        for (int k : new int[]{1, 17})
            System.out.println(k + " -> " + ((k ^ (k >>> 16)) & 15));
    }
}
```

**Output**

```text
2236 2236
false
true
true
false
2
1 -> 1
17 -> 1
```

| Pair | What coincides? | Outcome |
|---|---|---|
| FB and Ea | Same raw hash, 2236 | Unequal strings, both survive |
| FB and a new FB | Hash and content | Second add returns false |
| Integers 1 and 17 | Different hashes, same bucket at length 16 | Both fit in bucket 1 |

**Correction** — There is no universal collision rate such as one in ten thousand.

With only 16 slots, 17 distinct keys mapped into that fixed table must share at least one slot.

Spreading helps distribute certain patterns.

Identical raw hashes always yield identical spread hashes.

**Student question about linked lists** — A bucket can contain a chain of entries linked through `next`.

In modern OpenJDK, sufficiently crowded bins can become tree structures under appropriate conditions.

The array holds bucket references. A chain inside a bin is separate from the `java.util.LinkedList` class discussed on Day 53.

**Student question about `native`** — `Object.hashCode()` is declared native.

Its implementation is supplied by the runtime. A class can override it in Java, as Product does. A hash code is not a reliable physical memory address.


## 📈 9. Capacity question • Does HashSet grow by 50%?

A student compared growth with ArrayList. Sir walked through the default examples of 12, 13, 24 and 25. Growth normally happens before every bucket is occupied.

- **Load factor** is the configuration used to determine the usual resize threshold. The default is 0.75.
- **Threshold** is the size limit used for the ordinary growth check. At capacity 16, `16 × 0.75 = 12`.
- **Resize** allocates a larger table and redistributes entries. Doubling makes one more bit available for bucket selection.

### Program 10 · Extra verification of the real OpenJDK table

This lab reads implementation fields for study.

Run it with `java --add-opens=java.base/java.util=ALL-UNNAMED src/CapacityLab.java`.

In Eclipse put `--add-opens=java.base/java.util=ALL-UNNAMED` under Run Configurations → Arguments → VM arguments for this example only.

```java
import java.util.*;
import java.lang.reflect.Field;
class CapacityLab {
    static Object read(Object obj, String name) throws Exception {
        Field field = obj.getClass().getDeclaredField(name);
        field.setAccessible(true);
        return field.get(obj);
    }
    static void inspect(HashSet<?> set) throws Exception {
        Object map = read(set, "map");
        Object[] table = (Object[]) read(map, "table");
        int capacity = table == null ? 0 : table.length;
        System.out.println("size=" + set.size() + " slots=" + capacity
                           + " threshold=" + read(map, "threshold"));
        if (table != null)
            for (int i = 0; i < table.length; i++)
                if (table[i] != null) System.out.println(i + " " + ((Map.Entry<?, ?>) table[i]).getKey());
    }
    public static void main(String[] args) throws Exception {
        HashSet<Integer> numbers = new HashSet<>();
        inspect(numbers);
        for (int i = 1; i <= 25; i++) {
            numbers.add(i);
            if (i == 12) numbers.add(12);
            if (i == 1 || i == 12 || i == 13 || i == 24 || i == 25) {
                Object map = read(numbers, "map");
                System.out.println(i + " distinct, slots="
                    + ((Object[]) read(map, "table")).length
                    + " threshold=" + read(map, "threshold"));
            }
        }
        for (int request : new int[]{16, 100}) {
            HashSet<String> cities = new HashSet<>(request);
            cities.add("BLR");
            cities.add("Chennai");
            inspect(cities);
        }
    }
}
```

**Output**

```text
size=0 slots=0 threshold=0
1 distinct, slots=16 threshold=12
12 distinct, slots=16 threshold=12
13 distinct, slots=32 threshold=24
24 distinct, slots=32 threshold=24
25 distinct, slots=64 threshold=48
size=2 slots=16 threshold=12
4 Chennai
9 BLR
size=2 slots=128 threshold=96
20 Chennai
73 BLR
```

**Read the output** — `read` locates the named field. `inspect` follows the set’s map reference, then reads the table.

The loop uses distinct integers so the example isolates ordinary threshold growth.

Adding 12 again leaves size unchanged.

The last loop uses actual occupied slots to check Program 6 independently.

| Distinct elements | Slots | Threshold | Explanation |
|---|---|---|---|
| 0 | 0 allocated | 0 | Default table still deferred |
| 1 to 12 | 16 | 12 | First table |
| 13 to 24 | 32 | 24 | Size exceeded 12 |
| 25 | 64 | 48 | Size exceeded 24 |

**Interview qualification** — These figures describe this example.

Heavy collisions can trigger earlier growth in a small table. A resize can take linear work.

Program code should use the public API and avoid depending on private fields.

### 🧯 Compiler lab • Why can’t I read bucket 9 with get?

```text
class Lab1 {
    public static void main(String[] args) {
        java.util.Set<String> cities = new java.util.HashSet<>();
        cities.add("BLR");
        System.out.println(cities.get(9));
    }
}
```

The compiler cannot find `get(int)` on Set. Bucket 9 is an implementation detail. Use `cities.contains("BLR")` for membership, iterate for all elements, or choose a List when positions matter. The ZIP includes the actual compiler message.

## 🎤 10. Interview revision and practice

**Why did Java mix the high bits?** At capacity 16 only four low bits participate in the mask.

If two hashes differ mainly in their upper bits, the shift and XOR can help separate them.

This reduces some clustering without eliminating collisions.

**What is the time complexity?**

| Operation | Typical cost | Important condition |
|---|---|---|
| `add` | Amortized expected O(1) | Good distribution, occasional resize |
| `contains` and `remove` | Expected O(1) | Good distribution, cheap equality and hashing |
| `size` | O(1) | Count maintained internally |
| Full HashSet iteration | O(size + capacity) | Empty buckets also matter |
| Search a chain of k entries | O(k) | If all entries must be checked |

**How would you explain HashSet internally in an interview?**

> I use HashSet when I need unique elements and do not depend on iteration order. It stores the elements as keys in a HashMap with a shared placeholder value. The map mixes the hash and selects a bucket using the table length. Within that bucket it checks for an equal key. A duplicate returns false. An unequal key can share the bucket. With good hash distribution, insertion, lookup and removal normally take constant time.

**Sir’s closing tip** — Learn the Set example carefully because the same backing map appears again in HashMap. He left a deeper walkthrough of the internal operations for the next class.

### Try before looking at the answers

1. What is the bucket for BLR with 32 slots?
2. A 16-slot set holds 12 distinct IDs. What happens if you add an existing ID again?
3. What collection would preserve the order of first-time visitors?
4. If two products share a name but have different IDs, how many survive Program 7?
5. Why might a set with few elements still take time to iterate?

<details>
<summary>Check your answers</summary>

1. `65865 & 31` gives **9**. A resize can leave a key in the same bucket.
2. The add returns false. Size remains 12 and this duplicate does not trigger threshold growth.
3. LinkedHashSet with ordinary insertion.
4. Two. Only the ID participates in equality.
5. The iterator can scan many empty buckets if the backing table is large.

</details>

**Technical references** · [Java 21 HashSet](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashSet.html) · [Object equality contract](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html#hashCode()) · [OpenJDK HashSet source](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/HashSet.java) · [OpenJDK HashMap source](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/HashMap.java)

---

[← Previous](52-LinkedList-1-Day-53.md) · [Class index](README.md) · [Next →](54-HashSet-2-Day-55.md)
