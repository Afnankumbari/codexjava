<a id="lesson-47"></a>

## 47 - Exception Handling 4 - Throw, Throws and Custom Exceptions - Day 48

[← Previous](46-Exception-Handling-3-Finally-Block-Day-47.md) · [Class index](README.md) · [Next →](48-Exception-Handling-5-Exceptions-and-Errors-Day-49.md)

**📖 What is the difference between throw and throws?**

Use `throw` to raise an exception. Use `throws` in a method declaration to tell callers which exceptions can leave it.

A **custom exception** is an exception class you write to describe a specific problem.

**💡 Example** — A booking method can declare `throws SoldOutException`. When no seats remain, it can execute `throw new SoldOutException();`.

# ☕ Java Backend Developer Class Notes — Day 48: Exception Handling (Part 4 — `throw` vs. `throws`, Custom Business Exceptions, Java 7 Multi-Catch & Production Error Codes)

> **📺 Lecture Source:** Exception Handling 4 day 48
> **🎯 Phase 1 — Complete Chat Notes** *(Chronological coverage, zero timestamps, no invented lecture details.)*

---

## 🧭 1. Opening Announcements & The Golden Rule of Exceptions

* 📦 **GitHub Repository Announcement:** All class code is now pushed to **GitHub** so students can clone and refer directly instead of waiting for WhatsApp files (a real-time GitHub workflow session will also be conducted later). Students with extra energy can also browse older batch repositories (e.g., the 27th October offline batch) for advanced concepts.
* 📌 **The Golden Rule of Exception Handling:**
  > **"An exception must EITHER be HANDLED (`try-catch`) OR THROWN (`throw` / `throws`)!"**
* 💼 **Real-Life Accountability Analogy:**
  * If someone assigns you a task, **either do it** OR **immediately say "No, I can't do it"** so someone else can take over.
  * The worst mistake (in humans and software!) is silently swallowing the task and saying hours later *"My system wasn't working."*
  * Similarly, if a method cannot handle an exception, it must **throw it immediately to the caller**!

---

## 🎯 2. `throw` vs. `throws` Keywords (Translating Technical Errors for Callers)

### 📖 Professional Interview Definitions
* **`throw`** raises one exception at that point in the code. You can throw a new object, as in `throw new IllegalArgumentException();`, or an existing exception, as in `throw e;`.
* **`throws`** lists exceptions a method may pass to its caller. For example, `void read() throws IOException` tells the caller to handle or declare the checked exception. The declaration alone does not throw it.

### 🏢 Instructor's Hilarious Corporate Leave Analogy (Why Catch & Re-Throw a New Exception?)
When a student asked *"Why catch `NullPointerException` only to `throw` another exception?"*, the instructor gave a spot-on corporate analogy:
* **Actual Root Cause (Internal Method):** You are secretly **attending a job interview** (`NullPointerException`).
* **What You Tell Your Manager (Caller Layer 1):** *"I'm not keeping well"* (`throw new Exception("Account number is not starting with SBI...")`).
* **What Your Manager Tells the Director (UI / Top Layer):** *"He worked late last night and is taking a break"* (`Internal Server Error — Please try again later`).
* **Takeaway:** You **never** expose raw internal `NullPointerException` details to callers or end users—you **consume** the technical exception and **throw a meaningful exception** so the caller can make an informed decision!

### 💻 Verifiable Java Program #1: `throw` & `throws` Across Caller Layers

```java
import java.io.IOException;

public class AccountManagement {

    // 'throws' declares that callers MUST be ready to handle Exception (or IOException)
    private boolean validateAccount(String accountNumber) throws Exception, IOException {
        try {
            return accountNumber.startsWith("SBI"); // 💥 Throws NPE if accountNumber is null
        } catch (NullPointerException e) {
            // Consuming internal NPE and throwing a meaningful new Exception object to the caller!
            throw new Exception("Account number is null or not a valid SBI account!");
            // ❌ Any line written here after 'throw' is UNREACHABLE (Compile Error!)
        }
    }

    public void activateAccount(String accountNumber) {
        try {
            boolean isValid = validateAccount(accountNumber);
            System.out.println("Account valid: " + isValid);
        } catch (Exception e) {
            // Caller receives the exact meaningful message and can decide next action!
            System.out.println("Caller received error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        AccountManagement am = new AccountManagement();
        am.activateAccount(null);
    }
}
```

