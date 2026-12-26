<a id="lesson-63"></a>

## 63 - Iteration and Exceptions - Day 64

[← Previous](62-Iteration-Day-63.md) · [Class index](README.md) · [Next →](64-Thread-Safe-Maps-Day-65.md)

**📖 Why can changing a list during iteration fail?**

A **structural change** adds or removes elements. An existing iterator can lose track of its position after such a change.

Many iterators detect this and may throw `ConcurrentModificationException`, even in one thread. Use the iterator's own `remove()` when supported.

**💡 Example** — After `next()` returns an unwanted item, call `it.remove()` once. For a simple filter, you can also use `list.removeIf(...)`.

# ☕ Iteration and Exception day 64


**Why does adding Mumbai inside a loop sometimes throw an exception, sometimes add Mumbai exactly four times, and sometimes keep growing the list?** The answer depends on how the loop decides what to read next.

Programs 4, 6 and 8 let you compare the three outcomes.

> **Source and verification** — These notes follow the available YouTube auto-captions through the final student discussion. Video playback buffered and timeline previews timed out. The programs and diagrams reconstruct the spoken examples with illustrative data. Exact screen-only lines could not be verified. Extra experiments are labelled. The outputs come from OpenJDK 21.

## 🟢 1. Opening discussion and the class test

A student asked for the previous afternoon's recording.

Sir explained that it had been a general Q&A session and had not been recorded.

He asked how the test went, who scored highest and whether everyone remembered the previous lecture.

- **List and Set** extend Collection, which extends Iterable. Call `iterator()` to get an object for forward traversal.
- **Map** has a separate interface hierarchy. Use `map.entrySet().iterator()` to visit key-value pairs. The entry set is a backed view.
- **Today's test question** asks what actually changes when we replace `new ArrayList<>()` with `Arrays.asList(...)`.

## 🏙️ 2. Fixed size and read-only lists

**ArrayList** is a resizable array implementation of List. **Arrays.asList** returns a fixed-size list backed by the supplied array.

You can replace an existing element, but you cannot increase or decrease the number of positions.

### Program 1 · Add Mysore or replace the third city?

```java
import java.util.*;

class FixedCities {
    public static void main(String[] args) {
        String[] cities = {"Delhi", "Bangalore", "Chennai"};
        List<String> fixed = Arrays.asList(cities);
        List<String> growing = new ArrayList<>(fixed);
        growing.add("Mysore");
        System.out.println(growing);
        try {
            fixed.add("Mysore");
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        System.out.println(fixed.set(2, "Mysore"));
        System.out.println(Arrays.toString(cities));
        cities[0] = "Pune";
        System.out.println(fixed);
        System.out.println(growing);
    }
}
```

**Output**

```text
[Delhi, Bangalore, Chennai, Mysore]
UnsupportedOperationException
Chennai
[Delhi, Bangalore, Mysore]
[Pune, Bangalore, Mysore]
[Delhi, Bangalore, Chennai, Mysore]
```

| Step | What changes? | Reason |
|---|---|---|
| Create fixed | Three positions | The array supplies the storage |
| Copy into growing | Another list with three elements | The new ArrayList owns its storage |
| Append to growing | Size becomes four | ArrayList supports growth |
| Append to fixed | Exception, size stays three | No fourth position exists |
| Replace index 2 | Chennai becomes Mysore | The third position already exists |
| Assign Pune through the array | fixed also shows Pune | Both access the same slot |

**Sir's test trap.** Saying “immutable” for Arrays.asList will lead to a difficult follow-up. `set` works and returns the old element. **Size** counts elements. **Capacity** refers to storage available internally. A list created with `new ArrayList<>(3)` starts at size zero and can grow beyond three.

### Collection, Collections and Arrays

| Name | Meaning | Examples |
|---|---|---|
| `Collection<E>` | Interface defining common collection operations | add, remove, size, iterator |
| `Collections` | Utility class with static methods for collections | sort, binarySearch, unmodifiableList |
| `Arrays` | Utility class with static methods for arrays | sort, binarySearch, asList |

Sir encouraged using library operations instead of writing routine sorting and searching code from scratch.

For binary search, first ensure the input is sorted according to the same ordering used for searching.

### Program 2 · Read-only view versus independent snapshot

**Collections.unmodifiableList(source)** returns a view that rejects modification through that reference. Changes made through the source can still appear in the view.

