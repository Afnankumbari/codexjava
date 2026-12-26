<a id="lesson-39"></a>

## 39 - Interface Types and Lambda Introduction - Day 40

[← Previous](38-Interfaces-from-Java-7-to-Java-9-Day-39.md) · [Class index](README.md) · [Next →](40-Serialization-and-Deserialization-Day-41.md)

**📖 What are functional interfaces and lambdas?**

A **functional interface** has one abstract method to implement. A **lambda** is a short way to provide its behavior.

A **marker interface** such as `Serializable` marks a type for a purpose without requiring methods.

**💡 Example** — In `Runnable task = () -> System.out.println("Hi");`, the lambda supplies the body of `run()`. Calling `task.run()` prints Hi.

# ☕ Java Backend Developer Class Notes — Day 40: Interface Types, Functional Interfaces, Lambda Introduction & Marker Interfaces (`Cloneable`, `Serializable`, `instanceof`)

> **📺 Lecture Source:** Interface Types and Lambda Introduction day 40
> **🎯 Phase 1 — Complete Chat Notes** *(Chronological coverage, zero timestamps, no invented lecture details.)*

---

## 🧭 1. Opening Discussion & Overview of the 4 Types of Interfaces

* 👋 **Session Start & Casual Moment:** The instructor greeted the class (*"Morning, we'll get started"*) and asked someone in the room to **reduce their system volume** so there wouldn't be audio echo.
* 📋 **The 4 Types of Interfaces in Java:**
  1. **📘 Normal Interface** — Covered over the last 2–3 sessions (2 or more abstract methods).
  2. **⚡ Functional Interface (SAM)** — Deep dive today!
  3. **🏷️ Marker Interface (Tag Interface)** — Deep dive today!
  4. **🪆 Nested Interface** — Mentioned as the 4th type *(instructor noted: "We are not going to use nested interfaces regularly, but the first three are used heavily")*.

---

## ⚡ 2. Functional Interface (SAM — Single Abstract Method)

### 📖 Professional Interview Definition
> A **functional interface** has one abstract method to implement. This is called a **single abstract method (SAM)**. Default and static methods do not count toward that total.

### 🍾 Instructor's Real-World Analogy: The Water Bottle in an Empty Training Hall
Why does a Functional Interface allow **only ONE** abstract method?
* **Scenario 1 (Only 1 item):** Imagine our entire training hall is completely empty except for **one water bottle** sitting on a table. If I say, *"Bring me **that**"*, you immediately know I mean the water bottle—I **don't need to say its name**!
* **Scenario 2 (100 items):** If the hall has 100 items (chairs, laptops, bags, bottles) and I say *"Bring me **that**"*, you get **confused** because there are multiple things!
* **Direct Java Connection:** A **Lambda Expression** implements a method **without writing the method's name**. Java can only know *which* method you are implementing without its name if there is **exactly ONE abstract method** in the interface!

### 🏷️ `@FunctionalInterface` Annotation (Java 8)
* **Was the concept of a single-abstract-method interface possible before Java 8?**
  * **Yes!** Even before Java 8, developers could write an interface with 1 abstract method (e.g., `Runnable`).
  * What Java 8 officially introduced is the **`@FunctionalInterface` annotation** and **Lambda Expressions**.
* **Is `@FunctionalInterface` mandatory?**
  * **No, it is optional!** An interface with exactly 1 abstract method is *automatically* a Functional Interface even without the annotation.
  * **Why is it strongly advisable?** It acts as a **compile-time safety guard**:
    * If you accidentally have **0 abstract methods** (making it a Marker Interface), `@FunctionalInterface` throws a compile error: `Invalid '@FunctionalInterface' annotation; IAccount is not a functional interface`.
    * If another developer comes along 2 years later, doesn't realize it's used for Lambdas, and adds a 2nd abstract method (`void closeAccount();`), without `@FunctionalInterface` it silently turns into a **Normal Interface** and **breaks all Lambda expressions** using it! With `@FunctionalInterface`, the compiler immediately stops them!

