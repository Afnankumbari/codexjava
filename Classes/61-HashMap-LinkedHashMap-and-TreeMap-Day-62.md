<a id="lesson-61"></a>

## 61 - HashMap, LinkedHashMap and TreeMap - Day 62

[← Previous](60-HashMap-Day-61.md) · [Class index](README.md) · [Next →](62-Iteration-Day-63.md)

**📖 How do the Map types differ?**

`HashMap` gives no order guarantee. `LinkedHashMap` uses insertion order by default. `TreeMap` sorts entries by key.

Choose a map based on how you need to read the keys. Sorted keys do not mean sorted values.

**💡 Example** — For keys 3, 1, 2, a default LinkedHashMap shows 3, 1, 2. A TreeMap with natural integer order shows 1, 2, 3.

# ☕ HashMap, LinkedHashMap and TreeMap day 62


**Today's debugging challenge** — You put an employee into a map.

Later the map still has size 1, yet `get` with the very same object returns null.

Program 4 reproduces the problem.

Program 6 examines a second puzzle from class, when Java actually changes a bucket from a list to a tree and back.

> **Coverage** — The notes follow the available English auto-captions from the opening revision through the test announcement. I could see part of the opening hierarchy. Later screen previews timed out, so the programs and diagrams are reconstructions and additional practice. The exact code in the student's shared editor remains unverified. Outputs were captured on OpenJDK 21.

## 🟢 1. Choose the interface before the implementation

Sir began by checking Day 61's HashMap internals, then returned to the collection hierarchy. He asked what requirement would make you reconsider ArrayList.

```mermaid
flowchart TD
    C[Collection] --> L[List]
    C --> S[Set]
    L --> A[ArrayList]
    L --> B[LinkedList]
    S --> H[HashSet]
    H --> LH[LinkedHashSet]
    S --> T[TreeSet]
    M[Map] --> HM[HashMap]
    HM --> LM[LinkedHashMap]
    M --> TM[TreeMap]
    style C fill:#bfdbfe,color:#111
    style M fill:#fde68a,color:#111
```

This is a simplified family diagram. Intermediate interfaces and abstract classes are omitted. **Map belongs to the Java Collections Framework** and has a separate hierarchy from Collection.

| Requirement | Choose | Say this in an interview |
|---|---|---|
| Ordered sequence with duplicates and frequent indexed reads | ArrayList | A resizable array supports O(1) indexed access. Middle insertion shifts later elements. |
| Add or remove at either end, or insert at a known iterator position | LinkedList | A doubly linked list can reconnect neighbouring nodes in O(1) once the position is known. Finding a middle position by index can cost O(n). |
| Unique elements, no order requirement | HashSet | Hashing supports expected constant-time membership checks with well-distributed hashes. |
| Unique elements in insertion order | LinkedHashSet | Links between entries preserve encounter order. |
| Unique elements in sorted order | TreeSet | An ordered tree uses natural ordering or a comparator to distinguish elements. |

**Student exchange.** Sir welcomed a late arrival and joked about exactly six minutes of delay.

When the class described Set as unordered, he asked which implementation they would choose if order mattered.

The precise rule is that **Set guarantees uniqueness**.

The implementation decides its ordering guarantees.

### Program 1 · Same input, different requirements

```java
import java.util.*;

class ChooseCollection {
    public static void main(String[] args) {
        List<String> input = List.of("TN", "KA", "GJ", "KA");
        System.out.println(new ArrayList<>(input));
        System.out.println(new HashSet<>(input));
        System.out.println(new LinkedHashSet<>(input));
        System.out.println(new TreeSet<>(input));
    }
}
```

**Output**

```text
[TN, KA, GJ, KA]
[GJ, KA, TN]
[TN, KA, GJ]
[GJ, KA, TN]
```

The list keeps both occurrences of KA.

Each set keeps one.

Read the third line as the order of **first appearances** and the fourth as alphabetical order.

The second line records one observed HashSet traversal.

Its order can change.

## 🧠 2. The word that mattered in the mock interview

Sir praised Rohit for saying **meaningfully equal**. Two separate objects can represent the same employee. Saying only “same” leaves the interviewer wondering whether you mean the same reference or the same logical identity.

