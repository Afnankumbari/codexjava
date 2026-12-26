<a id="lesson-25"></a>

## 25 - Final Keyword - Day 26

[← Previous](24-Basic-String-Concepts-Day-25.md) · [Class index](README.md) · [Next →](26-Static-and-Instance-Initialization-Blocks-Day-27.md)

**📖 What does final mean?**

A `final` variable can be assigned only once. A final method cannot be overridden. A final class cannot be extended.

A final reference always points to the same object after assignment. The object itself may still allow changes.

**💡 Example** — You can add a book to a final `ArrayList`. You cannot assign a new list to the same final variable.

# ☕ Final keyword day 26

**Core Java • Kodewala**

**Can a `final` object change?** Try `final StringBuilder sb = new StringBuilder("Kodewala");`. You can call `sb.append(" Academy")`. You cannot assign `sb = new StringBuilder()` again. The variable holds a fixed reference, while the object can still change. This one example connects both halves of the class.

> **Coverage** · These notes follow the available auto-captions from the opening recap through the test announcement. Screen previews showed the Word notes, the inheritance example in Eclipse, a query method and the closing comparison. Full-size playback stalled. Small or screen-only details may be missing. Class programs below are **reconstructions** with simplified names and test inputs. Outputs come from running them on Java 21. Diagrams, interview wording, corrections and extra exercises are study aids.

