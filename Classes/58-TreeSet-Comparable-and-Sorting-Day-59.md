<a id="lesson-58"></a>

## 58 - TreeSet, Comparable and Sorting - Day 59

[← Previous](57-Set-Implementations-and-Ordering-Day-58.md) · [Class index](README.md) · [Next →](59-General-Guidance-Day-60.md)

**📖 How does TreeSet compare objects?**

`Comparable` defines a type's natural order through `compareTo`. A `Comparator` supplies a separate rule through `compare`.

A negative result puts the first item before the second. Zero means the set treats them as the same entry. A positive result puts the first after the second.

**💡 Example** — If two students have the same marks, compare their IDs next. This keeps both students when their IDs differ.

# ☕ TreeSet, Comparable and Sorting day 59


**The question to remember** — Two products have the same name and different types. Will a TreeSet keep both?

**It depends on what makes the comparison return zero.** Compare only the names and the second product is rejected.

Compare the types when names tie and both survive.

Programs 6 and 7 show the difference.

> 📌 These notes follow the available auto-captions from the opening recap through the closing Map discussion. Six previews showed parts of the editor and console, but playback buffered and fine text was often unreadable. Classroom programs are reconstructions. Some spellings, capitalisation and test data are illustrative. Screen-only lines may be missing. Discussions are paraphrased. Extra exercises are labelled. Outputs were captured on OpenJDK 21.

**Run the examples** — Extract the ZIP.

Run `java src/CitySet.java` from its root with JDK 21 or open `src` in Eclipse.

Each program is independent.

Compare your output with `expected`.

Keep the deliberate compiler error in `compiler-lab` separate.

## 🟦 1. Why equals cannot arrange people by height

Sir started with three people measuring seven, six and five feet.

Suppose you ask whether the first two heights are equal.

The answer is false.

Swap the people and you still get false.

To line them up, you need to know **which person is shorter**.

The same problem appears with ABC and ABD. The two strings are unequal, but that fact alone cannot tell you which comes first.

| Method | Question answered | Return type |
|---|---|---|
| `a.equals(b)` | Do these objects represent the same value under their equality rule? | boolean |
| `a.compareTo(b)` | Where does a belong relative to b in its natural order? | int |
| `rule.compare(a, b)` | Where does a belong relative to b under this supplied rule? | int |

### Program 1 · Recreate the height and letter exercise

```java
import java.util.*;
class HeightOrder {
    public static void main(String[] args) {
        Integer tall = 7, shortPerson = 5;
        System.out.println(tall.equals(shortPerson));
        System.out.println(shortPerson.equals(tall));
        System.out.println(tall.compareTo(shortPerson));
        System.out.println(shortPerson.compareTo(tall));
        System.out.println(new TreeSet<>(List.of(7, 6, 5)));
        System.out.println("ABC".equals("ABD"));
        System.out.println("ABC".compareTo("ABD"));
        System.out.println(new TreeSet<>(List.of("B","X","G","C","P","Z","A","K","S")));
    }
}
```

**Output**

```text
false
false
1
-1
[5, 6, 7]
false
-1
[A, B, C, G, K, P, S, X, Z]
```

Both equality checks fail.

The comparison signs change when the operands swap.

In ABC and ABD the first two characters match, then C comes before D.

The final line reproduces the classroom sorting exercise.

**Interview definition** — A class implements `Comparable<T>` to define its natural order. Its `compareTo` method returns a negative number, zero or a positive number for less than, equal in order or greater than.

**Only the sign matters.** A positive result may be 11. Testing only for `result == 1` would miss it.

## 🟩 2. How does each collection identify a duplicate?

Sir switched between TreeSet, TreeMap and HashSet and asked students to identify the method each uses. Keep the key and value roles separate.

| Collection | How a match is found | What happens on a match? |
|---|---|---|
| HashSet | Hash narrows the candidates, then identity or equality confirms a match | `add` returns false |
| TreeSet | The ordering comparison returns zero | `add` returns false and keeps the existing member |
| TreeMap | The key comparison returns zero | `put` replaces the associated value |