| Expression | Return type | Question answered |
|---|---|---|
| `a == b` for references | boolean | Do these refer to the same object, or are both null? |
| `a.equals(b)` | boolean | Are these logically equal according to this class? |
| `a.hashCode()` | int | Which hash value does this object supply? |
| `a.compareTo(b)` | int | Should a come before, tie with or follow b? |
| `comparator.compare(a,b)` | int | How does this external ordering rank them? |

**Interview definition — equals and hashCode contract.** Equal objects must return equal hash codes.

Matching hash codes alone cannot establish equality.

While the information used by equality remains unchanged, the hash must be consistent during the same execution.

Override both methods together when defining logical equality.

**Class memory aid.** When discussing HashSet, LinkedHashSet, HashMap or LinkedHashMap, explain hashing and equality.

For TreeSet and TreeMap, explain comparison.

Sir stopped one answer that began describing the shape of a tree and asked how **uniqueness** was decided.

### Program 2A · Equal hash, different objects, different order

```java
class EqualityCheck {
    public static void main(String[] args) {
        String a = new String("KA");
        String b = new String("KA");
        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(a.hashCode() == b.hashCode());
        System.out.println("Aa".hashCode() == "BB".hashCode());
        System.out.println("Aa".equals("BB"));
        System.out.println(Integer.compare(12, 12));
        System.out.println(Integer.compare(7, 12));
    }
}
```

**Output**

```text
false
true
true
true
false
0
-1
```

1. Two explicit constructions give distinct references. String compares text for equality.
2. The pair `Aa` and `BB` shows the reverse implication failing. Both hash to 2112. Their text differs.
3. Comparing 12 with 12 gives zero. Comparing 7 with 12 gives a negative result. Only the sign matters. A comparison method can return any negative or positive integer.

### Program 2B · Student questions about TreeSet exceptions

**Can we add null?** Natural ordering rejects null with `NullPointerException`. A comparator that explicitly handles null can support it.

**What if Person does not implement Comparable?** In a natural-order TreeSet, inserting a non-comparable Person can throw `ClassCastException` even on the first insertion.

Supply a comparator or implement Comparable.

Overriding equals alone cannot provide ordering.

```java
import java.util.*;

class TreeRules {
    record Person(int id, String name) {}
    public static void main(String[] args) {
        try {
            new TreeSet<String>().add(null);
        } catch (NullPointerException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        try {
            new TreeSet<Person>().add(new Person(1, "Ravi"));
        } catch (ClassCastException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        Set<Person> people = new TreeSet<>(Comparator.comparingInt(Person::id));
        System.out.println(people.add(new Person(1, "Ravi")));
        System.out.println(people.add(new Person(1, "Riya")));
        Set<String> names = new TreeSet<>(Comparator.nullsFirst(String::compareTo));
        names.add("Ravi");
        names.add(null);
        System.out.println(names);
    }
}
```

**Output**

```text
NullPointerException
ClassCastException
true
false
[null, Ravi]
```

The two Persons share an ID.

The comparator returns zero, so the second add fails.

The record's generated equals also considers the name.

This deliberate mismatch illustrates why a sorted collection's ordering should normally agree with equals.

## 🟡 3. What does add return, and why is it useful?

Sir asked everyone to raise hands and let one student finish each answer.

He stressed regular revision.

When someone worried about sounding bookish, he said no special handling was needed. **Practice suggestion** — follow a definition with a tiny input and predict its return value.

**Set.add(E)** returns true when membership changes and false when an equivalent element already exists. A repeated element leaves the original member in place. HashSet accepts one null element.

### Program 3 · Extra solution to the duplicate-finding prompt

```java
import java.util.*;

class FindDuplicates {
    public static void main(String[] args) {
        Set<String> seen = new HashSet<>();
        Set<String> repeats = new LinkedHashSet<>();
        for (String word : List.of("java", "map", "java", "set", "map", "java")) {
            boolean fresh = seen.add(word);
            if (!fresh) repeats.add(word);
            System.out.println(word + " " + fresh);
        }
        System.out.println(repeats);
    }
}
```

