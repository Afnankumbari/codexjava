<a id="lesson-56"></a>

## 56 - HashSet and Treeification - Day 57

[← Previous](55-Collections-Framework-HashSet-2-Day-56.md) · [Class index](README.md) · [Next →](57-Set-Implementations-and-Ordering-Day-58.md)

**📖 What is treeification?**

Treeification changes a long chain of entries in one hash bucket into a balanced tree.

In common JDK implementations, this depends on both the bucket size and the table capacity. A small table may grow first.

**💡 Example** — If many keys reach the same bucket, Java may organize just that bucket as a tree. The whole set does not become sorted.

# ☕ HashSet and Treeify day 57


**Interview puzzle** — Two customers have identical names and emails. You insert both into a HashSet. Is the size one or two?

Ask how the class defines equality.

Two separate objects that inherit `Object.equals` compare by identity.

Both can be stored.

If the class correctly implements content-based equality and consistent hashing, the second insertion returns false.

> 📌 These notes follow the available auto-captions through the final untreeification question. The player buffered. Previews showed the Eclipse debugger and a bucket drawing, but the code was too small to verify line by line. Classroom examples are runnable reconstructions with illustrative data. Screen-only details may be missing. Extra experiments and implementation corrections are identified below. Outputs come from OpenJDK 21.

**Practice setup** — Extract the ZIP.

Run `java src/CustomerDemo.java` with JDK 21 or open `src` in Eclipse.

Each example is independent.

Compare with `expected`.

Programs 1, 9 and 10 inspect private fields using the VM option shown below.

The intentional compiler error lives separately in `compiler-lab`.

## 🟦 1. Opening doubt • How can a capacity of 20 give a threshold of 24?

A student had calculated 75% of the constructor argument and found a different number in the debugger.

Sir asked for a screen share.

The class checked 16 first, then 100, then 20.

The calculation worked once they inspected the **allocated table length**.

| Term | Interview-ready definition |
|---|---|
| Requested initial capacity | The starting capacity hint supplied to the constructor |
| Actual capacity | Number of slots in the backing HashMap table once allocated |
| Load factor | Ratio used to set the ordinary growth threshold, default 0.75 |
| Threshold | Size limit used for the usual resize check after adding a new key |
| Size | Number of distinct elements, including those sharing a slot |

### Program 1 · Verify the screen-share results

Run `java --add-opens=java.base/java.util=ALL-UNNAMED src/CapacityLab.java`.

In Eclipse, put `--add-opens=java.base/java.util=ALL-UNNAMED` under Run Configurations → Arguments → VM arguments for the inspection labs only.

```java
import java.util.*;
import java.lang.reflect.Field;
class CapacityLab {
    static Object read(Object target, String name) throws Exception {
        Field f = target.getClass().getDeclaredField(name);
        f.setAccessible(true);
        return f.get(target);
    }
    public static void main(String[] args) throws Exception {
        for (int request : new int[]{16, 100, 20, 50}) {
            HashSet<Integer> set = new HashSet<>(request);
            set.add(1);
            Object map = read(set, "map");
            Object[] table = (Object[]) read(map, "table");
            System.out.println(request + " slots=" + table.length
                               + " threshold=" + read(map, "threshold"));
        }
    }
}
```

**Output**

```text
16 slots=16 threshold=12
100 slots=128 threshold=96
20 slots=32 threshold=24
50 slots=64 threshold=48
```

1. Each iteration starts with a fresh set. The first insertion triggers table allocation. Before allocation the internal threshold field can temporarily represent a planned capacity.
2. `read` finds a named field, allows inspection and reads its value. Following `set → map → table` reveals the real array.
3. The requested 20 rounds up to 32. Multiply 32 by 0.75 to get **24**. The twenty-fifth distinct insertion normally triggers growth.
4. Requesting 100 gives 128 slots and a threshold of 96. The extra 50 test clears up the early caption ambiguity.

**Student follow-up** — What if I want exactly 20 buckets?

OpenJDK uses power-of-two lengths so a bit mask can select the bucket.

