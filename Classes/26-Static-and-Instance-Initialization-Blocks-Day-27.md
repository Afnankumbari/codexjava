<a id="lesson-26"></a>

## 26 - Static and Instance Initialization Blocks - Day 27

[← Previous](25-Final-Keyword-Day-26.md) · [Class index](README.md) · [Next →](27-Encapsulation-Day-28.md)

**📖 What is an initialization block?**

An initialization block runs setup code automatically.

A **static block** runs when Java initializes the class. An **instance block** runs as part of setting up each new object.

**💡 Example** — Create two objects of one class. Its static block runs once for that class, and its instance block runs twice.

# ☕ Static & Instance Initialization Blocks day 27

**Kodewala • Core Java**

**One shopping app, four users.** How many times should the app prepare its shared product catalogue? Once. How many times should it initialize a new user's details? Four times. That difference is the reason Java has two kinds of initialization blocks.

| If you remember one thing | How often? | When? |
|---|---|---|
| **SIB** · `static { ... }` | Once per successfully initialized class | During class initialization |
| **IIB** · `{ ... }` in the class body | Once per object reaching that class's instance initialization | After the superclass constructor returns, before the rest of the non-delegating constructor body |
| **Constructor** · `User(...)` | One or more constructor bodies can run for a single object | According to the `this(...)` and `super(...)` chain |

