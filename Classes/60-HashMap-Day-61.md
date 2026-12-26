<a id="lesson-60"></a>

## 60 - HashMap - Day 61

[← Previous](59-General-Guidance-Day-60.md) · [Class index](README.md) · [Next →](61-HashMap-LinkedHashMap-and-TreeMap-Day-62.md)

**📖 What is a HashMap?**

A `HashMap` stores a value under a key. Each key has at most one current value. Different keys may share a value.

Use `put` to add or update, `get` to read and `containsKey` to check whether a key exists.

**💡 Example** — After `map.put("A", 10)` and `map.put("A", 20)`, the value for A is 20. The map still has only one key.

# ☕ HashMap day 61


**Why can Punjab and Haryana both have Chandigarh as their capital, while Gujarat appears only once even after two inserts?** A map identifies each entry by its **key**.

Different keys can share a value. A second ordinary `put` for the same key replaces its value.

> **Source and scope** — These notes follow the available automatic captions and sampled screen previews. The previews show the Java editor and written questions. Small text and gaps during practice prevent exact recovery of every screen-only line. Programs are runnable reconstructions or marked extra exercises. Outputs come from OpenJDK 21. Class conversations are paraphrased.

## 🟢 1. From individual elements to pairs

After a console check and greetings, Sir joked that the birthday celebration was over and asked what the class had finished before the break. **Set** was the starting point.

- **Set<E>** stores distinct elements. It answers “Have we already recorded Delhi?”
- **Map<K,V>** associates each unique key with at most one current value. It answers “Which capital belongs to this state?”
- **HashMap<K,V>** is a hash-table implementation of Map. It supports a null key and null values, has no guaranteed iteration order and is unsynchronized.
- **Entry** means one association. In `KA=BLR`, the key is `KA` and the value is `BLR`.

| Requirement | Key | Value | Java type |
|---|---|---|---|
| Country and capital | Country code | Capital | `Map<String,String>` |
| Product and price | Product ID | Price in paise | `Map<String,Long>` |
| State and capital | State code | City | `Map<String,String>` |
| Unique city names | Each city is an element | No caller-supplied value | `Set<String>` |

**Interview detail.** Map belongs to the Java Collections Framework and has its own interface hierarchy.

Set extends Collection.

Map offers collection views through `keySet()`, `values()` and `entrySet()`.

### Program 1 · State capitals

```java
import java.util.*;

class Capitals {
    public static void main(String[] args) {
        Set<String> cities = new HashSet<>();
        cities.add("XYZ");
        Map<String, String> capitals = new HashMap<>();
        capitals.put("KA", "Bangalore");
        capitals.put("TN", "Chennai");
        capitals.put("TS", "Hyderabad");
        capitals.put("MP", "Bhopal");
        capitals.put("GJ", "Gandhinagar");
        System.out.println(cities);
        System.out.println(capitals);
        System.out.println(capitals.get("KA"));
    }
}
```

**Output**

```text
[XYZ]
{MP=Bhopal, GJ=Gandhinagar, KA=Bangalore, TN=Chennai, TS=Hyderabad}
Bangalore
```

1. `java.util.*` imports the collection types used below. Execution starts inside `main`.
2. `cities` accepts one String per call. The map has two String type arguments because both the state code and capital are text.
3. Each `put` associates its first argument with its second. The class called out Chennai and Bhopal and debated Andhra Pradesh. That disputed example is omitted from the data.
4. The first two prints display the containers. Your map may print in a different order.
5. The last print requests just the Karnataka entry. The key must match what was inserted. `"Karnataka"` and `"KA"` are different strings.

## 🔍 2. What Sir uncovered inside HashSet

**Class question.** We only called `add("XYZ")`. Why can the debugger show both a key and a value?

OpenJDK's ordinary `HashSet` creates a backing `HashMap`. Its `add` operation passes the element as the key and a shared placeholder object called **PRESENT** as the value. Sir compared it to a friend calling out “present” while a classmate sleeps through attendance.

**Why call it an element?** A Set user supplies one item. Calling that item a key at the public API level might make the caller look for a second argument. Internally the map needs both.