**Output**

```text
java true
map true
java false
set true
map false
java false
[java, map]
```

| Input | Return | Repeats after the step |
|---|---|---|
| java | true | [] |
| map | true | [] |
| java | false | [java] |
| set | true | [java] |
| map | false | [java, map] |
| java | false | [java, map] |

The first set answers whether we have seen the word.

The second remembers each repeated word once in discovery order.

Expected time is O(n) and extra space is O(u) for u distinct words.

To find words occurring **exactly once**, remove the repeated words from seen after the loop.

### From Set to Map

Sir asked for examples from applications. When identity cards came up again, he joked that the world had reached the moon while the class was still discussing Aadhaar, PAN and voter cards.

| Key | Value | Question the application can answer |
|---|---|---|
| Employee ID | Employee name | Who owns this ID? |
| Product ID | Price | What does the product cost? |
| Order ID | Order total or customer | How much was ordered, or who placed it? |

**Gautam's question.** If a map needs two arguments, where does HashSet get its value?

The element becomes a key and a shared dummy object called `PRESENT` becomes its value.

In OpenJDK, `HashSet.add(e)` uses `map.put(e, PRESENT) == null`.

The marker is never null, so a previous marker proves membership.

**Sir's communication tip.** Use a few precise words when a longer answer gets tangled. “Element as key, shared dummy object as value” answers the question directly. In Eclipse, step into `HashSet.add` and inspect the map and marker. LinkedHashSet uses a LinkedHashMap to maintain insertion order. TreeSet normally uses a TreeMap.

## 🔴 4. Ali's interview question · What happens if the key changes?

A student predicted a null pointer exception. Another pointed out that a failed lookup can simply return null. Sir then asked **when** the hash is calculated again.

### Program 4 · Reproduce the missing employee

```java
import java.util.*;

class MutableKey {
    static final class Employee {
        int id;
        Employee(int id) { this.id = id; }
        public int hashCode() { return id; }
        public boolean equals(Object other) {
            return other instanceof Employee e && id == e.id;
        }
    }
    public static void main(String[] args) {
        Map<Employee, String> roles = new HashMap<>();
        Employee key = new Employee(8);
        roles.put(key, "Developer");
        System.out.println(roles.get(key));
        key.id = 9;
        System.out.println(roles.get(key));
        System.out.println(roles.size());
        System.out.println(roles.keySet().iterator().next().id);
    }
}
```

**Output**

```text
Developer
null
1
9
```

```mermaid
flowchart TD
    A["put with id 8"] --> B["Bucket 8 · stored hash 8"]
    B --> C["Employee object · id changes to 9"]
    C --> D["get computes hash 9"]
    D --> E["Bucket 9 is empty"]
    E --> F["Return null"]
    B --> G["Original node still counts toward size"]
    style F fill:#fecaca,color:#111
    style G fill:#bbf7d0,color:#111
```

1. The key uses id for both equality and hashing. The first put stores the hash and a reference to the object.
2. Assigning 9 changes the object. The assignment does not tell HashMap to relocate the entry.
3. The next get computes the new hash. In this run it reaches an empty bucket. Calling a method on the resulting null reference could then throw NullPointerException.
4. Iteration reaches the original node and sees the changed object. This explains the surprising last two lines.

**Interview caution.** The Map contract leaves behaviour unspecified when a stored key changes in a way that affects equality.

The output above shows one outcome.

Changing a field excluded from both equality and hashing is a different case.

Prefer an immutable employee ID as key.

If a key must change, remove it before changing it and insert it again afterward.

## 🔵 5. The state-capital walkthrough · put and get

**HashMap** is a hash-table implementation of Map that associates unique keys with values. It permits one null key and multiple null values. Its iteration order is unspecified.

A student asked whether to say “HashMap” or “linked list” in an interview. Answer at the right level. HashSet delegates to a HashMap. The HashMap has an array of buckets. A bucket can be empty, hold one node, contain a chain of nodes or contain a tree. There is no single linked list joining all ordinary HashMap buckets.

**Sir's tip** — Know the inputs and outputs. He compared forgetting a method's return type to discussing an investment without knowing what comes back.

