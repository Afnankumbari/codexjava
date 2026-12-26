<a id="lesson-34"></a>

## 34 - OOP Revision 1 - Day 35

[← Previous](33-Polymorphism-Practice-Day-34.md) · [Class index](README.md) · [Next →](35-OOP-Revision-2-Day-36.md)

**📖 How do the four OOP principles work together?**

**Encapsulation** controls access to data. **Abstraction** shows only the operations a caller needs.

**Inheritance** lets a child use parent features. **Polymorphism** lets different objects respond to the same call in their own way.

**💡 Example** — A payment class protects its data. A payment interface exposes `pay()`. Different payment types can share a base class and still process payments differently.

# ☕ Java Backend Developer Class Notes — Day 35: OOPs Revision 1 (Encapsulation, Abstraction, `final`, Inheritance, `Object` Class, JavaDoc & Overriding)

> **📺 Lecture Source:** Oops Revision 1 day 35
> **🎯 Phase 1 — Complete Chat Notes** *(Chronological coverage, zero timestamps, no invented lecture details.)*

---

## 🧭 1. Opening Discussion & Classroom Setup

* 👋 **Session Start:** The instructor greeted the class (*"Good morning"*) and checked screen visibility with students sitting on the **last bench** to ensure everyone could read the code comfortably.
* 🔄 **Why This Revision?** Half of the OOPs syllabus was previously taught online, so the instructor planned a **~90-minute comprehensive revision** of all core OOPs pillars (following up on Polymorphism, Overriding, and Overloading from Day 34).

---

## 🔒 2. Pillar 1: Encapsulation (Data Hiding & Controlled Access)

### 📖 Professional Interview Definition
> **Encapsulation** means keeping data and related methods in one class. Use private fields and methods that check changes. For example, a setter can reject a negative age.

### 🧠 Instructor's Core Explanation
* **What are we hiding?** We hide **data (variables)**, *not* methods.
* **Why hide data from other classes?** So other classes cannot directly modify our variables and **bypass our business logic**.
* **Proper Channel:**
  * **Setter / Business Method** → Modifies the data in a **controlled way** (with validations).
  * **Getter Method** → Allows other classes to **read** the data safely.
* 🔐 **Key Tagline:** **"Encapsulation means Security."**

### 🌍 Instructor's Real-World Scenarios & Mindset Advice
* **Come Out of the "My Class" Mindset:** Don't think *"Why would anyone modify my variable? It's my class!"* In real companies, **Class A** is owned by Developer X and **Class B** is owned by Developer Y. Another developer can modify your data **accidentally** (or maliciously) if it is left `public`.
* **18-Year-Old Software Bug Warning:** The instructor referenced a major real-world security bug that remained unnoticed for **18 years** to emphasize that *"small things matter a lot"* in software engineering.
* **SBI Net Banking Example:** *"Billions of rupees in the economy depend on a single `balance` variable."* If SBI declared `public int balance;`, any employee working there could write a `Test` class and directly overwrite your account balance without any PIN check or debit/credit validation!
* **Counter-Question Addressed:** *"Can't a developer just change `private` back to `public`?"*
  * **Answer:** **No!** In real companies, every code change goes through **Code Review (PR review)**—changing a sensitive field from `private` to `public` will be rejected immediately.

### 💻 Verifiable Java Concept: Bad vs. Well-Encapsulated `Account` Class

#### ❌ Problematic Code (Not Well Encapsulated)
```java
public class Account {
    public int balance = 1000; // ❌ Exposed directly! Anyone can bypass business logic

    public void doFundTransfer(int amount) {
        // 1. Check sender's balance
        // 2. Check sender's PIN (Authentication & Authorization)
        // 3. Debit amount from sender (e.g., 1000 - 100 = 900)
        // 4. Credit amount to receiver (e.g., 0 + 100 = 100)
        balance = balance - amount;
    }
}
```
```java
public class Test {
    public static void main(String[] args) {
        Account acc = new Account();
        acc.balance = 500000; // ❌ Direct modification! Bypasses PIN & balance checks!
    }
}
```