**TreeSet** is a NavigableSet backed by a TreeMap.

It keeps its elements in natural order or in the order of a supplied Comparator.

It uses the order to decide both where an element belongs and whether a matching member exists.

**Hashing recap** — Equal objects must have equal hash codes.

Matching hashes alone do not prove equality.

For a hash-based collection with business equality, implement equals and hashCode consistently.

For a sorted set, also make comparison zero agree with equality if the set is to obey the general Set contract.

### Eclipse screen-share exercise

Sir asked a student to open String and locate the comparison method without scrolling through the entire class.

1. Place the cursor on `String` in Eclipse and press **F3** to open its declaration. The JDK source attachment is needed to inspect the source text.
2. Press **Ctrl + O** for Quick Outline and type `compareTo`. Select the overload accepting String.
3. Return to the class declaration. Look for `Comparable<String>` among the interfaces. The package declaration at the top is a different line.
4. Inspect `equals(Object)` too. These implementations explain why String examples work without any changes to your own class.

Sir compared Comparable with Cloneable and Serializable as ways to express a capability. **Clarification** — Comparable declares a method.

Cloneable and Serializable are marker interfaces.

An external Comparator can also order objects whose class has no natural order.

## 🏙️ 3. The city example • Why Mysore appears once

### Program 2 · Insert cities and check the result of every add

```java
import java.util.*;
class CitySet {
    public static void main(String[] args) {
        Set<String> cities = new TreeSet<>();
        for (String city : List.of("Bangalore", "Mumbai", "Mysore",
                                   "Delhi", "Dehradun", "Mysore")) {
            boolean added = cities.add(city);
            System.out.println(city + " " + added + " size=" + cities.size());
        }
        System.out.println(cities);
        System.out.println("Mumbai".compareTo("Bangalore"));
        System.out.println("Bangalore".compareTo("Mumbai"));
        System.out.println("Mysore".compareTo("Mysore"));
    }
}
```

**Output**

```text
Bangalore true size=1
Mumbai true size=2
Mysore true size=3
Delhi true size=4
Dehradun true size=5
Mysore false size=5
[Bangalore, Dehradun, Delhi, Mumbai, Mysore]
11
-11
0
```

| Incoming city | Reason for its place |
|---|---|
| Bangalore | First successful insertion |
| Mumbai | M follows B, so Mumbai comes later |
| Mysore | M ties with Mumbai, then y follows u |
| Delhi | D falls between B and M |
| Dehradun | De matches Delhi, then h precedes l |
| Mysore again | Comparison with the stored Mysore returns zero. Size remains five |

**Why 11?** In the two names Mumbai and Bangalore, the first different UTF-16 code units are M and B.

Their numerical difference is 77 − 66 = 11.

Reversing them produces −11.

For basic Latin letters these numbers match ASCII.

String compares lexicographically and is case-sensitive.

**Sir’s warning** — A String-only program can conceal the skill the interviewer is testing. After you explain Mysore, expect the next question to replace String with Employee or Product.

### Program 3 · Extra lab for the TreeMap question

```java
import java.util.*;
class CityMap {
    public static void main(String[] args) {
        TreeMap<String, Integer> visits = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        System.out.println(visits.put("Mysore", 1));
        System.out.println(visits.put("MYSORE", 2));
        System.out.println(visits.size());
        System.out.println(visits.get("mysore"));
        System.out.println("Mysore".equals("MYSORE"));
    }
}
```

**Output**

```text
null
1
1
2
false
```

The first put has no previous value.

The second returns the old value 1 and installs 2.

All three spellings compare as zero under this rule.

Ordinary String equality still distinguishes the spellings.

This is a deliberate illustration of comparison inconsistent with equals.

For ordinary case-insensitive business identifiers, consider normalising keys consistently before storing and retrieving them.

## 🛒 4. The real interview problem • Sort unique products

Sir imagined a catalogue with millions of items.

Each product has a name and type. A shopper may also sort by price from low to high.

The requirement combines **uniqueness** and **ordering**, which led the class to TreeSet.

**Classroom aside** — Sir joked that naming a collection X would make Java much harder to learn.