The constructor does not guarantee an exact length or limit membership to 20.

To cap a collection at 20 records, implement that business rule separately.

**Sir’s advice** — Leave the default load factor alone until you have measured a reason to change it. A factor of 1.0 gives an ordinary threshold of 32 for 32 slots.

It does not guarantee all slots are occupied.

Several keys can share a slot. A lower factor trades more memory for fewer entries per slot on average.

## 🟩 2. A student’s class accepts duplicate-looking objects

The next question came from a Student class.

Sir asked which methods Java calls when that class provides neither `equals` nor `hashCode`.

In a class extending Object directly, both are inherited from Object.

The default equality test checks identity.

### Program 2 · Why String can hide the problem

```java
import java.util.*;
class StudentDemo {
    static class Student {
        final int roll;
        Student(int roll) { this.roll = roll; }
    }
    public static void main(String[] args) {
        Student a = new Student(101);
        Student b = new Student(101);
        Set<Student> students = new HashSet<>();
        System.out.println(a.equals(b));
        System.out.println(students.add(a));
        System.out.println(students.add(b));
        System.out.println(students.add(a));
        System.out.println(students.size());
        String x = new String("Java"), y = new String("Java");
        System.out.println(x == y);
        System.out.println(x.equals(y));
        System.out.println(new HashSet<>(List.of(x, y)).size());
    }
}
```

**Output**

```text
false
true
true
false
2
false
true
1
```

**Dry run** — a and b have the same roll number but refer to separate objects.

Adding each succeeds.

Adding a itself again fails.

String already compares text and supplies a matching hash, so the two Java strings produce one entry.

**Method lookup** — When a class inherits an implementation, an instance can use it without redeclaring the method.

Calling `c1.equals(c4)` alone cannot define what customer equality should mean.

The class must supply that rule or inherit an appropriate one.

## 🤝 3. The equals and hashCode contract

Sir invited a student to explain the contract aloud. The first direction is compulsory. Reversing it is a common interview trap.

| Given | What can you conclude? |
|---|---|
| `a.equals(b)` is true | Their hash codes must match |
| Hash codes differ | Correctly implemented objects cannot be equal |
| Hash codes match | The keys might be equal or unequal |
| Keys share a bucket | Even their full hashes may differ |

**Logical equality** means two objects represent the same value under the chosen rule. **Reference identity** means both references designate the same object. **Hash collision** means distinct keys produce the same hash. A bucket collision can also happen when two different hashes produce the same masked index.

For non-null references, equals should be reflexive, symmetric, transitive and consistent while the relevant data remains unchanged.

Comparing a non-null object with null must return false. A stable hash is required while the equality-relevant state stays unchanged during a run.

### The employee question that Sir kept asking

Several students answered “duplicates will come”. Sir wanted the location and reason. Assume two distinct employee instances have identical business data.

| Methods supplied | What the set sees | Result |
|---|---|---|
| Neither | Identity equality | Both instances survive |
| Only a stable content hash | Same hash, identity comparison fails | Both can sit in the same bucket |
| Only content equality | Inherited hashes may differ | Equal-looking keys may survive in separate buckets or even the same bucket |
| Both, implemented consistently | Matching hash and equal content | Second add returns false |

**Precision for interviews** — Overriding only hashCode while retaining identity equality can satisfy the formal contract.

It still fails a requirement to deduplicate by employee data.

Overriding equals alone can violate the contract.

Distinct objects are never guaranteed different default hashes.

```mermaid
flowchart TD
    A["New employee"] --> B["Select bucket using spread hash"]
    B --> C{"Candidate exists?"}
    C -->|No| D["Store a new entry"]
    C -->|Yes| E{"Full stored hash matches?"}
    E -->|No| F["Try next candidate"]
    F --> C
    E -->|Yes| G{"Same reference or equal content?"}
    G -->|Yes| H["Keep original and return false"]
    G -->|No| F
    style D fill:#bbf7d0,color:#111
    style H fill:#fde68a,color:#111
```