```mermaid
flowchart TD
    S["cities · HashSet"] --> M["Backing HashMap"]
    M --> T["Bucket array"]
    T --> A["Node · key XYZ"]
    T --> B["Node · key Delhi"]
    A --> P["One shared PRESENT object"]
    B --> P
    style P fill:#fde68a,color:#111
    style M fill:#bfdbfe,color:#111
```

The diagram shows the state after **two** distinct adds and omits unused buckets. The nodes hold references to the same placeholder. The marker carries no city data.

### Program 2 · Recreate the backing-map idea

```java
import java.util.*;

class SetModel {
    static final Object PRESENT = new Object();
    static final Map<String, Object> data = new HashMap<>();

    static boolean add(String element) {
        return data.put(element, PRESENT) == null;
    }

    public static void main(String[] args) {
        System.out.println(add("XYZ"));
        System.out.println(add("XYZ"));
        System.out.println(add("Delhi"));
        System.out.println(data.size());
        System.out.println(data.get("Delhi") == data.get("XYZ"));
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
```

| Call | Previous value | Result | Size |
|---|---|---|---|
| First XYZ | No mapping, returns null | true | 1 |
| Second XYZ | PRESENT | false | 1 |
| Delhi | No mapping, returns null | true | 2 |

The final `==` checks object identity. The boolean trick works because every stored marker is non-null. A general map can store null, so a null return alone cannot always prove absence.

**Repeat the debugger walkthrough in Eclipse**

1. Put a breakpoint on `cities.add("XYZ")` in Program 1. Start Debug As → Java Application.
2. Step over the call. Expand `cities`, its `map` and the backing `table` in Variables. Inspect the occupied node's `key` and `value`.
3. Open the HashSet constructor and `add` source with F3 if JDK sources are attached. Follow `PRESENT` to its declaration.
4. Stop before the first capitals insertion. Step over it and compare the table and size. The map now holds a city supplied by the caller.

**Technical correction.** Reusing a backing map is an example of **composition and delegation**.

Backward compatibility concerns older clients continuing to work after a change.

The Set interface leaves storage choices to implementations.

For example, EnumSet uses bits.

## 🧮 3. Why did Gujarat land in that bucket?

Sir initially referred to Gandhinagar. A student caught the distinction. **Gujarat is the key and Gandhinagar is the value.** The key decides where the map searches.

| Term | Interview-ready meaning |
|---|---|
| Hash code | An integer returned by `hashCode()` that supports hash-based lookup |
| Spread hash | OpenJDK's mixture of the upper and lower bits of a key's hash code |
| Bucket | One position in the backing array that can refer to one or more entries |
| Capacity | Number of positions in that array |
| Size | Number of key-value mappings |
| Collision | Different keys reach the same bucket, even when their full hashes differ |
| Load factor | A parameter controlling the usual size threshold for growth |

### Program 3 · Calculate the actual index

```java
class BucketMath {
    public static void main(String[] args) {
        for (String key : new String[]{"GJ", "Gujarat", "KA", "Karnataka", null}) {
            int h = key == null ? 0 : key.hashCode();
            int hash = h ^ (h >>> 16);
            int index = hash & (16 - 1);
            System.out.println(key + " raw=" + h + " spread=" + hash + " index=" + index);
        }
        System.out.println("Example 125 gives " + (125 & 15));
    }
}
```

**Output**

```text
GJ raw=2275 spread=2275 index=3
Gujarat raw=2038758208 spread=2038727364 index=4
KA raw=2390 spread=2390 index=6
Karnataka raw=472324466 spread=472319317 index=5
null raw=0 spread=0 index=0
Example 125 gives 13
```

- `>>> 16` shifts right with zero fill. XOR mixes those upper bits into the lower bits.
- `&` is bitwise AND. For capacity 16, the mask 15 retains the lowest four bits. The result ranges from 0 to 15.
- **Dry run for GJ** — `31 × 71 + 74 = 2275`. Its upper 16 bits are zero. The spread stays 2275. `2275 & 15 = 3`. That explains the debugger's third **index**, the fourth slot counting from zero.
- Sir's hypothetical 125 gives 13 at capacity 16. It was a separate illustration. The mask uses `hash & (capacity - 1)`. Taking a remainder by 15 would give a different answer.

**Extra · When does capacity change?** A default OpenJDK 21 HashMap delays table allocation until the first insertion.

The usual first capacity is 16 and the default load factor is 0.75.

The normal threshold is 12 mappings.