#### ✅ Well-Encapsulated Code (Controlled Modification)
```java
public class Account {
    private int balance = 1000; // ✅ Data Hidden from external classes

    // Controlled Getter (Read-only access)
    public int getBalance() {
        return balance;
    }

    // Controlled Setter / Business Method
    public void doFundTransfer(int amount, int enteredPin) {
        // 1. Validate PIN
        // 2. Check sufficient balance
        // 3. Debit sender & credit receiver safely
        if (enteredPin == 1234 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Transfer successful. Updated balance: " + balance);
        } else {
            System.out.println("Transfer rejected: Invalid PIN or insufficient funds.");
        }
    }
}
```
* **Expected Output (for valid PIN `1234` and amount `100`):**
```text
Transfer successful. Updated balance: 900
```

### 🔄 Execution Flow Diagram: Direct Access vs. Encapsulated Channel
```mermaid
flowchart LR
    External["👤 External Class (Test)"] -->|❌ Blocked by private| Var["🔒 private int balance"]
    External -->|✅ Allowed via public| Method["🛡️ doFundTransfer() / Setter"]
    Method --> Check1{"1. Valid PIN?"}
    Check1 -->|No| Reject["🚫 Reject Transaction"]
    Check1 -->|Yes| Check2{"2. Balance Sufficient?"}
    Check2 -->|No| Reject
    Check2 -->|Yes| Update["✅ Safely Update balance"]

    style Var fill:#f8cecc,stroke:#b85450,color:#000
    style Method fill:#dae8fc,stroke:#6c8ebf,color:#000
    style Update fill:#d5e8d4,stroke:#82b366,color:#000
    style Reject fill:#fff2cc,stroke:#d6b656,color:#000
```

### 🎤 Instructor's LLD & Interview Tip (Swiggy Warning!)
* **Common Interview Trap:** Interviewers often paste a class with `public int balance;` into chat and ask: *"What is the problem with this code?"* Candidates overthink and look for algorithmic bugs when there isn't any logic at all!
* **How to Answer Like a Pro:** Don't just say *"it's public."* Use the exact professional phrase: **"This class is not well encapsulated."**
* **LLD Reality Check:** People dream about HLD/LLD, but **LLD (Low-Level Design)** starts at the class, method, and variable level. If an interviewer asks you to design **Swiggy Order Management** and your very first line is `public int orderAmount;`, you are rejected immediately—without even realizing why!
* **In-Class Exercise:** Students were given **5 minutes** to write a sample encapsulation program.

---

## 🎭 3. Pillar 2: Abstraction (Hiding Core Implementation)

### 📖 Professional Interview Definition
> **Abstraction** lets you use a feature without knowing how it works inside. A caller can use `pay()` without knowing how the bank processes the payment.

### 🧠 Instructor's Real-World Analogies
1. **📺 TV / AC Remote Control:**
   * You are only exposed to simple buttons: **Power On/Off, Brightness, Volume Up/Down**.
   * Turning off the device might execute **20 internal steps** inside the circuit board—all hidden from you.
   * If circuits were left exposed (like an old radio or broken phone with open wires), users would poke and break the system.
