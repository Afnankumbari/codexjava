<a id="lesson-45"></a>

## 45 - Exception Handling 2 - Propagation and Hierarchy - Day 46

[← Previous](44-Exception-Handling-1-Fundamentals-Day-45.md) · [Class index](README.md) · [Next →](46-Exception-Handling-3-Finally-Block-Day-47.md)

**📖 What is exception propagation?**

If a method does not handle an exception, Java looks for a matching handler in the calling methods.

A **checked exception** must be caught or declared when required by the compiler. Unchecked exceptions do not have this requirement.

**💡 Example** — If `main` calls `save` and `save` calls `write`, an exception from `write` can reach a matching catch in `main`.

# ☕ Java Backend Developer Class Notes — Day 46: Exception Handling (Part 2 — Exception Propagation, `Throwable` Hierarchy, `Serializable` Exceptions, Multiple `catch` & Ordering Rules)

> **📺 Lecture Source:** Exception Handling 2 day 46
> **🎯 Phase 1 — Complete Chat Notes** *(Chronological coverage, zero timestamps, no invented lecture details.)*

---

## 🧭 1. Opening Recap: Risky Code & Do You Need to Memorize 1,000+ Exceptions?

* 👋 **Session Start:** The instructor opened with *"Good morning"* and recapped Day 45:
  * **Exception:** An **abnormal / unwanted condition** during program execution where Java *"raises its hand"* and says: *"I cannot proceed further—here is the problem, you take care!"*
  * **Risky Code:** Code that **may** throw an exception depending on runtime data (never assume only positive scenarios will execute!).
  * **1,000+ Built-In Exceptions:** The JRE already ships with 1,000+ exception classes (`*Exception`) covering common failure scenarios.

### 🙋 Student Doubt #1: Do We Have to Memorize All 1,000 Exceptions?
* **Student:** *"Sir, as a developer, do we have to know/remember all 1,000 exceptions?"*
* **Instructor's Humorous Life Analogy:**
  > *"Do you memorize the phone numbers of all your relatives—or your girlfriend? No! You know the **process** to look up a contact when you need it!"*
* **In Java:** You **never** memorize 1,000 exception names—you master the **handling process**. Whenever you call a JDK method (like `Class.forName(...)`), its method signature / documentation tells you which exception it throws (e.g., `ClassNotFoundException`), and you handle it accordingly.

---

## 📡 2. Exception Propagation (How Exception Objects Travel Up the Call Stack)

### 📖 Professional Interview Definition
> **Exception propagation** means Java searches the calling methods for a matching handler. If none handles the exception, the current thread ends.

### 💻 Verifiable Java Program #1: Tracing Exception Propagation (`Account` & `Driver`)

```java
class Account {

    public void doActivate(String accountNumber) {
        System.out.println("Account.doActivate() started...");
        // Calls helper method -> Line 19 in lecture
        boolean isValid = validateAccountDetails(accountNumber);
        if (isValid) {
            System.out.println("Account activated successfully!");
        }
    }

    private boolean validateAccountDetails(String accountNumber) {
        System.out.println("Validating account details...");
        // 💥 Risky Line (Line 27 in lecture): If accountNumber is null -> NullPointerException!
        if (accountNumber.startsWith("SBI")) {
            return true;
        }
        return false;
    }
}

public class Driver {
    public static void main(String[] args) {
        Account account = new Account();

        // Positive case: account.doActivate("SBI12345"); -> Works fine!
        // Negative case: Suppose caller passes null! -> Line 8 in lecture
        account.doActivate(null);
    }
}
```

### 🖥️ Verified Console Output (Stack Trace Showing Propagation Path)
```text
Account.doActivate() started...
Validating account details...
Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.startsWith(String)" because "accountNumber" is null
	at Account.validateAccountDetails(Account.java:15)
	at Account.doActivate(Account.java:6)
	at Driver.main(Driver.java:28)
```

### 🔄 Step-by-Step Dry Run & Propagation Diagram
1. `main()` invokes `account.doActivate(null)`.
2. `doActivate()` invokes `validateAccountDetails(null)`.
3. Inside `validateAccountDetails()`, `null.startsWith("SBI")` fails → JVM creates a **`NullPointerException` object** on the Heap.
4. `validateAccountDetails()` has **no `try-catch`** → propagates the exception object to its caller **`doActivate()`**.
5. `doActivate()` has **no `try-catch`** → propagates the same exception object to its caller **`main()`**.
6. `main()` has **no `try-catch`** → propagates the object to the **JVM**, which ends the thread and prints the stack trace from bottom (origin) to top (caller)!