### 💻 Verifiable Java Example #1: `@FunctionalInterface` Rules & Extra Methods
```java
@FunctionalInterface
public interface IAccount {

    // Exactly ONE abstract method (implicitly public abstract)
    void openAccount();

    // ✅ Allowed! Any number of default, static, or private methods can exist.
    default void checkStatus() {
        System.out.println("Checking account status...");
    }

    static void bankGuidelines() {
        System.out.println("Standard banking guidelines.");
    }

    // ❌ Adding a 2nd abstract method causes Compile-Time Error:
    // void closeAccount(); // -> "IAccount is not a functional interface"
}
```

### 🎯 Classic Interview Trap: Functional Interface Extending Another Interface!
The instructor highlighted this as a **guaranteed interview question**:

```java
public interface IAccount {
    void openAccount(); // 1 abstract method
}

@FunctionalInterface // ❌ COMPILE-TIME ERROR!
public interface IAccountManager extends IAccount {
    void accountDetails(); // 1 own abstract method + 1 inherited = 2 abstract methods!
}
```
* **Why does `IAccountManager` fail `@FunctionalInterface`?**
  * Technically, `IAccountManager` has **TWO abstract methods**: its own `accountDetails()` **plus** `openAccount()` inherited from `IAccount`!
  * Since it no longer has a **Single Abstract Method**, it is **not** a Functional Interface.
* ⏱️ **In-Class Practice:** Students were given **2–3 minutes** to test `@FunctionalInterface` and the inheritance trap locally.

---

## 🚀 3. Introduction to Lambda Expressions (Functional Programming in Java 8)

### 📖 Professional Interview Definition
> A **lambda expression** is a short way to supply the behavior of a functional interface. Write the inputs before `->` and the work after it.

### 🧠 Instructor's Explanation: Focusing ONLY on the **HOW** Part
* **Market Pressure Behind Java 8:** Other languages already supported **Functional Programming**, and the industry complained that Java didn't. So Java 8 introduced Lambda Expressions backed by Functional Interfaces.
* **WHAT vs. HOW:**
  * In `int add(int a, int b) { return a + b; }`:
    * `add(...)` = **WHAT** part (method name).
    * `{ return a + b; }` = **HOW** part (business logic).
  * **Functional Programming Mindset:** *"You are least bothered about the **WHAT** (method name); you focus purely on the **HOW** (logic)!"*
* 😄 **Casual Joke:** When a student said *"Sir, I'm not able to understand what Lambda Expression is,"* the instructor laughed: *"Even I don't understand—we just started! Let me write the code, then you'll understand!"*
* 📌 **Note on Depth:** Today covers the **fundamentals of Lambda** to justify Functional Interfaces. In-depth daily hands-on with Lambdas will happen during the **Stream API** sessions.

---

### 💻 Verifiable Java Example #2: Traditional Way vs. Lambda Expression (No Parameters)

#### ❌ Traditional Pre-Java 8 Approach (Lengthy Boilerplate)
1. Create a separate class `AccountImpl implements IAccount`.
2. Override `public void openAccount() { ... }`.
3. Create `new AccountImpl()` and call `openAccount()`.

#### ✅ Java 8 Lambda Approach (Inline, No Method Name!)
```java
@FunctionalInterface
public interface IAccount {
    void openAccount();
}

public class Driver {
    public static void main(String[] args) {

        // Implementing openAccount() WITHOUT writing its name!
        IAccount account = () -> {
            System.out.println("Opening the account...");
        }; // <-- Semicolon ends the assignment statement!

        // Calling the implemented method
        account.openAccount();
    }
}
```
### 🖥️ Expected Console Output
```text
Opening the account...
```
* **Line-by-Line Explanation:**
  * `IAccount account = ...;` → The **target type** MUST be a **Functional Interface** (if you add a 2nd abstract method to `IAccount`, the compiler throws: `The target type of this expression must be a functional interface`).
  * `()` → Parameter list (empty because `openAccount()` takes 0 arguments).
  * `->` → **Arrow token / Lambda symbol** separating parameters from the logic body.
  * `{ System.out.println("Opening the account..."); };` → The **HOW** (logic body), ending with `;` to end the Java statement.
  * `account.openAccount();` → Runs the lambda body!

