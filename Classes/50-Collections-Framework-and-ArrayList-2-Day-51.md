<a id="lesson-50"></a>

## 50 - Collections Framework and ArrayList 2 - Day 51

[← Previous](49-Collections-Framework-and-ArrayList-1-Day-50.md) · [Class index](README.md) · [Next →](51-ArrayList-Time-Complexity-Day-52.md)

**📖 How does ArrayList work?**

`ArrayList` is a list backed by an array that can grow.

**Size** is the current number of elements. **Capacity** is the number of slots in the backing array. When space runs out, Java can copy the elements into a larger array.

**💡 Example** — A list with three elements has size 3. Its last valid index is 2, even if its internal array has extra space.

# ☕ Collections Framework and ArrayList 2 day 51


**Predict before reading.** You add Delhi as the tenth city and Jaipur as the eleventh. How many cities are stored? How many slots exist? Can you call `get(14)`?

**Answer on the tested OpenJDK 21 build** — 11 cities, 15 slots, and `get(14)` throws an exception.

The last valid index is 10.

This distinction between **size** and **capacity** explains most of the class.

> **Sources and scope.** The notes follow YouTube’s auto-captions through the closing questions. I checked previews of the hierarchy, editor and memory diagram. Full playback stalled, so the code and diagrams reconstruct the spoken examples. Exact screen-only lines may be missing. Questions are paraphrased. Outputs are from Java 21. Sections marked extra or clarification add technical detail.

## 1. 🌳 Choosing a collection from the requirement

Sir began by revisiting why the Collections Framework exists. Before choosing a class, decide whether duplicates matter, whether order matters and how you need to get the data.

**Java Collections Framework** is a set of interfaces, implementations and algorithms for storing and processing groups of objects.

The framework arrived in Java 1.2, bringing common operations together under shared contracts.

For example, `Collection` declares `add` and `size`.

Implementations supply the behaviour.

Some collections do not support optional changes such as adding elements.

```mermaid
flowchart TD
    I["Iterable"] --> C["Collection"]
    C --> L["List"]
    C --> S["Set"]
    C --> Q["Queue"]
    L --> A["ArrayList"]
    L --> B["LinkedList"]
    L --> V["Vector"]
    S --> H["HashSet"]
    S --> K["LinkedHashSet"]
    S --> T["TreeSet"]
    M["Map • separate hierarchy"] --> HM["HashMap"]
    style A fill:#dcfce7,color:#14532d
    style C fill:#dbeafe,color:#172554
```

**Clarification.** This is a simplified family tree.

Java 21 includes intermediate interfaces such as SequencedCollection.

LinkedList also implements Deque.

The classroom answer sounded like Iterator. **Collection extends Iterable**.

An Iterable supplies an iterator.

An **Iterator** is the cursor with operations such as `hasNext()` and `next()`.

| Interview term | Meaning |
|---|---|
| Collection | Interface representing a group of elements. |
| Collections | Utility class with static algorithms such as sorting and reversing. |
| List | Ordered sequence with indexed access. Common implementations allow duplicates. |
| Set | Collection that excludes duplicate elements according to its equality or ordering rules. |
| ArrayList | A resizable-array implementation of List with fast indexed access. |

### Sir’s customers and academy example

Two customers named Aman, one from Delhi and one from Bengaluru, have never ordered.

If the report needs one row per customer, deduplicating by name loses a row.

Similarly, ten students named Rahul among 800 learners must count as ten students.

If everyone else has a distinct name, a set of names would give 791 entries.

**Order matters too.** If Gautam is appended first, ordinary list iteration visits him first unless you later rearrange the list. That does not make a list a queue.

### Program 1 · Keep every row or keep unique names?

```java
class NamesDemo {
    public static void main(String[] args) {
        java.util.List<String> names = new java.util.ArrayList<>();
        names.add("Gautam");
        names.add("Aman");
        names.add("Rahul");
        names.add("Aman");
        System.out.println(names);
        System.out.println(names.size());
        java.util.Set<String> unique = new java.util.LinkedHashSet<>(names);
        System.out.println(unique);
        System.out.println(unique.size());
    }
}
```

**Output**

```text
[Gautam, Aman, Rahul, Aman]
4
[Gautam, Aman, Rahul]
3
```

The list keeps both Amans.

LinkedHashSet keeps only the first occurrence in encounter order.

Sir used cities receiving orders as another requirement.

Use a set for distinct cities and a list for one city entry per order.

**Correction.** Sets differ in ordering.

HashSet gives no iteration-order guarantee, LinkedHashSet normally preserves insertion order and TreeSet sorts.

For actual customer identity use an ID, since names can repeat.

## 2. 📦 Why can’t we just resize an array?

An **array** is an indexed object whose length is fixed when it is created.

