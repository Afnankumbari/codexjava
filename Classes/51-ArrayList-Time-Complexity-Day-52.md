<a id="lesson-51"></a>

## 51 - ArrayList Time Complexity - Day 52

[← Previous](50-Collections-Framework-and-ArrayList-2-Day-51.md) · [Class index](README.md) · [Next →](52-LinkedList-1-Day-53.md)

**📖 What is time complexity?**

Time complexity describes how the work needed by an operation grows as the input gets larger.

For `ArrayList`, reading an index takes O(1). Removing the first element takes O(n) because later elements shift. Appending takes O(1) on average over many appends.

**💡 Example** — Remove B from A, B, C, D. C moves to index 1 and D moves to index 2. Two elements moved.

# ☕ ArrayList Time Complexity day 52


**The classroom puzzle.** After a student removed Bangalore at index 2, the debugger still showed Delhi at index 4. Did Java skip a shift? No. Two consecutive entries contained Delhi. Program 7 shows how to prove which one moved.

[Complexity basics](#lesson-51-basics) · [City operations](#lesson-51-cities) · [Cost table](#lesson-51-cost) · [Eclipse lab](#lesson-51-debug) · [Interview revision](#lesson-51-revision)

> **Coverage.** These notes follow the available automatic captions through the closing discussion. I checked four screen previews. Full playback buffered and the previews did not reliably show editor text. Programs and diagrams reconstruct the discussion, so exact screen-only details may be missing. Outputs are from Java 21. The 200 printed during the live debugger exercise is distinguished from the normal run.

## 1. 🏙️ Why choose ArrayList?

Sir opened by asking what ArrayList gives us.

Students identified **duplicates**, **insertion order** and **index-based operations**.

Think of a basket with numbered positions.

Adding an element at a specific position changes the positions of later elements.

**Interview definition.** `ArrayList` stores items in an array that can grow. It keeps the order of the items and allows duplicates and null values. You can read an item directly by its index.

### Program 1 · Build Sir’s city list

```java
class CityDemo {
    public static void main(String[] args) {
        java.util.ArrayList<String> cities = new java.util.ArrayList<>();
        String[] input = {"Bangalore", "Mysore", "Hyderabad", "Chennai",
                          "Ahmedabad", "Delhi", "Mumbai"};
        for (String city : input) cities.add(city);
        System.out.println(cities);
        System.out.println("Size = " + cities.size());
        System.out.println(cities.get(2));
    }
}
```

**Output**

```text
[Bangalore, Mysore, Hyderabad, Chennai, Ahmedabad, Delhi, Mumbai]
Size = 7
Hyderabad
```

| Index | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|---|
| City | Bangalore | Mysore | Hyderabad | Chennai | Ahmedabad | Delhi | Mumbai |

1. `ArrayList<String>` restricts ordinary additions to String references or null.
2. The constructor creates an empty list. On the usual OpenJDK 21 default path, the first append allocates room for ten references.
3. Each loop pass appends one city. After seven passes, size is seven. Spare capacity is not part of the list.
4. `get(2)` returns the third city. A valid read needs `0 <= index < size`.

**Student — If I need 100 cities, must I write add 100 times?** Sir’s demonstration added cities individually.

You need 100 entries, but a loop can execute one statement 100 times.

If a collection already exists, `cities.addAll(source)` is another option.

Reserving capacity for 100 creates no city entries.

<a id="lesson-51-basics"></a>
## 2. 🧠 What time complexity measures

A student suggested elapsed time. Sir asked whether taking two seconds would mean “Big Two”. Another student suggested counting operations. That gives us a useful way to reason without depending on the speed of a laptop.

**Time complexity** describes how the amount of work grows with input size. **Big O** expresses an asymptotic upper bound on that growth.

State which input size and operation you mean. A single time measurement cannot establish a complexity class.

### Sir’s box of twenty coloured balls

Imagine twenty distinct balls, one pink. You cannot see inside and set each checked ball aside.

| Situation | Attempts | Growth for n balls |
|---|---:|---|
| Pink comes out first | 1 | Best case O(1) |
| Pink comes out last | 20 | Worst case O(n) |
| Position already known and directly reachable | 1 retrieval | O(1) |

Sir opened the box and asked how quickly someone could pick a red ball. **Clarification** — direct access assumes the location is already known.

Looking around for a colour can still need a search.

This is the same distinction as `get(index)` versus `indexOf(value)`.

### Program 2 · Is there at least one negative number?

Sir changed the requirement from finding negative numbers to answering a yes/no question. That one change decides whether an early exit is correct.

```java
class NegativeDemo {
    static void check(int[] values) {
        int checks = 0;
        for (int value : values) {
            checks++;
            if (value < 0) {
                System.out.println("true, checks = " + checks);
                return;
            }
        }
        System.out.println("false, checks = " + checks);
    }
    public static void main(String[] args) {
        check(new int[]{-4, 8, 2, 9});
        check(new int[]{4, 8, -2, 9});
        check(new int[]{4, 8, 2, -9});
        check(new int[]{4, 8, 2, 9});
        check(new int[]{});
    }
}
```

**Output**

```text
true, checks = 1
true, checks = 3
true, checks = 4
false, checks = 4
false, checks = 0
```

**Dry run for the second input.** Check 4, then 8, then −2. The third comparison answers the question. `return` exits the method before 9. An empty input reaches the final print with zero checks.

- **Any negative?** Stop at the first match. Best case O(1), worst case O(n), extra space O(1).
- **All negatives or their count?** For arbitrary unsorted input, inspect every entry. Time Θ(n).
- **Sir’s interview point.** With 100,000 entries and a negative first, early return avoids 99,999 checks. A negative at the end still takes 100,000 checks. The worst-case class stays linear.

### Program 3 · Extra demonstration of O(log n)

Sir described choosing between two halves of 10,000 records and mentioned balanced search trees. This worked example uses sorted numbers so that each rejected half can safely be discarded.

```java
class HalvingDemo {
    public static void main(String[] args) {
        int low = 1, high = 10000, target = 7500, checks = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            checks++;
            System.out.println(low + ".." + high + " midpoint " + mid);
            if (mid == target) break;
            if (mid < target) low = mid + 1;
            else high = mid - 1;
        }
        System.out.println("Checks = " + checks);
    }
}
```

**Output**

```text
1..10000 midpoint 5000
5001..10000 midpoint 7500
Checks = 2
```

The first comparison removes 1 through 5,000.

The second finds 7,500.

Two checks describe this input.

Worst-case work is logarithmic because each step roughly halves the remaining range.

You cannot apply the same reasoning to an unsorted city list.

<a id="lesson-51-cities"></a>
## 3. ↔️ Remove Chennai and insert Gurgaon

Sir returned to Eclipse and asked who had actually inspected the list in the debugger.

If the Variables view hides its backing array, toggle **Show Logical Structure** off and expand `elementData`.

Use a breakpoint before the operation, then step over it.

### Program 4 · Two experiments with the same starting list

```java
class CityShift {
    public static void main(String[] args) {
        var original = java.util.List.of("Bangalore", "Mysore", "Hyderabad",
                "Chennai", "Ahmedabad", "Delhi", "Mumbai");
        var cities = new java.util.ArrayList<>(original);
        System.out.println("Removed " + cities.remove(3));
        System.out.println(cities);
        cities.add(3, "Gurgaon");
        System.out.println(cities);
        var fresh = new java.util.ArrayList<>(original);
        fresh.add(3, "Gurgaon");
        System.out.println(fresh);
    }
}
```

**Output**

```text
Removed Chennai
[Bangalore, Mysore, Hyderabad, Ahmedabad, Delhi, Mumbai]
[Bangalore, Mysore, Hyderabad, Gurgaon, Ahmedabad, Delhi, Mumbai]
[Bangalore, Mysore, Hyderabad, Gurgaon, Chennai, Ahmedabad, Delhi, Mumbai]
```

| State | Index 3 | Index 4 | Index 5 | Index 6 | Index 7 |
|---|---|---|---|---|---|
| Original | Chennai | Ahmedabad | Delhi | Mumbai | — |
| After remove(3) | Ahmedabad | Delhi | Mumbai | — | — |
| Insert after removal | Gurgaon | Ahmedabad | Delhi | Mumbai | — |
| Insert into fresh original | Gurgaon | Chennai | Ahmedabad | Delhi | Mumbai |

**Why two runs?** The class described Chennai moving to index 4.

That happens when Gurgaon is inserted while Chennai is still present. A previous deletion cannot shift a removed city back into the list.

```mermaid
flowchart TD
    A["Remove index 3 • Chennai"] --> B["Move Ahmedabad from 4 to 3"]
    B --> C["Move Delhi from 5 to 4"]
    C --> D["Move Mumbai from 6 to 5"]
    D --> E["Clear old slot 6 • size becomes 6"]
    style A fill:#fee2e2,color:#7f1d1d
    style E fill:#dcfce7,color:#14532d
```

This shows the logical result of a bulk shift. The list keeps its occupied positions together. Clearing the obsolete final reference avoids retaining an object solely through that unused slot.

**Student — Where is the output?** Sir asked the class to focus on the changed entries and explain the movement first.

The student then correctly described the left shift. A call such as `cities.remove(3)` returns a value silently.

Print the return value or inspect it in the debugger.

## 4. ⚡ Why get(index) is O(1)

Some students initially answered O(n). Sir asked whether Java must read Bangalore and Mysore before reaching Hyderabad. With a valid index it can calculate the position directly.

**Conceptual address formula** — first slot address + index × slot width.

| Model | First slot | Index | Width assumed | Slot address |
|---|---:|---:|---:|---:|
| Array A | 1,000 | 2 | 4 | 1,008 |
| Array B | 5,000 | 246 | 4 | 5,984 |
| Array B with wider slots | 5,000 | 246 | 8 | 6,968 |

Sir joked that if every array began at 1,000, where would the second array go? These numbers are teaching examples. Index 246 is the 247th element. The example assumes that many entries exist.

```mermaid
flowchart LR
    L["ArrayList • size 7"] --> A["Backing Object array"]
    A --> B["Slot 2 • reference"]
    A --> C["Slot 3 • reference"]
    B --> H["Hyderabad string"]
    C --> M["Chennai string"]
    style B fill:#dbeafe,color:#172554
```

**Memory clarification.** Think of adjacent, equal-width slots.

ArrayList stores references.

The strings themselves can live elsewhere and have different lengths.

The JVM decides reference width.

Java does not promise those illustrative physical addresses.

### Program 5 · Known index versus unknown position

```java
class LookupDemo {
    public static void main(String[] args) {
        var cities = new java.util.ArrayList<>(java.util.List.of(
                "Bangalore", "Mysore", "Hyderabad", "Chennai"));
        System.out.println(cities.get(2));
        for (String target : new String[]{"Hyderabad", "Delhi"}) {
            int checks = 0;
            for (String city : cities) {
                checks++;
                if (city.equals(target)) break;
            }
            System.out.println(target + " index " + cities.indexOf(target)
                    + ", manual checks " + checks);
        }
    }
}
```

**Output**

```text
Hyderabad
Hyderabad index 2, manual checks 3
Delhi index -1, manual checks 4
```

The manual loop counts three comparisons for Hyderabad and four for missing Delhi.

The separate `indexOf` call verifies the result.

Returning −1 means the value was absent.

Calling `get(2)` needs no value comparisons.

**Sir’s book analogy.** In a 1,000-page book, you could scan pages until finding a word on page 510.

Once an index gives you page 510, you can go straight there.

Sir connected this to database full scans.

The analogy illustrates avoiding a scan. A database index lookup has its own cost.

**When should you choose ArrayList?** Frequent reads at arbitrary known positions, such as entries 2,000, 2,023 and 256 in a large report.

The distance between two requested positions does not change the indexed lookup complexity.

**Interview advice.** Sir recalled an interviewer asking a candidate to close their eyes and explain an answer after noticing delays.

The candidate explained it well independently.

Practise saying why an operation has its cost without reading a prepared response.

Be ready to explain when you would avoid ArrayList as well.

<a id="lesson-51-cost"></a>
## 5. 📊 Insertion and deletion costs

Sir used seven letters and inserted X at index 2. “Middle” meant an interior position, not necessarily the exact centre.

### Program 6 · Count the moved references

```java
class ShiftCount {
    public static void main(String[] args) {
        for (int i : new int[]{2, 7, 0}) {
            var list = new java.util.ArrayList<String>(10);
            java.util.Collections.addAll(list, "A", "B", "C", "D", "E", "F", "G");
            int moves = list.size() - i;
            list.add(i, "X");
            System.out.println(list + " shifts " + moves);
            int back = list.size() - i - 1;
            list.remove(i);
            System.out.println("Restored " + list + " shifts " + back);
        }
    }
}
```

**Output**

```text
[A, B, X, C, D, E, F, G] shifts 5
Restored [A, B, C, D, E, F, G] shifts 5
[A, B, C, D, E, F, G, X] shifts 0
Restored [A, B, C, D, E, F, G] shifts 0
[X, A, B, C, D, E, F, G] shifts 7
Restored [A, B, C, D, E, F, G] shifts 7
```

The program calculates the number of references that must change positions. It reserves ten slots to isolate shifting from resizing.

| Before insertion | A | B | C | D | E | F | G | Free |
|---|---|---|---|---|---|---|---|---|
| Index | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
| After insertion | A | B | X | C | D | E | F | G |

C through G move one position right. **Five** is the exact shift count for this input.

For a list of size n, inserting at index 2 shifts n − 2 references.

With 70 entries that becomes 68.

With 700 it becomes 698.

The growth is linear.

### Interview cheat sheet

Let n be the size **before** the operation and i a valid index. Assume constant-cost element comparison.

| Operation | Work | Complexity |
|---|---|---|
| `size()` | Read stored count | O(1) |
| `get(i)` or `set(i,x)` | Access one slot | O(1) |
| `contains(x)` or `indexOf(x)` | Search for a match | Best O(1), worst O(n) |
| `add(x)` | Append, occasionally grow | Amortized O(1), worst O(n) |
| `add(i,x)` | Shift n − i references, possibly grow | Worst O(n) |
| `remove(i)` | Shift n − i − 1 references | O(1) at end, worst O(n) |
| `remove(value)` | Search, then shift if found | Worst O(n) |
| Traverse all entries | Visit n elements | O(n) |

**Correction to the end-insertion shortcut.** No shifting is needed at the end. A full backing array can still trigger a copy. **Amortized O(1)** means a sequence of n ordinary appends takes O(n) total work even though some individual appends cost O(n).

**Extra follow-up.** Removing the first item repeatedly costs (n − 1) + (n − 2) + … + 1 shifts.

That is n(n − 1)/2, or Θ(n²).

For a queue with frequent removal at the front, consider ArrayDeque.

Sir introduced LinkedList as the next class topic.

<a id="lesson-51-debug"></a>
## 6. 🟡 Debugging lab · Why Delhi stayed yellow-free

Sir gave the class five minutes to insert and delete at the beginning and end, then asked learners to share their debugger.

One learner had two Delhi entries.

Below, tags distinguish the two occurrences so the movement is visible.

The second position is illustrative because its spoken label was unclear.

### Program 7 · Reproduce the duplicate-Delhi puzzle

```java
class DelhiDemo {
    public static void main(String[] args) {
        for (boolean tagged : new boolean[]{false, true}) {
            var cities = new java.util.ArrayList<>(java.util.List.of(
                    "Gurgaon", "Pune", "Bangalore", "BTM",
                    tagged ? "Delhi-A" : "Delhi",
                    tagged ? "Delhi-B" : "Delhi"));
            System.out.println("Before " + cities);
            cities.remove(2);
            System.out.println("After  " + cities);
        }
    }
}
```

**Output**

```text
Before [Gurgaon, Pune, Bangalore, BTM, Delhi, Delhi]
After  [Gurgaon, Pune, BTM, Delhi, Delhi]
Before [Gurgaon, Pune, Bangalore, BTM, Delhi-A, Delhi-B]
After  [Gurgaon, Pune, BTM, Delhi-A, Delhi-B]
```

| Index | Before | After | What changed? |
|---|---|---|---|
| 2 | Bangalore | BTM | BTM moved from 3 |
| 3 | BTM | Delhi-A | First Delhi moved from 4 |
| 4 | Delhi-A | Delhi-B | Second Delhi moved from 5 |
| 5 | Delhi-B | Outside logical size | Old final slot cleared |

**Student — Why was index 4 not highlighted?** The displayed value was Delhi both before and after.

With repeated string literals even the stored reference may be identical. A debugger highlight is not a complete record of every write.

Sir asked the student to annotate the original indexes, then compare them after deletion.

### Eclipse checklist from the screen shares

1. Give variables meaningful names. Save the file and end any stale debug launches with the red stop button.
2. Put a breakpoint on `cities.remove(2)`. Start **Debug As → Java Application**.
3. Inspect the list in Variables. Turn off logical structure to see backing storage where available.
4. Use **F6** to step over the removal. Compare indexes 2 to 5 and size. Run the tagged version.
5. Use **F8** to resume to the next breakpoint or finish. Laptop keyboards may need Fn with the function key.

Sir asked classmates to let each learner operate the debugger independently. He joked that “next” meant the next student should show, not leave the room. His practical point was that following debugging instructions is a workplace skill.

## 7. 🔎 What does modCount do?

Sir compared it to leaving a mouse in a particular position beside a laptop in a PG. If the mouse moves, you suspect someone touched the setup. An iterator can similarly notice a change to the list.

**Interview definition.** In ArrayList, `modCount` is an inherited internal counter used to track structural modifications.

An iterator keeps an expected count. A mismatch during a checked operation can cause `ConcurrentModificationException`.

### Program 8 · Extra demonstration of the mechanism Sir previewed

```java
class CounterDemo extends java.util.ArrayList<String> {
    public static void main(String[] args) {
        CounterDemo list = new CounterDemo();
        list.add("A");
        list.add("B");
        System.out.println("After adds " + list.modCount);
        var it = list.iterator();
        list.set(0, "X");
        System.out.println("After set " + list.modCount + " first " + it.next());
        list.remove(1);
        System.out.println("After remove " + list.modCount);
        try { it.next(); }
        catch (java.util.ConcurrentModificationException ex) {
            System.out.println("Iterator detected structural change");
        }
    }
}
```

**Output**

```text
After adds 2
After set 2 first X
After remove 3
Iterator detected structural change
```

The subclass exposes the protected counter for this experiment.

The two adds increment it.

Replacing A with X keeps the structure intact.

Removing B changes the structure behind the iterator.

Its next check detects the mismatch.

**Clarifications.** This is not a count of every value change.

Different collections may use different mechanisms.

Fail-fast detection is best effort and can occur in one thread.

It is not a thread-safety guarantee.

Sir reserved the full iterator discussion for later.

## 8. 🛠️ Change a variable during execution

### Program 9 · Sir’s amount exercise

```java
class AmountDemo {
    public static void main(String[] args) {
        int amount = 100;
        System.out.println("Inspect amount now");
        System.out.println(amount);
    }
}
```

**Output**

```text
Inspect amount now
100
```

**Reproduce the class result in Eclipse**

1. Set a breakpoint on the first print statement. The assignment must already have executed.
2. Start debugging. In Variables select `amount`, double-click its value or use **Change Value**, enter 200 and confirm.
3. Hover over amount to verify the new value. Resume with F8. The final print should now show **200**.
4. Run normally again. The source still initializes amount to **100**. Editing a live variable affects that execution only.

Sir called this a little magic trick, then explained why it matters. A bug might appear only for a merchant whose amount exceeds 10,000. A test case with a retail user and 1,000 would miss it.

### Program 10 · Extra local test of the two conditions

```java
class ScenarioDemo {
    public static void main(String[] args) {
        for (String type : new String[]{"RETAIL", "MERCHANT"}) {
            for (int amount : new int[]{1000, 10000, 15000}) {
                boolean match = type.equals("MERCHANT") && amount > 10000;
                System.out.println(type + " " + amount + " " + match);
            }
        }
    }
}
```

**Output**

```text
RETAIL 1000 false
RETAIL 10000 false
RETAIL 15000 false
MERCHANT 1000 false
MERCHANT 10000 false
MERCHANT 15000 true
```

The ₹10,000 boundary is false because the condition uses `>`.

Changing the amount alone for a retail user is insufficient.

Only the merchant at 15,000 reaches the branch.

This local exercise uses fictional data and performs no transaction.

**Practice tip.** Pause before the condition is evaluated.

If you change a variable after an earlier check has already run, that decision will not be recomputed automatically.

Reproduce the result later with an automated test.

<a id="lesson-51-revision"></a>
## 9. 🎯 Interview revision

**When would you use ArrayList?**  
I use it when I need an ordered sequence that permits duplicates, frequent reads by index and efficient appends. The backing array lets me access a known position in constant time.

**When would you reconsider it?**  
When my dominant operation is repeatedly inserting or deleting near the front of a large list. Preserving order needs moving the remaining references.

**Why can deleting an item take linear time if finding its index is constant time?**  
Locating the slot and closing the gap are separate operations. Deleting index 0 from 1,000 entries needs moving 999 references.

**Why does get(200) cost the same order as get(2)?**  
With valid indexes, both use a bounds check and direct slot access. The list does not visit each earlier entry.

**What is the difference between set and add at an index?**  
Set replaces an existing entry and preserves size. Add inserts and increases size. Inserting at size is valid, while setting at size is invalid.

### Self-test

| Question | Answer |
|---|---|
| Size 12, insert at index 4 | 8 shifts, new size 13 |
| Size 12, remove index 4 | 7 shifts, new size 11 |
| Size 12, remove index 11 | Zero shifts |
| First negative at index 8 | 9 checks with early exit |
| No negatives in 100,000 entries | 100,000 checks |
| Need the third city | `get(2)` |
| Need the first occurrence of Delhi | `indexOf("Delhi")` |

### Compiler exercises and running the ZIP

Compile all files in `src` using JDK 21 and `javac *.java`. Run `java CityShift`, `java DelhiDemo` or another class. In Eclipse import just `src` into a Java project. Compare the console with `expected`. The following files in `compiler-lab` deliberately fail. Compile them separately.

**Lab 1** — Array indexing syntax on a list. Replace `cities[2]` with `cities.get(2)`.

```text
class Lab1 { String read(java.util.ArrayList<String> cities) { return cities[2]; } }
```

**Lab 2** — Indexed insertion returns void. Call add first and print the list on a separate line.

```text
class Lab2 { void insert(java.util.ArrayList<String> cities) { System.out.println(cities.add(0, "Delhi")); } }
```

**Last reminder from class.** Understand movement before looking at output. Try the debugger yourself. The next topic is LinkedList.

[Java 21 ArrayList API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html) · [AbstractList.modCount](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/AbstractList.html#modCount)

---

[← Previous](50-Collections-Framework-and-ArrayList-2-Day-51.md) · [Class index](README.md) · [Next →](52-LinkedList-1-Day-53.md)