**Navigate** · [Test discussion](#lesson-26-pool) · [Prerequisites](#lesson-26-setup) · [Static blocks](#lesson-26-sib) · [Instance blocks](#lesson-26-iib) · [Viewer counter](#lesson-26-counter) · [Interview puzzle](#lesson-26-puzzle) · [Revision](#lesson-26-revision)

> **Source and code** — The notes follow the available automatic captions through the final student question. Seven timeline previews showed the Eclipse editor, selected code and console panes. Full-size playback kept buffering, so small or screen-only details could not be verified. The class examples are reconstructions with readable names and sample data. Extra demonstrations, technical clarifications and diagrams are study aids. Outputs were captured using Java 21.

**Run any example** — Copy one complete Java block to a file named after its first class.

For example, save Program 1 as `PoolFirst.java` and run `javac PoolFirst.java` followed by `java PoolFirst`.

Use a fresh JVM for each String experiment.

<a id="lesson-26-pool"></a>

## 1 🧠 Yesterday's test · Why did the answer come out true?

Sir opened with a recap of String, StringBuffer and StringBuilder.

Mehul expected `false` on a reference comparison.

His program and the answer key both gave `true`.

His strongest objection was that the program called `s3.intern()` without assigning its return value.

How could `s3` change?

**Short answer — `s3` never changed.** What can change is which object the pool records for that text.

### Interview definitions

- **String pool or SCP** — A mechanism for sharing one canonical String object for a given character sequence. A canonical object is the shared representative for that value.
- **`intern()`** — A String method that returns the canonical reference for the receiver's text. If an equal string is already pooled, it returns that reference. Otherwise, it adds the receiver itself to the pool and returns it.
- **Identity** — Two references identify the very same object. For references, `==` checks identity.
- **Content equality** — Two strings contain the same sequence of characters. `String.equals` checks this even when their identities differ.

### Program 1 · An equal literal is already present

```java
class PoolFirst {
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = new String(s1);
        s2.intern();
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));
        String saved = s2.intern();
        System.out.println(s1 == saved);
        System.out.println(s2 == saved);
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

| Statement | What the JVM sees |
|---|---|
| `s1 = "Java"` | The canonical Java string, called A here |
| `s2 = new String(s1)` | A separate String B with equal content |
| `s2.intern()` | Returns A. This line discards the result. |
| `s1 == s2` | A and B are distinct. |
| `s1.equals(s2)` | Both contain the same four characters. |
| `saved = s2.intern()` | Now `saved` holds A. The variable `s2` still holds B. |

```mermaid
flowchart LR
    S1["s1"] --> A["A · pooled Java"]
    S2["s2"] --> B["B · separate Java"]
    B -. "intern returns" .-> A
    R["saved"] --> A
    style A fill:#dcfce7,color:#14532d
    style B fill:#fef3c7,color:#78350f
```

### Program 2 · Build the word first and intern it before the literal

The class used parts like `"Ja"` and `"va"`. Sir suggested a less common word when students saw different results. This reconstruction adds a distinctive suffix to make the first-insertion case easier to reproduce.

```java
class RuntimeFirst {
    public static void main(String[] args) {
        String left = "Ja";
        String right = "va_Day27_KW_8462";
        String s3 = left + right;
        String before = s3;
        s3.intern();
        String s4 = "Java_Day27_KW_8462";
        System.out.println(before == s3);
        System.out.println(s3 == s4);
        System.out.println(s3.intern() == s4);
    }
}
```

**Output**

```text
true
true
true
```

**Dry run for the observed result**

1. The two parts are literals. Neither variable is a compile-time constant variable, so the complete text is built at runtime.
2. `before` and `s3` refer to the same result object. Saving the alias lets us test the student's objection.
3. In this run there was no equal pooled entry yet. The pool registered this very object. No assignment to `s3` occurred.
4. The later literal resolved to the registered object. Both variables now identify it.
5. If an equal but distinct string had already been pooled, the **second print** would be false. The first and last would still be true.

```mermaid
flowchart TD
    S["Call s3.intern()"] --> Q{"Equal text already pooled?"}
    Q -->|Yes| A["Return existing representative"]
    Q -->|No| B["Register and return s3 itself"]
    A --> C["s3 still has its original reference"]
    B --> C
    style Q fill:#dbeafe,color:#1e3a8a
    style C fill:#dcfce7,color:#14532d
```

**Student discussion**

- **Why did another student see a different answer with common words?** Other code may have interned those words first. The class mentioned lowercase `java` and `system`. Case matters. Do not assume a particular word is always present.
- **Should we store the result?** Yes, if the next line needs the canonical reference. Use `String pooled = s3.intern();`. If you want the original variable to hold it, explicitly assign `s3 = s3.intern();`.
- **Does the object move from heap to SCP?** The class used a movement analogy. For an interview, describe registration and reference identity. Java does not promise a physical move or a copy. Pooled strings are also heap objects on modern JVMs.

**Sir's debugging technique** — Comment out the earlier section, run one case, draw the references and then reverse the experiment. An earlier literal can affect the later case. Also watch for `"Ja" + "va"`, which the compiler can fold into the single literal `"Java"`.

<a id="lesson-26-setup"></a>

## 2 🧰 Prerequisites and the first line of a constructor

Sir returned to object creation with a question. What work must already be done when a user starts using an application?

A **prerequisite** is an activity or condition needed before another operation can work. Decide who needs it and how often it should happen.

| Class example | Scope to think about |
|---|---|
| Prepare products before the first shopping request | Shared catalogue setup |
| Prepare a common logo for viewers | Shared resource setup |
| Prepare file or database access | Resource lifetime depends on the application |
| Initialize a user's own details | Individual object |
| Count each new viewer | One update per relevant creation or login event |

**Backend clarification** — Opening a connection was an analogy for preparation. A real application typically manages a connection pool and closes borrowed resources after use.

Avoid hiding slow network calls in static initialization. A failure there can prevent the whole class from being used.

### Program 3 · What does an empty constructor call?

**Constructor** — A special declaration used to initialize a new instance. It has the class name and no return type. An ordinary method with the same name and a return type is still a method.

```java
class ConstructorStart {
    static class User {
        User() {
            super();
            System.out.println("User initialized");
        }
    }
    public static void main(String[] args) {
        System.out.println("Driver started");
        new User();
        System.out.println("Driver ended");
    }
}
```

**Output**

```text
Driver started
User initialized
Driver ended
```

- `new User()` requests one object and selects the no-argument constructor.
- `User` has no explicit superclass, so `super()` calls the no-argument constructor of `Object`. That constructor produces no console output here.
- After it returns, Java performs User's instance initialization. There are no explicit instance initializers yet, so the next visible action is the print.
- Control returns to `main` when construction finishes.

**Class question — Is the first line always `super()`?** In the Java 21 examples, an explicit constructor call must come first. `this(...)` delegates to another constructor of the same class. `super(...)` invokes a direct superclass constructor.

If neither is written, Java supplies an implicit `super()` for an ordinary class other than Object.

The superclass must have an accessible matching constructor.

**Version note** — Sir asked students to practise the traditional rule.

These examples use Java 21.

Java 25 introduced flexible constructor bodies with restrictions on what can run before an explicit constructor invocation.

<a id="lesson-26-sib"></a>

## 3 🔵 Static initialization block · One setup for the class

> **Interview answer** — A static initialization block is a block declared with `static` in a class body. It runs as part of class initialization and is useful for shared setup that needs several statements. Creating more objects of that initialized class does not repeat it.

### Program 4 · Why did main start before the static block?

```java
class Driver {
    public static void main(String[] args) {
        System.out.println("Driver main started");
        new User("Guest");
        new User("Kodewala Academy");
        new User("User 3");
        new User("User 4");
        System.out.println("Driver main ended");
    }
}
class User {
    static {
        System.out.println("User static block");
    }
    User(String name) {
        System.out.println("User constructor - " + name);
    }
}
```

**Output**

```text
Driver main started
User static block
User constructor - Guest
User constructor - Kodewala Academy
User constructor - User 3
User constructor - User 4
Driver main ended
```

| Driver action | Total User SIB executions | Total User constructor calls |
|---|---:|---:|
| Print the opening message | 0 | 0 |
| First `new User` | 1 | 1 |
| Second `new User` | 1 | 2 |
| Fourth `new User` | 1 | 4 |
| One million successful creations in the same setup | 1 | 1,000,000 |

**Important distinction** — The JVM initializes **Driver** before calling `Driver.main`.

The first `new User` inside main triggers **User** initialization in this program.

That explains how a static block can appear in the middle of main's output.

Remove all four creation lines and the User block never runs here.

**Student — What is the purpose?** Sir used a streaming platform's common logo.

Every viewer needs the same resource, so the app can prepare it once.

Rendering that logo on each screen is a separate activity.

### Program 5 · Multiple static blocks and source order

A student asked whether moving a block below the constructor changes the output. First separate the kind of block from its physical position.

```java
class BlockOrder {
    static { System.out.println("SIB 1"); }
    BlockOrder() { System.out.println("Constructor"); }
    static int size = prepare();
    static { System.out.println("SIB 2 sees " + size); }
    public static void main(String[] args) {
        System.out.println("main");
        new BlockOrder();
    }
    static { System.out.println("SIB 3"); }
    static int prepare() {
        System.out.println("Static field initializer");
        return 3;
    }
}
```

**Output**

```text
SIB 1
Static field initializer
SIB 2 sees 3
SIB 3
main
Constructor
```

1. The first block runs. Java skips over the constructor declaration because nobody has called it.
2. The nonconstant static field initializer calls `prepare()` and assigns 3.
3. The second block sees the assigned value. The third block runs even though it is written below main.
4. The JVM calls main. Only the `new` expression runs the constructor.

**Rule** — Moving a lone block past a method declaration usually changes nothing.

Reordering blocks and nonconstant field initializers can change the result.

Static constant variables receive special treatment during initialization.

### Program 6 · Sir's e-commerce mini-project idea

```java
class Shop {
    static final java.util.List<String> PRODUCTS;
    static {
        PRODUCTS = java.util.List.of("Laptop", "Mouse", "Keyboard");
        System.out.println("Catalogue prepared");
    }
    Shop(String customer) {
        System.out.println(customer + " sees " + PRODUCTS.size() + " products");
    }
    public static void main(String[] args) {
        new Shop("Afnan");
        new Shop("Rahul");
    }
}
```

**Output**

```text
Catalogue prepared
Afnan sees 3 products
Rahul sees 3 products
```

`PRODUCTS` is shared. The static block assigns this blank final field once. `List.of` provides an unmodifiable list. Both customers read the same prepared data. The field is ready before `Shop.main` starts. In a real shop, changing stock would need a different data source.

### Program 7 · Loading a class vs initializing it 🔍 Extra demonstration

Sir contrasted `new User()` with the JDBC pattern `Class.forName(driverName)`. In the first case, the source names the class directly. In the second, a String can supply the class name at runtime.

```java
class LoadingDemo {
    public static void main(String[] args) throws ClassNotFoundException {
        String name = "DemoDriver";
        Class<?> type = Class.forName(name, false, LoadingDemo.class.getClassLoader());
        System.out.println("Loaded " + type.getName());
        Class.forName(name);
        Class.forName(name);
        System.out.println("Finished");
    }
}
class DemoDriver {
    static { System.out.println("DemoDriver initialized"); }
}
```

**Output**

```text
Loaded DemoDriver
DemoDriver initialized
Finished
```

| Stage | Meaning |
|---|---|
| Loading | The JVM obtains a class definition and creates its runtime representation. |
| Linking | Verification and preparation take place. Symbolic references may be resolved lazily. |
| Initialization | Java runs the class's initialization logic, including static blocks. |

The first call requests loading without initialization. The next requests initialization. The last finds the same initialized class. No DemoDriver instance is needed. This also explains why saying “every class runs its SIB immediately when loaded” is too broad.

**Additional interview detail** — Creating an instance, calling a static method declared by the class or reading a nonconstant static field declared by it can trigger initialization.

Merely reading a compile-time constant may not.

Separate defining class loaders can define distinct classes with the same name.

**Sir's practice tip** — Put a print at the start and end of main, inside each block and inside each constructor.

Predict the output before pressing Run.

The class paused for a short static-block exercise here.


<a id="lesson-26-iib"></a>

## 4 🟢 Instance initialization block · Common work for each new object

> **Interview answer** — An instance initialization block is a block of statements written directly in a class body without the `static` modifier. It runs for each new instance as part of construction. It lets different constructors share the same initialization steps.

A pair of braces **inside a method** is a local block. The position in the class body matters.

### Program 8 · Two accounts and one static block

```java
class AccountDriver {
    public static void main(String[] args) {
        System.out.println("Driver started");
        Account acc1 = new Account();
        Account acc2 = new Account();
        System.out.println("Same account? " + (acc1 == acc2));
        System.out.println("Driver ended");
    }
}
class Account {
    static { System.out.println("Account SIB"); }
    { System.out.println("Account IIB"); }
    Account() {
        super();
        System.out.println("Account constructor body");
    }
}
```

**Output**

```text
Driver started
Account SIB
Account IIB
Account constructor body
Account IIB
Account constructor body
Same account? false
Driver ended
```

**Trace the first object** — Java initializes Account, allocates the instance with default field values and begins its constructor. `super()` calls Object's constructor.

When it returns, the Account IIB runs.

The remaining constructor statement prints.

The completed reference goes into `acc1`.

**Trace the second object** — Account is already initialized.

The new instance gets its own initialization and constructor execution.

The comparison is false because two distinct accounts were created.

**Sir's question** — If the driver successfully creates 100 accounts in this setup, how many times does each part run?

The SIB runs once, the IIB runs 100 times and the Account constructor body runs 100 times.

### Program 9 · Add a superclass and watch the order

```java
class BankDriver {
    public static void main(String[] args) {
        System.out.println("First account");
        new Savings();
        System.out.println("Second account");
        new Savings();
    }
}
class Bank {
    static { System.out.println("Bank SIB"); }
    { System.out.println("Bank IIB"); }
    Bank() { System.out.println("Bank constructor"); }
}
class Savings extends Bank {
    static { System.out.println("Savings SIB"); }
    { System.out.println("Savings IIB"); }
    Savings() {
        super();
        System.out.println("Savings constructor");
    }
}
```

**Output**

```text
First account
Bank SIB
Savings SIB
Bank IIB
Bank constructor
Savings IIB
Savings constructor
Second account
Bank IIB
Bank constructor
Savings IIB
Savings constructor
```

```mermaid
flowchart TD
    N["new Savings()"] --> Q{"First active use here?"}
    Q -->|Yes| P["Bank SIB"]
    P --> C["Savings SIB"]
    Q -->|No| O["Constructor chain reaches Object"]
    C --> O
    O --> B["Bank IIB and constructor body"]
    B --> S["Savings IIB and constructor body"]
    S --> D["Return new reference"]
    style P fill:#dbeafe,color:#1e3a8a
    style C fill:#dbeafe,color:#1e3a8a
    style B fill:#dcfce7,color:#14532d
    style S fill:#dcfce7,color:#14532d
```

**How to predict it on paper**

1. Write down the classes whose static initialization is still pending. In this fresh run, Bank precedes Savings.
2. Follow constructor calls upward from Savings to Bank to Object. The parent constructor works on the same object.
3. Read the visible instance work on the way back. Bank finishes its part before Savings runs its IIB.
4. On the second creation, cross out both static lines. Repeat the instance work.

**Technical clarification** — Sir described the IIB as the “second line” after `super()`. This is a useful memory aid. It is not a method named `IIB()` that you invoke. All instance field initializers and instance blocks of the current class run in source order after superclass construction. A constructor using `this(...)` delegates that work.

### Program 10 · Multiple IIBs and a field initializer 🔍 Added trace

```java
class FieldOrder {
    int value = 10;
    { value += 5; System.out.println("First block " + value); }
    FieldOrder() { System.out.println("Constructor " + value); }
    { value *= 2; System.out.println("Second block " + value); }
    public static void main(String[] args) {
        new FieldOrder();
    }
}
```

**Output**

```text
First block 15
Second block 30
Constructor 30
```

| Stage | Value |
|---|---:|
| JVM gives the instance field its default | 0 |
| Explicit field initializer | 10 |
| First block adds 5 | 15 |
| Second block doubles it | 30 |
| Remaining constructor body reads it | 30 |

The second block is below the constructor in the file.

It still runs before the constructor's print.

Swapping the blocks gives `10 × 2 + 5 = 25`.

That is why **source order matters within each group**.

### SIB vs IIB vs constructor

| Feature | SIB | IIB | Constructor |
|---|---|---|---|
| Syntax | `static { }` | `{ }` | `Account() { }` |
| Scope of work | Shared class setup | Common per-instance setup | Initialize this instance, often from input |
| Accepts parameters directly | No | No | Yes |
| Can use `this` directly | No | Yes | Yes, subject to construction rules |
| Can access instance fields | Through an object reference | Directly | Directly |
| Multiple declarations | Yes | Yes | Yes, with different parameter lists |
| Needs creating an instance | No | Runs during ordinary construction | Invoked during construction |
| Typical example | Prepare a catalogue | Assign a sequence number | Store the supplied name and type |

Sir asked the class to try both blocks, answer aloud and explain the order to someone else.

He invited students on the last benches to walk through the program. A good self-test is to explain the second object without looking at the output.

<a id="lesson-26-counter"></a>

## 5 🏏 Practical use case · Count viewers on an OTT platform

The class suggested GST and interest rates as examples of shared values.

Whether a rate belongs to a class or an individual account depends on the requirement.

Sir then asked how an IPL stream can show a viewer count, how a website can display visitors today and how a banking app can recognize a logged-in user.

The classroom model makes one simplifying assumption — **one new user object represents one visit**. A guest receives limited free access. A paid user supplies an ID and a name.

Both creation paths should increment the same counter.

### Program 11 · Five users become eight

```java
class ViewerDriver {
    public static void main(String[] args) {
        new Viewer("Guest1", "FREE");
        new Viewer("Guest2", "FREE");
        new Viewer("Guest3", "FREE");
        new Viewer("KW123", "Kodewala", "PAID");
        new Viewer("KW124", "Academy", "PAID");
        System.out.println("After first group = " + Viewer.liveUserCount);

        new Viewer("Guest4", "FREE");
        new Viewer("Guest5", "FREE");
        new Viewer("KW125", "Rahul", "PAID");
        System.out.println("After second group = " + Viewer.liveUserCount);
    }
}
class Viewer {
    static int liveUserCount = 0;
    String id;
    String name;
    String type;

    { liveUserCount++; }

    Viewer(String name, String type) {
        this.name = name;
        this.type = type;
    }
    Viewer(String id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }
}
```

**Output**

```text
After first group = 5
After second group = 8
```

**Read the important lines**

- `static int liveUserCount` creates one shared counter. The initializer sets it to zero when Viewer initializes.
- `id`, `name` and `type` are instance fields. Every viewer has independent values. A guest's unassigned ID remains `null`.
- `{ liveUserCount++; }` runs once as each Viewer is constructed. The increment belongs in the IIB because both constructors need it.
- The two-argument constructor sets guest details. The three-argument version also records an ID.
- `Viewer.liveUserCount` reads the shared total without needing a particular viewer reference.

```mermaid
flowchart LR
    A["Guest 1 · FREE"] -->|increment| C["Viewer.liveUserCount"]
    B["Guest 2 · FREE"] -->|increment| C
    D["KW123 · PAID"] -->|increment| C
    C --> T["3 after these three creations"]
    style C fill:#fef3c7,color:#78350f
```

| Event | Counter before | Counter after |
|---|---:|---:|
| Class initialization | — | 0 |
| Three guest creations | 0 | 3 |
| Two paid creations | 3 | 5 |
| Two additional guests | 5 | 7 |
| One additional paid viewer | 7 | 8 |

**What if the counter were an instance field?** Each object would start with its own zero and increment its own value to one. **What if the increment were inside an SIB?** Only the class initialization would increment it.

The key combination is shared storage and a per-object action.

### Program 12 · Why use a loop if we already know the total?

Sir anticipated the objection that anyone can count eight lines of code.

Real applications receive requests with different inputs over time. A loop imitates repeated requests without writing thousands of nearly identical lines.

```java
class RequestLoop {
    static class Session {
        static int created;
        final int number;
        { number = ++created; }
    }
    public static void main(String[] args) {
        for (int i = 1; i <= 10_000; i++) {
            Session user = new Session();
            if (i == 1 || i == 100 || i == 10_000) {
                System.out.println("Request " + i + " got number " + user.number);
            }
        }
        System.out.println("Total created = " + Session.created);
    }
}
```

**Output**

```text
Request 1 got number 1
Request 100 got number 100
Request 10000 got number 10000
Total created = 10000
```

**Final student doubt — Why is `user` not a duplicate variable after 10,000 iterations?**

There is one declaration in the source code.

The loop enters the block again on each iteration. A fresh local variable is initialized with the new reference each time.

Two declarations named `user` in the same overlapping local scope would be a compile-time error.

**Scope vs object lifetime** — Outside the loop body the local name is unavailable.

An object can live longer if a collection or another variable still references it.

An unreachable object becomes eligible for garbage collection.

Java does not guarantee immediate destruction at the closing brace.

The static counter survives these changes.

### Program 13 · The forgotten constructor bug

Sir asked why we cannot place the increment in every constructor.

We can, but it becomes easy to omit one when a new requirement arrives years later.

He joked about a Friday deployment followed by an early call reporting zero viewers.

```java
class MaintenanceDemo {
    static class Duplicated {
        static int count;
        Duplicated(String name) { count++; }
        Duplicated(int id, String name) { count++; }
        Duplicated() { } // A later change omitted the increment
    }
    static class Common {
        static int count;
        { count++; }
        Common(String name) { }
        Common(int id, String name) { }
        Common() { }
    }
    public static void main(String[] args) {
        new Duplicated("Guest");
        new Duplicated(7, "Member");
        new Duplicated();
        new Common("Guest");
        new Common(7, "Member");
        new Common();
        System.out.println("Duplicated logic = " + Duplicated.count);
        System.out.println("Common block = " + Common.count);
    }
}
```

**Output**

```text
Duplicated logic = 2
Common block = 3
```

The first two paths agree.

The third silently undercounts in `Duplicated`.

Both versions compile, which is why this bug is easy to miss.

The class with one shared initialization step covers the new path automatically.

**Sir's engineering advice** — A correct printout today is only part of the job.

Ask whether a future developer can add another constructor safely.

Keep constructors focused on establishing valid state.

Put complex business operations in named methods or services. A central constructor reached through `this(...)` can also remove duplication.

**Terminology** — Sir referred to adding a default constructor.

An explicitly written `Common()` is a **no-argument constructor**.

Java supplies a **default constructor** only when the class declares no constructors at all.

### Program 14 · Student question about counting free members separately

Sir suggested checking the user's type.

There is a timing trap.

In Program 11 the IIB runs before `this.type = type`.

At that point, the instance field is still `null`.

Use a common constructor or a later registration method when you need the supplied value.

```java
class Membership {
    static int total, free, paid;
    final String type;

    Membership() { this("FREE"); }
    Membership(String type) {
        if (!"FREE".equals(type) && !"PAID".equals(type)) {
            throw new IllegalArgumentException("Unknown membership");
        }
        this.type = type;
        total++;
        if ("FREE".equals(this.type)) free++;
        else paid++;
    }
    public static void main(String[] args) {
        new Membership();
        new Membership("PAID");
        new Membership("FREE");
        System.out.println("Total = " + total);
        System.out.println("Free = " + free);
        System.out.println("Paid = " + paid);
    }
}
```

**Output**

```text
Total = 3
Free = 2
Paid = 1
```

**Added solution** — The guest constructor delegates to the common constructor.

It validates the type before changing any counters.

The three successful registrations yield two free and one paid.

The check `total == free + paid` should hold after each completed registration in this single-threaded example.

### Program 15 · Visits vs active sessions 🔍 Extra backend example

Sir distinguished a match's cumulative audience from the number watching at one moment. A viewer who stays one minute and one who stays for hours can each add one visit.

Treat the streaming-platform story as an analogy.

The lecture does not establish how any named company computes its figures.

```java
class Audience {
    private final java.util.Set<String> active = new java.util.HashSet<>();
    private int starts;

    void join(String sessionId) {
        if (active.add(sessionId)) starts++;
    }
    void leave(String sessionId) { active.remove(sessionId); }
    void show() {
        System.out.println("Starts = " + starts + ", active = " + active.size());
    }
    public static void main(String[] args) {
        Audience match = new Audience();
        match.join("A");
        match.join("B");
        match.join("B");
        match.show();
        match.leave("A");
        match.show();
        match.join("A");
        match.show();
    }
}
```

**Output**

```text
Starts = 2, active = 2
Starts = 2, active = 1
Starts = 3, active = 2
```

| Event | What changes? |
|---|---|
| A and B join | Two sessions start. Both are active. |
| B sends the same join again | The set rejects an existing ID. Neither count grows. |
| A leaves | Only the active count falls. |
| A returns | A new session start is recorded. There are two active IDs again. |

**Production limitations** — An IIB may execute before a constructor later fails, so it can count failed attempts. A real service should track successful logins, logout and expiry.

An active session is also different from a unique person.

The examples are single-threaded.

Concurrent requests need coordinated updates, and a static field alone cannot aggregate counts across multiple servers.

<a id="lesson-26-puzzle"></a>

## 6 🎯 Sir's interview challenge · Combine SIB, IIB, inheritance and chaining

Sir recommended practising output questions with all these features together.

This added puzzle follows that advice.

Cover the output, write your prediction, then explain how many objects were created.

### Program 16 · Two new expressions, three child constructor executions

```java
class Puzzle {
    static { System.out.println("Driver SIB"); }
    public static void main(String[] args) {
        System.out.println("main begins");
        new Child();
        System.out.println("---");
        new Child(7);
        System.out.println("main ends");
    }
}
class Parent {
    static { System.out.println("Parent SIB"); }
    { System.out.println("Parent IIB"); }
    Parent() { System.out.println("Parent body"); }
}
class Child extends Parent {
    static { System.out.println("Child SIB"); }
    { System.out.println("Child IIB"); }
    Child() {
        this(42);
        System.out.println("Child no-arg body");
    }
    Child(int n) {
        super();
        System.out.println("Child int body " + n);
    }
}
```

**Output**

```text
Driver SIB
main begins
Parent SIB
Child SIB
Parent IIB
Parent body
Child IIB
Child int body 42
Child no-arg body
---
Parent IIB
Parent body
Child IIB
Child int body 7
main ends
```

**First object**

1. Puzzle initializes before its own main. Parent and Child initialize when the first `new Child()` is reached.
2. `Child()` delegates to `Child(42)`. The call does not create a second Child.
3. `Child(int)` calls `Parent()`. The implicit call to Object returns. Parent's IIB and constructor body run.
4. Child's IIB runs once. The integer constructor prints 42.
5. Control returns to the no-argument constructor, which prints its remaining line. No second Child IIB runs.

**Second object** — `new Child(7)` goes straight to the integer constructor. Repeat Parent and Child instance work. Skip the static blocks and the no-argument Child body.

| Item | Total |
|---|---:|
| Child objects | 2 |
| Parent SIB / Child SIB | 1 each |
| Parent IIB / Child IIB | 2 each |
| Parent constructor body | 2 |
| Child integer constructor body | 2 |
| Child no-argument constructor body | 1 |

**The interview trap** — Counting constructor bodies gives three Child body executions. Counting Child IIB executions gives two. Always track the object being constructed when you see `this(...)`.

<a id="lesson-26-revision"></a>

## 7 📝 Last-minute interview revision

| Interview question | Answer you can say aloud |
|---|---|
| Can a static block run without any object? | Yes. A call to a static method declared by the class can trigger initialization. |
| Does a static block always execute before main? | The entry class initializes before its main. Another class can initialize later, when the running program first needs it. |
| Can we write multiple initialization blocks? | Yes. Within each class, each category follows its own source order together with the corresponding field initializers. |
| Can we call an IIB directly? | No. It has no name or parameters. Java executes it as part of instance initialization. |
| Does a subclass inherit its parent's IIB as a method? | No. The parent initialization runs through superclass construction. |
| Why does `this()` not run the IIB twice? | The chain delegates initialization to the constructor that calls the superclass. The delegating constructor resumes with its remaining statements. |
| Can an IIB see the constructor parameter? | A parameter belongs to the constructor's scope. The separate IIB can see instance fields, which may still have default values. |
| How do you count created objects? | In the classroom model, use a shared static counter and increment it once per instance. For completed registrations, count after successful validation. |
| Why does `intern()` sometimes appear to change a reference? | It can register the receiver itself as the canonical object. It never reassigns the caller's local variable. |

### 🧪 Extra compiler practice

Try these edits separately and restore the original after each test.

| Edit | Why it fails | How to fix it |
|---|---|---|
| Put `System.out.println(this);` in the static block of Program 8 | Static context has no current instance. | Print an instance inside the IIB or an instance method. |
| Read `user.number` after the loop in Program 12 | The local name has gone out of scope. | Retain the required value in a variable declared outside the loop. |
| Declare `Session user` a second time in the same loop body | The local declarations overlap. | Assign to the existing variable or choose another name. |
| Change `this(42)` in Program 16 to `this()` | A constructor cannot delegate to itself recursively. | Provide a chain that eventually invokes a superclass constructor. |

### ✅ Practice before the next class

- [ ] Redraw the two String pool cases and state whether the caller's variable changed.
- [ ] Run the Driver with zero, one and four User objects.
- [ ] Move the static blocks below main, then swap two blocks of the same kind.
- [ ] Add a third viewer constructor and check the counter.
- [ ] Predict the puzzle output with `new Child(7)` first and `new Child()` second.
- [ ] Explain the last student's loop question without saying the object is immediately destroyed.

Sir ended by asking everyone to keep practising. His recurring method for this class was to **predict, print, trace, then explain the order**.

### 📚 References for the technical clarifications

[Java 21 · String.intern](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html#intern()) · [JLS 12.4 · Class initialization](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.4) · [JLS 12.5 · Creation of new class instances](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.5) · [Java 25 · Flexible constructor bodies](https://docs.oracle.com/en/java/javase/25/language/flexible-constructor-bodies.html)

---

[← Previous](25-Final-Keyword-Day-26.md) · [Class index](README.md) · [Next →](27-Encapsulation-Day-28.md)
