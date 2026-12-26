<a id="lesson-57"></a>

## 57 - Set Implementations and Ordering - Day 58

[← Previous](56-HashSet-and-Treeification-Day-57.md) · [Class index](README.md) · [Next →](58-TreeSet-Comparable-and-Sorting-Day-59.md)

**📖 How do the Set types differ?**

A `HashSet` has no guaranteed iteration order. A `LinkedHashSet` normally keeps insertion order. A `TreeSet` keeps sorted order.

Choose the set based on the order you need when reading the elements.

**💡 Example** — Add 30, 10, 20 and 10. LinkedHashSet gives 30, 10, 20. TreeSet gives 10, 20, 30. Each has three values.

# ☕ Set Implementations and Ordering day 58


**Opening question** — Bangalore arrives first, Ahmedabad comes later, and Delhi appears twice. Which city should print first?

- For the first city received, choose **LinkedHashSet**. Ordinary insertion keeps Bangalore first.
- For alphabetical order with these names, choose **TreeSet**. Ahmedabad comes first.
- If only membership matters, **HashSet** works. Its first printed city is unspecified.

> 📌 These notes follow the available auto-captions through Sir’s closing question. Playback buffered. Sampled previews showed notes, a sketch and an editor, but fine text was unreadable. The code and diagrams reconstruct the spoken examples. Screen-only details may be missing. Student exchanges are paraphrased. Extra labs and technical corrections are marked. Outputs were generated with OpenJDK 21.

**Practice setup** — Extract the ZIP and run `java src/CityOrder.java` from the extracted folder with JDK 21.

Alternatively open `src` in Eclipse.

Every file runs independently.

Compare your results with `expected`.

The separate compiler exercise is intentionally invalid.

## 🟦 1. HashSet recap and the new requirement

Sir began with the reason hashing makes lookup fast. A key’s hash helps select a bucket.

Java checks candidate keys there to decide whether it already has an equal element. A good distribution keeps the expected work small.

**Set** is a collection that holds no duplicate elements.

Its implementation decides the iteration order. **Encounter order** is the order in which a traversal presents the elements. **Insertion order** follows the sequence of successful additions. **Sorted order** follows a comparison rule.

### Program 1 · Sir’s six cities

```java
import java.util.*;
class CityOrder {
    public static void main(String[] args) {
        List<String> input = List.of("BLR", "Delhi", "Gurgaon", "Ahmedabad",
                                     "Hyderabad", "Chennai", "Delhi");
        Set<String> hashed = new HashSet<>(input);
        Set<String> linked = new LinkedHashSet<>(input);
        Set<String> sorted = new TreeSet<>(input);
        System.out.println(hashed);
        System.out.println(linked);
        System.out.println(sorted);
        System.out.println(hashed.equals(sorted));
    }
}
```

**Output**

```text
[Ahmedabad, Delhi, Chennai, Gurgaon, BLR, Hyderabad]
[BLR, Delhi, Gurgaon, Ahmedabad, Hyderabad, Chennai]
[Ahmedabad, BLR, Chennai, Delhi, Gurgaon, Hyderabad]
true
```

1. The input uses BLR for Bangalore. The last Delhi is an added duplicate test.
2. Each constructor receives the same values. All three keep six distinct cities.
3. The first line is one observed HashSet order. A different order is valid.
4. LinkedHashSet follows the first occurrence of each city. TreeSet orders the initials A, B, C, D, G and H.
5. The final line tests Set equality. The sets contain the same members even though their printed sequences differ.

**Classroom prompt** — Sir asked whether preserving order meant sorting. Look at Ahmedabad. It was inserted fourth, so an insertion-ordered traversal keeps it fourth. A natural-order traversal moves it before BLR.

## 🟩 2. LinkedHashSet internals • The classroom register

**Interview definition** — LinkedHashSet is a hash-based Set that maintains a doubly linked sequence of its entries.

It combines expected constant-time membership checks with a predictable encounter order.

Ordinary `add` preserves the order in which distinct elements were first inserted.

Sir imagined 100 numbered classroom seats.

Prince enters first and his name’s hash sends him to seat 30.

Akash enters second and takes seat 50. A later student might occupy seat 1.

Reading seat numbers cannot reconstruct arrival order. A register at the door records who came before and after whom.

| Classroom | Java equivalent |
|---|---|
| Seat number | Bucket index |
| Student | Key stored in an entry |
| Register at the door | Links connecting entries in encounter order |
| First and last arrivals | Head and tail |
| Two people assigned one seat number | Bucket collision |