| Call | Result |
|---|---|
| `key.hashCode()` | int |
| `set.add(element)` | boolean showing a new member |
| `map.put(key,value)` | Previous value, or null if absent or previously mapped to null |
| `map.get(key)` | Current value, or null when absent or mapped to null |
| `map.containsKey(key)` | boolean that distinguishes those last two cases |

### Program 5 · Recreate Sir's assumed buckets

The board used hypothetical indices. This example controls the hashes so the drawing and execution agree. Mysore is a demonstration replacement value.

```java
import java.util.*;

class StateBuckets {
    record State(String name, int demoHash) {
        public int hashCode() { return demoHash; }
    }
    public static void main(String[] args) {
        Map<State, String> capitals = new HashMap<>();
        State ka = new State("Karnataka", 8);
        State tn = new State("Tamil Nadu", 3);
        State gj = new State("Gujarat", 3);
        capitals.put(ka, "Bangalore");
        capitals.put(tn, "Chennai");
        capitals.put(gj, "Gandhinagar");
        System.out.println(capitals.put(ka, "Mysore"));
        System.out.println(capitals.get(ka));
        System.out.println(capitals.get(tn));
        System.out.println(capitals.get(gj));
        System.out.println(capitals.size());
    }
}
```

**Output**

```text
Bangalore
Mysore
Chennai
Gandhinagar
3
```

```mermaid
flowchart TD
    T["Array · 16 slots"] --> B3["Index 3"]
    T --> B8["Index 8"]
    B3 --> TN["Tamil Nadu · Chennai"]
    TN --> GJ["Gujarat · Gandhinagar"]
    B8 --> KA["Karnataka · Bangalore becomes Mysore"]
    style B3 fill:#fde68a,color:#111
    style B8 fill:#bfdbfe,color:#111
```

| Step | Bucket | Decision | Size |
|---|---|---|---|
| Karnataka | 8 | Empty, create node | 1 |
| Tamil Nadu | 3 | Empty, start a separate chain | 2 |
| Gujarat | 3 | Hash matches, key differs, append node | 3 |
| Karnataka again | 8 | Key matches, replace value and return Bangalore | 3 |

**How many chains?** Two occupied buckets after three inserts.

The first node in each bucket is enough to start a chain.

OpenJDK stores node references directly, without allocating a separate `LinkedList` container at every index.

An ordinary node contains the spread hash, key, value and next reference.

**Which object receives equals?** For an ordinary OpenJDK lookup, candidate hashes must match.

Java checks reference identity, then can call `incomingKey.equals(storedKey)` if the incoming key is non-null.

The class described this in the opposite direction.

Well-implemented equals is symmetric.

The capital value does not decide whether two keys match.

### Three answers to practise aloud

- **Internal working** — “HashMap spreads the key's hash and uses the table capacity to choose a bucket. It checks the entries in that bucket for a matching key. Different keys may share a bucket. The table can grow as mappings are added.”
- **put** — “If the bucket is empty, I get a new node. If the key already exists, put replaces its value and returns the previous value. Otherwise it adds an entry, increments size and checks whether growth is needed.”
- **get** — “HashMap uses the same bucket calculation, checks candidate keys and returns the matching value. An unsuccessful search returns null. I use containsKey if null is also a valid value.”

## 🟣 6. Why Java 8 introduced tree bins

Sir imagined an Amazon-style catalogue containing more than a lakh of product-price mappings.

Suppose a single bucket contains 100 entries.

In a chain, the last product may need 100 node visits even though finding the bucket itself was quick.

Large size alone does not imply severe collisions.

Key distribution matters.

**Treeification** converts a crowded bucket's chain into a balanced red-black tree.

The other buckets retain their own representations. A **red-black tree** is a binary search tree that maintains colour and balancing rules to bound its height.

