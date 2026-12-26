<a id="lesson-62"></a>

## 62 - Iteration - Day 63

[← Previous](61-HashMap-LinkedHashMap-and-TreeMap-Day-62.md) · [Class index](README.md) · [Next →](63-Iteration-and-Exceptions-Day-64.md)

**📖 What is iteration?**

Iteration means visiting items one at a time. An **iterator** keeps track of your position.

Use `hasNext()` to check whether an item remains. Use `next()` to read it and move forward.

**💡 Example** — For a list containing A and B, the first two calls to `next()` return A and B. Now `hasNext()` returns false.

# ☕ Iteration day 63


**Can you print every key and value in a map without looking up the syntax?** Sir treated this as a hands-on interview test.

By the end, try writing Program 6 from memory and explain why each type changes.

> **Source note** — I followed the available automatic captions from the opening discussion through the last student question. The YouTube player stayed on a loading screen. The diagrams and class programs are reconstructions based on the discussion. Product names and some values are illustrative. Extra experiments and corrections are labelled. Console results come from OpenJDK 21.

## 🟢 1. Why can we iterate a List or Set?

After checking whether anyone had questions about maps, Sir returned to the hierarchy. His opening diagram matters later when `map.iterator()` fails to compile.

```mermaid
flowchart TD
    I["Iterable of E"] -->|extended by| C["Collection of E"]
    C --> L[List]
    C --> S[Set]
    L --> A[ArrayList]
    S --> H[HashSet]
    I -->|"iterator() returns"| R["Iterator of E"]
    M[Map] -->|"entrySet() returns"| V["Set of Map.Entry"]
    V -->|"iterator() returns"| E["Iterator of Map.Entry"]
    style I fill:#bbf7d0,color:#111
    style R fill:#bfdbfe,color:#111
    style M fill:#fde68a,color:#111
```

| Interview term | Definition you can say aloud |
|---|---|
| **Iteration** | Visiting elements one at a time so that we can read or process them. |
| **Iterable<E>** | An interface that allows an object to supply an iterator through `iterator()`. An Iterable can be used in an enhanced for loop. |
| **Iterator<E>** | An interface for moving forward through a sequence, checking for another element and retrieving it. Some iterators also support removal. |
| **Cursor** | The iterator's current traversal position. In a list, imagine a gap immediately before the next element. |
| **Encounter order** | The sequence in which the source presents its elements. The collection's ordering rules determine what you can rely on. |

**Class story.** A candidate repeatedly pronounced “iterate” as “irritate” while reading a prepared answer. The interviewer joked that the candidate was irritating him. A student wondered whether it was a patience test. Sir clarified that the interviewer was asking a technical question about the purpose of a for-each loop.

**A clear answer** — “An enhanced for loop lets me process each element of an array or Iterable without maintaining an index myself.” For an Iterable, Java uses an iterator behind the scenes. An array has separate language support.

## 🛒 2. One product list, three traversal styles

Sir changed the collection name to the plural `products` and used the singular `product` for the current item. That small convention makes the enhanced loop easier to read.

### Program 1 · Class reconstruction

```java
import java.util.*;

class Products {
    public static void main(String[] args) {
        List<String> products = new ArrayList<>();
        products.add("Laptop");
        products.add("Mouse");
        products.add("Keyboard");

        for (int index = 0; index < products.size(); index++) {
            System.out.println(index + " " + products.get(index));
        }

        for (String product : products) {
            System.out.println("Each " + product);
        }

        Iterator<String> itr = products.iterator();
        while (itr.hasNext()) {
            String product = itr.next();
            System.out.println("Iterator " + product);
        }
    }
}
```

**Output**

```text
0 Laptop
1 Mouse
2 Keyboard
Each Laptop
Each Mouse
Each Keyboard
Iterator Laptop
Iterator Mouse
Iterator Keyboard
```

1. `List<String>` describes the public operations and element type. `new ArrayList<>()` supplies the implementation.
2. Three calls to `add` establish the order. The valid indices are 0, 1 and 2.
3. The indexed loop checks `index < size()` before calling `get`. Using `<=` would eventually request index 3.
4. The enhanced loop assigns each successive item to `product`. It is convenient when the position is irrelevant.
5. `products.iterator()` creates a traversal object. The generic type tells the compiler that `next()` returns a String.
6. The while condition checks availability. Only `next()` consumes the item. Storing its result lets you print and process it without advancing twice.

