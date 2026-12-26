<a id="lesson-36"></a>

## 36 - Interfaces 1 - Fundamentals - Day 37

[← Previous](35-OOP-Revision-2-Day-36.md) · [Class index](README.md) · [Next →](37-Interfaces-2-Default-Methods-Day-38.md)

**📖 What is an interface?**

An interface is a Java type that describes operations a class agrees to support.

Use `implements` to follow that contract. A concrete class must provide or inherit implementations of the required abstract methods.

**💡 Example** — If `Payment` declares `void pay();`, a class like `CardPayment` can provide `public void pay()`.

# ☕ Java Backend Developer Class Notes — Day 37: Interfaces (Part 1 — Java 7 & Earlier Fundamentals, Contracts, `abstract`, Constants & Relationships)

> **📺 Lecture Source:** Interface 1 day 37
> **🎯 Phase 1 — Complete Chat Notes** *(Chronological coverage, zero timestamps, no invented lecture details.)*

---

## 🧭 1. Opening Discussion: Class Recap, Real-World Math & Mindset Advice

### 📦 Quick Recap: What Does a Class Do?
* 👋 The instructor opened with *"Good morning"* and confirmed everyone was clear with the OOPs revision before starting a brand-new topic.
* A **Class** is a **blueprint for object creation** that contains two things:
  1. **Data (Variables / State)**
  2. **Methods (Behavior)**
* **How Business Works in Code:** Some data acts as **input** → fed into a **method** → the method processes it and produces **output data**.
* **🛵 Rapido Booking Example:**
  * **Input Data:** `source`, `destination`, `waitingTime`.
  * **Behavior (Method):** Calculates the fare.
  * **Output Data:** Fare (`₹100` vs `₹200` — computed by the *same method*, behaving differently depending on the input data).
* **🏦 Banking Interest & Coupon Calculation:**
  * Forget Java for a second—if someone asks you to calculate interest, what do you need? **Principal, Interest Rate, and Time**.
  * Applying a discount coupon? `effectivePrice = 1000 - couponValue`.
  * 💡 **Instructor's Key Insight:** *"If you know basic mathematics up to 10th class, Java is nothing new! At the end of the day, every software application is just applying everyday business formulas using a programming language."*

### 🔥 Instructor's Motivational Advice (Casual Talk)
* *"There is nothing impossible. Everyone got the same brain—some use it to learn Java, while others use it for gossip ('chugli'), liking Instagram posts, and playing video games. Shift that exact same brainpower here, and you will become a better developer than others!"*

---

## 📜 2. Introduction to `interface` (Java 7 & Earlier)

> ⚠️ **Important Scope Note (Repeated Multiple Times by Instructor):**
> Today's lecture strictly covers **Interfaces in Java 7 and earlier** (pure abstract contracts—no method bodies, no `default`, `static`, or `private` methods yet).
> * **Today (Day 37):** Understand the core purpose of an Interface (Java 7).
> * **Tomorrow:** Understand the **problem with Java 7 interfaces (Backward Compatibility)** → solved in **Java 8** → which introduced another problem → solved in **Java 9**.

### 📖 Professional Interview Definition
> In Java 7 and earlier, an **interface** describes the methods an implementing class must support. Its declared methods are public and abstract. Its fields are public, static and final.

### 🚨 Why Did Java Introduce Interfaces? (The 10,000-Developer Problem)
* Imagine a company with **thousands of classes** and **100 to 10,000 developers**.
* If you give 100 developers the same requirement (*"Write a class to calculate discount"* or *"Implement notification"*), without an interface:
  * They will invent **100 different class names** and **method names** (`doSomething()`, `doBanking()`, `doTransaction()`, `transferMoney()`, `sendMoney()`).
  * They will use **different return types** (`int`, `long`, `double`, `boolean`, `void`) and **different parameter counts** (1 vs. 5 inputs).
  * During debugging, one developer says *"sendMoney failed"*, another says *"fundTransfer failed"*—complete chaos!
* ✅ **Solution:** An **Interface** acts as a **central controller / authority** that enforces **discipline** and **uniformity** across the entire codebase.