```mermaid
flowchart BT
    V["3️⃣ validateAccountDetails(null)<br/>💥 Creates NullPointerException Object<br/>(Origin: line 27)"]
    A["2️⃣ doActivate(null)<br/>No try-catch -> Passes object up<br/>(line 19)"]
    M["1️⃣ Driver.main()<br/>No try-catch -> Passes object up<br/>(line 8)"]
    JVM["🖥️ JVM Default Handler<br/>🛑 Terminates Program & Prints Stack Trace"]

    V -->|"Propagates NPE Object"| A
    A -->|"Propagates NPE Object"| M
    M -->|"Propagates NPE Object"| JVM

    style V fill:#f8cecc,stroke:#b85450,color:#000
    style A fill:#fff2cc,stroke:#d6b656,color:#000
    style M fill:#dae8fc,stroke:#6c8ebf,color:#000
    style JVM fill:#e1d5e7,stroke:#9673a6,color:#000
```

### 💡 Real-World Mindset & Career Advice (IRCTC Example)
* **Uncontrollable Scenarios:** Even well-written code faces unexpected runtime conditions—for example, if **IRCTC** supports **1,000 concurrent users** and **2,000 users** log in at once, 1,000 users will hit exceptions!
* **Think Negative to Grow Your CTC:**
  > *"Everybody talks about positive scenarios—those people won't get jobs! When you think about **negative scenarios** (what if `accountNumber` is `null`?) and how to handle them cleanly, you will grow like anything in the industry!"*
* **🙋 Student Doubt #2 (Clarifying `main()` vs. Other Methods):**
  * **Student:** *"Should `try-catch` be written inside `main()` or can we write it in other classes/methods too?"*
  * **Instructor:** *"I have clarified 100 times—`main()` is just another static method called by the JVM! Write `try-catch` in **any** method where risky code exists—nothing is special about `main()`."*

---

## 🌳 3. The Exception Framework Hierarchy (`Object` → `Throwable` → `Exception` & `Error`)

* **🏏 Cricket Fielder Analogy:** When the JVM **throws** an exception object (the ball), someone must be standing in catching position (the **`catch` block**, just like a fielder in cricket!).
* Just like the Collection Framework, Java has an **Exception Hierarchy**:

```mermaid
flowchart TD
    Obj["🌟 java.lang.Object"]
    Ser["🏷️ java.io.Serializable (Marker Interface)"]
    Thr["📦 java.lang.Throwable<br/>(Topmost Class of Exception Hierarchy)"]
    Ex["⚠️ java.lang.Exception<br/>(Recoverable Application Conditions)"]
    Err["💥 java.lang.Error<br/>(Serious JVM Failures — e.g., OutOfMemoryError)"]
    RE["⚡ java.lang.RuntimeException"]
    IOE["📁 java.io.IOException"]
    ROE["🪞 ReflectiveOperationException"]
    NPE["NullPointerException"]
    AE["ArithmeticException"]
    AIOOBE["ArrayIndexOutOfBoundsException"]
    IAE["IllegalArgumentException"]
    NFE["NumberFormatException"]
    FNFE["FileNotFoundException"]
    CNFE["ClassNotFoundException"]

    Obj --> Thr
    Ser -.->|implements| Thr
    Thr --> Ex
    Thr --> Err
    Ex --> RE
    Ex --> IOE
    Ex --> ROE
    RE --> NPE
    RE --> AE
    RE --> AIOOBE
    RE --> IAE
    IAE --> NFE
    IOE --> FNFE
    ROE --> CNFE

    style Obj fill:#f5f5f5,stroke:#666666,color:#000
    style Ser fill:#e1d5e7,stroke:#9673a6,color:#000
    style Thr fill:#dae8fc,stroke:#6c8ebf,stroke-width:2px,color:#000
    style Ex fill:#d5e8d4,stroke:#82b366,color:#000
    style Err fill:#f8cecc,stroke:#b85450,color:#000
    style RE fill:#fff2cc,stroke:#d6b656,color:#000
```

