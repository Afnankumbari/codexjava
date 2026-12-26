<a id="lesson-30"></a>

## 30 - Abstraction - Day 31

[← Previous](29-Deep-Dive-into-Inheritance-Day-30.md) · [Class index](README.md) · [Next →](31-Method-Overriding-and-Overloading-Day-32.md)

**📖 What is abstraction?**

Abstraction shows what an operation does and hides details the caller does not need.

An **abstract class** can contain shared code and methods whose bodies a child class supplies.

**💡 Example** — A checkout calls `pay(amount)`. Each payment service decides how to process the payment.

# ☕ Abstraction day 31


> **Supplementary study guide • Java 21**  
> The video title and duration were visible. Captions were unavailable and the preview text was unreadable. The explanations, diagrams, questions and programs below are independent practice material. They do not establish what the instructor said or typed.

## 1. 🎯 What is abstraction?

**Interview answer.** Abstraction is the process of exposing the essential operations of a system while keeping implementation details behind a well-defined contract.

It lets callers use an operation without depending on the steps used to perform it.

Imagine a shopping app calling `delivery.quote(3)`.

The app needs to know that the input is a distance in kilometres and the result is a price in rupees.

It should also know what happens for an invalid distance.

It does not need to know how each courier calculates its price.

| Part | In the example |
|---|---|
| Caller | Shopping cart |
| Contract | Accept a non-negative distance and return a delivery price |
| Implementation | Calculate a base charge plus a distance charge |
| Replaceable detail | A second courier might use a flat rate |

**Connection to Day 30.** Inheritance answers “What kind of object is this?” Abstraction asks “What does the caller need to know?” Polymorphism lets the same call execute different implementations.

## 2. 🟢 Start with an ordinary class

### Program 1 • A delivery quote

```java
class QuoteDemo {
    public static void main(String[] args) {
        Courier delivery = new Courier();
        System.out.println(delivery.quote(3));
    }
}
class Courier {
    public int quote(int km) {
        if (km < 0) throw new IllegalArgumentException("Negative distance");
        return 20 + 5 * km;
    }
}
```

**Output**

```text
35
```

1. `new Courier()` creates an object. The variable stores its reference.
2. The caller passes 3 to the public method.
3. The guard rejects negative values. Zero is valid.
4. Multiplication runs first. The calculation is 20 + 15 = 35.
5. The method returns the price and the caller prints it.

**Interview tip.** Abstraction is a design principle.

Even a concrete class can expose a useful operation while hiding its algorithm.

The keyword `abstract` is one Java tool for expressing incomplete implementations.

## 3. 🔵 Abstract class and abstract method

**Abstract class.** A class declared with `abstract` that cannot be instantiated directly.

It can define shared fields, constructors and implemented methods, and can need subclasses to implement particular operations.

**Abstract method.** A method declaration that specifies an operation without providing a body. A concrete subclass needs an implementation for every abstract method that remains unresolved.

**Concrete method.** A method that supplies an implementation. It can call an abstract method on the current object.

### Program 2 • Share validation, vary the pricing rule

```java
class DeliveryDemo {
    public static void main(String[] args) {
        Delivery[] options = {new Standard(), new Express()};
        for (Delivery d : options) {
            System.out.println(d.name() + " = " + d.quote(3));
        }
    }
}
abstract class Delivery {
    private final String name;
    protected Delivery(String name) {
        this.name = name;
    }
    public String name() { return name; }
    public final int quote(int km) {
        if (km < 0) throw new IllegalArgumentException("Negative distance");
        return price(km);
    }
    protected abstract int price(int km);
}
class Standard extends Delivery {
    Standard() { super("Standard"); }
    @Override protected int price(int km) { return 20 + 5 * km; }
}
class Express extends Delivery {
    Express() { super("Express"); }
    @Override protected int price(int km) { return 40 + 8 * km; }
}
```

**Output**

```text
Standard = 35
Express = 64
```

### Read the important lines

| Code | Why it matters |
|---|---|
| `Delivery[]` | The array holds references to different implementations of the same type. |
| `private final String name` | Each object has its own name, assigned once during construction. |
| `super("Standard")` | Calls the parent constructor to initialize the current object. |
| `this.name = name` | The left side is the field and the right side is the parameter. |
| `final int quote` | Children cannot replace the shared validation workflow. |
| `abstract int price(int km)` | The parent specifies the required operation. The semicolon ends a declaration without a body. |
| `@Override` | Asks the compiler to check that the method implements or overrides a matching declaration. |
| `return price(km)` | The runtime object selects the pricing method. |

