<a id="lesson-38"></a>

## 38 - Interfaces from Java 7 to Java 9 - Day 39

[← Previous](37-Interfaces-2-Default-Methods-Day-38.md) · [Class index](README.md) · [Next →](39-Interface-Types-and-Lambda-Introduction-Day-40.md)

**📖 How did interfaces change in Java 8 and 9?**

Java 8 added default and static methods to interfaces. Java 9 added private methods.

A **static method** belongs to the interface. A **private method** lets methods inside the interface share code.

**💡 Example** — Call a public static helper with `Payment.validate()`. A private helper is for use inside the interface.

# ☕ Java Backend Developer Class Notes — Day 39: Evolution of Interfaces (Java 7 → 8 → 9), `static` & `private` Methods, and Types of Interfaces

> **📺 Lecture Source:** Interface 7 to 9 day 39
> **🎯 Phase 1 — Complete Chat Notes** *(Chronological coverage, zero timestamps, all code and diagrams verified directly from the lecture's visual frames and audio.)*

---

## 🧭 1. Recap of Java 7 → Java 8 & Instructor's "Rule of Life"

### 🔄 Quick Chronological Recap (Written in Word Doc)
* **Java 7 Interface:** **100% contract-based**. If an interface has 10 methods, all implementing classes (say, 30 classes) **must** implement all 10 methods—even if a new feature introduced 10 years later (e.g., 2015 → 2025) is only needed by 5–10 classes.
* **Java 8 `default` Method:** Introduced to make new methods **optional** so existing implementing classes don't break (**backward compatibility**).

### 😄 Instructor's Life Rule & Jokes (Casual Discussion)
* 💡 **Rule of Life:** *"All beautiful things come with some problem!"*
  * **Car & Highway:** Cars came → highways came → road accidents started happening!
  * **📱 The iPhone & Chai-ki-Dukaan Joke:** What is the disadvantage of owning an expensive **iPhone**? First, you have to pay for third-party apps. Second, at a **tea stall (*chai ki dukaan*)**, your Android friends force you to pay the bill saying: *"Bhai, iPhone wala hai, tu toh paise wala hai!"*
* Similarly, Java 8's beautiful **`default` method** feature also introduced a hidden downside (which we will uncover and fix in **Java 9**!).

---

## ⚙️ 2. Java 8 Feature #2: `static` Methods in Interfaces (Utility / Common Logic)

### 🚨 The Duplicate Code Problem Across Implementing Classes (`draw.io`)
While updating interfaces in Java 8, the Java creators noticed another major real-world problem: **implementing classes were writing duplicate utility code**.

```mermaid
flowchart TD
    IB["📜 IBooking<br/>(Common Utility: static printTicket())"]
    BB["🚌 BusBooking<br/>printTicket() — 200 lines (Duplicate!)"]
    TB["🚆 TrainBooking<br/>printTicket() — 150 lines (Duplicate!)"]
    FB["✈️ FlightBooking<br/>printTicket() — 250 lines (Duplicate!)"]
    Dup["⚠️ Duplicate Utility Code<br/>(500+ lines repeated across 50 classes!)"]

    IB --> BB
    IB --> TB
    IB --> FB
    BB --> Dup
    TB --> Dup
    FB --> Dup

    style IB fill:#dae8fc,stroke:#6c8ebf,stroke-width:2px,color:#000
    style BB fill:#fff2cc,stroke:#d6b656,stroke-width:2px,color:#000
    style TB fill:#f8cecc,stroke:#b85450,stroke-width:2px,color:#000
    style FB fill:#d5e8d4,stroke:#82b366,stroke-width:2px,color:#000
    style Dup fill:#f5f5f5,stroke:#b85450,stroke-width:2px,color:#000
```

* Every booking class (`BusBooking`, `TrainBooking`, `FlightBooking`) needs to **print / generate a PDF ticket**.
* 😄 **Classroom Joke:** While setting dummy line counts (`BusBooking` = 200 lines, `FlightBooking` = 250 lines), the instructor joked: *"Train thoda sasta hai, toh 150 lines!"* ("Trains are a bit cheaper, so 150 lines!")
* 🎤 **Mic Glitches Banter:** When the classroom mic stopped briefly, the instructor teased a student: *"So rahe the kya? Mic bhi yahin hai, main bhi yahin hoon... Bhavna ko samajh rahe ho na?"* ("Were you sleeping? You understand the emotion, right?")
* If **50 classes** each write their own `printTicket()` (150–500 lines each), that is massive **code duplication**!

### ✅ Java 8 Solution: `public static` Utility Methods Inside the Interface
* **Professional Interview Definition:**
  > **Java 8 `static` Methods in Interfaces** are utility/helper methods defined directly inside an interface using the **`static`** keyword. They belong strictly to the interface itself (not inherited or overridden by implementing classes) and are called via **`InterfaceName.methodName()`** to eliminate duplicate helper logic across implementing classes.
* **Difference from Abstract Methods:** Booking a train vs. booking a flight has completely different business logic (so `book()` stays `abstract`), whereas **printing a PDF** or **calculating interest** is a **common utility** that belongs in a **`static` method** inside `IBooking`.

### 💻 Verifiable Java Code: Calling `IBooking.printTicket()` from Child Classes
> **📦 Package:** `com.kodewala.inf2`

```java
// Inside IBooking.java
// common or utility method
public static void printTicket(String path, String contents)
{
    // 200 lines --> printing the ticket
    System.out.println("Printing ticket.. static method...");
}
```

```java
// Inside BusBooking.java
void printTicket(String path, String contents)
{
    IBooking.printTicket("", "");
}

// Inside FlightBooking.java (renamed to clarify it's an independent method!)
void printFlightTicket(String path, String contents)
{
    IBooking.printTicket("", "");
}

// Inside TrainBooking.java
void printTrainTicket(String path, String contents)
{
    IBooking.printTicket("", "");
}
```

### 🙋 Student Doubt #1: Are `IBooking.printTicket()` and `FlightBooking.printTicket()` the Same Method?
* **Student:** *"Sir, `IBooking.printTicket()` and `FlightBooking.printTicket()`—both are separate individual methods, right? Can we name the method in `FlightBooking` anything?"*
* **Instructor:** **Yes!** They are completely separate. To make it obvious, the instructor renamed them to `printFlightTicket()` and `printTrainTicket()`. The point is that `FlightBooking` no longer writes 250 lines of PDF logic—it simply delegates to **`IBooking.printTicket("", "")`**.

---

## 🔒 3. Java 9 Feature: `private` & `private static` Methods in Interfaces

### 🚨 The Hidden Problem Introduced by Java 8 `default` Methods!
Remember the rule: *"Every beautiful feature brings a problem."*
Once Java 8 allowed **concrete logic** inside interfaces via `default` methods, suppose `IBooking` has **two `default` methods**:
1. `autoUpgrade()` (500 lines): Check status → **Connect to Database (25 lines)** → Upgrade ticket.
2. `sendNotification()` (200 lines): **Connect to Database (25 lines)** → Fetch user email → Send notification.
*(Banking example also given: `transferFund()` and `bookFD()` both need `checkBalance()`!)*

* ❌ **Problem in Java 8:** Those **25 lines of DB connection code** have to be **duplicated** across every `default` method (if you have 10 `default` methods, you repeat those 25 lines 10 times!).
* **Why couldn't you make `connecttoDB()` a `public static` method in Java 8?** Because `public` exposes internal DB connection logic to all external classes—which breaks encapsulation/abstraction!
* **Compile-Time Error in Java 8:** Writing `private void connecttoDB()` on `JavaSE-1.8` fails with:
  ```text
  Illegal modifier for the interface method connecttoDB. Only public, abstract, default, static and strictfp are permitted
  ```

### ✅ Java 9 Solution: `private` & `private static` Helper Methods
* **Professional Interview Definition:**
  > **Java 9 `private` Methods in Interfaces** allow an interface to encapsulate **internal, reusable helper logic** shared between multiple `default` methods (using `private`) or between `static` and `default` methods (using `private static`), eliminating **code duplication inside the interface** without exposing internal helpers to implementing classes.
* 😄 **Instructor's Java Version Joke:** While upgrading the Eclipse project from `JavaSE-1.8` → `JavaSE-9` (*Right-click JRE System Library → Properties → Execution environment → JavaSE-9*), he joked: *"Aadhi janta Java 26 pe baithi hai! This is not your Android or iOS latest version—move slowly! First test on Java 8 to see the error, then switch to Java 9 to see it vanish."*

### 💻 Verifiable Complete `IBooking.java` (Java 9 — All 5 Method Types!)
> **📦 Package:** `com.kodewala.inf2` *(Execution Environment: JavaSE-9)*

```java
package com.kodewala.inf2;

/**
 * in 2010 - MMT
 */
public interface IBooking {

    // 1. Abstract Methods (Java 7 & earlier — Mandatory 100% contract)
    // what to do.?
    public abstract Booking book();
    public abstract void cancelBooking();
    public abstract Booking checkStatus();
    SearchResult search();

    // 2. Default Method #1 (Java 8 — Optional, Backward Compatibility)
    // optional -- 2020
    public default void autoUpgrade() // to some of the classes
    {
        // 500 lines(checking status, connecting with database(25 lines), upgrading)
        connecttoDB();
        System.out.println("IBooking.autoUpgrade()...............");
    }

    // 3. Default Method #2 (Java 8 — Reuses private helper!)
    // optional -- 2020
    public default void sendNotification() // to some of the classes
    {
        // 200 lines (connecting with database(25 lines), get user details and send notification)
        connecttoDB();
        System.out.println("IBooking.sendNotification()...............");
    }

    // 4. Private Static Helper Method (Java 9 — Eliminates internal code duplication!)
    private static void connecttoDB()
    {
        System.out.println("IBooking.connecttoDB()");
    }

    // 5. Public Static Utility Method (Java 8 — Common utility for implementing classes)
    // common or utility method
    public static void printTicket(String path, String contents)
    {
        connecttoDB();
        // 200 lines --> printing the ticket
        System.out.println("Printing ticket.. static method...");
    }
}
```

### 🔍 Line-by-Line Explanation & Execution Flow
* `autoUpgrade()` and `sendNotification()` are `default` (instance-level) methods—both call `connecttoDB()` instead of repeating 25 lines of DB code.
* `printTicket()` is a `static` method—it can **also** call `connecttoDB()` **only because** `connecttoDB()` was marked **`private static`**.
* **Student Doubt #2:** *"Sir, can we call a non-static `private void connecttoDB()` inside `public static void printTicket()`?"*
  * **Answer:** **No!** The instructor removed `static` live and showed the classic Java error: `Cannot make a static reference to the non-static method connecttoDB() from the type IBooking`. Standard Java static-vs-non-static rules apply! Making it `private static` lets **both** `default` and `static` methods call it cleanly.

### 🗺️ Complete Evolution Diagram: Java 7 → Java 8 → Java 9 Interfaces
```mermaid
flowchart LR
    J7["📜 Java 7 & Earlier<br/>• public abstract methods<br/>• public static final constants<br/>❌ Problem: No backward compatibility"]
    J8["⚡ Java 8<br/>+ default methods (optional)<br/>+ public static methods (utility)<br/>❌ Problem: Code duplication between default methods"]
    J9["🔒 Java 9<br/>+ private methods (helper for default)<br/>+ private static methods (helper for static & default)<br/>✅ Clean, DRY & Encapsulated!"]

    J7 -->|"Solved Backward Compatibility<br/>& Child Duplication"| J8
    J8 -->|"Solved Internal Interface<br/>Code Duplication"| J9

    style J7 fill:#f8cecc,stroke:#b85450,stroke-width:2px,color:#000
    style J8 fill:#fff2cc,stroke:#d6b656,stroke-width:2px,color:#000
    style J9 fill:#d5e8d4,stroke:#82b366,stroke-width:2px,color:#000
```

---

## 🧩 4. Three Types of Interfaces in Java

The instructor introduced the **3 types of interfaces** (high-level overview today; deep dive next week):

1. **📘 Normal Interface:** Contains **more than one** abstract method (e.g., `IBooking`, or `IInvoice` with `doInvoice()` and `canInvoice()`).
2. **⚡ Functional Interface (SAM — Single Abstract Method):** Contains **exactly ONE** abstract method.
   * *Crucial Rule:* It can still have **any number (even 100!) of `default`, `static`, or `private` methods**—as long as it has **only 1 abstract method**, it is a Functional Interface!
3. **🏷️ Marker Interface (Tag Interface):** An **empty interface** with **zero methods** (e.g., `Serializable`, `Cloneable`).
   * **Meaning & Funny Classroom Analogy:**
     * Why is it called a "Marker"? Not for writing (*"what will you do with a pen/pencil then?"*), but for **highlighting/marking** special pages!
     * 😄 *"When reading a book, you fool your parents by highlighting lines yellow-yellow so Papa feels happy thinking 'baccha padh raha hai'! Those highlighted pages are special."*
   * **Purpose:** Tells the **JVM** to perform a **special activity** (like Serialization or Cloning) on objects of classes implementing it.
   * *"First time in life you are seeing something that has NOTHING inside it, yet holds so much value that it controls critical parts of Java!"*

### 💻 Verifiable Java Proof: Implicit `public abstract` & Types (`IInvoice.java` & `ITestInterface.java`)

```java
package com.kodewala.inf2;

// Functional Interface (SAM — Single Abstract Method)
public interface IInvoice
{
    void doInvoice(); // Implicitly: public abstract void doInvoice();
    // Adding 'void canInvoice();' turns it into a Normal Interface!
    // Removing all methods turns it into a Marker Interface!
}

class InvoiceImp implements IInvoice
{
    // ❌ If you write 'void doInvoice() {}' (default visibility):
    // Compile Error: "Cannot reduce the visibility of the inherited method from IInvoice"
    // That PROVES line 5 is implicitly 'public'!

    @Override
    public void doInvoice() {
    }
}
```

```java
package com.kodewala.inf2;

public interface ITestInterface // empty interface --> marker interface / Tag Interface
{
}
```
* 😄 **Classroom Quiz Moment:** The instructor asked **Ranjit** and students who scored **above 90%** in yesterday's test to spot why `void doInvoice() {}` inside `InvoiceImp` gave a compile error! When one student couldn't answer, he joked: *"You got hired just now!"* Then he explained that omitting `public` inside `InvoiceImp` makes it package-private (`default`), which **reduces visibility** from the interface's implicit `public`—proving interface methods are always `public`!

---

## 🙋 5. Student Doubts & Live Debugging Session (IntelliJ Screen Share)

### ❓ Doubt #3: Can a Marker Interface Have Methods?
* **Student:** *"Can we add methods to a marker interface?"*
* **Instructor:** If you add a method, implementing classes will unnecessarily be forced to override it—and it ceases to be a marker interface! Since a marker interface only tags a class for JVM special handling, there is no point keeping methods in it.

### ❓ Doubt #4: In Real-Time Projects, Which Interface Type Is Used Most?
* **Student:** *"In real time, is Normal Interface or Functional Interface more useful?"*
* **Instructor:** **All three** are widely used depending on the requirement!

### ❓ Doubt #5 (Chat): Does a `default` Method Need to Be Implemented? & Marker Interface Praise
* **Chat Question:** *"After Java 8, do `default` methods need to be implemented?"* → **No**, they are **optional**.
* **Chat Answer (Marker Interface):** A student accurately defined Marker Interface as an empty interface giving an object special ability recognized by the JVM. The instructor smiled and praised him: *"Iss bande ko sab aata hai!"* ("This guy knows everything!")

### 🖥️ Doubt #6 (Live IntelliJ Screen Share — MD Swaley): Calling Interface `static` Method on Object Reference!
A student shared his IntelliJ screen (`TrickyQuestions.User`) asking why `user.displayDetails();` failed to compile:

```java
package TrickyQuestions;

interface User {
    static void displayDetails() {
        System.out.println("User Details.");
    }
}

class Admin implements User {
    static void displayDetails() {
        System.out.println("Admin Details.");
    }
}

class Main3 {
    public static void main(String[] args) {
        User user = new Admin();
        // ❌ Compile-Time Error: "Static method may only be called on its containing interface"
        // user.displayDetails();

        // ✅ Correct Way: Call using the Interface Name!
        User.displayDetails(); // Output: User Details.
    }
}
```
* **Instructor's Key Explanation:**
  1. **Interface `static` methods are NEVER inherited** and **cannot be overridden**.
  2. Unlike class `static` methods (where calling via an object reference gives only a compiler *warning*), calling an **interface `static` method** via a reference (`user.displayDetails()`) is a **strict Compile-Time Error** (`Static method may only be called on its containing interface`) because an interface has no object of its own!
  3. **Live Fix for Runtime Polymorphism:** They replaced `static` with `default` in `User` and `public void displayDetails()` in `Admin` (fixing the weaker access privilege error when `public` was omitted) — now `user.displayDetails()` compiles and prints **`Admin Details.`** via runtime polymorphism!

---

## 🛠️ 6. Technical Corrections & Additional Explanations

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **Student Asked: "Did Any New Interface Feature Come After Java 9 (Java 11, 17, 26)?"**
   * *In lecture:* Instructor answered *"No, no changes."*
   * *Correction:* **Java 17 (JEP 409)** introduced **`sealed` interfaces**! Using `sealed` and `permits`, an interface can strictly restrict **which classes or sub-interfaces are allowed to implement/extend it**:
     ```java
     public sealed interface IBooking permits BusBooking, TrainBooking, FlightBooking {
         // Only these 3 classes can implement IBooking!
     }
     ```
2. **Why `static` Methods in Interfaces Are NOT Inherited (Memory / Dispatch Model):**
   * In Java, a class can implement **multiple interfaces** (`class A implements I1, I2`). If both `I1` and `I2` had `static void log()`, inheriting `static` methods would create ambiguity. Therefore, Java binds interface `static` methods strictly to their declaring interface (`I1.log()`, `I2.log()`).

### 🧠 Memory & Internal Working Diagram (Interface Method Binding)
```mermaid
flowchart LR
    subgraph Metaspace["🏛️ Metaspace (Interface & Class Metadata)"]
        IBMeta["📜 IBooking Interface<br/>• static printTicket() -> Bound ONLY to IBooking<br/>• private static connecttoDB() -> Internal only<br/>• default autoUpgrade() -> Inherited by children"]
        TBMeta["🚆 TrainBooking Class<br/>• book() -> Overridden<br/>• autoUpgrade() -> Overridden"]
    end

    subgraph Calls["📞 Method Calls"]
        C1["IBooking.printTicket()"] -->|"✅ Direct Static Call"| IBMeta
        C2["user.displayDetails()<br/>(on static interface method)"] -.->|"❌ Compile Error!"| IBMeta
        C3["booking.autoUpgrade()"] -->|"✅ Dynamic Dispatch"| TBMeta
    end

    style Metaspace fill:#dae8fc,stroke:#6c8ebf,color:#000
    style Calls fill:#e1d5e7,stroke:#9673a6,color:#000
    style TBMeta fill:#d5e8d4,stroke:#82b366,color:#000
```

---

## 📊 7. Comparison Tables

### ⚖️ Interface Method Types Across Java 7, 8 & 9
| Method Type | Introduced In | Implicit / Allowed Modifiers | Has Body? | Inherited / Overridable? | Primary Purpose |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`abstract`** | Java 1.0–7 | `public abstract` | ❌ No | Yes (Mandatory to implement) | Define strict 100% contract (**WHAT**) |
| **`default`** | Java 8 | `public default` | ✅ Yes | Yes (Optional to override) | Backward compatibility / optional features |
| **`static`** | Java 8 | `public static` | ✅ Yes | **No** ❌ (Call via `Interface.method()`) | Common utility methods for implementing classes |
| **`private`** | Java 9 | `private` | ✅ Yes | **No** ❌ (Internal only) | Share common code between `default` methods |
| **`private static`** | Java 9 | `private static` | ✅ Yes | **No** ❌ (Internal only) | Share common code between `static` & `default` methods |

### ⚖️ Three Types of Interfaces in Java
| Type | Abstract Method Count | Can Have `default` / `static` / `private`? | Real-World JDK Examples |
| :--- | :--- | :--- | :--- |
| **Normal Interface** | **2 or more** | Yes ✅ | `List`, `Map`, `Connection` |
| **Functional Interface (SAM)** | **Exactly 1** | Yes ✅ (Still functional!) | `Runnable`, `Callable`, `Comparator`, `Predicate` |
| **Marker (Tag) Interface** | **0 (Empty)** | No (by definition empty) | `Serializable`, `Cloneable`, `RandomAccess` |

---

## 🌍 8. Real-World Java Backend Project Examples

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **Java 8 `static` Utility Methods in JDK:**
   * `Comparator.comparing(...)`, `Comparator.naturalOrder()`, `List.of(...)`, and `Map.of(...)` are all **`static` methods inside interfaces**—replacing older separate utility classes like `Collections`.
2. **Java 9 `private` Helper Methods in Spring / Microservices:**
   * A shared `AuditLoggable` interface with `default void logCreate()` and `default void logUpdate()` both calling a `private String formatTimestamp()` helper so timestamp formatting isn't duplicated.
3. **Functional Interfaces in Spring & Streams:**
   * Every Lambda expression (`list.stream().filter(x -> x > 10)`) works because `Predicate<T>`, `Function<T,R>`, and `Consumer<T>` are **Functional Interfaces (SAM)**.
4. **Marker Interfaces in Distributed Systems:**
   * Entities cached in **Redis** or sent over RMI/network implement `java.io.Serializable` (a Marker Interface) to signal the JVM that the object can be converted into a byte stream.

---

## 🎤 9. Java Backend Interview Questions & Professional Answers

**Q1. Explain the complete evolution of Interfaces from Java 7 to Java 8 to Java 9 (and Java 17).**
> **Professional Answer:**
> * **Java 7 & earlier:** Interfaces were 100% abstract contracts (`public abstract` methods and `public static final` constants). Adding a new method broke all implementing classes.
> * **Java 8:** Added **`default` methods** (for backward compatibility and optional features) and **`public static` methods** (for common utility logic without separate utility classes).
> * **Java 9:** Added **`private` and `private static` methods** to eliminate code duplication between multiple `default` or `static` methods inside an interface without exposing internal helpers.
> * **Java 17:** Added **`sealed` interfaces** (`sealed ... permits`) to restrict which classes can implement an interface.

**Q2. Can you override a `static` method of an interface or call it using an implementing class object reference?**
> **Professional Answer:** **No** to both. Interface `static` methods are **not inherited** by implementing classes, so they cannot be overridden. Calling an interface `static` method via an object reference (e.g., `user.displayDetails()`) results in a **compile-time error** (`Static method may only be called on its containing interface`). It must always be invoked using `InterfaceName.methodName()`.

**Q3. Why did Java 9 introduce `private` methods in interfaces if `static` methods already existed in Java 8?**
> **Professional Answer:** In Java 8, `static` methods in an interface are implicitly **`public`**, meaning they are exposed to the entire codebase as part of the public API. Java 9's `private` (and `private static`) methods allow sharing common helper code *internally* across `default` and `static` methods while keeping internal implementation details hidden.

**Q4. Can a Functional Interface contain `default` and `static` methods?**
> **Professional Answer:** **Yes!** A Functional Interface (SAM — Single Abstract Method) only restricts the number of **abstract** methods to **exactly one**. It can contain any number of `default`, `static`, and `private` methods (plus `Object` class method declarations like `equals()`).

**Q5. What is a Marker Interface, and why does it have no methods?**
> **Professional Answer:** A Marker (or Tag) Interface is an empty interface with zero methods (e.g., `Serializable`, `Cloneable`). It acts as metadata to signal the JVM or compiler that instances of the implementing class are eligible for a special runtime behavior, without forcing the class to implement dummy methods. *(Note: Modern Java often uses **Annotations** like `@Entity` for similar metadata tagging.)*

---

## 🏋️ 10. Practice Problems (Without Solutions)

1. **Java 8 → Java 9 Upgrade Lab:** Create an `IBankService` interface on **Java 8** with two `default` methods (`transferFund()` and `bookFD()`) that both need a `validateSession()` helper. Try writing `private void validateSession()` on Java 8, observe the compiler error, then upgrade the project to **Java 9+** and share `validateSession()` cleanly.
2. **Static vs. Non-Static `private` Helper:** Add a `public static double calculateInterest(double p, double r, double t)` utility method to `IBankService`. Try calling a non-static `private` helper inside it to observe the error, then fix it by making the helper `private static`.
3. **Interface `static` Method call Trap:** Create `interface User` with `static void info()` and `class Admin implements User` with `static void info()`. Test calling `User.info()`, `Admin.info()`, and `User u = new Admin(); u.info();` — document which compile and what each prints.
4. **3 Interface Types Demo:** Create one **Normal Interface** (`IOrderOps` with 2 abstract methods), one **Functional Interface** (`IPaymentRule` with 1 abstract method + 2 `default` methods + 1 `static` method), and one **Marker Interface** (`IAuditable`). Implement `IPaymentRule` and verify what happens if you accidentally omit `public` on the overridden method.

---

## ⚡ 11. Quick Revision Cheat Sheet

* 📜 **Java 7:** `public abstract` methods + `public static final` constants (**100% strict contract**).
* ⚡ **Java 8 `default`:** Optional method with body → solves **Backward Compatibility**.
* 🛠️ **Java 8 `static`:** Common utility method → eliminates duplicate helpers across implementing classes. **NEVER inherited; MUST call via `InterfaceName.method()`** (calling via object reference = **Compile Error**!).
* 🔒 **Java 9 `private` / `private static`:** Internal helper methods → eliminates **code duplication inside the interface** between `default` and `static` methods.
* 🛡️ **Java 17 (Bonus):** `sealed` interfaces (`permits`) restrict implementing classes.
* 📘 **Normal Interface:** 2+ abstract methods.
* 🎯 **Functional Interface (SAM):** **Exactly 1 abstract method** (unlimited `default`/`static`/`private` allowed).
* 🏷️ **Marker (Tag) Interface:** **0 methods (empty)** — flags class for special JVM behavior (`Serializable`, `Cloneable`).
* ⚠️ **Visibility Rule Proof:** Implementing `void doInvoice()` without `public` fails with *"Cannot reduce visibility"* — proving interface abstract methods are implicitly **`public`**.

---

[← Previous](37-Interfaces-2-Default-Methods-Day-38.md) · [Class index](README.md) · [Next →](39-Interface-Types-and-Lambda-Introduction-Day-40.md)