**Sir's backend example.** A service often reads a group of records from a database and then processes each record. If the result is a `List<Employee>`, the traversal variable is `Iterator<Employee>` and `next()` gives an Employee. Sir suggested practising this in a plain editor so autocomplete cannot hide a gap in understanding.

### Dry run · Watch the cursor

| Position before check | hasNext() | next() gives | Position afterwards |
|---|---|---|---|
| Before Laptop | true | Laptop | Before Mouse |
| Before Mouse | true | Mouse | Before Keyboard |
| Before Keyboard | true | Keyboard | End |
| End | false | Loop skips next | End |

An empty list starts at the last row.

In Sir's five-element example, there are five successful next calls and six condition checks in a complete while loop.

After reading item five of ten, a normal iterator can return item six.

It has no previous method to take you back to four.

### Program 2 · Extra experiment with exhaustion

```java
import java.util.*;

class CursorCheck {
    public static void main(String[] args) {
        Iterator<String> it = List.of("A", "B").iterator();
        System.out.println(it.hasNext());
        System.out.println(it.hasNext());
        System.out.println(it.next());
        System.out.println(it.next());
        System.out.println(it.hasNext());
        try {
            it.next();
        } catch (NoSuchElementException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        System.out.println(List.of().iterator().hasNext());
    }
}
```

**Output**

```text
true
true
A
B
false
NoSuchElementException
false
```

Repeated checks leave A available.

The first next returns A, the second returns B and a third throws **NoSuchElementException**.

Exhaustion is reported by `hasNext() == false`. A real null element can itself be valid data.

## 🔍 3. Student doubts about memory and implementation

**Both Iterable and Iterator are interfaces. Who creates the object?** Sir opened the ArrayList implementation and pointed to a private inner class. OpenJDK ArrayList uses an inner class called `Itr` for ordinary iteration. Other collections can implement traversal differently.

**Does ArrayList convert its array into nodes? Does it copy every product?** This came up twice. The class used a separate-copy explanation. For an ordinary ArrayList, the important correction is that the **iterator object is separate, while the underlying list remains shared**.

```mermaid
flowchart TD
    P["products reference"] --> A["ArrayList"]
    A --> D["Backing array · Laptop, Mouse, Keyboard"]
    X["Iterator A · cursor 1"] --> A
    Y["Iterator B · cursor 0"] --> A
    A --> N["size and modification count"]
    style D fill:#fef3c7,color:#111
    style X fill:#bfdbfe,color:#111
    style Y fill:#bbf7d0,color:#111
```

### Program 3 · Extra experiment proving shared storage

```java
import java.util.*;

class SharedList {
    public static void main(String[] args) {
        List<String> products = new ArrayList<>(List.of("Laptop", "Mouse"));
        Iterator<String> a = products.iterator();
        Iterator<String> b = products.iterator();
        System.out.println(a.next());
        products.set(1, "Headphones");
        System.out.println(a.next());
        System.out.println(b.next());
        System.out.println(b.next());
    }
}
```

**Output**

```text
Laptop
Headphones
Laptop
Headphones
```

- Iterator A passes Laptop while B remains at the beginning.
- `set(1, ...)` replaces an existing slot without changing ArrayList size. Both iterators later see Headphones.
- In Eclipse, stop after `a.next()`. Inspect `cursor`, `lastRet` and `expectedModCount` in A and B. Compare their enclosing list references.
- OpenJDK's ordinary ArrayList iterator uses O(1) extra space. Some other collections, such as CopyOnWriteArrayList, provide snapshot iteration. Always check the implementation's contract.

## 🟠 4. Iterate a Set and decide when to use remove

**Why does the same while loop work?** Set extends Collection, which extends Iterable. The interface supplies traversal even though Set has no `get(index)` operation.

### Program 4 · Unique products

```java
import java.util.*;

class UniqueProducts {
    public static void main(String[] args) {
        Set<String> products = new HashSet<>();
        products.add("Laptop");
        products.add("Mouse");
        products.add("Laptop");
        System.out.println("Size " + products.size());
        Iterator<String> itr = products.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
```

**Output**

```text
Size 2
Laptop
Mouse
```

The repeated Laptop contributes no new member. **Forward** means the iterator continues through its encounter sequence.

HashSet gives no insertion-order guarantee.

