<a id="lesson-44"></a>

## 44 - Exception Handling 1 - Fundamentals - Day 45

[← Previous](43-JVM-Memory-and-Garbage-Collection-Day-44.md) · [Class index](README.md) · [Next →](45-Exception-Handling-2-Propagation-and-Hierarchy-Day-46.md)

**📖 What is an exception?**

An exception is an event that interrupts the normal flow of a program. Java represents it with an object.

A `try` block contains code that may fail. A matching `catch` block handles the problem.

**💡 Example** — An array with three elements has indexes 0 to 2. Reading index 3 throws `ArrayIndexOutOfBoundsException`.

# ☕ Java Backend Developer Class Notes — Day 45: Exception Handling (Part 1 — What Is an Exception, Common Runtime Exceptions, `try-catch`, Stack Trace & Multiple `catch` Blocks)

> **📺 Lecture Source:** Exception Handling 1 day 45
> **🎯 Phase 1 — Complete Chat Notes** *(Chronological coverage, zero timestamps, no invented lecture details.)*

---

## 🧭 1. Opening Check-In & Why Exception Handling Matters

* 👋 **Post-Vacation Check-In:** The instructor welcomed everyone back (*"How was your vacation? Did you get a chance to revise?"*), confirmed the last topic was **JVM Memory Management**, and introduced the brand-new module: **Exception Handling**.
* 🏦 **Real-World Coding Mindset (Fund Transfer Example):**
  When writing a fund-transfer feature, you naturally code all expected business checks:
  1. Check sender's balance.
  2. Check if both accounts are active.
  3. Check if the transfer amount is positive.
  * **But what if an unexpected / abnormal situation occurs at runtime?**
  * If you do **not** handle it, your program **ends abruptly** right at that line—skipping all remaining logic!

### 🌍 Real-World Reality Checks (Never Assume Positive Scenarios Only!)
* **📧 Microsoft 365 / Outlook Outage Joke:** *"They named it **Microsoft 365** meaning it works all 365 days—yet their servers went down and it didn't work!"*
* **📈 Nvidia Example:** *"People assume Nvidia is the guaranteed future of AI—yet so much can depend on a single person or unexpected event."*
* **🚗 Parking Sticker Analogy (End of Class):** *"Everyone knows the parking spot directly in front of your house belongs to you—yet you still put up a sticker saying **'Strictly No Parking — Owner Only'** because unwanted elements will still come! Similarly, you can **never trust** what data another class will pass you (it could be `null`!)."*
* **⚠️ Speed Breaker Analogy:** Seeing a **speed breaker** on the road and slowing down your vehicle is **Exception Handling**. Ignoring it causes an **accident** (program crash / abnormal termination)!

---

## 💥 2. What Is an Exception? (4 Core Runtime Exceptions Demonstrated Live)

### 📖 Professional Interview Definition
> An **exception** interrupts the normal flow of a program. Java creates or uses an exception object to describe the problem.

---

### 1️⃣ `NullPointerException` (`java.lang.NullPointerException`)
* **When It Occurs:** When a reference variable holds **`null`** (meaning *nothing / no object on Heap*) and you try to perform **any operation** (`ref.method()` or `ref.field`) on it.
* **Instructor's Key Rule:** In Java, writing `name.length()` or `account.hashCode()` means *"perform an operation on this object."* Doing `nothing.length()` is impossible → JVM throws **`NullPointerException`**!

