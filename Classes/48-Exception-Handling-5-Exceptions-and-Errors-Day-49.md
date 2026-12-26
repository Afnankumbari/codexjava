<a id="lesson-48"></a>

## 48 - Exception Handling 5 - Exceptions and Errors - Day 49

[← Previous](47-Exception-Handling-4-Throw-Throws-and-Custom-Exceptions-Day-48.md) · [Class index](README.md) · [Next →](49-Collections-Framework-and-ArrayList-1-Day-50.md)

**📖 How do exceptions differ from errors?**

An **Exception** often describes a situation an application can handle. An **Error** usually means a serious problem that normal application code should not try to fix.

Both extend `Throwable`. A **try-with-resources** statement closes opened resources that implement `AutoCloseable`, even if the body throws an exception.

**💡 Example** — Use try-with-resources to read a file. If reading fails, Java still tries to close the file. Multiple resources close in reverse order.

# ☕ Java Backend Developer Class Notes — Day 49: Exception Handling (Part 5 — `Exception` vs. `Error`, `StackOverflowError`, `try-with-resources`, `AutoCloseable` vs. `Closeable` & Best Practices)

> **📺 Lecture Source:** Exception Handling 5 day 49
> **🎯 Phase 1 — Complete Chat Notes** *(Chronological coverage, zero timestamps, no invented lecture details.)*

---

## 🧭 1. Opening Recap & `Exception` vs. `Error` (Favorite Interview Question!)

* 🔄 **Closing the Exception Handling Module:** The instructor recapped Days 45–48 (what is an exception, why & who handles it, types of exceptions, custom exceptions, multi-catch, `throw` vs. `throws`) and introduced the classic interview topic: **`Exception` vs. `Error`**.

### 📖 Professional Interview Definitions
* **`Exception`** represents a problem that an application may be able to handle. For example, if a file is missing, ask the user to choose another file.
* **`Error`** usually means a serious problem, such as `OutOfMemoryError`. Java allows you to catch an error, but the program may be unable to continue safely.
* **Naming Convention:** Classes under `Exception` end with **`Exception`** (e.g., `NullPointerException`), while classes under `Error` end with **`Error`** (`OutOfMemoryError`, `StackOverflowError`, `VirtualMachineError`, `LinkageError`). Both inherit from **`java.lang.Throwable`**.

```mermaid
flowchart TD
    Thr["📦 java.lang.Throwable"]
    Ex["✅ java.lang.Exception<br/>Can handle programmatically (try-catch)<br/>Program recovers & continues"]
    Err["💥 java.lang.Error<br/>CANNOT recover programmatically!<br/>JVM crashes / terminates"]
    VME["🖥️ VirtualMachineError"]
    LE["🔗 LinkageError"]
    OOM["🗄️ OutOfMemoryError<br/>(Heap full — no space for new objects)"]
    SOF["📚 StackOverflowError<br/>(Stack full — infinite recursion)"]

    Thr --> Ex
    Thr --> Err
    Err --> VME
    Err --> LE
    VME --> OOM
    VME --> SOF

    style Thr fill:#dae8fc,stroke:#6c8ebf,color:#000
    style Ex fill:#d5e8d4,stroke:#82b366,color:#000
    style Err fill:#f8cecc,stroke:#b85450,stroke-width:2px,color:#000
    style VME fill:#fff2cc,stroke:#d6b656,color:#000
    style OOM fill:#f8cecc,stroke:#b85450,color:#000
    style SOF fill:#f8cecc,stroke:#b85450,color:#000
```

---

## 💥 2. `OutOfMemoryError` vs. `StackOverflowError` (Live Demo & Stack Frame Execution)