### 👨‍👩‍👦 Instructor's Real-World Analogies
1. **The Head of the Family (Father):** Doesn't do the task himself, but tells everyone: *"This needs to be done, that needs to be done."*
2. **The Counseling Contract:** Just like during institute counseling (*"Follow the process, attend class, practice 2–5 hours daily"*), implementing an interface means **signing a contract**. You can add extra methods of your own (just like doing extra things after 5 hours of practice), but you **must** fulfill every requirement in the contract!
3. **🚖 Cab Booking Analogy:** Your relative says: *"Book a cab for me from BTM to Bangalore Airport."* That is the **WHAT** (`public abstract void bookCab();`). Whether you book **Uber, Ola, Rapido**, or tell them to **walk** is the **HOW** (decided by the implementing class).
4. **🛵 Rapido Scale Analogy:** *"Don't argue 'I can do this without an interface!' Sure, without Rapido you can drop one person yourself—but can you drop **10 lakh people in a day**? Always choose the right scalable approach."*

---

## 🧩 3. Separating **WHAT** (Abstract) vs. **HOW** (Concrete)

Every Java method has two parts:
* **Method Signature (`WHAT` part — Abstract):** Tells *what* needs to be done, with no logic (`public abstract int calculateDiscount(int amount, int discount);`).
* **Method Body (`HOW` part — Concrete):** Tells *how* it is done (`{ ... business logic ... }`).

### 💡 Meaning of `abstract` (Instructor's Humorous Analogy)
* **Abstract** = A high-level **thought / idea** that doesn't exist in reality yet.
* 😄 **Classroom Joke / Analogy:** *"Saying 'We will become Vishwaguru by 2047' is an **abstract** thought right now—it's just an idea. When 2047 arrives, people want to see the **concrete** reality; you can't say 'Give me another 20 years'!"*
* Inside an **Interface (Java 7)**, methods are **abstract** (thoughts/ideas ending with `;`). Inside an **implementing Class**, you remove `;` and write `{ ... }`—turning the thought into **concrete reality**.

### 🏷️ Industry Naming Convention (`I` Prefix)
* In enterprise projects with thousands of classes and interfaces, developers often prefix interface names with **`I`** (e.g., `IDiscount`, `IAccount`, `IPropertyTaxDiscount`) so you can immediately distinguish an interface from a class.
* *(Note: This is an **industry convention**, not a mandatory Java compiler rule.)*

---

## 💻 4. Verifiable Java Implementation (`IDiscount`, `FlightBooking`, `BusBooking`)

### 1️⃣ The Contract Interface: `IDiscount.java`
```java
public interface IDiscount {

    // By default: public static final (Constant — UPPER_CASE naming convention)
    int FLAT_DISCOUNT = 100;

    // By default: public abstract (even if you don't write 'public abstract')
    public abstract int calculateDiscount(int amount, int discount);

    // Added later to demonstrate forcing all implementing classes to update!
    void calculateDiscountOnTax();
}
```
* **Key Rules Covered for Java 7 Interfaces:**
  1. **Methods:** Every method is implicitly **`public abstract`**—even if you omit those keywords.
     * Writing `void calculateDiscountOnTax();` looks like package-private (`default`), but internally Java compiles it as **`public abstract void calculateDiscountOnTax();`**.
     * Writing `protected` or `private` on an interface method causes a **Compile-Time Error**: `Illegal modifier for the interface method; only public & abstract are permitted`.
     * Writing a top-level `private interface IDiscount` is **not allowed**—an interface exists to be implemented by other classes!
     * Forgetting the semicolon `;` (without a body) causes a **Compile-Time Error**.
  2. **Variables (Constants Only):** Every variable inside an interface is implicitly **`public static final`** (a constant). You **cannot** declare normal instance variables inside an interface.

---

### 2️⃣ Implementing Class #1: `FlightBooking.java`
```java
public class FlightBooking implements IDiscount {

    @Override
    public int calculateDiscount(int amount, int discount) {
        return amount - discount;
    }

    @Override
    public void calculateDiscountOnTax() {
        System.out.println("FlightBooking: Calculating discount on tax.");
    }
}
```

### 3️⃣ Implementing Class #2: `BusBooking.java`
```java
public class BusBooking implements IDiscount {

    @Override
    public int calculateDiscount(int amount, int discount) {
        // Example 1: No discount on bus booking -> return amount;
        // Example 2: Using the interface constant FLAT_DISCOUNT (100):
        return amount - FLAT_DISCOUNT;
    }

    @Override
    public void calculateDiscountOnTax() {
        System.out.println("BusBooking: No tax discount applicable.");
    }
}
```