LinkedHashSet preserves insertion order and TreeSet uses sorted order. A cursor drawn at zero in a teaching diagram does not give a Set public indices.

**Student — Why have three ways to iterate?** Use an index when you need position, enhanced for when you only need the item, and an explicit iterator for control over traversal and supported removal.

Repeated indexed access across a LinkedList can take O(n²). A full iterator walk takes O(n).

### Program 5 · Extra lab on safe removal and fail-fast behaviour

```java
import java.util.*;

class RemoveDemo {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>(List.of("A", "B", "C", "D"));
        Iterator<String> itr = items.iterator();
        while (itr.hasNext()) {
            String item = itr.next();
            if (item.equals("B") || item.equals("C")) itr.remove();
        }
        System.out.println(items);

        Iterator<String> stale = items.iterator();
        System.out.println(stale.next());
        items.add("E");
        try {
            stale.next();
        } catch (ConcurrentModificationException ex) {
            System.out.println(ex.getClass().getSimpleName());
        }
    }
}
```

**Output**

```text
[A, D]
A
ConcurrentModificationException
```

| Last returned | Action | Remaining list |
|---|---|---|
| A | Keep | A, B, C, D |
| B | Iterator removes B | A, C, D |
| C | Iterator removes C | A, D |
| D | Keep | A, D |

The iterator adjusts its position after removal, so adjacent matches are handled.

In the second half, `items.add` changes the structure outside the active iterator.

The next call detects the mismatch in this run.

- **IllegalStateException** can occur when removing before next or twice after one next on an iterator supporting removal.
- **UnsupportedOperationException** occurs when removal is unsupported, for example through the iterator of `List.of(...)`.
- **ConcurrentModificationException** can occur in one thread. Fail-fast detection is best effort. Never use it as a correctness guarantee.

**Class pause.** During a power interruption, Sir asked students to switch off extra fans, joked about everyone doing research and checked that recording was continuing.

He returned to the copy question and asked students to recall the three return types.

| Call | Declared on | Return |
|---|---|---|
| `iterator()` | Iterable<E> | Iterator<E> |
| `hasNext()` | Iterator<E> | boolean |
| `next()` | Iterator<E> | E |

The while condition needs a boolean result. A boxed Boolean is unboxed, which fails if it is null.

## 🎯 5. The interview exercise · Iterate a Map

Sir asked students to look back at the opening diagram.

Map belongs to the Collections Framework and has its own hierarchy.

The Map interface supplies no `iterator()` method.

It exposes several views because callers might need keys, values or whole mappings.

### Compiler exercise · Why the first attempt fails

```text
class Lab1 {
    public static void main(String[] args) {
        java.util.Map<String, String> map = new java.util.HashMap<>();
        map.iterator();
    }
}
```

The compiler reports **cannot find symbol** for `iterator()`. The ZIP includes this intentionally broken example and the compiler diagnostic separately under `compiler-lab`.

**Map.Entry<K,V>** is the nested interface representing one key-value mapping. **entrySet()** returns a Set view of the map's entries. “Convert the map into a set” is a convenient classroom phrase. The view stays connected to the map.

### Program 6 · Write this from memory

```java
import java.util.*;

class StateEntries {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("KA", "Bangalore");
        map.put("TN", "Chennai");
        map.put("RJ", "Jaipur");

        Set<Map.Entry<String, String>> entries = map.entrySet();
        Iterator<Map.Entry<String, String>> itr = entries.iterator();
        while (itr.hasNext()) {
            Map.Entry<String, String> entry = itr.next();
            String state = entry.getKey();
            String capital = entry.getValue();
            System.out.println(state + " -> " + capital);
        }
    }
}
```

**Output**

```text
KA -> Bangalore
RJ -> Jaipur
TN -> Chennai
```

```mermaid
flowchart TD
    M["Map · KA, TN, RJ"] -->|"entrySet()"| S["Set view of mappings"]
    S -->|"iterator()"| I["Iterator over entries"]
    I --> Q{"hasNext()?"}
    Q -->|Yes| E["next() gives one Entry"]
    E --> K["getKey() gives state"]
    E --> V["getValue() gives capital"]
    K --> P["Print the pair"]
    V --> P
    P --> Q
    Q -->|No| D[Finish]
    style E fill:#fde68a,color:#111
    style D fill:#bbf7d0,color:#111
```