```java
import java.util.*;

class ReadOnlyCities {
    public static void main(String[] args) {
        List<String> source = new ArrayList<>();
        source.add("Delhi");
        source.add("Bangalore");
        List<String> view = Collections.unmodifiableList(source);
        List<String> snapshot = List.copyOf(source);
        try {
            view.set(0, "Mysore");
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        source.add("Mumbai");
        System.out.println("View " + view);
        System.out.println("Snapshot " + snapshot);
    }
}
```

**Output**

```text
UnsupportedOperationException
View [Delhi, Bangalore, Mumbai]
Snapshot [Delhi, Bangalore]
```

```mermaid
flowchart TD
    A["source · writable reference"] --> B["ArrayList · Delhi, Bangalore, Mumbai"]
    V["view · read-only access"] --> B
    S["snapshot · List.copyOf"] --> D["Delhi, Bangalore"]
    style B fill:#bfdbfe,color:#111
    style D fill:#bbf7d0,color:#111
```

The wrapper rejects even replacement at index zero.

Adding through source succeeds.

The extra `List.copyOf` example shows how to preserve the earlier membership. A snapshot is shallow.

Mutable objects inside it can still change.

| List construction | Replace with set | Add or remove | Later changes to original container visible? |
|---|---|---|---|
| `new ArrayList<>(source)` | Yes | Yes | No |
| `Arrays.asList(array)` | Yes | No | Yes, array slot changes |
| `Collections.unmodifiableList(source)` | No | No | Yes |
| `List.copyOf(source)` | No | No | No |
| `List.of("A", "B")` | No | No | No source container to maintain |

### Program 3 · Extra solution for Sir's e-commerce interview scenario

**Question.** A product catalogue belongs to a service. Callers should be able to read its products without changing the catalogue. Should existing callers see new products automatically?

```java
import java.util.*;

class Catalogue {
    record Product(String name, int price) {}
    private final List<Product> products = new ArrayList<>();

    List<Product> liveView() { return Collections.unmodifiableList(products); }
    List<Product> snapshot() { return List.copyOf(products); }

    public static void main(String[] args) {
        Catalogue store = new Catalogue();
        store.products.add(new Product("Mouse", 500));
        List<Product> live = store.liveView();
        List<Product> saved = store.snapshot();
        store.products.add(new Product("Keyboard", 900));
        System.out.println(live.size());
        System.out.println(saved.size());
        try {
            live.clear();
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getClass().getSimpleName());
        }
    }
}
```

**Output**

```text
2
1
UnsupportedOperationException
```

The private field keeps the writable list inside the service.

The live view reflects the second product.

The snapshot stays at one.

The record uses immutable String and primitive int fields, so a caller cannot change the price through a setter.

Making a list reference `final` alone would still allow `products.add(...)`.

**UnsupportedOperationException** is an unchecked exception showing that the requested operation is unsupported by the object. A method can be part of List and still be optional for an implementation.

**Interview coaching.** Sir explained that a long business scenario can reduce to a small API question. Identify what the caller must be prevented from doing. If asked about personal experience, describe the lab honestly. “I reproduced it by calling set on an unmodifiable list” is precise and easy to demonstrate.

## 🔴 3. Delete an element during iteration

Sir built a list, printed its entries using an Iterator and then removed the element at index 2 through the list. A student suggested catching the exception.

Sir explained that handling an exception and fixing the traversal are different jobs.

**Structural modification** is a change that adds or removes elements or otherwise disrupts traversal.

An ArrayList can change structurally even when the allocated backing array keeps the same length.

Replacing a value with ordinary `set` usually leaves the structure intact.

**Fail-fast iterator** — An iterator that tries to detect unexpected structural changes and throws ConcurrentModificationException when it detects one. Detection is best effort.

### Program 4 · Reproduce the exception in a single thread

```java
import java.util.*;

class FailFastCities {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>();
        cities.add("Delhi");
        cities.add("Bangalore");
        cities.add("Chennai");
        cities.add("Pune");
        Iterator<String> itr = cities.iterator();
        try {
            while (itr.hasNext()) {
                String city = itr.next();
                System.out.println("Read " + city);
                if (city.equals("Delhi")) {
                    System.out.println("Removed " + cities.remove(2));
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        System.out.println(cities);
    }
}
```

**Output**

```text
Read Delhi
Removed Chennai
ConcurrentModificationException
[Delhi, Bangalore, Pune]
```