2. **🏠 The "2 Crore Package" House & Main Gate Analogy (Instructor's Humorous Story):**
   * Suppose you start at a **32 LPA** company, and after 10 years you reach a **2 Crore** package and build your own mansion.
   * **One Main Gate (`public` method):** A security guard asks *"Who are you?"*, calls inside, and if *"Sir is busy"*, sends the visitor away. Tomorrow, if you want to upgrade security (install a camera + TV monitor like a minister's house), you only upgrade **that one gate**.
   * **Five Main Gates (making internal methods `public`):** People walk in from everywhere or jump over walls—you completely lose control and can never fix security in one place!

### 💻 Verifiable Java Concept: Hiding Core Helpers Inside `Account`
```java
public class Account {
    private int balance = 2000;

    // ✅ Exposed Required Functionality (The "One Main Gate")
    public void credit(int userId, int pin, int amount) {
        if (validatePin(userId, pin) && checkBalance(userId) >= 0) {
            balance = balance + amount;
            System.out.println("Amount credited. New Balance: " + balance);
        }
    }

    // 🔒 Hidden Core Functionality (Internal Helper #1)
    private int checkBalance(int userId) {
        // Practically fetches balance for the userId
        return balance;
    }

    // 🔒 Hidden Core Functionality (Internal Helper #2)
    private boolean validatePin(int userId, int pin) {
        // Practically checks if pin belongs to userId
        return true; // Hardcoded for demo
    }
}
```
* **Line-by-Line Explanation:**
  * `credit(...)` is `public` — external classes only care about performing a credit/debit transaction.
  * `checkBalance(...)` and `validatePin(...)` are `private` — how the transaction is validated internally is this class's private business.
* **Why Does Making Helper Methods `public` Cause Production Bugs?**
  * In a real company, you write 20–30 classes a day across thousands of classes. You cannot track who is calling what.
  * If `validatePin()` and `checkBalance()` are `public`, other developers might call them **directly** instead of calling `credit()`.
  * Six months later, when you fix a bug inside `credit()`, those teams complain: *"We didn't get the latest fix!"*—because they bypassed your single entry point!
* **In-Class Exercise:** Students were given **5 minutes** to practice abstraction.

### 🙋 Student Doubt #1: Is Abstraction Similar to Inheritance?
* **Student:** *"Sir, is abstraction similar to inheritance or different? Because in abstract classes we override unimplemented methods / Java doesn't support multiple inheritance..."*
* **Instructor:** They are **completely different concepts**. The instructor asked the student to write the question in chat or share their code on screen *(note: the student had a network disconnect. The instructor advised always writing and sharing code because many doubts clear up automatically while coding)*.

---

## 🔐 4. On-Demand Deep Dive: The `final` Keyword

A student asked about the **`final`** keyword. Even though it wasn't on the original agenda, the instructor explained it thoroughly (*"There is no fixed syllabus in technology"*).

### 🔑 Core Meaning: **`final` = Cannot Modify Further**

| Usage | Effect | Compile-Time Error if Violated |
| :--- | :--- | :--- |
| **`final` Class** | **Cannot be extended** (stops inheritance; cannot become a parent) | `The type AccountManagement cannot subclass the final class Account` |
| **`final` Method** | **Cannot be overridden** by any child class | `Cannot override the final method from Account` |
| **`final` Variable** | Becomes a **Constant** — **cannot be reassigned** | `The final field cannot be reassigned` |

### 💻 Verifiable Java Examples of `final`

#### 1️⃣ `final` Class & `final` Method
```java
// If declared 'final class Account', AccountManagement CANNOT extend it.
public class Account {
    // Constant: Naming convention is ALWAYS UPPER_CASE
    public final int MAX_UPI_LIMIT = 100000; // ₹1 Lakh per 24 hours

    public final void credit() {
        // MAX_UPI_LIMIT = 1234; // ❌ Compile-time error: cannot be reassigned!
        System.out.println("Core credit logic locked.");
    }
}

public class AccountManagement extends Account {
    // ❌ Compile-time error: Cannot override the final method from Account
    // @Override
    // public void credit() { ... }
}
```

### 🙋 Student Doubt #2: Does Making a Child Class `final` Increase Security?
* **Student:** *"Suppose we have a child class and we don't want any further subclasses, so we make it `final`. Does that increase security?"*
* **Instructor:** **Yes!** If you have a strong security reason (for example, preventing a future subclass from altering sensitive logic and creating a security breach), making the class `final` protects it.

---

## 🧬 5. Pillar 3: Inheritance (`extends`), Reusability & Mindset Talk

### 📖 Professional Interview Definition
> **Inheritance** lets a child class use features from its parent. Use `extends` when the child is a type of the parent. A child can also override inherited methods to change their behavior.

### ✅ Advantages & ❌ Disadvantages
* **Advantage:** **Code Reusability** — companies are customer-centric and never want to rewrite already tried-and-tested code from scratch.
* **Disadvantages:**
  1. **Tight Coupling** (changes in parent can ripple down and break child classes).
  2. **Heavy Loading** (child inherits *everything* from parent, even methods it doesn't need).

### 🚀 Instructor's Career Advice & Real-Life Motivation (Off-Topic Gem!)
* **Fundamentals Never Expire:** 60–70% of distributed systems and senior engineering design depends on these exact OOP fundamentals—they will stay relevant for the next **10–20 years**.
* **How to Stand Out in a Company:** During code reviews, if you give constructive feedback like *"This logic isn't reusable; we already built this in another module 3 years ago,"* your manager immediately notices your engineering maturity.
* **No Shortcuts, No "Luck":** *"There is nothing called luck. Even shortcuts require hard work. For luck to favor you, you must do hard work first. Others call you 'lucky' when you get 10 LPA or 20 LPA because they didn't see your struggle."*
* **The Real 32 LPA vs. 12 LPA Story:** Two students from the batch reached the final round of a **12–13 LPA** company. One got hired (felt lucky) and the other got rejected (felt unlucky). Soon after, the rejected student cracked a **32 LPA** offer! Now he feels lucky they didn't hire him—and the story was even verified by students on LinkedIn!

### 🏗️ Meaningful Real-World Class Design (`DeliveryPartner`)
* ❌ **Anti-Pattern Warning:** Never write `class C extends B` and `class B extends A`! *"Is C really a type of B? No!"* Writing `A, B, C` exposes a lack of real-world understanding.
* ✅ **IS-A Relationship Test:** Inheritance **must exist in the real world**.
  * `Ekart extends DeliveryPartner` → Ekart **IS-A** DeliveryPartner ✅
  * `XpressBees extends DeliveryPartner` → XpressBees **IS-A** DeliveryPartner ✅
  * `SavingsAccount extends Account` → SavingsAccount **IS-A** Account ✅
  * `User extends Account` → ❌ WRONG! A User is NOT an Account—a `User` **HAS-A** `Account` (Composition).
* **Classroom Analogy for Modularity:** Building a new classroom next door doesn't disturb our current class. Similarly, adding a new delivery partner class shouldn't disturb existing classes.
* **LLD Reality:** LLD is not an injection someone gives you; after writing code for 6–12 months you realize you know 5% of LLD. And never claim *"I know Java till OOPs — I'm an expert,"* because technology has no fixed syllabus boundary.

### 🧱 Class Hierarchy Diagram (`Object` → `DeliveryPartner` → Subclasses)
```mermaid
flowchart TD
    Obj["🌟 java.lang.Object<br/>(Root Superclass of ALL Java Classes)<br/>equals(), hashCode(), toString(), wait(), notify(), clone()"]
    DP["🚚 DeliveryPartner<br/>doDelivery() (500 lines tried & tested)"]
    XB["📦 XpressBees<br/>reuses or @Overrides doDelivery()"]
    EK["📦 Ekart<br/>reuses or @Overrides doDelivery()"]

    DP -->|implicitly extends| Obj
    XB -->|extends| DP
    EK -->|extends| DP

    style Obj fill:#e1d5e7,stroke:#9673a6,stroke-width:2px,color:#000
    style DP fill:#d5e8d4,stroke:#82b366,stroke-width:2px,color:#000
    style XB fill:#fff2cc,stroke:#d6b656,stroke-width:2px,color:#000
    style EK fill:#fff2cc,stroke:#d6b656,stroke-width:2px,color:#000
```

---

## 🌟 6. `java.lang.Object` Class — The 20–30% Interview Goldmine

* Every Java class **directly or indirectly** extends `java.lang.Object`.
* **Instructor's Challenge:** *"Start loving the `Object` class—getting a job will become very easy! 20% to 30% of core Java interviews revolve around `Object` class methods. If you truly understand them and can justify how they work, I will give you an offer!"*
* **Critical `Object` Class Methods Listed:**
  * `equals()` & `hashCode()` (Object comparison & Collections)
  * `wait()`, `notify()`, `notifyAll()` (Multithreading & Inter-thread communication)
  * `clone()` (Object copying)
  * `toString()` (String representation)
  * `finalize()` *(Garbage collection hook — see Technical Correction below!)*

---

## 📝 7. Industry Best Practice: Writing JavaDoc Comments (`/** ... */`)

The instructor opened JDK's built-in `String` class to show that **Java's own creators write more documentation comments than actual code** (e.g., 2 lines of constructor code accompanied by paragraphs of JavaDoc, `@author`, `@since 1.0`, and `@see` tags).

### 💻 Verifiable JavaDoc Example (`DeliveryPartner.java`)
```java
/**
 * Represents a generic Delivery Partner responsible for order fulfillment.
 *
 * @author DeveloperName
 * @since 1.0
 */
public class DeliveryPartner {

    /**
     * Executes the delivery process by coordinating steps required to deliver an order.
     * This method contains the complete delivery workflow including delivery processing
     * and related business logic.
     */
    public void doDelivery() {
        // Imagine 500 lines of tried-and-tested delivery logic
        System.out.println("Standard delivery workflow executed.");
    }
}
```
* **How to Generate in Eclipse:** Type `/**` above a class or method and press **Enter**.
* **Why It Matters:**
  1. **IDE Hover Preview:** Other developers simply hover over `doDelivery()` to understand what it does instead of reading 500 lines of code.
  2. **Memory Fades:** In a project with **20,000 classes**, you will forget your own code after 3–5 years (you'd have to check GitHub commit history just to see you wrote it!).
  3. **Interview Code Review Bonus:** When an interviewer shows you code and asks *"What improvements can you make?"*, pointing out **missing JavaDoc comments** shows real enterprise experience.
* **3 Comment Types in Java:**
  * `//` → Single-line comment
  * `/* ... */` → Multi-line comment
  * `/** ... */` → JavaDoc documentation comment

---

## 🔄 8. Method Overriding Rules & `@Override` Annotation

If `XpressBees` wants custom delivery behavior instead of `DeliveryPartner`'s default behavior, it **overrides** `doDelivery()`.

### 💻 Verifiable Java Example: Why `@Override` Saves You from Silent Bugs
```java
public class XpressBees extends DeliveryPartner {

    @Override // ✅ Compiler verifies overriding rules (Introduced in Java 1.5)
    public void doDelivery() {
        System.out.println("XpressBees fast delivery workflow.");
    }

    // ❌ If you accidentally write 'dodelivery()' (lowercase 'd'):
    // - WITHOUT @Override: Compiles silently as a brand-new method (BUG!)
    // - WITH @Override: Compiler immediately throws an error!
}
```

### 📜 Complete Rules of Method Overriding (Covered via Interactive Class Q&A)
1. **Exact Same Method Name:** Java is case-sensitive (`doDelivery` ≠ `dodelivery`).
2. **Exact Same Parameter List:** Same **number**, **type**, and **order** of arguments.
3. **Return Type:** Same return type OR a **Covariant Return Type** (a subclass of the parent's return type).
4. **Access Modifier (Visibility):** Must be the **same or higher (wider)** visibility—you **cannot reduce visibility**!
   * *Example:* If parent method is `default`, child can use `default`, `protected`, or `public` (NOT `private`).
   * *Why?* If reducing visibility were allowed, someone could turn a `public` method into `private`, blocking all further subclasses from accessing it.
5. **Exceptions:** Child method's checked exceptions must be the same or narrower (subclass).
6. **Methods That CANNOT Be Overridden:**
   * **`private` methods:** Not visible outside the parent class.
   * **`static` methods:** Belong to the class, not an object (redefining them in a child class is called **Method Hiding**).
   * **`final` methods:** Explicitly locked against overriding.

---

## 🙋 9. Closing Doubt: Heavy Loading & Sealed Classes

* **Casual Moment:** A scraping noise came through the mic. The instructor joked: *"Maybe they're moving some box—there's a mic inside that box making sound!"*
* **Student Doubt #3:** *"If a parent class has 100 methods and a child class only needs 5, what happens to the other 95?"*
  * **Instructor:** You simply use the 5 you need, and the remaining 95 stay unused. That is literally why inheritance causes **heavy loading**—you cannot cherry-pick only 5 methods!
  * **Funny Analogy:** *"If someone inherits 500 acres of land from their father and only wants to farm 200 acres, the rest just sits unused—it's heavy loading."*
  * **Sealed Classes Mentioned:** The instructor clarified that **Sealed Classes** solve the opposite problem: they allow a **parent class to restrict which specific classes are permitted to be its child classes** (instead of letting *any* class extend it).
* **Next Class:** Tomorrow at **8:00 AM sharp** — revision of **Upcasting & Downcasting**.

---

## 🛠️ 10. Technical Corrections & Inaccuracies Clarified

> 💡 **[Additional Explanation — Beyond Lecture]:** Keep these 3 technical precisions ready for Java Backend interviews:

1. **`finalize()` Removal Version:**
   * *In lecture:* Mentioned that *"Java 19 removed the `finalize()` method."*
   * *Correction:* `Object.finalize()` was **deprecated in Java 9** and **deprecated for removal in Java 18 (JEP 421)**, but it was **not physically removed** in Java 19 (it remains present in Java 19–21+ for backward compatibility, though you should never use it—use `AutoCloseable` / `try-with-resources` or `java.lang.ref.Cleaner` instead).
2. **Sealed Classes Java Version:**
   * *In lecture:* Audio/transcript mentioned *"Java 7"* for Sealed Classes.
   * *Correction:* **Sealed Classes** were previewed in Java 15/16 and became a **standard feature in Java 17 (JEP 409)** using the `sealed` and `permits` keywords (e.g., `public sealed class DeliveryPartner permits XpressBees, Ekart`).
3. **Abstraction Mechanism in Java Interviews:**
   * *In lecture:* Abstraction was demonstrated using `private` helper methods inside a concrete class (which is great for understanding **procedural/method-level abstraction**).
   * *Interview Nuance:* In formal Java interviews, when asked *"How do you achieve Abstraction in Java?"*, interviewers mainly expect you to mention **`abstract` classes** (0–100% abstraction) and **`interface`s** (100% contract abstraction, plus `default`/`static` methods from Java 8+), in addition to hiding internal helper methods with `private`.

---

## 🧠 11. Memory & Internal Working Diagram: Inheritance & Overriding

> 💡 **[Additional Explanation — Beyond Lecture]:** How JVM stores inherited vs. overridden methods in **Metaspace (Method Area)** and **Heap**:

```mermaid
flowchart LR
    subgraph Stack["📚 Stack Memory"]
        Ref["DeliveryPartner dp<br/>(Reference)"]
    end

    subgraph Heap["🗄️ Heap Memory"]
        Obj["XpressBees Object<br/>• Inherited fields from DeliveryPartner<br/>• Own XpressBees fields<br/>• Class Pointer -> XpressBees vtable"]
    end

    subgraph Metaspace["🏛️ Metaspace (Method Area)"]
        VT["XpressBees vtable:<br/>• doDelivery() -> XpressBees.doDelivery() (Overridden)<br/>• toString() -> Object.toString() (Inherited)<br/>• hashCode() -> Object.hashCode() (Inherited)"]
    end

    Ref --> Obj
    Obj -.-> VT

    style Stack fill:#e1d5e7,stroke:#9673a6,color:#000
    style Heap fill:#d5e8d4,stroke:#82b366,color:#000
    style Metaspace fill:#dae8fc,stroke:#6c8ebf,color:#000
```

---

## 📊 12. Comparison Tables

### ⚖️ Encapsulation vs. Abstraction
| Feature | Encapsulation | Abstraction |
| :--- | :--- | :--- |
| **Core Purpose** | **Data Hiding** (protects data integrity/security) | **Implementation Hiding** (reduces complexity) |
| **Focus** | **How** data is safely accessed/modified | **What** functionality is exposed to the caller |
| **Achieved Using** | `private` variables + `public` Getters/Setters | `abstract` classes, `interface`s, and `private` helper methods |
| **Lecture Example** | `private int balance;` + `doFundTransfer()` | Remote control buttons / `public credit()` hiding `validatePin()` |

### ⚖️ Inheritance (IS-A) vs. Composition (HAS-A)
| Criteria | Inheritance (`extends`) | Composition (Field Reference) |
| :--- | :--- | :--- |
| **Relationship** | **IS-A** (`SavingsAccount extends Account`) | **HAS-A** (`User` has an `Account` field) |
| **Coupling** | **Tight Coupling** | **Loose Coupling** |
| **Heavy Loading** | Yes (inherits all non-private members) | No (delegates only what is needed) |
| **Flexibility** | Fixed at compile time | Can swap implementations at runtime |

### ⚖️ Method Overriding vs. Method Hiding
| Feature | Method Overriding | Method Hiding |
| :--- | :--- | :--- |
| **Applies To** | **Instance (non-static)** methods | **`static`** methods |
| **Resolution Time** | **Runtime** (based on actual Heap object) | **Compile Time** (based on reference type) |
| **`@Override` Allowed?** | Yes ✅ | No ❌ (causes compile-time error) |

---

## 🌍 13. Real-World Java Backend Project Examples

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **Spring Boot Entities & DTOs (Encapsulation):** Every JPA `@Entity` (`Order`, `User`, `BankAccount`) keeps all fields `private` and exposes validated setters or domain methods (`account.debit(amount)`)—never `public` fields.
2. **Spring Service Layer (Abstraction):** A `PaymentController` only calls `paymentService.initiatePayment(req)`. Inside `PaymentServiceImpl`, `private` helper methods handle fraud checks, idempotency validation, and ledger entries.
3. **Immutable `String` & Utility Classes (`final`):** `java.lang.String` is declared `final` for security (preventing subclasses from mutating strings used in DB URLs, file paths, and classloaders) and thread safety.
4. **Java 17 Sealed Payment/Order Hierarchy:** `public sealed interface DeliveryPartner permits XpressBees, Ekart` guarantees at compile time that no unauthorized third-party class can sneak into your domain hierarchy.

---

## 🎤 14. Java Backend Interview Questions & Professional Answers

**Q1. What is the difference between Encapsulation and Abstraction?**
> **Professional Answer:** **Encapsulation** is about *data hiding and security*—bundling fields and methods in a class, marking fields `private`, and controlling access via getters/setters or domain methods. **Abstraction** is about *hiding complexity*—exposing only the essential contract (via interfaces, abstract classes, or public entry points) while concealing internal implementation details.

**Q2. Why can't we reduce the visibility of an overridden method in a child class?**
> **Professional Answer:** Reducing visibility violates the **Liskov Substitution Principle (LSP)**. If a parent reference declares a method `public`, any caller holding a parent reference expects to be able to invoke that method on any subclass object. Making it `private` or `default` in a child class would break polymorphism and contract guarantees.

**Q3. Why can't `static`, `private`, or `final` methods be overridden?**
> **Professional Answer:**
> * **`static` methods** belong to the class and are bound at compile time (redeclaring them in a subclass is *method hiding*, not overriding).
> * **`private` methods** are not inherited or visible to subclasses.
> * **`final` methods** are explicitly locked by the parent class to preserve invariant behavior.

**Q4. Why is `@Override` recommended even though it is optional?**
> **Professional Answer:** `@Override` provides compile-time safety. If you accidentally mistype a method name, change parameter types, or if the parent method signature changes later, the compiler immediately throws an error instead of silently creating a new overloaded or unrelated method.

**Q5. When should you prefer Composition (HAS-A) over Inheritance (IS-A)?**
> **Professional Answer:** Use **Inheritance** only when a true **IS-A** relationship exists in the domain (e.g., `Ekart` is a `DeliveryPartner`) and you want polymorphic behavior. Prefer **Composition** whenever you merely want code reuse without tight coupling or heavy loading (e.g., `User` has an `Account`).

---

## 🏋️ 15. Practice Problems (Without Solutions)

1. **Encapsulated Swiggy Order Class:** Create an `Order` class with `private` fields `orderId`, `orderAmount`, and `status`. Write validated methods to update `orderAmount` (reject negative/zero values) and transition status safely. Add proper **JavaDoc comments** (`@author`, `@since`, `@param`, `@return`).
2. **Abstraction with Single Entry Point:** Build a `FundTransferService` class with a single `public boolean transfer(int fromAcc, int toAcc, double amount, int pin)` method that internally calls three `private` helper methods: `validatePin()`, `hasSufficientBalance()`, and `logTransaction()`.
3. **`final` Keyword Lab:** Create a `UpiConfig` class containing a `public static final double MAX_DAILY_LIMIT = 100000.0;` constant and a `final void verifyCompliance()` method. Create a subclass and test (and document) the exact compiler errors when trying to reassign the constant, override the `final` method, or extend a `final` class.
4. **Overriding Rules & `@Override` Verification:** Create a `DeliveryPartner` class with `protected void doDelivery()` and `static void trackRules()`. Create `Ekart extends DeliveryPartner`, override `doDelivery()` with `public` visibility (using `@Override`), try reducing visibility to `private` to observe the compiler error, and test calling `trackRules()` via a parent reference pointing to an `Ekart` object.

---

## ⚡ 16. Quick Revision Cheat Sheet

* 🔒 **Encapsulation:** `private` variables + `public` getters/setters = **Data Hiding & Security**. Interview phrase: *"This class is not well encapsulated."*
* 🎭 **Abstraction:** Hide internal implementation (`private` helpers / interfaces / abstract classes); expose **only the required entry point** (One Main Gate).
* 🔐 **`final` Keyword:**
  * `final` **class** → Cannot extend.
  * `final` **method** → Cannot override.
  * `final` **variable** → Constant (cannot reassign. Use `UPPER_CASE`).
* 🧬 **Inheritance (`extends`):** Reusability via real-world **IS-A** (`Ekart extends DeliveryPartner`). Watch out for **Tight Coupling** & **Heavy Loading**. Never force `User extends Account` (use HAS-A).
* 🌟 **`Object` Class:** Root of all classes. Master `equals()`, `hashCode()`, `toString()`, `clone()`, `wait()`, `notify()`, `notifyAll()` = **20–30% of Java interviews**.
* 📝 **JavaDoc (`/** ... */`):** Write documentation comments for classes and methods so teammates (and future-you) can understand code via IDE hover.
* 🔄 **Overriding Rules:** Same name + same parameters + same/covariant return type + **same or wider access modifier**. Always use **`@Override`**. Cannot override `private`, `static`, or `final` methods.
* 🛡️ **Sealed Classes (Java 17):** Parent restricts which subclasses can extend it (`sealed ... permits`).

---

[← Previous](33-Polymorphism-Practice-Day-34.md) · [Class index](README.md) · [Next →](35-OOP-Revision-2-Day-36.md)