This is the ordinary chain path. A tree bin changes how Java searches for candidates.

**Classroom aside** — Sir paused for a brief exchange about batteries in a drawer, toys and a bicycle.

He returned to the interview trap.

An interviewer may paste a class and ask only for the printed size.

Read the methods and check whether the code creates new instances before predicting the output.

## 👥 4. The customer exercise • Three customers, then a fourth

Sir chose first name, last name and email. The fourth customer repeats the first customer’s details. The captions identify part of the example as Vedic Namdev. The other sample data is illustrative. A student caught the generic type during the demonstration. A set of customers needs `Set<Customer>`.

### Program 3 · Reproduce the unexpected fourth entry

```java
import java.util.*;
class CustomerDemo {
    static class Customer {
        final String first, last, email;
        Customer(String f, String l, String e) {
            first = f;
            last = l;
            email = e;
        }
    }
    public static void main(String[] args) {
        Customer c1 = new Customer("Vedic", "Namdev", "v@example.com");
        Customer c2 = new Customer("Asha", "Kumar", "a@example.com");
        Customer c3 = new Customer("Ravi", "Sharma", "r@example.com");
        Customer c4 = new Customer("Vedic", "Namdev", "v@example.com");
        Set<Customer> customers = new HashSet<>();
        customers.add(c1);
        customers.add(c2);
        customers.add(c3);
        System.out.println(customers.size());
        System.out.println(c1.equals(c4));
        System.out.println(customers.add(c4));
        System.out.println(customers.size());
    }
}
```

**Output**

```text
3
false
true
4
```

```mermaid
flowchart LR
    A["c1"] --> X["Customer A · Vedic Namdev"]
    B["c4"] --> Y["Customer B · Vedic Namdev"]
    X --> M["v@example.com"]
    Y --> M
    style X fill:#bfdbfe,color:#111
    style Y fill:#dcfce7,color:#111
```

The two constructor calls allocate separate customers.

Sharing a String literal does not merge the enclosing objects.

The first three additions are the easy positive case.

The fourth tests whether the program understands the business definition of a duplicate.

### Program 4 · Override only equals and inspect the hashes

```java
import java.util.*;
class EqualsOnly {
    static final class Customer {
        final String first, last, email;
        Customer(String f, String l, String e) {
            first = f; last = l; email = e;
        }
        @Override public boolean equals(Object obj) {
            if (!(obj instanceof Customer c)) return false;
            return first.equals(c.first) && last.equals(c.last)
                   && email.equals(c.email);
        }
    }
    public static void main(String[] args) {
        Customer c1 = new Customer("Vedic", "Namdev", "v@example.com");
        Customer c4 = new Customer("Vedic", "Namdev", "v@example.com");
        System.out.println(c1.equals(c4));
        for (Customer c : List.of(c1, c4)) {
            int h = c.hashCode();
            System.out.println("hash=" + h + " bucket=" + ((h ^ (h >>> 16)) & 15));
        }
        System.out.println(new HashSet<>(List.of(c1, c4)).size());
    }
}
```

**Output**

```text
true
hash=366712642 bucket=9
hash=1625635731 bucket=6
2
```

**Sample run only** — Inherited hash values and bucket numbers can vary.

Sir reported seeing the repeated customer in slots 12 and 13.

The important observation is that direct equality can be true while the hash-based lookup misses the other key.

Even if the masked index matches, differing stored hashes can prevent an equals call.

**Why compare all three fields?** In this exercise, matching names with different emails represent different customers. A change in case also changes ordinary String equality.

In a real application choose the identity rule from the requirement, such as an immutable customer ID.

## 🛠️ 5. Repair the contract, then reverse the experiment

### Program 5 · Implement both methods