### 1️⃣ `OutOfMemoryError` (Heap Exhaustion)
* **Cause:** The **Heap** does not have enough space to allocate a new object (e.g., Heap capacity is 10,000 objects, all 10,000 are occupied and GC cannot reclaim them, and your code tries to create object #10,001).
* **Hierarchy:** `OutOfMemoryError` → `VirtualMachineError` → `Error` → `Throwable`.
* **RAM Subset Reminder:** JVM memory (Heap + Metaspace + Stack + PC Register, configured via `JAVA_OPTS` / VM args) is always a **subset of your computer's physical RAM** (e.g., on an 8 GB RAM machine, you cannot allocate a 16 GB Heap).

### 2️⃣ `StackOverflowError` (Live Screen-Share Reproduction!)
The instructor asked a student to share their screen and reproduce **`StackOverflowError`** live using mutual recursion (`m1()` calling `m2()`, and `m2()` calling `m1()`):

#### 💻 Verifiable Java Program #1: Reproducing `StackOverflowError`
```java
public class StackOverflowDemo {

    private void m1() {
        System.out.println("Inside m1()");
        m2(); // Calls m2()
    }

    private void m2() {
        System.out.println("Inside m2()");
        m1(); // Calls m1() -> Infinite recursion (no termination condition!)
    }

    public static void main(String[] args) {
        StackOverflowDemo demo = new StackOverflowDemo();
        demo.m1();
    }
}
```
#### 🖥️ Console Output
```text
Inside m1()
Inside m2()
Inside m1()
Inside m2()
... (thousands of calls) ...
Exception in thread "main" java.lang.StackOverflowError
	at StackOverflowDemo.m1(StackOverflowDemo.java:4)
	at StackOverflowDemo.m2(StackOverflowDemo.java:9)
	at StackOverflowDemo.m1(StackOverflowDemo.java:5)
	...
```

### 🧠 How JVM Stack Frames Work (Normal Execution vs. Infinite Recursion)
* Every time a method is called, the JVM creates a **Method Call Frame** (holding its **local variables**) and pushes it onto the **Stack**.
* **Normal Execution (No Infinite Recursion):** `main()` → `m1()` → `m2()`. Once `m2()` finishes, its frame is **popped/removed** from the Stack (and its local variables are automatically destroyed!), then `m1()` finishes and is popped, then `main()`.
* **Infinite Recursion (`m1()` ↔ `m2()`):** Neither method ever finishes! Frames pile up (`main` → `m1` → `m2` → `m1` → `m2` → … 10,000–20,000+ frames) until the Stack memory is completely full → **`java.lang.StackOverflowError`**!

```mermaid
flowchart LR
    subgraph Normal["✅ Normal Call Stack (LIFO Pop)"]
        direction BT
        N1["Frame 1: main()"]
        N2["Frame 2: m1()"]
        N3["Frame 3: m2() -> Finishes & Pops!"]
        N1 --> N2 --> N3
    end

    subgraph Overflow["💥 Infinite Recursion -> StackOverflowError"]
        direction BT
        O1["main()"]
        O2["m1()"]
        O3["m2()"]
        O4["m1()"]
        O5["m2() ... 10,000+ frames -> FULL!"]
        O1 --> O2 --> O3 --> O4 --> O5
    end

    style Normal fill:#d5e8d4,stroke:#82b366,color:#000
    style Overflow fill:#f8cecc,stroke:#b85450,color:#000
```

### 🙋 Student Doubts on Errors, RAM & Corporate Vocabulary ("Workaround")
* **Doubt #1:** *"Is a Compile-Time Error also a JVM `Error`?"*
  * **Answer:** **No!** A compile-time error comes from the **compiler (`javac`)** before the program even runs. `java.lang.Error` occurs inside the **JVM at runtime** after compilation.
* **Doubt #2:** *"If I upgrade my RAM to 32 GB, can I still get `OutOfMemoryError`?"*
  * **Answer (1 BHK vs. 8 BHK Analogy):** *"If 4 people live in a 1 BHK and you upgrade to an **8 BHK**, it feels spacious—until you invite **100 people** inside! Upgrading RAM delays OOM, but if your app leaks or creates enough objects to fill 32 GB, you will still hit `OutOfMemoryError`."*
* **Doubt #3:** *"How do we handle `OutOfMemoryError` in production—only via code or hardware?"*
  * **Answer — Corporate Keyword: `Workaround`!**
    1. **Workaround (Temporary Fix):** Apply an immediate fix (restart JVM, bump `-Xmx` Heap size) so business traffic isn't impacted. *(Managers frequently ask: "Can you apply a workaround right now?")*
    2. **Permanent Fix:** Analyze dumps, find the memory leak in code, fix it, and deploy (may take a day, a week, or months!).

---

## ✨ 3. Java 7 `try-with-resources` & `AutoCloseable` vs. `Closeable`

### 🚨 Why Java 7 Invented `try-with-resources`
* Developers often got **lazy** and forgot to write `finally` blocks to close DB/file connections (`fis.close()`).
* Unclosed connections stay alive as objects on the Heap → 1,000 users = 1,000 leaked connection objects → **Memory Leak → `OutOfMemoryError`** weeks later!
* 😄 **Instructor's AI & Laziness Joke:** *"Humans got lazy and stopped writing proper code → Google came → still lazy → now AI is entering our jobs! Similarly, developers forgot to write `finally`, so Java 7 introduced **`try-with-resources`** to close connections **automatically**!"*

### 📖 Professional Interview Definition
> **Try-with-resources** closes resources for you when the block ends, even if the code throws an exception. Each resource must implement `AutoCloseable`. Java closes them in reverse order.

### 💻 Verifiable Java Program #2: Traditional `finally` vs. Java 7 `try-with-resources`

```java
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TryWithResourcesDemo {

    public static void main(String[] args) {

        // ✅ Java 7+ try-with-resources: Multiple resources separated by semicolons!
        // Both 'fos' (and 'con' if added) are CLOSED AUTOMATICALLY whether exception occurs or not!
        try (FileOutputStream fos = new FileOutputStream("demo.txt")) {

            // Business logic (risky code)
            String name = null;
            System.out.println(name.charAt(0)); // 💥 Throws NPE -> fos.close() STILL runs automatically!

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("I/O error occurred!");
            e.printStackTrace();
        } catch (NullPointerException e) {
            System.out.println("Null value encountered — connection was STILL auto-closed!");
        }
        // Notice: NO finally block needed just to close 'fos'!

        // ❌ What if you put String inside try-with-resources?
        // try (String s = "hello") { }
        // COMPILE ERROR: "The resource type String does not implement java.lang.AutoCloseable"
    }
}
```

### 🔑 The Strict Rule for `try-with-resources`: `AutoCloseable` Interface!
* You can **ONLY** declare objects inside `try (...)` whose classes directly or indirectly implement **`java.lang.AutoCloseable`** (or **`java.io.Closeable`**, which extends `AutoCloseable`).
* **Hierarchy Verified in Eclipse:**
  `FileOutputStream` → `extends OutputStream` → `implements Closeable` → `extends AutoCloseable` (contains `void close()`)!
* `java.sql.Connection`, `FileInputStream`, `FileOutputStream`, `BufferedReader`, etc. all implement `AutoCloseable`, so you can even declare **multiple resources** inside `try (FileOutputStream fos = ...; Connection con = ...)` and Java closes all of them automatically!
* **Scenarios-Based Interview Question Highlighted:**
  > *"If I do NOT write a `finally` block, how can I still guarantee my DB/file connection gets closed?"* → **Use Java 7 `try-with-resources` (powered by `AutoCloseable`)!**

### 🙋 Student Doubt #4: Why Do Both `Closeable` and `AutoCloseable` Exist If Both Have `close()`?
* **`java.io.Closeable` (Java 5 / 1.5):** Introduced earlier for **manual closing** (`fis.close()` inside `finally`).
* **`java.lang.AutoCloseable` (Java 7 / 1.7):** Introduced specifically for **`try-with-resources`** so the JVM knows to call `close()` **automatically**! `Closeable` was updated in Java 7 to `extends AutoCloseable` so all existing Java 5 I/O classes automatically gained `try-with-resources` support. *(See Technical Correction #1 for the exact method-signature difference too!)*

---

## 🏆 4. Exception Handling Best Practices (Interview & Production Gold!)

The instructor asked the class: *"What are the best practices you follow while doing exception handling?"* and summarized the top industry rules:

1. **🚫 NEVER Silently Swallow/Consume an Exception:**
   * Writing an empty `catch` block—or *only* calling `e.printStackTrace()` without informing the caller—is a *"stupid idea"*! Remember: **the caller method cannot read your console logs!** Either handle/recover properly OR re-throw a meaningful business exception to the caller.
2. **🔒 Always Close Resources:** Use **`try-with-resources`** (or `finally`) for every DB connection, file stream, and socket.
3. **🎯 Catch Specific Exceptions First:** Avoid relying only on generic `catch (Exception e)` or `throws Exception`—always declare specific exceptions (`throws IOException, FileNotFoundException`) in method signatures so callers know the exact contract!
4. **👤 Separate Developer Logs from User-Friendly UI Messages:**
   * Never show `ArrayIndexOutOfBoundsException: Index 1` to an e-commerce customer!
   * Log the technical exception + error code for engineers, and show clean UI messages (*"Something went wrong, please try again"* or *"Unable to charge your credit card"*).
5. **⚖️ How to Decide Checked vs. Unchecked for Custom Exceptions:**
   * If a missing prerequisite means the process **cannot move forward at all** (like a missing config file → `FileNotFoundException`, or missing class → `ClassNotFoundException`), make it **Checked** so callers are forced to handle it.
6. **💼 What Does "Business Logic" Mean?**
   * *Student asked for clarity:* **Business logic** is simply **any code that performs the company's actual business requirement**—e.g., posting an Instagram comment, calculating interest, or even adding `itemPrice + GST` (`int total = a + b;`) on an e-commerce checkout!

---

## 🙋 5. Closing Student Doubts, Analogies & Announcements

* **Doubt #5 (`throw` vs. `throws` — Which is used more?):**
  * **Answer:** Neither is "more" or "less"—they work **together as a contract**! Whenever you `throw` an exception, declaring `throws` documents the contract for callers.
  * *"Everything we covered in these 5 days of Exception Handling isn't just enough for your interview—it will serve you for the next **20–30 years**!"*
* **Doubt #6 (Are "Memory Leak" and "Resource Leak" the same?):**
  * **Instructor's HR Analogy:** *"In corporate HR, some say 'I need 5 **resources**', some say '5 **engineers**', some say '5 **developers**'—they all mean humans! Similarly, a **resource** (connection, stream, object) occupies memory, so failing to close resources causes a resource leak / memory leak."* *(See Technical Correction #2 for the subtle OS-handle distinction!)*
* **Doubt #7 (Do developers ever write custom `Error` classes?):**
  * **Answer:** Normal Java application developers **never** write custom `Error` subclasses (only JVM/open-source/plugin framework engineers might).
* **Doubt #8 (What is `finalize()` in Memory Management?):**
  * **Answer:** A method in `Object` historically called by the Garbage Collector before destroying an object so it could clean up dependencies. *(Deprecated in modern Java—see Technical Correction #3!)*
* **📢 Closing Announcements:**
  * Exception Handling module is now **complete**! (And the same concepts apply across languages like Scala, Python, etc., just with different keywords.)
  * Text/ask doubts anytime during office hours—**"Do not call after 9:00 PM!"**
  * **5-minute break**, followed by the **Class Test** link sent in the group at **10:55 AM**.

---

## 🛠️ 6. Technical Corrections & Additional Explanations

> 💡 **[Additional Explanation — Beyond Lecture]:** Four sharp technical precisions to make your Day 49 interview answers airtight:

1. **Exact Technical Differences Between `AutoCloseable` and `Closeable`:**
   * Beyond Java 5 (manual) vs. Java 7 (auto), there are **two concrete API differences** interviewers love:
     1. **`close()` Exception Signature:** `AutoCloseable.close()` throws **`Exception`** (broad), whereas `Closeable.close()` throws **`IOException`** (specific to I/O).
     2. **Idempotency:** `Closeable.close()` is required to be **idempotent** (calling `close()` multiple times has no harmful side effects), whereas `AutoCloseable.close()` is *not* strictly required to be idempotent.
2. **Memory Leak vs. Resource Leak (Subtle System Distinction):**
   * While closely related (and resource leaks often cause memory leaks), a **Resource Leak** specifically refers to failing to release **finite OS/external handles** (DB connections, file descriptors, network sockets)—which can crash your app with *"Too many open files"* or *"Connection pool exhausted"* **even when plenty of Heap RAM is still free!**
3. **`Object.finalize()` Deprecation Timeline:**
   * *In lecture:* Mentioned as deprecated in Java 19.
   * *Exact JDK Timeline:* Deprecated in **Java 9**, deprecated **for removal in Java 18 (JEP 421)**. Modern replacements: **`try-with-resources` (`AutoCloseable`)** and **`java.lang.ref.Cleaner`**.
4. **2 Bonus `try-with-resources` Interview Facts:**
   * **Reverse Closing Order:** If you declare `try (ResourceA a = ...; ResourceB b = ...)`, Java closes them in **LIFO (reverse) order**: `b.close()` runs FIRST, then `a.close()`.
   * **Java 9 Enhancement:** In Java 9+, if a resource variable is already declared outside and is `final` or **effectively final**, you can write `try (fos) { ... }` without redeclaring a new local variable!

---

## 📊 7. Comparison Tables

### ⚖️ `Exception` vs. `Error`
| Feature | `java.lang.Exception` | `java.lang.Error` |
| :--- | :--- | :--- |
| **Recoverable Programmatically?** | ✅ **Yes** (`try-catch`) | ❌ **No** (JVM crashes/terminates) |
| **Types** | Checked & Unchecked | Always **Unchecked** |
| **Cause** | Application logic / invalid data / external I/O | Severe JVM / system resource exhaustion |
| **Examples** | `NullPointerException`, `IOException`, `SQLException` | `OutOfMemoryError`, `StackOverflowError`, `LinkageError` |
| **Custom Subclasses Written?** | ✅ Yes (heavily used in projects!) | ❌ Never in normal apps |

### ⚖️ `OutOfMemoryError` vs. `StackOverflowError`
| Feature | `OutOfMemoryError` | `StackOverflowError` |
| :--- | :--- | :--- |
| **JVM Memory Area Exhausted** | **Heap** (or Metaspace) | **Thread Stack** |
| **Primary Cause** | Too many objects / memory leaks / unclosed connections | Infinite recursion or excessively deep method calls |
| **Immediate Fix** | Restart + tune `-Xmx` + analyze Heap Dump | Fix missing recursion base/termination condition |

### ⚖️ `Closeable` (Java 5) vs. `AutoCloseable` (Java 7)
| Feature | `java.io.Closeable` | `java.lang.AutoCloseable` |
| :--- | :--- | :--- |
| **Introduced In** | Java 5 (1.5) | Java 7 (1.7) |
| **Package** | `java.io` | `java.lang` |
| **Inheritance** | `Closeable extends AutoCloseable` | Superinterface |
| **`close()` Signature** | `void close() throws IOException` | `void close() throws Exception` |
| **Idempotent Required?** | ✅ Yes | ❌ Not strictly required |

### ⚖️ Traditional `finally` vs. Java 7 `try-with-resources`
| Feature | `try-catch-finally` | `try-with-resources` (Java 7+) |
| :--- | :--- | :--- |
| **Resource Closing** | Manual (`fis.close()` inside `finally`) | **Automatic** (JVM calls `close()`) |
| **Boilerplate Code** | High (null checks + nested `try-catch` in `finally`) | Minimal & clean ✅ |
| **Requirement** | Works for any cleanup code | Resource MUST implement **`AutoCloseable`** |
| **Closing Order (Multiple Resources)** | Manual order you write | Automatic **reverse (LIFO)** order |

---

## 🌍 8. Real-World Java Backend Project Examples

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **JDBC / File Export in Spring Boot (`try-with-resources`):**
   ```java
   try (Connection con = dataSource.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM orders");
        ResultSet rs = ps.executeQuery()) {
       // Process rows -> rs, ps, and con close automatically in reverse order!
   }
   ```
2. **Preventing `StackOverflowError` in Spring Boot / Jackson JSON Serialization:**
   * A classic real-world `StackOverflowError` happens in **JPA bidirectional entities** (`Order` has `Customer`, and `Customer` has `List<Order>`). When Jackson serializes `Order` → `Customer` → `Order` → `Customer` infinitely, it crashes with `StackOverflowError` (solved using `@JsonManagedReference` / `@JsonBackReference` or DTOs!).

---

## 🎤 9. Java Backend Interview Questions & Professional Answers

**Q1. What is the difference between `Exception` and `Error` in Java?**
> **Professional Answer:** Both inherit from `java.lang.Throwable`, but an **`Exception`** represents an application-level condition that a program can catch and recover from using `try-catch` (e.g., `IOException`, `NullPointerException`). An **`Error`** represents a severe JVM or system-level failure (e.g., `OutOfMemoryError`, `StackOverflowError`) that applications should not try to catch because the JVM cannot reliably recover.

**Q2. What causes `StackOverflowError` vs. `OutOfMemoryError`?**
> **Professional Answer:** **`StackOverflowError`** occurs when a thread's **Stack** memory fills up—almost always due to **infinite recursion** (a method calling itself directly or indirectly without a termination base case). **`OutOfMemoryError`** occurs when the **Heap** (or Metaspace) runs out of space to allocate new objects, typically due to memory leaks, unclosed resources, or insufficient `-Xmx` sizing.

**Q3. If you don't write a `finally` block, how can you still guarantee that a DB or file connection is closed?**
> **Professional Answer:** Use Java 7's **`try-with-resources`** statement (`try (Connection con = ...) { ... }`). Any resource declared inside the `try(...)` parentheses whose class implements **`AutoCloseable`** (or `Closeable`) is automatically closed by the JVM in reverse order of declaration, regardless of whether an exception occurs.

**Q4. What is the difference between `Closeable` and `AutoCloseable`?**
> **Professional Answer:** `Closeable` (`java.io`, Java 5) extends `AutoCloseable` (`java.lang`, Java 7). `AutoCloseable.close()` throws a broad `Exception` and enables `try-with-resources` for any resource (like JDBC `Connection`), whereas `Closeable.close()` specifically throws `IOException` and guarantees idempotency for I/O streams.

**Q5. What are the top 5 Exception Handling best practices you follow in production Java code?**
> **Professional Answer:** (1) Always close resources using `try-with-resources`; (2) Catch and declare **specific** exceptions rather than generic `Exception`; (3) Never leave `catch` blocks empty or silently swallow exceptions without logging/re-throwing; (4) Use custom business exceptions with unique error codes and preserve the original cause; (5) Log full technical traces for developers while returning clean, user-friendly messages to end users.

---

## 🏋️ 10. Practice Problems (Without Solutions)

1. **`StackOverflowError` Fix Lab:** Reproduce the `m1()` ↔ `m2()` `StackOverflowError` program. Then add a `int count` parameter and a termination base condition (`if (count == 0) return;`) to make the recursion end cleanly after 5 calls!
2. **Custom `AutoCloseable` Resource:** Create your own class `MyDbConnection implements AutoCloseable` with a `connect()`, `query()`, and `@Override public void close()` method that prints `"MyDbConnection auto-closed!"`. Use it inside a **`try-with-resources`** block, intentionally throw a `RuntimeException` inside `try`, and verify that `close()` STILL executes automatically!
3. **Reverse Closing Order Proof:** Create two custom `AutoCloseable` classes (`ResourceA` and `ResourceB`) and declare both in `try (ResourceA a = new ResourceA(); ResourceB b = new ResourceB())`. Observe which `close()` runs first!
4. **Java 7 `try-with-resources` Refactor:** Take the Day 41 `MessageSerialization` code (which manually closed `oos` and `fos`) and refactor it into a single clean `try-with-resources` block with zero manual `close()` calls.

---

## ⚡ 11. Quick Revision Cheat Sheet

* ⚖️ **`Exception` vs. `Error`** — Handle exceptions when you can take useful action. Errors usually signal a serious problem that normal program logic cannot safely fix.
* 📚 **`StackOverflowError`:** Stack memory full due to **infinite recursion** (no base case) → method call frames pile up infinitely.
* 🗄️ **`OutOfMemoryError`:** Heap full → apply **Workaround** (restart / tune `-Xmx`) first, then find & fix memory leak (**Permanent Fix**).
* ✨ **Java 7 `try-with-resources`:** `try (FileOutputStream fos = ...) { ... }` → closes resources **automatically** (no `finally` needed!), in **reverse (LIFO)** order.
* 🔑 **Requirement:** Class MUST implement **`java.lang.AutoCloseable`** (or `java.io.Closeable`). Putting `String` inside `try(...)` = **Compile Error!**
* 🆚 **`Closeable` (Java 5) vs. `AutoCloseable` (Java 7):** `Closeable extends AutoCloseable`; `Closeable.close()` throws `IOException` (idempotent), `AutoCloseable.close()` throws `Exception`.
* 🏆 **Top Best Practices:** Never silently swallow exceptions (callers can't read logs!), always close connections, use specific `catch`/`throws`, show friendly UI messages, and keep technical details in developer logs.

---

[← Previous](47-Exception-Handling-4-Throw-Throws-and-Custom-Exceptions-Day-48.md) · [Class index](README.md) · [Next →](49-Collections-Framework-and-ArrayList-1-Day-50.md)