### Program 2 · Repeat, remove and reinsert Delhi

```java
import java.util.*;
class DelhiAgain {
    public static void main(String[] args) {
        LinkedHashSet<String> cities = new LinkedHashSet<>();
        for (String city : List.of("BLR", "Delhi", "Gurgaon", "Delhi")) {
            boolean changed = cities.add(city);
            System.out.println(changed + " " + cities);
        }
        cities.remove("Delhi");
        System.out.println(cities);
        cities.add("Delhi");
        System.out.println(cities);
        System.out.println(cities.reversed());
    }
}
```

**Output**

```text
true [BLR]
true [BLR, Delhi]
true [BLR, Delhi, Gurgaon]
false [BLR, Delhi, Gurgaon]
[BLR, Gurgaon]
[BLR, Gurgaon, Delhi]
[Delhi, Gurgaon, BLR]
```

| Step | Change to the links |
|---|---|
| Add BLR | Head and tail both point to BLR |
| Add Delhi | BLR’s after points to Delhi. Delhi’s before points to BLR |
| Add Gurgaon | Delhi’s after points to Gurgaon |
| Repeat Delhi | Returns false. Its position stays unchanged |
| Remove Delhi | BLR and Gurgaon become neighbours |
| Add Delhi again | A fresh entry becomes the tail |

The last line is an extra Java 21 example. `reversed()` gives a reverse-order view.

Java 21 also provides `addFirst` and `addLast` for explicit repositioning.

Sir’s ordinary duplicate-add rule applies to `add`.

### Two kinds of links in one entry

In OpenJDK, LinkedHashSet uses a LinkedHashMap.

An ordinary entry can have a `next` link inside a bucket and `before` and `after` links across the whole collection.

The same entry takes part in both structures.

```mermaid
flowchart TD
    T["Backing table"] --> X["Bucket 3"]
    T --> Y["Bucket 6"]
    T --> Z["Bucket 0"]
    X --> B["BLR · head"]
    Y --> C["Chennai"]
    Z --> H["Hyderabad"]
    B -->|bucket next| D["Delhi · tail"]
    B <-->|order| C
    C <-->|order| H
    H <-->|order| D
    style B fill:#bbf7d0,color:#111
    style D fill:#fde68a,color:#111
```

These bucket numbers show the classroom discussion.

Follow the **order** arrows to print BLR, Chennai, Hyderabad, Delhi.

Follow **bucket next** from BLR to investigate a collision.

Delhi can be the second member of a bucket and the fourth arrival overall.

**Student question** — With ten slots, do we now have twenty lists?

Sir’s answer was ten possible bucket chains and one common order sequence.

More precisely, empty slots are null. A one-entry bin has a node with no successor.

Java does not allocate ten separate LinkedList containers. A crowded bin can also become a tree.

### Program 3 · Extra lab to reproduce that exact diagram

```java
import java.util.*;
class TwoLinks {
    record City(String name, int slot) {
        @Override public int hashCode() { return slot; }
        @Override public String toString() { return name; }
    }
    public static void main(String[] args) {
        LinkedHashSet<City> cities = new LinkedHashSet<>(8);
        cities.add(new City("BLR", 3));
        cities.add(new City("Chennai", 6));
        cities.add(new City("Hyderabad", 0));
        cities.add(new City("Delhi", 3));
        System.out.println(cities);
        System.out.println(cities.contains(new City("Delhi", 3)));
        System.out.println(cities.add(new City("Delhi", 3)));
        System.out.println(cities.size());
    }
}
```

**Output**

```text
[BLR, Chennai, Hyderabad, Delhi]
true
false
4
```

The record’s generated equality checks both components.

The teaching hash deliberately returns the small slot number.

With eight slots these values map to the same indices shown above. BLR and Delhi have equal hashes but unequal names, so both remain.

An equal Delhi copy adds nothing.

**Eclipse debugging exercise**

1. Break on the Delhi insertion. Run Debug As → Java Application. Turn off Show Logical Structure in Variables if Eclipse hides raw fields.
2. Expand `cities → map → table → [3]`. Before adding Delhi, inspect BLR’s `next` and `after`.
3. Step over with F6. BLR’s `next` now leads to Delhi. Its `after` still leads to Chennai.
4. Follow `map.head.after` and inspect Chennai’s `before`. It points back to BLR. The head’s before and tail’s after are null.
5. Compare the object identities reached through `map.tail` and `table[3].next`. Both paths lead to the same Delhi entry.