| Classroom question | Precise answer |
|---|---|
| What slowed down in the Java 7 example? | A get searching a chain of k nodes can need O(k) work. |
| What does logarithmic mean? | Each ordering decision can discard a large part of the remaining search space. A red-black tree need not split exactly in half. |
| What improves in Java 8+? | Tree search can take O(log k) with usable key ordering. Equal-hash keys without suitable ordering can still need a wider search. |
| Does this apply to HashSet? | Yes, through the backing map. |
| Can we walk a chain backwards? | An ordinary bucket's next links go forward. LinkedHashMap maintains separate before and after links across entries. |
| Is treeification the name of the tree? | It names the conversion. Red-black tree names the structure. |

### Program 6 · Test treeification and untreeification

Sir challenged students to show the conversion back instead of reciting a threshold.

This additional **OpenJDK 21 debugger lab** reads private fields for observation.

Use it only as a local learning exercise.

```java
import java.util.*;
import java.lang.reflect.Field;

class CapacityLab {
    static final Field table;
    static {
        try {
            table = HashMap.class.getDeclaredField("table");
            table.setAccessible(true);
        } catch (ReflectiveOperationException ex) {
            throw new RuntimeException(ex);
        }
    }
    static void report(HashMap<Integer,Integer> m, int index) throws Exception {
        Object[] a = (Object[]) table.get(m);
        Object head = a[index];
        System.out.printf("size=%d capacity=%d bucket=%d %s%n",
            m.size(), a.length, index, head == null ? "empty" : head.getClass().getSimpleName());
    }
    public static void main(String[] args) throws Exception {
        HashMap<Integer,Integer> m = new HashMap<>(64);
        for (int i = 0; i < 9; i++) {
            m.put(3 + 64 * i, i);
            if (i >= 7) report(m, 3);
        }
        for (int i = 0; i < 8; i++) {
            m.remove(3 + 64 * i);
            report(m, 3);
        }
        HashMap<Integer,Integer> split = new HashMap<>(64);
        for (int i = 0; i < 9; i++) split.put(3 + 64 * i, i);
        for (int i = 4; i <= 43; i++) split.put(i, i);
        report(split, 3);
        report(split, 67);
    }
}
```

**Output**

```text
size=8 capacity=64 bucket=3 Node
size=9 capacity=64 bucket=3 TreeNode
size=8 capacity=64 bucket=3 TreeNode
size=7 capacity=64 bucket=3 Node
size=6 capacity=64 bucket=3 Node
size=5 capacity=64 bucket=3 Node
size=4 capacity=64 bucket=3 Node
size=3 capacity=64 bucket=3 Node
size=2 capacity=64 bucket=3 Node
size=1 capacity=64 bucket=3 Node
size=49 capacity=128 bucket=3 Node
size=49 capacity=128 bucket=67 Node
```

Run from the extracted ZIP root with a full JDK 21 installation.

```sh
java --add-opens=java.base/java.util=ALL-UNNAMED src/CapacityLab.java
```

**Read the experiment line by line**

1. `table` exposes the backing array for inspection. `report` prints size, actual capacity, bucket number and the runtime type of its first node.
2. The keys 3, 67, 131 and so on share the same six low bits. At capacity 64 the mask is 63, so all nine land in bucket 3. Their full hashes differ.
3. With ordinary `put`, adding the ninth distinct entry to a chain of eight can trigger treeification at capacity 64 or above. Below 64, OpenJDK normally tries resizing first.
4. The removal loop lets you observe the exact transition in this run. **Direct removal can untreeify** depending on tree shape. There is no universal rule that removal number six always changes it.
5. The second map starts fresh. Forty more distinct keys bring its size to 49, above the normal threshold of 48. Capacity doubles to 128.
6. The original nine entries split into groups of five and four. OpenJDK uses `UNTREEIFY_THRESHOLD = 6` for each side of this split, so both groups become ordinary nodes. This is where “six or fewer” applies directly.

**Student doubt.** Could a small tree still remain after removing entries?

Yes, depending on the operation and structure.

Numerical thresholds, tree shape and the kind of modification all matter.

These are implementation details.

Applications should depend on the Map contract.

## 🟤 7. Resizing and rehashing

Sir asked why entries move when a key's hash code has stayed the same. The missing input was **capacity**. The same hash with a new mask can choose a different bucket.