---

### 💻 Verifiable Java Example #3: Lambda Expression with Parameters & Return Value
The instructor upgraded `openAccount` to accept **3 parameters** (`name`, `address`, `initialBalance`) and return a `String`:

```java
@FunctionalInterface
public interface IAccount {
    String openAccount(String name, String address, int initialBalance);
}

public class Driver {
    public static void main(String[] args) {

        // Parameter names can be anything (a, b, c or name, address, amount)
        // Data types are optional (inferred by compiler), but order & types must match!
        IAccount account = (name, address, amount) -> {
            System.out.println("Opening account for: " + name);
            return "Account opened for " + name + " at " + address + " with balance " + amount;
        };

        String result = account.openAccount("Afnan", "BTM Bangalore", 1000);
        System.out.println(result);
    }
}
```

### 🖥️ Expected Console Output
```text
Opening account for: Afnan
Account opened for Afnan at BTM Bangalore with balance 1000
```

### 🔍 Dry Run & Execution Flow of Lambda
1. `IAccount account = (name, address, amount) -> { ... };` → Defines the implementation of `IAccount.openAccount` inline without creating a separate `.java` class file. *(The body does NOT execute yet!)*
2. `account.openAccount("Afnan", "BTM Bangalore", 1000);` → Passes `"Afnan"` → `name`, `"BTM Bangalore"` → `address`, `1000` → `amount`.
3. Runs the body: prints `"Opening account for: Afnan"` and returns the confirmation `String`.
4. `System.out.println(result);` → Prints the returned `String`.

### 🔄 Lambda Execution Flow Diagram
```mermaid
flowchart LR
    FI["⚡ @FunctionalInterface<br/>IAccount<br/>(1 Abstract Method: openAccount)"]
    Lam["🚀 Lambda Expression<br/>(name, address, amount) -> { ... }<br/>(No method name, focus on HOW)"]
    Call["📞 account.openAccount('Afnan', 'BTM Bangalore', 1000)"]
    Out["🖥️ Prints & Returns String Result"]

    FI -->|"Target Type Check<br/>(Must have exactly 1 abstract method)"| Lam
    Lam -->|"Assigns implementation<br/>to reference 'account'"| Call
    Call -->|"Executes Lambda Body"| Out

    style FI fill:#dae8fc,stroke:#6c8ebf,color:#000
    style Lam fill:#fff2cc,stroke:#d6b656,color:#000
    style Call fill:#e1d5e7,stroke:#9673a6,color:#000
    style Out fill:#d5e8d4,stroke:#82b366,color:#000
```

### 🙋 Student Doubts on Functional Interfaces & Lambdas
* **Doubt #1:** *"In a normal interface we can add many abstract methods, but in a functional interface only one?"*
  * **Answer:** You *can* add a second abstract method, but the moment you do, it stops being a Functional Interface and becomes a **Normal Interface**.
* **Doubt #2:** *"Can a Functional Interface have methods with a body?"*
  * **Answer:** **Yes!** Other methods (`default`, `static`, `private`) can have bodies, as long as there is **exactly one abstract method**.
* **Doubt #3:** *"So Lambda Expressions work ONLY with Functional Interfaces, not Normal Interfaces?"*
  * **Answer:** **100% Yes!** *(Student asked the instructor to explicitly note this down for interviews because interviewers love asking: "Why did Java introduce Functional Interfaces?" → Answer: "To enable Lambda Expressions!")*
