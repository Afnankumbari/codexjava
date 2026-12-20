
# ☕ DAY 56 — JAVA COLLECTION FRAMEWORK

# 🟢 HASHSET — INTERNAL WORKING

> **Main objective of today's class:** Understanding how HashSet internally stores elements, prevents duplicates, handles collisions and provides efficient searching.

---

# 📚 1. Revision of Previous Class

Sir started the class by revising the **Set Interface** and its implementations.

## 🔵 What is Set?

### 📖 Definition

**Set is an interface in the Java Collection Framework that represents a collection of unique elements and does not allow duplicate elements.**

- It belongs to the `java.util` package.
- It extends the `Collection` interface.
- It does not allow duplicate elements.
- It does not provide index-based access.
- The ordering of elements depends on its implementation.
- Null support also depends on its implementation.

### 🎯 Interview Definition

> Set is an interface in the Java Collection Framework that extends the Collection interface and represents a group of unique elements. It prevents duplicate elements and supports different ordering mechanisms depending on its implementation.

---

## 🌳 Hierarchy of Set Interface

```mermaid
flowchart TD
    A["Iterable"] --> B["Collection"]
    B --> C["Set"]
    C --> D["HashSet"]
    D --> E["LinkedHashSet"]
    C --> F["SortedSet"]
    F --> G["NavigableSet"]
    G --> H["TreeSet"]

    style A fill:#9333ea,color:#fff
    style B fill:#2563eb,color:#fff
    style C fill:#16a34a,color:#fff
    style D fill:#ea580c,color:#fff
    style E fill:#0891b2,color:#fff
    style F fill:#db2777,color:#fff
    style G fill:#db2777,color:#fff
    style H fill:#dc2626,color:#fff
```

### Three major implementations discussed by Sir

- 🟢 **HashSet**
- 🔵 **LinkedHashSet**
- 🟠 **TreeSet**

---

## 📊 Difference between HashSet, LinkedHashSet and TreeSet

| Feature | HashSet | LinkedHashSet | TreeSet |
|---|---|---|---|
| Duplicates | ❌ | ❌ | ❌ |
| Insertion order | ❌ | ✅ | ❌ |
| Sorted order | ❌ | ❌ | ✅ |
| Null support | One null | One null | Generally no null with natural ordering |
| Internal structure | HashMap | LinkedHashMap | TreeMap |
| Average insertion | O(1) | O(1) | O(log n) |
| Average searching | O(1) | O(1) | O(log n) |
| Index-based access | ❌ | ❌ | ❌ |

### 💡 Easy way to remember

- **HashSet** → Uniqueness.
- **LinkedHashSet** → Uniqueness + insertion order.
- **TreeSet** → Uniqueness + sorted order.

---

# 🟢 2. What is HashSet?

## 📖 Definition

**HashSet is a concrete implementation of the Set interface that uses a hashing mechanism to store unique elements efficiently.**

Internally, it uses a **HashMap** to store its elements.

### ⭐ Characteristics of HashSet

- Does not allow duplicate elements.
- Allows only one `null` element.
- Does not guarantee insertion order.
- Does not guarantee sorted order.
- Internally uses HashMap.
- Uses `hashCode()` and `equals()` for identifying duplicate elements.
- Provides average O(1) time complexity for basic operations under normal hashing conditions.
- Does not support index-based retrieval.
- Is not synchronized by default.

### 🎯 Interview Answer

> HashSet is a concrete class in the Java Collection Framework that implements the Set interface. It internally uses HashMap to store unique elements using hashing. It allows one null element, does not guarantee insertion order and provides average constant-time performance for insertion, deletion and searching.

---

# 💻 3. Sir's Original Classroom Program

Sir created a HashSet to store city names.

The following is the program body visible in the lecture. I have added imports, the class declaration and the main method to make it independently executable.

```java
import java.util.HashSet;
import java.util.Set;

public class Driver
{
    public static void main(String[] args)
    {
        Set<String> set = new HashSet<String>();

        set.add("BLR");
        set.add("Delhi");
        set.add("Mumbai");
        set.add("Hyderabad");
        set.add("Ahmedabad");
        set.add("Mysore");
        set.add("Ahmedabad");

        System.out.println(set);
    }
}
```

## 🖥️ Actual Output Shown in Class

```text
[Ahmedabad, Delhi, BLR, Mumbai, Hyderabad, Mysore]
```

I also obtained this output when executing the program using Java 21.

---

## 🔍 4. Line-by-Line Explanation

### 🔹 Statement 1

```java
Set<String> set = new HashSet<String>();
```

Let's divide this statement into smaller parts.

| Part | Meaning |
|---|---|
| `Set` | Interface |
| `<String>` | Generic type |
| `set` | Reference variable |
| `new` | Object creation keyword |
| `HashSet` | Implementation class |
| `()` | Constructor invocation |

### 🧠 What happens internally?

- JVM creates a HashSet object.
- The HashSet constructor creates an internal HashMap object.
- The reference to the HashSet object is assigned to `set`.
- The internal HashMap's main bucket array is normally allocated when the first element is inserted in modern OpenJDK.

### 📊 Simplified Memory Representation

```mermaid
flowchart TD
    A["main method<br/>Reference variable: set"]
    B["HashSet Object"]
    C["Internal HashMap Object"]
    D["Bucket Array<br/>Allocated on first insertion"]

    A --> B
    B --> C
    C --> D

    style A fill:#2563eb,color:#fff
    style B fill:#16a34a,color:#fff
    style C fill:#9333ea,color:#fff
    style D fill:#ea580c,color:#fff
```

### 💡 Additional Concept — Upcasting

```java
Set<String> set = new HashSet<>();
```

Here, we are using an interface reference to hold an implementing class object.

This is an example of **upcasting**.

### Why do we write it this way?

- Provides flexibility.
- Reduces dependency on a specific implementation.
- Supports runtime polymorphism.
- Makes implementation changes easier.

For example:

```java
Set<String> set = new LinkedHashSet<>();
```

We can change the implementation without changing the reference type.

---

## 🔹 Statement 2

```java
set.add("BLR");
```

- Adds the `"BLR"` element.
- Internally calculates its hash.
- Identifies the bucket index.
- Checks whether the element already exists.
- Stores the element if it is unique.
- Returns `true` when successfully added.

---

## 🔹 Remaining Statements

```java
set.add("Delhi");
set.add("Mumbai");
set.add("Hyderabad");
set.add("Ahmedabad");
set.add("Mysore");
set.add("Ahmedabad");
```

The same internal process is followed for every element.

However, `"Ahmedabad"` is added twice.

The second insertion is rejected because the same element already exists.

---

# 📊 5. Complete Dry Run of Sir's Program

| Step | Operation | Return value | Size |
|---|---|---|---:|
| 1 | `add("BLR")` | 🟢 true | 1 |
| 2 | `add("Delhi")` | 🟢 true | 2 |
| 3 | `add("Mumbai")` | 🟢 true | 3 |
| 4 | `add("Hyderabad")` | 🟢 true | 4 |
| 5 | `add("Ahmedabad")` | 🟢 true | 5 |
| 6 | `add("Mysore")` | 🟢 true | 6 |
| 7 | `add("Ahmedabad")` | 🔴 false | 6 |

### Important Observations

- Total `add()` calls = **7**
- Successfully inserted elements = **6**
- Duplicate elements rejected = **1**
- Final size = **6**

---

## 🧑‍🏫 Questions Raised by Sir

Sir asked us to observe the output carefully.

### ❓ Question 1 — Why is BLR not appearing first?

We inserted:

```java
set.add("BLR");
```

But the output starts with:

```text
Ahmedabad
```

### Answer

HashSet does not guarantee insertion order.

It uses hashing to determine where elements are stored internally.

Therefore, the iteration order can differ from the insertion order.

---

### ❓ Question 2 — Why is Ahmedabad appearing only once?

Because HashSet maintains uniqueness using its hashing mechanism and equality checks.

---

### ❓ Question 3 — How is HashSet able to check duplicates so quickly?

Because it can calculate the probable storage location of an element directly using hashing.

It generally avoids scanning every element in the collection.

These questions formed the main discussion of today's class.

---

# 🟣 6. What is Hashing?

## 📖 Definition

**Hashing is a technique used to convert a key or an object into a numerical hash value, which helps identify a storage location in a hash-based data structure.**