- **Capacity** counts bucket slots. A default OpenJDK HashMap normally allocates 16 slots at the first insertion.
- **Size** counts mappings. Several mappings can share a slot.
- **Load factor** controls the usual growth threshold. With 16 slots and 0.75, the threshold is 12. The thirteenth distinct insertion normally grows the table to 32.
- **Rehashing**, in the class discussion, means redistributing entries after growth. OpenJDK can reuse their stored spread hashes. It need not call each existing key's hashCode again.

### Program 7 · Check the board arithmetic

```java
class ResizeMath {
    public static void main(String[] args) {
        for (int h : new int[]{8, 24, 123456}) {
            int spread = h ^ (h >>> 16);
            System.out.printf("raw=%d spread=%d old=%d new=%d%n",
                h, spread, spread & 15, spread & 31);
        }
    }
}
```

**Output**

```text
raw=8 spread=8 old=8 new=8
raw=24 spread=24 old=8 new=24
raw=123456 spread=123457 old=1 new=1
```

**Dry run.** At capacity 16, both 8 and 24 yield index 8.

The mask 31 exposes one more bit.

The entry with hash 8 stays and the entry with hash 24 moves to 24.

When doubling from 16, index 8 can become **8 or 24**.

The suggested move from 8 to 23 in the verbal example cannot occur under this formula.

```mermaid
flowchart TD
    A["Old bucket 8 · hashes 8 and 24"] --> B{"Is the 16 bit set?"}
    B -->|No| C["Stay at 8"]
    B -->|Yes| D["Move to 8 + 16 = 24"]
    style C fill:#bbf7d0,color:#111
    style D fill:#bfdbfe,color:#111
```

The ratio 12/32 is 37.5% before counting another insertion.

It describes mappings relative to capacity.

Collisions mean that the percentage of occupied buckets may be lower.

Resizing usually costs O(n) for a normally populated table, while well-distributed puts remain amortized expected O(1).

## 🟩 8. LinkedHashMap, TreeMap and the final assignment

Sir asked students to practise all three map types. The extended discussion focused on HashMap. The next comparison fills in the shorter LinkedHashMap discussion.

**LinkedHashMap** extends HashMap and keeps a doubly linked sequence of entries. By default iteration follows insertion order. A constructor option enables access order.

**TreeMap** implements NavigableMap using a red-black tree.

It keeps keys sorted by natural order or a supplied comparator.

Its entire mapping structure is ordered. A tree bin in HashMap only organizes one crowded bucket.

### Program 8 · Extra comparison with order IDs

```java
import java.util.*;

class OrderDemo {
    static void run(Map<Integer,String> m) {
        m.put(30, "A");
        m.put(10, "B");
        m.put(20, "C");
        m.put(10, "Updated");
        System.out.println(m.getClass().getSimpleName() + " " + m);
    }
    public static void main(String[] args) {
        run(new HashMap<>());
        run(new LinkedHashMap<>());
        run(new TreeMap<>());
        Map<Integer,String> recent = new LinkedHashMap<>(16, .75f, true);
        run(recent);
        recent.get(30);
        System.out.println(recent.keySet());
    }
}
```

**Output**

```text
HashMap {20=C, 10=Updated, 30=A}
LinkedHashMap {30=A, 10=Updated, 20=C}
TreeMap {10=Updated, 20=C, 30=A}
LinkedHashMap {30=A, 20=C, 10=Updated}
[20, 10, 30]
```

The same four writes leave three mappings.

In insertion order, updating 10 leaves it in second place.

In access order, updating 10 moves it to the end.

Reading 30 then makes 30 the most recently accessed key. A TreeMap sorts by the numbers, independent of the values.

| Feature | HashMap | LinkedHashMap | TreeMap |
|---|---|---|---|
| Order | Unspecified | Insertion or access | Sorted keys |
| Key matching | Hash and equality | Hash and equality | Comparison returns zero |
| get and put | Expected O(1), put amortized | Similar with link maintenance | O(log n) |
| Full iteration | O(capacity + size) | O(size) | O(size) |
| Null key | One | One | Natural order rejects it. Comparator may allow it. |
| Repeated and null values | Allowed | Allowed | Allowed |
| Example | Product lookup | Ordered history | Ordered IDs and range searches |