With well-distributed keys, adding a thirteenth distinct key grows the table to 32.

Updating the twelfth key leaves size unchanged.

Crowded buckets can trigger earlier growth.

## 🟠 4. Duplicate values, duplicate keys and the debugger

The class debated Gurgaon before settling on Chandigarh for Haryana. Punjab also maps to Chandigarh. Sir then changed the Gujarat value twice so everyone could watch the replacement.

### Program 4 · Pause before the second GJ call

```java
import java.util.*;

class Replacement {
    public static void main(String[] args) {
        Map<String, String> m = new HashMap<>();
        m.put("Punjab", "Chandigarh");
        m.put("Haryana", "Chandigarh");
        System.out.println(m.put("GJ", "Gandhinagar 1"));
        System.out.println(m.size());
        System.out.println(m.put("GJ", "Gandhinagar 2"));
        System.out.println(m.get("GJ"));
        System.out.println(m.size());
        System.out.println(Collections.frequency(m.values(), "Chandigarh"));
    }
}
```

**Output**

```text
null
3
Gandhinagar 1
Gandhinagar 2
3
2
```

| Statement | What changes? | Why? |
|---|---|---|
| Punjab then Haryana | Size becomes 2 | Keys differ |
| First GJ | Size becomes 3 | New key, no previous value |
| Second GJ | Size remains 3 | Old city returned, replacement stored |
| `get("GJ")` | Reads Gandhinagar 2 | Lookup sees the latest mapping |
| `frequency` | Counts 2 | The values view preserves duplicates |

“Gandhinagar 1” and “Gandhinagar 2” are debugging labels. **Watch the return value separately from the stored value.** The second put prints the old city even though the map already contains the new one.

## 💬 5. Student use cases and the equality doubt

**Can two Aadhaar numbers have the same name?** Yes. Model the identifier as the key. Two people can share a display name. Use fictional IDs while practising.

**Can we store country, state and district?** Sir suggested a map inside a map. A list at the last level lets one state hold several districts.

### Program 5 · Two levels of lookup

```java
import java.util.*;

class Directory {
    public static void main(String[] args) {
        Map<String, String> people = new HashMap<>();
        people.put("ID-A", "Ravi");
        people.put("ID-B", "Ravi");
        System.out.println(people.size());

        Map<String, Map<String, List<String>>> places = new HashMap<>();
        places.computeIfAbsent("India", k -> new HashMap<>())
              .computeIfAbsent("Karnataka", k -> new ArrayList<>())
              .add("Belagavi");
        places.get("India").get("Karnataka").add("Mysuru");
        System.out.println(places.get("India").get("Karnataka"));
    }
}
```

**Output**

```text
2
[Belagavi, Mysuru]
```

1. The first map retains both IDs. The duplicate name does not reduce its size.
2. The first `computeIfAbsent` creates and returns a state map for India if required.
3. The second creates and returns a district list for Karnataka. The first `add` writes into that list.
4. The next line looks up the existing list and appends another district. A second plain `put` with a new list would replace the original list.
5. Chained `get` calls here rely on known keys. Check each intermediate result when accepting unknown input.

### Program 6 · What if the new value looks identical?

**Student doubt.** Does Java call `equals` on both the key and the value?

Sir explained that an update can happen without a visible change.

The class paused for practice.

This extra experiment separates visible text from object identity.

```java
import java.util.*;

class SameText {
    public static void main(String[] args) {
        Map<String, String> m = new HashMap<>();
        String first = new String("Gandhinagar");
        String second = new String("Gandhinagar");
        m.put("GJ", first);
        String old = m.put(new String("GJ"), second);
        System.out.println(first.equals(second));
        System.out.println(first == second);
        System.out.println(old == first);
        System.out.println(m.get("GJ") == second);
        System.out.println(m.size());
    }
}
```

**Output**

```text
true
false
true
true
1
```

**Correction for interviews.** Ordinary OpenJDK `HashMap.put` assigns the supplied value when it finds a matching key.

It does **not** need an old-value equality check.

The two strings have equal contents but distinct identities.

The new key object matches the existing key by content, so the original value reference comes back and the second reference is stored.

Values matter for operations such as `containsValue` and `replace(key, expectedOld, newValue)`. During normal key lookup, hashing and matching use the **key**.