### 🙋 Student Doubt #3: Does `Throwable` Extend `Object`, and WHY Does It Implement `Serializable`?
* **1. Does `Throwable` extend `Object`?** **Yes!** Every class in Java extends `Object` (so you can call `equals()` or `hashCode()` on any `Throwable`).
* **2. Why did Java make `Throwable implements Serializable`?**
  * In distributed systems / microservices, your **Order Service** runs on Machine A and your **Payment Service** runs on Machine B.
  * If Payment Service throws an exception, that exception object may need to be **serialized and sent over the network** (or stored/logged across JVMs) so the calling service knows what went wrong! Because `Throwable` implements `Serializable`, **every exception class in Java is automatically Serializable**!

* *(Classroom Management Moment: When a student interrupted mid-explanation asking if `MemoryNotFoundException` exists, the instructor politely reminded the 150+ offline and online batch to wait for his pause or use chat so the class flow stays undisturbed.)*

---

## 🎯 4. Multiple `catch` Blocks & Specific-to-Generic Matching

### 💻 Verifiable Java Program #2: Handling Multiple Risky Scenarios (`Account.java`)

```java
public class Account {

    public void doActivate(String accountNumber, String[] addresses) {
        System.out.println("Account.doActivate() started...");
        try {
            // Risky Line #1: Accessing array index -> ArrayIndexOutOfBoundsException if index >= length
            String homeAddress = addresses[1]; // Try addresses[4] to trigger AIOOBE!
            System.out.println("Home Address: " + homeAddress);

            // Risky Line #2: Method call on String -> NullPointerException if accountNumber is null
            if (accountNumber.startsWith("SBI")) {
                System.out.println("Valid SBI Account!");
            }

            // Risky Line #3: Division -> ArithmeticException if divided by 0
            int calc = 100 / 0;
            System.out.println("Calculation: " + calc); // Skipped when line above throws!

            // Risky Line #4: String parsing -> NumberFormatException if non-numeric
            int code = Integer.parseInt("ABC");
            System.out.println("Code: " + code);

        } catch (NullPointerException e) {
            System.out.println("Value is null! Cannot validate account number.");
            e.printStackTrace();

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("You are trying to access an invalid address index!");
            e.printStackTrace();

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide a number by zero!");
            e.printStackTrace();

        } catch (Exception e) {
            // Fallback for any other exception (e.g., NumberFormatException)
            System.out.println("Unknown error occurred!");
            e.printStackTrace();
        }

        System.out.println("Account.doActivate() ended safely...");
    }

    public static void main(String[] args) {
        String[] addresses = { "BTM, Bangalore", "JP Nagar, Bangalore" };
        Account acc = new Account();
        acc.doActivate("SBI98765", addresses);
    }
}
```

### 🖥️ Verified Console Output (When `100 / 0` Executes)
```text
Account.doActivate() started...
Home Address: JP Nagar, Bangalore
Valid SBI Account!
Cannot divide a number by zero!
java.lang.ArithmeticException: / by zero
	at Account.doActivate(Account.java:16)
	at Account.main(Account.java:46)
Account.doActivate() ended safely...
```

### 🔍 Key Behaviors Demonstrated Live (Including Eclipse Debugger Trace)
1. **Top-to-Bottom Matching Rule:**
   * When `ArithmeticException` occurs at `100 / 0`, the JVM skips the remaining lines in `try` (`Integer.parseInt("ABC")` never runs) and checks each `catch` block from top to bottom:
     * `NullPointerException`? No.
     * `ArrayIndexOutOfBoundsException`? No.
     * `ArithmeticException`? **MATCH!** Executes this block and ignores `catch (Exception e)`.
2. **Parent Fallback (`Upcasting`):** If `NumberFormatException` occurs (and there is no specific `NumberFormatException` catch block), `catch (Exception e)` catches it because `NumberFormatException → IllegalArgumentException → RuntimeException → Exception`.
3. **No Matching `catch` Block:** If you remove both `catch (ArithmeticException)` and `catch (Exception)`, then `ArithmeticException` is **not handled** and crashes the program!
4. **Developer Message vs. End-User Message:** Backend logs contain the technical message + `e.printStackTrace()` for developers to debug, while the UI/caller converts that into a friendly user message (*"Some internal problem occurred. Please contact support."*).
5. **Nested `try-catch` Allowed:** Student asked *"Can we write `try` inside `try`, or `try-catch` inside `catch`?"* → **YES!** Nested `try-catch` blocks are completely valid in Java.