```java
import java.util.*;
class CustomerFixed {
    static final class Customer {
        final String first, last, email;
        Customer(String f, String l, String e) {
            first = Objects.requireNonNull(f);
            last = Objects.requireNonNull(l);
            email = Objects.requireNonNull(e);
        }
        @Override public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Customer c)) return false;
            return first.equals(c.first) && last.equals(c.last)
                   && email.equals(c.email);
        }
        @Override public int hashCode() {
            return first.hashCode() + last.hashCode() + email.hashCode();
        }
    }
    public static void main(String[] args) {
        Customer c1 = new Customer("Vedic", "Namdev", "v@example.com");
        Customer c2 = new Customer("Asha", "Kumar", "a@example.com");
        Customer c3 = new Customer("Ravi", "Sharma", "r@example.com");
        Customer c4 = new Customer("Vedic", "Namdev", "v@example.com");
        System.out.println(c1.equals(c4));
        System.out.println(c1.hashCode() == c4.hashCode());
        Set<Customer> set = new HashSet<>();
        for (Customer c : List.of(c1, c2, c3, c4))
            System.out.println(set.add(c) + " size=" + set.size());
        System.out.println(c1.equals(new Customer("Vedic", "Namdev", "V@example.com")));
    }
}
```

**Output**

```text
true
true
true size=1
true size=2
true size=3
false size=3
false
```

1. The constructor rejects missing values. The final fields keep the equality data stable.
2. `this == obj` handles the same reference immediately. `instanceof` rejects null and incompatible types.
3. The three String comparisons define equality. Changing just the email’s first letter makes the final test false.
4. Sir added the three field hashes. Equal inputs produce the same sum. Swapping first and last names also gives the same sum, a possible collision. An order-sensitive alternative is `Objects.hash(first, last, email)`.
5. The fourth add finds an equal key, returns false and leaves the size at three.

### 🧯 Compiler lab · The capital C mistake

Sir recalled a previous student who thought the override was correct. The method name had the wrong case. Try the following in the separate compiler lab.

```text
class Lab1 {
    @Override public int hashcode() { return 8; }
}
```

Java expects `public int hashCode()` with a capital C.

Without the annotation, `hashcode()` can compile as a new method while the collection continues calling the inherited implementation.

Use `@Override` on `public boolean equals(Object obj)` too.

An `equals(Customer)` overload is a different method.

### Program 6 · Override only hashCode

```java
import java.util.*;
class HashOnly {
    static final class Employee {
        final int id;
        Employee(int id) { this.id = id; }
        @Override public int hashCode() { return Integer.hashCode(id); }
    }
    public static void main(String[] args) {
        Employee a = new Employee(8), b = new Employee(8);
        Set<Employee> set = new HashSet<>(16);
        System.out.println(a.hashCode() == b.hashCode());
        System.out.println(a.equals(b));
        System.out.println(set.add(a));
        System.out.println(set.add(b));
        System.out.println(set.add(a));
        System.out.println(set.size());
    }
}
```

**Output**

```text
true
false
true
true
false
2
```

Both employee hashes are 8, so both land in slot 8.

They are separate references.

Inherited equality rejects the match and the second employee becomes another node.

Adding the original reference again fails.

This is the **within-one-bucket** case Sir wanted students to distinguish from Program 4.

### Program 7 · Student doubts about AND and primitive fields

```java
class AndCheck {
    static boolean checkEmail(String email) {
        System.out.println("email checked");
        return email.equals("a@example.com");
    }
    public static void main(String[] args) {
        boolean sameId = false;
        System.out.println(sameId && checkEmail("a@example.com"));
        System.out.println(sameId & checkEmail("a@example.com"));
        int id = 101;
        System.out.println(Integer.hashCode(id));
    }
}
```

**Output**

```text
false
email checked
false
101
```

- With boolean operands, `&&` skips the right expression when the left is false. Single `&` evaluates both. Here only the second expression prints the extra message.
- Prefer `&&` for a guard such as `email != null && email.equals(other.email)`. Single `&` would still dereference null.
- With integers, `&` is bitwise AND. For an int field, compare using `==`. Include the int directly in a hash calculation or use `Integer.hashCode(id)`.