**Read the output carefully.** Chennai really was removed.

The next iterator read discovers the change.

Catching the exception lets the demonstration print the final state.

It does not undo the deletion or repair the stale iterator.

### Debugger walkthrough · modCount and expectedModCount

**modCount** is an internal modification counter used by ArrayList. **expectedModCount** records the modification count the iterator expects.

These names describe OpenJDK internals and are useful in Eclipse.

| Step in Program 4 | Size | modCount | expectedModCount | Outcome |
|---|---:|---:|---:|---|
| Four separate adds | 4 | 4 | — | List ready |
| Create iterator | 4 | 4 | 4 | Counts agree |
| First next | 4 | 4 | 4 | Delhi returned, cursor 1 |
| Direct remove at index 2 | 3 | 5 | 4 | Pune shifts left |
| Next hasNext | 3 | 5 | 4 | Cursor 1 differs from size 3 |
| Next next call | 3 | 5 | 4 | Mismatch detected, exception |

```mermaid
flowchart TD
    A["Create iterator · expected = 4"] --> B["Read Delhi"]
    B --> C{"Who removes an element?"}
    C -->|List directly| D["Actual 5 · expected 4"]
    C -->|Iterator| E["Actual 5 · expected refreshed to 5"]
    D --> F["Next checked read throws ConcurrentModificationException"]
    E --> G["Cursor adjusted · traversal continues"]
    style F fill:#fecaca,color:#111
    style G fill:#bbf7d0,color:#111
```

**Try Sir's Eclipse steps**

1. Put a breakpoint on `Iterator<String> itr = cities.iterator()`. Start Debug As → Java Application.
2. Expand cities in Variables. Check size and the inherited modCount. Step over iterator creation.
3. Expand itr and compare expectedModCount, cursor and lastRet before and after next.
4. Step over `cities.remove(2)`. Observe the changed list and unchanged iterator expectation.
5. Step into the following next call with JDK sources attached. Look for `checkForComodification()`.

**Correction.** The counter is not a size field. A removal reduces size while increasing modCount.

Constructing an ArrayList from another collection can also produce a nonempty list with a different initial count.

The important fact is whether the two counters match.

### Program 5 · Extra check — why an exception might never appear

```java
import java.util.*;

class MissedChange {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>(List.of("A", "B", "C"));
        Iterator<String> it = items.iterator();
        System.out.println(it.next());
        System.out.println(it.next());
        items.remove("B");
        System.out.println("More? " + it.hasNext());
        System.out.println(items);
    }
}
```

**Output**

```text
A
B
More? false
[A, C]
```

The cursor is 2 after B.

Removing B reduces size to 2 and moves C to position 1.

In this OpenJDK implementation, hasNext compares cursor and size.

It returns false before another next call can check the counters. **C was skipped silently.** Never treat the absence of an exception as proof that a loop is correct.

## 🟠 4. The student's for-loop experiment

A student used integers, a condition involving 40 and a traditional indexed loop.

Sir asked them to change the condition and try adding elements.

The class discussed a loop removing one element and adding two, then running out of memory.

### Program 6 · Bounded reproduction of a growing loop

```java
import java.util.*;

class GrowingLoop {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30, 40));
        for (int i = 0; i < numbers.size() && i < 5; i++) {
            numbers.remove(i);
            numbers.add(50);
            numbers.add(60);
            System.out.println("i=" + i + " size=" + numbers.size());
        }
        System.out.println(numbers);
    }
}
```

**Output**

```text
i=0 size=5
i=1 size=6
i=2 size=7
i=3 size=8
i=4 size=9
[20, 40, 60, 60, 60, 50, 60, 50, 60]
```

The five-step limit keeps this experiment safe. Each iteration removes one item and appends two. The index and size both increase by one. The gap between them stays constant, so `i < numbers.size()` alone never becomes false in this example. Continued growth can exhaust the heap and cause **OutOfMemoryError**.

**Student — Why didn't the for loop throw ConcurrentModificationException?** An indexed loop using get and size has no iterator checking expectedModCount.

It can skip shifted items or grow forever. **An enhanced for loop over an Iterable uses an iterator**, so direct structural edits can still cause ConcurrentModificationException.

Arrays use a different enhanced-loop translation.

## ✅ 5. Remove safely through the iterator

**Iterator.remove()** removes the last element returned by that iterator's next call when removal is supported. It takes no index. It may be called once per successful next.