* **Doubt #4:** *"If we don't write the method name in a Lambda, why did you write a `return` statement?"*
  * **Answer:** Because you are still **implementing** the abstract method `String openAccount(...)` (just anonymously without its name). Since `openAccount` declares a `String` return type, the lambda body must return a `String`.

---

## 🏷️ 4. Marker Interface (Tag Interface): `Cloneable`, `Serializable` & `instanceof`

### 📖 Professional Interview Definition
> A **marker interface** is an empty interface that marks a class for special treatment. For example, `Serializable` tells Java that the class supports serialization.

### 🪪 Instructor's Real-World Analogy: PAN Card / Aadhaar Card Photocopy (Xerox)
* Can anyone take a photocopy (Xerox) of your **PAN card** or your **neighbor's Aadhaar card** without your permission? **NO!**
* Similarly, in Java, certain operations are **critical/sensitive** and must **never** happen blindly without the class owner's explicit permission:
  1. **🧬 Cloning (`Cloneable`):** Creating an exact copy (Xerox) of an existing object in memory.
  2. **💾 Serialization (`Serializable`):** Writing an object's **state (attribute values)** to a **file system, network, memory, or database** so a receiver can deserialize and read it later.

### 💻 Verifiable Java Example #4: `Cloneable` & `CloneNotSupportedException`

```java
class Account implements Cloneable { // <-- Marker Interface (Permission Granted!)
    String name;
    String accountNumber;

    public Account(String name, String accountNumber) {
        this.name = name;
        this.accountNumber = accountNumber;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); // Calls Object.clone() (native JVM cloning)
    }
}

public class Driver {
    public static void main(String[] args) throws CloneNotSupportedException {

        Account acc1 = new Account("Afnan", "ACC12345");

        // Attempting to Xerox (clone) the Account object
        Account acc2 = (Account) acc1.clone(); // Downcasting Object -> Account

        System.out.println("Cloned Account Name: " + acc2.name);
        System.out.println("Cloned Account Number: " + acc2.accountNumber);

        // Checking Marker Interface permission using instanceof
        System.out.println("Is acc1 Cloneable? " + (acc1 instanceof Cloneable));
    }
}
```

### 🖥️ Verified Console Outputs (Before vs. After `implements Cloneable`)

#### ❌ Scenario A: WITHOUT `implements Cloneable` (No Permission!)
```text
Exception in thread "main" java.lang.CloneNotSupportedException: Account
    at java.base/java.lang.Object.clone(Native Method)
    ...
```
*(And `acc1 instanceof Cloneable` evaluates to **`false`**.)*

#### ✅ Scenario B: WITH `implements Cloneable` (Permission Granted!)
```text
Cloned Account Name: Afnan
Cloned Account Number: ACC12345
Is acc1 Cloneable? true
```

### 🔍 How Does the JVM Know a Class Implemented an Empty Marker Interface? (`instanceof`)
This is a **favorite senior-level interview question**!
* Since a Marker Interface has **zero methods**, how does the JVM (or `ObjectOutputStream.writeObject()` in Serialization) know whether permission was granted?
* **Answer:** Internally, it uses the **`instanceof` operator**!
  ```java
  if (obj instanceof Serializable) {
      // ✅ Permission granted -> Perform serialization
  } else {
      // ❌ Throw NotSerializableException!
  }
  ```
* Whenever `Account implements Cloneable`, `acc1 instanceof Cloneable` returns **`true`**. If `implements Cloneable` is removed, `acc1 instanceof Cloneable` returns **`false`**, and the operation is blocked with an exception!