Sir first used eight slots and then imagined editing the source to 80.

Changing the source changes what a future allocation creates.

An existing 80-slot array still cannot accept an 81st element.

### Program 2 · Replace versus expand

```java
class FixedDemo {
    public static void main(String[] args) {
        int n = args.length == 0 ? 8 : Integer.parseInt(args[0]);
        if (n <= 0) return;
        int[] data = new int[n];
        for (int i = 0; i < n; i++) data[i] = i + 1;
        data[n - 1] = 99;
        System.out.println(java.util.Arrays.toString(data));
        try { data[n] = 100; }
        catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Invalid index " + n);
        }
        int[] larger = java.util.Arrays.copyOf(data, n + 1);
        larger[n] = 100;
        System.out.println(data.length + " -> " + larger.length);
    }
}
```

**Output**

```text
[1, 2, 3, 4, 5, 6, 7, 99]
Invalid index 8
8 -> 9
```

1. `n` may come from the command line. **An array length can be chosen at runtime.** It becomes fixed at allocation.
2. For eight entries the valid indexes are 0 through 7. Writing 99 at index 7 replaces the last value.
3. Index 8 lies outside the original array. The catch block lets the demonstration continue.
4. `copyOf` creates another array. The original still has length 8.

Sir warned that candidates sometimes dismiss arrays because they studied them in first year.

His interview tip was to explain what actually happens during execution.

Fixed length applies to both primitive and reference arrays.

## 3. 🟢 The user decides how many entries to add

### Program 3 · Repeat Sir’s 5, 50 and 3 element trials

```java
class DynamicDemo {
    public static void main(String[] args) {
        for (int total : new int[]{5, 50, 3}) {
            java.util.List<String> list = new java.util.ArrayList<>();
            System.out.println("Before " + list.size());
            for (int index = 0; index < total; index++) {
                list.add("Element " + index);
            }
            System.out.println("Size " + list.size() + ", last " + list.get(total - 1));
        }
    }
}
```

**Output**

```text
Before 0
Size 5, last Element 4
Before 0
Size 50, last Element 49
Before 0
Size 3, last Element 2
```

Each outer iteration creates an empty list. The inner loop starts at zero and stops before total. For 50 additions the final label is Element 49. No manual copy is needed in the caller.

| Feature | Array | ArrayList |
|---|---|---|
| Count | `array.length` gives allocated slots | `list.size()` counts stored elements |
| Read | `array[i]` | `list.get(i)` |
| Replace | `array[i] = value` | `list.set(i, value)` |
| Append | Manage free slots or copy | `list.add(value)` |
| Element type | Primitive or reference | Reference type, e.g. Integer for int values |

**Generics tip.** `ArrayList<String>` stores String references and permits null. `ArrayList<int>` is illegal. `ArrayList<Integer>` accepts an int through autoboxing.

## 4. 🔍 Size, capacity and the eleventh city

**Size** counts logical entries, including null entries deliberately added. **Capacity** is the length of the backing array.

Spare slots do not create valid indexes. **Resizing** allocates a larger array and copies existing references into it.

### Program 4 · Bangalore, Delhi and Jaipur

The intermediate cities fill out the practice data. Sir named Bangalore first, Delhi tenth and Jaipur eleventh.

```java
class CityDemo {
    public static void main(String[] args) {
        var cities = new java.util.ArrayList<String>();
        for (String city : new String[]{"Bangalore", "Pune", "Mumbai", "Kochi",
                "Chennai", "Mysuru", "Goa", "Hyderabad", "Surat", "Delhi", "Jaipur"}) {
            cities.add(city);
            if (cities.size() == 1 || cities.size() >= 10)
                System.out.println(city + " " + cities.size());
        }
        System.out.println(cities.get(10));
        try { System.out.println(cities.get(14)); }
        catch (IndexOutOfBoundsException ex) { System.out.println("Outside size"); }
    }
}
```

**Output**

```text
Bangalore 1
Delhi 10
Jaipur 11
Jaipur
Outside size
```

| Step | Size | Backing slots on tested JDK | Unused |
|---|---:|---:|---:|
| Default construction | 0 | 0 | 0 |
| Bangalore | 1 | 10 | 9 |
| Delhi | 10 | 10 | 0 |
| Jaipur | 11 | 15 | 4 |
| Sixteenth append | 16 | 22 | 6 |

**Correction to the early “double” explanation.** In this implementation the default constructor starts with a shared empty array. A normal first append allocates ten slots. Later ordinary single-element growth typically adds half the old capacity, rounded down. For 15, half rounds down to 7, giving **22**. The Java API allows the growth policy to vary.

### Program 5 · Extra lab measuring actual capacity

Java exposes no public `capacity()` on ArrayList.