#### 💻 Verifiable Java Example #1A: `String` Length (`Positive` vs. `Negative` Scenario)
```java
public class Driver {
    public static void main(String[] args) {
        System.out.println("Driver started...");

        // Positive scenario: String name = "kodewala"; -> prints 8
        // Negative scenario: Suppose 'name' comes as null from another class/API!
        String name = null;

        // 💥 Throws NullPointerException here! Remaining lines are SKIPPED!
        int length = name.length();
        System.out.println("Length: " + length);

        // ❌ Never executes when exception is unhandled!
        System.out.println("Driver ended...");
    }
}
```
#### 🖥️ Console Output (Unhandled `NullPointerException`)
```text
Driver started...
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.length()" because "name" is null
	at Driver.main(Driver.java:10)
```
* **🔍 Reading Stack Traces Like a Pro:**
  * *"To be a successful developer, you must be very good at reading errors and exceptions!"*
  * In a real codebase with **10,000 classes** and **2,000 lines per class**, clicking the line link (`Driver.java:10`) in Eclipse jumps directly to the exact failing line!
* **🙋 Student Doubt #1:** *"Why does it say `Exception in thread "main"`?"*
  * **Answer:** Java never runs without a thread—even a simple `Hello World` runs on a JVM-created thread named **`main`**.

#### 💻 Verifiable Java Example #1B: `Account` Object Set to `null`
```java
class Account {
    // Compiler automatically provides 1 default constructor!
    // (Instructor reminded a student: "Your answer '1 constructor' is right—say it with confidence!")
}

public class AccountTest {
    public static void main(String[] args) {
        Account account = null;
        System.out.println(account.hashCode()); // 💥 Throws NullPointerException!
    }
}
```

---

### 2️⃣ `ArrayIndexOutOfBoundsException` (`java.lang.ArrayIndexOutOfBoundsException`)
* **When It Occurs:** When you try to access an array index that **does not exist** (e.g., reading `args[0]` or `args[1]` when the user did not supply enough command-line arguments).

#### 💻 Verifiable Java Example #2: Command-Line Arguments (`args[0]`, `args[1]`)
```java
public class CommandLineDemo {
    public static void main(String[] args) {
        String name = args[0];    // 💥 ArrayIndexOutOfBoundsException: Index 0 out of bounds (if 0 args passed)
        String address = args[1]; // 💥 ArrayIndexOutOfBoundsException: Index 1 out of bounds (if only 1 arg passed)

        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
    }
}
```
* **Dry Run:**
  * Pass **2 args** (`"Afnan" "Bangalore"`) → Prints both cleanly (positive scenario).
  * Pass **0 args** → Crashes on `args[0]` with `ArrayIndexOutOfBoundsException: Index 0`.
  * Pass **1 arg** (`"Afnan"`) → `args[0]` succeeds, crashes on `args[1]` with `ArrayIndexOutOfBoundsException: Index 1`.

---

### 3️⃣ `ArithmeticException` (`java.lang.ArithmeticException`)
* **When It Occurs:** Dividing an **integer** by **`0`** (`100 / 0`).

#### 💻 Verifiable Java Example #3: Integer Division by Zero vs. `double` Division by Zero
```java
public class MathDemo {
    public static void main(String[] args) {
        int amount = 100;
        int parts = 0; // If parts = 4 -> prints 25

        // 💥 Throws ArithmeticException: / by zero!
        int eachPart = amount / parts;
        System.out.println("Each part: " + eachPart);

        // Floating-point experiment asked by a student:
        double dAmount = 100.0;
        double dParts = 0.0;
        System.out.println(dAmount / dParts); // ✅ Prints: Infinity (NO ArithmeticException!)
    }
}
```
* **🙋 Student Doubt #2:** *"What if we divide using `double` by `0.0`?"*
  * **Answer:** Java does **not** throw `ArithmeticException` for floating-point division—`100.0 / 0.0` prints **`Infinity`** (following IEEE 754 floating-point rules).

---

### 4️⃣ `NumberFormatException` (`java.lang.NumberFormatException`)
* **When It Occurs:** When converting a `String` into a numeric type using `Integer.parseInt(...)`, and the `String` does **not** contain a valid number (e.g., `"five"` instead of `"25"`).