```mermaid
flowchart TD
    A["Cart calls quote"] --> B{"Negative distance?"}
    B -->|Yes| C["Throw exception"]
    B -->|No| D{"Actual object"}
    D -->|Standard| E["20 + 5 × km"]
    D -->|Express| F["40 + 8 × km"]
    E --> G["Return price"]
    F --> G
    style C fill:#fee2e2,color:#7f1d1d
    style G fill:#dcfce7,color:#14532d
```

### Dry run

| Distance | Standard | Express | Reason |
|---|---:|---:|---|
| 0 | 20 | 40 | Only the base charge applies |
| 3 | 35 | 64 | Add 15 or 24 to the base charge |
| −1 | Exception | Exception | Validation runs before either calculation |

This design is an example of the **Template Method pattern**.

The parent fixes the steps of an operation and lets children implement a particular step.

The parent can make one method final and another abstract because they have different responsibilities.

## 4. 🧠 Why does an abstract class need a constructor?

### Program 3 • Trace initialization and method dispatch

```java
class ConstructorDemo {
    public static void main(String[] args) {
        Account a = new Savings("A101");
        a.show();
    }
}
abstract class Account {
    private final String id;
    Account(String id) {
        this.id = id;
        System.out.println("Account initialized");
    }
    abstract String type();
    void show() { System.out.println(id + " " + type()); }
}
class Savings extends Account {
    Savings(String id) {
        super(id);
        System.out.println("Savings initialized");
    }
    @Override String type() { return "Savings"; }
}
```

**Output**

```text
Account initialized
Savings initialized
A101 Savings
```

```mermaid
flowchart LR
    A["main • reference a"] --> S["One Savings object"]
    S --> I["Account field id = A101"]
    S -.-> M["Savings.type()"]
    style S fill:#dbeafe,color:#172554
```

- The declared type is `Account`. The runtime object is `Savings`.
- The child passes the identifier to the parent. The parent initializes its field before the child prints its message.
- There is one account object. Calling the parent constructor does not create another account.
- The inherited `show()` method reads the private field and calls the overridden `type()`.
- **Pitfall.** Calling an overridable method from a parent constructor can expose child fields before their initializers run. Here `show()` runs after construction.

## 5. 🟣 Can a child leave work unfinished?

### Program 4 • An abstract intermediate class

```java
class ReportDemo {
    public static void main(String[] args) {
        Report r = new SalesReport();
        r.print();
    }
}
abstract class Report {
    abstract String title();
    abstract int total();
    void print() { System.out.println(title() + " " + total()); }
}
abstract class MonthlyReport extends Report {
    @Override String title() { return "Monthly sales"; }
}
class SalesReport extends MonthlyReport {
    @Override int total() { return 120 + 80; }
}
```

**Output**

```text
Monthly sales 200
```

The first class needs two methods.

The middle class implements one and remains abstract.

The final concrete class implements the remaining method and inherits the title.

The call to `print()` uses both implementations.

**Try changing it.** Remove `abstract` from `MonthlyReport`. The compiler checks that class independently, even though `SalesReport` implements the missing method later.

## 6. 🟠 How interfaces support abstraction

**Interface.** A Java reference type that defines a contract implemented by classes. A class can implement several interfaces. Interfaces can also declare default, static and private methods.

### Program 5 • Replace the notification channel

```java
class CheckoutDemo {
    public static void main(String[] args) {
        new Checkout(new Email()).confirm("O101");
        new Checkout(new Sms()).confirm("O102");
    }
}
interface Notifier {
    void send(String message);
}
class Email implements Notifier {
    @Override public void send(String message) {
        System.out.println("Email | " + message);
    }
}
class Sms implements Notifier {
    @Override public void send(String message) {
        System.out.println("SMS | " + message);
    }
}
class Checkout {
    private final Notifier notifier;
    Checkout(Notifier notifier) { this.notifier = notifier; }
    void confirm(String id) { notifier.send("Confirmed " + id); }
}
```

**Output**

```text
Email | Confirmed O101
SMS | Confirmed O102
```

**Execution flow.** The first checkout receives an email implementation.

Its constructor stores the reference.

The confirmation method builds a message and delegates delivery.

The second checkout runs the same code with SMS.

These examples print locally.

**Backend connection.** Supplying a dependency through a constructor is called **constructor injection**.

This is useful in Spring applications and works in plain Java too. A test can supply a fake notifier without changing checkout logic.