### Program 7 · Delete selected values and keep reading

```java
import java.util.*;

class SafeRemoval {
    public static void main(String[] args) {
        List<Integer> values = new ArrayList<>(List.of(10, 40, 50, 20, 60));
        Iterator<Integer> it = values.iterator();
        while (it.hasNext()) {
            int value = it.next();
            if (value >= 40) it.remove();
        }
        System.out.println(values);
        List<Integer> other = new ArrayList<>(List.of(10, 40, 50, 20, 60));
        other.removeIf(value -> value >= 40);
        System.out.println(other);
    }
}
```

**Output**

```text
[10, 20]
[10, 20]
```

| Returned | Action | List after the decision |
|---|---|---|
| 10 | Keep | [10, 40, 50, 20, 60] |
| 40 | Remove | [10, 50, 20, 60] |
| 50 | Remove | [10, 20, 60] |
| 20 | Keep | [10, 20, 60] |
| 60 | Remove | [10, 20] |

The ArrayList iterator adjusts its cursor after removal and updates its expected count.

This is why the adjacent 50 is still visited.

The second example adds a shorter alternative when a predicate fully describes the task.

**Student — What if I need to remove only the last matching element?** If you mean the final list position and know the list is nonempty, call `list.remove(list.size() - 1)` outside traversal.

If you mean the last occurrence of a value, find it with `lastIndexOf` and check for -1 first.

During traversal, use a condition and understand which item next most recently returned.

**Extra interview traps**

- Calling remove before next, or twice after one next, can throw IllegalStateException on an iterator supporting removal.
- `List<Integer>.remove(2)` selects index 2. Use `values.remove(Integer.valueOf(2))` to remove the first occurrence of the number 2.
- Ordinary Iterator has no add method. ListIterator supports optional add and set operations for suitable lists.
- Repeated ArrayList removals can need O(n²) total shifting. OpenJDK ArrayList's bulk removeIf can compact the survivors in linear time for a constant-time predicate.

## 🟣 6. Fail-safe discussion · Why Mumbai appears four times

Sir used the interview term **fail-safe** for traversal that can continue while the underlying collection changes.

Java documents more precise behaviours. **Snapshot iteration** and **weakly consistent iteration** solve different problems.

**CopyOnWriteArrayList** is a thread-safe List implementation.

Its iterator holds the array that existed when traversal began. A write such as add publishes a new array.

The existing iterator continues reading its earlier array.

### Program 8 · Sir's four-city exercise

```java
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

class MumbaiFourTimes {
    public static void main(String[] args) {
        List<String> cities = new CopyOnWriteArrayList<>(
            List.of("Delhi", "Bangalore", "Chennai", "Pune"));
        Iterator<String> itr = cities.iterator();
        while (itr.hasNext()) {
            System.out.println("Read " + itr.next());
            cities.add("Mumbai");
        }
        System.out.println(cities);
        System.out.println("Mumbai count " + Collections.frequency(cities, "Mumbai"));
    }
}
```

**Output**

```text
Read Delhi
Read Bangalore
Read Chennai
Read Pune
[Delhi, Bangalore, Chennai, Pune, Mumbai, Mumbai, Mumbai, Mumbai]
Mumbai count 4
```

**Student — I wrote add only once. Why did Mumbai appear four times?** Sir first asked how many times the loop body executed. There were four initial elements. Each successful next led to one add. The iterator never saw the four new entries.

| Pass | Snapshot item | Live size after add | Mumbai count |
|---|---|---:|---:|
| 1 | Delhi | 5 | 1 |
| 2 | Bangalore | 6 | 2 |
| 3 | Chennai | 7 | 3 |
| 4 | Pune | 8 | 4 |

```mermaid
flowchart TD
    I["Original iterator"] --> A["Array A · four original references"]
    L["Live list after four writes"] --> E["Array E · eight references"]
    A -->|"First add copies references"| B["Array B · five"]
    B --> C["Array C · six"]
    C --> D["Array D · seven"]
    D --> E
    style A fill:#bfdbfe,color:#111
    style E fill:#bbf7d0,color:#111
```

This is an array history.

The list does not retain every intermediate version.

Old arrays can be reclaimed once no references remain.

The element objects themselves are shared.

Copying an array of references does not deep-copy every city object.

### Student questions from the demonstration