#### 💻 Verifiable Java Example #4: Parsing Marks from Command-Line Arguments
```java
public class ParseDemo {
    public static void main(String[] args) {
        String studentName = args[0];          // e.g., "Rahul"
        int marks = Integer.parseInt(args[1]); // e.g., "25" -> 25 | "five" -> 💥 NumberFormatException!

        System.out.println(studentName + " scored: " + marks);
    }
}
```
#### 🖥️ Console Output (When `args[1]` is `"five"`)
```text
Exception in thread "main" java.lang.NumberFormatException: For input string: "five"
	at java.base/java.lang.NumberFormatException.forInputString(NumberFormatException.java:67)
	at java.base/java.lang.Integer.parseInt(Integer.java:668)
	at ParseDemo.main(ParseDemo.java:4)
```
* **🙋 Student Doubt #3 (Abhishek):** *"Sir, why are we using `Integer.parseInt()` here?"*
  * **Answer:** Command-line arguments (`String[] args`) always arrive as **`String`** values, so `"25"` must be parsed into an `int` using `Integer.parseInt()`. *(Instructor gently reminded Abhishek—who joined 1 month after Day 1—to review the initial wrapper-class sessions.)*

---

## 🛡️ 3. Exception Handling Using `try` and `catch` (Preventing Abnormal Termination)

### 📖 Professional Interview Definition
> **Exception handling** means deciding what the program should do when something goes wrong. Use `try` for code that can fail and `catch` for a problem you can handle.

### 🔑 Core Keywords Introduced Today
1. **`try { ... }`** — Wraps **only the risky code** (lines that *may* throw an exception depending on runtime data). Non-risky lines like `System.out.println("Start");` don't need to be inside `try`.
2. **`catch (ExceptionType e) { ... }`** — Catches the exception object thrown from `try`, logs/handles it, and lets the program continue cleanly after the `try-catch` block.
3. **`finally { ... }`** — Introduced as the 3rd core keyword *(detailed coverage coming in Day 46)*.

### 🌳 Quick Preview of Exception Hierarchy (Upcasting in `catch`)
```mermaid
flowchart TD
    T["📦 java.lang.Throwable"]
    E["📦 java.lang.Exception"]
    RE["📦 java.lang.RuntimeException"]
    NPE["💥 NullPointerException"]
    AE["💥 ArithmeticException"]
    AIOOBE["💥 ArrayIndexOutOfBoundsException"]
    NFE["💥 NumberFormatException"]

    T --> E
    E --> RE
    RE --> NPE
    RE --> AE
    RE --> AIOOBE
    RE --> NFE

    style T fill:#e1d5e7,stroke:#9673a6,color:#000
    style E fill:#dae8fc,stroke:#6c8ebf,color:#000
    style RE fill:#fff2cc,stroke:#d6b656,color:#000
    style NPE fill:#f8cecc,stroke:#b85450,color:#000
    style AE fill:#f8cecc,stroke:#b85450,color:#000
    style AIOOBE fill:#f8cecc,stroke:#b85450,color:#000
    style NFE fill:#f8cecc,stroke:#b85450,color:#000
```
* Because **`NullPointerException extends RuntimeException extends Exception`**, **`catch (Exception e)`** can catch *any* child exception via **Upcasting**—whereas **`catch (NullPointerException e)`** catches *only* `NullPointerException`!

---

### 💻 Verifiable Java Program #5: Complete `try` + Multiple `catch` Blocks (`Driver.java`)

```java
public class Driver {

    public static void main(String[] args) {
        System.out.println("Driver main started...");

        Driver driver = new Driver();
        driver.doSomething();

        // ✅ Executes cleanly because the exception was HANDLED inside doSomething()!
        System.out.println("Driver main ended...");
    }

    public void doSomething() {
        System.out.println("doSomething() started...");

        String name = null;
        int amount = 100;

        try {
            // Risky Line #1 (If divisor is 0 -> throws ArithmeticException; Line #2 is SKIPPED!)
            int result = amount / 0;
            System.out.println("Result: " + result);

            // Risky Line #2 (If Line #1 succeeds with amount / 10 -> throws NullPointerException!)
            int length = name.length();
            System.out.println("Length: " + length); // Skipped if exception occurs above!

        } catch (NullPointerException e) {
            System.out.println("Name is null! Cannot calculate length.");
            e.printStackTrace(); // Prints exact class, method, and line trace for developers

        } catch (ArithmeticException e) {
            System.out.println("Number cannot be divided by zero!");
            e.printStackTrace();

        } catch (Exception e) {
            // Generic fallback for any other unexpected exception
            System.out.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }

        // ✅ Continues normal execution even after an exception was caught!
        System.out.println("doSomething() ended...");
    }
}
```