### 4️⃣ Calling Interface Methods via Polymorphism: `Driver.java`
```java
public class Driver {
    public static void main(String[] args) {

        // ❌ Compile-Time Error: Cannot instantiate the type IDiscount
        // IDiscount obj = new IDiscount();

        // ✅ Interface reference holding implementing class object (Upcasting / Polymorphism)
        IDiscount discount = new FlightBooking();
        System.out.println("Flight Final Amount: " + discount.calculateDiscount(5000, 500));
        discount.calculateDiscountOnTax();

        // Switching implementation seamlessly
        IDiscount busDiscount = new BusBooking();
        System.out.println("Bus Final Amount: " + busDiscount.calculateDiscount(1000, 200));
        busDiscount.calculateDiscountOnTax();

        // ✅ Safe Downcasting of Interface Reference (Works because actual Heap object is FlightBooking)
        FlightBooking fb = (FlightBooking) discount;
    }
}
```

### 🖥️ Expected Console Output
```text
Flight Final Amount: 4500
FlightBooking: Calculating discount on tax.
Bus Final Amount: 900
BusBooking: No tax discount applicable.
```

### 🔍 Line-by-Line Dry Run & Execution Flow
1. `new IDiscount()` → **Compile-Time Error** because an interface has **no constructor** and no real implementation. *(Note: Anonymous inner classes / lambdas are a special syntax covered later under Lambda Expressions.)*
2. `IDiscount discount = new FlightBooking();` → **Upcasting!** The interface reference `discount` points to a concrete `FlightBooking` object on the Heap.
3. `discount.calculateDiscount(5000, 500)` → Compile time checks `IDiscount`; runtime JVM dispatches to `FlightBooking.calculateDiscount()` → returns `4500`.
4. `IDiscount busDiscount = new BusBooking();` → Same interface reference type, different Heap object → `BusBooking.calculateDiscount()` subtracts `FLAT_DISCOUNT` (`100`) → returns `900`.
5. `FlightBooking fb = (FlightBooking) discount;` → **Safe Downcasting** works because the actual Heap object inside `discount` is `FlightBooking`.

---

## 🔗 5. Class & Interface Relationships (`extends` vs. `implements`)

The instructor drew this exact relationship chart on **`draw.io`** *(reminding students to keep practicing `draw.io` for office work)*:

```mermaid
flowchart LR
    C1["📦 Class A"] -->|"✅ extends"| C2["📦 Class B"]
    C3["📦 Class"] -->|"✅ implements"| I1["📜 Interface"]
    I2["📜 Interface A"] -->|"✅ extends"| I3["📜 Interface B"]
    I4["📜 Interface"] -.->|"❌ CANNOT extend"| C4["📦 Class"]

    style C1 fill:#d5e8d4,stroke:#82b366,color:#000
    style C2 fill:#d5e8d4,stroke:#82b366,color:#000
    style C3 fill:#d5e8d4,stroke:#82b366,color:#000
    style C4 fill:#f8cecc,stroke:#b85450,color:#000
    style I1 fill:#dae8fc,stroke:#6c8ebf,color:#000
    style I2 fill:#dae8fc,stroke:#6c8ebf,color:#000
    style I3 fill:#dae8fc,stroke:#6c8ebf,color:#000
    style I4 fill:#f8cecc,stroke:#b85450,color:#000
```

### 🤔 Why Can't an Interface `extend` a Class?
The instructor asked students to think like a **Sun Microsystems developer**:
1. **Constructor Chaining Breaks:** A class has a constructor, while an **interface has NO constructor**. How would constructor chaining (`super()`) work?
2. **No Architectural Purpose:** An interface only declares *what* needs to be done—it does not inherit concrete implementations from a class.

### 💻 Verifiable Example: Interface Extending Another Interface (`IPropertyTaxDiscount`)
```java
// Interface extending another Interface
public interface IPropertyTaxDiscount extends IDiscount {
    void calculatePropertyTax();
}

// Implementing class MUST implement ALL 3 abstract methods!
// (1 from IPropertyTaxDiscount + 2 inherited from IDiscount)
public class PropertyTax implements IPropertyTaxDiscount {

    @Override
    public int calculateDiscount(int amount, int discount) {
        return amount - discount;
    }

    @Override
    public void calculateDiscountOnTax() {
        System.out.println("PropertyTax: Tax discount calculated.");
    }

    @Override
    public void calculatePropertyTax() {
        System.out.println("PropertyTax: Property tax calculated.");
    }
}
```
* **Simultaneous Inheritance:** A single class can **`extends` one class AND `implements` interfaces** at the same time (in fact, `FlightBooking implements IDiscount` implicitly `extends Object` while implementing `IDiscount`).