### 🧠 Memory & Internal Working Diagram: Marker Interface Permission Flow
```mermaid
flowchart TD
    Call["📞 Driver calls acc1.clone()<br/>or writeObject(acc1)"]
    Check{"🔍 Internal JVM / Library Check:<br/>acc1 instanceof Cloneable / Serializable ?"}
    Yes["✅ Returns TRUE<br/>(Class Owner Granted Permission)<br/>Copies object on Heap / Serializes state"]
    No["❌ Returns FALSE<br/>(No Permission!)<br/>Throws CloneNotSupportedException /<br/>NotSerializableException"]

    Call --> Check
    Check -->|"implements Cloneable"| Yes
    Check -->|"Does NOT implement"| No

    style Call fill:#dae8fc,stroke:#6c8ebf,color:#000
    style Check fill:#fff2cc,stroke:#d6b656,color:#000
    style Yes fill:#d5e8d4,stroke:#82b366,color:#000
    style No fill:#f8cecc,stroke:#b85450,color:#000
```

### 🙋 Student Doubts on Marker Interfaces & Cloning
* **Doubt #5:** *"Sir, in `public Object clone() throws CloneNotSupportedException`, is `throws CloneNotSupportedException` mandatory?"*
  * **Answer:** **Yes!** Because `CloneNotSupportedException` is a checked exception—in Java you must either **handle it** (`try-catch`) or **pass/throw it** (`throws`). Since **Exception Handling** hasn't been covered yet (it's the upcoming topic!), we simply declare `throws` so the caller handles it.
* **Doubt #6:** *"Does `instanceof` work for `Serializable` the exact same way as `Cloneable`?"*
  * **Answer:** **Yes!** Inside Java's serialization code (`writeObject`), it checks `if (obj instanceof Serializable)`—if `true`, it serializes the object's state. Otherwise, it rejects it. *(Full Serialization deep dive is scheduled for tomorrow!)*

---

## 🛠️ 5. Technical Corrections & Additional Explanations

> 💡 **[Additional Explanation — Beyond Lecture]:** Four subtle, interview-winning technical details to pair with Day 40:

1. **Functional Interface Inheritance Edge Case (Refining the Interview Trap):**
   * *In lecture:* If `IAccountManager extends IAccount` and adds a *different* abstract method (`accountDetails()`), it has 2 abstract methods → **NOT** a Functional Interface.
   * *Bonus Edge Cases Interviewers Ask:*
     * **Case A:** If `IAccountManager extends IAccount` and adds **zero** new abstract methods (only `default`/`static` methods) → **STILL a Functional Interface** (1 inherited abstract method)!
     * **Case B:** If `IAccountManager extends IAccount` and re-declares the **exact same** abstract method (`void openAccount();`) → **STILL a Functional Interface** (still 1 unique abstract method)!
     * **Case C:** Declaring `java.lang.Object` public methods (`boolean equals(Object o);`, `String toString();`) inside a `@FunctionalInterface` does **NOT** count toward the abstract method limit (e.g., `java.util.Comparator` declares both `compare()` and `equals()` and is still `@FunctionalInterface`!).
2. **How Lambdas Work Internally in JVM (`invokedynamic`):**
   * Unlike old Anonymous Inner Classes (which generate a separate `Driver$1.class` file on disk for every usage), Java 8 Lambdas use the **`invokedynamic`** bytecode instruction (introduced in Java 7) + `LambdaMetafactory` to generate the implementation dynamically at runtime—making them faster and lighter on memory!
3. **Shallow Copy Warning with `Object.clone()`:**
   * `super.clone()` performs a **Shallow Copy** (copies primitive values and object *references*, not nested mutable objects). For nested mutable fields (like a `List` or `Address` object inside `Account`), you must manually implement a **Deep Copy** (or prefer a **Copy Constructor** in production code).
4. **Modern Alternative to Marker Interfaces (Annotations):**
   * Since Java 5, **Annotations** (e.g., `@Entity`, `@Service`, `@Transactional`) largely replaced creating *new* custom marker interfaces, because annotations can also carry configuration parameters (e.g., `@Transactional(readOnly = true)`). However, `Cloneable` and `Serializable` exist from Java 1.0/1.1 (before annotations existed) and remain heavily tested in interviews.

---

## 📊 6. Comparison Tables