---

## 🪣 5. Mandatory `catch` Block Ordering Rule: Child → Parent → Grandparent

### 🚨 The Golden Rule & Guaranteed Interview Question
When writing multiple `catch` blocks for a single `try`:
* ✅ **Correct Order:** **Child (Specific) → Parent → Grandparent**
* ❌ **Wrong Order:** Placing **`catch (Exception e)` ABOVE `catch (NullPointerException e)`** causes a **Compile-Time Error**:
  ```text
  Unreachable catch block for NullPointerException. It is already handled by the catch block for Exception.
  ```

### 🍎 Instructor's Bucket & Apples Analogy
```mermaid
flowchart LR
    subgraph Wrong["❌ WRONG ORDER (Compile Error!)"]
        direction TB
        W1["🪣 LARGE Bucket: catch (Exception e)<br/>Catches ALL 4 apples!"]
        W2["🪣 MEDIUM Bucket: catch (ArrayIndexOutOfBounds)<br/>🚫 UNREACHABLE!"]
        W3["🪣 SMALL Bucket: catch (NullPointerException)<br/>🚫 UNREACHABLE!"]
        W1 --> W2 --> W3
    end

    subgraph Right["✅ CORRECT ORDER (Compiles & Works!)"]
        direction TB
        R1["🪣 SMALL Bucket: catch (NullPointerException)<br/>Catches NPE"]
        R2["🪣 MEDIUM Bucket: catch (ArrayIndexOutOfBounds)<br/>Catches AIOOBE"]
        R3["🪣 LARGE Bucket: catch (Exception e)<br/>Catches everything else!"]
        R1 --> R2 --> R3
    end

    style W1 fill:#f8cecc,stroke:#b85450,color:#000
    style W2 fill:#f5f5f5,stroke:#999999,color:#666
    style W3 fill:#f5f5f5,stroke:#999999,color:#666
    style R1 fill:#d5e8d4,stroke:#82b366,color:#000
    style R2 fill:#fff2cc,stroke:#d6b656,color:#000
    style R3 fill:#dae8fc,stroke:#6c8ebf,color:#000
```

* **Interview Trap Warning:** In Eclipse you see a red underline immediately, so interviewers paste reversed `catch` blocks into a plain **chat window / Notepad** and ask: *"What will be the output of this code?"*
* **Winning Answer:** *"This code will fail with a **Compilation Error** (`Unreachable catch block`) because the parent `Exception` block already catches all child exceptions, making the specific child `catch` blocks below it unreachable."*

---

## 🙋 6. Closing Student Doubts & Casual Discussions