---

## 🙋 6. Student Doubts, Casual Discussions & Instructor Warnings

* **Doubt #1:** *"Sir, inside an interface can we write methods? Is an interface similar to a class?"*
  * **Answer:** Yes, we write abstract methods inside an interface. No, it is **not** similar to a class—if it were, Java wouldn't have created it. *(Bike vs. Car analogy: both are for travel, but they are structurally different.)*
* **Doubt #2:** *"Why did we write `public abstract` in `IDiscount` but not `abstract` in `FlightBooking`?"*
  * **Answer:** `IDiscount` only holds the **abstract idea** (no body, ends with `;`). `FlightBooking` provides the **concrete implementation** (with `{ ... }`), so it is no longer abstract!
* **Doubt #3:** *"If an interface has 10 methods, must every implementing class implement all 10?"*
  * **Answer:** **Yes!** That is the entire purpose of signing the contract.
* **Doubt #4 (100 Classes Breaking on Interface Change):** *"Sir, if 100 classes implement an interface and we add 1 new method to the interface, we have to update all 100 classes. Isn't that a disadvantage?"*
  * **Answer:** If a mandatory business/government rule changes (e.g., government caps tax at ₹500), forcing all 100 classes to implement it gives you central control. **HOWEVER**, at the end of class the instructor praised this exact question and revealed it exposes the **core limitation of Java 7 interfaces: Lack of Backward Compatibility** (which will be solved tomorrow with **Java 8 `default` methods**!).
* **Doubt #5 (Can we downcast an interface reference?):**
  * **Answer:** **Yes!** Just like class downcasting, if `IDiscount d = new FlightBooking();`, downcasting `(FlightBooking) d` works because the actual Heap object is `FlightBooking`.
* **Doubt #6 (Can we overload abstract methods in an interface?):**
  * **Answer:** **Yes!** Straightforward—same method name with different parameter lists works normally in interfaces.
* **Doubt #7 (Post-Call Offline Doubt — Polymorphism):** *"Is `IDiscount d = new FlightBooking();` an example of polymorphism?"*
  * **Answer:** **Yes!** Calling `d.calculateDiscount(...)` behaves differently depending on whether `d` refers to `FlightBooking` or `BusBooking`.
* **Doubt #8 (Post-Call Offline Doubt — Root Super-Interface?):** *"Every class implicitly extends `Object`. Is there any root super-interface for all interfaces?"*
  * **Answer:** **No!** There is no root super-interface like `Object` because interfaces only contain declarations, not shared object implementation.

### ⚠️ Instructor's Stern Advice About Using AI During Live Class
* When a student tried writing a method body / Java 8 feature mid-lecture after checking AI side-by-side, the instructor strongly advised:
  > *"Side-by-side AI during live class is dangerous—it causes confusion and self-doubt! Focus on the screen while I explain, and practice only when I pause and give you practice time."*
* 💬 **Casual Chat:** During the 10-minute practice break, the instructor chatted casually with a student who had **2 years of IT Support experience** and planned to move to **Bangalore** after landing a developer offer (comparing Delhi vs. Bangalore opportunities and teasing him about asking yesterday whether relocating to Bangalore was compulsory).

---

## 🧠 7. Memory & Internal Working Diagram (Interface Reference + Constant Pool)

> 💡 **[Additional Explanation — Beyond Lecture]:** How the JVM handles interface constants (`static final`) and interface-based polymorphism in memory:

```mermaid
flowchart LR
    subgraph Metaspace["🏛️ Metaspace (Method Area)"]
        IConst["📜 IDiscount<br/>FLAT_DISCOUNT = 100<br/>(public static final — shared constant)"]
    end

    subgraph Stack["📚 Stack Memory (main)"]
        Ref1["IDiscount discount"]
        Ref2["IDiscount busDiscount"]
    end

    subgraph Heap["🗄️ Heap Memory (Actual Objects)"]
        Obj1["✈️ FlightBooking Object<br/>implements IDiscount<br/>vtable -> FlightBooking.calculateDiscount()"]
        Obj2["🚌 BusBooking Object<br/>implements IDiscount<br/>vtable -> BusBooking.calculateDiscount()"]
    end

    Ref1 --> Obj1
    Ref2 --> Obj2
    Obj2 -.->|"reads constant"| IConst

    style Metaspace fill:#dae8fc,stroke:#6c8ebf,color:#000
    style Stack fill:#e1d5e7,stroke:#9673a6,color:#000
    style Heap fill:#d5e8d4,stroke:#82b366,color:#000
```