### Why do we need hashing?

Suppose we have 1,00,000 city names.

We want to check whether `"BLR"` exists.

### 🔴 Without hashing — Linear Search

We might have to check:

- First element.
- Second element.
- Third element.
- Fourth element.
- Continue until the required element is found.

Worst-case time complexity:

**O(n)**

### 🟢 With hashing

- Calculate the hash value of `"BLR"`.
- Identify the bucket index.
- Go directly to that bucket.
- Check the matching elements inside it.

Average-case time complexity:

**O(1)**

---

## 🧠 Real-Life Example — Apartment Building

Imagine an apartment containing 1,000 flats.

A delivery person wants to deliver a parcel to Flat 405.

### Without a flat number

The delivery person might have to search every flat.

### With a flat number

The delivery person directly goes to Flat 405.

Similarly, hashing helps Java identify the probable location of an element.

---

# 🔵 7. What is hashCode()?

## 📖 Definition

**hashCode() is a method defined in the Object class that returns an integer hash value associated with an object.**

Hash-based collections use this value to determine where an object should be stored or searched.

### Method Signature

```java
public native int hashCode();
```

This is the declaration in `Object`. Classes such as String override it with their own implementation.

### Example

```java
public class Driver
{
    public static void main(String[] args)
    {
        String city = "BLR";

        System.out.println(city.hashCode());
    }
}
```

### Output

```text
65864
```

---

## ⭐ Important Points about hashCode()

- It returns an `int`.
- It can return positive values.
- It can return negative values.
- It can return zero.
- Different objects can have the same hash code.
- Equal objects must return the same hash code.
- A hash code is not necessarily an object's memory address.

---

# 🧮 8. How String Hash Code is Calculated

This is an additional explanation to understand Sir's example more clearly.

For a String, Java calculates the hash using a multiplier of **31**.

### Formula

```java
hash = 31 * hash + characterValue;
```

Consider:

```java
String city = "BLR";
```

### Character Values

| Character | Unicode value |
|---|---:|
| B | 66 |
| L | 76 |
| R | 82 |

### Step 1 — Character B

```text
hash = 31 × 0 + 66

hash = 66
```

### Step 2 — Character L

```text
hash = 31 × 66 + 76

hash = 2046 + 76

hash = 2122
```

### Step 3 — Character R

```text
hash = 31 × 2122 + 82

hash = 65782 + 82

hash = 65864
```

### Final Result

```java
"BLR".hashCode();
```

```text
65864
```

🧠 **Remember:** Different classes can implement different hash-code calculation logic.

---

# 🟠 9. What is a Bucket?

## 📖 Definition

**A bucket is an individual position in the internal array of a hash-based data structure that can hold a reference to one or more entries.**

Sir also referred to a bucket as a particular index or storage location.

Suppose we have a capacity of 8.

| Bucket Index | Initially stored data |
|---:|---|
| 0 | Empty |
| 1 | Empty |
| 2 | Empty |
| 3 | Empty |
| 4 | Empty |
| 5 | Empty |
| 6 | Empty |
| 7 | Empty |

### Important Points

- Index starts from zero.
- Last index is capacity minus one.
- An empty bucket contains a null reference.
- An occupied bucket points to a node.
- Multiple elements can share a bucket.

---

# 🟡 10. How Does HashSet Identify the Bucket Index?

## 🧑‍🏫 Formula Explained by Sir

```java
index = hash & (capacity - 1);
```

Here:

| Keyword | Meaning |
|---|---|
| `hash` | Processed hash value |
| `&` | Bitwise AND operator |
| `capacity` | Length of the internal bucket array |
| `index` | Calculated bucket location |

Sir initially used an assumed capacity of 7 to explain the concept and later used 8.

He also assumed different hash values and index numbers for easier understanding.

### ⚠️ Technical clarification

Modern OpenJDK HashMap uses power-of-two table capacities such as:

- 8
- 16
- 32
- 64
- 128

Sir's initial numbers were illustrative. Do not memorize those assumed hash codes as actual Java outputs.

---

## 🔵 What is Bitwise AND Operator?

The bitwise AND operator compares two numbers at the binary level.

It returns `1` only when both corresponding bits are `1`.

### Truth Table

| A | B | A & B |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

### Example

Assume:

```java
int hash = 12;
int capacity = 8;
```

```java
int index = hash & (capacity - 1);
```

### Step 1

```text
index = 12 & (8 - 1)
```

### Step 2

```text
index = 12 & 7
```

### Step 3 — Binary Calculation

| Number | Bit 3 | Bit 2 | Bit 1 | Bit 0 |
|---|---:|---:|---:|---:|
| 12 | 1 | 1 | 0 | 0 |
| 7 | 0 | 1 | 1 | 1 |
| AND | 0 | 1 | 0 | 0 |

```text
0100 = 4
```

### Final Result

```java
index = 4;
```

Therefore, the element will be associated with bucket index 4.

---

# 🧠 11. Actual Internal Hash Calculation in Java

Sir mentioned that modern Java applies an additional formula before identifying the bucket index.

Let's understand that properly.

### Simplified OpenJDK Hash Function

```java
static final int hash(Object key)
{
    int h;

    return (key == null)
        ? 0
        : (h = key.hashCode()) ^ (h >>> 16);
}
```

### Operators Used

| Operator | Meaning |
|---|---|
| `>>>` | Unsigned right shift |
| `^` | Bitwise XOR |
| `&` | Bitwise AND |

### Why is additional processing performed?

- Improves distribution of hash values.
- Allows higher-order bits to affect lower-order bits.
- Can reduce avoidable bucket collisions.

### Actual Example — BLR

```java
int h = "BLR".hashCode();

int hash = h ^ (h >>> 16);

int index = hash & (8 - 1);
```

### Calculation

```text
Original hash = 65864

65864 >>> 16 = 1

65864 ^ 1 = 65865

65865 & 7 = 1
```

### Result

🟢 Actual bucket index = **1**, when the table capacity is 8.

Sir assumed index 4 while explaining the internal mechanism.

Both examples demonstrate the same process using different numbers.

---

# 🟣 12. Why is HashSet Unordered?

## 📖 Interview Definition

**HashSet does not guarantee insertion order because its elements are organized internally according to hashing and bucket distribution.**

Consider Sir's program.

### Insertion Order

| Position | Element |
|---:|---|
| 1 | BLR |
| 2 | Delhi |
| 3 | Mumbai |
| 4 | Hyderabad |
| 5 | Ahmedabad |
| 6 | Mysore |

### Actual Bucket Calculation — Java 21

For the default table capacity of 16:

| Element | Original hashCode | Bucket |
|---|---:|---:|
| BLR | 65864 | 9 |
| Delhi | 65915436 | 1 |
| Mumbai | -1979126203 | 13 |
| Hyderabad | 694818116 | 14 |
| Ahmedabad | 283762089 | 0 |
| Mysore | -1975240357 | 15 |

### 📊 Actual Internal Representation

| Index | Element |
|---:|---|
| 0 | 🟢 Ahmedabad |
| 1 | 🔵 Delhi |
| 2 | Empty |
| 3 | Empty |
| 4 | Empty |
| 5 | Empty |
| 6 | Empty |
| 7 | Empty |
| 8 | Empty |
| 9 | 🟣 BLR |
| 10 | Empty |
| 11 | Empty |
| 12 | Empty |
| 13 | 🟠 Mumbai |
| 14 | 🔴 Hyderabad |
| 15 | 🟡 Mysore |

Now observe the original output:

```text
[Ahmedabad, Delhi, BLR, Mumbai, Hyderabad, Mysore]
```

You can understand exactly why Ahmedabad appeared first in this execution.

The iterator encountered its bucket before the other occupied buckets.

### ⚠️ Important Interview Point

**Unordered does not mean randomly shuffled.**

You may execute the same program multiple times and receive the same output.

However, Java does not guarantee that ordering.

---

# 🔴 13. How Does HashSet Prevent Duplicate Elements?

Sir took the example of Ahmedabad.

```java
set.add("Ahmedabad");

set.add("Ahmedabad");
```

## 🟢 First Insertion

```java
set.add("Ahmedabad");
```

### Internal Steps

1. Calculate the hash code.
2. Process the hash value.
3. Calculate the bucket index.
4. Check whether the bucket is empty.
5. Create a node and store the element.
6. Increase the size.
7. Return `true`.