### 🖥️ Verified Console Output (When `amount / 0` Executes First)
```text
Driver main started...
doSomething() started...
Number cannot be divided by zero!
java.lang.ArithmeticException: / by zero
	at Driver.doSomething(Driver.java:21)
	at Driver.main(Driver.java:7)
doSomething() ended...
Driver main ended...
```

### 🔄 Step-by-Step Dry Run & Execution Flow Diagram
1. `main()` prints `"Driver main started..."`, creates `Driver` object, and calls `driver.doSomething()`.
2. `doSomething()` prints `"doSomething() started..."` and enters the `try` block.
3. At `amount / 0`, the JVM creates an **`ArithmeticException` object** on the Heap.
4. **Immediate Jump:** All remaining lines inside `try` (including `name.length()`) are **immediately skipped**!
5. JVM scans `catch` blocks top-to-bottom:
   * `catch (NullPointerException e)` → Does not match.
   * `catch (ArithmeticException e)` → **MATCH!** Enters this block, prints `"Number cannot be divided by zero!"`, and `e.printStackTrace()` prints the exact trace (`doSomething:21` → called from `main:7`).
6. Execution resumes **normally** after the `try-catch`: prints `"doSomething() ended..."`, returns to `main()`, and prints `"Driver main ended..."`!

```mermaid
flowchart TD
    Start["▶️ main() -> doSomething()"] --> Try["🛡️ Enter try Block"]
    Try --> L1["Line 1: amount / 0"]
    L1 -->|"💥 Throws ArithmeticException"| Skip["⏭️ Skip remaining lines in try<br/>(name.length() NOT executed!)"]
    Skip --> C1{"Match catch (NullPointerException)?"}
    C1 -->|No| C2{"Match catch (ArithmeticException)?"}
    C2 -->|Yes| Handle["✅ Print meaningful message<br/>+ e.printStackTrace()"]
    Handle --> Resume["🚀 Resume Normal Flow:<br/>'doSomething() ended...'<br/>'Driver main ended...'"]

    style Start fill:#dae8fc,stroke:#6c8ebf,color:#000
    style Try fill:#fff2cc,stroke:#d6b656,color:#000
    style Skip fill:#f8cecc,stroke:#b85450,color:#000
    style Handle fill:#d5e8d4,stroke:#82b366,color:#000
    style Resume fill:#e1d5e7,stroke:#9673a6,color:#000
```

### 🧠 Memory & Internal Working Diagram (How JVM Throws & Catches an Exception Object)
```mermaid
flowchart LR
    subgraph Stack["📚 Stack Memory (main thread)"]
        F1["Frame 1: main()<br/>line 7"]
        F2["Frame 2: doSomething()<br/>line 21 -> catch (ArithmeticException e)"]
    end

    subgraph Heap["🗄️ Heap Memory"]
        ExObj["💥 ArithmeticException Object<br/>message: '/ by zero'<br/>stackTrace: [doSomething:21, main:7]"]
    end

    F2 -->|"JVM instantiates & passes<br/>reference 'e' to matching catch"| ExObj
    F1 -.->|"called"| F2

    style Stack fill:#e1d5e7,stroke:#9673a6,color:#000
    style Heap fill:#f8cecc,stroke:#b85450,color:#000
```

---