### Program 7 · Null key, null value and missing key

```java
import java.util.*;

class NullLookup {
    public static void main(String[] args) {
        Map<String, String> m = new HashMap<>();
        m.put(null, "first");
        m.put(null, "second");
        m.put("KA", null);
        m.put("TN", null);
        System.out.println(m.size());
        System.out.println(m.get(null));
        for (String key : List.of("KA", "GJ")) {
            System.out.println(key + " " + m.get(key) + " " + m.containsKey(key)
                + " " + m.getOrDefault(key, "missing"));
        }
    }
}
```

**Output**

```text
3
second
KA null true null
GJ null false missing
```

The second null key updates the first mapping. KA and TN are separate keys with null values.

Both KA and GJ return null from `get`, but only KA exists. `getOrDefault` uses the fallback only when the key is absent.

In OpenJDK the null key uses hash zero and may share bucket zero with other keys.

## 🎯 6. Four interview questions from the board

Sir grouped several differently worded prompts around one mechanism.

| Prompt | Where your explanation should end |
|---|---|
| Explain HashMap internals | Storage, hashing, collisions, matching and growth |
| How does HashMap work? | Explain the same mechanism through one concrete key |
| How does put work? | Insert a new mapping or update an existing one, then explain the return value |
| How does get work? | Locate the matching entry and return its value, or return null |

| Operation | HashSet | HashMap |
|---|---|---|
| Write | `add(e)` returns whether membership changed | `put(k,v)` returns the previous value or null |
| Check | `contains(e)` | `containsKey(k)` |
| Read associated data | No key-based get | `get(k)` |
| Duplicate | Existing membership remains | Existing mapping receives supplied value |
| Printed shape | `[XYZ]` | `{KA=BLR}` |

### Sir's interview break

- **Practise the fundamentals aloud.** Sir used encapsulation, polymorphism and `finally` as warm-up questions. He joked that an interviewer might move on to AWS, security or an ancient Linux problem over coffee if the opening went badly. Interview formats vary. A change of topic alone tells you little about the result.
- **Extra definitions.** Encapsulation groups state and behaviour and controls access to protect invariants. Runtime polymorphism lets an overridden instance method execute according to the object's actual type. A `finally` block normally runs when control leaves a try or catch, even through a return or exception. JVM termination can prevent execution.
- **Use help to learn.** Sir compared occasional help to pushing a stalled car. If you need people to push it every morning, practise starting it yourself. He described awkward interview incidents involving a second laptop, dual cameras and candidates asked to speak with their eyes closed. His point was to explain independently and handle follow-ups honestly.
- **HR follow-up.** He recalled a candidate repeatedly chasing updates across three rounds and a package discussion falling from 16 to 10 lakh. He compared frequent messages to calling a family morning and evening after an introductory meeting. This was one anecdote. A practical approach is to agree on a timeline and follow up politely when it passes, especially if documents, travel or joining dates depend on it.
- A student asked why a map prints with braces. Sir parked the question and returned to it at the end.

## 🔵 7. Live mock interview · How does get work?

Sir invited volunteers. One student started describing storage. He redirected the answer by asking what you actually pass to `get`. Another answer stopped at “hash code”. Sir wanted four or five connected steps.

**Say this in an interview**

> I pass a key to get. HashMap uses its hash to locate the relevant bucket. It checks candidate entries for a matching hash and key, using identity or equality. If several entries share the bucket, it searches within that bucket. It returns the matching value, or null if no entry matches.

```mermaid
flowchart TD
    A["Receive key"] --> B["Compute spread hash and bucket index"]
    B --> C{"Matching key in bucket?"}
    C -->|Yes| D{"Operation?"}
    C -->|No| E{"Operation?"}
    D -->|get| F["Return stored value"]
    D -->|put| G["Replace value and return old value"]
    E -->|get| H["Return null"]
    E -->|put| I["Insert node and increment size"]
    I --> J["Check growth and return null"]
    style F fill:#bbf7d0,color:#111
    style G fill:#fef3c7,color:#111
    style H fill:#fecaca,color:#111
```

This diagram assumes an allocated table. A read on an empty, unallocated map simply returns null.

**Class dry run.** Suppose Karnataka and five other states all reach bucket 7.

With a linked chain, examine each candidate until Karnataka matches. A match at the sixth node needs six node visits. A failed search may visit all six.