### ⚖️ Complete Comparison: The 4 Types of Interfaces
| Interface Type | Abstract Methods | Key Feature / Purpose | Example |
| :--- | :--- | :--- | :--- |
| **Normal Interface** | **2 or more** | Standard multi-method contract | `IBooking`, `List`, `Map` |
| **Functional Interface (SAM)** | **Exactly 1** | Enables **Lambda Expressions** (`@FunctionalInterface`) | `IAccount`, `Runnable`, `Comparator` |
| **Marker (Tag) Interface** | **0 (Empty)** | Grants JVM/runtime permission via `instanceof` | `Cloneable`, `Serializable` |
| **Nested Interface** | Any | Interface declared inside another class or interface | `Map.Entry` |

### ⚖️ Traditional Implementing Class vs. Lambda Expression
| Aspect | Traditional Class (`implements`) | Java 8 Lambda Expression (`->`) |
| :--- | :--- | :--- |
| **Boilerplate Code** | High (separate class + method signature + `new`) | Minimal (inline logic only) |
| **Works With** | Any interface (Normal or Functional) | **Functional Interfaces (SAM) ONLY** |
| **Focus** | **WHAT** (name, class) + **HOW** (logic) | **HOW** (logic) only |
| **Compiled Output** | Generates a separate `.class` file | Uses `invokedynamic` (no extra `.class` file) |

### ⚖️ `Cloneable` vs. `Serializable` (Built-In Marker Interfaces)
| Marker Interface | Package | Permission Granted | Exception if Missing |
| :--- | :--- | :--- | :--- |
| **`Cloneable`** | `java.lang` | Allows `Object.clone()` to copy an object | `CloneNotSupportedException` |
| **`Serializable`** | `java.io` | Allows writing object state to file/network/cache | `NotSerializableException` |

---

## 🌍 7. Real-World Java Backend Project Examples

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **Spring Boot & Java Streams (Functional Interfaces + Lambdas):**
   * `orders.stream().filter(o -> o.getAmount() > 500).map(o -> o.getId()).toList();` — `filter()` takes `Predicate<T>` and `map()` takes `Function<T, R>`, both built-in `@FunctionalInterface`s!
2. **Multithreading with `Runnable` (Functional Interface):**
   * `new Thread(() -> System.out.println("Async email sent")).start();` — replaces 6 lines of boilerplate with 1 clean Lambda.
3. **Redis Caching / Distributed Sessions (`Serializable`):**
   * In Spring Boot with Spring Data Redis, session/cache DTOs implement `Serializable` so objects can be converted to byte streams and stored across microservice instances.
4. **Custom Marker Interface in Enterprise Code:**
   * A custom empty `public interface IAuditable {}` checked by a Spring AOP aspect (`if (entity instanceof IAuditable)`) to automatically log audit trails only for tagged entities.

---

## 🎤 8. Java Backend Interview Questions & Professional Answers

**Q1. What is a Functional Interface, and why was it introduced in Java 8?**
> **Professional Answer:** A Functional Interface (SAM — Single Abstract Method) is an interface with **exactly one abstract method** (though it may contain any number of `default`, `static`, or `private` methods). It was introduced in Java 8 as the **target type for Lambda Expressions** and Method References, enabling functional-style programming in Java without ambiguity about which method is being implemented.

**Q2. Is the `@FunctionalInterface` annotation mandatory to use a Lambda Expression?**
> **Professional Answer:** No, it is optional—any interface with exactly one abstract method automatically qualifies as a functional interface. However, `@FunctionalInterface` is strongly recommended as a compile-time safeguard so that if another developer later adds a second abstract method, compilation fails immediately instead of silently breaking existing lambdas.

**Q3. What happens if a `@FunctionalInterface` extends another interface that already has an abstract method?**
> **Professional Answer:** If the child interface adds a *new* distinct abstract method, it now has **2 abstract methods**, causing a **compile-time error** on `@FunctionalInterface`. It remains a valid functional interface *only* if it adds zero new abstract methods or re-declares the exact same abstract method signature from the parent.

