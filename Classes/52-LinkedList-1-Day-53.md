<a id="lesson-52"></a>

## 52 - LinkedList 1 - Day 53

[← Previous](51-ArrayList-Time-Complexity-Day-52.md) · [Class index](README.md) · [Next →](53-HashSet-1-Day-54.md)

**📖 What is a LinkedList?**

Java's `LinkedList` stores items in nodes. Each node holds a value and links to the previous and next nodes.

Adding or removing at either end takes O(1). Finding a middle position by index can take O(n).

**💡 Example** — In A, B, C, removing B connects A to C. Finding B may take more work than changing the links.

# ☕ LinkedList 1 day 53


**The question that divided the class** — If inserting Ahmedabad changes just a few links, why can `add(index, city)` still take **O(n)**?

**Short answer** — Java first finds the position. That walk can grow with the list. Once Java has the right nodes, it changes a fixed number of references. Always explain both steps in an interview.

> 📌 These notes follow the full available auto-caption track. The player buffered and the small preview showed the memory sketch without readable fine detail. Diagrams and classroom programs are reconstructions. Screen-only lines may be missing. Discussions are paraphrased. Extra labs and corrections are labelled. Outputs come from running the examples on OpenJDK 21.

**Practice setup** — Extract the ZIP.

Open `src` in Eclipse or run `java src/CityList.java` from the extracted directory with JDK 21.

Each example runs independently.

Compare with its file in `expected`.

Keep `compiler-lab` separate because it contains an intentional error.

## 🟦 1. Opening recap • Why does ArrayList give fast reads?

Sir asked for the reason behind **O(1)**. Imagine 80 numbered seats. If you know the seating layout and need seat 25, you can go straight there. If you only know a face, you might check every seat.

- **Random access** means reaching an element by position without walking through the preceding elements.
- **Linear search** means examining elements in sequence until a match appears or you run out of elements.
- **Time complexity** describes how the amount of work grows with input size. Constant time does not mean exactly one machine instruction.

### 🧪 Extra lab 1 • A position versus a name

```java
import java.util.*;
class SeatLookup {
    public static void main(String[] args) {
        var seats = new ArrayList<>(List.of("A", "B", "C", "D"));
        System.out.println(seats.get(2));
        System.out.println(seats.indexOf("C"));
        seats.add(2, "X");
        System.out.println(seats);
        seats.remove(2);
        System.out.println(seats);
    }
}
```

**Output**

```text
C
2
[A, B, X, C, D]
[A, B, C, D]
```

1. The constructor copies the four references into a mutable list.
2. `get(2)` reads the third slot directly. `indexOf("C")` checks A, B and C to discover that position.
3. Inserting X moves C and D one slot right. Removing X closes the gap by moving them left.
4. With n elements, inserting at i shifts **n − i** existing entries. Removing at i shifts **n − i − 1**. Growth can also need an array copy.

**Precision for interviews** — Sir drew adjacent memory boxes. In an `ArrayList<String>` the indexed slots hold references. The String objects themselves can live elsewhere. You never calculate a physical Java object address in application code.

## 🟩 2. What do “linked” and “list” mean?

**Interview definition** — A linked list stores items in connected nodes. Java’s `LinkedList<E>` links each node to its neighbors in both directions. It supports both `List<E>` and `Deque<E>` operations.

- **Linked** describes how one node leads to another. The nodes need no particular physical arrangement.
- **List** gives each element a logical position. Insertion at a chosen position changes the sequence. Ordered does not mean automatically sorted.
- **Deque** means double-ended queue. You can add and remove at either end.
- Both `ArrayList` and `LinkedList` accept duplicates. The general `List` contract allows implementations to restrict duplicates.

### 🚆 Sir’s train question • Why does only one need capacity?

Imagine a fellow passenger asking why you keep mentioning capacity for ArrayList. Saying “it uses an array” leaves out the important step. An array has a fixed length. To allow future appends, an ArrayList can keep unused slots. When those run out, it needs a larger backing array.