- **Is CopyOnWriteArrayList a class?** Yes. It implements List and lives in `java.util.concurrent`. Java introduced it in version 5. It permits duplicates and preserves list order.
- **Why was there a String cast in Driver.java?** With `Iterator<String>`, next already returns String. An explicit cast is redundant. A raw Iterator returns Object and loses compile-time checks.
- **What happened to modCount?** This iterator uses its snapshot to decide what remains. It does not rely on the ArrayList iterator's count-mismatch mechanism.
- **Can I use iterator.remove here?** No. Write through the CopyOnWriteArrayList itself. Snapshot iterators do not support remove, set or add.
- **When is this practical?** Consider a small listener list read frequently and changed rarely. Each ordinary add copies O(n) references, so frequent writes can be expensive.

### Program 9 · Extra experiment with snapshot removal

```java
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

class SnapshotRemoval {
    public static void main(String[] args) {
        var cities = new CopyOnWriteArrayList<>(List.of("Delhi", "Pune"));
        Iterator<String> old = cities.iterator();
        cities.remove("Pune");
        System.out.println(old.next());
        System.out.println(old.next());
        System.out.println("Live " + cities);
        try {
            old.remove();
        } catch (UnsupportedOperationException e) {
            System.out.println(e.getClass().getSimpleName());
        }
    }
}
```

**Output**

```text
Delhi
Pune
Live [Delhi]
UnsupportedOperationException
```

Pune is still visible to the earlier iterator. The live list has already removed it. This also shows why “the collection supports remove” and “its iterator supports remove” are separate claims.

## 🔵 7. Does this apply to sets and maps too?

Yes. Sir gave ConcurrentHashMap as another example. **Technical clarification** — its iterators are weakly consistent. They can reflect some changes made during traversal and do not promise a frozen copy of all entries.

### Program 10 · Extra ConcurrentHashMap example

```java
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

class LiveOrders {
    public static void main(String[] args) {
        Map<Integer, String> orders = new ConcurrentHashMap<>();
        orders.put(101, "New");
        orders.put(102, "Packed");
        Iterator<Map.Entry<Integer, String>> it = orders.entrySet().iterator();
        Set<Integer> visited = new TreeSet<>();
        while (it.hasNext()) {
            var entry = it.next();
            visited.add(entry.getKey());
            if (entry.getKey() == 101) orders.put(103, "New");
        }
        System.out.println("Visited " + visited);
        System.out.println("Final " + new TreeMap<>(orders));
    }
}
```

**Output**

```text
Visited [101, 102, 103]
Final {101=New, 102=Packed, 103=New}
```

The TreeSet and TreeMap sort the printed reports.

Entry 103 is added once.

Its appearance in the visited set is an observation from this run. A correct program must allow the active traversal to miss that new entry.

| Traversal | What decides the next element? | Effect of an external structural edit |
|---|---|---|
| Indexed loop over ArrayList | Current index and current size | Can shift, skip or keep growing |
| ArrayList, HashSet or HashMap view iterator | Cursor or node traversal with modification checks | Can throw ConcurrentModificationException |
| CopyOnWriteArrayList iterator | Array captured at creation | Earlier membership remains visible |
| ConcurrentHashMap iterator | Weakly consistent traversal | Can reflect changes without throwing ConcurrentModificationException |

**Sir's three versions of the same interview question**

1. **What is fail-fast?** It is an iterator's best-effort detection of unexpected structural changes during traversal.
2. **When have you seen ConcurrentModificationException?** “I removed an item through ArrayList while iterating and the following next call detected the stale counter.”
3. **How would you solve it?** For the current item use supported iterator removal. For filtering use removeIf. For concurrent access choose a collection whose visibility and write costs meet the requirement.

## 🧑‍💻 8. The final test doubt · Private fields in the debugger

A student revisited question five about which members a subclass cannot inherit.

The group discussed static members and private members.

Sir asked to see the actual question, mentioned that he prepared tests quickly and checked whether an answer might have been marked incorrectly.

The student showed **Manager extending Employee**.

Eclipse displayed private fields from both classes when inspecting the Manager object.

Sir asked the student to back up the larger class, remove unrelated fields, explain the expectation before debugging and reproduce the doubt with a smaller **Order and User** example.

### Program 11 · Parent state inside a child object