**Practice advice from class** — Sir joked that the concept has a seven-day expiry unless you practise. He suggested repeating the exercise many times and revisiting it every weekend. Use four runs. Start with neither override, then equals alone, then both, then hashCode alone. Predict the bucket and size before pressing Run.

## 🌳 6. Force a collision so the debugger has something to show

**Collision** describes different keys sharing a hash or bucket. **Treeification** is the conversion of one crowded bucket’s linked entries into a balanced red-black tree in modern OpenJDK.

The surrounding table remains an array. A HashSet uses its backing HashMap to do this work.

### Program 8 · Reconstruct Sir’s constant-hash trick

```java
import java.util.*;
class ForceCollision {
    static class Customer {
        final int id;
        Customer(int id) { this.id = id; }
        @Override public int hashCode() { return 8; }
    }
    public static void main(String[] args) {
        HashSet<Customer> set = new HashSet<>(64);
        for (int id = 1; id <= 9; id++) {
            Customer c = new Customer(id);
            set.add(c);
            if (id >= 7) System.out.println("size=" + set.size()
                                + " slot=" + (c.hashCode() & 63));
        }
        System.out.println(set.contains(new Customer(1)));
    }
}
```

**Output**

```text
size=7 slot=8
size=8 slot=8
size=9 slot=8
false
```

Every new customer gets hash 8.

For this small hash the spread step leaves it unchanged.

All entries select slot 8.

The objects inherit identity equality, so nine separate objects survive. A new customer with ID 1 is a different reference and the final lookup fails.

**Eclipse walkthrough**

1. Break on `set.add(c)` with the condition `id >= 7`. Start Debug As → Java Application.
2. Use F6 to execute each add. In Variables turn off Show Logical Structure if raw fields are hidden.
3. Follow `set → map → table → [8]`. At seven and eight entries inspect `HashMap$Node` and follow `next`.
4. Step over the ninth addition. Look for `HashMap$TreeNode` and inspect `left`, `right`, `parent` and `red`. Tree nodes retain links for iteration.
5. Sir joked that everyone woke up when the debugger turned yellow. The runtime node type is stronger evidence than a highlight colour.

### What changes in memory?

```mermaid
flowchart TD
    T["64-slot table"] --> A["Slot 3 · ordinary chain"]
    A --> X["Key X"]
    X --> Y["Key Y"]
    T --> B["Slot 8 · tree bin"]
    B --> R["Root"]
    R --> L["Left subtree"]
    R --> H["Right subtree"]
    style B fill:#fef3c7,color:#111
    style R fill:#bbf7d0,color:#111
    style A fill:#bfdbfe,color:#111
```

The drawing adds a second bin to show locality. Only the crowded bin changes. The tree shape is illustrative. HashSet does not become a TreeSet and iteration does not become sorted.

### Program 9 · Verify the ninth insertion and the capacity condition

**Extra lab** — Run `java --add-opens=java.base/java.util=ALL-UNNAMED src/TreeLab.java`.

Comparable integer IDs make the removal experiment reproducible.

The program prints the actual table length and bucket class.

```java
import java.util.*;
import java.lang.reflect.Field;
class TreeLab {
    record Key(int id) implements Comparable<Key> {
        @Override public int hashCode() { return 8; }
        public int compareTo(Key other) { return Integer.compare(id, other.id); }
    }
    static Object read(Object obj, String name) throws Exception {
        Field f = obj.getClass().getDeclaredField(name);
        f.setAccessible(true);
        return f.get(obj);
    }
    static void inspect(HashSet<Key> set) throws Exception {
        Object[] t = (Object[]) read(read(set, "map"), "table");
        System.out.println("size=" + set.size() + " capacity=" + t.length
                           + " bin=" + t[8].getClass().getSimpleName());
    }
    public static void main(String[] args) throws Exception {
        for (int start : new int[]{16, 32, 64}) {
            HashSet<Key> set = new HashSet<>(start);
            System.out.println("start " + start);
            for (int i = 1; i <= 11; i++) {
                set.add(new Key(i));
                if (i >= 8) inspect(set);
            }
            if (start == 64) {
                System.out.println("removing largest first");
                for (int i = 11; i >= 2; i--) {
                    set.remove(new Key(i));
                    inspect(set);
                }
            }
        }
    }
}
```