### 🖥️ Verified Console Output
```text
Caller received error: Account number is null or not a valid SBI account!
java.lang.Exception: Account number is null or not a valid SBI account!
	at AccountManagement.validateAccount(AccountManagement.java:11)
	at AccountManagement.activateAccount(AccountManagement.java:18)
	at AccountManagement.main(AccountManagement.java:29)
```

### 🙋 Key Student Doubts on `throw` & `throws`
* **Doubt #1:** *"When we catch `NullPointerException` and `throw new Exception(...)`, are BOTH exception objects sent to the caller?"*
  * **Answer:** **No!** Only the **new `Exception` object** is sent—the original `NullPointerException` is consumed inside `catch` (unless you explicitly chain it as a cause: `new Exception("msg", e)`).
* **Doubt #2:** *"Why did `throw new FileNotFoundException()` force `throws` in the method signature, while `throw new NullPointerException()` did NOT?"*
  * **Answer:** `FileNotFoundException` is a **Checked Exception** (compiler forces `throws` or `try-catch`), whereas `NullPointerException` is an **Unchecked Exception** (compiler does not force `throws`).
* **Doubt #3:** *"If we don't handle an exception, does the JVM 'handle' it?"*
  * **Instructor's Correction:** **NEVER say "JVM handles the exception"!** If the JVM handled it, your program wouldn't crash! The JVM simply **receives** the unhandled exception object and **ends** the thread abruptly.

---

## 🏗️ 3. Custom / Business / User-Defined Exceptions

### 🚨 Why Built-In Exceptions (and `boolean false`) Are NOT Enough!
Suppose a user tries to transfer **₹1,200** on **PhonePe**, but their balance is only **₹1,000**:
* Can you throw `NullPointerException`, `ArithmeticException`, or `NumberFormatException`? **No!** None of those describe insufficient funds.
* Can `checkBalance()` simply return **`false`**? **No!** Returning `false` is ambiguous—was the balance too low, OR did the **database connection fail**? If you return `false` on a DB failure, the UI would wrongly tell the customer *"Insufficient Balance"*!
* **Solution:** Create **Custom (Business / User-Defined) Exceptions** (`InsufficientBalanceException`, `FundTransferException`)!

### 📋 4 Rules for Creating a Custom Exception Class
1. **Package:** Place all custom exceptions in a dedicated **`exception`** package (e.g., `com.project.finance.exception`).
2. **Naming Convention:** Always end the class name with **`Exception`** (e.g., `InsufficientBalanceException`).
3. **Inheritance:**
   * `extends RuntimeException` → Creates an **Unchecked** custom exception.
   * `extends Exception` → Creates a **Checked** custom exception (forces every caller to handle or declare `throws`).
4. **Constructor & `serialVersionUID`:** Add a constructor accepting `String message` that calls **`super(message)`** (and optionally add `serialVersionUID` for distributed JVM-to-JVM transfer!).

### 💻 Verifiable Java Program #2: Two-Layer Custom Business Exceptions (PhonePe Fund Transfer)