**Jump to** [String recap](#lesson-25-recap) · [The three rules](#lesson-25-final) · [Overloading](#lesson-25-overload) · [Mutable text](#lesson-25-mutable) · [SQL project](#lesson-25-sql) · [Equality](#lesson-25-equals) · [Threads](#lesson-25-threads) · [Revision](#lesson-25-revision)

<a id="lesson-25-recap"></a>

## 1 🧠 Day 25 recap · What exactly changes?

After the class sorted out a microphone echo, Sir returned to a student's question about **immutability**.

When a line appears to change a name, check whether the characters changed inside the old object or the variable started referring to a different object.

**Interview definition** — An immutable object keeps the same visible state after creation. A variable can later refer to another object.

### Program 1 · Product name, identity and content

```java
class ProductName {
    public static void main(String[] args) {
        String a = "Laptop";
        String b = "Laptop";
        String c = new String("Laptop");
        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(a.equals(c));
        a = a.concat(" Pro");
        System.out.println(a);
        System.out.println(b);
    }
}
```

**Output**

```text
true
false
true
Laptop Pro
Laptop
```

| Line or expression | What happens |
|---|---|
| `a` and `b` | Both literals resolve to the same interned string. |
| `new String("Laptop")` | Creates a distinct String object with equal text. |
| `a == c` | Compares the two references. They identify different objects. |
| `a.equals(c)` | String compares character content, including case. |
| `a = a.concat(" Pro")` | The result goes into `a`. The reference held by `b` is untouched. |

```mermaid
flowchart LR
    A["a after concat"] --> P["Laptop Pro"]
    B["b"] --> L["Pooled Laptop"]
    C["c"] --> N["Separate Laptop"]
    A -. "before concat" .-> L
    style L fill:#dcfce7,color:#14532d
    style N fill:#fef3c7,color:#78350f
    style P fill:#dbeafe,color:#1e3a8a
```

**Sir's usage tip** — Use a literal when you need a fixed name.

Use `new String(existing)` only when distinct identity is genuinely required.

For everyday business logic, comparing product names by content is usually appropriate.

**Memory clarification** — SCP means **String Constant Pool**.

It lets equal literals reuse a canonical String.

Pooled strings are also heap objects on modern JVMs.

The diagram separates identities, not physical memory regions.

**Class question — Does `equals()` always compare content?** No.

The implementation inherited from `Object` compares identity.

String overrides it.

Two other classes may define equality differently.

For primitives, `==` compares values.

**Sir's interview advice** — Avoid memorising “equals means content.” Open `Object.equals` and then `String.equals` in Eclipse. Explain which implementation runs. Sir stressed that strong fundamentals alone cannot guarantee selection, but weak fundamentals can cost you an interview.

### Program 2 · Compile-time folding vs runtime concatenation

**Added check for the recap** — Predict the output before running it.

```java
class Folding {
    static String prefix = "Kode";
    public static void main(String[] args) {
        String full = "Kodewala";
        final String fixed = "Kode";
        System.out.println(full == ("Kode" + "wala"));
        System.out.println(full == (fixed + "wala"));
        System.out.println(full == (prefix + "wala"));
        System.out.println(full.equals(prefix + "wala"));
    }
}
```

**Output**

```text
true
true
false
true
```

1. The literal expression is a compile-time constant and is interned.
2. `fixed` is a final String initialized with a constant expression, so it qualifies too.
3. The field `prefix` can be reassigned. Its concatenation runs at runtime and produces a distinct String.
4. The resulting text still matches.

> 🔎 **Correction** — `static` means the field belongs to the class. It does not guarantee compile-time folding. Even `final String s = readName();` would receive its value at runtime.

<a id="lesson-25-final"></a>

## 2 🔐 What does the final keyword restrict?

Sir pointed to `final` in the declaration of `String`. His memory trick was a final exam with no reattempt. In Java, first identify **which declaration** has the modifier.

> **Interview answer** — `final` is a Java modifier that restricts how a declaration can be used. A final class cannot be subclassed, a final instance method cannot be overridden, and a final variable can be assigned only once.

| Declaration | Compiler prevents | Still allowed |
|---|---|---|
| `final class Account` | Extending `Account` | Creating instances when a constructor is accessible |
| `final void check()` | Replacing that inherited implementation in a subclass | Calling it or adding an overload |
| `final int limit` | Assigning another value after initialization | Reading and using the value |
| `final StringBuilder sb` | Pointing `sb` at a different object or assigning `null` again | Modifying the builder through its methods |

### Program 3 · Who is the parent of AccountManager?

**Inheritance** lets a subclass acquire accessible members of a superclass and add or specialize behaviour. In Java, `extends` declares the superclass relationship between classes.

```java
class AccountManager {
    void doSomething() {
        System.out.println("Managing account");
    }
    public static void main(String[] args) {
        System.out.println(AccountManager.class.getSuperclass().getSimpleName());
        System.out.println(Account.class.getSuperclass().getSimpleName());
        new Account().doSomething();
    }
}
final class Account extends AccountManager {}
```

**Output**

```text
Object
AccountManager
Managing account
```

- `AccountManager` declares no superclass. For an ordinary class like this, Java supplies `Object`.
- `Account` explicitly extends `AccountManager`. An Account can call the inherited method.
- `Account` is final here. It can **have a parent**. It cannot have a subclass.

**Class moment** — Sir joked in Hindi about who looks after someone with no one above them. The Java answer was `Object`. Remember the exception to the joke — `Object` itself has no superclass.

**Recreate the Eclipse error** — Move `final` from `Account` to `AccountManager`.

The compiler rejects `extends AccountManager`.

Hover over the underline.

If the parent is intentionally closed, remove the inheritance relationship.

If you own the parent and extension is intended, reconsider the modifier.

**Why is String final?** Other classes cannot masquerade as String subclasses with altered behaviour.

That supports predictable equality and safe sharing of pooled values.

String also protects its internal state. A final class alone can still expose mutating methods, as StringBuilder demonstrates.

### Program 4 · Protect one method and customize another

**Overriding** means a subclass supplies its own implementation of an inherited, overridable instance method with a matching signature and compatible return type.

Sir compared this to parents choosing an Android phone and a child preferring an iPhone. Now imagine one decision is fixed and one is open.

```java
class PhoneDemo {
    static class Parent {
        final void doSomething1() { System.out.println("Check budget"); }
        void doSomething2() { System.out.println("Android"); }
    }
    static class Child extends Parent {
        @Override
        void doSomething2() { System.out.println("iPhone"); }
    }
    public static void main(String[] args) {
        Parent choice = new Child();
        choice.doSomething1();
        choice.doSomething2();
    }
}
```

**Output**

```text
Check budget
iPhone
```

**Dry run** — The reference type is `Parent`.

The actual object is a `Child`.

The first call uses the inherited final method.

The second selects the child's implementation at runtime.

The parent's code remains intact.

Trying to override `doSomething1()` causes a compile-time error, even without `@Override`.

### Program 5 · Fixed limit and changing transaction total

Sir started with a maximum value and switched to an example of a ₹1,00,000 UPI limit. This is a **classroom assumption**. The caller supplies the amount already spent in the example period.

```java
class PaymentPolicy {
    static final int UPI_LIMIT = 100_000;
    static boolean allowed(int spent, int amount) {
        return spent >= 0 && spent <= UPI_LIMIT
            && amount > 0 && amount <= UPI_LIMIT - spent;
    }
    public static void main(String[] args) {
        System.out.println(allowed(80_000, 20_000));
        System.out.println(allowed(80_000, 20_001));
    }
}
```

**Output**

```text
true
false
```

The remaining allowance is `100000 - 80000 = 20000`. The first request uses exactly that amount. The next input exceeds it by one rupee. The method tests two independent cases and does not record transactions. Writing `UPI_LIMIT = 200_000;` would fail compilation.

| Java naming convention | Class example |
|---|---|
| Class names use UpperCamelCase | `AccountManager` |
| Methods and variables use lowerCamelCase | `generateQuery`, `employeeId` |
| Constants use UPPER_SNAKE_CASE | `UPI_LIMIT`, `MAX_RETRIES` |

Sir pointed out that these conventions predate many students in the room. Capital letters communicate intent to readers. The compiler enforces the modifier.

### Program 6 · Blank final and final reference 🔍 Extra interview example

```java
class Receipt {
    final int id;
    final StringBuilder lines = new StringBuilder();
    Receipt(int id) { this.id = id; }
    public static void main(String[] args) {
        Receipt a = new Receipt(101);
        Receipt b = new Receipt(102);
        a.lines.append("Paid");
        System.out.println(a.id + " " + a.lines);
        System.out.println(b.id + " " + b.lines.length());
    }
}
```

**Output**

```text
101 Paid
102 0
```

- `id` is a **blank final** field. Its declaration has no initializer. Each constructor path that completes normally must initialize it exactly once.
- `this.id = id` copies the parameter into this receipt's field. Each receipt may have a different ID.
- Each receipt has its own builder. Appending to the first leaves the second empty.
- A Java **constant variable** has a narrower definition. It must be final, have primitive or String type, and be initialized with a constant expression. Neither field here qualifies.

<a id="lesson-25-overload"></a>

## 3 🙋 Student doubt · Can we overload a final method?

**Yes.** Overloading provides multiple methods with the same name and different parameter lists. The compiler chooses a suitable signature using the arguments at the call site.

### Program 7 · Change the count, type or order

```java
class OverloadDemo {
    final void show(int n) { System.out.println("int"); }
    private void show(String s) { System.out.println("String"); }
    void show(int n, String s) { System.out.println("int then String"); }
    static void show(String s, int n) { System.out.println("String then int"); }
    public static void main(String[] args) {
        OverloadDemo d = new OverloadDemo();
        d.show(1);
        d.show("A");
        d.show(1, "A");
        OverloadDemo.show("A", 1);
    }
}
```

**Output**

```text
int
String
int then String
String then int
```

The second call changes the type.

The third changes the number of arguments.

The fourth swaps two **different types**.

Renaming parameters or swapping two `int` parameter names leaves the signature unchanged.

| Question | Overloading | Overriding |
|---|---|---|
| Where? | Often in one class, inherited overloads are possible | Across an inheritance relationship |
| Parameters | Different lists | Matching signature in this example |
| Selection | Compile time | Runtime dispatch for overridable instance methods |
| What does final do? | Allows another signature | Blocks a replacement implementation |

**Class exchange** — A student pressed Sir about modifiers.

He joked that students had ChatGPT while he was relying on his brain, and encouraged them to verify the answer.

Changing only the return type, access level, `static` or `final` cannot create an overload.

The private overload above is callable from inside its own class.


<a id="lesson-25-mutable"></a>

## 4 🛠️ What if the name changes 10,000 times?

A student suggested `StringBuffer`.

Sir first asked why a String would be a poor fit for repeated changes.

You can get the correct result using strings, but each growing concatenation may copy the accumulated text again.

**Mutable** means an object's state can change after creation. **StringBuilder** is a mutable sequence of characters designed for operations such as appending, inserting and deleting text. **StringBuffer** offers similar operations with synchronization for shared use.

### Program 8 · Ignoring a return value has two different effects

```java
class Academy {
    public static void main(String[] args) {
        String name = "Kodewala";
        name.concat(" Academy");
        System.out.println(name);
        name = name.concat(" Academy");
        System.out.println(name);

        StringBuilder sb = new StringBuilder("Kodewala");
        StringBuilder returned = sb.append(" Academy");
        System.out.println(sb);
        System.out.println(sb == returned);
    }
}
```

**Output**

```text
Kodewala
Kodewala Academy
Kodewala Academy
true
```

| Step | Variable | Explanation |
|---|---|---|
| Ignore `concat` result | `name` still contains Kodewala | The original String cannot grow. |
| Save `concat` result | `name` now refers to Kodewala Academy | The variable is reassigned. |
| Call `append` | `sb` contains Kodewala Academy | The builder changes its own contents. |
| Inspect the return | `sb == returned` is true | The return value allows chaining such as `sb.append(" A").append(" B")`. |

### 🗳️ Sir's object-count poll · One, three or four?

Focus on the **two builder lines** above, considered separately. Some students answered three. Sir asked whether anyone wanted to vote for four.

```mermaid
flowchart LR
    X["Literal Kodewala"] -->|initial text| B["One StringBuilder"]
    Y["Literal with space and Academy"] -->|append| B
    S["sb"] --> B
    R["returned"] --> B
    style B fill:#fef3c7,color:#78350f
```

- **Three relevant objects** in the simplified diagram means two distinct String literals and one builder. The literals may already be pooled, as they are in the combined example.
- **One explicit new builder** is created. The constructor and append parameters temporarily hold references. A parameter is not an extra copy of the String.
- There is no fourth builder or combined String required by `append`. Converting the builder to a String later is a separate operation.
- **Technical clarification** — Internal storage may grow and allocate an array. Printing may also create a String. A classroom reference diagram cannot predict every JVM allocation.

### Program 9 · Ten updates in the debugger

```java
class LoopDemo {
    public static void main(String[] args) {
        String text = "";
        StringBuilder sb = new StringBuilder();
        StringBuilder original = sb;
        for (int i = 0; i < 10; i++) {
            text = text.concat("A");
            sb.append("A");
        }
        System.out.println(text);
        System.out.println(sb);
        System.out.println(sb == original);
    }
}
```

**Output**

```text
AAAAAAAAAA
AAAAAAAAAA
true
```

| After iteration | String result | Builder contents | Same builder? |
|---|---|---|---|
| Before loop | empty | empty | Yes |
| 1 | A | A | Yes |
| 2 | AA | AA | Yes |
| 3 | AAA | AAA | Yes |
| 10 | AAAAAAAAAA | AAAAAAAAAA | Yes |

**Eclipse practice from class**

1. Put a breakpoint on `sb.append("A")` and choose **Debug As → Java Application**.
2. Open **Window → Show View → Variables** if the Variables view is hidden.
3. Inspect `i`, `text`, `sb` and `original`. Press **F6** to step over the append. Watch both builder references show the same updated text.
4. Resume to the next breakpoint. Compare object identities between iterations. Sir encouraged students to trace the program whenever a verbal explanation felt confusing.

**Extra performance intuition** — Growing by one character each time gives String results of lengths 1 through 10. That totals 55 characters across the results. For n such iterations, repeated full copying can take quadratic time. A builder grows its storage as needed, with amortized linear work for n single-character appends. A short one-off expression like `first + " " + last` is still easy to read and perfectly reasonable.

<a id="lesson-25-sql"></a>

## 5 🗃️ Class project · Generate a different SQL query per request

**SQL** stands for **Structured Query Language**. A dynamic query is a statement whose structure is assembled at runtime according to the request.

Sir used an employee table because different callers may supply a salary, an employee ID, both or neither.

**Requirement** — Salary gets first preference. A positive salary wins even if an ID is supplied. Otherwise check the ID. With no filter, the exercise returns the query for all employees.

```mermaid
flowchart TD
    A["Start with SELECT * FROM employee"] --> B{"salary > 0?"}
    B -->|Yes| C["Append salary filter"]
    B -->|No| D{"ID supplied?"}
    D -->|Yes| E["Append ID filter"]
    D -->|No| F["Leave query unfiltered"]
    C --> G["Append semicolon and return"]
    E --> G
    F --> G
    style B fill:#dbeafe,color:#1e3a8a
    style D fill:#fef3c7,color:#78350f
```

### Program 10 · QueryGenerator and the calling class

**Reconstruction** — The example keeps the non-static method, builder return type and ₹12,000 test case. A nullable `Integer` stands in for an optional numeric ID.

It prints SQL only.

No database is required.

```java
class QueryDriver {
    public static void main(String[] args) {
        QueryGenerator generator = new QueryGenerator();
        StringBuilder result = generator.generateQuery(12_000, null);
        System.out.println(result);
        System.out.println(generator.generateQuery(0, 101));
        System.out.println(generator.generateQuery(0, null));
        System.out.println(generator.generateQuery(12_000, 101));
    }
}

class QueryGenerator {
    StringBuilder generateQuery(int salary, Integer employeeId) {
        StringBuilder query = new StringBuilder("SELECT * FROM employee");
        if (salary > 0) {
            query.append(" WHERE salary = ").append(salary);
        } else if (employeeId != null) {
            query.append(" WHERE emp_id = ").append(employeeId);
        }
        return query.append(';');
    }
}
```

**Output**

```text
SELECT * FROM employee WHERE salary = 12000;
SELECT * FROM employee WHERE emp_id = 101;
SELECT * FROM employee;
SELECT * FROM employee WHERE salary = 12000;
```

**Walk through the code**

1. `main` creates a `QueryGenerator` because `generateQuery` is an instance method. This answers Sir's question about how to call it from a static method.
2. Each call creates a fresh local `query`. Reusing `generator` does not carry the last customer's filters into the next request.
3. The base statement already works without a filter. Each optional clause starts with a space so the SQL words stay separated.
4. `salary > 0` implements the classroom rule that zero means missing. `Integer` can represent a missing ID with `null`.
5. The `else if` makes the branches exclusive. Two independent `if` blocks could append two `WHERE` keywords.
6. When neither branch runs, no empty `WHERE` is added. Every path appends the terminator and returns the same builder.

| Salary | ID | First test | ID test | Rows requested |
|---|---|---|---|---|
| 12000 | null | True | Skipped | Matching salary |
| 0 | 101 | False | True | Matching ID |
| 0 | null | False | False | All employees |
| 12000 | 101 | True | Skipped | Matching salary only |

**Sir's scale example** — Think about the same loop for one lakh customers, then a service handling many more requests.

Repeated copying can increase memory pressure and garbage collection.

The warning about a quick crash was illustrative.

An actual failure time would need measurement.

This code uses **one builder per call**, never one global builder for every customer.

### Program 11 · Additional backend practice with parameter placeholders

In an application, build the SQL structure from fixed fragments and bind input values separately through JDBC.

This version returns an immutable query description.

It also makes it easy to test which value would be bound.

```java
class BoundQuery {
    record Plan(String sql, Integer parameter) {}
    static Plan build(int salary, Integer id) {
        StringBuilder sql = new StringBuilder("SELECT * FROM employee");
        Integer parameter = null;
        if (salary > 0) {
            sql.append(" WHERE salary = ?");
            parameter = salary;
        } else if (id != null) {
            sql.append(" WHERE emp_id = ?");
            parameter = id;
        }
        return new Plan(sql.toString(), parameter);
    }
    public static void main(String[] args) {
        System.out.println(build(12000, 101));
        System.out.println(build(0, 101));
        System.out.println(build(0, null));
    }
}
```

**Output**

```text
Plan[sql=SELECT * FROM employee WHERE salary = ?, parameter=12000]
Plan[sql=SELECT * FROM employee WHERE emp_id = ?, parameter=101]
Plan[sql=SELECT * FROM employee, parameter=null]
```

Here `?` marks a parameter.

With an open JDBC connection, create a `PreparedStatement` using `plan.sql()`.

When `plan.parameter()` is present, call `statement.setInt(1, plan.parameter())` before executing.

The unfiltered plan has no parameter to bind. A real employee service should check access and limit the number of rows returned.

If zero is a valid salary, use an explicit missing value instead of this exercise's zero convention.

<a id="lesson-25-equals"></a>

## 6 🔍 Student doubt · Why can two builders print the same text and compare false?

During practice, a student asked about `equals`. Sir checked the comparison and suggested converting the builders to strings. The crucial step is to check the type of **both** operands.

### Program 12 · Five ways to compare

```java
class CompareText {
    public static void main(String[] args) {
        StringBuilder a = new StringBuilder("Java");
        StringBuilder b = new StringBuilder("Java");
        StringBuilder alias = a;
        System.out.println(a.equals(b));
        System.out.println(a.equals(alias));
        System.out.println(a.toString().equals(b));
        System.out.println(a.toString().equals(b.toString()));
        System.out.println(a.compareTo(b) == 0);
        String snapshot = a.toString();
        a.append(" 21");
        System.out.println(snapshot);
        System.out.println(alias);
    }
}
```

**Output**

```text
false
true
false
true
true
Java
Java 21
```

| Expression | Reason |
|---|---|
| `a.equals(b)` | Builder inherits `Object.equals`. These are two objects. |
| `a.equals(alias)` | Two variables refer to one object. |
| `a.toString().equals(b)` | String equality needs the other operand to be a String. |
| Convert both | Both snapshots contain the same characters. |
| `compareTo` returns zero | Java 21 builders support lexicographic comparison. This extra check compares their contents. |
| Last two prints | The String snapshot stays fixed. The alias observes the mutation. |

**Extra shortcut** — If one side is already a String, `"Java".contentEquals(b)` checks the characters directly. `StringBuffer` also inherits identity-based `equals`.

### Program 13 · Method practice suggested in class

Sir encouraged students to try more methods. This added exercise shows the state after each edit.

```java
class EditPractice {
    public static void main(String[] args) {
        StringBuilder s = new StringBuilder("Jva");
        System.out.println(s.insert(1, 'a'));
        System.out.println(s.append(" SE"));
        System.out.println(s.replace(5, 7, "Core"));
        System.out.println(s.delete(4, 9));
        s.setCharAt(0, 'j');
        System.out.println(s.reverse());
        System.out.println(s.length());
    }
}
```

**Output**

```text
Java
Java SE
Java Core
Java
avaj
4
```

Indexes start at zero. `insert` fills the missing letter. `replace(5, 7, ...)` covers indexes 5 and 6. `delete(4, 9)` removes the space and Core.

Both methods exclude the end index. `setCharAt` changes one character. `reverse` rearranges the same builder. `length()` counts occupied UTF-16 units, while `capacity()` measures available storage before further growth. `trimToSize()` asks the implementation to release unused space.

<a id="lesson-25-threads"></a>

## 7 🧵 StringBuilder vs StringBuffer vs String

**Thread** — A path of execution inside a program. Multiple threads may access the same object.

**Thread safety** — An object is thread-safe when concurrent use according to its contract preserves correct behaviour.

**Synchronization** — For a synchronized instance method, a thread must acquire the receiver object's monitor before running the method.

Another thread that needs the same monitor waits until it is released.

Sir opened the library implementations to compare `append` and `trimToSize`. Look for the `synchronized` modifier on StringBuffer operations. StringBuilder has no built-in synchronization guarantee.

| Property | String | StringBuilder | StringBuffer |
|---|---|---|---|
| Can its text change? | No | Yes | Yes |
| Typical operation | Save the result of `concat` | `append` | `append` |
| `equals` | Character content | Identity | Identity |
| Shared access | Immutable contents can be shared | Coordinate concurrent edits externally | Individual operations are synchronized |
| Good choice | Fixed names and completed results | Local loops and request-specific queries | Shared mutable text when its locking fits |
| Performance consideration | Repeated growth can copy text | Usually preferred locally | Locking may add overhead |

### Program 14 · Same editing behaviour, different concurrency guarantees

```java
class BufferDemo {
    public static void main(String[] args) {
        StringBuilder one = new StringBuilder("Core");
        StringBuffer two = new StringBuffer("Core");
        one.append(" Java");
        two.append(" Java");
        System.out.println(one);
        System.out.println(two);
        System.out.println(one.toString().contentEquals(two));
    }
}
```

**Output**

```text
Core Java
Core Java
true
```

This run shows matching text. A single-threaded output cannot prove thread safety or measure performance.

### Program 15 · Extra demonstration of a shared buffer

```java
class SharedBuffer {
    public static void main(String[] args) throws InterruptedException {
        StringBuffer shared = new StringBuffer();
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) shared.append('A');
        };
        Thread first = new Thread(task);
        Thread second = new Thread(task);
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println(shared.length());
    }
}
```

**Output**

```text
2000
```

```mermaid
flowchart LR
    A["Thread 1"] --> L["Same buffer monitor"]
    B["Thread 2"] --> L
    L --> C["One append at a time"]
    C --> D["Both threads finish"]
    D --> E["Read length 2000"]
    style L fill:#ede9fe,color:#4c1d95
```

1. Both tasks share one buffer. Each performs 1,000 single-character appends.
2. The threads may alternate in any order. Each append on this buffer is protected.
3. Both `join()` calls must finish before the length is read. Without waiting, the main thread could print an intermediate length.

**Student — What does synchronized mean?** Sir gave the one-thread-at-a-time explanation and deferred the full topic to multithreading.

The important detail is **the same lock**.

Threads using separate buffers can continue independently.

**Student — How can String be thread-safe without synchronized?** No thread can change a String's existing characters. Another thread holding the old reference still sees the original text. A shared variable updated by `name = name + "A"` is a separate issue. Two threads can read the same old value and lose one update.

**Interview correction** — Locking one operation does not automatically protect a sequence.

For example, another thread could clear a buffer between `length() > 0` and `charAt(0)`.

Protect both steps together on the same monitor when they must act as one.

Synchronization can introduce waiting, but a fixed speed ranking needs a workload and measurement.

## 8 📚 Closing instructions and practice

Sir gave practice breaks after the final keyword, the append example and the query generator.

He asked students to explore additional builder and buffer methods.

The call ended with an announcement that a class test link would follow in about two minutes and students should complete it.

The recording did not include the test questions.

<a id="lesson-25-revision"></a>

## 9 🎯 Interview revision

| Question | Answer to practise aloud |
|---|---|
| Can a final class extend another class? | Yes. Final prevents further subclassing of the class it modifies. |
| Can I create an object of a final class? | Yes, when I have access to an appropriate constructor. |
| Can I inherit a final method? | Yes, if accessible and inheritable. I can call it, but I cannot override it. |
| Can a final method be overloaded? | Yes. A different parameter list defines a separate method. |
| Does final make an object immutable? | No. It fixes the reference. The object's own API decides whether its state can change. |
| What is the difference between static and final? | Static associates a field with the class. Final restricts assignment. They can be combined. |
| Why prefer a builder inside a loop? | It accumulates text in one mutable object and avoids repeatedly copying the entire prefix. |
| Why does comparing two builders with equals fail? | They inherit identity equality. I can convert both to strings for a content comparison. |
| When would you use StringBuffer? | When threads need to share mutable text and its synchronized operations meet the requirement. |
| Why does the query use else if? | The salary filter wins. Checking the ID only in the remaining branch prevents two competing filters. |

### 🧪 Compiler practice · Predict the failure

Try these edits **one at a time**. Restore the original program after each experiment.

| Edit | What the compiler catches | Fix |
|---|---|---|
| Make `AccountManager` final in program 3 | `Account` extends a final class | Keep the intended parent extensible |
| Add `void doSomething1() {}` to Child | Attempts to override a final method | Customize `doSomething2` instead |
| Assign `UPI_LIMIT = 5;` in main | Reassignment of a final field | Use a separate variable for a changing amount |
| Remove `this.id = id;` in Receipt | Blank final field left uninitialized | Initialize it on every successful construction path |
| Add `double show(int n) { return n; }` in program 7 | Duplicate method signature | Change the parameter list or use a different method name |

**Run locally** — Copy one complete Java block into a file named after its first class. For program 10, keep both classes in `QueryDriver.java`.

```bash
javac QueryDriver.java
java QueryDriver
```

**Last check before the interview** — Explain how a `final StringBuilder` can change, why two builders with identical text can compare unequal, and why two simultaneous calls to `generateQuery` can safely use separate local builders.

These three answers connect assignment, identity and shared state.

### 📖 Java 21 references for the added explanations

[Final variables · JLS section 4.12.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.12.4) · [Classes and methods · JLS Chapter 8](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [Constant expressions · JLS section 15.29](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.29) · [String](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html) · [StringBuilder](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/StringBuilder.html) · [StringBuffer](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/StringBuffer.html)

---

[← Previous](24-Basic-String-Concepts-Day-25.md) · [Class index](README.md) · [Next →](26-Static-and-Instance-Initialization-Blocks-Day-27.md)