---

## 🔴 Second Insertion

```java
set.add("Ahmedabad");
```

### Internal Steps

1. Calculate the hash code again.
2. Obtain the same hash value.
3. Identify the same bucket, assuming capacity is unchanged.
4. Find an existing node.
5. Compare the stored hash.
6. Check reference identity or logical equality.
7. Identify the duplicate element.
8. Reject the second insertion.
9. Return `false`.

### 📊 Duplicate Checking Workflow

```mermaid
flowchart TD
    A["add Ahmedabad"] --> B["Calculate hash"]
    B --> C["Identify bucket"]
    C --> D{"Bucket empty?"}
    D -->|Yes| E["Create new node"]
    D -->|No| F["Check matching hash and equality"]
    F --> G{"Duplicate found?"}
    G -->|Yes| H["Reject insertion"]
    G -->|No| I["Check remaining nodes"]
    I --> J{"Any match?"}
    J -->|Yes| H
    J -->|No| E
    E --> K["Return true"]
    H --> L["Return false"]

    style A fill:#2563eb,color:#fff
    style E fill:#16a34a,color:#fff
    style H fill:#dc2626,color:#fff
    style K fill:#16a34a,color:#fff
    style L fill:#dc2626,color:#fff
    style D fill:#fbbf24,color:#111
    style G fill:#fbbf24,color:#111
```

---

## 💻 Additional Program — Checking Return Values

```java
import java.util.HashSet;
import java.util.Set;

public class Driver
{
    public static void main(String[] args)
    {
        Set<String> set = new HashSet<>();

        System.out.println(set.add("BLR"));
        System.out.println(set.add("Delhi"));
        System.out.println(set.add("BLR"));

        System.out.println(set.size());
    }
}
```

### Output

```text
true
true
false
2
```

### 🧠 Learning

The return type of the `add()` method is **boolean**.

```java
public boolean add(E e)
```

- `true` → Collection changed.
- `false` → Element already exists.

---

# 🔵 14. What is equals() Method?

## 📖 Definition

**equals() is a method defined in the Object class that is used to determine whether two objects are logically equal according to the equality rules of their class.**

### Method Signature

```java
public boolean equals(Object obj)
```

### Example

```java
String s1 = new String("BLR");

String s2 = new String("BLR");

System.out.println(s1.equals(s2));
```

### Output

```text
true
```

Even though two different String objects are created, their contents are equal.

### Difference between `==` and `equals()`

| `==` for objects | `equals()` |
|---|---|
| Compares references | Can compare logical equality |
| Checks whether references point to the same object | Depends on class implementation |
| Operator | Method |
| Cannot be overridden | Can be overridden |

---

# 🟠 15. Relationship Between hashCode() and equals()

This is one of the most important interview concepts from today's class.

| Condition | Result |
|---|---|
| Same hash code + equals true | Duplicate |
| Same hash code + equals false | Hash collision |
| Different hash codes + equals false | Different elements |
| Different hash codes + equals true | Broken hashCode/equals contract |

### ⭐ Golden Rules

#### Rule 1

If two objects are equal according to `equals()`, their hash codes must be equal.

#### Rule 2

If two objects have the same hash code, they may or may not be equal.

#### Rule 3

Two unequal objects can have the same hash code.

#### Rule 4

Whenever you override `equals()`, you should also override `hashCode()` consistently.

### 🧠 Easy Trick

- **hashCode()** → Where should I search?
- **equals()** → Is this the same logical element?

---

# 🟢 16. Why Does HashSet Allow Only One Null?

## 🙋 Student's Question

> Sir, HashSet allows only one null element. Why?

### 🧑‍🏫 Sir's Explanation

The main purpose of HashSet is to maintain uniqueness.

Once a null element is inserted, another null becomes a duplicate.

### Example

```java
Set<String> set = new HashSet<>();

System.out.println(set.add(null));
System.out.println(set.add(null));
System.out.println(set.add(null));

System.out.println(set.size());
```

### Output

```text
true
false
false
1
```

---

## 🙋 Another Student's Doubt

How is the hash code calculated for null?

Consider:

```java
String city = null;

System.out.println(city.hashCode());
```

### Output

```text
NullPointerException
```

Then why doesn't HashSet throw an exception?

### 🧑‍🏫 Sir's Answer

Internally, Java checks whether the element is null before calling the `hashCode()` method.

### Internal Logic

```java
if (key == null)
{
    return 0;
}
```

Therefore, null receives a processed hash value of zero.

```java
index = 0 & (16 - 1);
```

```text
index = 0
```

### Representation

| Bucket | Element |
|---:|---|
| 0 | null |
| 1 | Delhi |
| 2 | Empty |
| 3 | Empty |

⚠️ Other elements can also occupy bucket zero. It is not exclusively reserved for null.

---

# 🔥 17. HashSet Internally Uses HashMap

This is the most important topic of today's lecture.

## 📖 Definition

**HashMap is a class that stores data in the form of key-value pairs using a hashing mechanism.**

### HashSet

```java
Set<String> set = new HashSet<>();
```

Stores individual elements.

### HashMap

```java
Map<Integer, String> map = new HashMap<>();
```

Stores key-value pairs.

---

## ❓ How does HashSet store individual elements inside HashMap?

Sir explained that:

- Every HashSet element becomes a **key** in the internal HashMap.
- A common dummy object is used as the value.
- Since HashMap keys are unique, HashSet uses this property to maintain uniqueness.

### Example

```java
set.add("BLR");
set.add("Delhi");
set.add("Mumbai");
```

### Internal Representation

| HashMap Key | HashMap Value |
|---|---|
| BLR | PRESENT |
| Delhi | PRESENT |
| Mumbai | PRESENT |

### 📊 Diagram

```mermaid
flowchart TD
    A["HashSet"] --> B["Internal HashMap"]
    B --> C["Key: BLR"]
    B --> D["Key: Delhi"]
    B --> E["Key: Mumbai"]
    C --> F["Shared PRESENT Object"]
    D --> F
    E --> F

    style A fill:#16a34a,color:#fff
    style B fill:#2563eb,color:#fff
    style C fill:#9333ea,color:#fff
    style D fill:#9333ea,color:#fff
    style E fill:#9333ea,color:#fff
    style F fill:#ea580c,color:#fff
```

---

## 💻 Simplified Internal Source Code of HashSet

```java
public class HashSet<E>
{
    private transient HashMap<E, Object> map;

    private static final Object PRESENT =
        new Object();

    public HashSet()
    {
        map = new HashMap<>();
    }

    public boolean add(E e)
    {
        return map.put(e, PRESENT) == null;
    }
}
```

This is a simplified extract showing the important mechanism.

---

## 🔍 Understanding Each Statement

### Statement 1

```java
private transient HashMap<E, Object> map;
```

- Declares an internal HashMap reference.
- `E` represents the element type.
- `Object` represents the dummy value type.
- `transient` excludes this field from default Java serialization. HashSet handles serialization separately.

### Statement 2

```java
private static final Object PRESENT =
    new Object();
```

| Keyword | Purpose |
|---|---|
| `private` | Internal use |
| `static` | Shared across instances |
| `final` | Reference cannot be reassigned |
| `Object` | Dummy value type |
| `PRESENT` | Represents element membership |

### Statement 3

```java
public HashSet()
{
    map = new HashMap<>();
}
```

Whenever we create a HashSet using its default constructor, an internal HashMap object is created.

### Statement 4

```java
return map.put(e, PRESENT) == null;
```

This statement determines whether the element was newly inserted.

---

## 🧠 First Insertion

```java
set.add("BLR");
```

Internally:

```java
map.put("BLR", PRESENT);
```

Since the key was absent, `put()` returns null.

```java
return null == null;
```

Result:

```text
true
```

---

## 🧠 Duplicate Insertion

```java
set.add("BLR");
```

Internally:

```java
map.put("BLR", PRESENT);
```

The key already exists.

The `put()` method returns the previous value, which is the shared PRESENT object.

```java
return PRESENT == null;
```

Result:

```text
false
```

### 🎯 Interview Answer

> HashSet internally uses HashMap, where each element is stored as a key and a common dummy object called PRESENT is stored as the value. Since HashMap maintains unique keys, HashSet uses this property to prevent duplicate elements.

---