He used TreeSet to show how a meaningful name hints at both the structure and its purpose.

Apply that lesson to names such as `byPrice` and `byNameThenType`.

### Program 4 · Predict the exception before running

```java
import java.util.*;
class ProductFailure {
    static class Product {
        final String name, type;
        Product(String name, String type) {
            this.name = name;
            this.type = type;
        }
    }
    public static void main(String[] args) {
        Set<Product> products = new TreeSet<>();
        try {
            products.add(new Product("IPhone 18", "Electronic"));
            products.add(new Product("LG 23", "Electronic"));
            System.out.println(products);
        } catch (ClassCastException ex) {
            System.out.println(ex.getClass().getSimpleName());
            System.out.println("size=" + products.size());
        }
    }
}
```

**Output**

```text
ClassCastException
size=0
```

1. The constructor stores a name and type. Neither field tells Java which one should control the order.
2. `Set<Product>` restricts the element type. The generic declaration supplies no comparison rule.
3. OpenJDK’s natural-order TreeMap checks the first key against itself. The first add already fails because Product cannot be cast to Comparable. The second add and normal print are skipped.
4. The catch block is included for practice. Remove it in Eclipse to inspect the original stack trace.

**Sir’s debugging advice** — Read the exception closely.

Identify the class Java tried to use as Comparable.

Then decide whether the class needs a natural order or whether this particular collection should receive its own ordering rule.

**Student discussion** — Why doesn’t Object provide a universal useful comparison?

One Employee class might have twenty attributes and a Product might have two.

Only the domain designer knows whether the intended rule is by ID, name, price or another field.

Object gives ordinary objects identity equality by default.

Natural ordering is optional.

## 🧩 5. Give Product a natural order

Declare `implements Comparable<Product>` and implement `public int compareTo(Product other)`. The current product is `this`. The product already being examined is `other` in the insertion trace.

**Functional interface question** — Comparable has one abstract method and qualifies as a functional interface.

It dates back to Java 1.2.

Java 8 added lambda expressions and the `@FunctionalInterface` annotation.

An interface can qualify without that annotation.

### Compiler exercise · What if we implement the interface but miss its method?

```text
class Lab1 implements Comparable<Lab1> {
    public int compare(Lab1 other) { return 0; }
}
```

The method is named `compare` instead of `compareTo`.

The concrete class has failed to implement its required method.

See the captured compiler diagnostic under `compiler-lab`.

Use `@Override` to catch signature mistakes.

### Program 5 · Trace every comparison as Sir did in Eclipse

The capitals in IPhone, LG and Samsung reproduce the spoken comparison signs. The final product name was unclear, so Mobile is used to show the same route between LG and Samsung.

```java
import java.util.*;
class ProductTrace {
    record Product(String name) implements Comparable<Product> {
        @Override public int compareTo(Product other) {
            int result = name.compareTo(other.name);
            System.out.println(name + " vs " + other.name + " = " + result);
            return result;
        }
        @Override public String toString() { return name; }
    }
    public static void main(String[] args) {
        TreeSet<Product> products = new TreeSet<>();
        for (String name : List.of("IPhone", "IPhone", "IPhone",
                                   "Samsung", "LG", "Mobile")) {
            boolean added = products.add(new Product(name));
            System.out.println("added=" + added + " " + products);
        }
    }
}
```

**Output**

```text
IPhone vs IPhone = 0
added=true [IPhone]
IPhone vs IPhone = 0
added=false [IPhone]
IPhone vs IPhone = 0
added=false [IPhone]
Samsung vs IPhone = 10
added=true [IPhone, Samsung]
LG vs IPhone = 3
LG vs Samsung = -7
added=true [IPhone, LG, Samsung]
Mobile vs LG = 1
Mobile vs Samsung = -6
added=true [IPhone, LG, Mobile, Samsung]
```

**Follow the execution**