## 🟪 3. From insertion order to TreeSet

Sir said the LinkedHashSet explanation was short because the preceding classes had already covered hashing.

HashSet, LinkedHashSet, HashMap and LinkedHashMap share core hashing mechanisms in OpenJDK.

Capacity, thresholds, resizing and collision handling still apply.

Linked variants maintain an additional order sequence.

**TreeSet** implements NavigableSet using a TreeMap.

It keeps elements sorted by their natural order or by a Comparator supplied when constructing the set.

Comparison decides both placement and uniqueness.

Basic add, remove and contains operations take O(log n) comparisons.

### Program 4 · Ascending, descending, duplicate and null

```java
import java.util.*;
class SortedCities {
    public static void main(String[] args) {
        TreeSet<String> cities = new TreeSet<>();
        cities.addAll(List.of("BLR", "Delhi", "Gurgaon", "Ahmedabad",
                              "Hyderabad", "Chennai"));
        System.out.println(cities.add("BLR"));
        cities.add("XYZ");
        System.out.println(cities);
        System.out.println(cities.descendingSet());
        try {
            cities.add(null);
        } catch (NullPointerException ex) {
            System.out.println(ex.getClass().getSimpleName());
        }
        TreeSet<String> optional = new TreeSet<>(Comparator.nullsLast(
                                                  Comparator.naturalOrder()));
        optional.add("BLR");
        optional.add(null);
        System.out.println(optional);
    }
}
```

**Output**

```text
false
[Ahmedabad, BLR, Chennai, Delhi, Gurgaon, Hyderabad, XYZ]
[XYZ, Hyderabad, Gurgaon, Delhi, Chennai, BLR, Ahmedabad]
NullPointerException
[BLR, null]
```

- A second BLR compares as zero, so `add` returns false. XYZ follows the original cities. The descending view presents the reverse order.
- **Student request** — Try null. Natural ordering throws NullPointerException. The exception is caught here so the remaining experiment can run.
- **Extra clarification** — A comparator that handles null explicitly can accept it. The final set puts null last. Ordinary HashSet and LinkedHashSet each allow one null.

## 🔤 4. How does Java decide which String is smaller?

**Comparable<T>** is an interface a class implements to define its natural order through `int compareTo(T other)`. **Comparator<T>** supplies an external ordering through `int compare(T a, T b)`. In conversation Sir referred to the comparison method generally. Use the exact method names in interviews.

| Sign of `a.compareTo(b)` | Meaning | Tree search for a relative to b |
|---|---|---|
| Negative | a comes first | Go left |
| Zero | Equivalent for this ordering | Existing entry found |
| Positive | a comes later | Go right |

Only the sign matters. Results can be values other than −1 or 1.

### Program 5 · Bangalore, BAA and XYZ

```java
class WordOrder {
    public static void main(String[] args) {
        for (String[] pair : new String[][]{
                {"A", "B"}, {"Bangalore", "XYZ"}, {"BANGALORE", "BAA"},
                {"BLR", "BLR"}, {"BA", "BAA"}, {"a", "A"}}) {
            String a = pair[0], b = pair[1];
            System.out.println(a + " vs " + b + " = " + a.compareTo(b));
        }
    }
}
```

**Output**

```text
A vs B = -1
Bangalore vs XYZ = -22
BANGALORE vs BAA = 13
BLR vs BLR = 0
BA vs BAA = -1
a vs A = 32
```

**Student doubt** — Does Bangalore have a bigger total character value because it is longer than XYZ?

Java compares from the start and stops at the first mismatch. B precedes X, so Bangalore comes first.

**Sir’s follow-up to Rohit** — Compare BANGALORE with BAA.

The first two positions match.

The third comparison is N against A. N has value 78 and A has value 65.

The difference is +13, so BAA comes first.

If one entire word is a prefix, the shorter one comes first.

**Technical correction** — Sir used ASCII values for English letters. Java String natural order compares UTF-16 code units lexicographically. For these basic Latin letters the numbers agree with ASCII. Case matters. Natural order is not a language-specific dictionary order.

## 🌳 5. How does the tree choose left or right?

Sir sketched a root of 50 with smaller values on the left and larger values on the right. A student asked how Java knows which direction to choose.