```java
// 1. Custom Exception #1 (Unchecked — extends RuntimeException)
class InsufficientBalanceException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// 2. Custom Exception #2 (With Production Error Code!)
class FundTransferException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private String errorCode;

    public FundTransferException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}

// 3. Payment Service
class PaymentService {

    private int balance = 1000; // Hardcoded for demo (comes from DB in real apps)

    // Best practice: declare 'throws InsufficientBalanceException' to warn callers!
    private boolean checkBalance(String accountNumber, int amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Account " + accountNumber + " does not have enough balance. Current balance: " + balance
            );
        }
        return true;
    }

    public void doPayment(String accountNumber, int amount) {
        try {
            checkBalance(accountNumber, amount);
            System.out.println("Payment of Rs. " + amount + " successful!");
        } catch (InsufficientBalanceException e) {
            // Business layer translates/wraps into caller-facing FundTransferException
            throw new FundTransferException(
                "AMZ-1101",
                "Transfer failed: Either insufficient funds OR your newly opened account is not activated yet (wait 12-24 hrs)."
            );
        }
    }
}

// 4. Caller / Driver
public class PaymentDriver {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        try {
            service.doPayment("SBI001234", 1200);
        } catch (FundTransferException e) {
            System.out.println("Error Code: " + e.getErrorCode());
            System.out.println("Message: " + e.getMessage());
        }
        System.out.println("Application continues safely...");
    }
}
```

### 🖥️ Verified Console Output
```text
Error Code: AMZ-1101
Message: Transfer failed: Either insufficient funds OR your newly opened account is not activated yet (wait 12-24 hrs).
Application continues safely...
```

### 🔄 Custom Exception Wrapping Flow Diagram
```mermaid
flowchart LR
    CB["🏦 checkBalance('SBI001234', 1200)<br/>balance (1000) < amount (1200)"]
    DP["💳 doPayment()<br/>Catches InsufficientBalanceException<br/>Wraps with Error Code AMZ-1101"]
    UI["📱 Caller / UI<br/>Catches FundTransferException<br/>Shows clean message + Error Code"]

    CB -->|"throw new InsufficientBalanceException"| DP
    DP -->|"throw new FundTransferException"| UI

    style CB fill:#f8cecc,stroke:#b85450,color:#000
    style DP fill:#fff2cc,stroke:#d6b656,color:#000
    style UI fill:#d5e8d4,stroke:#82b366,color:#000
```

### 🛒 Real-World E-Commerce Custom Exceptions (Guaranteed Interview Answer!)
Interviewers frequently ask: **"Can you name some custom/business exceptions you created in your project?"** *(Only real-world developers can answer this naturally!)*
* `UserAlreadyExistsException`
* `EmailAlreadyRegisteredException`
* `DuplicateProductException`
* `DeliveryAreaNotInServiceException`
* `MaxQuantityExceededException` / `MinQuantityFaultException`
* `DuplicateUserException`
* `InternalServerException`

### 🙋 Deep-Dive Student Doubt: Why Is `RuntimeException` Unchecked Even Though It Extends `Exception`?
* **Student:** *"`RuntimeException` is a child of `Exception`, just like `IOException`. How does Java treat `IOException` as checked but `RuntimeException` as unchecked?"*
* **Instructor:** It is explicitly built into the **Java Compiler's design rules**! Just as the compiler is programmed with Java syntax rules, it is specifically designed to enforce compile-time checks for all direct/indirect subclasses of `Exception` **EXCEPT `RuntimeException` (and its subclasses)** and **`Error`**.
* **Live Proof:** Changing `FundTransferException extends RuntimeException` → `extends Exception` immediately turned it into a **Checked Exception** and triggered red compile errors on every unhandled caller!

---

## 🔀 4. Java 7 Multi-Catch Block (`catch (Ex1 | Ex2 e)`)

### 📖 Professional Interview Definition
> **Multi-catch** lets one catch block handle several exception types. Separate the types with a vertical bar. One listed type cannot be a subclass of another.

### 💻 Verifiable Java Example #3: Valid vs. Invalid Multi-Catch
```java
try {
    String input = null;
    int num = Integer.parseInt(input);
} catch (NullPointerException | NumberFormatException e) {
    // ✅ VALID! NullPointerException & NumberFormatException have NO parent-child relationship
    System.out.println("Invalid numeric input provided: " + e.getMessage());
}

// ❌ INVALID (Compile-Time Error!): Parent–child relationship inside multi-catch!
// catch (RuntimeException | NullPointerException e) { ... }
// Error: "The exception NullPointerException is already caught by the alternative RuntimeException"
```