| Question | Abstract class | Interface |
|---|---|---|
| Can I create it directly? | No | No |
| Can it have constructors? | Yes | No |
| Can it store per-object fields? | Yes | No, interface fields are public static final |
| Can it contain implemented methods? | Yes | Yes, including default methods |
| How many can a class use directly? | One direct superclass | Multiple interfaces |
| Typical choice | Related types share state or a workflow | Different types need a common capability |

## 7. 🧩 Abstraction versus encapsulation

**Encapsulation** groups state with the operations that manage it and controls access to preserve valid state.

### Program 6 • Protect a balance while exposing a simple operation

```java
class WalletDemo {
    public static void main(String[] args) {
        Wallet w = new Wallet();
        for (int amount : new int[]{60, 50, -10, 40}) {
            System.out.println(amount + " " + w.spend(amount) + " " + w.balance());
        }
    }
}
class Wallet {
    private int remaining = 100;
    boolean spend(int amount) {
        if (amount <= 0 || amount > remaining) return false;
        remaining -= amount;
        return true;
    }
    int balance() { return remaining; }
}
```

**Output**

```text
60 true 40
50 false 40
-10 false 40
40 true 0
```

| Request | Before | Decision | After |
|---:|---:|---|---:|
| 60 | 100 | Accepted | 40 |
| 50 | 40 | Insufficient funds | 40 |
| −10 | 40 | Invalid amount | 40 |
| 40 | 40 | Exact balance allowed | 0 |

**Abstraction** gives the caller a meaningful operation, `spend(amount)`. **Encapsulation** keeps the balance private and prevents uncontrolled updates.

Java evaluates the print expression from left to right, so `balance()` reads the result after the attempt.

## 8. 🧪 Compiler lab

Compile each file in `compiler-lab` separately. Predict the error before reading `diagnostics.txt`.

| File | Problem | Fix |
|---|---|---|
| Lab1 | Directly creating an abstract class | Instantiate a concrete subclass. |
| Lab2 | A concrete class leaves a required method unresolved | Implement the method or declare the class abstract. |
| Lab3 | An abstract method is also final | Remove final to permit overriding, or provide a final concrete method. |
| Lab4 | An interface implementation reduces public access | Declare the implementation public. |

## 9. 🎤 Interview questions

**Can an abstract class have zero abstract methods?**  
Yes. A designer may want a shared base with complete methods while preventing direct construction.

**Can a class contain an abstract method without being abstract?**  
An ordinary class declaring an abstract method must be abstract. A concrete subclass must have implementations for all unresolved abstract methods.

**Can a method be private and abstract?**  
No. A private method cannot be overridden by a subclass. An abstract method needs implementation through overriding.

**Can an abstract method be static?**  
No. Static methods belong to the class and are hidden rather than overridden. An abstract class can still have concrete static methods.

**Can a constructor be abstract?**  
No. Constructors initialize objects and are never overridden. An abstract class can have overloaded constructors.

**Does an abstract reference create an abstract object?**  
No. In `Account a = new Savings("A101")`, the reference limits the operations available at compile time. The actual instance is a concrete Savings object.

**Is an interface always 100% abstraction?**  
Avoid percentages. Modern interfaces can provide implementations. Explain which operations form the contract and which implementation decisions remain with the implementing classes.

**When would you choose an abstract class?**  
When related types need common state or a shared workflow. In the delivery example all options use the same validation and each supplies its pricing algorithm.

## 10. ✍️ Practice and revision

1. Add a pickup option to Program 2. Return zero for every valid distance. Check that negative input still fails.
2. Add a push notifier to Program 5. Keep the checkout class unchanged.
3. Change the wallet guard from `>` to `>=`. Predict why the last transaction now fails.

**Answer check.** Pickup should extend Delivery, pass its name to the parent and override price.

Push should implement Notifier with a public send method.

The modified wallet rejects a request equal to the balance and leaves 40.

**Run the examples** from the ZIP’s `src` directory using JDK 21.

```sh
javac *.java
java DeliveryDemo
java ConstructorDemo
java CheckoutDemo
```

In Eclipse, import only the files under `src` into a Java project. Run the class containing `main` and compare with the matching output in `expected`.

[Java 21 • Abstract classes](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.1.1) · [Abstract methods](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.3.1) · [Interfaces](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html)

---

[← Previous](29-Deep-Dive-into-Inheritance-Day-30.md) · [Class index](README.md) · [Next →](31-Method-Overriding-and-Overloading-Day-32.md)