Compare the incoming value with the current node, move one level and repeat.

```mermaid
flowchart TD
    R["50"] -->|smaller| A["30"]
    R -->|larger| B["80"]
    A -->|smaller| C["25"]
    A -->|larger| D["40"]
    style R fill:#bfdbfe,color:#111
    style A fill:#bbf7d0,color:#111
    style C fill:#fde68a,color:#111
```

This is an illustrative search tree. TreeMap can rotate nodes to maintain balance. The original first insertion need not remain the root.

### Program 6 · Extra lab showing actual comparisons

```java
import java.util.*;
class TraceTree {
    public static void main(String[] args) {
        Comparator<Integer> trace = (a, b) -> {
            int result = Integer.compare(a, b);
            System.out.println(a + " vs " + b + " gives " + result);
            return result;
        };
        TreeSet<Integer> numbers = new TreeSet<>(trace);
        for (int n : new int[]{50, 80, 30, 25, 40, 25})
            System.out.println("added " + numbers.add(n));
        System.out.println(numbers);
        System.out.println("found " + numbers.contains(40));
    }
}
```

**Output**

```text
50 vs 50 gives 0
added true
80 vs 50 gives 1
added true
30 vs 50 gives -1
added true
25 vs 50 gives -1
25 vs 30 gives -1
added true
40 vs 50 gives -1
40 vs 30 gives 1
added true
25 vs 50 gives -1
25 vs 30 gives -1
25 vs 25 gives 0
added false
[25, 30, 40, 50, 80]
40 vs 50 gives -1
40 vs 30 gives 1
40 vs 40 gives 0
found true
```

| Incoming value | Route in the example | Result |
|---|---|---|
| 50 | Empty tree | Root. OpenJDK checks the first key against itself |
| 80 | Greater than 50 | Right |
| 30 | Less than 50 | Left |
| 25 | Less than 50, then less than 30 | Left of 30 |
| 40 | Less than 50, then greater than 30 | Right of 30 |
| 25 again | Find the existing 25 and compare as zero | Rejected |

Reading the tree **in order** means visit the left subtree, then the current node, then the right subtree.

This gives 25, 30, 40, 50, 80.

The comparison trace is implementation-specific.

The sorted result is guaranteed by the ordering.

### ⚠️ Interview correction • O(log n) versus half the data

Sir used a 50% analogy to show that one branch can be discarded. Apply that idea repeatedly. Scanning half of n once is still O(n). A balanced search follows one path down the tree.

| Elements | Half the elements | Approximate levels in a nearly perfect tree |
|---|---|---|
| 500 | 250 | 9 |
| 1,000 | 500 | 10 |
| 10,000 | 5,000 | 14 |

The final column illustrates scale.

It is not an exact limit for every red-black tree. A **red-black tree** is a binary search tree that uses colour rules, recolouring and rotations to keep height logarithmic.

An unbalanced binary search tree can deteriorate into a linear chain.

**Student question about capacity** — TreeSet offers constructors for natural ordering, a comparator or an existing collection.

It has no hash-bucket capacity or load factor.

Adding a member creates a tree entry as needed.

## 🧠 6. The long debugger discussion • Why were the indices decreasing?

A student saw bucket positions such as 10, 9 and 8 while inserting successive elements.

Sir returned to the drawing with example positions 3, 6 and 0.

The apparent direction can be coincidental. A bucket index selects storage.

An encounter position tells you when an item will be visited.

### Program 7 · Print sequence numbers without depending on buckets

```java
import java.util.*;
class ArrivalNumbers {
    public static void main(String[] args) {
        LinkedHashSet<Integer> arrivals = new LinkedHashSet<>(16);
        arrivals.addAll(List.of(10, 9, 8, 10));
        int position = 1;
        for (int key : arrivals) {
            int slot = (key ^ (key >>> 16)) & 15;
            System.out.println("arrival " + position++ + " key " + key + " slot " + slot);
        }
    }
}
```

**Output**

```text
arrival 1 key 10 slot 10
arrival 2 key 9 slot 9
arrival 3 key 8 slot 8
```

The loop counts from one for display.

The formula models a 16-slot OpenJDK table.

The three successful insertions remain in arrival order even though their bucket numbers decrease.

There is no positional `get(int)` on LinkedHashSet.

**Compiler lab** — The ZIP includes the diagnostic for this intentional mistake.