### 📌 Multi-Catch Rules to Remember
1. **No Parent–Child Relationship Allowed:** Combining `Exception | NullPointerException` or `RuntimeException | NullPointerException` causes a **compile-time error** (redundant/unreachable).
2. **When to Use Multi-Catch vs. Multiple `catch`:**
   * Same recovery logic / common message → Use **Multi-Catch (`|`)**.
   * Different messages or different recovery actions per exception → Use **separate `catch` blocks** (the traditional approach).

---

## 🏷️ 5. Production Error Codes & Support / Chatbot Workflow

In real enterprise systems (Flipkart, Amazon, Airtel TV, DishTV), custom exceptions carry a **unique Error Code** (e.g., `AMZ-1000`, `AMZ-110`, `AMZ-1101`, `AMZ-228`):
* **📺 Airtel TV / DishTV & Amazon Support Analogy:**
  1. Customer sees `Internal Server Error — AMZ-228` on screen and calls Customer Care (or types `AMZ-228` into a **guided Chatbot**).
  2. The support agent / chatbot looks up `AMZ-228` in the engineering knowledge base → *"Activation pending; ask customer to restart set-top box"* (or for `AMZ-101` → *"Email already registered; try another email ID"*).
  3. The issue gets solved in 2 minutes **without ever escalating to a backend engineer**!

---

## 🔥 6. Instructor's Career Advice & Off-Topic Q&A

* 🎯 **Discipline & "Fear of Failure" Pep Talk:**
  * When a student forgot why `serialVersionUID` appeared on custom exceptions, the instructor shared a real story from a previous batch: an *"average"* student who attended **every single class regularly** with a healthy **fear of failure** landed a job in **1 month**, while an overconfident *"50%-Java-expert"* classmate who skipped fundamentals was still struggling!
  * *"The industry doesn't just look for geniuses—it hires **disciplined, consistent engineers** who never skip the basics!"*
* 🤖 **Off-Topic Q&A — "What Is a Forward Deployed Engineer?"**
  * **Answer:** A next-level, end-to-end hybrid role combining **Backend Engineering + DevOps + AI**.
  * 😄 **Instructor's Joke:** *"First become a solid engineer and get deployed somewhere—then become a Forward Deployed Engineer!"*

---

## 🛠️ 7. Technical Corrections & Additional Explanations

> 💡 **[Additional Explanation — Beyond Lecture]:** Three interview-grade technical details to elevate Day 48:

1. **Preserve the Original Cause (Exception Chaining) When Wrapping Exceptions:**
   * *In lecture:* `throw new Exception("Account number is not valid...");` creates a brand-new exception without attaching the original `NullPointerException e`.
   * *Production Best Practice:* Always pass the original exception `e` as the **2nd argument (`cause`)** so the original root-cause stack trace is **never lost** in production logs!
     ```java
     throw new FundTransferException("AMZ-1101", "Transfer failed", e); // Inside constructor: super(message, cause);
     ```
2. **Implicit `final` Variable in Java 7 Multi-Catch:**
   * Inside `catch (NullPointerException | NumberFormatException e)`, the exception parameter `e` is **implicitly `final`**—you **cannot reassign** `e = new RuntimeException();` inside a multi-catch block (compile-time error!).
3. **Should Custom Business Exceptions Be Checked (`Exception`) or Unchecked (`RuntimeException`) in Spring Boot?**
   * In modern **Spring Boot** microservices, custom business exceptions almost always extend **`RuntimeException`** (Unchecked), because:
     1. They avoid polluting every intermediate method signature with `throws`.
     2. Spring's **`@Transactional`** rolls back database transactions **by default ONLY for `RuntimeException` and `Error`** (NOT for Checked Exceptions unless `rollbackFor = Exception.class` is configured!).

---

## 📊 8. Comparison Tables