# 🟣 18. Internal Working of HashSet add() Method

## 🧑‍🏫 Sir's Detailed Explanation

Sir created another example with an assumed capacity of 8.

```java
Set<String> set = new HashSet<>(8);
```

Initially:

| Index | Bucket |
|---:|---|
| 0 | Empty |
| 1 | Empty |
| 2 | Empty |
| 3 | Empty |
| 4 | Empty |
| 5 | Empty |
| 6 | Empty |
| 7 | Empty |

---

## 🟢 Case 1 — Adding BLR

```java
set.add("BLR");
```

### Step 1

Calculate the hash code of BLR.

```java
"BLR".hashCode();
```

### Step 2

Calculate the processed hash value.

### Step 3

Identify the bucket index.

```java
index = hash & (capacity - 1);
```

Sir assumed the result is **4**.

### Step 4

Go to bucket index 4.

### Step 5

Check whether any existing element is present.

### Step 6

Since the bucket is empty, create a node.

### Step 7

Store BLR inside the node.

### Step 8

Make the bucket point to the newly created node.

### Representation

```mermaid
flowchart LR
    A["Bucket 4"] --> B["Node<br/>BLR"]
    B --> C["null"]

    style A fill:#2563eb,color:#fff
    style B fill:#16a34a,color:#fff
    style C fill:#dc2626,color:#fff
```

---

## 🟢 Case 2 — Adding Chennai

```java
set.add("Chennai");
```

The same process is followed.

Sir assumed that Chennai receives index 2.

### Representation

```mermaid
flowchart LR
    A["Bucket 2"] --> B["Chennai"]
    B --> C["null"]
    D["Bucket 4"] --> E["BLR"]
    E --> F["null"]

    style A fill:#2563eb,color:#fff
    style D fill:#2563eb,color:#fff
    style B fill:#16a34a,color:#fff
    style E fill:#16a34a,color:#fff
```

### 🧑‍🏫 Important Point Emphasized by Sir

BLR and Chennai are located in separate buckets.

They are not part of one common linked chain.

- Bucket 2 contains its own node.
- Bucket 4 contains its own node.
- Both nodes have `next = null`.

---

# 🔵 19. What is a Node?

## 📖 Definition

**A node is an internal data structure that stores information about an entry and can maintain a reference to another node.**

### Simplified HashMap Node Structure

```java
static class Node<K, V>
{
    final int hash;

    final K key;

    V value;

    Node<K, V> next;
}
```

### Components

| Field | Purpose |
|---|---|
| `hash` | Stores processed hash value |
| `key` | Stores the HashSet element |
| `value` | Stores the dummy PRESENT object |
| `next` | Points to the next node |

### Example Node

| hash | key | value | next |
|---|---|---|---|
| Processed hash | BLR | PRESENT | null |

### ⚠️ Technical Clarification

Sir explained that a linked list is created even when a single element is present.

For interview accuracy:

- An occupied bucket initially contains a single node.
- Its `next` reference is null.
- This can be considered a single-node linked chain.
- Java does not create a separate `java.util.LinkedList` object for every bucket.
- Empty buckets do not contain nodes.

---

# 🔴 20. What is Hash Collision?

## 📖 Definition

**A hash collision occurs when two different keys produce the same hash value.**

Additionally, two different hash values can map to the same bucket. This is commonly called a **bucket collision**.

### 🧑‍🏫 Sir's Explanation

Sir initially assumed that every different object receives a different hash code.

Later, he introduced an important exception.

> Two different objects can receive the same hash code.

He used Bangalore and Delhi as examples.

```java
set.add("BLR");

set.add("Delhi");
```

Assume:

| Element | Assumed Hash Code | Index |
|---|---:|---:|
| BLR | 100 | 4 |
| Delhi | 100 | 4 |

Both elements reach the same bucket.

Now Java must determine whether the incoming element is a duplicate or a different element.

---

## 🔍 Internal Comparison

```java
"BLR".equals("Delhi");
```

Output:

```text
false
```

Therefore:

- Both elements are logically different.
- Both need to be stored.
- Both can occupy the same bucket.
- A new node is connected to the existing chain.

### 📊 Before Collision

```mermaid
flowchart LR
    A["Bucket 4"] --> B["BLR"]
    B --> C["null"]

    style A fill:#2563eb,color:#fff
    style B fill:#16a34a,color:#fff
```

### 📊 After Collision

```mermaid
flowchart LR
    A["Bucket 4"] --> B["BLR"]
    B --> C["Delhi"]
    C --> D["null"]

    style A fill:#2563eb,color:#fff
    style B fill:#16a34a,color:#fff
    style C fill:#f97316,color:#fff
    style D fill:#dc2626,color:#fff
```

---

## 🧑‍🏫 Sir's Casual Explanation

Sir humorously explained that even powerful things have limitations.

He used this analogy to explain why different objects can receive the same hash code.

### 💡 Actual Technical Reason

Java's `hashCode()` returns an `int`.

An `int` has only **32 bits**.

Therefore, there are:

\[
2^{32} = 4,294,967,296
\]

possible hash-code values.

However, the number of possible objects and String contents is much larger.

Therefore, collisions are mathematically unavoidable.

This is also related to the **Pigeonhole Principle**.

---

# 💻 21. Real Hash Collision Program

This is my additional example because Sir used assumed hash codes.

The following Strings genuinely produce the same hash code.

```java
import java.util.HashSet;
import java.util.Set;

public class Driver
{
    public static void main(String[] args)
    {
        String s1 = "FB";

        String s2 = "Ea";

        System.out.println(s1.hashCode());

        System.out.println(s2.hashCode());

        System.out.println(s1.equals(s2));

        Set<String> set = new HashSet<>();

        System.out.println(set.add(s1));

        System.out.println(set.add(s2));

        System.out.println(set.size());
    }
}
```

### Output

```text
2236
2236
false
true
true
2
```

### Calculation

#### For FB

```text
F = 70
B = 66

70 × 31 + 66

= 2236
```

#### For Ea

```text
E = 69
a = 97

69 × 31 + 97

= 2236
```

### Result

| Property | FB | Ea |
|---|---:|---:|
| Hash code | 2236 | 2236 |
| Content | FB | Ea |
| Equal | ❌ | ❌ |
| Insertion allowed | ✅ | ✅ |

### 🧠 Learning

Same hash code does not mean duplicate elements.

---

# 🟡 22. Duplicate Element vs Hash Collision

| Feature | Duplicate | Hash Collision |
|---|---|---|
| Example | BLR and BLR | FB and Ea |
| Hash code | Same | Same |
| `equals()` | true | false |
| New element added | ❌ | ✅ |
| New node created | ❌ | ✅ |
| Size increases | ❌ | ✅ |
| `add()` returns | false | true |

🔥 **This is an extremely important interview distinction.**

---

# 🟠 23. Why Does HashSet Use Linked Nodes Internally?

## 🙋 Student's Question

> Sir, why are we using a linked list internally? Why can't we use an ArrayList or another data structure?

### 🧑‍🏫 Sir's Explanation

Suppose a particular bucket contains many elements because of collisions.

If we maintain a separate array-based structure for that bucket:

- Additional capacity management may be required.
- Removing an element from the middle can require shifting.
- Growing the internal array can require copying elements.
- Maintaining many small arrays can add overhead.

With linked nodes:

- A new node can be connected to an existing chain.
- Existing elements do not need to be shifted.
- Nodes can be allocated as required.
- An element can be unlinked once it is found.

### Comparison

| Feature | ArrayList | Linked Nodes |
|---|---|---|
| Storage | Array-backed | Connected nodes |
| Growth | May require copying | Allocate another node |
| Middle deletion | Shifting required | Relink after locating |
| Random access | O(1) | O(n) |
| Search | O(n) | O(n) |

### 💡 Additional Clarification

Linked nodes are one possible collision-handling strategy.

Java also uses tree structures for sufficiently crowded buckets.

Other languages and hash-table implementations may use different strategies.

---

# 🌳 24. What Changed from Java 8?

Sir briefly mentioned that older Java implementations and modern Java implementations have certain differences.

Let's understand an important improvement introduced in Java 8.

## Before Java 8

HashMap primarily used:

- Array
- Linked chains

If too many elements occupied the same bucket, searching could become expensive.

## Java 8 Onwards

HashMap can use:

- Array
- Linked nodes
- Red-black trees

### 📖 What is Treeification?

**Treeification is the process of converting a sufficiently large linked bucket into a balanced tree to improve searching performance under heavy collisions.**

### Important OpenJDK Constants

| Constant | Value |
|---|---:|
| `TREEIFY_THRESHOLD` | 8 |
| `UNTREEIFY_THRESHOLD` | 6 |
| `MIN_TREEIFY_CAPACITY` | 64 |

### Important Clarification

In the usual OpenJDK insertion path:

- Adding a ninth distinct element to a bucket already containing eight nodes can trigger treeification.
- If the table capacity is below 64, Java generally resizes the table instead.
- Treeification depends on internal conditions.

### Visual Representation

#### Linked Structure

```mermaid
flowchart TD
    A["Bucket"] --> B["10"]
    B --> C["20"]
    C --> D["30"]
    D --> E["40"]
    E --> F["50"]

    style A fill:#2563eb,color:#fff
```

#### Balanced Tree Illustration

```mermaid
flowchart TD
    A["30"] --> B["20"]
    A --> C["40"]
    B --> D["10"]
    C --> E["50"]

    style A fill:#111827,color:#fff
    style B fill:#dc2626,color:#fff
    style C fill:#dc2626,color:#fff
    style D fill:#111827,color:#fff
    style E fill:#111827,color:#fff
```

These diagrams illustrate the structural difference.

Tree buckets can provide O(log n) lookup for suitably comparable keys, although pathological cases can still require additional searching.

---

# 🔵 25. When Will equals() Be Called?

## 🙋 Student's Doubt

> Sir, if a bucket is empty, will the equals method compare the incoming element against null?

### 🧑‍🏫 Sir's Answer

No.

If there is no existing element, there is nothing to compare against.

A node is directly created.

### Complete Understanding

| Situation | `equals()` required? |
|---|---|
| Empty bucket | ❌ No |
| Existing node with different hash | ❌ No |
| Same object reference | ❌ No |
| Same hash but different references, incoming key non-null | ✅ Yes |

### Simplified Internal Condition

```java
if (existingHash == newHash &&
    (existingKey == newKey ||
    (newKey != null &&
     newKey.equals(existingKey))))
{
    // Matching key found
}
```

### 🧠 Important

Sir described the comparison conceptually as:

```java
existingElement.equals(newElement);
```

OpenJDK generally performs the comparison in the incoming-key direction:

```java
newElement.equals(existingElement);
```

For correctly implemented symmetric equality, both produce the same result.

---

# 🟢 26. How Does HashSet Retrieve Elements?

## 🙋 Student's Question

> Sir, suppose two elements are stored at the same index because of a hash collision. When we retrieve an element, will Java get confused?

### 🧑‍🏫 Sir's Immediate Response

HashSet does not contain a `get()` method.

This is an important distinction between List, Set and Map.

---

# ❌ 27. Why Does HashSet Not Have get()?

Consider:

```java
Set<String> set = new HashSet<>();

set.add("BLR");
set.add("Delhi");
```

Now suppose we write:

```java
set.get(0);
```

### Result

❌ Compilation error.

### Reasons

- Set does not define positional indexing.
- HashSet does not guarantee insertion order.
- The internal bucket index is an implementation detail.
- Multiple elements can occupy one bucket.
- Bucket positions may change during resizing.

Sir explained that even if we know there are 1,000 elements, we do not know which logical element should be considered element number 500.

### Instead, HashSet provides:

```java
contains()
```

---

## 📊 List vs Set vs Map

| Collection | Method | Purpose |
|---|---|---|
| List | `get(index)` | Retrieve by position |
| Set | `contains(element)` | Check membership |
| Map | `get(key)` | Retrieve associated value |

### Example

```java
list.get(0);
```

Give me the element at position zero.

```java
set.contains("BLR");
```

Tell me whether BLR exists.

```java
map.get("BLR");
```

Give me the value associated with BLR.

### 🎯 Interview Answer

> HashSet does not provide the get() method because the Set interface does not define positional access. HashSet organizes elements using hashing and provides the contains() method to check membership efficiently.

---

# 🔥 28. Internal Working of contains() Method

## 📖 Definition

**The contains() method is used to determine whether a particular element exists in a collection.**

### Method Signature

```java
public boolean contains(Object o)
```

### Example

```java
Set<String> set = new HashSet<>();

set.add("BLR");
set.add("Delhi");

System.out.println(set.contains("BLR"));

System.out.println(set.contains("Mumbai"));
```

### Output

```text
true
false
```

---

## 🧑‍🏫 Sir's Collision Example

Assume the following structure:

```mermaid
flowchart LR
    A["Bucket 4"] --> B["Delhi"]
    B --> C["BLR"]
    C --> D["null"]

    style A fill:#2563eb,color:#fff
    style B fill:#ea580c,color:#fff
    style C fill:#16a34a,color:#fff
```

Now we execute:

```java
set.contains("BLR");
```

### Step-by-Step Execution

#### Step 1

Calculate the hash code of BLR.

#### Step 2

Calculate the processed hash.

#### Step 3

Identify the bucket index using:

```java
index = hash & (capacity - 1);
```

#### Step 4

Go to the assumed bucket index 4.

#### Step 5

Check the first node.

```java
"BLR".equals("Delhi");
```

Result:

```text
false
```

#### Step 6

Move to the next node.

```java
"BLR".equals("BLR");
```

Result:

```text
true
```

#### Step 7

Return `true`.

If no matching node is found, return `false`.

---

## 📊 Internal Flow of contains()

```mermaid
flowchart TD
    A["contains element"] --> B["Calculate hash"]
    B --> C["Find bucket index"]
    C --> D{"Bucket empty?"}
    D -->|Yes| E["Return false"]
    D -->|No| F["Check current node"]
    F --> G{"Matching key?"}
    G -->|Yes| H["Return true"]
    G -->|No| I{"Next node exists?"}
    I -->|Yes| F
    I -->|No| E

    style A fill:#2563eb,color:#fff
    style H fill:#16a34a,color:#fff
    style E fill:#dc2626,color:#fff
    style G fill:#fbbf24,color:#111
```

---

# ⏱️ 29. Time Complexity of HashSet

Sir spent considerable time explaining why HashSet provides O(1) time complexity and what happens during hash collisions.

## 📖 What is O(1)?

O(1) represents constant-time complexity.

The expected amount of work does not grow proportionally with the number of stored elements.

### Example

Suppose HashSet contains:

- 10 elements.
- 1,000 elements.
- 1,00,000 elements.

With well-distributed hashing, Java can still locate the required bucket efficiently.

It does not normally have to inspect every element.

---

## 🟢 Normal Case

```java
set.contains("BLR");
```

- Calculate hash.
- Calculate index.
- Access bucket.
- Find matching element.

### Average Time Complexity

\[
O(1)
\]

---

## 🔴 Collision Case

Sir gave an example where one bucket contains 100 elements.

Suppose the required element is at the end of a linked chain.

Java might need to inspect all 100 nodes.

If a bucket contains `k` nodes:

\[
O(k)
\]

If all `n` elements occupy a single linked bucket:

\[
O(n)
\]

---

## 📊 Complete Time Complexity Table

| Operation | Average case | Worst case |
|---|---|---|
| `add()` | O(1) amortized | O(n) |
| `contains()` | O(1) | O(n) |
| `remove()` | O(1) | O(n) |
| `size()` | O(1) | O(1) |
| `isEmpty()` | O(1) | O(1) |
| Iteration | O(size + capacity) | O(size + capacity) |

Tree-based buckets can improve many collision-heavy cases.

### Space Complexity

Under normal growth conditions:

\[
O(n)
\]

---

## 🧑‍🏫 Sir's Interview Advice

Sir explained that interviews are a **two-way communication**.

They are not simply multiple-choice questions.

### Interviewer

What is the time complexity of HashSet?

### Candidate

The average time complexity is O(1) for insertion, searching and deletion.

### Interviewer

What happens when there are multiple hash collisions?

### Candidate

Java might have to traverse multiple nodes inside a bucket. If a linked bucket contains `k` elements, searching can take O(k). In the worst case, this can become O(n).

### Interviewer

What happens in Java 8 and later?

### Candidate

Under suitable conditions, heavily populated buckets can be converted into balanced red-black trees to improve lookup performance.