---

## 🛠️ 8. Technical Nuances & Additional Explanations

> 💡 **[Additional Explanation — Beyond Lecture]:** Three interview-level nuances that complement Day 37's Java 7 fundamentals:

1. **No Root Super-Interface, YET You Can Call `Object` Methods on an Interface Reference!**
   * The instructor is 100% right that Java has **no root super-interface** like `Object`.
   * *Interview Twist:* Even so, `discount.toString()`, `discount.hashCode()`, and `discount.equals(...)` compile and run on an `IDiscount` reference! Why? Because the Java Language Specification (JLS §9.2) states that every interface implicitly declares public abstract methods corresponding to all `public` methods of `java.lang.Object`—since any concrete object implementing `IDiscount` at runtime *must* be a subclass of `Object`.
2. **Multiple Inheritance of Type:**
   * A Java class can only `extends` **one** class, but it can `implements` **multiple** interfaces (e.g., `class FlightBooking implements IDiscount, IRefundable`), and an interface can `extends` **multiple** interfaces (e.g., `interface ICombo extends IDiscount, ITaxable`).
3. **Compile-Time Constant Inlining:**
   * Because interface variables are `public static final`, primitive constants like `IDiscount.FLAT_DISCOUNT` are inlined by `javac` at compile time—another reason interfaces are never used to hold mutable state.

---

## 📊 9. Comparison Tables

### ⚖️ Class vs. Interface (Java 7 & Earlier)
| Feature | Class | Interface (Java 7 & Earlier) |
| :--- | :--- | :--- |
| **Purpose** | Blueprint for **Object** creation (`WHAT` + `HOW`) | Blueprint / Contract for **Classes** (`WHAT` only) |
| **Keyword** | `class` | `interface` |
| **Instantiation (`new`)** | Allowed (unless `abstract`) ✅ | **Not Allowed** ❌ |
| **Constructors** | Yes ✅ | **No** ❌ |
| **Method Modifiers** | `public`, `protected`, default, `private` | Implicitly **`public abstract`** only |
| **Variables** | Instance, static, final (any modifier) | Implicitly **`public static final`** (constants only) |
| **Root Parent** | `java.lang.Object` | **None** |
| **Multiple Inheritance** | Cannot `extends` multiple classes ❌ | Can `extends` / `implements` multiple interfaces ✅ |

### ⚖️ `extends` vs. `implements`
| Relationship | Keyword | Valid? |
| :--- | :--- | :--- |
| `Class` → `Class` | `extends` | ✅ Yes (single inheritance only) |
| `Class` → `Interface` | `implements` | ✅ Yes (multiple allowed) |
| `Interface` → `Interface` | `extends` | ✅ Yes (multiple allowed) |
| `Interface` → `Class` | `extends` / `implements` | ❌ **Not Allowed** |

---

## 🌍 10. Real-World Java Backend Project Examples

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **JDBC API (`java.sql.Connection`, `Statement`, `ResultSet`):**
   * Java defines the **interfaces** (the contract). MySQL, PostgreSQL, and Oracle write the **implementing classes**. Your Spring Boot app programs strictly against the interfaces!
2. **Spring Data JPA (`JpaRepository`):**
   * You write an interface `public interface OrderRepository extends JpaRepository<Order, Long>`—interface extending interface! Spring generates the concrete implementation at runtime.
3. **Java Collections Framework (`List`, `Set`, `Map`):**
   * `List` is the contract (`add`, `get`, `size`). `ArrayList` and `LinkedList` are different concrete implementations of *how* elements are stored.

---

## 🎤 11. Java Backend Interview Questions & Professional Answers

**Q1. What is an Interface in Java, and why do we need it?**
> **Professional Answer:** An interface is a contract that defines *what* behaviors a class must support without dictating *how* they are implemented. It enforces uniformity across large engineering teams, enables **loose coupling** and **runtime polymorphism**, and allows Java to achieve **multiple inheritance of type**.