## 🙋 4. Student Doubts, Casual Banter & Instructor Answers

* **Doubt #4 (What if a `catch` block is left empty?):**
  * **Answer:** It compiles with **no error**, **BUT you will get fired / rejected in Code Review!**
  * 😄 **Godrej Locker Analogy:** *"Godrej promises their locker secures your ornaments—but if you don't even put any ornaments inside, what are you securing? An empty `catch` block swallows the error silently and defeats the entire purpose of exception handling!"*
* **Doubt #5 (Is exception handling always advisable?):**
  * 😄 **Instructor's Joke:** *"Definitely—if you want your salary for next month, it is advisable!"*
* **Doubt #6 (Why is an exception still printed in the console if we handled it?):**
  * **Answer:** That console output is from **`e.printStackTrace()`**—it is **NOT** an unhandled crash! It is a **diagnostic trace for developers** (not for end users). When a customer calls the call center saying *"My account wasn't created"*, developers read these logs/stack traces to pinpoint the exact class and line number that failed.
* **Doubt #7 (Sourav Kumar Das — What does `e.printStackTrace()` do, and is it mandatory?):**
  * **Answer:** `e.printStackTrace()` prints the **complete travel path** of the exception (where it originated → which caller method invoked it). Without it, in a 5,000-line class where `name` is used 20 times, seeing just `"Name is null"` won't tell you *which* of the 20 lines failed!
  * 😄 **Casual Banter:** After clarifying `e.printStackTrace()`, the instructor playfully teased Sourav (*"People thought Sourav is a senior resource or professor!"*), and Sourav humbly replied he's a fresher (2015 graduate) finding exception handling a bit tricky at first.
* **Doubt #8 (Multiple `catch` blocks vs. Single `catch (Exception e)` — Which is better practice?):**
  * **Answer:** **Specific multiple `catch` blocks are MUCH better practice!**
  * If you only write `catch (Exception e)` with `"Name is null"`, and an `ArithmeticException` happens instead, you'll print a **completely wrong/misleading message**! Use specific `catch` blocks for known cases + one generic `catch (Exception e)` at the bottom as a safety net.
* **Doubt #9 (Why doesn't the JVM handle exceptions automatically instead of making developers write `try-catch`?):**
  * **Answer (Car Driver Analogy):** *"The car company gives you the car and brakes—**you** are the driver, so **you** decide when to slow down! Only the developer knows the business logic for whether to retry, show a warning, or abort."*
* **Doubt #10 (If a `try` block has 2 risky lines, will it catch BOTH exceptions in one run?):**
  * **Answer:** **NO!** In a single execution flow, the **very first exception** immediately jumps out of the `try` block to its matching `catch` block—the second risky line never even executes! If you need both lines to execute independently regardless of whether the first fails, put them in **separate `try-catch` blocks**.

---

## 🛠️ 5. Technical Corrections & Additional Explanations

> 💡 **[Additional Explanation — Beyond Lecture]:** Four vital interview & production rules to pair with Day 45:

1. **Mandatory `catch` Block Ordering Rule (Child BEFORE Parent!):**
   * When writing multiple `catch` blocks, **specific (child) exceptions MUST come BEFORE generic (parent) exceptions (`Exception`)**.
   * If you put `catch (Exception e)` at the top and `catch (NullPointerException e)` below it, Java gives a **Compile-Time Error**: `Unreachable catch block for NullPointerException. It is already handled by the catch block for Exception.`
2. **`double` Division Edge Case (`Infinity` vs. `NaN`):**
   * `100.0 / 0.0` → **`Infinity`** (positive infinity)
   * `-100.0 / 0.0` → **`-Infinity`** (negative infinity)
   * `0.0 / 0.0` → **`NaN`** (*Not a Number*) — none of these throw `ArithmeticException`!