**Q4. Can we use a Lambda Expression with a Normal Interface (having 2 abstract methods)?**
> **Professional Answer:** **No.** A Lambda Expression omits the method name, so if an interface has two or more abstract methods, the compiler cannot determine which method the lambda body is implementing, resulting in: `The target type of this expression must be a functional interface`.

**Q5. What is a Marker Interface, and how does the JVM recognize it if it has no methods?**
> **Professional Answer:** A Marker (Tag) Interface is an empty interface with zero methods (e.g., `Cloneable`, `Serializable`) that acts as a permission flag or metadata tag. At runtime, the JVM or library checks whether the object's class implements the marker interface using the **`instanceof` operator** (or native equivalent). If `true`, the special operation is permitted, otherwise an exception (`CloneNotSupportedException` / `NotSerializableException`) is thrown.

---

## 🏋️ 9. Practice Problems (Without Solutions)

1. **`@FunctionalInterface` Inheritance Lab:** Create `interface IBaseOp { void execute(); }` and `interface IChildOp extends IBaseOp`. Test all 3 cases with `@FunctionalInterface` on `IChildOp`: (a) adding a new abstract method `void log();`, (b) adding only a `default void log() {}`, and (c) re-declaring `void execute();`. Record which compile and why.
2. **Lambda Expressions for Calculator:** Create a `@FunctionalInterface` `ICalculator` with `double calculate(double a, double b);`. In `main()`, write **4 different Lambda Expressions** (Addition, Subtraction, Multiplication, Division) using the *same* `ICalculator` interface without creating any implementing classes!
3. **`Cloneable` & `instanceof` Experiment:** Create a `Customer` class with `int id` and `String name`, overriding `clone()`. Run `main()` **without** `implements Cloneable` to observe `CloneNotSupportedException` and `instanceof` returning `false`. Then add `implements Cloneable`, re-run, and verify that `c1 != c2` (different Heap addresses) while `c1.name.equals(c2.name)` is `true`.
4. **Custom Marker Interface:** Create your own empty marker interface `IPremiumEligible`. Create a `User` class and a `DiscountService.applyVipDiscount(Object obj)` method that uses `if (obj instanceof IPremiumEligible)` to grant a 50% discount only to classes that implement `IPremiumEligible`.

---

## ⚡ 10. Quick Revision Cheat Sheet

* 📋 **4 Interface Types:** **Normal** (2+ abstract) | **Functional / SAM** (1 abstract) | **Marker / Tag** (0 methods, empty) | **Nested** (rarely used).
* ⚡ **Functional Interface (SAM):** **Exactly 1 abstract method** (can have unlimited `default`/`static`/`private` methods). Purpose = **enable Lambda Expressions**.
* 🏷️ **`@FunctionalInterface`:** Optional, but **best practice**—prevents teammates from accidentally adding a 2nd abstract method and breaking lambdas.
* ⚠️ **Inheritance Trap:** `ChildFI extends ParentFI` with a *new* abstract method = **2 abstract methods** → **NOT a Functional Interface**!
* 🚀 **Lambda Expression (`->`):** Implements a Functional Interface's single method **without writing the method name** (focuses purely on **HOW**, not **WHAT**). Works **ONLY** with Functional Interfaces!
  * Syntax: `IAccount acc = (name, addr, amt) -> { ... return "..."; };`
* 🏷️ **Marker Interface:** Empty interface = **permission flag** for critical JVM operations (`Cloneable` → object Xerox/copy; `Serializable` → saving object state to file/network/DB).
* 🔍 **Internal Mechanism:** JVM / libraries check Marker Interface permission using **`instanceof`** (`obj instanceof Cloneable`). Missing permission throws **`CloneNotSupportedException`** / **`NotSerializableException`**.

---

[← Previous](38-Interfaces-from-Java-7-to-Java-9-Day-39.md) · [Class index](README.md) · [Next →](40-Serialization-and-Deserialization-Day-41.md)