**Q2. What are the default modifiers for methods and variables inside an interface (Java 7)?**
> **Professional Answer:** In Java 7 and earlier, all methods in an interface are implicitly **`public abstract`**, and all variables are implicitly **`public static final`** (constants), even if those keywords are omitted.

**Q3. Why can't we instantiate an interface or define a constructor inside it?**
> **Professional Answer:** An interface represents an incomplete abstract contract with no instance state (no instance variables) and no concrete method implementations (in Java 7). Because there are no instance fields to initialize and no complete object behavior to execute, constructors and `new InterfaceName()` instantiation are disallowed.

**Q4. Why can't an interface extend a class?**
> **Professional Answer:** A class can contain concrete implementations, mutable instance state, and constructors. Allowing an interface to extend a class would break the contract-only design of interfaces, introduce constructor-chaining conflicts (since interfaces lack constructors), and re-introduce the diamond problem of multiple state inheritance.

**Q5. Is there a root super-interface like `java.lang.Object`? If not, why can we call `toString()` on an interface reference?**
> **Professional Answer:** No, there is no root super-interface in Java. However, you can still call `Object`'s `public` methods (`toString()`, `equals()`, `hashCode()`) on an interface reference because the Java Language Specification implicitly adds their signatures to every interface, knowing that any concrete runtime object implementing the interface must inherit from `java.lang.Object`.

**Q6. What is the major limitation of Java 7 interfaces when evolving an API?**
> **Professional Answer:** **Lack of backward compatibility.** If you add a new abstract method to an existing interface implemented by 100 classes, all 100 classes immediately fail to compile until they implement the new method. Java 8 solved this by introducing **`default` methods**.

---

## 🏋️ 12. Practice Problems (Without Solutions)

1. **Discount Contract System:** Create `IDiscount` with a constant `MAX_DISCOUNT_CAP = 500` and abstract methods `int calculateDiscount(int amount)` and `void printTerms()`. Implement it in `FlightBooking`, `BusBooking`, and `HotelBooking`, and invoke all three polymorphically using an `IDiscount` reference.
2. **Interface Inheritance Chain:** Create `IBaseTax` (`double calculateGst(double amount)`), extend it with `IStateTax extends IBaseTax` (`double calculateStateCess(double amount)`), and implement `IStateTax` in a `KarnatakaBilling` class. Verify that all inherited abstract methods must be implemented.
3. **Method Overloading in Interface:** Create `INotification` with overloaded abstract methods `void send(String message)` and `void send(String message, String recipient)`. Implement it in `EmailNotification` and test both overloaded versions via an `INotification` reference.
4. **Compiler Rules Verification Lab:** Test and record the exact compiler errors for: (a) creating `new IDiscount()`, (b) declaring a `protected` method inside an interface, (c) trying to reassign an interface variable inside an implementing class, and (d) trying to make an interface `extend` a concrete class.

---

## ⚡ 13. Quick Revision Cheat Sheet

* 📜 **Interface (Java 7):** **100% abstract contract** → defines **WHAT** to do; implementing classes define **HOW** to do it.
* 🏷️ **Industry Naming:** Prefix with **`I`** (e.g., `IDiscount`, `IAccount`) to spot interfaces instantly.
* 🔑 **Implicit Modifiers (Java 7):**
  * **Methods** → `public abstract` (no body, ends with `;`).
  * **Variables** → `public static final` (**constants only**, `UPPER_CASE`).
* 🚫 **No Object / No Constructor:** Cannot write `new IDiscount()`. Use **interface reference = implementing class object** (`IDiscount d = new FlightBooking();`).
* 🔗 **Relationship Rules:**
  * `Class extends Class` ✅
  * `Class implements Interface` ✅
  * `Interface extends Interface` ✅
  * `Interface extends Class` ❌
* 🌟 **No Super-Interface:** Unlike classes (`Object`), interfaces have **no root super-interface**.
* 🔄 **Overloading & Downcasting:** Both **overloading abstract methods** inside an interface and **safe downcasting** an interface reference are valid!
* ⚠️ **Java 7 Limitation (Teaser for Day 38):** Adding a new method to an interface breaks all implementing classes (**no backward compatibility** → solved in **Java 8**!).

---

[← Previous](35-OOP-Revision-2-Day-36.md) · [Class index](README.md) · [Next →](37-Interfaces-2-Default-Methods-Day-38.md)