- The first IPhone compares with itself as a validity check. A zero on that check is harmless because the tree has no stored key yet.
- The next two IPhone objects meet an existing equal key. Each add returns false.
- Samsung is greater than IPhone. LG is greater than IPhone but smaller than Samsung. The tree rebalances and LG becomes the root in this run.
- Mobile is greater than LG and less than Samsung. Only two comparisons are needed even though three products are present.

```mermaid
flowchart TD
    L["LG"] -->|smaller| I["IPhone"]
    L -->|larger| S["Samsung"]
    S -->|smaller| M["Mobile"]
    style L fill:#bfdbfe,color:#111
    style S fill:#fde68a,color:#111
    style M fill:#bbf7d0,color:#111
```

The highlighted search route begins at LG, continues to Samsung and ends at Mobile. IPhone was skipped.

An in-order traversal presents IPhone, LG, Mobile, Samsung.

This illustrates the tested insertion sequence.

Other insertion sequences can yield different tree shapes.

**Sir’s ten-minute exercise** — Write a Product or Order class, print both operands and the result inside compareTo, and predict which existing elements each insertion will visit.

In Eclipse put a breakpoint on `int result`, inspect `this.name` and `other.name`, then step over with F6.

Do this before reading the output.

## 🟨 6. One field versus two fields • When does a product disappear?

Sir started with the product name alone. Later he changed the type of one IPhone to A Electronic. Before running the next two programs, predict which version keeps both rows.

### Program 6 · Compare only the name

```java
import java.util.*;
class NameOnly {
    record Product(String name, String type) implements Comparable<Product> {
        @Override public int compareTo(Product other) {
            return name.compareTo(other.name);
        }
    }
    public static void main(String[] args) {
        Product a = new Product("IPhone", "Electronic");
        Product b = new Product("IPhone", "A Electronic");
        Set<Product> set = new TreeSet<>();
        System.out.println(a.equals(b));
        System.out.println(a.compareTo(b));
        System.out.println(set.add(a));
        System.out.println(set.add(b));
        System.out.println(set.contains(b));
        System.out.println(set);
    }
}
```

**Output**

```text
false
0
true
false
true
[Product[name=IPhone, type=Electronic]]
```

**Interview trap** — The record’s generated equals compares both fields.

The ordering checks only the name.

The second add returns false, yet `contains(b)` returns true because b compares as zero with a.

Inspect the stored type to see which object survived.

This deliberately inconsistent example illustrates why the equality rule needs attention.

### Program 7 · Compare the type only when names tie

```java
import java.util.*;
class NameThenType {
    record Product(String name, String type) implements Comparable<Product> {
        @Override public int compareTo(Product other) {
            int byName = this.name.compareTo(other.name);
            if (byName != 0) return byName;
            return this.type.compareTo(other.type);
        }
    }
    public static void main(String[] args) {
        TreeSet<Product> set = new TreeSet<>();
        set.add(new Product("IPhone", "Electronic"));
        set.add(new Product("IPhone", "A Electronic"));
        set.add(new Product("LG", "Electronic"));
        System.out.println(set.add(new Product("IPhone", "Electronic")));
        for (Product p : set) System.out.println(p.name() + " / " + p.type());
        System.out.println("size=" + set.size());
    }
}
```

**Output**

```text
false
IPhone / A Electronic
IPhone / Electronic
LG / Electronic
size=3
```

| Incoming object | Existing object | Name comparison | Type comparison | Decision |
|---|---|---|---|---|
| IPhone, A Electronic | IPhone, Electronic | Zero | A comes before E | Keep both, A Electronic first |
| LG, Electronic | IPhone, Electronic | Positive | Skipped | LG comes later |
| IPhone, Electronic | IPhone, Electronic | Zero | Zero | Reject duplicate |

**Line-by-line explanation** — `byName` stores the primary result. A nonzero result settles the order immediately.

If it is zero, the last return statement compares the second field.

With non-null String fields, a final zero now agrees with the record’s equality rule.

```mermaid
flowchart TD
    A["Compare names"] --> B{"Names equal?"}
    B -->|No| C["Return name result"]
    B -->|Yes| D["Compare types"]
    D --> E{"Types equal?"}
    E -->|Yes| F["Return zero · same set member"]
    E -->|No| G["Return type result"]
    style F fill:#fde68a,color:#111
    style G fill:#bbf7d0,color:#111
```