With only Karnataka in that bucket, one check suffices.

Seven was a hypothetical index.

### Program 8 · Force the class collision scenario

```java
import java.util.*;

class CollisionDemo {
    record State(String code) {
        @Override public int hashCode() { return 7; }
    }
    public static void main(String[] args) {
        Map<State, String> m = new HashMap<>();
        m.put(new State("TN"), "Chennai");
        m.put(new State("MP"), "Bhopal");
        m.put(new State("KA"), "Bangalore");
        System.out.println(m.size());
        System.out.println(m.get(new State("KA")));
        System.out.println(m.get(new State("GJ")));
        System.out.println(m.put(new State("KA"), "BLR"));
        System.out.println(m.size());
        System.out.println(m.get(new State("KA")));
    }
}
```

**Output**

```text
3
Bangalore
null
Bangalore
3
BLR
```

```mermaid
flowchart TD
    T["Table · capacity 16"] --> B["Bucket 7"]
    B --> N1["TN · Chennai"]
    N1 --> N2["MP · Bhopal"]
    N2 --> N3["KA · Bangalore"]
    N3 --> Z["next = null"]
    style N3 fill:#bae6fd,color:#111
```

- The record generates equality based on `code`. The constant hash deliberately forces collisions for this experiment. Avoid it in real keys.
- All three nodes store the same hash. The key comparison distinguishes TN, MP and KA. A node also stores its value and a reference to the next node in a chain.
- The newly constructed KA matches the stored KA. GJ reaches the same bucket and finds no equal key.
- Updating KA changes the last node's value to BLR. Three distinct keys remain.

### Contract and performance follow-ups

**What is the equals/hashCode contract?** Equal objects must have equal hash codes.

Unequal objects may share a hash code.

Repeated calls must remain consistent while the equality-relevant state stays unchanged.

Override both together when implementing logical equality.

**Why prefer immutable keys?** If a field used by hashing changes after insertion, lookup may search a different bucket. A stable ID avoids losing access to an entry.

| Scenario | Cost assuming constant-time hash and equality |
|---|---|
| Well-distributed get | Expected O(1) |
| Well-distributed put | Amortized expected O(1) |
| Search a chain of k entries | O(k), up to O(n) if all n entries collide |
| Resize a normally populated table | O(n) for that growth operation |
| Iterate over the map | O(capacity + size) |

**Extra Java 21 detail.** OpenJDK can turn a long chain into a red-black tree.

In the ordinary put path, inserting a ninth distinct entry into an eight-node chain can trigger treeification when capacity is at least 64.

Smaller tables favour resizing.

Tree lookup can be O(log k) with suitable ordering.

Equal-hash keys without a usable ordering may still need a wider search. A crowded bucket affects lookups targeting that bucket.

## 🗣️ 8. Listening, reverse lookup and coding rounds

**Student — How much detail should I give?** Sir suggested an intermediate answer first.

Mention hashing, the index, collisions and the action taken.

Keep the bitwise calculation and equality contract ready for follow-ups.

He even suggested printing the contract for revision.

**Student — What if the interviewer says I answered a different question?** Listen for the verb. “Have you used HashMap in a project?” calls for a truthful yes or no and a real use case. Sir recalled a candidate reading even the helper's instruction to describe a project if they had one. The class laughed because the candidate had missed the actual question.

### Program 9 · Will get("BLR") return KA?

```java
import java.util.*;

class ReverseLookup {
    public static void main(String[] args) {
        Map<String, String> m = new HashMap<>();
        m.put("KA", "BLR");
        m.put("PB", "Chandigarh");
        m.put("HR", "Chandigarh");
        System.out.println(m.get("KA"));
        System.out.println(m.get("BLR"));
        System.out.println(m.containsValue("BLR"));
        Map<String, Set<String>> reverse = new HashMap<>();
        m.forEach((state, city) ->
            reverse.computeIfAbsent(city, k -> new TreeSet<>()).add(state));
        System.out.println(reverse.get("BLR"));
        System.out.println(reverse.get("Chandigarh"));
    }
}
```

**Output**

```text
BLR
null
true
[KA]
[HR, PB]
```

**Sir's answer.** BLR appears only as a value, so looking it up as a key returns null. **Extra solution.** Build a reverse index when you need frequent city-to-state searches.