| Term | ArrayList | LinkedList |
|---|---|---|
| Size | Number of elements present | Number of elements present |
| Capacity | Number of slots in the backing array | No backing array or slot capacity |
| Empty container | May defer allocating element storage | No element nodes |
| Adding an element | Store a reference, growing if needed | Allocate a node and connect it |
| Memory overhead | Unused slots and array header | Node headers and two neighbour links per entry |

**Student answer refined** — “Dynamic array” describes the container’s behaviour. Each individual array has a fixed length. LinkedList grows one node at a time and still depends on available memory.

## 🧠 3. What exactly is inside a node?

A **node** is an object holding an element and the references needed to reach its neighbours.

Sir used a made-up address such as XYZ123.

Read that as a reference to another node.

The spelling of a city does not tell Java where its node lives.

| Structure | Fields in a typical node | Movement from the current node |
|---|---|---|
| Singly linked | item, next | Forward |
| Doubly linked | prev, item, next | Forward and backward |

```mermaid
flowchart LR
  F["first"] --> B["BLR"]
  B -->|next| C["Chennai"]
  C -->|prev| B
  C -->|next| H["Hyderabad"]
  H -->|prev| C
  L["last"] --> H
  style B fill:#bbf7d0,color:#111
  style C fill:#bfdbfe,color:#111
  style H fill:#fef3c7,color:#111
```

This three-city illustration stops at Hyderabad. The full classroom list continues to Ahmedabad.

### 💻 Program 2 • Rebuild Sir’s city list

```java
import java.util.*;
class CityList {
    public static void main(String[] args) {
        LinkedList<String> cities = new LinkedList<>();
        cities.add("BLR");
        cities.add("Chennai");
        cities.add("Hyderabad");
        cities.add("Mysore");
        cities.add("Delhi");
        cities.add("Chandigarh");
        cities.add("Ahmedabad");
        System.out.println(cities);
        System.out.println(cities.getFirst() + " / " + cities.getLast());
        System.out.println(cities.size());
        cities.add("BLR"); // extra duplicate check
        System.out.println(cities.indexOf("BLR") + " / " + cities.lastIndexOf("BLR"));
    }
}
```

**Output**

```text
[BLR, Chennai, Hyderabad, Mysore, Delhi, Chandigarh, Ahmedabad]
BLR / Ahmedabad
7
0 / 7
```

**Debug it in Eclipse** — Put a breakpoint on the first print statement.

Start Debug As → Java Application.

Expand `cities` in Variables.

If Eclipse displays only the collection contents, enable the logical structure toggle’s raw-field view by turning off Show Logical Structure.

Inspect `first`, `last` and `size`.

Expand `first.next.prev` and compare its object identity with `first`.

| Index | prev points to | item | next points to |
|---|---|---|---|
| 0 | null | BLR | Chennai |
| 1 | BLR | Chennai | Hyderabad |
| 2 | Chennai | Hyderabad | Mysore |
| 3 | Hyderabad | Mysore | Delhi |
| 4 | Mysore | Delhi | Chandigarh |
| 5 | Delhi | Chandigarh | Ahmedabad |
| 6 | Chandigarh | Ahmedabad | null |

**Student doubt** — What comes before Bangalore?

Sir confirmed that the first node’s `prev` is null.

The last node’s `next` is also null.

The final extra append creates another BLR node at index 7.

Ahmedabad now has a next node.

### 🔬 Extra lab 3 • See the links without opening JDK internals

```java
class NodeWalk {
    static class Node {
        String item;
        Node prev, next;
        Node(String item) { this.item = item; }
    }
    public static void main(String[] args) {
        Node first = new Node("BLR");
        Node middle = new Node("Chennai");
        Node last = new Node("Hyderabad");
        first.next = middle;
        middle.prev = first;
        middle.next = last;
        last.prev = middle;
        for (Node p = first; p != null; p = p.next)
            System.out.println(p.item);
        System.out.println(middle.prev == first);
        System.out.println(first.prev == null && last.next == null);
        for (Node p = last; p != null; p = p.prev)
            System.out.println(p.item);
    }
}
```