### Program 8 · Extra lab for the class suggestion to add results

A student suggested AND, then addition. Logical AND combines booleans. A comparison must return an integer. Addition produces an integer but can silently destroy the order.

```java
class Cancellation {
    public static void main(String[] args) {
        int byName = "A".compareTo("B");
        int byType = "B".compareTo("A");
        System.out.println(byName);
        System.out.println(byType);
        System.out.println("sum=" + (byName + byType));
        System.out.println("first difference=" + (byName != 0 ? byName : byType));
    }
}
```

**Output**

```text
-1
1
sum=0
first difference=-1
```

Product (A, B) should precede (B, A) because name has priority. Adding −1 and +1 gives zero and falsely signals a duplicate. Return the **first nonzero comparison**. When all fields tie, return zero.

## 💬 7. Student doubts about String, case and numbers

**Does a capital letter matter?** Yes.

Uppercase A has code unit 65 and lowercase a has 97.

Their difference is 32.

The lowercase character itself has value 97.

Changing IPhone to iPhone can move it after LG and Samsung under natural String ordering.

**Why call compareTo inside another compareTo?** A student wondered whether this calls the same method recursively.

Look at the receiver.

In `this.name.compareTo(other.name)` the receiver is a String.

Product chooses the field and String compares its characters.

This mirrors a custom Customer equality method calling `firstName.equals(other.firstName)`.

| Expression | Method that runs |
|---|---|
| `p1.compareTo(p2)` | Product’s comparison logic |
| `p1.name().compareTo(p2.name())` | String’s character comparison |
| `Integer.compare(x, y)` | Static helper for two primitive int values |
| `boxedPrice.compareTo(otherPrice)` | Integer’s natural ordering for a boxed value |

### Program 9 · Extra solution for the price question

Sir used a shopping site’s low-to-high and high-to-low options to show the requirement. The student asked whether Integer works the same way. These are illustrative whole-number prices.

```java
import java.util.*;
class PriceOrder {
    record Item(String name, int price) implements Comparable<Item> {
        @Override public int compareTo(Item other) {
            int byPrice = Integer.compare(price, other.price);
            return byPrice != 0 ? byPrice : name.compareTo(other.name);
        }
    }
    public static void main(String[] args) {
        TreeSet<Item> items = new TreeSet<>();
        items.add(new Item("Samsung", 30000));
        items.add(new Item("LG", 30000));
        items.add(new Item("IPhone", 60000));
        for (Item item : items)
            System.out.println(item.price() + " " + item.name());
        System.out.println("highest=" + items.last().name());
        System.out.println("iPhone".compareTo("LG"));
    }
}
```

**Output**

```text
30000 LG
30000 Samsung
60000 IPhone
highest=IPhone
29
```

- `Integer.compare` compares two primitive prices without subtraction overflow.
- LG and Samsung cost the same. Comparing names on a tie keeps both. Price alone would have discarded one.
- The last member has the highest price under this ordering. The last print separately checks the lowercase i example.

**Backend design tip** — If a catalogue defines uniqueness by product ID but lets users change the sort order, store records by ID and sort a List of those records for display.

An equal price should not silently remove another product.

Keep fields participating in a tree’s ordering stable while the element is stored.

## 🔄 8. Closing demonstration • Reverse the order

A student asked how to get C, B, A instead of A, B, C.

Sir reversed the comparison.

Exchanging the operands changes the direction while preserving equality.

With multiple fields, decide whether to reverse every field or just the primary one.

### Program 10 · Descending iteration and a separate sorting rule