### Program 9 · Sir's assignment — Employee as the TreeMap key

**Requirement.** Store Employee objects as keys and choose any value. A student asked whether the value could also be an object. Yes. String itself is an object. Sir asked the student sharing their screen to maximize Driver.java, show Employee and its Comparable implementation, run the code and check the sorted result.

**Reconstructed solution.** The sample names and IDs below are illustrative. Employee identity and ordering both use the immutable ID.

```java
import java.util.*;

class Driver {
    static final class Employee implements Comparable<Employee> {
        final int id;
        final String name;
        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }
        public int compareTo(Employee other) {
            return Integer.compare(id, other.id);
        }
        public boolean equals(Object obj) {
            return obj instanceof Employee e && id == e.id;
        }
        public int hashCode() { return Integer.hashCode(id); }
        public String toString() { return id + "-" + name; }
    }
    public static void main(String[] args) {
        TreeMap<Employee, String> teams = new TreeMap<>();
        teams.put(new Employee(103, "Riya"), "QA");
        teams.put(new Employee(101, "Ali"), "Java");
        teams.put(new Employee(102, "Rohit"), "Support");
        System.out.println(teams);
        System.out.println(teams.put(new Employee(102, "Rohit"), "Backend"));
        System.out.println(teams.size());
        System.out.println(teams.firstKey());
        System.out.println(teams.get(new Employee(102, "Rohit")));
    }
}
```

**Output**

```text
{101-Ali=Java, 102-Rohit=Support, 103-Riya=QA}
Support
3
101-Ali
Backend
```

| Step | Sorted IDs | Explanation |
|---|---|---|
| Insert 103 | 103 | First entry |
| Insert 101 | 101, 103 | Smaller ID sorts earlier |
| Insert 102 | 101, 102, 103 | It belongs between the other IDs |
| Repeat 102 | 101, 102, 103 | Comparison gives zero. Support is returned and Backend is stored. |

- `Comparable<Employee>` defines natural ordering. `Integer.compare` avoids overflow from subtracting two IDs.
- The constructor initializes the immutable fields. `equals` and `hashCode` agree with the ID rule, so the same employee identity also works in hash-based collections.
- `toString` makes the printed keys readable. Editing it changes display only.
- `firstKey` returns the least key. The last get succeeds with a new Employee instance because its ID compares equal.
- To use an external order, pass `Comparator.comparingInt((Employee e) -> e.id).reversed()` to the constructor. Comparing names alone would merge different employees sharing a name. For a name-based directory, define the identity rule carefully and use an ID tie-breaker where appropriate.

## ✅ 9. Class test revision

Sir asked everyone to practise with maps after the earlier set exercises.

He announced a test covering most of the Collections Framework.

Iteration, fail-fast behaviour and ConcurrentHashMap were listed for upcoming classes.

**Try these without the notes**

1. Can two unequal keys have the same hash? Give a string example.
2. Why can changing one field break a lookup without changing size?
3. Can different hash codes reach the same bucket?
4. What happens to a bucket with nine entries at capacity 32 versus 64?
5. How do you preserve insertion order, and how do you sort by employee ID?
6. Which exception shows a natural-order key has no usable comparison?

**Answer key** — 1. Yes, Aa and BB. 2. The stored hash may no longer match the lookup hash. 3. Yes, 8 and 24 at capacity 16. 4. The normal put path first attempts growth at 32 and can treeify at 64. 5. LinkedHashMap for insertion order, TreeMap with ID ordering for sorting. 6. ClassCastException for a non-comparable key.

**Practice ZIP** — Extract it and run `java src/Driver.java` from the extracted folder using JDK 21.

Substitute any other source filename for another exercise.

CapacityLab needs the special command above.

The `expected` folder contains the actual console results.

**Reference material** · [OpenJDK HashMap implementation](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/HashMap.java) · [Map contract](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Map.html) · [LinkedHashMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/LinkedHashMap.html) · [TreeMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/TreeMap.html)

---

[← Previous](60-HashMap-Day-61.md) · [Class index](README.md) · [Next →](62-Iteration-Day-63.md)