3. **Production Logging Rule (`e.printStackTrace()` vs. SLF4J/Logback):**
   * While `e.printStackTrace()` is great for learning in Eclipse, in real Spring Boot backend projects we **never** use `e.printStackTrace()` (it writes synchronously to `System.err`, hurts performance, and isn't structured for log aggregators like ELK/Splunk). Instead, use **SLF4J Logger**: `log.error("Failed to calculate length for user", e);`.
4. **Java 7 Multi-Catch Syntax (`|`):**
   * If two unrelated exceptions need the exact same handling logic, Java 7+ allows combining them cleanly:
     ```java
     catch (NullPointerException | ArithmeticException e) {
         log.error("Invalid input calculation", e);
     }
     ```

---

## 📊 6. Comparison Tables

### ⚖️ Normal Flow vs. Unhandled Exception vs. Handled Exception
| Scenario | Program Termination | Lines After Risky Line (Inside `try`) | Lines After `try-catch` / Caller |
| :--- | :--- | :--- | :--- |
| **Normal Flow (No Error)** | Normal ✅ | All execute ✅ | All execute ✅ |
| **Unhandled Exception** | **Abnormal Crash** 💥 | Skipped ❌ | **All skipped (Crash!)** ❌ |
| **Handled Exception (`try-catch`)** | **Normal** ✅ | Skipped ❌ | **All execute cleanly** ✅ |

### ⚖️ Specific Multiple `catch` Blocks vs. Single Generic `catch (Exception e)`
| Aspect | Multiple Specific `catch` Blocks | Single `catch (Exception e)` |
| :--- | :--- | :--- |
| **Error Messages** | Accurate & tailored per failure ✅ | Generic or misleading ❌ |
| **Recovery Logic** | Can handle each failure differently ✅ | One-size-fits-all ❌ |
| **Readability & Maintainability** | High (Industry Best Practice) ✅ | Low (only use as final fallback) ⚠️ |

### ⚖️ 4 Common Runtime Exceptions Covered in Day 45
| Exception Class | Trigger Cause | Classic Example |
| :--- | :--- | :--- |
| **`NullPointerException`** | Calling method/field on a `null` reference | `String s = null; s.length();` |
| **`ArrayIndexOutOfBoundsException`** | Accessing negative or `>= length` array index | `args[1]` when only 1 arg passed |
| **`ArithmeticException`** | Illegal integer math (dividing `int` by `0`) | `100 / 0` |
| **`NumberFormatException`** | Parsing non-numeric `String` to number | `Integer.parseInt("five")` |

---

## 🌍 7. Real-World Java Backend Project Examples

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **Spring Boot Global Exception Handling (`@RestControllerAdvice` + `@ExceptionHandler`):**
   * Answering the student's question *"How does the end user understand exceptions?"* — In Spring Boot REST APIs, you catch internal Java exceptions (`NullPointerException`, `ResourceNotFoundException`) in a `@RestControllerAdvice` class, **log the full stack trace** for developers, and return a clean JSON response (e.g., `HTTP 400 Bad Request: { "error": "Invalid user input" }`) to the end user—never exposing raw Java stack traces to customers!
2. **Defensive Coding to Prevent `NullPointerException`:**
   * Instead of letting `name.equals("admin")` crash when `name` is `null`, backend engineers write `"admin".equals(name)` (constant first!) or use Java 8's **`Optional<String>`**.

---

## 🎤 8. Java Backend Interview Questions & Professional Answers

**Q1. What is an Exception in Java, and what happens if it is not handled?**
> **Professional Answer:** An exception is an abnormal runtime event that disrupts the normal flow of a program (represented as an object of a subclass of `java.lang.Throwable`). If unhandled, the JVM aborts the current method, propagates the exception up the call stack, prints the stack trace to `System.err`, and ends the thread/program abnormally—skipping all subsequent code.

**Q2. What is the difference between `100 / 0` and `100.0 / 0.0` in Java?**
> **Professional Answer:** Integer division by zero (`100 / 0`) throws **`java.lang.ArithmeticException: / by zero`**. Floating-point division by zero (`100.0 / 0.0`) follows the IEEE 754 standard and does **not** throw an exception—it evaluates to **`Infinity`** (and `0.0 / 0.0` evaluates to **`NaN`**).

**Q3. Can a single `try` block have multiple `catch` blocks? What rule must you follow for their order?**
> **Professional Answer:** Yes, a `try` block can have multiple `catch` blocks to handle different exception types specifically. They **must be ordered from most specific (subclass) to most general (superclass)**—placing `catch (Exception e)` before `catch (NullPointerException e)` results in a compile-time error (`Unreachable catch block`).

**Q4. Why is an empty `catch` block considered a serious anti-pattern?**
> **Professional Answer:** An empty `catch` block silently swallows exceptions without logging or recovering. The application continues running in an inconsistent or corrupted state, making production bugs nearly impossible to diagnose.

**Q5. If a `try` block contains two statements that can both throw exceptions, how many `catch` blocks execute in a single run?**
> **Professional Answer:** At most **one** `catch` block executes per `try` block execution. As soon as the first statement throws an exception, control immediately exits the `try` block (skipping all remaining statements inside `try`) and transfers to the first matching `catch` block.

---

## 🏋️ 9. Practice Problems (Without Solutions)

1. **All-4-Exceptions Playground:** Write a Java program with 4 separate methods that individually trigger and safely handle (a) `NullPointerException`, (b) `ArrayIndexOutOfBoundsException`, (c) `ArithmeticException`, and (d) `NumberFormatException` using `try-catch`, printing a clear user-friendly message for each while ensuring `"Program completed normally!"` always prints at the end of `main()`.
2. **Catch Block Ordering Experiment:** Write a `try` block with `catch (Exception e)` placed *above* `catch (ArithmeticException e)`. Record the exact compiler error, then fix the order and verify it compiles cleanly.
3. **Single `try` vs. Separate `try` Blocks:** Put `int x = 10 / 0;` and `String s = null; s.length();` inside **one** `try` block with two `catch` blocks and observe which exception executes. Then split them into **two separate** `try-catch` blocks and observe how both exceptions get caught and logged in a single run!
4. **Floating-Point Division Verification:** Test and print the outputs of `100.0 / 0.0`, `-100.0 / 0.0`, and `0.0 / 0.0` alongside `100 / 0` (wrapped in `try-catch`).

---

## ⚡ 10. Quick Revision Cheat Sheet

* 💥 **Exception:** Abnormal runtime event → represented as a Java **Object** (subclasses of `Throwable` → `Exception`).
* 🛑 **Unhandled Exception:** Crashes the program immediately at the failing line and **skips all remaining code**.
* 🔍 **4 Classic Runtime Exceptions:**
  * `NullPointerException` → Operation on `null` (`null.length()`, `null.hashCode()`).
  * `ArrayIndexOutOfBoundsException` → Accessing invalid index (`args[0]` when empty).
  * `ArithmeticException` → Integer division by zero (`100 / 0`). *(Note: `100.0 / 0.0` = `Infinity`, no exception!)*
  * `NumberFormatException` → `Integer.parseInt("five")`.
* 🛡️ **`try-catch` Flow:** Put **risky code** in `try { ... }` → catch matching object in `catch (SpecificException e) { ... }` → remaining lines in `try` are skipped, program **continues normally** after `try-catch`!
* 📋 **Multiple `catch` Rules:** Specific (child) `catch` blocks **FIRST**, generic `catch (Exception e)` **LAST**. At most **1** `catch` executes per `try` run.
* 🚫 **Never Leave `catch` Empty!** Always log/handle meaningfully (`e.printStackTrace()` in learning; SLF4J `log.error(..., e)` in production).

---

[← Previous](43-JVM-Memory-and-Garbage-Collection-Day-44.md) · [Class index](README.md) · [Next →](45-Exception-Handling-2-Propagation-and-Hierarchy-Day-46.md)