```java
class Driver {
    public static void main(String[] args) {
        Manager manager = new Manager(101, 7);
        System.out.println(manager.getEmployeeId());
        System.out.println(manager.getManagerId());
        User user = new User("ORD-42");
        System.out.println(user.getOrderNumber());
    }
}
class Employee {
    private final int employeeId;
    Employee(int id) { employeeId = id; }
    public int getEmployeeId() { return employeeId; }
}
class Manager extends Employee {
    private final int managerId;
    Manager(int employeeId, int managerId) {
        super(employeeId);
        this.managerId = managerId;
    }
    public int getManagerId() { return managerId; }
}
class Order {
    private final String orderNumber;
    Order(String number) { orderNumber = number; }
    public String getOrderNumber() { return orderNumber; }
}
class User extends Order {
    User(String number) { super(number); }
}
```

**Output**

```text
101
7
ORD-42
```

```mermaid
flowchart TD
    R["manager reference"] --> M["One Manager instance"]
    M --> E["State declared by Employee · employeeId 101"]
    M --> D["State declared by Manager · managerId 7"]
    G["Employee.getEmployeeId()"] -->|reads| E
    H["Manager.getManagerId()"] -->|reads| D
    style E fill:#fde68a,color:#111
    style D fill:#bbf7d0,color:#111
```

1. `new Manager(101, 7)` creates one object. Its storage includes fields declared by its superclasses.
2. `super(employeeId)` calls the Employee constructor. Employee initializes its own private field.
3. Manager initializes managerId. The inherited public getter executes code declared in Employee, where access to employeeId is legal.
4. User passes an argument to Order's constructor. The constructor initializes orderNumber. The getter reads it for the caller.

**Interview answer.** Private members of a superclass are not inherited by its subclass. A subclass instance still contains storage for superclass instance fields. A debugger can inspect that state.

Ordinary access from a separate top-level subclass follows Java access rules.

### Compiler lab 1 · Try reading the field directly

```text
class Lab1 extends ParentOrder {
    String read() { return orderNumber; }
}
class ParentOrder {
    private String orderNumber = "ORD-42";
}
```

The compiler rejects direct access because orderNumber has private access in ParentOrder.

The ZIP contains the actual diagnostic.

In Eclipse, compare the Variables view at a breakpoint with the class outline opened by Ctrl+O.

The compiler decides whether the expression is legal.

### Compiler lab 2 · Can a private method be overridden?

```text
class Lab2 extends BaseAccount {
    @Override
    public void audit() {}
}
class BaseAccount {
    private void audit() {}
}
```

The compiler rejects the Override annotation.

Removing the annotation would declare a separate method. **Fields are never overridden**.

An accessible static class method may be inherited and a subclass static method with the same signature can hide it.

Overriding applies to eligible instance methods.

**Closing advice.** Sir encouraged students to reduce a confusing case to a few lines, compile it and check the language rules. A debugger display, a majority vote or a confident AI answer is insufficient evidence by itself.

The Order/User pairing was a classroom illustration.

In a real application, a user would usually have orders through an association.

## 📌 9. Last-minute revision

| If the interviewer asks… | Start with… |
|---|---|
| Can Arrays.asList change? | Existing positions can be replaced. The size is fixed. |
| How do you protect a product list? | Decide whether callers should see later changes. Choose a read-only view or snapshot. |
| Why does one thread get a concurrent modification error? | The same thread can edit a collection while its iterator is active. |
| Does catching the exception restore the list? | No. Earlier changes remain. |
| Why four Mumbais? | Four original snapshot elements caused four loop executions. |
| Is ConcurrentHashMap a snapshot? | Its traversal is weakly consistent. |
| Why does Eclipse show a private parent field? | Object state and language-level inheritance answer different questions. |

**Run the examples** — Extract the ZIP.

With JDK 21, open a terminal in its root and run `java src/MumbaiFourTimes.java`.

Replace the filename for another exercise.

The `expected` folder holds captured output.

The two exercises in `compiler-lab` intentionally fail compilation and are kept separate from the runnable programs.

**References for technical clarifications** · [Arrays.asList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html#asList(T...)) · [Collections](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Collections.html) · [OpenJDK ArrayList source](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/ArrayList.java) · [CopyOnWriteArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CopyOnWriteArrayList.html) · [ConcurrentHashMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ConcurrentHashMap.html) · [JLS 8.2, class members](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.2)

---

[← Previous](62-Iteration-Day-63.md) · [Class index](README.md) · [Next →](64-Thread-Safe-Maps-Day-65.md)