### ⭐ Sir's Message

You should understand the reason behind your answer.

Memorizing only **O(1)** is insufficient when the interviewer asks follow-up questions.

---

# 🟣 30. What is Capacity?

## 📖 Definition

**Capacity represents the number of available bucket positions in the internal hash table.**

Example:

```java
Set<String> set = new HashSet<>(16);
```

The intended initial capacity is 16.

### Default Initial Capacity

```text
16
```

### Capacity and Size Are Different

| Capacity | Size |
|---|---|
| Number of bucket positions | Number of stored elements |
| Internal implementation property | Publicly accessible through `size()` |
| Can include empty buckets | Counts stored elements |
| Can increase during resizing | Changes when elements are successfully added or removed |

---

# 🟠 31. What is Load Factor?

## 📖 Definition

**Load factor is a configuration value that determines the normal threshold at which a hash table should increase its capacity.**

### Default Load Factor

```java
0.75f
```

That means 75%.

### Formula

\[
Threshold = Capacity \times LoadFactor
\]

### Example

```text
Capacity = 16

Load Factor = 0.75

Threshold = 16 × 0.75

Threshold = 12
```

When the 13th unique element is inserted, normal threshold-based resizing occurs.

---

## 📊 Resizing Table

| Capacity | Load Factor | Threshold | Normal resize on |
|---:|---:|---:|---:|
| 8 | 0.75 | 6 | 7th element |
| 16 | 0.75 | 12 | 13th element |
| 32 | 0.75 | 24 | 25th element |
| 64 | 0.75 | 48 | 49th element |
| 128 | 0.75 | 96 | 97th element |

---

## 🙋 Student's Question About Capacity 7

A student was confused about calculating 75% of 7.

```text
7 × 0.75 = 5.25
```

The doubt was whether Java would consider 5 or 6.

### 🧑‍🏫 Sir's Explanation

Sir suggested using capacities like:

- 16
- 32
- 64

These make the threshold calculation easier to understand.

He also explained that with a threshold of 12, inserting the 13th element triggers resizing.

### 💡 Actual Java Implementation

```java
Set<String> set = new HashSet<>(7);
```

In modern OpenJDK, the internal table capacity is rounded to the next suitable power of two.

```text
Requested capacity = 7

Allocated capacity = 8

Threshold = 8 × 0.75

Threshold = 6
```

Therefore, the seventh unique insertion normally triggers resizing.

---

# 🔵 32. What is Resizing?

## 📖 Definition

**Resizing is the process of increasing the internal capacity of a hash table and redistributing its existing entries when required.**

### Example

```text
Old capacity = 16

New capacity = 32
```

### Internal Changes

- A larger bucket array is allocated.
- Existing nodes are redistributed.
- The threshold is recalculated.
- Additional elements can be accommodated.

### Diagram

```mermaid
flowchart TD
    A["Capacity 16"] --> B["Threshold 12"]
    B --> C["Insert 13th unique element"]
    C --> D["Resize table"]
    D --> E["Capacity 32"]
    E --> F["Redistribute entries"]
    F --> G["New threshold 24"]

    style A fill:#2563eb,color:#fff
    style C fill:#dc2626,color:#fff
    style D fill:#ea580c,color:#fff
    style E fill:#16a34a,color:#fff
    style G fill:#16a34a,color:#fff
```

### ⚠️ Important

An element may move to a different bucket after resizing.

For example:

| Element | Capacity 8 | Capacity 16 |
|---|---:|---:|
| BLR | 1 | 9 |
| Delhi | 1 | 1 |

This also explains why iteration order can change.

---

# 🟡 33. Student's Question — How is Size Calculated?

Suppose we have the following arrangement.

| Bucket | Stored elements |
|---|---|
| 0 | Ahmedabad |
| 1 | BLR → Delhi |
| 2 | Chennai |
| 3 | Empty |
| 4 | Mumbai → Mysore |
| 5 | Empty |
| 6 | Empty |
| 7 | Empty |

### Question

What is the size of HashSet?

- Capacity = 8
- Occupied buckets = 4
- Total elements = 6

### Correct Answer

```java
set.size();
```

```text
6
```

### 🧑‍🏫 Sir's Explanation

The size represents the total number of stored elements.

It does not represent the number of occupied bucket positions.

---

# 🔴 34. Student's Question — What Happens When the 11th Element is Added?

Sir gave another example involving multiple collisions.

Suppose 10 elements already exist in a particular linked bucket.

Now we add:

```java
set.add("Chennai");
```

### Case 1 — Chennai Already Exists

- Calculate hash.
- Locate the bucket.
- Traverse matching candidates.
- Find Chennai.
- Reject duplicate insertion.
- Return `false`.
- Size remains unchanged.

### Case 2 — Chennai Does Not Exist

- Calculate hash.
- Locate the bucket.
- Check the existing elements.
- No matching element is found.
- Store Chennai.
- Return `true`.
- Size increases by one.

Sir used a linked-chain example. Modern OpenJDK might already have resized or treeified that bucket depending on its capacity and previous insertions.

---

# 🟢 35. Real-Time Project Example — Weather Application

## 🧑‍🏫 Sir's Example

Suppose you are developing a weather application.

Your application supports only selected cities.

Whenever someone requests weather information, you first need to check whether the requested city is supported.

### Supported Cities

- Bangalore
- Delhi
- Mumbai
- Chennai

### Requirement

- If the city exists, proceed to fetch weather information.
- Otherwise, display an unsupported-city message.

---

## 💻 Program Based on Sir's Explanation

This is my implementation of the scenario discussed by Sir.

```java
import java.util.HashSet;
import java.util.Set;

public class WeatherApplication
{
    public static void main(String[] args)
    {
        Set<String> cities = new HashSet<>();

        cities.add("Bangalore");
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Chennai");

        String requestedCity = "Bangalore";

        if (cities.contains(requestedCity))
        {
            System.out.println(
                "Fetching weather information"
            );
        }
        else
        {
            System.out.println(
                "Unsupported city"
            );
        }
    }
}
```

### Output

```text
Fetching weather information
```

### If Input Is Changed

```java
String requestedCity = "Pune";
```

### Output

```text
Unsupported city
```

---

## 📊 Application Workflow

```mermaid
flowchart TD
    A["User requests weather"] --> B["Receive city name"]
    B --> C["HashSet contains city?"]
    C -->|Yes| D["Call weather service"]
    C -->|No| E["Unsupported city"]
    D --> F["Display weather information"]

    style A fill:#2563eb,color:#fff
    style C fill:#9333ea,color:#fff
    style D fill:#16a34a,color:#fff
    style E fill:#dc2626,color:#fff
    style F fill:#0891b2,color:#fff
```

### 🎯 Interview Question

**Where have you used HashSet in your project?**

### Professional Answer

> I used HashSet in a weather application to maintain a collection of supported cities. Whenever a user requested weather information, I used the contains() method to validate whether the city was supported. HashSet helped maintain unique city names and provided efficient membership checking with average O(1) time complexity.

Use this answer if you have actually implemented the example in your project or practice application.

---

# 🟣 36. Student's Question — Is HashSet Mandatory in Projects?

A student asked whether HashSet must be used in every project.

### 😂 Sir's Casual Response

Sir joked that only **air and water are compulsory**. Everything else depends on the requirement.

### Actual Learning

You should select a collection based on the business requirement.

| Requirement | Suitable collection |
|---|---|
| Unique mobile numbers | HashSet |
| Unique email addresses | HashSet |
| Shopping cart items with duplicates | ArrayList |
| Unique elements in insertion order | LinkedHashSet |
| Sorted unique elements | TreeSet |
| Employee ID and employee details | HashMap |
| Processing requests in sequence | Queue |

### 💡 Senior Developer Advice

Before choosing a collection, ask yourself:

- Do I need duplicate elements?
- Do I need insertion order?
- Do I need sorted data?
- Do I need key-value pairs?
- Do I need index-based access?
- Will I frequently search for elements?
- Do I need thread safety?
- Do I need null values?

Choose the collection after understanding these requirements.

---

# 🔵 37. Does HashSet Support Updating Elements?

## 🙋 Student's Question

What happens if an existing value is added again with a small modification?

Sir discussed an example involving uppercase and lowercase city codes.

### Example

```java
Set<String> set = new HashSet<>();

set.add("BLR");

set.add("blr");

System.out.println(set.size());
```