```text
class Lab1 {
    public static void main(String[] args) {
        java.util.LinkedHashSet<String> cities = new java.util.LinkedHashSet<>();
        cities.add("BLR");
        System.out.println(cities.get(0));
    }
}
```

Use `getFirst()` on a nonempty LinkedHashSet in Java 21 when you need the first member. For repeated arbitrary indexed access, choose a suitable List or create a snapshot with `new ArrayList<>(cities)`.

### More student questions from the drawing

- **Do bucket links exist only after a collision?** The first ordinary entry already has a next field. It stays null until a successor exists. Empty buckets contain no nodes.
- **What if Delhi collides with BLR after Chennai and Hyderabad arrive?** Delhi joins BLR’s bin and becomes the fourth arrival. Program 3 shows both paths.
- **What is Chennai’s previous value?** If BLR immediately preceded it, Chennai’s before points to BLR. The first entry has no predecessor and the last has no successor.
- **Does treeification change every chain?** Only the crowded bin changes. The global insertion sequence survives. A TreeSet orders the entire set by comparison. A tree inside a hash bin serves local lookup.
- **Why different thresholds for changing back?** Sir returned to this at the end. If adding and removing one key repeatedly reversed the representation, Java could waste work rebuilding it. Separate thresholds reduce that switching. In OpenJDK 21, ordinary insertion into an eight-entry chain can treeify on the ninth entry at capacity 64 or more. During a resize split, groups of six or fewer can revert to lists. Normal removal also considers tree shape.

## ⏱️ 7. Which implementation is faster?

A student proposed that TreeSet might insert faster.

Sir asked the student to specify the operation first.

That is a useful interview habit.

Discuss the operation, the order required and the cost of comparing or hashing the keys.

| Property | HashSet | LinkedHashSet | TreeSet |
|---|---|---|---|
| Backing implementation | HashMap | LinkedHashMap | TreeMap |
| Iteration | Unspecified | Insertion order with ordinary add | Sorted |
| Membership test | Hash and equality | Hash and equality | Comparison returns zero |
| Basic add | Expected amortized O(1) | Expected amortized O(1) | O(log n) |
| Contains and remove | Expected O(1) | Expected O(1) | O(log n) |
| Traverse all | O(size + capacity) | O(size) | O(size) |
| Null | One | One | Natural order rejects it |
| Extra structure | Bucket table | Table plus encounter links | Balanced search tree |

These costs assume reasonably distributed hashes and constant-cost key operations. O(1) grows more slowly than O(log n).

It does not guarantee a faster stopwatch result for every input.

Choose TreeSet when maintaining sorted order or answering range queries is part of the requirement.

**Sir’s study advice** — Revise the hash sessions before memorising LinkedHashSet.

Learn to draw a node, a list, a search tree and a balanced tree.

He challenged students worried about a career gap to practise small array problems alongside Java and progress to set problems as they gain confidence.

His percentages were a way of encouraging gradual practice.

Draw each comparison on paper.

## 👨‍💻 8. Why does String work but Employee fail?

### Program 8 · Reproduce the classroom exception

```java
import java.util.*;
class EmployeeFailure {
    record Employee(int id) {}
    public static void main(String[] args) {
        TreeSet<Employee> staff = new TreeSet<>();
        try {
            for (int id : new int[]{30, 10, 20}) {
                System.out.println("trying " + id);
                staff.add(new Employee(id));
            }
        } catch (ClassCastException ex) {
            System.out.println(ex.getClass().getSimpleName());
        }
        System.out.println("size " + staff.size());
    }
}
```

**Output**

```text
trying 30
ClassCastException
size 0
```

The generic type restricts what can be inserted.

It supplies no sorting rule.

String implements Comparable.

This employee record already has equals and hashCode, but it has no natural order.

OpenJDK checks comparability on the first insertion, so the other attempts never run.

The exception is ClassCastException.

The earlier null experiment had a different cause.

### Program 9 · Sir’s experiment with an always-zero result

```java
import java.util.*;
class AlwaysZero {
    record Employee(int id) implements Comparable<Employee> {
        @Override public int compareTo(Employee other) { return 0; }
    }
    public static void main(String[] args) {
        Set<Employee> staff = new TreeSet<>();
        for (int id : new int[]{30, 10, 20})
            System.out.println(staff.add(new Employee(id)));
        System.out.println(staff);
        System.out.println(staff.contains(new Employee(999)));
    }
}
```

**Output**

```text
true
false
false
[Employee[id=30]]
true
```