1. Each put above adds a distinct mapping. The map already contains the data before traversal starts.
2. `entries` holds a set whose **element type** is `Map.Entry<String,String>`.
3. The iterator's type parameter must match that element type. A string iterator would describe only one string per step.
4. Call next **once per pair**. When the current entry is TN, getKey returns TN and getValue returns Chennai.
5. Calling next separately for key and value can combine two different states and may exhaust the iterator early.

**Student — Is an entry created just to iterate?** In OpenJDK HashMap a new mapping is stored in a node that implements Map.Entry.

The iterator can return that existing node.

Updating an existing key can change its value without adding a node.

**Student — Will it always start with KA, then TN, then RJ?** HashMap does not promise that sequence.

Choose LinkedHashMap for insertion order.

Even for hundreds or thousands of mappings, choose the view according to the data you need.

If you already know a single key, call get directly.

### Program 7 · Extra experiment with backed views

```java
import java.util.*;

class MapViews {
    public static void main(String[] args) {
        Map<String, String> states = new LinkedHashMap<>();
        states.put("KA", "Bangalore");
        Set<Map.Entry<String, String>> view = states.entrySet();
        states.put("RJ", "Jaipur");
        System.out.println(view);
        for (Map.Entry<String, String> e : view) {
            if (e.getKey().equals("KA")) e.setValue("Bengaluru");
        }
        System.out.println(states);
        states.keySet().remove("RJ");
        System.out.println(view);
        states.forEach((key, value) -> System.out.println(key + "=" + value));
    }
}
```

**Output**

```text
[KA=Bangalore, RJ=Jaipur]
{KA=Bengaluru, RJ=Jaipur}
[KA=Bengaluru]
KA=Bengaluru
```

The view was obtained before RJ was added. It still shows RJ. Updating the entry changes the map. Removing a key through the key view removes its entire mapping. The removal occurs **after** the enhanced loop finishes.

| What you need | Choose | Result |
|---|---|---|
| Only keys | `keySet()` | Set<K> |
| Only values, including repeated values | `values()` | Collection<V> |
| Both parts together | `entrySet()` | Set<Map.Entry<K,V>> |
| Perform an action on each pair | `map.forEach((k,v) -> ...)` | void |

**Interview nuance.** Map has a forEach method even though it does not extend Iterable. An enhanced for loop over the map itself still fails. Use a view such as `map.entrySet()`.

## ↔️ 6. ListIterator · Moving in both directions

Saurabh had pointed out the limitation of a forward-only iterator. Sir returned to that question after finishing maps.

**ListIterator<E>** extends Iterator and supports bidirectional traversal over a List. It also exposes cursor indices and optional operations to add, replace or remove items.

### Program 8 · Practice assigned in class

```java
import java.util.*;

class BothWays {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>(List.of("A", "B", "C"));
        ListIterator<String> it = items.listIterator();
        while (it.hasNext()) {
            System.out.println("Forward " + it.next());
        }
        while (it.hasPrevious()) {
            System.out.println("Backward " + it.previous());
        }
        System.out.println("Next index " + it.nextIndex());
        System.out.println(it.next());
        System.out.println(it.previous());
    }
}
```

**Output**

```text
Forward A
Forward B
Forward C
Backward C
Backward B
Backward A
Next index 0
A
A
```

| Cursor location | previousIndex | nextIndex | Available move |
|---|---|---|---|
| Before A | -1 | 0 | next returns A |
| Between A and B | 0 | 1 | previous returns A, next returns B |
| Between B and C | 1 | 2 | previous returns B, next returns C |
| After C | 2 | 3 | previous returns C |

There are **n + 1 cursor positions** for n items.

Moving forward over A and immediately moving backward crosses the same A twice.

For reverse-only traversal, start with `items.listIterator(items.size())`.

| Feature | Iterator | ListIterator |
|---|---|---|
| Source | Lists, sets and other iterable sources | Lists |
| Direction | Forward | Forward and backward |
| Position methods | None | nextIndex and previousIndex |
| Optional edits | remove | remove, set and add |

**Why no standard SetIterator?** Set has no general positional indexing contract.

Some sets still have defined order.

For example, a TreeSet offers `descendingIterator()`.

That gives a reverse traversal without the positional editing features of ListIterator.

## 🧩 7. Spliterator and parallel work

Sir imagined one lakh elements and two workers.

He compared splitting the work to an Akshay Kumar film joke about dividing shares.

The practical point was that five elements cannot become two groups of two and a half.