**Output**

```text
BLR
Chennai
Hyderabad
true
true
Hyderabad
Chennai
BLR
```

The constructor sets the payload.

Java initializes the two reference fields to null.

Each pair of assignments builds one two-way connection.

The loop variable `p` moves while `first` stays unchanged.

Here `==` deliberately tests whether two references lead to the same node.

## 🔎 4. The Delhi dry run • Why knowing first is insufficient

A student suggested the problem was a missing base address.

Sir asked the class whether the list actually knows its first node. **It does.** House number 29 might suggest number 30 next door. A node’s logical successor could be anywhere.

Only the stored link tells you where to go.

### Program 4 • Count Sir’s forward search

```java
import java.util.*;
class FindDelhi {
    public static void main(String[] args) {
        var cities = new LinkedList<>(List.of("BLR", "Chennai", "Hyderabad",
                                             "Mysore", "Delhi", "Chandigarh", "Ahmedabad"));
        int visits = 0;
        for (String city : cities) {
            System.out.println(++visits + " " + city);
            if ("Delhi".equals(city)) break;
        }
        System.out.println(cities.get(4));
        System.out.println(cities.indexOf("Pune"));
    }
}
```

**Output**

```text
1 BLR
2 Chennai
3 Hyderabad
4 Mysore
5 Delhi
Delhi
-1
```

- The enhanced loop uses an iterator. Each visit increments the counter before printing. The first four comparisons fail. Delhi succeeds on **visit 5 after 4 forward hops**.
- `get(4)` already knows the position. OpenJDK starts at index 6 and follows `prev` twice through Chandigarh to Delhi. That takes **2 hops**.
- `indexOf("Pune")` has only a value. All seven comparisons fail, so it returns −1.

**Interview formula** — For a valid index i, the nearer end is `min(i, n − 1 − i)` links away.

Both endpoints cost O(1). A middle read is O(n).

Repeatedly calling `get(i)` for every index can cost O(n²).

One iterator pass costs O(n).

## 🟧 5. Coffee-break assignment • Insert Ahmedabad at index 2

Sir asked everyone to predict **O(1) or O(n)**, write the overloaded `add` call, then debug it.

The captions mention Mumbai and also describe BLR immediately before Chennai.

The reconstruction places Mumbai first so that BLR and Chennai surround the requested insertion point.

### Program 5 • Assignment solution

```java
import java.util.*;
class InsertCity {
    public static void main(String[] args) {
        var cities = new LinkedList<>(List.of("Mumbai", "BLR", "Chennai", "Hyderabad"));
        System.out.println(cities);
        cities.add(2, "Ahmedabad");
        System.out.println(cities);
        System.out.println(cities.remove(2));
        System.out.println(cities);
    }
}
```

**Output**

```text
[Mumbai, BLR, Chennai, Hyderabad]
[Mumbai, BLR, Ahmedabad, Chennai, Hyderabad]
Ahmedabad
[Mumbai, BLR, Chennai, Hyderabad]
```

1. `add(city)` appends. `add(index, city)` inserts **before** the element currently at that index. `set(index, city)` replaces an existing value.
2. Before the call, index 2 holds Chennai. With four nodes, Java can reach Chennai from Hyderabad in one backward step.
3. Remember Chennai’s predecessor BLR. Create a new node with BLR as `prev` and Chennai as `next`.
4. Point BLR’s `next` at Ahmedabad. Point Chennai’s `prev` at Ahmedabad. Increase size from four to five.
5. The two original nodes remain in place. Chennai’s **logical index** becomes 3. Removing index 2 returns Ahmedabad, reconnects BLR and Chennai, and restores size four.

