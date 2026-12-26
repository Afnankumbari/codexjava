<a id="lesson-37"></a>

## 37 - Interfaces 2 - Default Methods - Day 38

[← Previous](36-Interfaces-1-Fundamentals-Day-37.md) · [Class index](README.md) · [Next →](38-Interfaces-from-Java-7-to-Java-9-Day-39.md)

**📖 What is a default method?**

A default method is an interface method with a body. Java has supported it since Java 8.

A class can use the given behavior or override it. If two unrelated interfaces supply conflicting defaults, the class must resolve the conflict.

**💡 Example** — A notification interface can give every sender a default `log()` method. An email sender can replace it with its own version.

# ☕ Java Backend Developer Class Notes — Day 38: Interfaces (Part 2 — Java 7 Limitation, Java 8 `default` Methods & Backward Compatibility)

> **📺 Lecture Source:** Interface 2 day 38
> **🎯 Phase 1 — Complete Chat Notes** *(Chronological coverage, zero timestamps, all code and diagrams verified directly from the lecture's visual frames and audio.)*

---

## 🧭 1. Opening Advice, Classroom Moments & `draw.io` Habit

* 🛠️ **Daily `draw.io` Practice Advice:** The instructor opened **`draw.io`** (`app.diagrams.net`) and reminded the batch:
  > *"Start using `draw.io` every day! Whatever thought comes in your mind, start creating diagrams—whether it's a wrong diagram or right diagram doesn't matter. When you attend interviews, these diagrams will help you. Just **5 to 10 minutes every day**."*
* 📋 **Casual Classroom Moments:**
  * Checked attendance for **Rohan (Rohan Choudhary)** at the start.
  * While mocking textbook examples, the instructor joked: *"You wrote `Class A`, `Class B`, `A extends B` — done, 'Java aa gaya'! Always practice with real-world examples like MakeMyTrip and IRCTC."*
  * While checking if the last bench understood `default` methods, he playfully invited a student: *"Bhojpuri mein bata sakte ho, koi dikkat nahi!"* ("You can explain it in Bhojpuri, no problem!").
  * At the end of class, the instructor announced a **35-minute online class test** (**40–45 questions**) shared via WhatsApp: offline students write just their name, while online/WFH students write **`Name (online)`**.

---

## 🚨 2. The Major Problem with Java 7 (and Earlier) Interfaces

### 🗺️ System Scenario Drawn on `draw.io`
Imagine **MakeMyTrip (MMT)** or **RedBus** built a booking module back in **2010** using a Java 7 interface `IBooking` with common methods (`book()`, `cancelBooking()`, `checkStatus()`, `search()`), implemented by **3 separate developer teams**:
* 🚌 `BusBooking`
* 🚆 `TrainBooking`
* ✈️ `FlightBooking`

```mermaid
flowchart TD
    IB["📜 IBooking (Java 7 — 2010)<br/>book(), cancelBooking(), checkStatus(), search()<br/>+ 💥 NEW in 2020: autoUpgrade()"]
    
    BB["🚌 BusBooking<br/>❌ Doesn't need autoUpgrade()<br/>Forced to write DUMMY empty method!"]
    TB["🚆 TrainBooking<br/>✅ Needs autoUpgrade()<br/>Writes 100 lines of IRCTC logic"]
    FB["✈️ FlightBooking<br/>❌ Doesn't need autoUpgrade()<br/>Forced to write DUMMY empty method!"]

    IB -->|100% Forced Contract| BB
    IB -->|100% Forced Contract| TB
    IB -->|100% Forced Contract| FB

    style IB fill:#dae8fc,stroke:#6c8ebf,stroke-width:2px,color:#000
    style BB fill:#fff2cc,stroke:#d6b656,stroke-width:2px,color:#000
    style TB fill:#f8cecc,stroke:#b85450,stroke-width:2px,color:#000
    style FB fill:#d5e8d4,stroke:#82b366,stroke-width:2px,color:#000
```

### 🚆 Real-World Feature Change (2020): IRCTC's `autoUpgrade()`
* **What is IRCTC Auto Upgrade?** When you book a **Sleeper Coach** ticket and select *"Consider for Auto Upgradation"*, if **AC coach seats** remain vacant when the chart is prepared (e.g., 20 AC seats vacant), the first 20 Sleeper passengers are **automatically upgraded to AC** at no extra cost.
* **What Happens When the Architect Adds `public void autoUpgrade();` to `IBooking` (Java 7)?**
  1. 💥 **Breaks the Entire System:** Because a Java 7 interface is a **100% strict contract**, `BusBooking`, `TrainBooking`, and `FlightBooking` all immediately fail to compile!
  2. 🗑️ **Forced Dummy Methods:** Only `TrainBooking` needs `autoUpgrade()`. `BusBooking` and `FlightBooking` do **not** have sleeper-to-AC auto-upgrade, yet they are forced to add **empty dummy methods** just to keep the compiler happy.
  3. 💸 **Wasted SDLC Release Cycle:** Even though `BusBooking` is releasing **zero new functionality**, the team must still:
     * Modify code → Compile → Build → Hand over to **QA/Testing Team** → Verify → Deploy to **Production**!
  4. ⏳ **Historical Context:** This pain point existed in Java from **Java 1.0 to Java 7** (~12–20 years!).

### 💡 Why Engineers Actually Love Interfaces (Instructor's Insight)
> *"Our biggest problem as engineers is we don't know **WHAT** to do ('Sir, karna kya hai pata nahi!'). When an architect hands you `IBooking`, you have full visibility of **what** parameters to take, **what** methods to write, and **what** to return—so you stay relaxed and focus 100% on **HOW** to write the logic."*

---

## 💻 3. Verifiable Java Implementation (Eclipse IDE)

> **📦 Package:** `com.kodewala.inf2` *(JavaSE-1.8)*

### 1️⃣ Domain Model POJOs: `Booking.java` & `SearchResult.java`
*(Created to answer Sourav's doubt that interface methods do NOT have to return `void`—they can return real domain objects!)*

```java
package com.kodewala.inf2;

import java.time.LocalDateTime;

public class Booking {
    private String bookingId;
    private String status;
    private String passengerName;
    private String source;
    private String destination;
    private LocalDateTime bookingDate;
    private LocalDateTime journeyDate;
    private double ticketPrice;
    private String paymentStatus;
    private String seatNumber;

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }

    public LocalDateTime getJourneyDate() { return journeyDate; }
    public void setJourneyDate(LocalDateTime journeyDate) { this.journeyDate = journeyDate; }

    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
}
```

```java
package com.kodewala.inf2;

public class SearchResult {
    // Attributes can be added as per search requirements
}
```

---

### 2️⃣ The Interface Evolved with Java 8 `default`: `IBooking.java`
```java
package com.kodewala.inf2;

/**
 * in 2010 - MMT
 */
public interface IBooking {

    // what to do.?
    public abstract Booking book();
    public abstract void cancelBooking();
    public abstract Booking checkStatus();
    SearchResult search(); // implicitly public abstract

    // optional -- 2020 (Java 8 default method!)
    public default void autoUpgrade() // to some of the classes
    {
        System.out.println("IBooking.autoUpgrade()...............");
    }
}
```
* **Line-by-Line Explanation:**
  * Lines 9–12: Four **mandatory abstract methods** defined in 2010 (notice `SearchResult search();` omits `public abstract`—Java adds them implicitly).
  * Lines 15–18: **`public default void autoUpgrade()`** added in 2020 using Java 8's **`default` keyword** + a method body `{ ... }`.
  * **Crucial Distinction:** Here `default` is a **keyword** (marking an optional interface method with a body), **NOT** the package-private `default` access modifier! The access modifier is still `public`.

---

### 3️⃣ Implementing Class #1 (Does NOT Need `autoUpgrade`): `BusBooking.java`
```java
package com.kodewala.inf2;

/**
 * This class is implementing IBooking interface and must implement all the abstract method of
 * IBooking interface.(100% contract)
 */
public class BusBooking implements IBooking {

    @Override
    public Booking book() {
        System.out.println("BusBooking.book()");
        return null;
    }

    @Override
    public void cancelBooking() {
        System.out.println("BusBooking.cancelBooking()");
    }

    @Override
    public Booking checkStatus() {
        Booking booking = new Booking();
        booking.setBookingId("MMTBB256");
        booking.setStatus("CONFIRMED");
        return booking;
    }

    @Override
    public SearchResult search() {
        SearchResult result = new SearchResult();
        return result;
    }
    // ✅ NO dummy autoUpgrade() needed! Compiles cleanly!
}
```

---

### 4️⃣ Implementing Class #2 (Overrides `autoUpgrade` with Custom Logic): `TrainBooking.java`
```java
package com.kodewala.inf2;

public class TrainBooking implements IBooking {

    @Override
    public Booking book() {
        System.out.println("TrainBooking.book()");
        Booking booking = new Booking();

        booking.setBookingId("BK101");
        booking.setStatus("CONFIRMED");
        booking.setPassengerName("Rahul Sharma");
        booking.setSource("Bengaluru");
        booking.setDestination("Chennai");
        booking.setTicketPrice(1500.00);
        booking.setPaymentStatus("PAID");
        booking.setSeatNumber("A12");
        return booking;
    }

    @Override
    public void cancelBooking() {
        // TODO Auto-generated method stub
    }

    @Override
    public Booking checkStatus() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public SearchResult search() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void autoUpgrade() {
        // code to do auto upgrade .. 100 lines
        System.out.println("TrainBooking.autoUpgrade()...............");
    }
}
```

---

### 5️⃣ Implementing Class #3 (Does NOT Need `autoUpgrade`): `FlightBooking.java`
```java
package com.kodewala.inf2;

public class FlightBooking implements IBooking {

    @Override
    public Booking book() {
        return null;
    }

    @Override
    public void cancelBooking() {
    }

    @Override
    public Booking checkStatus() {
        return null;
    }

    @Override
    public SearchResult search() {
        return null;
    }
    // ✅ NO dummy autoUpgrade() needed! Compiles cleanly!
}
```

---

### 6️⃣ Driver Class: `Driver.java`
```java
package com.kodewala.inf2;

public class Driver {
    public static void main(String[] args) {
        IBooking booking = new TrainBooking();
        booking.autoUpgrade();
    }
}
```

### 🖥️ Verified Console Output
```text
TrainBooking.autoUpgrade()...............
```

### 🔍 Dry Run & Execution Flow (Overridden vs. Non-Overridden `default` Method)
1. `IBooking booking = new TrainBooking();` → Interface reference `booking` points to a `TrainBooking` object on the Heap.
2. `booking.autoUpgrade();` → At compile time, `javac` finds `autoUpgrade()` in `IBooking`. At runtime, the JVM checks `TrainBooking` on the Heap, sees `TrainBooking` **overrode** `autoUpgrade()`, and executes **`TrainBooking.autoUpgrade()`** → prints `TrainBooking.autoUpgrade()...............`.
3. **What if we did `IBooking bus = new BusBooking(); bus.autoUpgrade();`?**
   * `BusBooking` did **not** override `autoUpgrade()`.
   * At runtime, the JVM falls back to **`IBooking`'s `default` implementation** → prints `IBooking.autoUpgrade()...............`!

---

## 🔄 4. Java 8 `default` Methods & Backward Compatibility

### 📖 Professional Interview Definition
> A **default method** is an interface method with a body. Since Java 8, a class can inherit that body or supply its own.

### 🌍 Instructor's Real-World Analogies for **Backward Compatibility**
1. **📱 Smartphone Software Update:** When you upgrade your phone's OS, new features arrive **without breaking** your existing features—both old and new features work together.
2. **💬 WhatsApp App Updates (Humorous Classroom Analogy):**
   * WhatsApp releases updates every 15 days.
   * Only **10%** of users (*"jo free hai, update ka hi wait kar rahe hain baithe baithe!"*) update within 10 minutes.
   * **90%** of users delay updating until WhatsApp warns *"Tonight this version will expire."*
   * During that whole month, WhatsApp's backend seamlessly supports **both older app versions and newer app versions** → that is **Backward Compatibility**!

### 🧠 Memory & Internal Dispatch Diagram (Java 8 Interface `default` Method)
```mermaid
flowchart LR
    subgraph Stack["📚 Stack Memory (main)"]
        R1["IBooking b1"]
        R2["IBooking b2"]
    end

    subgraph Heap["🗄️ Heap Memory"]
        O1["🚆 TrainBooking<br/>(Overrides autoUpgrade)"]
        O2["🚌 BusBooking<br/>(Does NOT override)"]
    end

    subgraph Metaspace["🏛️ Metaspace (Method Area)"]
        M1["TrainBooking.autoUpgrade()"]
        M2["IBooking.autoUpgrade()<br/>(default method body)"]
    end

    R1 --> O1
    R2 --> O2
    O1 -.->|"b1.autoUpgrade()"| M1
    O2 -.->|"b2.autoUpgrade() fallback"| M2

    style Stack fill:#e1d5e7,stroke:#9673a6,color:#000
    style Heap fill:#d5e8d4,stroke:#82b366,color:#000
    style Metaspace fill:#dae8fc,stroke:#6c8ebf,color:#000
```

---

## 🙋 5. Student Doubts & Instructor Answers

* **Doubt #1 (Sourav):** *"Sir, is `void` mandatory in interface methods?"*
  * **Answer:** **No!** Return types can be anything (`Booking`, `SearchResult`, `String`, `int`, etc.). If every method returned `void`, how would you do real business? `void` was only used initially to save class time.
* **Doubt #2:** *"Is forcing all classes to implement new methods a feature of Java 7?"*
  * **Answer:** Not a "feature of Java 7"—it's simply how interfaces worked **from Java 1.0 up through Java 7**. Java 8 solved it with `default` methods.
* **Doubt #3:** *"Is a `default` (optional) method an abstract method?"*
  * **Answer:** **No!** Anything with curly braces `{ ... }` (a method body) is **not** abstract.
* **Doubt #4:** *"Does the industry actually use `default` methods in real projects?"*
  * **Answer:** **Yes!** Very commonly used (and frequently asked as a **scenario-based interview question**).
* **Doubt #5 (Offline student):** *"Before `default`, couldn't we just add `autoUpgrade()` directly in individual classes without adding it to `IBooking`?"*
  * **Answer:** Technically you *could*, but imagine **50 classes** where 20 need `autoUpgrade()` and 30 don't—adding it independently in 20 classes destroys uniformity and breaks polymorphic calls via `IBooking`.
* **Doubt #6 (Offline student):** *"Couldn't we create a new sub-interface extending `IBooking` and implement it only in `TrainBooking`?"*
  * **Answer:** Yes—that *was* a workaround for 15 years. However, if you later need 5 different optional methods across various subsets of classes, you would end up creating **5+ extra sub-interfaces**, causing **interface explosion** and high complexity.
* **Doubt #7 (Offline student):** *"Do we have to write logic inside a `default` method?"*
  * **Answer:** If `IBooking` has reusable fallback logic, write it inside `{ ... }`. Otherwise, you can leave the body empty (or throw/log a default message) and let interested classes override it.
* **Doubt #8:** *"If our company's legacy app runs on Java 7, can we just jump to Java 8 to use `default`?"*
  * **Answer:** Not that easy—JVM upgrades are a **management/architecture decision** because Java 8 changes many things. If your company stays on Java 7, you have to live with the empty-method or sub-interface workarounds.
* **Doubt #9:** *"How did Java creators know the industry needed `default` methods?"*
  * **Answer:** Sun Microsystems / Oracle continuously collect feedback from the global **Java Community** (via JCP / JEPs). Backward compatibility in interfaces was a huge industry-wide request.
* **Doubt #10:** *"If a subclass (`BusBooking`) does NOT override a `default` method and we call `autoUpgrade()` on it, does it execute `IBooking`'s `default` method?"*
  * **Answer:** **Yes!** It automatically inherits and runs the interface's `default` method.
* **Doubt #11 (Sourav Kumar Das):** *"Sir, are Interface and API (Application Programming Interface) both the same?"*
  * **Instructor** *(chuckling: "Inka mudda ye hai — both are same or not!")*: **They are different!**
    * A **Java `interface`** is a language-level contract used **within** your Java system.
    * An **API (Application Programming Interface)** is a general contract/boundary exposed **outside** your system (e.g., REST APIs) so external systems can talk to your application.

---

## 🛠️ 6. Technical Corrections & Additional Explanations

> 💡 **[Additional Explanation — Beyond Lecture]:** Two super important technical details for Java Backend interviews:

1. **How to Call an Interface's `default` Method from an Overriding Class (`InterfaceName.super.method()`):**
   * *What happened in lecture:* Inside `TrainBooking.autoUpgrade()`, the instructor tried typing `super.` (which only showed `Object` methods), then typed `this.autoUpgrade();` while explaining how to call the interface's default version.
   * *Correction:*
     * `this.autoUpgrade();` inside `autoUpgrade()` calls **itself recursively** and will crash with a **`StackOverflowError`**!
     * `super.autoUpgrade();` does **not** compile because `super` refers to the superclass (`Object`), not the interface.
     * ✅ **Exact Java 8+ Syntax:** Use **`IBooking.super.autoUpgrade();`**!
       ```java
       @Override
       public void autoUpgrade() {
           IBooking.super.autoUpgrade(); // ✅ Calls IBooking's default method safely!
           System.out.println("TrainBooking custom autoUpgrade logic...");
       }
       ```
2. **The Diamond Problem with Java 8 `default` Methods (Favorite Interview Follow-Up!):**
   * What if a class implements **two interfaces** (`InterfaceA` and `InterfaceB`) that **both** define `default void autoUpgrade()`?
   * **Result:** **Compile-Time Error!** Java forces the implementing class to **override `autoUpgrade()`** and explicitly resolve the conflict (e.g., by calling `InterfaceA.super.autoUpgrade();` or writing its own logic).

---

## 📊 7. Comparison Tables

### ⚖️ Java 7 Interface vs. Java 8 Interface
| Feature | Java 7 (and Earlier) | Java 8 |
| :--- | :--- | :--- |
| **Abstract Methods** | Allowed (100% of methods) ✅ | Allowed ✅ |
| **Concrete `default` Methods** | Not Allowed ❌ | Allowed (`default` keyword + body) ✅ |
| **Adding a New Method Later** | **Breaks all implementing classes** 💥 | **Backward Compatible** (optional via `default`) ✅ |
| **Empty Dummy Methods Needed?** | Yes, for classes that don't need the feature | No! Only interested classes override it |
| **`static` Utility Methods** | Not Allowed ❌ | Allowed ✅ *(teaser mentioned in lecture)* |

### ⚖️ `default` Access Modifier vs. `default` Keyword in Interface
| Aspect | `default` Access Modifier (Package-Private) | `default` Keyword in Interface (Java 8) |
| :--- | :--- | :--- |
| **Syntax** | **No keyword written** (e.g., `void test()`) | Explicit **`default` keyword** (`public default void test()`) |
| **Visibility** | Same package only | Always **`public`** |
| **Where Used** | Classes, fields, methods, constructors | **Interfaces only** |
| **Purpose** | Restrict access to the same package | Provide an optional concrete method for backward compatibility |

### ⚖️ Java `interface` vs. API (Application Programming Interface)
| Aspect | Java `interface` | API (e.g., REST API / Library API) |
| :--- | :--- | :--- |
| **Scope** | **Internal** to a Java codebase/JVM | **External** boundary exposed to other apps/clients |
| **What It Is** | A Java language construct (`public interface IBooking`) | A general communication contract (HTTP endpoints, SDKs, etc.) |
| **Example** | `List`, `IBooking`, `Comparable` | IRCTC REST API, Stripe Payment API, Google Maps API |

---

## 🌍 8. Real-World Java Backend Project Examples

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **Java 8 Collections API (`Collection.stream()`, `Iterable.forEach()`, `List.sort()`):**
   * **This is the #1 reason Java 8 invented `default` methods!** Java wanted to add `.stream()` and `.forEach()` to `Collection` and `Iterable`. If those had been abstract methods, **millions of custom collection classes worldwide** (Hibernate, Apache Commons, Guava, enterprise apps) would have broken overnight! Making them `default` methods preserved 100% backward compatibility.
2. **Spring Framework (`WebMvcConfigurer`):**
   * Before Java 8, Spring provided `WebMvcConfigurerAdapter` (a class with empty dummy methods). In Spring 5 (Java 8+), `WebMvcConfigurer` converted all its methods to **`default` methods**, making `WebMvcConfigurerAdapter` obsolete—you simply implement `WebMvcConfigurer` and override only the 1 or 2 hooks you actually need!

---

## 🎤 9. Java Backend Interview Questions & Professional Answers

**Q1. Scenario: You have a `PaymentGateway` interface implemented by 30 classes in production. A new feature (`refundInstant()`) is needed by only 5 classes without disturbing the other 25. How do you design this?**
> **Professional Answer:** I would add `refundInstant()` as a **Java 8 `default` method** in the `PaymentGateway` interface (providing a safe default implementation or throwing `UnsupportedOperationException`). The 5 classes that support instant refunds can `@Override` it, while the other 25 classes remain completely untouched—preserving **backward compatibility** and avoiding unnecessary builds and QA regression cycles.

**Q2. What is Backward Compatibility, and how do Java 8 `default` methods achieve it?**
> **Professional Answer:** Backward compatibility means new changes or versions work seamlessly without breaking existing clients or implementations. Java 8 `default` methods allow interfaces to evolve by supplying a default method body, so existing implementing classes compiled against older versions of the interface continue to compile and run without requiring changes.

**Q3. Is a `default` method in an interface package-private (`default` access modifier)?**
> **Professional Answer:** No. In an interface, `default` is a **keyword** showing an optional concrete method, not an access modifier. Just like abstract interface methods, `default` methods are always implicitly **`public`**.

**Q4. What happens if a class implements two interfaces that both have a `default` method with the exact same signature?**
> **Professional Answer:** The compiler throws a **compile-time error** due to ambiguity (the Diamond Problem). The implementing class must explicitly override the conflicting method and either write its own implementation or delegate to a specific interface using **`InterfaceName.super.methodName()`**.

**Q5. Can a `default` method in an interface override `java.lang.Object` methods like `equals()` or `hashCode()`?**
> **Professional Answer:** No—Java explicitly forbids interfaces from providing `default` implementations for `Object` methods (`equals`, `hashCode`, `toString`), because class inheritance always takes priority over interface default methods and doing so would violate `Object`'s universal contract.

---

## 🏋️ 10. Practice Problems (Without Solutions)

1. **MakeMyTrip `IBooking` Lab:** Recreate `IBooking`, `Booking`, `SearchResult`, `BusBooking`, `TrainBooking`, and `FlightBooking`. First add `autoUpgrade()` as an **abstract** method to observe all 3 classes breaking, then convert it to a Java 8 **`default`** method and verify that only `TrainBooking` needs to override it.
2. **Calling Parent `default` Method:** Inside `TrainBooking.autoUpgrade()`, call `IBooking`'s default `autoUpgrade()` using `IBooking.super.autoUpgrade();` before executing `TrainBooking`'s custom print statement. Also call `autoUpgrade()` on a `BusBooking` object and observe the output.
3. **Diamond Problem Resolution:** Create two interfaces `ICoupon` and `ILoyalty` that both declare `default double applyOffer(double price)`. Implement both in a `CheckoutService` class, observe the compiler error, and resolve it cleanly using `InterfaceName.super.applyOffer(price)`.
4. **Java 8 `List.forEach()` Exploration:** Open the JDK source code of `java.lang.Iterable` and `java.util.Collection` in Eclipse (`Ctrl + Click`) and inspect how Oracle itself uses `default` methods for `forEach()` and `stream()`.

---

## ⚡ 11. Quick Revision Cheat Sheet

* 🚨 **Java 7 Interface Problem:** 100% strict contract → adding 1 new method breaks **all** implementing classes → forces **dummy empty methods** + wasted build/QA/deploy cycles (**no backward compatibility**).
* ✅ **Java 8 Solution (`default` Method):** `public default void autoUpgrade() { ... }` → makes the method **optional** for implementing classes!
* 🔑 **Keyword ≠ Access Modifier:** In interfaces, `default` is a **keyword** (optional method with body); visibility is still **`public`**.
* 🔄 **Dispatch Rule:** Overriding class runs its own method; non-overriding class automatically inherits and runs the **interface's `default` method**.
* 📞 **Calling Interface `default` from Subclass:** Always use **`InterfaceName.super.methodName();`** (NOT `super.` and NOT `this.`).
* 💎 **Diamond Conflict:** 2 interfaces with the same `default` method → compile-time error → must override in implementing class.
* 🌍 **Backward Compatibility:** New features work without breaking old implementations (like WhatsApp backend or Java 8 `Collection.stream()`).
* 🆚 **Java `interface` vs. API:** Java `interface` = internal code contract; API = external interface exposed outside the system.

---

[← Previous](36-Interfaces-1-Fundamentals-Day-37.md) · [Class index](README.md) · [Next →](38-Interfaces-from-Java-7-to-Java-9-Day-39.md)