**Spliterator<T>** is a Java 8 traversal interface that can partition remaining elements for independent processing. Its name combines splitting and iteration. It is a separate interface from Iterator.

### Program 9 · Assigned splitting exercise

```java
import java.util.*;

class SplitWork {
    public static void main(String[] args) {
        List<Integer> data = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        Spliterator<Integer> remaining = data.spliterator();
        Spliterator<Integer> part = remaining.trySplit();
        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        if (part != null) part.forEachRemaining(left::add);
        remaining.forEachRemaining(right::add);
        System.out.println(left);
        System.out.println(right);
        left.addAll(right);
        System.out.println("Complete in order " + left.equals(data));
    }
}
```

**Output**

```text
[1, 2]
[3, 4, 5]
Complete in order true
```

1. The initial spliterator covers all five integers.
2. `trySplit()` returns another spliterator covering a portion, or null when it cannot split. The original retains the remainder.
3. For this ordered ArrayList, the returned part covers a prefix. The remaining part covers the rest. The halves need not be equal.
4. `forEachRemaining` consumes each partition. `left::add` supplies the action to perform for each item.
5. Combining the two groups checks that the original sequence was covered. This demo runs sequentially. Splitting by itself starts no threads.

**Extra interview detail.** `tryAdvance(action)` processes one element and reports whether it succeeded. `estimateSize()` estimates how much work remains.

Parallel streams can use partitioning, but small tasks may cost more to split and coordinate than they save.

## 📝 8. Test instructions and the last student question

Sir asked everyone to try basic ListIterator and Spliterator examples before diving into implementation details. He wanted students to remember what problem each interface solves.

He announced a short break and a test link on WhatsApp. Online participants were asked to add “(online)” after their full names. Classroom participants were to use their names alone. He asked students to attempt the test without AI so the result would reveal what to practise. A low score does not establish lack of ability, and a perfect score does not establish mastery.

**Final doubt — I have 20 items. How do I read only the 11th and 12th?** Sir recommended direct list access. Clarify whether the interviewer means human positions or Java indices.

### Program 10 · Position versus index

```java
import java.util.*;

class Positions {
    public static void main(String[] args) {
        List<Integer> items = new ArrayList<>();
        for (int n = 1; n <= 20; n++) items.add(n);
        System.out.println(items.get(10) + " " + items.get(11));
        System.out.println(items.get(11) + " " + items.get(12));
        System.out.println(items.subList(10, 12));
    }
}
```

**Output**

```text
11 12
12 13
[11, 12]
```

- The 11th and 12th positions use indices 10 and 11.
- Literal indices 11 and 12 select the 12th and 13th items.
- `subList(10,12)` includes index 10 and excludes 12. It is a backed view. Use `new ArrayList<>(items.subList(10,12))` for a separate list.
- Check that the list has at least 12 items before reading the 12th. ArrayList indexed access costs O(1). LinkedList may need to traverse nodes internally.

## ✅ 9. Quick interview revision

| Prompt | Short answer |
|---|---|
| Iterable versus Iterator? | The source provides a traversal object. The traversal object tracks progress. |
| Does hasNext advance? | No. It checks whether next can return an element. |
| Can I restart an exhausted iterator? | Request a fresh iterator from the collection. |
| Why does map.iterator fail? | Map has no such method. Obtain an iterator from a collection view. |
| How to remove matching items while walking? | Call the supported iterator remove operation after next, or use removeIf for a simple predicate. |
| Which interface moves backwards? | ListIterator, using hasPrevious and previous. |
| Which interface can partition work? | Spliterator, using trySplit. |
| What should I practise on paper? | Write Program 6 without autocomplete, then explain every generic type. |

**Running the ZIP** — Extract the archive and open a terminal in its root.

With JDK 21, run `java src/StateEntries.java`.

Change the filename for other exercises.

The `expected` folder contains console outputs.

The separate `compiler-lab` folder shows the expected compilation failure.

**Reference links** · [Iterator](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Iterator.html) · [OpenJDK ArrayList source](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/ArrayList.java) · [Map views](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Map.html) · [ListIterator](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ListIterator.html) · [Spliterator](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Spliterator.html)

---

[← Previous](61-HashMap-LinkedHashMap-and-TreeMap-Day-62.md) · [Class index](README.md) · [Next →](63-Iteration-and-Exceptions-Day-64.md)