**Output**

```text
start 16
size=8 capacity=16 bin=Node
size=9 capacity=32 bin=Node
size=10 capacity=64 bin=Node
size=11 capacity=64 bin=TreeNode
start 32
size=8 capacity=32 bin=Node
size=9 capacity=64 bin=Node
size=10 capacity=64 bin=TreeNode
size=11 capacity=64 bin=TreeNode
start 64
size=8 capacity=64 bin=Node
size=9 capacity=64 bin=TreeNode
size=10 capacity=64 bin=TreeNode
size=11 capacity=64 bin=TreeNode
removing largest first
size=10 capacity=64 bin=TreeNode
size=9 capacity=64 bin=TreeNode
size=8 capacity=64 bin=TreeNode
size=7 capacity=64 bin=TreeNode
size=6 capacity=64 bin=TreeNode
size=5 capacity=64 bin=TreeNode
size=4 capacity=64 bin=TreeNode
size=3 capacity=64 bin=Node
size=2 capacity=64 bin=Node
size=1 capacity=64 bin=Node
```

| Starting capacity | Ninth distinct key in the same bin | When the tree first appears in this experiment |
|---|---|---|
| 16 | Grow to 32 | Eleventh key after another growth to 64 |
| 32 | Grow to 64 | Tenth key |
| 64 | Convert this bin to a tree | Ninth key |

**Why eight and nine both appear** — OpenJDK’s `TREEIFY_THRESHOLD` is 8. In the ordinary add path, appending to an existing eight-node chain requests conversion. That makes **nine entries**, including the original head. Count entries in one bin, not collisions across the entire table. A duplicate that adds no node does not trigger this sequence.

**Capacity correction** — `MIN_TREEIFY_CAPACITY` is 64. A small table can grow in response to a crowded bin even when the normal load threshold has not been reached. A set initially sized at 32 need not stay at 32 during twenty colliding insertions.

## ⏱️ 7. Why Java 8 introduced tree bins

Sir pictured 10,000 entries overall, with 200 in a single bucket.

Reaching the bucket is quick.

Finding the last key in a chain may need comparing 200 candidates.

This was a hypothetical example of poor distribution.

| Situation | Lookup work for k entries in the bucket |
|---|---|
| Good hash distribution | Expected O(1) under ordinary assumptions |
| Long linked chain | O(k) worst case |
| Balanced tree with effectively ordered keys | O(log k) |
| Equal hashes and no useful ordering | A lookup may still inspect O(k) candidates |

A **red-black tree** is a binary search tree that uses colour rules and rotations to keep its height logarithmic.

When keys can guide the search, Java can discard a subtree at each step.

Logarithmic growth does not promise a fixed 50% speed improvement.

Program 8 deliberately uses equal hashes and no ordering.

Program 9 adds a consistent ordering.

## 🔄 8. Closing question • Why can five entries still look like a tree?

**Untreeification** converts a tree bin back to ordinary linked nodes. Sir asked students to delete elements and investigate why crossing a particular count did not always produce an immediate change.

Two paths matter in OpenJDK 21.

- **Ordinary removal** can examine the remaining tree’s structure, including the root and its children. A change can occur during removal itself. There is no universal rule that the sixth or fifth member triggers it. Compare Program 9’s output with a different deletion order.
- **Resize and split** uses `UNTREEIFY_THRESHOLD = 6`. Each nonempty partition with **six or fewer** nodes is converted to a chain. The comparison includes six. Removing elements does not normally shrink the backing table.

### Program 10 · Added solution for the structural-change exercise

Run `java --add-opens=java.base/java.util=ALL-UNNAMED src/SplitLab.java`. Unlike an identical constant hash, hashes 8 and 72 can separate when the table doubles.