```mermaid
flowchart TB
  subgraph Before
    B["BLR"] <--> C["Chennai"]
  end
  subgraph After
    D["BLR"] <--> A["Ahmedabad"]
    A <--> E["Chennai"]
  end
  B -. "same node" .-> D
  C -. "same node" .-> E
  style A fill:#fde68a,color:#111
```

**Debugger tip** — Stop on `cities.add(2, "Ahmedabad")`. Record the identities of `first.next` and `last.prev`. Step over with F6. Expand both nodes again. Their identities should match your earlier observations. Both now link to the new node. Sir mentioned yellow highlighting. Highlight colours depend on the IDE settings, so compare the actual references too.

### 🧪 Extra lab 6 • Perform the link changes yourself

```java
class Relink {
    static class Node {
        String city;
        Node prev, next;
        Node(String city) { this.city = city; }
    }
    public static void main(String[] args) {
        Node left = new Node("BLR");
        Node right = new Node("Chennai");
        left.next = right;
        right.prev = left;
        Node x = new Node("Ahmedabad");
        x.prev = left;
        x.next = right;
        left.next = x;
        right.prev = x;
        System.out.println(left.next.city + " / " + right.prev.city);
        System.out.println(left.next.next == right);
        x.prev.next = x.next;
        x.next.prev = x.prev;
        x.prev = x.next = null;
        System.out.println(left.next.city + " / " + right.prev.city);
    }
}
```

**Output**

```text
Ahmedabad / Ahmedabad
true
Chennai / BLR
```

This small model assumes both neighbours exist.

The first two links establish the original pair.

The next four assignments insert x.

To remove x, update its neighbours **before** clearing its own links. A full implementation must also handle empty lists, endpoints and size.

Removing a node does not force immediate garbage collection.

### ⏱️ Why the class gave two answers

| Work | Cost | Reason |
|---|---|---|
| Locate an arbitrary middle position | O(n) | Follow references from the nearer end |
| Connect or disconnect once positioned | O(1) | Fixed number of reference updates |
| Complete indexed middle insertion | O(n) | Traversal dominates |
| Append at size | O(1) | Tail already available |

**Subtle interview point** — If the index is literally always 2, at most two forward hops are needed even for a million elements.

Sir used 2 to show the **middle of a small list**.

For the general case use `size() / 2`, which grows with n.

### 🧪 Extra lab 7 • When the iterator is already there

```java
import java.util.*;
class CursorEdit {
    public static void main(String[] args) {
        var cities = new LinkedList<>(List.of("Mumbai", "BLR", "Chennai", "Hyderabad"));
        ListIterator<String> cursor = cities.listIterator(2);
        cursor.add("Ahmedabad");
        System.out.println(cities);
        System.out.println(cursor.previous());
        cursor.remove();
        System.out.println(cities);
    }
}
```

**Output**

```text
[Mumbai, BLR, Ahmedabad, Chennai, Hyderabad]
Ahmedabad
[Mumbai, BLR, Chennai, Hyderabad]
```

`listIterator(2)` positions the cursor before Chennai. After `add` the cursor lies between Ahmedabad and Chennai. `previous()` crosses Ahmedabad and makes it the last returned element. `remove()` removes that element. Calling `remove()` immediately after `add()` would throw `IllegalStateException`. Reusing a positioned iterator avoids a new search for every local edit.

## ⚖️ 6. ArrayList versus LinkedList • Sir’s interview strategy

Sir advised starting with differences. “Both allow duplicates and preserve order” answers a similarity question. Cover **storage**, **how a position is reached**, and **operation costs**.

| Operation | ArrayList | LinkedList |
|---|---|---|
| Storage | Resizable array of references | Doubly linked nodes |
| Read or replace by arbitrary index | O(1) | O(n) worst case |
| Search by value | O(n) | O(n) |
| Append | Amortized O(1), growth O(n) | O(1) |
| Insert or remove at front | O(n) | O(1) |
| Middle insertion by index | O(n) shifting | O(n) traversal |
| Remove last | O(1) | O(1) |
| One iterator pass | O(n) | O(n) |