Each city gets a set because Chandigarh belongs to two entries.

TreeSet sorts the codes here.

Update both indexes when data changes.

### The second-maximum interview story

A student described giving two approaches to a second-maximum question.

The interviewer wanted another approach involving two tables.

The recording does not establish the schema or exact SQL requirement.

Sir suggested discussing the approach **before typing**. This gives the interviewer a chance to clarify constraints, offer a hint and see how you work with a team. He joked about what “team player” means outside football.

**Practice response** — “Should duplicate maximum values count twice? For a single array I can track two distinct maxima in one pass. If this involves two tables, could we confirm the join key and whether you want the result per group?”

### Program 10 · Extra practice for the single-array interpretation

```java
class SecondMaximum {
    static Integer second(int[] values) {
        Integer first = null, second = null;
        for (int x : values) {
            if (first == null || x > first) {
                second = first;
                first = x;
            } else if (x < first && (second == null || x > second)) {
                second = x;
            }
        }
        return second;
    }
    public static void main(String[] args) {
        System.out.println(second(new int[]{4, 9, 9, 7}));
        System.out.println(second(new int[]{5, 5}));
        System.out.println(second(new int[]{-8, -2, -5}));
    }
}
```

**Output**

```text
7
null
-5
```

| Read | Largest | Second distinct | Reason |
|---|---|---|---|
| 4 | 4 | null | First candidate |
| 9 | 9 | 4 | Previous maximum moves down |
| 9 | 9 | 4 | Ignore the duplicate |
| 7 | 9 | 7 | Improves second place |

The loop uses **O(n) time and O(1) extra space**. Null means fewer than two distinct numbers. Starting both variables at zero would give misleading results for negative inputs.

## 🌱 9. Closing discussion and the last question

- **Next class.** Sir planned LinkedHashMap, TreeMap and iteration. Students clarified that “tomorrow” meant Monday. Someone asked about the test. Sir joked about sleeping at 3 a.m. and giving everyone an oral test immediately. He said one internet line was down and discussed postponing the prepared test to avoid disconnections.
- **Confidence.** He recalled speakers at the celebration and a businessman friend who spoke confidently despite limited formal education. Practise explaining an idea to a few people. Learn something each day, even outside Java.
- **Spring Boot.** Sir played on the word “boot” and encouraged students to try unfamiliar technology. Maintaining an existing application and building one from scratch give different experience. Describe your own contribution precisely.
- **When stuck.** He compared an unfamiliar question to being asked for directions to an airport. If you cannot recall a detail, say so honestly. Explain what you do know. His hiring percentages and salary stories were motivational anecdotes, with no guaranteed outcome.
- **Practice time.** Sir encouraged students to use the long uninterrupted study time available before full-time work. He used hiccups, a vaccination analogy and a manager's deadline to show ordinary setbacks. A difficult round is a reason to review and try again.

**Final student question — Why does the map print curly braces while lists and sets print square brackets?** Sir explained that it is a display convention. In the standard implementations here, `AbstractMap.toString()` formats entries as `{key=value}` and `AbstractCollection.toString()` formats elements as `[element]`. The punctuation tells you nothing about the bucket layout or ordering guarantee.

## ✅ Revision before your next mock

1. Explain why `add("XYZ")` returns false the second time.
2. Compute the bucket for GJ with capacity 16. Repeat with 32 and explain why a resize can change an index.
3. Predict the previous value, current value and size after two puts for one key.
4. Show how to distinguish a missing key from a stored null.
5. Explain why a hash collision alone cannot overwrite another state's capital.
6. Answer “Have you used it?” and “How does it work?” separately, aloud.

**Run the practice files** — Extract the ZIP, open a terminal in its root and use a JDK 21 installation.

For example, run `java src/CollisionDemo.java`.

Compare the result with `expected/CollisionDemo.txt`.

Each source file runs independently.

**Reference links** · [Java 21 HashMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashMap.html) · [OpenJDK 21 HashMap source](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/HashMap.java) · [HashSet source](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/HashSet.java) · [Object equality contract](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html)

---

[← Previous](59-General-Guidance-Day-60.md) · [Class index](README.md) · [Next →](61-HashMap-LinkedHashMap-and-TreeMap-Day-62.md)