```java
import java.util.*;
import java.lang.reflect.Field;
class SplitLab {
    record Key(int id, int hash) {
        @Override public int hashCode() { return hash; }
    }
    static Object read(Object obj, String name) throws Exception {
        Field f = obj.getClass().getDeclaredField(name);
        f.setAccessible(true);
        return f.get(obj);
    }
    static void inspect(HashSet<Key> set) throws Exception {
        Object[] t = (Object[]) read(read(set, "map"), "table");
        System.out.println("size=" + set.size() + " slots=" + t.length);
        for (int i : new int[]{8, 72})
            if (i < t.length)
                System.out.println(i + " " + t[i].getClass().getSimpleName());
    }
    public static void main(String[] args) throws Exception {
        HashSet<Key> set = new HashSet<>(64);
        for (int i = 0; i < 12; i++)
            set.add(new Key(i, i < 6 ? 8 : 72));
        inspect(set);
        for (int h = 9; h <= 44; h++) set.add(new Key(100 + h, h));
        inspect(set);
        set.add(new Key(145, 45));
        inspect(set);
        System.out.println(set.contains(new Key(11, 72)));
    }
}
```

**Output**

```text
size=12 slots=64
8 TreeNode
size=48 slots=64
8 TreeNode
size=49 slots=128
8 Node
72 Node
true
```

**Dry run**

1. At capacity 64 the mask is 63. Both `8 & 63` and `72 & 63` give 8. Twelve different records occupy one tree bin.
2. Hashes 9 through 44 add 36 keys elsewhere. Size reaches 48, exactly 75% of 64.
3. The forty-ninth key triggers growth to 128. The mask is now 127. The original keys separate into slots 8 and 72.
4. Each side has six entries. Both become ordinary nodes. The final membership check confirms that the record survived the split.

```mermaid
flowchart TD
    A["64 slots · bin 8 · 12 tree entries"] --> B["49th distinct key triggers resize"]
    B --> C["128 slots · mask 127"]
    C --> D["Bin 8 · six linked nodes"]
    C --> E["Bin 72 · six linked nodes"]
    style A fill:#fde68a,color:#111
    style D fill:#bbf7d0,color:#111
    style E fill:#bbf7d0,color:#111
```

**Try one change** — Replace `i < 6` with `i < 7`. Predict the result first. Seven entries stay in bin 8 as a tree and five move to bin 72 as a chain.

## 🎤 9. Last-minute interview revision

**Why override both methods?** Hashing narrows the candidate search and equality decides the logical match. Using inconsistent rules can make an equal object unreachable to a hash-based lookup.

**When does treeification happen?** In OpenJDK 21, appending a ninth distinct entry to one ordinary chain requests treeification.

At 64 slots or more the bin can become a red-black tree.

Below that capacity Java first tries growing the table.

**When does it reverse?** A resizing tree bin can split into two groups. Groups of up to six entries become ordinary nodes. Normal removal uses a separate shape-based check.

**Which numbers matter?**

| Number | Meaning |
|---|---|
| 0.75 | Default load factor |
| 16 | Standard default first table length |
| 8 | Treeification threshold constant |
| 9 | Entry count in the class’s conversion demonstration |
| 64 | Minimum table length for treeification |
| 6 | Inclusive split threshold for untreeification |

**Weekend checklist**

- [ ] Explain why a request of 20 gives a threshold of 24.
- [ ] Predict the size in the four override combinations.
- [ ] Reproduce the lowercase `hashcode` mistake with and without `@Override`.
- [ ] Stop at additions eight and nine in Eclipse and inspect the node class.
- [ ] Reverse the deletion order in TreeLab and compare the conversion point.
- [ ] Change the split from 6/6 to 7/5 and explain which bin keeps its tree.

**Technical references** · [OpenJDK 21 HashMap source](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/HashMap.java) · [Java Object contract](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html) · [JEP 180 · Balanced trees for frequent collisions](https://openjdk.org/jeps/180)

---

[← Previous](55-Collections-Framework-HashSet-2-Day-56.md) · [Class index](README.md) · [Next →](57-Set-Implementations-and-Ordering-Day-58.md)