This diagnostic reads the private field on OpenJDK 21.

Use the special command below only for this local lab.

Normal program code should use the public API.

```sh
java --add-opens=java.base/java.util=ALL-UNNAMED CapacityLab
```

```java
class CapacityLab {
    public static void main(String[] args) throws Exception {
        var field = java.util.ArrayList.class.getDeclaredField("elementData");
        field.setAccessible(true);
        for (int initial : new int[]{-1, 0, 5, 20, 21, 100, 1000}) {
            java.util.ArrayList<Integer> list = initial == -1
                ? new java.util.ArrayList<>() : new java.util.ArrayList<>(initial);
            int old = ((Object[]) field.get(list)).length;
            System.out.print((initial == -1 ? "default" : initial) + " starts " + old);
            int limit = initial == -1 ? 23 : initial + 1;
            for (int i = 1; i <= limit; i++) {
                list.add(i);
                int cap = ((Object[]) field.get(list)).length;
                if (cap != old) System.out.print(" | size " + i + " -> " + cap);
                old = cap;
            }
            System.out.println();
        }
    }
}
```

**Output**

```text
default starts 0 | size 1 -> 10 | size 11 -> 15 | size 16 -> 22 | size 23 -> 33
0 starts 0 | size 1 -> 1
5 starts 5 | size 6 -> 7
20 starts 20 | size 21 -> 30
21 starts 21 | size 22 -> 31
100 starts 100 | size 101 -> 150
1000 starts 1000 | size 1001 -> 1500
```

The marker −1 selects the no-argument constructor in this test. It is never passed as a capacity. Compare default construction with explicit zero. The loop prints only when the array length changes.

**Student — Is 50% fixed?** No universal guarantee. A 21-slot array normally grows to 31 on the next append. Small arrays need enough room for at least the requested size. Bulk additions can need a bigger jump. [Java 21 ArrayList documentation](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html)

### Program 6 · Capacity planning

```java
class PlanningDemo {
    public static void main(String[] args) {
        var products = new java.util.ArrayList<Integer>(100);
        System.out.println(products.size());
        for (int i = 1; i <= 101; i++) products.add(i);
        System.out.println(products.size());
        products.ensureCapacity(500);
        System.out.println(products.size());
        products.add(null);
        System.out.println(products.size() + " " + products.get(101));
    }
}
```

**Output**

```text
0
101
101
102 null
```

- Initial capacity 100 reserves storage. Size starts at zero. The 101st append can grow the array to 150.
- `ensureCapacity(500)` requests room for at least 500 entries. It leaves the logical size unchanged.
- Adding null creates a real entry at index 101. A spare null slot alone is inaccessible through `get`.

**Student — Does expensive mean time-consuming?** Sir joked that nobody sends you a bill for one resize.

Repeated allocations and copies use memory and CPU.

Across thousands of lists the cost can matter.

**Student — How can I know the count beforehand?** Sir described an Amazon-style product module.

Estimate using likely workloads, perhaps 5,000 products. A list with capacity 1,000 and only 499 entries has 501 unused slots.

Balance copying costs against unused memory.

If you have no reliable estimate, the default constructor is reasonable.

### Eclipse exercise Sir gave for seven minutes

1. Put breakpoints after construction and after additions 1, 10 and 11.
2. In Variables, expand the list. If only logical entries appear, toggle **Show Logical Structure** off and inspect the raw fields.
3. Compare `size` with `elementData.length`. Repeat with initial capacity 100 and ten entries.
4. Inspect `modCount`. It tracks structural changes for iterator checks. It is not a universal count of every write. Replacing a value with `set` normally leaves it unchanged. Sir deferred fail-fast behaviour to a later class.

## 5. 🧠 Memory, zero-based indexing and direct access

Sir drew a RAM example with a browser, Word and YouTube occupying space. He compared a growing array to a group of friends who want to sit together and move to a larger free row.

**Technical clarification.** Use the picture as a model of adjacent equal-width array slots.

ArrayList stores references in an Object array.

The city objects themselves may live elsewhere.

Java does not promise physical RAM addresses or a particular reference width.

Other applications do not occupy slots inside your JVM’s heap.

```mermaid
flowchart TD
    L["ArrayList • size 11"] --> B["New backing array • 15 slots"]
    B --> F["Indexes 0–9 • copied references"]
    B --> J["Index 10 • Jaipur reference"]
    B --> U["Indexes 11–14 • unused"]
    F --> D["Delhi object at index 9 via reference"]
    J --> O["Jaipur object"]
    style B fill:#dbeafe,color:#172554
    style U fill:#fef3c7,color:#78350f
```

On growth the implementation allocates a larger array, copies the old references, switches the backing reference and stores the incoming element.

The old array can be garbage-collected when unreachable.