### ⚖️ `throw` vs. `throws` (Guaranteed Interview Question!)
| Feature | `throw` | `throws` |
| :--- | :--- | :--- |
| **Purpose** | Explicitly **throws an exception object** | **Declares** exceptions a method *may* throw |
| **Where Used** | Inside the **method body** | In the **method signature** |
| **Syntax** | `throw new InsufficientBalanceException("msg");` | `void pay() throws IOException, SQLException` |
| **Number of Exceptions** | Only **1** exception object at a time | **Multiple** exception classes (comma-separated) |
| **Followed By** | An **instance (object)** of `Throwable` | **Class names** of `Throwable` subclasses |

### ⚖️ Custom Checked Exception vs. Custom Unchecked Exception
| Feature | Custom Checked (`extends Exception`) | Custom Unchecked (`extends RuntimeException`) |
| :--- | :--- | :--- |
| **Compiler Enforces Handling?** | ✅ **Yes** (must `try-catch` or `throws`) | ❌ **No** (optional) |
| **Spring `@Transactional` Auto-Rollback?** | ❌ No (unless `rollbackFor` specified) | ✅ **Yes** (Default!) |
| **When to Use** | Recoverable external/contractual failures | Business rule violations (`InsufficientBalanceException`) |

### ⚖️ Multiple `catch` Blocks vs. Java 7 Multi-Catch (`|`)
| Feature | Multiple `catch` Blocks | Java 7 Multi-Catch (`catch (A | B e)`) |
| :--- | :--- | :--- |
| **Parent–Child Allowed?** | ✅ Yes (Child **before** Parent) | ❌ **No** (Compile-Time Error!) |
| **Handling Logic** | Different message/logic per exception | Single shared message/logic |
| **Parameter `e` Reassignable?** | Yes | ❌ **No** (Implicitly `final`) |

---

## 🌍 9. Real-World Java Backend Project Examples

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **Spring Boot Standard Custom Exception + `@RestControllerAdvice` Pattern:**
   * A custom `OrderNotFoundException extends RuntimeException` carries an `errorCode` (`ORD-404`) and message. The Service throws it, and a `@RestControllerAdvice` catches it and returns HTTP `404 Not Found` with `{ "errorCode": "ORD-404", "message": "Order #123 not found" }`.
2. **Microservices Exception Translation:**
   * Catching a low-level `DataAccessException` (JPA/SQL) in the Service layer and wrapping it into a clean domain exception `PaymentProcessingException("PAY-500", "Unable to process payment", e)` so internal DB table names never leak to external API clients.

---

## 🎤 10. Java Backend Interview Questions & Professional Answers

**Q1. What is the difference between `throw` and `throws` in Java?**
> **Professional Answer:** `throw` is used **inside a method body** followed by a single exception **object** (`throw new CustomException()`) to explicitly raise an exception and immediately transfer control to the caller. `throws` is used in the **method signature** followed by one or more exception **class names** (`throws IOException, SQLException`) to inform callers that they must handle or propagate those exceptions.

**Q2. How do you create a Custom (User-Defined) Exception in Java, and when should it extend `Exception` vs. `RuntimeException`?**
> **Professional Answer:** Create a class ending in `Exception` inside a dedicated `exception` package, extend either `Exception` (Checked) or `RuntimeException` (Unchecked), define `serialVersionUID`, and provide constructors calling `super(message)` (and `super(message, cause)` for exception chaining). Extend `RuntimeException` for business rule violations (especially in Spring Boot, where `@Transactional` auto-rolls back on unchecked exceptions) and `Exception` only when callers must be forced at compile time to recover.

**Q3. Can you name 3–4 custom business exceptions you have used in your backend project?**
> **Professional Answer:** In an e-commerce/banking backend, common domain exceptions include `InsufficientBalanceException`, `UserAlreadyExistsException`, `DeliveryAreaNotInServiceException`, and `DuplicateProductException`—each carrying a unique **error code** (like `AMZ-1101`) for support teams and standardized API error responses.

