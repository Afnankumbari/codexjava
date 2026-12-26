<a id="lesson-23"></a>

## 23 - String Objects and Concatenation - Day 24

[← Previous](22-Strings-Day-23.md) · [Class index](README.md) · [Next →](24-Basic-String-Concepts-Day-25.md)

**📖 What is string concatenation?**

Concatenation joins values to form a string.

Java evaluates `+` from left to right. When one operand is a string, that step joins text.

**💡 Example** — In `1 + 2 + "A"`, Java adds first and gives `"3A"`. In `"A" + 1 + 2`, it joins from the start and gives `"A12"`.

# ☕ String Objects and String Concatenation day 24

**Kodewala | Core Java**

**Predict the output before reading on.** If `s1` contains `"Kodewala"` and you run `s1.concat(" Academy");`, what will `System.out.println(s1);` print?

**Kodewala.** The method returns combined text, but the statement discards that result. The rest of the lesson explains precisely which object each variable refers to and why that matters.

> 📖 **Source and scope** — These notes follow the full auto-generated YouTube transcript in class order. Program 2 reproduces the executable code visible in Eclipse. Other programs are runnable reconstructions of the discussion or labeled extra practice. Student questions are paraphrased. Technical clarifications are marked 🔎.

| Read in order | Main question |
|---|---|
| [1. Literal reuse](#1-literal-reuse) | What happens when 100 variables use the same text? |
| [2. Constructor calls](#2-constructor-calls) | Which object does `s2` actually point to? |
| [3. Comparing objects](#3-comparing-objects) | Why can equal text give `false`? |
| [4. Student debugging session](#4-student-debugging-session) | Why does `equals` behave differently for a User? |
| [5. Printing objects](#5-printing-objects) | Where does `ClassName@...` come from? |
| [6. Concatenation](#6-concatenation) | What changes when we save the result? |
| [7. Pooling and garbage collection](#7-pooling-and-garbage-collection) | Does a temporary reference keep a String alive? |
| [8. Class wrap-up](#8-class-wrap-up) | What should you practise before the next class? |
| [9. Extra practice](#9-extra-practice) | Where does this matter in a backend program? |
| [10. Interview revision](#10-interview-revision) | Can you explain the output without running the code? |

**Running the examples** — Use JDK 21.

In Eclipse, create one file for each outer class, paste the block and choose **Run As → Java Application**.

For Program 2, create the package `com.kodewala.strings2` and file `Driver.java`.

All other examples can run independently in the default package.

## 1. Literal reuse

### 🟢 Recap from Day 23

The instructor opened by asking why Java makes strings immutable. A student connected immutability to the reuse of literals. Imagine two users sharing a single object for the word `"Hello"`. If either could edit its characters directly, the other user would unexpectedly see that edit. Stable contents make sharing practical.

| Interview term | Definition | In this class |
|---|---|---|
| **String** | An instance of `java.lang.String` represents an immutable sequence of UTF-16 code units. | `"Hello"` |
| **String literal** | Text written directly between double quotes in Java source. | `"Academy"` |
| **Reference variable** | A variable that can hold a reference to an object or `null`. | `s1` |
| **Object identity** | The property that distinguishes one object from another, even when their contents match. | Two separate `new` expressions |
| **String Constant Pool (SCP)** | The mechanism Java uses to share a canonical String instance for an interned text value. | Repeated `"Hello"` literals refer to one instance |
| **Heap** | JVM memory from which class instances and arrays are allocated. | Both ordinary and interned String objects in modern HotSpot |
| **Immutability** | The object's observable state stays fixed after construction. | Appending text leaves the original sequence intact |

**Canonical** means the instance chosen to represent a particular value in the pool. The classroom lookup model is useful for predicting identity.

```mermaid
flowchart TD
    A["Resolve the literal Hello"] --> B{"Matching interned value?"}
    B -->|Yes| C["Reuse its reference"]
    B -->|No| D["Establish a canonical String"]
    D --> C
    C --> E["Store the reference in the variable"]
    style B fill:#fef3c7,color:#78350f
    style C fill:#dcfce7,color:#14532d
    style D fill:#dbeafe,color:#172554
```

🔎 **Precision** — The diagram describes the result Java guarantees. A JVM can resolve a literal once and reuse its resolved reference. It need not perform a fresh text search on every loop iteration.

### 🧪 Program 1 · Test the instructor's 100-reference question

```java
class HundredGreetings {
    public static void main(String[] args) {
        String[] greetings = new String[100];
        for (int i = 0; i < greetings.length; i++) {
            greetings[i] = "Hello";
        }
        int same = 0;
        for (String value : greetings) {
            if (value == greetings[0]) same++;
        }
        System.out.println(greetings.length);
        System.out.println(same);
        System.out.println(greetings[0] == greetings[99]);
    }
}
```

**Output**

```text
100
100
true
```

1. `new String[100]` creates one array with 100 initially null reference slots.
2. The first loop places the same literal reference into every slot.
3. The next loop checks identity against the first slot, including the first slot itself.
4. All 100 match. **There is one distinct String referenced by the array.** The array is a separate object.

**Class discussion about versions** — The instructor mentioned projects using older Java releases, including an example of someone working with Java 5.

His interview advice was to ask which Java version and JVM a memory question assumes.

He introduced the earlier permanent generation and returned to garbage collection after the concatenation exercise.

## 2. Constructor calls

### 🧪 Program 2 · The Eclipse example shown in class

```java
package com.kodewala.strings2;

public class Driver
{
    public static void main(String[] args)
    {
        String s1 = "Kodewala";
        String s2 = new String("Academy");

        System.out.println(s1 == s2);
    }
}
```

**Output**

```text
false
```

**Read each part separately**

| Code | What happens |
|---|---|
| `package com.kodewala.strings2;` | Places the driver in the package shown in class. |
| `String s1 = "Kodewala";` | Stores the reference to the interned Kodewala String. |
| `"Academy"` | Supplies another interned String as the argument. |
| `new String(...)` | Constructs a separate String with the argument's text. |
| `String s2 = ...` | Stores the new instance's reference. |
| `s1 == s2` | Checks identity. The two variables point to different objects. |

### Who refers to the pooled Academy object?

Students first suggested `s2` and then `s1`.

Trace the constructor argument.

During the constructor call its parameter, called `original` in the implementation discussed, receives the reference to the pooled Academy String.

The new instance is the object being initialized.

When construction completes, `s2` receives the reference to that new instance.

```mermaid
flowchart TD
    subgraph L["References at the relevant steps"]
      A["s1"]
      B["original during construction"]
      C["s2 after construction"]
    end
    subgraph H["Heap · conceptual object view"]
      K["S1 · Kodewala · interned"]
      P["S2 · Academy · interned"]
      N["S3 · Academy · constructed"]
    end
    A --> K
    B --> P
    C --> N
    style K fill:#dcfce7,color:#14532d
    style P fill:#dcfce7,color:#14532d
    style N fill:#dbeafe,color:#172554
```

**Counting answer** — Three distinct String instances are involved across the two statements.

Only the constructor expression guarantees a fresh String on each execution.

Either literal may already be available.

Count String instances separately from variables, arrays and internal storage.

🔎 **About the address labels on the screen** — The instructor used invented labels to show different locations. Java's `==` checks reference identity. You never need a physical address to answer this question. The JVM can move an object without changing which references identify it.

### 🧪 Program 3 · Separate the argument from the constructor

```java
class ConstructorTrace {
    public static void main(String[] args) {
        String original = "Academy";
        String s2 = new String(original);
        String alias = s2;
        System.out.println(original == s2);
        System.out.println(original.equals(s2));
        System.out.println(alias == s2);
        System.out.println(alias == original);
    }
}
```

**Output**

```text
false
true
true
false
```

The first line names the argument so you can inspect it.

The second creates a new String.

The third copies the reference already stored in `s2`.

An **alias** is another way to reach that same object.

Here the variable names differ and `alias == s2` is still true.

> 🙋 **Student doubt** — Does the programmer have to manage String memory explicitly?
>
> The instructor explained that the JVM manages this memory too. Your code decides which references it keeps. The garbage collector decides when it can reclaim unreachable objects.

**Classroom aside** — A brief interruption about an insect bite led to a joke about getting treatment after landing a job.

The instructor asked everyone to refocus because distractions also broke his concentration.

## 3. Comparing objects

### 🧪 Program 4 · Same spelling, separate objects, then a change of case

```java
class CompareStrings {
    public static void main(String[] args) {
        String s1 = "Academy";
        String s3 = new String("Academy");
        String s4 = new String("Academy");
        System.out.println(s1 == s3);
        System.out.println(s4 == s3);
        System.out.println(s4.equals(s3));

        s4 = new String("academy");
        System.out.println(s4.equals(s3));
        System.out.println(s4.equalsIgnoreCase(s3));
    }
}
```

**Output**

```text
false
false
true
false
true
```

| Check | Reason |
|---|---|
| `s1 == s3` | A literal and a fresh instance have separate identities. |
| `s4 == s3` | Each constructor call produces a distinct String. |
| `s4.equals(s3)` before reassignment | String compares the sequence of characters. Both spell Academy. |
| `s4.equals(s3)` after reassignment | The first characters are now lowercase a and uppercase A. |
| `equalsIgnoreCase` | This extra check shows how to ignore the case difference when the requirement allows it. |

**One character changes the question.** Writing `s4 = s3;` assigns a reference. Writing `s4 == s3` asks whether references match. After the assignment, the comparison would be true.

## 4. Student debugging session

### 🙋 Why does my User object's equals method return false?

A student shared code containing two instances of a custom user class.

The fields matched, but the comparison returned false.

The instructor asked which class supplied the method.

That question explains the whole result.

**Inheritance** allows a class to receive methods from its superclass. A regular class declared without an explicit superclass extends `Object`. **Method overriding** lets a subclass provide its own implementation of an inherited instance method with a compatible signature.

### 🧪 Program 5 · Reproduce the student's problem

```java
class DefaultEquality {
    static class User {
        String name;
        User(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {
        User sa = new User("Afnan");
        User sa1 = new User("Afnan");
        System.out.println(sa == sa1);
        System.out.println(sa.equals(sa1));
        System.out.println(sa.name.equals(sa1.name));
    }
}
```

**Output**

```text
false
false
true
```

1. `this.name = name;` stores the constructor argument in the current User instance.
2. Each `new User` creates a separate User. Both fields can refer to the same literal.
3. `sa.equals(sa1)` uses inherited `Object.equals`, which checks identity.
4. `sa.name.equals(sa1.name)` calls `String.equals`. Both field values spell Afnan.

```mermaid
flowchart TD
    A["sa"] --> U["User 1"]
    B["sa1"] --> V["User 2"]
    U -->|name| S["Shared String · Afnan"]
    V -->|name| S
    style U fill:#dbeafe,color:#172554
    style V fill:#fef3c7,color:#78350f
    style S fill:#dcfce7,color:#14532d
```

**Say it clearly in an interview** — “I created two instances of the User class. Their name fields contain equal text. User inherits the default identity comparison, so comparing the two users returns false.”

### 🧪 Program 6 · Extra implementation of the suggested fix

The class discussed overriding `equals`. This implementation uses a stable student ID as the business rule because two people can share a name. It also supplies a matching `hashCode`.

```java
class StudentEquality {
    static final class User {
        final int id;
        final String name;

        User(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) return true;
            if (!(other instanceof User user)) return false;
            return id == user.id;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(id);
        }
    }

    public static void main(String[] args) {
        User a = new User(101, "Afnan");
        User b = new User(101, "Afnan K");
        User c = new User(202, "Afnan");
        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(a.equals(c));
        System.out.println(a.hashCode() == b.hashCode());
        System.out.println(a.equals(null));
    }
}
```

**Output**

```text
false
true
false
true
false
```

| Step | Purpose |
|---|---|
| `@Override` | Lets the compiler check that the signature overrides an inherited method. |
| `this == other` | Immediately accepts the same instance. |
| `instanceof User user` | Rejects null and unrelated types, then gives access to a User variable. |
| `id == user.id` | Compares primitive integer values under the chosen rule. |
| `Integer.hashCode(id)` | Ensures that users equal by ID have equal hashes. |

🔎 **Common bug** — `equals(User other)` alone introduces an overload. The inherited `equals(Object)` still exists. Using `@Override` helps catch this mistake. Equal objects must have equal hash codes, while a matching hash alone cannot prove equality.

### 🖥️ Eclipse and presentation advice from the screen share

- **Ctrl + Shift + F** formats the code. Clear the selection first to format the whole file.
- **Ctrl + click** on `equals` to inspect its declaration. Use **Ctrl + O** for the quick outline or **Ctrl + F** to search within the editor.
- Use `User` for the class and `user` for a variable. Follow Java naming conventions before presenting code.
- Select the exact statement you are discussing and use a readable, high-contrast editor theme.
- Explain the class, the variable and the object separately. Screen sharing helps expose small mistakes that can otherwise persist for months.
- The instructor warned that poor presentation can affect an interview even when your logic is strong. He recommended revisiting earlier recordings and practising the conventions.

## 5. Printing objects

### 🙋 Why does a User print something like User@..., while a String prints its text?

**`toString()`** returns a textual representation of an object.

The default implementation in `Object` combines the runtime class name, an at sign and the hexadecimal form of the object's hash code.

The result can look like an address.

It does not reliably identify a physical memory location.

### 🧪 Program 7 · Verify the default format and customize it

```java
class PrintDemo {
    static class PlainUser {}

    static class User {
        String name;
        User(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return "User[name="lesson-23- + name + "]";
        }
    }

    public static void main(String[] args) {
        PlainUser p = new PlainUser();
        String expected = p.getClass().getName() + "@"
                + Integer.toHexString(p.hashCode());
        System.out.println(p.toString().equals(expected));
        System.out.println(new User("Afnan"));
        Object text = new String("Kodewala");
        System.out.println(text);
    }
}
```

**Output**

```text
true
User[name=Afnan]
Kodewala
```

The first print verifies the full default format without assuming a particular hash code.

Replace that line with `System.out.println(p);` to see your own result.

The next line calls the User implementation.

Finally, `text` has declared type Object and holds a String at runtime.

Calling its `toString()` returns the String itself.

🔎 **What does println call?** For `println(Object)`, object-to-text conversion uses `String.valueOf(Object)`. A null reference becomes the text `"null"`. Otherwise Java calls the object's `toString()`. A variable declared as String can use the separate `println(String)` overload directly.

| Class | Meaning of `equals` | Typical printed form |
|---|---|---|
| Plain User inheriting Object methods | Same instance | Class name, `@` and hash in hexadecimal |
| String | Same character sequence | The text itself |
| User with customized methods | Whatever valid equality rule the class implements | The fields chosen in `toString` |

**Follow-up from class** — A student asked how the instructor generated the override.

In Eclipse, open the class and use **Source → Generate toString()**.

Select the fields you want to display.

You can also type the method manually as above.

Keep private credentials out of printed output.

The instructor paused to explain overriding again because the batch had yet to study it in depth.

His advice was to run the examples daily.

He mentioned that even after years of teaching and coding, he still revises concepts regularly.

## 6. Concatenation

**Concatenation** joins text in order. In `base.concat(suffix)`, `base` is the **receiver**, `suffix` is the **argument**, and the method's **return value** represents the joined text.

The instructor used an incomplete academy name. The original text was `"Kodewala"`. The desired result was `"Kodewala Academy"`. The leading space belongs to the argument `" Academy"`.

### 🧪 Program 8 · Ignore the return value

```java
class IgnoredResult {
    public static void main(String[] args) {
        String s1 = "Kodewala";
        s1.concat(" Academy");
        System.out.println(s1);
    }
}
```

**Output**

```text
Kodewala
```

| Execution step | What `s1` refers to | What happens to the result |
|---|---|---|
| Declare `s1` | Kodewala | No join yet |
| Call `concat` | Kodewala | The call returns Kodewala Academy |
| Finish the statement | Kodewala | No variable retained the returned reference |
| Print `s1` | Kodewala | Java reads the original reference |

The method did its job. The program simply asked Java to print the original value. A useful debugging question is **“Which expression produced the new text, and where did I save it?”**

### 🧪 Program 9 · Keep both versions

```java
class SavedResult {
    public static void main(String[] args) {
        String s1 = "Kodewala";
        String s2 = s1.concat(" Academy");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s1 == s2);
        System.out.println(s1.length());
        System.out.println(s2.length());
    }
}
```

**Output**

```text
Kodewala
Kodewala Academy
false
8
16
```

```mermaid
flowchart TD
    A["s1"] --> B["Kodewala · 8 characters"]
    C["Parameter str during the call"] --> D["Space + Academy · 8 characters"]
    B -->|receiver| E["concat"]
    D -->|argument| E
    E -->|returns| F["Kodewala Academy · 16 characters"]
    G["s2 after assignment"] --> F
    style B fill:#dcfce7,color:#14532d
    style D fill:#fef3c7,color:#78350f
    style F fill:#dbeafe,color:#172554
```

**Object count for the join** — The example involves two literal values and a different, combined String.

The space contributes one character, so the length is `8 + 1 + 7 = 16`.

Omitting the space produces `KodewalaAcademy`.

**Student question** — Who refers to the space and Academy text while `concat` runs?

The instructor opened the method and identified its parameter `str`.

The caller supplies the reference to the suffix literal.

The parameter holds that reference during the call.

The parameter's lifetime and the lifetime of the String object are separate.

### 🧪 Program 10 · Can I reuse s1 instead of declaring s2?

```java
class ReassignDemo {
    public static void main(String[] args) {
        String s1 = "Kodewala";
        String old = s1;
        s1 = s1.concat(" Academy");
        System.out.println(s1);
        System.out.println(old);
        System.out.println(s1 == old);
    }
}
```

**Output**

```text
Kodewala Academy
Kodewala
false
```

The class considered reusing `s1`. The extra `old` variable here lets you verify the original still exists.

1. Java reads the old value of `s1` on the right-hand side.
2. It calls `concat` and obtains the combined String.
3. The assignment stores that reference in `s1`.
4. `old` continues to reference the original. No characters inside that object changed.

| Statement | Value later read through `s1` | When to use |
|---|---|---|
| `s1.concat(" Academy");` | Kodewala | Usually a bug because the result is discarded |
| `String s2 = s1.concat(" Academy");` | Kodewala | Keep short and full names |
| `s1 = s1.concat(" Academy");` | Kodewala Academy | Continue using the full name |
| `System.out.println(s1.concat(" Academy"));` | Kodewala | Display the full name once |

### 🧪 Program 11 · Check the boundary cases

🔎 **Technical clarification** — In the class example, the nonempty suffix changes the text. The phrase “concat always creates a new object” is too broad. Java explicitly returns the original reference for an empty suffix.

```java
class ConcatEdges {
    public static void main(String[] args) {
        String s = "Kodewala";
        System.out.println(s == s.concat(""));
        System.out.println("[" + s.concat(" ") + "]");
        String suffix = null;
        System.out.println(s + suffix);
        try {
            System.out.println(s.concat(suffix));
        } catch (NullPointerException ex) {
            System.out.println("NullPointerException");
        }
    }
}
```

**Output**

```text
true
[Kodewala ]
Kodewalanull
NullPointerException
```

An empty String has length zero. A space has length one. A null reference has no String instance.

The `+` operator converts a null String reference to the text `null` during concatenation.

The `concat` method needs a non-null String argument.

The catch block is here to show the outcome.

### 🔐 Why stable text matters

The instructor used database usernames, passwords and URLs to explain why shared text should stay unchanged.

If a method receives a database URL and builds a different URL, callers holding the original still see the value they supplied.

🔎 Immutability prevents in-place changes to the shared text. It does not keep the text secret, prevent a variable from being reassigned or make a whole application thread-safe. Several threads can safely read the same String's contents. Updates to shared variables are a separate concern.

## 7. Pooling and garbage collection

### 🙋 Does the combined value also enter the SCP?

The instructor asked everyone to count the literals in `s1.concat(" Academy")` together with the earlier declaration of `s1`. You can see the two pieces in double quotes. A runtime call does not automatically intern the combined value. The instructor briefly introduced `intern()` and reserved further optimization details for later.

### 🧪 Program 12 · Extra experiment with intern and +

```java
class PoolExperiment {
    public static void main(String[] args) {
        String base = "Kodewala";
        String full = "Kodewala Academy";
        String joined = base.concat(" Academy");
        String folded = "Kodewala" + " Academy";
        String runtime = base + " Academy";
        System.out.println(joined.equals(full));
        System.out.println(joined == full);
        System.out.println(joined.intern() == full);
        System.out.println(folded == full);
        System.out.println(runtime == full);
    }
}
```

**Output on JDK 21**

```text
true
false
true
true
false
```

| Expression | Reason for the output |
|---|---|
| `joined.equals(full)` | The combined text matches character for character. |
| `joined == full` | The runtime result in this run is distinct from the explicitly supplied full literal. |
| `joined.intern() == full` | The canonical value already exists. The returned reference matches it. |
| `folded == full` | Both operands are constants. The compiler can combine them into an interned constant. |
| `runtime == full` | The ordinary variable `base` makes this a runtime concatenation. |

**Important distinction** — This experiment deliberately adds `"Kodewala Academy"` as a full literal. Program 9 only wrote the two pieces. The extra declaration changes what you can assume is already interned. Calling `intern()` returns a reference. It cannot reassign `joined` for you.

### What happens to unused results?

**Reachability** describes whether a running Java program can still access an object through live references. **Garbage collection (GC)** is the JVM's automatic process for reclaiming storage from objects that are no longer needed.

- In Program 8, the caller keeps no reference to the joined result. If unreachable, its storage may be reclaimed. A JVM may also optimize away unnecessary work.
- In Program 9, `s2` keeps the result available for later printing.
- In Program 10, `old` still reaches the original. Even without `old`, a loaded class may retain a resolved literal.
- Returning from `concat` ends the parameter's use. It does not force the suffix String to disappear.

🔎 **Version correction** — The instructor contrasted older permanent-generation storage with newer heap storage. In HotSpot, JDK 7 moved interned strings from PermGen to the main heap. A simple “before 7 never, after 7 always” rule for garbage collection is unreliable. Consider all live references and distinguish eligibility from actual collection. The moment collection happens is not guaranteed.

## 8. Class wrap-up

### 📝 Immediate practice assigned in class

- Recreate the literal and constructor examples. For each line, mark the variable, the object and the text.
- Try two separate `new` calls with equal content. Change one uppercase letter and repeat both comparisons.
- Practise `concat` with a discarded result, a new variable and reassignment. Inspect the method declaration in Eclipse.
- Before moving ahead, explain how many String instances are involved and which references still reach them.

**Next class preview** — The instructor planned to continue with optimization and then cover StringBuffer and StringBuilder. A student asked where these concepts appear in real applications.

The instructor said the use cases would follow as the topic progressed.

The worked example below is additional practice.

**Other class announcements** — The instructor announced Monday tests so students could use the weekend to prepare and avoid Friday clashes with other batches.

He joked about students celebrating high scores over the weekend.

He also asked students with pending instalments to contact the front desk and respond to follow-ups, warning that repeated non-response could result in removal from the batch.

These were announcements made during the recording.

## 9. Extra practice

### 🧪 Program 13 · Build a course list for a signup confirmation

**Problem** — A student chooses three modules. Produce one line of text with a comma between modules and no trailing separator. Keep the original names unchanged.

```java
class CourseSummary {
    static String summary(String[] modules) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < modules.length; i++) {
            if (i > 0) text.append(", ");
            text.append(modules[i]);
        }
        return text.toString();
    }

    public static void main(String[] args) {
        String[] modules = {"Java", "SQL", "Spring Boot"};
        System.out.println(summary(modules));
        System.out.println(summary(new String[]{"Java"}));
        System.out.println("[" + summary(new String[0]) + "]");
    }
}
```

**Output**

```text
Java, SQL, Spring Boot
Java
[]
```

| Loop index | Action | Builder contents |
|---|---|---|
| 0 | Append Java directly | Java |
| 1 | Add separator, then SQL | Java, SQL |
| 2 | Add separator, then Spring Boot | Java, SQL, Spring Boot |

**Why the instructor warned about loops** — If you repeatedly assign `s = s.concat(piece)`, each growing result can copy the earlier prefix.

With five one-character pieces, the result lengths are 1, 2, 3, 4 and 5.

That is 15 units of resulting text for a five-character answer.

The sum grows quadratically for equal-sized additions. A builder accumulates text in mutable storage and produces the final String once.

| Tool | What it does | Good fit |
|---|---|---|
| `String.concat` | Joins a String suffix and returns a String | One known suffix |
| `+` | Joins text and converts other operand types as necessary | A readable message such as `"Day " + 24` |
| `StringBuilder` | Accumulates edits in a mutable sequence | A local loop building a response |
| `StringBuffer` | Provides synchronized operations on mutable text | Sharing a buffer when individual synchronized methods meet the need |
| `String.join(", ", modules)` | Inserts the delimiter between elements | The shortest solution for this exact list |

For the builder example, time is proportional to the total text written plus the number of modules. Storage grows with the output. An empty array runs zero iterations and produces an empty String.

## 10. Interview revision

### 🎯 Answer these before checking the explanations

1. Does `new String("Academy")` always create two new Strings?
2. Can differently named variables pass an identity comparison?
3. Does `equals` always compare fields?
4. Why can a User print a hash-like suffix even though a String prints readable text?
5. What happens when you call `concat` twice without assignment?
6. If you assign a new value to `s1`, when is the old object collected?
7. Does calling `intern()` change the variable that invoked it?
8. What is the risk of repeated String concatenation in a loop?

<details>
<summary><strong>✅ Reveal interview answers</strong></summary>

1. The constructor produces one fresh instance. The argument literal may already be interned. Two distinct String instances are involved.
2. Yes. After `String b = a;` both variables hold the same reference value.
3. The runtime implementation decides. Object checks identity. String compares text. A User can define its own equality rule.
4. Object supplies a default class-and-hash representation. String supplies its own text representation. A custom class can override `toString`.
5. Both calls operate on the same original value if the variable never changes. Neither returned value is retained.
6. Reassignment removes one reference. Other references may still exist. Even after the object becomes unreachable, collection time is unspecified.
7. No. Keep the returned canonical reference if you need it.
8. Repeated copying of longer prefixes can make a loop expensive. A local StringBuilder usually handles incremental construction efficiently.

</details>

### 🧪 Program 14 · Final prediction challenge

```java
class FinalCheck {
    public static void main(String[] args) {
        String a = "Kodewala";
        String b = a;
        String c = new String(a);
        a.concat(" Academy");
        System.out.println(a == b);
        System.out.println(b == c);
        System.out.println(b.equals(c));
        a = a.concat(" Academy");
        System.out.println(a);
        System.out.println(b);
        System.out.println(a.equals(c));
    }
}
```

<details>
<summary><strong>Show the output and dry run</strong></summary>

```text
true
false
true
Kodewala Academy
Kodewala
false
```

Initially `a` and `b` share one literal. `c` is a separate instance with equal text.

The first call discards its result.

The later assignment changes only `a`.

At the end, `b` and `c` still say Kodewala, while `a` includes Academy.

</details>

### ⚡ Last-minute revision

**Draw the references first.** For `==`, follow the arrows.

For `equals`, identify the implementing class.

For printed output, inspect the text representation.

For `concat`, follow the returned reference.

For garbage collection, look for every remaining path to the object.

### 📖 References for the technical clarifications

- [Java 21 String API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html) — constructors, equality, concat and intern
- [Java 21 Object API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html) — equals, hashCode and toString
- [JDK 7 VM enhancements](https://docs.oracle.com/javase/8/docs/technotes/guides/vm/enhancements-7.html) — relocation of interned strings

---

[← Previous](22-Strings-Day-23.md) · [Class index](README.md) · [Next →](24-Basic-String-Concepts-Day-25.md)