The cities themselves are not cloned.

### Why does indexing start at zero?

Sir asked everyone to commit to an answer.

One suggestion was that designers had to start somewhere.

Another student connected the answer to address calculation.

Zero directly expresses the offset from the first slot.

**Teaching formula** — slot address = base address + index × slot width. Assume the first slot is at 1000 and each slot takes four bytes.

| Human position | Java index | Calculation | Model address |
|---|---:|---|---:|
| First | 0 | 1000 + 0 × 4 | 1000 |
| Third | 2 | 1000 + 2 × 4 | 1008 |
| Fourth | 3 | 1000 + 3 × 4 | 1012 |
| Fiftieth | 49 | 1000 + 49 × 4 | 1196 |
| Fifty-first | 50 | 1000 + 50 × 4 | 1200 |

**Important correction.** `get(3)` returns the fourth element. `get(50)` returns the fifty-first. A one-based design could subtract one before calculating the offset.

Zero makes the first offset zero directly.

Indexed lookup is **O(1)** because it does not scan earlier entries.

## 6. ↔️ Removal, shifting and printing

### Program 7 · Remove index 5 and insert a replacement

```java
class ShiftDemo {
    public static void main(String[] args) {
        var list = new java.util.ArrayList<Integer>();
        for (int i = 0; i < 10; i++) list.add(i);
        System.out.println(list);
        System.out.println("Removed " + list.remove(5));
        System.out.println(list);
        list.add(5, 99);
        System.out.println(list);
        System.out.println(list.remove(Integer.valueOf(99)));
        System.out.println(list);
    }
}
```

**Output**

```text
[0, 1, 2, 3, 4, 5, 6, 7, 8, 9]
Removed 5
[0, 1, 2, 3, 4, 6, 7, 8, 9]
[0, 1, 2, 3, 4, 99, 6, 7, 8, 9]
true
[0, 1, 2, 3, 4, 6, 7, 8, 9]
```

Index 5 is the sixth position.

Removing it shifts 6, 7, 8 and 9 left by one slot.

The old final reference is cleared and size becomes 9.

The backing array usually retains its capacity.

Inserting 99 at index 5 shifts those four elements right again.

**Extra interview trap.** `remove(5)` uses an index. `remove(Integer.valueOf(99))` removes the first matching value and returns a boolean.

| Operation | Typical cost | Reason |
|---|---|---|
| get or set by index | O(1) | Direct slot access |
| Append | Amortized O(1) | Most additions use a free slot |
| Append requiring growth | O(n) | Existing references are copied |
| Insert or remove near front | O(n) | The suffix shifts |
| Remove last by index | O(1) | No suffix to shift |
| Search by value | O(n) | May inspect every entry |

Sir left the fuller complexity discussion for the next class. This table is extra revision.

### Program 8 · Why are there square brackets?

```java
class PrintDemo {
    public static void main(String[] args) {
        var cities = new java.util.ArrayList<>(java.util.List.of("Delhi", "Jaipur"));
        System.out.println(cities);
        System.out.println(String.join(", ", cities));
        for (String city : cities) System.out.println(city);
    }
}
```

**Output**

```text
[Delhi, Jaipur]
Delhi, Jaipur
Delhi
Jaipur
```

A student asked whether the output could be vertical.

Sir explained that display formatting is customizable.

Printing an ArrayList uses its inherited collection string representation.

Brackets and separators are formatting, not stored elements.

Use `String.join` for a custom line or a loop for one value per line.

Sir also reminded a distracted learner to sit closer next time.

## 7. 🎯 Interview answer and practice

**Explain ArrayList internally.** ArrayList maintains a backing array and a separate logical size.

Indexed access uses the requested slot.

When an append needs more capacity, a larger array receives the existing references.

This gives constant-time indexed reads and amortized constant-time appends.

Middle insertions and removals may shift many references.

**Compiler exercises.** These two files deliberately fail. Replace int with Integer in Lab 1. Replace the length field with `size()` in Lab 2.

```text
class Lab1 { java.util.ArrayList<int> values; }
```

```text
class Lab2 { int count(java.util.ArrayList<String> x) { return x.length; } }
```

**Run the ZIP** using JDK 21. Compile all files in `src` with `javac *.java` and run `java CityDemo` or another class. Use the special command in Program 5 for CapacityLab. Compare against `expected`. Compile files in `compiler-lab` separately.

**Final check.** Start with capacity 20, append 21 values and remove index zero.

On the tested implementation the final size is 20, capacity is 30, the last valid index is 19 and 20 references shifted.

---

[← Previous](49-Collections-Framework-and-ArrayList-1-Day-50.md) · [Class index](README.md) · [Next →](51-ArrayList-Time-Complexity-Day-52.md)