### Output

```text
2
```

### Why?

```java
"BLR".equals("blr");
```

Result:

```text
false
```

String's `equals()` method is case-sensitive.

Therefore, Java considers them different values.

### Comparison

| First value | Second value | Duplicate? |
|---|---|---|
| BLR | BLR | ✅ Yes |
| BLR | blr | ❌ No |
| Delhi | DELHI | ❌ No |
| Java | java | ❌ No |
| Java | Java | ✅ Yes |
| Java | `Java ` | ❌ No |

---

## 💻 How to Avoid Case-Sensitive Duplicates

```java
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class Driver
{
    public static void main(String[] args)
    {
        Set<String> set = new HashSet<>();

        set.add("BLR".toUpperCase(Locale.ROOT));

        set.add("blr".toUpperCase(Locale.ROOT));

        System.out.println(set);
    }
}
```

### Output

```text
[BLR]
```

### How to Replace an Existing Element

```java
set.remove("BLR");

set.add("Bangalore");
```

HashSet does not provide an indexed `set()` method like List.

---

# 🔥 38. Additional Important Interview Concept — Custom Objects in HashSet

This is an additional topic I recommend learning after today's lecture.

Until now, we have used String objects.

But what happens if we create our own Employee objects?

## 💻 Example

```java
class Employee
{
    int id;
    String name;

    Employee(int id, String name)
    {
        this.id = id;
        this.name = name;
    }
}
```

```java
Employee e1 = new Employee(101, "Afnan");

Employee e2 = new Employee(101, "Afnan");

Set<Employee> set = new HashSet<>();

set.add(e1);

set.add(e2);

System.out.println(set.size());
```

### Output

```text
2
```

### 😮 Why 2? Both employees have the same data!

Because:

- We created two different objects.
- Employee has not overridden `equals()`.
- Employee has not overridden `hashCode()`.
- The default Object equality implementation checks object identity.
- Therefore, both objects are considered different.

### Memory Representation

```mermaid
flowchart TD
    A["e1"] --> B["Employee Object 1<br/>id = 101<br/>name = Afnan"]
    C["e2"] --> D["Employee Object 2<br/>id = 101<br/>name = Afnan"]
    B --> E["HashSet"]
    D --> E
    E --> F["Size = 2"]

    style B fill:#2563eb,color:#fff
    style D fill:#9333ea,color:#fff
    style E fill:#16a34a,color:#fff
    style F fill:#ea580c,color:#fff
```

---

## ✅ Correct Implementation

Assume employee ID uniquely identifies an employee.

```java
class Employee
{
    private final int id;
    private String name;

    Employee(int id, String name)
    {
        this.id = id;
        this.name = name;
    }

    @Override
    public int hashCode()
    {
        return Integer.hashCode(id);
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj)
        {
            return true;
        }

        if (obj == null ||
            getClass() != obj.getClass())
        {
            return false;
        }

        Employee other = (Employee) obj;

        return this.id == other.id;
    }
}
```

```java
Set<Employee> set = new HashSet<>();

Employee e1 = new Employee(101, "Afnan");

Employee e2 = new Employee(101, "Afnan");

System.out.println(set.add(e1));

System.out.println(set.add(e2));

System.out.println(set.size());
```

### Output

```text
true
false
1
```

### 🧠 Learning

Now HashSet understands that two employees having the same ID are logically equal.

This is why overriding `equals()` and `hashCode()` is important when working with custom objects.

---

# 🐞 39. How to Debug Sir's Program in Eclipse

Sir specifically instructed students to **write the program and debug it**.

Since you're practising Java in Eclipse, follow these steps.

### Step 1 — Create the Program

Use Sir's original city program.

### Step 2 — Add a Breakpoint

Double-click the left margin beside:

```java
set.add("BLR");
```

### Step 3 — Start Debugging

```text
F11
```

### Step 4 — Open Variables View

Expand the `set` variable.

Depending on Eclipse's collection display settings, you may need to enable **Show Logical Structure** or switch it off to inspect the underlying fields.

### Step 5 — Observe Internal Variables

Look for:

| Variable | Purpose |
|---|---|
| `map` | Internal HashMap |
| `table` | Bucket array |
| `size` | Number of entries |
| `threshold` | Growth threshold |
| `loadFactor` | Load factor |
| `key` | Stored element |
| `value` | PRESENT object |
| `hash` | Processed hash |
| `next` | Next node |

### Step 6 — Execute Every Statement

Use:

```text
F6 — Step Over
```

Observe the size after each insertion.

| Statement executed | Expected size |
|---|---:|
| Object creation | 0 |
| BLR | 1 |
| Delhi | 2 |
| Mumbai | 3 |
| Hyderabad | 4 |
| Ahmedabad | 5 |
| Mysore | 6 |
| Ahmedabad again | 6 |

### Useful Eclipse Debugging Shortcuts

| Shortcut | Purpose |
|---|---|
| F5 | Step Into |
| F6 | Step Over |
| F7 | Step Return |
| F8 | Resume |
| F11 | Debug |
| Ctrl + F2 | Terminate |
| Ctrl + Shift + B | Toggle breakpoint |

---

# 🧑‍🏫 40. Sir's Advice, Random Discussions and Important Classroom Moments

These are the additional discussions from the available transcript that I would also include in your class notes.

### 🟢 1. Practise instead of memorizing

Sir repeatedly encouraged students to write programs and debug them.

He explained that simply memorizing internal working as theory would leave many doubts unresolved.

### 🟢 2. Revise all the internal working steps

Sir mentioned that he could call any student and ask them to explain the complete internal working of HashSet.

He expected students to revise the sequence of points discussed in class.

### 🟢 3. Same input produces the same calculation

Sir used a simple mathematical example:

\[
x+y=z
\]

If the values of `x` and `y` remain unchanged, the result remains unchanged.

Similarly, when the same hash and capacity are used, the calculated bucket index remains the same.

He joked that even after many years the mathematical result would remain unchanged.

Remember that actual object hashes can depend on implementation, and changing the table capacity can change the bucket index.

### 🟢 4. Confusion between Chennai and Delhi

During the collision explanation, Sir repeatedly referred to Chennai while explaining Delhi.

He corrected himself humorously and mentioned that he seemed to like Chennai.

His main intention was to ensure students understood the concept of different elements reaching the same bucket.

### 🟢 5. Everyone has limitations

While explaining hash collisions, Sir used a humorous analogy about powerful people also having limitations.

The technical takeaway is that hash values occupy a finite numerical range, so collisions are possible.

### 🟢 6. Student participation

Sir frequently asked students:

- Whether the concept was clear.
- Whether they could explain the next step.
- Whether they understood why duplicates were prevented.
- Whether they could suggest an alternative internal structure.
- Whether someone wanted to present their understanding.

At one point, he also made a brief casual remark about a student finding a seat.

### 🟢 7. Think before asking about methods

While discussing `get()`, Sir asked students to think about what meaningful result such a method would return for an unordered collection.

He explained that he had also experienced similar confusion when learning.

Writing more programs helped him understand why certain methods exist and others do not.

### 🟢 8. Choose collections according to requirements

Sir joked that only air and water are compulsory.

The underlying advice was to avoid forcing a particular collection into every project.

### 🟢 9. Interviews involve follow-up questions

Sir explained that an interviewer will expect justification for each answer.

For example:

- Why O(1)?
- What happens during collisions?
- Why linked nodes?
- Why does HashSet use HashMap?
- Why is there no `get()` method?

Prepare for the complete discussion.

### 🟢 10. HashMap becomes easier after HashSet

Sir emphasized that understanding HashSet's internal implementation provides a strong foundation for learning:

- HashMap
- LinkedHashMap
- LinkedHashSet
- Other hash-based collections

They share important hashing mechanisms, although their additional features and storage details differ.

### 🟢 11. Final Advice

Towards the end, Sir asked students whether they were practising regularly.

He emphasized that HashSet's internal working is a particularly important interview topic and should be explained in a structured sequence.

---

# 🎯 41. Most Important Interview Questions and Answers

## Q1. What is HashSet?

HashSet is a concrete implementation of the Set interface that stores unique elements using hashing. It internally uses HashMap and does not guarantee insertion order.

## Q2. How does HashSet maintain uniqueness?

