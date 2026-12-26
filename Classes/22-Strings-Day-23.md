<a id="lesson-22"></a>

## 22 - Strings - Day 23

[← Previous](21-Switch-Statement-Day-22.md) · [Class index](README.md) · [Next →](23-String-Objects-and-Concatenation-Day-24.md)

**📖 What is a String?**

A `String` is an object that stores text. Its contents cannot change after creation. This is called **immutability**.

A variable can still point to a different string. Use `equals()` to compare text and `==` to compare references.

**💡 Example** — If `s` holds `"Java"`, calling `s.concat(" SE")` alone leaves `s` unchanged. Assign the result to keep it.

# ☕ String day 23


**Core Java · Kodewala · Day 23**

If two variables both print `Hello`, can Java still say they are different? **Yes.** One question asks what the text says.

The other asks which object each variable points to.

The two declarations on the class slide let us test both questions.

> **Source note** — The first section covers the visible class slide. YouTube had no transcript available, so the full spoken discussion, student questions and order of all demonstrations could not be verified. The runnable programs, diagrams, interview questions and exercises below are additional study material.

## 📚 Study guide

| Section | What you should be able to explain |
|---|---|
| [Class slide](#class-slide) | Define immutability and write both declarations |
| [Objects and references](#objects-and-references) | Draw the pool and count distinct objects |
| [Immutability](#immutability) | Trace a discarded result, reassignment and a method call |
| [Comparison](#comparison) | Predict `==`, `equals`, `intern` and concatenation results |
| [Working with text](#working-with-text) | Handle missing input, indexes, searches and replacements |
| [Mutable text](#mutable-text) | Choose between String, StringBuilder and StringBuffer |
| [Backend practice](#backend-practice) | Process a membership plan and diagnose a failed lookup |
| [Interview revision](#interview-revision) | Solve output questions and explain common mistakes |

## Class slide

### 🟢 What does immutable mean?

**Immutable** means an object's state cannot change after construction.

For a Java `String`, its sequence of characters stays fixed for the lifetime of that object.

When you request different text, the result is a different string object.

The original keeps its value.

### 🟢 How do we create String objects?

The slide shows these two declarations.

| Form | Code shown in class | How to read it |
|---|---|---|
| String literal | `String s = "Hello";` | Assign a reference to the literal |
| Constructor | `String s2 = new String("Hello");` | Construct a separate String using the literal as input |

**Question to keep in mind** — If the second form creates a separate object, does that make its characters editable?

Both objects are instances of the same immutable class.

The creation method affects identity.

It does not change the rules for editing text.

---

## Objects and references

**🔵 Additional explanations and practice begin here.** Each numbered example runs independently.

In Eclipse, create a class with the name shown, paste the entire code block and choose **Run As → Java Application**.

From a terminal with JDK 21, save the first block as `HelloDemo.java` and run `java HelloDemo.java`.

Repeat with each class name.

### 1. What is a String?

**Interview definition** — `java.lang.String` is a final class that represents an immutable sequence of UTF-16 code units. A variable of type `String` holds a reference to a String object or the special value `null`.

| Term | Meaning | Example |
|---|---|---|
| Class | Defines a type and its operations | `String` |
| Object | An instance of a class | The object representing `"Hello"` |
| Reference | A value that lets Java access an object | The value stored in `s` |
| Literal | A value written directly in source code | `"Hello"` |
| Constructor | Initializes a newly created instance | `new String("Hello")` |
| Alias | A second reference to the same object | `String copy = s;` |

A single letter can be written two ways. `char grade = 'A';` stores a primitive UTF-16 code unit. `String grade = "A";` stores a reference and supports calls such as `grade.length()`. The empty string `""` is valid. An empty character literal `''` is invalid.

### 🧪 Program 1 · Run the two class declarations

```java
class HelloDemo {
    public static void main(String[] args) {
        String s = "Hello";
        String s2 = new String("Hello");
        System.out.println(s);
        System.out.println(s2);
        System.out.println(s == s2);
        System.out.println(s.equals(s2));
    }
}
```

**Output**

```text
Hello
Hello
false
true
```

**Line-by-line dry run**

1. `main` begins. The local variable `s` receives the reference for the literal `"Hello"`.
2. Java evaluates the constructor argument `"Hello"`. It denotes the same literal object as before.
3. `new String(...)` creates a distinct instance with equal text. Its reference goes into `s2`.
4. Each of the first two print calls displays the text. Neither line reveals object identity.
5. `s == s2` checks whether both variables point to one object. There are two, so it prints `false`.
6. `s.equals(s2)` compares the contents. Every character matches, so it prints `true`.

### 2. String Constant Pool and heap

The **String Constant Pool (SCP)** is the common classroom name for the JVM's mechanism for sharing a canonical String instance for equal interned text. **Canonical** means the single shared representative of that value in the pool.

Think of the pool as a lookup table. Its entries refer to String objects on the heap. Drawing a separate pool box helps explain sharing. It does not imply that pooled strings live outside the heap.

### 🧪 Program 2 · Five variables, how many String objects?

```java
class PoolDemo {
    public static void main(String[] args) {
        String a = "Kodewala";
        String b = "Kodewala";
        String c = new String("Kodewala");
        String d = new String("Kodewala");
        String e = c;
        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(c == d);
        System.out.println(c == e);
        System.out.println(a.equals(d));
    }
}
```

**Output**

```text
true
false
false
true
true
```

```mermaid
flowchart TD
    subgraph F["Local references in main"]
      A["a"] 
      B["b"]
      C["c"]
      D["d"]
      E["e"]
    end
    subgraph H["String objects on the heap"]
      P["S1 · Kodewala · interned"]
      Q["S2 · Kodewala"]
      R["S3 · Kodewala"]
    end
    A --> P
    B --> P
    C --> Q
    E --> Q
    D --> R
    style P fill:#dcfce7,stroke:#15803d,color:#14532d
    style Q fill:#dbeafe,stroke:#2563eb,color:#172554
    style R fill:#fef3c7,stroke:#d97706,color:#78350f
```

| Statement | Reference after execution | Distinct String objects referenced so far |
|---|---|---|
| `String a = "Kodewala";` | a → S1 | 1 |
| `String b = "Kodewala";` | b → S1 | 1 |
| First `new` | c → S2 | 2 |
| Second `new` | d → S3 | 3 |
| `String e = c;` | e → S2 | 3 |

**Answer** — Five variables refer to three distinct String objects representing one text value. S1, S2 and S3 are teaching labels. They are not addresses printed by Java.

**Interview trap** — How many objects does `new String("Hello")` create? The constructor expression creates one fresh String. The literal also denotes a pooled String which may already exist. If you count both distinct objects involved, the answer is two. If you count fresh String instances created by `new` each time the expression executes, the answer is one. State what you are counting.

### 🧪 Program 3 · Build a String from an editable array

```java
class ArrayDemo {
    public static void main(String[] args) {
        char[] letters = {'J', 'a', 'v', 'a'};
        String language = new String(letters);
        letters[0] = 'L';
        System.out.println(letters);
        System.out.println(language);
        char[] copy = language.toCharArray();
        copy[3] = 'o';
        System.out.println(copy);
        System.out.println(language);
    }
}
```

**Output**

```text
Lava
Java
Javo
Java
```

The constructor captures the original sequence. Editing `letters[0]` changes the array to `Lava`. Calling `toCharArray()` produces a separate editable array. That second edit also leaves `language` unchanged. This illustrates **defensive copying**, a way to prevent outside code from changing an object's state through a shared mutable array.

## Immutability

### 🧪 Program 4 · Why did concat appear to do nothing?

```java
class ConcatDemo {
    public static void main(String[] args) {
        String s = "Hello";
        String original = s;
        s.concat(" Java");
        System.out.println(s);
        String result = s.concat(" Java");
        System.out.println(result);
        System.out.println(s);
        s = result;
        System.out.println(s);
        System.out.println(original);
    }
}
```

**Output**

```text
Hello
Hello Java
Hello
Hello Java
Hello
```

| Step | `s` | `original` | `result` | What happened? |
|---|---|---|---|---|
| Save an alias | Hello | Hello | — | Both variables refer to the same original |
| Ignore `concat` | Hello | Hello | — | The returned value is discarded |
| Store `concat` | Hello | Hello | Hello Java | The new text is available through `result` |
| Assign `s = result` | Hello Java | Hello | Hello Java | Only the reference held by `s` changes |

```mermaid
flowchart TD
    A["s and original refer to Hello"] --> B["Call concat with a suffix"]
    B --> C{"Keep the return value?"}
    C -->|No| D["s still refers to Hello"]
    C -->|Yes| E["result refers to Hello Java"]
    E --> F["Assign result to s"]
    F --> G["s and result refer to Hello Java"]
    F --> H["original still refers to Hello"]
    style D fill:#fef3c7,color:#78350f
    style G fill:#dbeafe,color:#172554
    style H fill:#dcfce7,color:#14532d
```

**Garbage collection** — If a result becomes unreachable, the JVM may reclaim its storage later.

Reassigning a variable never guarantees immediate collection.

Here `original` still gives us access to the initial string.

### 🧪 Program 5 · Does every String method create a new object?

```java
class NoChange {
    public static void main(String[] args) {
        String s = "Hello";
        System.out.println(s == s.concat(""));
        System.out.println(s == s.replace('z', 'x'));
        System.out.println(s == s.replace('H', 'Y'));
        System.out.println(s);
    }
}
```

**Output**

```text
true
true
false
Hello
```

- Appending an empty string returns the receiver itself.
- The character `z` does not occur, so this `replace(char, char)` call returns the original reference.
- Replacing `H` produces `Yello`. Different text needs a different object.
- **Precise rule** — Immutability guarantees stable contents. A method can reuse an existing object when its contract permits that.

### 3. How is final different from immutable?

| Declaration | Can the variable be reassigned? | Can the referenced text be edited in place? |
|---|---|---|
| `String s = "Hi";` | Yes | No |
| `final String s = "Hi";` | No | No |
| `StringBuilder b = new StringBuilder("Hi");` | Yes | Yes |
| `final StringBuilder b = new StringBuilder("Hi");` | No | Yes |

A **final variable** can be assigned only once. A **final class** cannot be subclassed.

An **immutable object** preserves its state. A final class can still contain fields that its methods change.

String protects its internal data and exposes no operation that edits its characters in place.

### 🧪 Program 6 · Passing a String to a method

```java
class MethodDemo {
    static String addPlan(String name) {
        name = name.concat(" - Premium");
        System.out.println("Inside = " + name);
        return name;
    }

    public static void main(String[] args) {
        String user = "Afnan";
        String label = addPlan(user);
        System.out.println("Caller = " + user);
        System.out.println("Returned = " + label);
    }
}
```

**Output**

```text
Inside = Afnan - Premium
Caller = Afnan
Returned = Afnan - Premium
```

Java uses **pass by value**.

For an object argument, the parameter receives a copy of the reference.

At entry, `user` and `name` point to the same String.

The assignment inside `addPlan` changes the local parameter.

Returning that new reference allows `label` to keep the result.

To update the caller's variable, write `user = addPlan(user);`.

## Comparison

### 4. Which comparison should I use?

| Expression | Question it answers | Practical use |
|---|---|---|
| `a == b` | Are these the same reference, including two nulls? | Studying identity |
| `a.equals(b)` | Do both Strings contain exactly the same sequence? | Matching a known value |
| `Objects.equals(a, b)` | Are the values equal, handling null on either side? | Comparing optional fields |
| `a.equalsIgnoreCase(b)` | Do the strings match ignoring case differences? | Simple case-insensitive labels |
| `a.compareTo(b)` | Which comes first in UTF-16 lexicographic order? | Natural String ordering |

### 🧪 Program 7 · Why a comparison passes locally and fails with input

```java
class CompareDemo {
    public static void main(String[] args) {
        String expected = "premium";
        String typed = new String("premium");
        String upper = "PREMIUM";
        System.out.println(expected == typed);
        System.out.println(expected.equals(typed));
        System.out.println(expected.equals(upper));
        System.out.println(expected.equalsIgnoreCase(upper));
        System.out.println("Java".compareTo("Kava"));
        System.out.println("Java".compareTo("Java"));
    }
}
```

**Output**

```text
false
true
false
true
-1
0
```

Here `new String` deliberately simulates receiving equal text in a separate object.

Hardcoded literals may share identity and hide a bug in `==`. A form field or database result can contain exactly the text you want in a different object.

**How compareTo works** — The first different code units are `J` (74) and `K` (75). Their difference is −1. In general, check for a negative value, zero or a positive value. For example, `"A".compareTo("Z")` returns −25. When one word is a prefix of another, the shorter one sorts first.

### 🧪 Program 8 · The role of intern()

**Interning** means obtaining a canonical String reference for a text value.

If equal text is already in the pool, `intern()` returns that reference.

Otherwise, the receiver becomes the pooled representative.

```java
class InternDemo {
    public static void main(String[] args) {
        String literal = "Java";
        String other = new String("Java");
        other.intern();
        System.out.println(other == literal);
        String pooled = other.intern();
        System.out.println(pooled == literal);
        System.out.println(other == pooled);
        System.out.println(other.equals(pooled));
    }
}
```

**Output**

```text
false
true
false
true
```

The first call discards the reference returned by `intern()`.

It cannot rewrite the variable `other`.

The second call stores the returned reference in `pooled`.

Now `literal` and `pooled` point to the same object.

For ordinary text comparisons, use `equals` directly.

### 🧪 Program 9 · Literal concatenation and runtime concatenation

```java
class FoldingDemo {
    public static void main(String[] args) {
        String a = "Java";
        String b = "Ja" + "va";
        String part = "Ja";
        String c = part + "va";
        final String fixed = "Ja";
        String d = fixed + "va";
        final String created = new String("Ja");
        String e = created + "va";
        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(a == d);
        System.out.println(a == e);
        System.out.println(a.equals(e));
    }
}
```

**Output**

```text
true
false
true
false
true
```

**Constant folding** means evaluating a constant expression during compilation. Constant String expressions are interned.

| Expression | When evaluated | Why |
|---|---|---|
| `"Ja" + "va"` | Compile time | Both operands are literals |
| `part + "va"` | Runtime | `part` is an ordinary variable |
| `fixed + "va"` | Compile time | `fixed` is final and initialized by a constant expression |
| `created + "va"` | Runtime | A constructor call is not a constant expression |

Even if you never change `part`, that alone does not make it a Java constant variable. Also notice that `final` on `created` prevents reassignment while its initializer still runs at runtime.

### 🧪 Program 10 · Why does 10 + 20 sometimes print 1020?

```java
class PlusDemo {
    public static void main(String[] args) {
        System.out.println(10 + 20 + " tickets");
        System.out.println("Tickets = " + 10 + 20);
        System.out.println("Tickets = " + (10 + 20));
        System.out.println('A' + 'B');
        System.out.println("" + 'A' + 'B');
    }
}
```

**Output**

```text
30 tickets
Tickets = 1020
Tickets = 30
131
AB
```

Read a chain of `+` operators from left to right, respecting parentheses.

The first expression starts with numeric addition.

The second starts with text, so `10` and then `20` are appended as digits.

Parentheses force addition first in the third line.

Two `char` values promote to integers for arithmetic, giving `65 + 66`.

An initial empty String makes the last expression concatenate from the first operation.

## Working with text

### 🧪 Program 11 · null, empty, blank and the word null

```java
import java.util.Objects;

class MissingDemo {
    public static void main(String[] args) {
        String missing = null;
        String empty = "";
        String spaces = "   ";
        System.out.println(Objects.equals(missing, null));
        System.out.println("null".equals(missing));
        System.out.println(empty.isEmpty());
        System.out.println(empty.isBlank());
        System.out.println(spaces.isEmpty());
        System.out.println(spaces.isBlank());
        System.out.println(missing == null || missing.isBlank());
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
true
true
```

| Value | Object present? | `length()` | `isEmpty()` | `isBlank()` |
|---|---|---|---|---|
| `null` | No | Throws | Throws | Throws |
| `""` | Yes | 0 | true | true |
| `"   "` | Yes | 3 | false | true |
| `"null"` | Yes | 4 | false | false |

Calling an instance method on a null reference throws `NullPointerException`.

The last line is safe because logical OR short-circuits.

If the left condition is true, Java skips the right condition.

Reversing the checks would call `isBlank()` too early.

### 🧪 Program 12 · Extract the course and day

```java
class IndexDemo {
    public static void main(String[] args) {
        String title = "String day 23";
        int first = title.indexOf(' ');
        int last = title.lastIndexOf(' ');
        System.out.println(title.length());
        System.out.println(title.charAt(0));
        System.out.println(first);
        System.out.println(last);
        System.out.println(title.substring(0, first));
        System.out.println(title.substring(first + 1, last));
        System.out.println(title.substring(last + 1));
        System.out.println(title.indexOf("Java"));
    }
}
```

**Output**

```text
13
S
6
10
String
day
23
-1
```

| Index | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Character | S | t | r | i | n | g | space | d | a | y | space | 2 | 3 |

- `substring(0, 6)` includes index 0 and stops before index 6. The returned length is `6 - 0`.
- `substring(7, 10)` extracts indexes 7, 8 and 9. Adding one to the first space skips it.
- `substring(11)` reads to the end. `substring(13)` returns an empty String, but `charAt(13)` is out of bounds.
- `indexOf` returns −1 for a missing match. Check this before using an index from input. Adding 1 to −1 silently produces 0, which can make a missing separator look valid.

### 🧪 Program 13 · Clean a course name and split a file name

```java
import java.util.Arrays;
import java.util.Locale;

class CleanDemo {
    public static void main(String[] args) {
        String raw = "  Core   JAVA  ";
        String clean = raw.strip().replaceAll("\\s+", " ");
        System.out.println("[" + raw + "]");
        System.out.println("[" + clean + "]");
        System.out.println(clean.toLowerCase(Locale.ROOT));
        System.out.println(clean.replace("JAVA", "Java"));
        System.out.println(Arrays.toString("Day23.notes.md".split("\\.")));
        System.out.println(Arrays.toString("A,B,".split(",", -1)));
    }
}
```

**Output**

```text
[  Core   JAVA  ]
[Core JAVA]
core java
Core Java
[Day23, notes, md]
[A, B, ]
```

| Method | Behaviour | Mistake to avoid |
|---|---|---|
| `strip()` | Removes leading and trailing Java whitespace | Expecting it to collapse internal spaces |
| `trim()` | Removes edge characters with values up to U+0020 | Assuming it handles all Unicode whitespace |
| `replace` | Replaces literal matches | Using a regex when plain text is enough |
| `replaceAll` | Uses a regular expression | Forgetting Java's string escaping |
| `split` | Divides text around regex matches | Using `"."` for a literal dot |
| `toLowerCase(Locale.ROOT)` | Applies locale-neutral lowercasing | Depending on the machine's default locale for program labels |

In `"\\s+"`, Java turns the doubled backslash into one backslash for the regex engine. The pattern matches a run of whitespace. In `"\\."`, the backslash gives the dot its literal meaning. The negative limit in the last line preserves the empty field after the final comma.

### 🧪 Program 14 · Why can one emoji occupy two indexes?

```java
class UnicodeDemo {
    public static void main(String[] args) {
        String text = "A😀B";
        System.out.println(text.length());
        System.out.println(text.codePointCount(0, text.length()));
        int start = text.offsetByCodePoints(0, 1);
        int end = text.offsetByCodePoints(start, 1);
        System.out.println(text.substring(start, end));
    }
}
```

**Output**

```text
4
3
😀
```

`A` uses one UTF-16 code unit, `😀` uses two and `B` uses one. The emoji occupies indexes 1 and 2 together. `charAt(1)` gives only the first half of that pair. The code uses boundaries 1 and 3 to extract it intact. Even a code point count can differ from what a reader sees because some displayed symbols combine multiple code points.

## Mutable text

### 🧪 Program 15 · Edit a builder and preserve a snapshot

```java
class BuilderDemo {
    public static void main(String[] args) {
        final StringBuilder plan = new StringBuilder("Free");
        StringBuilder alias = plan;
        String snapshot = plan.toString();
        alias.replace(0, 4, "Premium");
        plan.append(" plan");
        System.out.println(snapshot);
        System.out.println(plan);
        System.out.println(alias);
        System.out.println(plan == alias);
    }
}
```

**Output**

```text
Free
Premium plan
Premium plan
true
```

Both references reach the same mutable builder.

The replacement through `alias` is visible through `plan`.

The append through `plan` is visible through `alias`.

The String returned earlier by `toString()` retains the old text.

| Feature | String | StringBuilder | StringBuffer |
|---|---|---|---|
| Contents | Immutable | Mutable | Mutable |
| Append operation | Keep the returned String | Updates builder | Updates buffer |
| Sharing | Contents stay stable | Coordinate concurrent edits yourself | Individual operations are synchronized |
| Text equality | `equals` compares contents | Convert to String for text comparison | Convert to String for text comparison |
| Typical choice | Names, keys, returned values | Building a message in a loop | Shared buffer needing synchronized methods |

**Performance example** — Appending one character at a time with `s = s + ch` can repeatedly copy prefixes of length 1, 2, 3 and so on. The total copied work can grow quadratically. A builder grows its storage as needed, making a sequence of appends typically linear in the final length. For one readable expression such as `first + " " + last`, ordinary concatenation is fine.

**Concurrency detail** — If you check the length and then append in a second call, another thread can act between the calls.

Synchronization of individual StringBuffer methods alone cannot make that two-step decision atomic.

## Backend practice

### 🧪 Program 16 · Turn messy signup input into a plan

**Requirement** — A signup form accepts Free, Basic and Premium.

Users may type extra spaces or mix upper and lower case.

Missing or blank input selects Free.

Unrecognized values must be reported so a typo never silently selects a plan.

```java
import java.util.Locale;

class SignupDemo {
    static String selectPlan(String input) {
        if (input == null || input.isBlank()) {
            return "Free";
        }
        String key = input.strip().toLowerCase(Locale.ROOT);
        return switch (key) {
            case "free" -> "Free";
            case "basic" -> "Basic";
            case "premium" -> "Premium";
            default -> "Unknown plan";
        };
    }

    public static void main(String[] args) {
        String[] inputs = {null, "   ", " BASIC ", "PreMium", "pro"};
        for (String input : inputs) {
            System.out.println("[" + input + "] -> " + selectPlan(input));
        }
    }
}
```

**Output**

```text
[null] -> Free
[   ] -> Free
[ BASIC ] -> Basic
[PreMium] -> Premium
[pro] -> Unknown plan
```

```mermaid
flowchart TD
    A["Receive input"] --> B{"Missing or blank?"}
    B -->|Yes| C["Return Free"]
    B -->|No| D["Strip outer whitespace"]
    D --> E["Lowercase with Locale.ROOT"]
    E --> F{"Recognized plan?"}
    F -->|Yes| G["Return standard display name"]
    F -->|No| H["Return Unknown plan"]
    style C fill:#dcfce7,color:#14532d
    style G fill:#dcfce7,color:#14532d
    style H fill:#fee2e2,color:#7f1d1d
```

**Dry run for `" BASIC "`**

1. The input exists and contains letters, so the first condition is false.
2. `strip()` produces `"BASIC"`. Lowercasing produces `"basic"`.
3. The switch compares String contents and matches `case "basic"`.
4. The method returns `"Basic"`. The caller still holds the spaces and uppercase letters, as the brackets in the output show.

**Why keep two values?** The original input is useful when showing what the user typed.

The normalized key is useful for matching.

Keeping these purposes separate also helps you decide when normalization would be wrong. A person's name may need its original capitalization.

### 🧪 Program 17 · Why Strings work well as map keys

```java
import java.util.HashMap;
import java.util.Map;

class LookupDemo {
    public static void main(String[] args) {
        Map<String, Integer> seats = new HashMap<>();
        String course = "Java";
        seats.put(course, 30);
        course = course.concat(" Backend");
        System.out.println(course);
        System.out.println(seats.get(course));
        System.out.println(seats.get(new String("Java")));
        System.out.println(seats.size());
    }
}
```

**Output**

```text
Java Backend
null
30
1
```

| Step | Local variable `course` | Stored key | Explanation |
|---|---|---|---|
| Insert | Java | Java | The map keeps the original key reference |
| Reassign | Java Backend | Java | The variable changes independently of the map |
| First lookup | Java Backend | Java | No matching key exists |
| Second lookup | Java Backend | Java | A separate equal String finds the existing entry |

A **hash code** is an integer used by hash-based collections to narrow the search for a key.

Equal Strings have equal hash codes.

Different Strings can share a hash code, so equality still matters.

The content of a String key stays stable while it is stored.

To rename a key, explicitly remove the old entry and insert the new one after deciding how to handle a possible existing key.

## Interview revision

### 🎯 Questions to answer aloud

These are practice questions based on the examples.

**1. If String is immutable, why is `s = "World"` legal after `s = "Hello"`?**

The variable is assignable. It now refers to a different String. Any other reference to the first object still reads `Hello`.

**2. Why does Java allow String literals without an explicit constructor call?**

The language gives String literals special syntax. A literal evaluates to a reference to an interned String instance. String remains a reference type.

**3. Why is sharing a pooled instance safe?**

No caller can edit the pooled text through the String API. If one variable receives a transformed value, other variables referencing the pooled object retain the original text.

**4. Does `String b = a;` duplicate the text?**

It copies the reference value. If `a` refers to an object, both now refer to that object. If `a` is null, both variables hold null.

**5. Can two different objects have the same hash code?**

Yes. For example, `"FB"` and `"Ea"` both have String hash code 2236. Their contents differ. Use `equals` for text and `==` for reference identity. A hash code is not a unique memory address.

**6. Why can `"Java".equals(input)` be safer than `input.equals("Java")`?**

The literal is always available as a receiver.

If `input` is null, the first expression returns false.

The second throws an exception.

When both operands may be null, `Objects.equals` handles that situation.

**7. When should I use `new String(...)`?**

Use a literal for fixed source text.

Constructors are useful when converting data such as a character array into a String.

Wrapping an existing String in another String usually adds an unnecessary object.

**8. Can I change a String by editing its character array?**

`toCharArray()` returns a copy. Edit that copy, then construct a new String if you need the changed text.

**9. Why is `StringBuilder.equals` surprising?**

Two separate builders with identical contents still use identity-based equality. Use `first.toString().equals(second.toString())` to compare their text.

**10. How do I debug two values that look identical?**

Print brackets around each value, check lengths, then inspect case, spaces and character codes. A trailing space or an invisible character can explain a false comparison.

Normalize only when the input rules allow it.

### 🛠️ Fix these mistakes

| Symptom | Cause | Fix |
|---|---|---|
| Uppercase conversion disappears | Return value discarded | `name = name.toUpperCase(Locale.ROOT);` |
| Equal text sometimes fails a test | Used `==` | `"Basic".equals(plan)` |
| Empty input causes an exception | Accessed the first character too early | Check for null and empty before `charAt(0)` |
| Last character crashes a loop | Used `i <= s.length()` | Use `i < s.length()` |
| Extracted text misses the last letter | Treated the end index as inclusive | Pass the first index after the desired range |
| File name vanishes during splitting | Dot is a regex wildcard | Use `split("\\.")` |
| An old reference still prints the old plan | Only a local variable was reassigned | Return and store the result where it is needed |

### ✍️ Practice before opening the answers

1. Start with `String a = "Hi"; String b = a; a += "!";`. Predict `a`, `b` and `a == b`.
2. Draw the objects for `String p = "A"; String q = new String(p); String r = q.intern();`. Which references match?
3. Extract `"Java"` from `"Core Java Backend"` using two indexes. Explain both bounds.
4. Change the signup requirement so missing input returns `"Required"` and only an explicit Free choice returns `"Free"`. Which line changes?
5. Build the text `"1, 2, 3"` in a loop without leaving a trailing comma.

<details>
<summary><strong>✅ Answers and reasoning</strong></summary>

1. `a` holds `"Hi!"` and `b` holds `"Hi"`. Identity comparison gives false. Concatenation assigned a new value to `a`.
2. `p` and `r` point to the pooled String. `q` points to a separate equal String. All three compare equal by content.
3. Use `substring(5, 9)`. The J is at index 5, the a is at index 8 and index 9 contains the following space.
4. Change the early return in the null-or-blank branch to `return "Required";`. Leave the explicit free case intact. Test null, spaces, `"Free"` and an unknown label.
5. Append the separator before every value except the first. This keeps the loop independent of which value will be last.

</details>

### 🧪 Program 18 · Check the separator exercise

```java
class NumberList {
    public static void main(String[] args) {
        StringBuilder result = new StringBuilder();
        for (int i = 1; i <= 3; i++) {
            if (i > 1) {
                result.append(", ");
            }
            result.append(i);
        }
        System.out.println(result.toString());
    }
}
```

**Output**

```text
1, 2, 3
```

| Iteration | Separator added? | Builder after appending the number |
|---|---|---|
| 1 | No | `1` |
| 2 | Yes | `1, 2` |
| 3 | Yes | `1, 2, 3` |

### ⚡ One-minute revision

- **Object** — holds the text. **Reference** — lets a variable reach the object.
- **Literal** — shares an interned instance. **new** — creates a distinct instance.
- **Immutability** — existing text stays fixed. **Reassignment** — a variable can point elsewhere.
- **Identity** — use `==`. **Content** — use `equals` or null-safe `Objects.equals`.
- **Transformation** — keep the result if you need it. **Repeated edits** — consider `StringBuilder`.
- **Indexes** — start at zero. The end of a substring is exclusive.
- **Best self-test** — redraw Program 2 from memory, then explain every line of Program 4 without running it.

---

[← Previous](21-Switch-Statement-Day-22.md) · [Class index](README.md) · [Next →](23-String-Objects-and-Concatenation-Day-24.md)