```java
import java.util.*;
class ReverseOrder {
    record Product(String name, int price) {}
    public static void main(String[] args) {
        TreeSet<String> letters = new TreeSet<>(List.of("C", "A", "B"));
        System.out.println(letters);
        System.out.println(letters.descendingSet());
        TreeSet<String> reverse = new TreeSet<>((a, b) -> b.compareTo(a));
        reverse.addAll(letters);
        System.out.println(reverse);
        Comparator<Product> rule = Comparator.comparingInt(Product::price)
                                              .reversed()
                                              .thenComparing(Product::name);
        TreeSet<Product> products = new TreeSet<>(rule);
        products.add(new Product("Samsung", 30));
        products.add(new Product("LG", 30));
        products.add(new Product("IPhone", 60));
        for (Product p : products)
            System.out.println(p.price() + " " + p.name());
    }
}
```

**Output**

```text
[A, B, C]
[C, B, A]
[C, B, A]
60 IPhone
30 LG
30 Samsung
```

1. `descendingSet()` returns a reverse view backed by the original set. It does not copy the elements.
2. `b.compareTo(a)` reverses the operands for a new independently ordered set. Swapping operands also avoids the risk of negating `Integer.MIN_VALUE`.
3. The product example is an **extra preview** of Comparator. Reversing the price rule before adding the name tie-breaker keeps names ascending within equal prices.
4. The Product record here needs no Comparable implementation because the constructor receives a Comparator.

## 🎤 9. Interview answers and Sir’s closing advice

**Why is Comparable separate from Object?** Many types have no single obvious order.

Equality is widely useful, while sorting needs a specific rule.

Sir offered this as a design explanation.

Comparable lets a type opt into a natural order.

Comparator allows callers to supply different orders.

**What is the difference between Comparable and Comparator?**

| Comparable | Comparator |
|---|---|
| `java.lang.Comparable<T>` | `java.util.Comparator<T>` |
| Defines the type’s natural ordering | Represents a chosen ordering |
| `compareTo(T other)` | `compare(T a, T b)` |
| Implemented by the element class | Can be supplied separately |
| `new TreeSet<Product>()` when Product is comparable | `new TreeSet<Product>(rule)` |

**What makes a comparison valid?** Comparing an element with itself gives zero.

Swapping the arguments reverses the sign.

If A comes before B and B before C, A must precede C.

If A and B compare as zero, both must order the same way relative to any third value.

For normal Set behaviour, zero should coincide with equals.

**Can TreeSet accept null?** With natural ordering, null causes NullPointerException. A supplied comparator can explicitly handle null, for example `Comparator.nullsLast(Comparator.naturalOrder())` for a suitable element type.

**How much work does sorting take?** Basic TreeSet add, contains and remove need O(log n) comparisons.

Inserting n elements one by one costs O(n log n) comparisons in the worst case.

Full traversal is O(n).

Comparing long names can need scanning their shared prefix, so a comparison itself can have a cost.

**How should I answer a custom-object question?**

> I first decide which fields define the order and when two records should count as the same member. For natural ordering I implement Comparable and return the first nonzero field comparison. A TreeSet treats zero as an existing member. If users need several sorting options, I supply a Comparator for the requested order. I test equal names, different types and exact duplicates.

**Sir’s closing discussion** — Practise custom objects alongside String.

String already handles content equality, hashing and natural ordering, which can hide the decisions you must make in your own class.

He also cautioned against tying all Java learning to main.

Put the domain rule in the appropriate class. A student asked about the roadmap, and Sir confirmed Map follows Set.

He planned a fuller Comparable versus Comparator discussion later.

### ✅ Weekend practice

- [ ] Write an Order class with order number and amount. Decide whether equal amounts represent duplicates.
- [ ] Trace the first three insertions and explain why the first self-comparison can return zero.
- [ ] Change IPhone to iPhone and predict the new traversal order.
- [ ] Remove the secondary field in Program 7 and identify which record disappears.
- [ ] Sort by descending amount and ascending order number. Test two orders with the same amount.
- [ ] Explain why a TreeMap can update a value when a TreeSet would reject another add.

**Reference reading** · [Java 21 TreeSet](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/TreeSet.html) · [Comparable](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Comparable.html) · [Comparator](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Comparator.html) · [OpenJDK TreeMap implementation](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/TreeMap.java)

---

[← Previous](57-Set-Implementations-and-Ordering-Day-58.md) · [Class index](README.md) · [Next →](59-General-Guidance-Day-60.md)