HashSet internally uses HashMap keys to store elements. It uses hashing to identify the bucket and equality checks to determine whether the element already exists.

## Q3. Why does HashSet use HashMap?

HashMap already provides efficient key storage, uniqueness and hash-based searching. HashSet reuses these mechanisms by storing its elements as keys with a shared dummy value.

## Q4. What is the dummy value used in HashSet?

A shared static final object called `PRESENT`.

## Q5. Why does HashSet allow only one null?

The first null is accepted as a unique key. Subsequent null insertions are identified as duplicates.

## Q6. What is hash collision?

A hash collision occurs when different keys produce the same hash value. Hash-based collections use equality checks and collision-handling structures to distinguish them.

## Q7. Can two different objects have the same hash code?

Yes. Different objects can produce the same hash code, even if their contents differ.

## Q8. Can equal objects have different hash codes?

Correctly implemented equal objects must return the same hash code. Otherwise, the `equals()` and `hashCode()` contract is violated.

## Q9. Why is HashSet unordered?

HashSet internally distributes elements according to hashing and bucket locations. It does not guarantee insertion order during iteration.

## Q10. Why does HashSet not provide get()?

The Set interface does not define positional access. HashSet provides `contains()` for checking membership and iteration for accessing its elements.

## Q11. What is the default initial capacity?

16.

## Q12. What is the default load factor?

0.75.

## Q13. What is the default threshold after initial allocation?

```text
16 × 0.75 = 12
```

## Q14. When does normal resizing happen?

When the number of stored entries exceeds the threshold.

## Q15. Is HashSet synchronized?

No. HashSet is not synchronized by default.

## Q16. How can we obtain a synchronized Set?

```java
Set<String> set =
    Collections.synchronizedSet(new HashSet<>());
```

For concurrent applications, another option is:

```java
Set<String> set =
    ConcurrentHashMap.newKeySet();
```

The concurrent version does not support null elements.

## Q17. What is the return type of add()?

`boolean`.

- Successful insertion → `true`
- Duplicate insertion → `false`

## Q18. Does HashSet override equals() and hashCode() for our custom objects automatically?

No. Your custom class must implement appropriate equality and hashing logic if you want content-based uniqueness.

## Q19. Can HashSet store heterogeneous elements?

Yes, when declared with a suitable common type.

```java
Set<Object> set = new HashSet<>();

set.add(100);
set.add("Java");
set.add(10.5);
set.add(true);
```

However, type-specific collections are usually preferable.

## Q20. Explain the complete internal working of HashSet.

### ⭐ Professional Interview Answer

> HashSet internally uses a HashMap to store its elements. Whenever we invoke the add method, the element is passed as a key to the internal HashMap, along with a shared dummy object called PRESENT.
>
> HashMap calculates the hash value of the key and identifies the appropriate bucket using the hash and the current table capacity.
>
> If the bucket is empty, a new node is created. If the bucket already contains entries, Java checks the stored hash values, reference identity and logical equality to identify an existing key.
>
> If a matching key is found, the element is treated as a duplicate and add returns false. Otherwise, a new entry is stored.
>
> Collisions are handled using linked nodes and, under suitable conditions, balanced trees. With well-distributed hashing, HashSet provides average O(1) performance for insertion, searching and removal.

**Learn to explain this answer in your own words. This is the most important interview answer from today's lecture.**

---

# 📝 42. Practice Programs for You

Following your usual preference, I'm giving you the problems without complete solutions.

### 🟢 Level 1 — Beginner

**Problem 1 — Remove Duplicate Numbers**

```java
int[] numbers = {10, 20, 10, 30, 40, 20};
```

Store only unique numbers using HashSet.

Expected size:

```text
4
```

---

**Problem 2 — Unique Email Registration**

Create a program that:

- Accepts email addresses.
- Stores unique email addresses.
- Displays `"Registration successful"` for a new email.
- Displays `"Email already exists"` for a duplicate.

💡 Hint: Use the return value of `add()`.

---

**Problem 3 — Supported Cities**

Create Sir's weather application using:

- HashSet
- Scanner
- `contains()`
- if-else

---

### 🟡 Level 2 — Intermediate

**Problem 4 — Find Duplicate Elements**

```java
int[] arr = {1, 2, 3, 2, 4, 5, 1};
```

Expected duplicate values:

```text
1, 2
```

💡 Hint: Observe when `add()` returns false.

---

**Problem 5 — Case-Insensitive Username Registration**

Input:

```text
Afnan
afnan
AFNAN
Rahul
```

Expected unique username count:

```text
2
```

---

### 🔴 Level 3 — Interview Level

**Problem 6 — Employee Registration**

Create an Employee class having:

- Employee ID
- Employee name
- Employee salary

Requirements:

- Two employees having the same ID should be considered duplicates.
- Employees with different IDs should be accepted.
- Override both `equals()` and `hashCode()`.

---

# ⚡ 43. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| HashSet | Unique elements |
| Parent interface | Set |
| Package | java.util |
| Internal implementation | HashMap |
| Element stored as | Key |
| Dummy value | PRESENT |
| Duplicate allowed | No |
| Null allowed | One |
| Insertion order | Not guaranteed |
| Default capacity | 16 |
| Default load factor | 0.75 |
| Default threshold | 12 |
| Normal resize | 13th unique insertion |
| Growth | Generally double |
| Hash calculation | `hashCode()` and mixing |
| Bucket calculation | `hash & (capacity - 1)` |
| Duplicate identification | Hash + identity/equality |
| Collision handling | Linked nodes and trees |
| Searching method | `contains()` |
| Retrieval by index | Unsupported |
| Average insertion | O(1) amortized |
| Average searching | O(1) |
| Average removal | O(1) |
| Thread-safe | No |

---

# 🧠 44. Final Memory Diagram — Entire Class in One Flow

```mermaid
flowchart TD
    A["HashSet.add(element)"] --> B["HashMap.put(element, PRESENT)"]
    B --> C{"Element is null?"}
    C -->|Yes| D["Hash = 0"]
    C -->|No| E["Calculate hashCode and mix bits"]
    D --> F["Calculate bucket index"]
    E --> F
    F --> G{"Bucket empty?"}
    G -->|Yes| H["Create node"]
    G -->|No| I["Check existing entries"]
    I --> J{"Matching key found?"}
    J -->|Yes| K["Duplicate rejected"]
    J -->|No| L["Store new entry"]
    H --> M["Increase size"]
    L --> M
    M --> N{"Resize required?"}
    N -->|Yes| O["Grow and redistribute"]
    N -->|No| P["Return true"]
    O --> P
    K --> Q["Return false"]

    style A fill:#2563eb,color:#fff
    style B fill:#9333ea,color:#fff
    style F fill:#0891b2,color:#fff
    style G fill:#fbbf24,color:#111
    style J fill:#fbbf24,color:#111
    style H fill:#16a34a,color:#fff
    style L fill:#16a34a,color:#fff
    style K fill:#dc2626,color:#fff
    style P fill:#16a34a,color:#fff
    style Q fill:#dc2626,color:#fff
```

---

# 🏆 45. My Recommendation for Your Interview Preparation

Since you're preparing for **Java Backend Developer and Spring Boot fresher roles**, prioritize these topics.

| Priority | Topic |
|---|---|
| ⭐⭐⭐⭐⭐ | Internal working of HashSet |
| ⭐⭐⭐⭐⭐ | hashCode() and equals() contract |
| ⭐⭐⭐⭐⭐ | Hash collision |
| ⭐⭐⭐⭐⭐ | HashSet internally using HashMap |
| ⭐⭐⭐⭐⭐ | Custom objects in HashSet |
| ⭐⭐⭐⭐ | Capacity, threshold and load factor |
| ⭐⭐⭐⭐ | Java 8 improvements |
| ⭐⭐⭐⭐ | Time complexity |
| ⭐⭐⭐⭐ | Real-time project use cases |
| ⭐⭐⭐ | Bitwise operations |

### Before moving to the next class, make sure you can explain these five questions without looking at your notes.

1. How does HashSet internally work?
2. How does HashSet prevent duplicate elements?
3. What happens when two different objects have the same hash code?
4. Why do we override both `equals()` and `hashCode()`?
5. Why does HashSet provide O(1) average searching time?

**If you can explain these five concepts confidently using diagrams, examples and your own programs, you have understood the core of today's lecture.**