**Amortized O(1)** means that spreading occasional expensive resizes across a long series of appends gives constant average work per append.

**Rahul’s question** — Can one project use both? Sir agreed. Pick according to the operation each component performs. For example, a results page may repeatedly access rows by index. A different component may edit neighbouring entries during a scan.

**Technical refinement** — Sir favoured LinkedList for middle edits because it avoids shifts.

Array copying can be very fast, and walking scattered nodes can be expensive.

Neither O(n) label predicts which wins on a particular machine.

Start with ArrayList for general list use.

Consider LinkedList for frequent endpoint operations or edits through an existing iterator.

Measure representative workloads when performance matters.

## 🎤 7. Interview discussion • Back to Java fundamentals

Sir joked about doubting whether anyone would pay you a lakh.

His point was that fear can make familiar questions seem harder. A simple question about `final` split the class.

He asked students to show their answer with code.

When someone supplied String from the back, he teased the helper for answering too.

### Program 8 • Can a final method be overloaded?

**Yes.** Overloading declares multiple methods with the same name and different parameter lists.

Overriding supplies a subclass implementation of an inherited instance method with an override-compatible signature. A final method prevents overriding.

```java
class FinalOverload {
    public final void show(int value) { System.out.println("int " + value); }
    public final void show(String value) { System.out.println("String " + value); }
    public static void main(String[] args) {
        FinalOverload demo = new FinalOverload();
        demo.show(53);
        demo.show("53");
    }
}
```

**Output**

```text
int 53
String 53
```

The compiler selects the first method for an integer literal and the second for a String literal.

Both declarations are final.

You can also overload private or static methods.

Change the number, types or order of parameter types.

Changing only a return type or parameter name is insufficient.

**Extra compiler exercise** — This deliberately fails. See the captured diagnostic in `compiler-lab`.

```text
class Lab1 {
    static class Parent { final void show(int n) {} }
    static class Child extends Parent {
        @Override void show(int n) {}
    }
}
```

Child repeats the inherited signature. Remove the child method or give it a different parameter type and remove `@Override`. A **final class** such as `String` cannot be extended at all.

### 📝 Sir’s rapid-fire prompts • Added answers for revision

| Question raised | Answer you can give |
|---|---|
| Static vs dynamic polymorphism? | Overload resolution happens at compile time. Overridden instance methods dispatch using the runtime object type. |
| Java version and Java 8 features? | State the version you actually used. Java 8 introduced lambdas, method references, streams, default interface methods and the modern date/time API. |
| Collection vs stream? | A collection holds elements. A stream processes a sequence through a pipeline and cannot be reused after a terminal operation. |
| Memory leak despite GC? | Unneeded objects stay reachable, for example through an ever-growing static cache. Bound the cache or remove stale entries. |
| TreeSet vs TreeMap? | TreeSet holds sorted unique elements. TreeMap associates sorted keys with values. Comparison decides key or element equivalence. |
| HashSet vs HashMap? | A set stores distinct elements. A map associates each distinct key with a value. Values can repeat. |
| HashMap vs Hashtable? | HashMap is unsynchronized and permits null keys and values. Legacy Hashtable synchronizes individual operations and rejects nulls. |
| ClassNotFoundException vs NoClassDefFoundError? | Explicit lookup such as `Class.forName` can fail with the checked exception. JVM loading or linking can fail with the error. A previous initialization failure can also cause it. |
| Two people book the same seat? | Many can view it. Enforce uniqueness for the flight and seat in persistent storage, claim it transactionally and handle a losing request as a conflict. |
| Custom exceptions and error codes? | Use a domain exception such as `SeatUnavailableException`. Map it to a stable code such as `SEAT_TAKEN` and a helpful client message. |
| Singleton? | A design that provides one shared instance within a defined scope. A single-constant enum is a simple Java implementation. |

### 🧪 Program 9 • Solve the first non-repeating character prompt