The first employee becomes the initial entry.

The next two compare as zero and are rejected.

The extra lookup for 999 also returns true.

This ordering treats every employee as equivalent, conflicting with the record’s ID-based equality.

**Why not always return −1?** Sir briefly experimented with negative results. A valid ordering must compare an item with itself as zero.

Reversing the arguments must reverse the sign for unequal items.

Returning a constant negative number violates those rules and can make searches unreliable.

## 🛠️ 9. Extra practice • Finish the employee sorting problem

Sir reserved the complete custom comparison implementation for the next class. This solution lets you practise both choices now.

### Program 10 · Natural order by ID and optional order by name

```java
import java.util.*;
class EmployeeOrder {
    record Employee(int id, String name) implements Comparable<Employee> {
        @Override public int compareTo(Employee other) {
            int byId = Integer.compare(id, other.id);
            return byId != 0 ? byId : name.compareTo(other.name);
        }
    }
    public static void main(String[] args) {
        var input = List.of(new Employee(30, "Asha"), new Employee(10, "Ravi"),
                            new Employee(20, "Asha"), new Employee(20, "Asha"));
        TreeSet<Employee> natural = new TreeSet<>(input);
        TreeSet<Employee> byName = new TreeSet<>(
            Comparator.comparing(Employee::name).thenComparingInt(Employee::id));
        byName.addAll(input);
        System.out.println(natural);
        System.out.println(byName);
        System.out.println(byName.size());
    }
}
```

**Output**

```text
[Employee[id=10, name=Ravi], Employee[id=20, name=Asha], Employee[id=30, name=Asha]]
[Employee[id=20, name=Asha], Employee[id=30, name=Asha], Employee[id=10, name=Ravi]]
3
```

1. `implements Comparable<Employee>` gives the class a natural order. `Integer.compare` safely compares IDs without subtraction overflow.
2. If IDs tie, names break the tie. Both fields must match for zero, which agrees with this record’s equality.
3. The second set receives an external Comparator. It compares names first and IDs second.
4. Both Asha entries survive because their IDs differ. The exact duplicate is discarded. Without the ID tie-breaker a name-only comparator would lose one Asha.
5. In a real employee directory, if only ID defines identity, design equality and ordering around that business rule. Keep fields used for ordering stable while the object belongs to the tree.

## 🎤 10. Closing interview questions

**Why can’t equals alone sort employees?** It gives a yes or no answer.

When two employees differ, it cannot tell the tree which direction to take. A comparison supplies less than, equivalent or greater than.

**Does TreeSet use hashCode?** Its membership and ordering operations use comparisons. Calling `hashCode()` on the set itself is a separate operation inherited from the Set contract.

**Does Employee always need to implement Comparable?** A natural-order TreeSet needs mutually comparable elements.

You can instead supply a suitable Comparator when constructing the set.

This is useful when the same employee data needs several sort orders.

**How does automatic balancing work?** Sir recommended tracing a small tree before studying red-black balancing.

The collection maintains its internal structure automatically.

Start with ordinary search paths, then study rotations and recolouring separately.

### One-minute answer to practise aloud

> I choose a Set when I need unique values. For fast membership checks with no order requirement, I usually use HashSet. LinkedHashSet adds links between entries so I can iterate in insertion order. TreeSet maintains sorted order through comparisons and gives logarithmic basic operations. For custom objects I check what equality means and make sure my ordering treats the right objects as duplicates.

### Revision checklist

- [ ] Explain why BLR prints first in one set and Ahmedabad in another.
- [ ] Draw BLR’s bucket next and encounter-order after links separately.
- [ ] Predict the result of removing and reinserting Delhi.
- [ ] Trace BANGALORE against BAA and find the first difference.
- [ ] Explain why scanning 250 of 500 elements is linear.
- [ ] Reproduce the Employee exception, then fix it using each ordering approach.
- [ ] Remove the name comparator’s tie-breaker and predict which employee disappears.

**Technical references** · [HashSet](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashSet.html) · [LinkedHashSet](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/LinkedHashSet.html) · [TreeSet](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/TreeSet.html) · [Comparable](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Comparable.html) · [OpenJDK LinkedHashMap source](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/LinkedHashMap.java)

---

[← Previous](56-HashSet-and-Treeification-Day-57.md) · [Class index](README.md) · [Next →](58-TreeSet-Comparable-and-Sorting-Day-59.md)