**Q4. What are the rules of Java 7's Multi-Catch block (`catch (Ex1 | Ex2 e)`)?**
> **Professional Answer:** Multiple exceptions separated by `|` **must NOT have a parent–child inheritance relationship** (otherwise compilation fails), and the caught exception variable `e` is **implicitly `final`** (cannot be reassigned inside the catch block).

**Q5. Why does `RuntimeException` behave as Unchecked even though it extends `Exception`?**
> **Professional Answer:** By Java Language Specification (compiler design), `Throwable` and `Exception` are checked, while **`RuntimeException` (and its subclasses) and `Error` (and its subclasses)** are explicitly exempted by `javac` from compile-time handle-or-declare enforcement.

---

## 🏋️ 11. Practice Problems (Without Solutions)

1. **Custom Exception + Error Code Lab:** Create a `com.ecommerce.exception` package with two custom exceptions: `UserAlreadyExistsException` (`extends RuntimeException`, with `errorCode` + `cause` constructor) and `InvalidCouponException` (`extends Exception` — Checked!). Write a `CheckoutService` that throws both and observe how the compiler treats them differently in `main()`.
2. **Exception Wrapping & Chaining:** Catch a `NumberFormatException` inside `parseOrderAmount(String raw)` and re-throw a custom `InvalidOrderAmountException("ORD-400", "Invalid amount format", e)`. Print `e.getCause()` in `main()` to verify the original `NumberFormatException` is preserved!
3. **Java 7 Multi-Catch Rules Test:** Write a `try` block that can throw `NullPointerException` or `ArrayIndexOutOfBoundsException`. Handle both in a single `catch (NullPointerException | ArrayIndexOutOfBoundsException e)` block. Then test two intentional errors: (a) adding `| RuntimeException` to the pipe, and (b) trying `e = new RuntimeException();` inside the catch block.
4. **Why `boolean` Fails Refactor:** Write a `withdraw(double amount)` method that initially returns `boolean` for both low balance and DB offline. Refactor it to throw `InsufficientBalanceException` vs. `DatabaseConnectionException` so the caller displays accurate messages for each failure.

---

## ⚡ 12. Quick Revision Cheat Sheet

* 📌 **Golden Rule:** Every exception must either be **Handled (`try-catch`)** OR **Thrown (`throw` / `throws`)**. (JVM never "handles" exceptions—it crashes!)
* 🎯 **`throw` vs. `throws`:**
  * **`throw`** = inside method body, throws **1 exception object** (`throw new CustomException("msg");`), exits immediately.
  * **`throws`** = in method signature, warns callers of **1 or more exception classes** (`throws IOException, SQLException`).
* 🏗️ **Custom Business Exception Recipe:** Dedicated `exception` package → name ends with `Exception` → `extends RuntimeException` (Unchecked) or `extends Exception` (Checked) → `serialVersionUID` → constructor calling `super(message)` (+ `super(message, cause)` for chaining!).
* 🛒 **Interview Examples:** `InsufficientBalanceException`, `FundTransferException`, `UserAlreadyExistsException`, `DeliveryAreaNotInServiceException`, `DuplicateProductException`.
* 🔀 **Java 7 Multi-Catch (`|`):** `catch (NullPointerException | NumberFormatException e)` → **NO parent–child relationship allowed**, and `e` is **implicitly `final`**!
* 🏷️ **Production Error Codes:** Attach unique codes (`AMZ-1101`, `AMZ-228`) to business exceptions so support teams & chatbots resolve user issues without escalating to engineers.
* 🧠 **Compiler Rule:** `Exception` subclasses are **Checked** *except* `RuntimeException` (+ subclasses) and `Error` (+ subclasses), which are **Unchecked**.

---

[← Previous](46-Exception-Handling-3-Finally-Block-Day-47.md) · [Class index](README.md) · [Next →](48-Exception-Handling-5-Exceptions-and-Errors-Day-49.md)