* **Doubt #4 (Runtime vs. Compile Time):** *"Sir, do exceptions occur only at runtime or also at compile time?"*
  * **Instructor:** Objects are **never** created at compile time—since an exception is an object created and thrown when an abnormal condition hits, **exceptions ALWAYS occur at runtime!** *(See Technical Correction #1 for the Checked vs. Unchecked nuance!)*
* **Doubt #5 (Catching `Throwable`):** *"Can we write `catch (Throwable t)`?"*
  * **Instructor:** Technically yes, Java allows it—though in practice we catch `Exception` *(see Technical Correction #2!)*.
* **Doubt #6 (GitHub Copilot Discussion):** A student mentioned installing the **GitHub Copilot** plugin in Eclipse yesterday and noticed it auto-suggesting `try-catch` blocks before he finished typing.
  * **Instructor's Advice:** AI/Copilot is a tool that only follows what you ask—it doesn't understand your full business requirement. As a developer (especially while learning!), **you** must know *what* exception handling is needed and evaluate whether Copilot's suggestion is actually right instead of blindly accepting it!
* **Doubt #7 (Teaser for Day 47):** *"Can we catch an exception in any method?"*
  * **Instructor:** Yes! Today we only **consumed** the exception inside `try-catch`. **Tomorrow**, we will learn how to **inform the caller method** by **re-throwing or throwing a custom/meaningful exception** (`throw` & `throws`)!

---

## 🛠️ 7. Technical Corrections & Additional Explanations

> 💡 **[Additional Explanation — Beyond Lecture]:** Three subtle technical precisions that will protect you in senior Java Backend interviews:

1. **Checked vs. Unchecked Nuance on "Exceptions Only Occur at Runtime":**
   * The instructor is 100% right that **ALL exceptions actually *occur/throw* at runtime** (no exception object is ever created during compilation).
   * *Interview Precision:* When interviewers say "Compile-Time Exception", they actually mean **Checked Exceptions** (`IOException`, `SQLException`, `ClassNotFoundException`)—exceptions that the **compiler forces you to handle or declare** (`try-catch` or `throws`) at compile time, even though the exception itself only *happens* at runtime!
2. **Never Write `catch (Throwable t)` in Production Code:**
   * While `catch (Throwable t)` compiles, **`Throwable` is also the parent of `java.lang.Error`** (`OutOfMemoryError`, `StackOverflowError`, `NoClassDefFoundError`). Catching `Throwable` swallows fatal JVM errors that your application cannot safely recover from. Always stop at `catch (Exception e)`!
3. **Where Do `getMessage()` and `printStackTrace()` Actually Live? (`Throwable` vs. `Exception`):**
   * *In lecture:* While answering the `Throwable` question, the instructor briefly mentioned *"Throwable will not have more functionality, Exception will have all functionalities."*
   * *Correction:* Actually, **`java.lang.Throwable`** defines **ALL** the core methods (`getMessage()`, `printStackTrace()`, `getStackTrace()`, `getCause()`, `initCause()`). The `java.lang.Exception` class only provides constructors calling `super(...)`—it exists mainly as a **type marker** to separate recoverable `Exception`s from fatal `Error`s!

---

## 📊 8. Comparison Tables

### ⚖️ `Throwable` vs. `Exception` vs. `Error`
| Class | Direct Parent | Recoverable? | Should You `catch` It? | Examples |
| :--- | :--- | :--- | :--- | :--- |
| **`Throwable`** | `Object` (+ `Serializable`) | Mixed | ❌ No (catches fatal `Error`s too) | Parent of all exceptions & errors |
| **`Exception`** | `Throwable` | ✅ Yes (usually) | ✅ Yes (specific first, `Exception` last) | `NullPointerException`, `IOException`, `SQLException` |
| **`Error`** | `Throwable` | ❌ No (JVM-level failure) | ❌ No | `OutOfMemoryError`, `StackOverflowError` |

### ⚖️ Valid vs. Invalid `catch` Block Ordering
| Ordering Pattern | Compiles? | Reason |
| :--- | :--- | :--- |
| `catch (NullPointerException)` → `catch (RuntimeException)` → `catch (Exception)` | ✅ Yes | Child → Parent → Grandparent |
| `catch (NullPointerException)` → `catch (ArithmeticException)` | ✅ Yes | Sibling classes (unrelated order doesn't matter) |
| `catch (Exception)` → `catch (NullPointerException)` | ❌ **Compile Error** | `Unreachable catch block` (Parent already catches Child) |

---

## 🌍 9. Real-World Java Backend Project Examples

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **Microservices Exception Propagation (Controller → Service → Repository):**
   * `OrderController` calls `OrderService` which calls `OrderRepository`. If `OrderRepository` hits a DB failure, the exception **propagates up** the stack to `OrderController`, where Spring's `@RestControllerAdvice` intercepts it and returns an HTTP `500` or `404` JSON response.
2. **Why `Throwable` Is `Serializable` in Distributed Java (RMI / RPC / Spring Remoting):**
   * When Service A invokes Service B over Java RMI or a distributed message queue and Service B throws `InsufficientBalanceException`, Service B serializes the exception object (complete with message and stack trace) and streams it back to Service A!

---

## 🎤 10. Java Backend Interview Questions & Professional Answers

**Q1. What is Exception Propagation in Java?**
> **Professional Answer:** Exception propagation is the mechanism where an unhandled exception object created in a called method is automatically passed up the Call Stack to its caller method, continuing up the chain until a matching `catch` block handles it. If no method in the call stack handles it (including `main()`), it reaches the JVM's default exception handler, which ends the thread and prints the stack trace.

**Q2. Why does `java.lang.Throwable` implement the `Serializable` interface?**
> **Professional Answer:** Because in distributed systems (such as RMI, EJB, or multi-JVM architectures), an exception thrown on one JVM may need to be converted into a byte stream and transmitted across the network to a remote calling JVM, or persisted for logging/auditing. Implementing `Serializable` on `Throwable` automatically makes all subclasses serializable.

**Q3. What happens if you place `catch (Exception e)` before `catch (NullPointerException e)`?**
> **Professional Answer:** The code fails to compile with an **`Unreachable catch block`** error. Because `Exception` is the superclass of `NullPointerException`, it already intercepts all `NullPointerException` instances via upcasting, leaving the subclass `catch` block permanently unreachable. Multiple `catch` blocks must always be ordered from most specific (child) to most general (parent).

**Q4. Can exceptions occur at compile time?**
> **Professional Answer:** No—all exceptions occur and are instantiated as objects strictly at **runtime**. However, Java classifies certain exceptions as **Checked Exceptions** (e.g., `IOException`, `ClassNotFoundException`), meaning the **compiler checks at compile time** that the programmer has either handled (`try-catch`) or declared (`throws`) them.

**Q5. Why is catching `Throwable` discouraged in production Java applications?**
> **Professional Answer:** `Throwable` is the parent of both `Exception` and `Error`. Catching `Throwable` intercepts serious JVM-level errors like `OutOfMemoryError` and `StackOverflowError` that an application cannot safely recover from, potentially leaving the JVM in a corrupted or hung state.

---

## 🏋️ 11. Practice Problems (Without Solutions)

1. **3-Level Exception Propagation Trace:** Create 3 methods: `main()` → `processOrder()` → `validatePayment()` → `checkCardNumber(String card)`. Pass `null` as `card`, let `NullPointerException` propagate all the way to the JVM, and read the 3-line stack trace. Then add a `try-catch` in `processOrder()` and observe how propagation stops there!
2. **Bucket Ordering Compiler Challenge:** Write a single `try` block followed by 4 `catch` blocks: `NumberFormatException`, `IllegalArgumentException`, `RuntimeException`, and `Exception`. First put them in the **valid** order (Child → Parent → Grandparent) and compile. Then swap `IllegalArgumentException` and `NumberFormatException` and record the exact compiler error!
3. **Nested `try-catch` Lab:** Write an outer `try-catch` block handling `Exception` and an inner `try-catch` block inside it handling `ArithmeticException`. Trigger both an `ArithmeticException` (caught by inner) and a `NullPointerException` (missed by inner, propagated to outer) and trace the execution flow.
4. **Serializing an Exception Object:** Create a `new NullPointerException("Account number missing")` object and serialize it to `error.ser` using `ObjectOutputStream` (from Day 41!) without implementing `Serializable` yourself—confirming firsthand that `Throwable` is already `Serializable`!

---

## ⚡ 12. Quick Revision Cheat Sheet

* 📡 **Exception Propagation:** Unhandled exception object travels up the Call Stack: `validateAccountDetails()` → `doActivate()` → `main()` → **JVM** (crashes & prints stack trace).
* 🌳 **Hierarchy:** `Object` → **`Throwable`** *(implements `Serializable`!)* → **`Exception`** (recoverable) & **`Error`** (fatal JVM error).
* 🏷️ **Why `Throwable` Is `Serializable`:** Allows exception objects to be sent across JVMs/networks in distributed systems.
* 🪣 **Multiple `catch` Ordering Rule:** **Small → Medium → Large** (**Child → Parent → Grandparent**). Putting `catch (Exception e)` on top = **Compile-Time Error (`Unreachable catch block`)**!
* 🔍 **Matching Flow:** JVM scans `catch` blocks top-to-bottom → picks **first exact or parent match** → skips remaining `try` lines → continues execution after `try-catch`.
* ⏱️ **Runtime Only:** All exceptions **occur at runtime** (exception objects are never created at compile time).
* ⚠️ **`catch (Throwable)` Warning:** Compiles, but **avoid in production** because it catches fatal JVM `Error`s.
* 💡 **Interview Edge:** Always think and speak about **negative scenarios**—and never rely on memorizing 1,000 exception names; master the handling process!

---

[← Previous](44-Exception-Handling-1-Fundamentals-Day-45.md) · [Class index](README.md) · [Next →](46-Exception-Handling-3-Finally-Block-Day-47.md)