Sir mentioned this as an interview question. This added Java 8 solution counts Unicode code points in encounter order.

```java
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
class FirstUnique {
    static String find(String input) {
        Map<Integer, Long> counts = input.codePoints().boxed()
            .collect(Collectors.groupingBy(Function.identity(),
                     LinkedHashMap::new, Collectors.counting()));
        return counts.entrySet().stream()
            .filter(e -> e.getValue() == 1L)
            .map(e -> new String(Character.toChars(e.getKey())))
            .findFirst().orElse("None");
    }
    public static void main(String[] args) {
        System.out.println(find("swiss"));
        System.out.println(find("aabb"));
        System.out.println(find(""));
    }
}
```

**Output**

```text
w
None
None
```

1. `codePoints()` reads character codes. `boxed()` wraps them as Integer keys.
2. `Function.identity()` groups equal codes together. `LinkedHashMap` remembers the order of first appearance.
3. For swiss the counts are s × 3, w × 1, i × 1. Filtering leaves w and i.
4. Convert the first surviving code back to a String. Empty input or repeated pairs return None. Expected time is O(n), with O(k) extra space for k distinct codes.

## 🗣️ 8. Closing questions and homework

- **Can we get the interview questions?** Sir said he would share them later. He mentioned recurring comparisons and salary questions. His estimate of repeated questions was personal experience.
- **When can we attend interviews?** Sir said toward the end of the program. A student wanted earlier exposure to reduce fear. His advice was to build confidence gradually through practice.
- **Which list is better for retrieval?** For a known arbitrary index, choose ArrayList. If you only know a value, either list might need a full scan.
- **Is LinkedList indexed?** Yes. It accepts an index through the List API. Internally it walks links. A student pointed out that screen sharing had stopped. Sir returned to the example of inserting Delhi at index 3.

### Program 10 • Recreate the final Delhi demonstration

```java
import java.util.*;
class DelhiAtThree {
    public static void main(String[] args) {
        List<String> cities = new LinkedList<>(List.of("BLR", "Chennai", "Hyderabad", "Mysore"));
        cities.add(3, "Delhi");
        System.out.println(cities);
        System.out.println(cities.get(3));
        System.out.println(cities instanceof RandomAccess);
        System.out.println(new ArrayList<>(cities) instanceof RandomAccess);
    }
}
```

**Output**

```text
[BLR, Chennai, Hyderabad, Delhi, Mysore]
Delhi
false
true
```

Delhi becomes the fourth entry.

Mysore moves to logical index 4.

The final two lines are an added check.

The `RandomAccess` marker signals efficient indexed access. A list can support `get(int)` without implementing that marker.

**Boundary check** — With size 5, `add(5, city)` appends. `get(5)` and `remove(5)` throw `IndexOutOfBoundsException`. Their last valid index is 4.

## ✅ One-minute revision

Sir closed by asking everyone to compare the lists and justify the time complexity before the next data structure.

- [ ] Draw the seven cities from memory. Label both null links.
- [ ] Explain why searching for Delhi and retrieving index 4 follow different paths.
- [ ] Insert Ahmedabad, then undo the operation without losing either neighbour.
- [ ] Explain what changes when an iterator is already positioned.
- [ ] Show final method overloading and explain why the compiler exercise fails.

**Answer to practise aloud** — “ArrayList stores references in a resizable array, so reading a known index takes constant time. LinkedList uses doubly linked nodes and walks from the closer end. Middle insertion by index can take linear time in both. ArrayList shifts entries, while LinkedList spends time finding the position. Once my iterator is there, LinkedList can insert by updating a fixed number of links.”

**Further reading** — [Java 21 LinkedList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/LinkedList.html) · [ArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html) · [ListIterator](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ListIterator.html)

---

[← Previous](51-ArrayList-Time-Complexity-Day-52.md) · [Class index](README.md) · [Next →](53-HashSet-1-Day-54.md)
