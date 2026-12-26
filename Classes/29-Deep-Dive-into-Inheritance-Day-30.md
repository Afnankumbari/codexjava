<a id="lesson-29"></a>

## 29 - Deep Dive into Inheritance - Day 30

[← Previous](28-Understanding-Inheritance-Day-29.md) · [Class index](README.md) · [Next →](30-Abstraction-Day-31.md)

**📖 How is a child object created?**

Creating a child object also initializes its parent part. Constructors themselves are not inherited.

If a constructor has no explicit constructor call, Java normally adds `super()`. The parent must have an accessible matching constructor.

**💡 Example** — If `Person` only has `Person(String name)`, the child can use `super(name)` to pass the required value.

# ☕ Deep Dive into Inheritance day 30

**Core Java • OOP • Interview preparation**

**Start with Sir’s last question.** A method returns `Hello`.

Two subclasses change its answer to `Hi` and `Bye`.

If a fourth class could extend both, which answer should it inherit?

Keep that question in mind as you work through the bank example.

[Reuse and coupling](#lesson-29-reuse) · [Overriding](#lesson-29-override) · [Memory](#lesson-29-memory) · [IS-A and HAS-A](#lesson-29-design) · [Types](#lesson-29-types) · [Diamond problem](#lesson-29-diamond) · [Class task](#lesson-29-task) · [Interview revision](#lesson-29-revision)

> **Source and code.** These notes follow the available YouTube captions from the opening discussion through the final recap. I checked screen previews, including the editor and the crossed-out inheritance diagram. Full playback stalled and the editor text was too small to verify line by line. The programs are runnable reconstructions or labelled extra practice. Screen-only details may be missing. The outputs come from running the examples on Java 21. Classroom conversations are paraphrased.

<a id="lesson-29-reuse"></a>
## 1. 🟢 Why would a company use inheritance?

**Sir asked what a company gains from reusing code.** A student answered that developers avoid writing the same logic repeatedly.

Sir then connected that answer to the customer. A company wants to deliver a feature quickly, maintain quality and keep the customer’s trust.

Reusing an existing, tested implementation can save development and testing effort.

You still test how the new class uses it.

**The bottle example.** If you need water, you can refill a bottle you already have.

Manufacturing another bottle every time would waste effort.

In the same way, an account type can use an existing account-opening method.

| Interview term | Answer you can say aloud |
|---|---|
| **Inheritance** | Inheritance is an OOP mechanism in which a subclass derives from a superclass, inherits eligible members and can add or specialize behaviour. In Java a class uses `extends` to name its direct superclass. |
| **Superclass** | The more general class that defines common state or behaviour, such as `Account`. |
| **Subclass** | A more specific type that can be used where its parent type is expected, such as `SavingAccount`. |
| **Code reuse** | Using an existing implementation for another requirement without duplicating its logic. |
| **Contract** | What callers can rely on, including accepted inputs, results, side effects and failure conditions. |
| **Tight coupling** | A dependency so strong that a change in one component can force changes or alter behaviour in several others. |

### The bank hierarchy Sir drew

Read each upward arrow as **extends**. The account categories are a classroom model. A real bank might represent a pension benefit as a separate feature.

```mermaid
flowchart BT
    P["PensionAccount"] --> S["SeniorCitizenAccount"]
    S --> V["SavingAccount"]
    V --> A["Account"]
    A --> O["Object"]
    style A fill:#dbeafe,color:#172554
    style P fill:#dcfce7,color:#14532d
```

- `SavingAccount` can use eligible members of `Account`.
- `SeniorCitizenAccount` can use behaviour acquired through `SavingAccount`.
- `PensionAccount` can be affected by a change three levels above it.
- `Object` is the root of this Java class hierarchy.

**Student’s observation.** If something goes wrong in `Account`, all three descendants could be affected. Sir sharpened the answer. Even a **correct change** for the parent can be wrong for one child.

| Sir’s two disadvantages | What to explain in an interview |
|---|---|
| **Tight coupling** | Changing a required parameter can break callers and overrides. Changing a method body can silently change inherited behaviour. |
| **“Heavy loading”** | A deep chain involves superclass setup and construction. Explain which work happens once and which happens for each object. The phrase is classroom shorthand. |

💬 **Classroom aside.** When someone suggested “complexity”, Sir joked that confusion might be the learner’s problem. He compared inheritance to a phone with desirable features and a high price, then joked about what scammers might assume about iPhone owners. The takeaway was to name a concrete cost along with the benefit.

<a id="lesson-29-override"></a>
## 2. 🔵 Reuse the method or change it?

**Method overriding** means a subclass supplies its own implementation of an inherited instance method with an override-compatible signature and return type.

For an ordinary overridden instance call, the runtime object decides which implementation executes.

Sir compared it to a parent suggesting Android and a child choosing an iPhone, adding some money and buying a second-hand one.

The friend who knows it is second-hand promptly tells everyone.

In the code, the child can choose different behaviour while keeping the same operation available.

### Program 1 · Call the senior citizen method

The class started with `openAccount`, discussed `String userId` and then added `String email`.

Here is the two-argument version.

Sir used **X** for the common work and **X + 1** for different work.

These are labels for behaviour.

```java
class AccountDriver {
    public static void main(String[] args) {
        SavingAccount saving = new SavingAccount();
        saving.openAccount("U1", "one@example.com");

        SeniorCitizenAccount senior = new SeniorCitizenAccount();
        senior.openAccount("U2", "two@example.com");

        Account pension = new PensionAccount();
        pension.openAccount("U3", "three@example.com");
    }
}
class Account {
    public void openAccount(String userId, String email) {
        System.out.println("X | " + userId + " | " + email);
    }
}
class SavingAccount extends Account { }
class SeniorCitizenAccount extends SavingAccount {
    @Override
    public void openAccount(String userId, String email) {
        super.openAccount(userId, email);
        System.out.println("Extra senior check | " + userId);
    }
}
class PensionAccount extends SeniorCitizenAccount { }
```

**Output**

```text
X | U1 | one@example.com
X | U2 | two@example.com
Extra senior check | U2
X | U3 | three@example.com
Extra senior check | U3
```

**Read the program in execution order**

1. `new SavingAccount()` creates the first object. Its class declares no opening method, so `saving.openAccount(...)` runs `Account`’s implementation.
2. `new SeniorCitizenAccount()` creates a different object. Its override receives both strings.
3. `super.openAccount(...)` starts the method search at `SavingAccount`. That class inherits the implementation from `Account`.
4. After the common work returns, the extra print runs. Calling `super` is a choice. Remove that line to replace the common work entirely.
5. `Account pension` declares the reference type. `new PensionAccount()` supplies the actual object.
6. `PensionAccount` has no override of its own. The nearest override is in `SeniorCitizenAccount`, so the last call prints two lines.

| Call | First implementation entered | Lines printed |
|---|---|---|
| `saving.openAccount` | `Account` | Common work |
| `senior.openAccount` | `SeniorCitizenAccount` | Common work, extra check |
| `pension.openAccount` | `SeniorCitizenAccount` | Common work, extra check |

**Student doubt — How do I choose the senior citizen function? Do I have to pass both arguments?** Sir suggested creating a senior citizen object and calling the function on it. Yes, the shown version needs two strings. The reference type controls which signatures the compiler accepts. The runtime object selects the override.

### What changed when email became compulsory?

Sir imagined an old application receiving a new requirement to collect email. The RBI reference was hypothetical.

| Change | Consequence | Repair |
|---|---|---|
| Replace `openAccount(String)` with `openAccount(String, String)` | Old one-argument calls fail if no matching method remains. | Supply the email and update the affected calls. |
| Leave an old one-argument override with `@Override` | It no longer overrides the replaced declaration. | Match the two parameters and update any `super` call. |
| Leave an empty subclass | It simply inherits the new accessible declaration. | Check its callers. The empty class may need no edit. |
| Change only the body of X | Code can compile while the result changes. | Test each subtype, including overrides that call `super`. |

**Practice tip from Sir.** Spend five to seven minutes actually changing the signature.

Look at the errors in the parent, children and driver separately.

Then change only the body and see which tests fail.

### Program 2 · Why keep `@Override`?

**`@Override`** asks the compiler to verify that a method overrides or implements a suitable method. The annotation is optional. Java enforces overriding rules even when it is absent.

```java
class TypoDemo {
    public static void main(String[] args) {
        Branch b = new Branch();
        b.openAccount("U1");
        b.openAcount("U1");
        b.openAccount("U1", "one@example.com");
    }
}
class Bank {
    void openAccount(String id) { System.out.println("Parent " + id); }
}
class Branch extends Bank {
    void openAcount(String id) { System.out.println("Typo " + id); }
    void openAccount(String id, String email) {
        System.out.println("Overload " + email);
    }
}
```

**Output**

```text
Parent U1
Typo U1
Overload one@example.com
```

- `openAccount("U1")` matches the inherited one-argument method.
- `openAcount` is missing a **c**. It compiles as a separate name. Adding `@Override` above it exposes the typo.
- `openAccount(String, String)` has the original name and a different parameter list. It **overloads** the inherited method.

| Rule | Overriding | Overloading |
|---|---|---|
| Purpose | Specialize an instance operation | Offer different ways to call an operation |
| Parameters | Same in these examples | Different number, types or order of types |
| Selection | Runtime dispatch after signature selection | Compile-time selection |
| Return type | Same or compatible covariant reference type | Changing only the return type is insufficient |

**Extra interview detail.** An override cannot reduce access or broaden checked exceptions beyond what the parent permits. A `final` method cannot be overridden. A static class method can be hidden.

Constructors are never inherited.

Sir reserved the full rules for polymorphism.

### Program 3 · A change that compiles but spreads

**Extra experiment based on X and X + 1.** Imagine the common fee changed from 10 to 11. Which accounts see 11?

```java
class FeeDemo {
    public static void main(String[] args) {
        Fee[] accounts = {new RegularFee(), new SpecialFee(), new FixedFee()};
        for (Fee a : accounts) System.out.println(a.amount());
    }
}
class Fee { int amount() { return 11; } }
class RegularFee extends Fee { }
class SpecialFee extends Fee {
    @Override int amount() { return super.amount() + 1; }
}
class FixedFee extends Fee {
    @Override int amount() { return 5; }
}
```

**Output**

```text
11
12
5
```

| Object | Before | After | Why |
|---|---:|---:|---|
| Regular | 10 | 11 | Inherits the whole calculation |
| Special | 11 | 12 | Adds one to the parent result |
| Fixed | 5 | 5 | Computes independently |

Sir used a family depending on a grandparent’s ₹10 crore to show how one change can reach several generations.

The fixed-fee example shows why the interview answer should say **can affect descendants**.

Trace the dependency before predicting the result.

<a id="lesson-29-memory"></a>
## 3. 🧠 What actually happens when you create a pension account?

Sir compared a deep hierarchy to asking permission to play cricket. The child asks the father, who asks the grandfather, who asks the next generation. The important point is the chain of work.

**Class loading** brings a class definition into the JVM. **Class initialization** runs static field initializers and static blocks when required. **Constructor chaining** is the sequence of constructor calls that initializes one object through its class hierarchy.

### Program 4 · Make two objects and count the prints

```java
class LoadingDemo {
    public static void main(String[] args) {
        System.out.println("First");
        new Pension();
        System.out.println("Second");
        new Pension();
    }
}
class BaseAccount {
    static { System.out.println("Init Account"); }
    private int balance = 100;
    BaseAccount() { System.out.println("Account " + balance); }
}
class Savings extends BaseAccount {
    static { System.out.println("Init Savings"); }
    Savings() { System.out.println("Savings"); }
}
class Senior extends Savings {
    static { System.out.println("Init Senior"); }
    Senior() { System.out.println("Senior"); }
}
class Pension extends Senior {
    static { System.out.println("Init Pension"); }
    Pension() { System.out.println("Pension"); }
}
```

**Output**

```text
First
Init Account
Init Savings
Init Senior
Init Pension
Account 100
Savings
Senior
Pension
Second
Account 100
Savings
Senior
Pension
```

**Dry run**

1. The first `new Pension()` needs the class to be initialized. The superclass static blocks execute first, down to `Pension`. These prints show **initialization**. Class loading may have happened earlier.
2. The constructor chain goes from `Pension` up through `Senior`, `Savings`, `BaseAccount` and `Object`. Here Java supplies each implicit `super()`.
3. After `Object()` returns, the field initializer sets `balance` to 100. The constructor prints it. The remaining constructor bodies print from parent to child.
4. The second creation gets its own balance and repeats the constructor work. The already initialized classes do not run their static blocks again.

```mermaid
flowchart TD
    M["main makes two calls"] --> A["First Pension object"]
    M --> B["Second Pension object"]
    A --> X["First object's balance = 100"]
    B --> Y["Second object's balance = 100"]
    A -.-> C["Same Pension class definition"]
    B -.-> C
    style A fill:#dbeafe,color:#172554
    style B fill:#dcfce7,color:#14532d
```

**Memory clarification.** Each creation produces one `Pension` object with space for instance fields declared throughout the hierarchy, including private superclass state.

Constructor calls have their own execution frames and work on the same object.

The diagram is conceptual.

The example keeps no reference after either expression, so the objects can become eligible for garbage collection.

**Interview correction.** Avoid saying every `new` reloads all parents or that inheritance is always slow.

In this run there are four application-class initialization prints and eight application constructor prints.

Expensive initializers and constructor work matter more than the class count alone.

<a id="lesson-29-design"></a>
## 4. 🟣 IS-A or HAS-A? Sir’s low-level design test

A student raised alternatives to multilevel inheritance. Sir mentioned interfaces and then asked the class to read each proposed relationship as an English sentence.

- **IS-A** means the more specific type can stand in for the general type while respecting its contract. A savings account **is an** account.
- **HAS-A** means one object holds a reference to another object as part of its state. An account **has a** balance. A customer **has an** account.
- **Association** describes a connection between objects. **Composition** in strict design terminology adds strong whole–part ownership. A field alone does not establish that ownership.
- **Delegation** means handing a task to another object. It lets a class use behaviour without extending the class that supplies it.

| Say it naturally | Decision | Java model |
|---|---|---|
| A super user is a user | IS-A | `SuperUser extends User` |
| An order is a user | Reject | The order and user have different responsibilities. |
| A Swiggy user has orders | HAS-A | `List<Order> orders` |
| A manager is an employee | IS-A | `Manager extends Employee` |
| A company has employees | HAS-A | `List<Employee> employees` |
| A bank user is an account | Reject | The user can hold several accounts. |

### Program 5 · Swiggy user and order

```java
class OrderDemo {
    public static void main(String[] args) {
        SuperUser user = new SuperUser();
        user.place(new Order("ORD-101"));
        user.place(new Order("ORD-102"));
        user.showOrders();
    }
}
class Order {
    final String id;
    Order(String id) { this.id = id; }
}
class User {
    private final java.util.List<Order> orders = new java.util.ArrayList<>();
    void place(Order order) { orders.add(order); }
    void showOrders() {
        for (Order order : orders) System.out.println(order.id);
    }
}
class SuperUser extends User { }
```

**Output**

```text
ORD-101
ORD-102
```

1. `SuperUser` inherits the accessible operations from `User`.
2. Each `new Order(...)` stores a separate identifier. `this.id` is the field and `id` is the constructor parameter.
3. `place` stores the supplied reference. The list size goes from 0 to 1 to 2.
4. `showOrders` visits both entries in insertion order. The private list is accessed inside `User`.

**Student doubt — Do we directly use an Order object inside another class?** Yes. The field can hold one order or a collection of orders. Sir used the banking app to clarify it. You say “I have an SBI account.” When you log in, the app can display the accounts associated with you.

### Program 6 · One login, several accounts

```java
class LoginDemo {
    public static void main(String[] args) {
        BankUser user = new BankUser(new Deposit("Fixed deposit"),
                                     new Deposit("Jan Dhan"));
        user.showAccounts();
    }
}
class Deposit {
    final String label;
    Deposit(String label) { this.label = label; }
}
class BankUser {
    private final Deposit[] accounts;
    BankUser(Deposit... accounts) { this.accounts = accounts.clone(); }
    void showAccounts() {
        for (Deposit a : accounts) System.out.println(a.label);
    }
}
```

**Output**

```text
Fixed deposit
Jan Dhan
```

**Walkthrough.** The two labels stand for the accounts mentioned in class.

Java collects the arguments into an array through `Deposit...`.

The constructor copies the array, keeping references to the same two objects.

The loop reads each label.

This models a display list only.

```mermaid
flowchart TD
    U["BankUser"] --> L["accounts array"]
    L --> F["Fixed deposit"]
    L --> J["Jan Dhan"]
    style U fill:#ede9fe,color:#3b0764
```

**Extra design clarification.** A temporary local variable may show only a short-lived dependency. A stored field expresses the continuing relationship here. HAS-A can reduce dependence on implementation details, but changing a collaborator’s public API can still break callers.

💬 **Sir’s advice and side conversation**

- He joked about the trouble caused by forcing a relationship. Apply that lesson before typing `extends`. Would a customer naturally describe the objects that way?
- He encouraged students to solve problems instead of memorising definitions. In an interview, give a scenario, show the design decision and explain the effect of a change.
- He described working with Java and data engineering, mentioned Hadoop and Python, and joked about online predictions that Java would disappear. His comments about salary and Java’s future were personal opinions.

<a id="lesson-29-types"></a>
## 5. 🌳 Four inheritance structures

**Single** describes a direct parent-child link. **Multilevel** describes a path through successive parents. **Hierarchical** describes siblings sharing a parent. **Multiple** describes one child with multiple direct parents.

```mermaid
classDiagram
    Account <|-- SavingAccount
    SavingAccount <|-- SeniorCitizenAccount
    Account <|-- JanDhanAccount
```

| Focus on these classes | Pattern | Java support |
|---|---|---|
| `SavingAccount` extends `Account` | Single | Yes |
| `SeniorCitizenAccount` through `SavingAccount` to `Account` | Multilevel | Yes |
| `SavingAccount` and `JanDhanAccount` under `Account` | Hierarchical | Yes |
| One class extending both `B` and `C` | Multiple class inheritance | No |
| One class implementing two interfaces | Multiple interface types | Yes, with conflict rules |

**Common confusion.** Adding a grandchild makes the larger path multilevel.

It does not invalidate either individual single-parent link.

Count **direct parents** to distinguish multiple from multilevel.

### Which members can a child use?

The following assumes ordinary separate top-level classes with accessible types.

| Parent member | Same-package subclass | Different-package subclass |
|---|---|---|
| `public` | Yes | Yes |
| `protected` | Yes | Yes, subject to protected access rules |
| No modifier | Yes | No direct inheritance across the package boundary |
| `private` | No direct access or inheritance | No direct access or inheritance |
| Constructor | Can call an accessible one with `super(...)` | Same principle, never inherited |

**Extra detail.** In another package a subclass can use a protected instance member through `this` or a suitably typed subclass reference.

An arbitrary parent reference does not give it this permission. A parent method can still read private parent state, as in Program 4.

<a id="lesson-29-diamond"></a>
## 6. 💎 The diamond problem, step by step

**Interview definition.** The diamond problem is a potential ambiguity when a type receives the same operation through two inheritance paths from a common ancestor.

If the two paths supply different implementations, the language needs a rule to choose one or need an explicit decision.

### Program 7 · Before either child changes the method

```java
class HelloDemo {
    public static void main(String[] args) {
        System.out.println(new Left().m1());
        System.out.println(new Right().m1());
    }
}
class Root { String m1() { return "Hello"; } }
class Left extends Root { }
class Right extends Root { }
```

**Output**

```text
Hello
Hello
```

Both calls find `Root.m1()`. There is one method body. Sir asked the class to predict the answer **before** introducing different implementations.

### Program 8 · B says Hi and C says Bye

```java
class DiamondDemo {
    public static void main(String[] args) {
        A[] objects = {new A(), new B(), new C()};
        for (A ref : objects) System.out.println(ref.m1());
    }
}
class A { String m1() { return "Hello"; } }
class B extends A {
    @Override String m1() { return "Hi"; }
}
class C extends A {
    @Override String m1() { return "Bye"; }
}
```

**Output**

```text
Hello
Hi
Bye
```

| Iteration | Reference type | Runtime object | Selected body | Result |
|---|---|---|---|---|
| 1 | A | A | `A.m1()` | Hello |
| 2 | A | B | `B.m1()` | Hi |
| 3 | A | C | `C.m1()` | Bye |

**Reconstruction of the crossed-out screen diagram.** The top three classes form legal hierarchical inheritance. The dashed edges below represent the forbidden proposal.

```mermaid
flowchart TD
    A["A · m1 returns Hello"] --> B["B · m1 returns Hi"]
    A --> C["C · m1 returns Bye"]
    B -.-> D["D · Which m1 would it inherit?"]
    C -.-> D
    style A fill:#dbeafe,color:#172554
    style B fill:#dcfce7,color:#14532d
    style C fill:#fef3c7,color:#78350f
    style D fill:#fee2e2,stroke:#dc2626,color:#7f1d1d
```

**Deliberately invalid Java**

```text
class D extends B, C { }
```

Java rejects the declaration at compile time. There is no `D` object and no runtime output. The language allows a class to name only one direct superclass, even if both possible parents are empty.

**Student — Couldn’t we just override `m1()` in D?** Sir asked what would happen if another developer chose to inherit the method unchanged.

The language rules prohibit the two-class declaration itself.

Writing a method inside `D` cannot repair that declaration.

**Sir’s follow-up — What if B and C leave Hello alone?** There is no disagreement in the result in this example.

The syntax is still illegal.

Two distinct overrides that happen to return identical text would still be two implementations.

Java does not compare method bodies to decide.

### Program 9 · Extra preview of the interface solution

Sir left the details for the interfaces lesson. Here is how to answer the follow-up now.

**Interface** means a Java reference type defining a contract that classes can implement. A **default method** is an interface instance method with an implementation.

Two unrelated, equally specific defaults with the same signature need a resolution.

```java
class InterfaceDemo {
    public static void main(String[] args) {
        System.out.println(new Choice().m1());
    }
}
interface Greeting {
    default String m1() { return "Hello"; }
}
interface Friendly extends Greeting {
    @Override default String m1() { return "Hi"; }
}
interface Farewell extends Greeting {
    @Override default String m1() { return "Bye"; }
}
class Choice implements Friendly, Farewell {
    @Override public String m1() {
        return Friendly.super.m1() + " / " + Farewell.super.m1();
    }
}
```

**Output**

```text
Hi / Bye
```

1. `Greeting` supplies the original default.
2. `Friendly` and `Farewell` each replace it. Neither interface extends the other.
3. `Choice` implements both and must resolve the conflict. Its method is `public` because the interface methods are public.
4. `Friendly.super.m1()` selects the first direct interface’s default. `Farewell.super.m1()` selects the second. The override combines both results.
5. To choose one, return only `Friendly.super.m1()`. Deleting the entire override produces the conflict in Lab 4.

| Situation | Result |
|---|---|
| Both paths inherit the same original default unchanged | That shared default is available. |
| One interface specializes the other | The more specific applicable default wins. |
| A concrete public superclass method already implements the operation | The class implementation takes priority. |
| Two unrelated competing defaults | Supply an explicit override. |

<a id="lesson-29-task"></a>
## 7. 📝 Sir’s class task and worked solutions

Sir gave roughly **seven to eight minutes** to implement the three supported class patterns.

He wanted practical examples and asked students to avoid the usual vehicle example.

Try each example before opening its solution.

The solutions below are additional practice.

### Program 10 · Single inheritance

**Task.** Give a premium customer the ordinary login operation and one extra benefit.

<details>
<summary>Show the solution and output</summary>

```java
class SingleDemo {
    public static void main(String[] args) {
        PremiumCustomer p = new PremiumCustomer();
        p.login();
        p.prioritySupport();
    }
}
class Customer {
    void login() { System.out.println("Logged in"); }
}
class PremiumCustomer extends Customer {
    void prioritySupport() { System.out.println("Priority support"); }
}
```

**Output**

```text
Logged in
Priority support
```

`p` holds a premium customer. The first call searches the parent for `login`. The second finds the benefit directly in the child. A plain `Customer` cannot call `prioritySupport()` through a `Customer` reference.

</details>

### Program 11 · Multilevel inheritance

**Task.** Model an employee, a manager and a regional manager. Use one operation from each level.

<details>
<summary>Show the solution and output</summary>

```java
class MultiLevelDemo {
    public static void main(String[] args) {
        RegionalManager r = new RegionalManager();
        r.markAttendance();
        r.approveLeave();
        r.reviewRegion();
    }
}
class Employee {
    void markAttendance() { System.out.println("Attendance marked"); }
}
class Manager extends Employee {
    void approveLeave() { System.out.println("Leave approved"); }
}
class RegionalManager extends Manager {
    void reviewRegion() { System.out.println("Region reviewed"); }
}
```

**Output**

```text
Attendance marked
Leave approved
Region reviewed
```

One object receives three calls. `markAttendance` comes from the grandparent, `approveLeave` comes from the direct parent and `reviewRegion` belongs to the most specific class.

Each class names one direct superclass.

</details>

### Program 12 · Hierarchical inheritance

**Task.** Send the same order update by email and SMS through one common operation.

<details>
<summary>Show the solution and output</summary>

```java
class HierarchyDemo {
    public static void main(String[] args) {
        Notification[] channels = {new Email(), new Sms()};
        for (Notification n : channels) n.send("Order shipped");
    }
}
abstract class Notification {
    abstract void send(String message);
}
class Email extends Notification {
    @Override void send(String message) {
        System.out.println("Email | " + message);
    }
}
class Sms extends Notification {
    @Override void send(String message) {
        System.out.println("SMS | " + message);
    }
}
```

**Output**

```text
Email | Order shipped
SMS | Order shipped
```

An **abstract class** cannot be instantiated directly.

Here its abstract method needs concrete children to supply the delivery behaviour.

The loop first calls `Email.send` and then `Sms.send`.

They share a parent and neither inherits from the other.

The print statements simulate delivery.

</details>

**Closing recap.** After the task Sir drew attention back to A, B and C.

Start the explanation with `Hello`, change the two branches to `Hi` and `Bye`, then introduce the hypothetical D.

That tells the interviewer exactly what is ambiguous.

## 8. 🧪 Compiler lab

The companion ZIP separates working examples in `src` from four intentionally broken files in `compiler-lab`. Use a JDK 21 terminal inside `src`.

```sh
javac *.java
java AccountDriver
java LoadingDemo
java DiamondDemo
java InterfaceDemo
```

In Eclipse, create a Java project without a module descriptor, import only the files from `src` and run the class containing `main` as a Java application.

Compare the console with the corresponding file in `expected`.

| File | Predict the error | Repair |
|---|---|---|
| `Lab1.java` | Misspelled method marked `@Override` | Change `openAcount` to `openAccount`. |
| `Lab2.java` | Caller supplies one argument to the updated method | Pass a second string for email. |
| `Lab3.java` | Class tries to extend two classes | Keep one parent and hold a collaborator, or redesign using interfaces. |
| `Lab4.java` | Two unrelated defaults compete | Override `m1` publicly and choose or combine the defaults. |

Run `javac Lab1.java` inside `compiler-lab` and repeat with the remaining filenames. Compare with `diagnostics.txt` before repairing each file.

<a id="lesson-29-revision"></a>
## 9. 🎯 Interview revision

**Why use inheritance if it creates coupling?**  
I use it when the child genuinely satisfies the parent’s contract.

It gives callers a common type and allows shared implementation.

If I only need a helper operation, I can keep a reference to a collaborator and delegate to it.

**What is the main risk of changing a superclass?**  
A signature change can break callers or overrides. A body change can alter child behaviour without a compiler error. I check inherited calls, explicit calls to `super` and tests for each subtype.

**Does creating a child create a separate parent object?**  
No. One object contains the instance state declared throughout its class hierarchy. Constructor chaining initializes that state. Static initialization normally runs once for that class definition.

**What does `@Override` do?**  
It lets the compiler verify my intent to override or implement a method. It catches spelling mistakes and changed parameter lists. Runtime dispatch works even without the annotation.

**Can a parent reference call a child-only method?**  
The compiler checks the reference type.

With `Account a = new PensionAccount()`, a method declared only by `PensionAccount` is unavailable through `a` unless the type is narrowed appropriately. A valid overridden `openAccount` call still uses runtime dispatch.

**What is the difference between multilevel and multiple inheritance?**  
Multilevel means a chain of ancestors, with one direct superclass at each step.

Multiple class inheritance would give one child more than one direct superclass.

Java supports the chain and permits multiple interface types.

**How would you explain the diamond problem in 30 seconds?**  
Suppose A provides `m1`. B and C extend A and change the answer to Hi and Bye.

If D extended both, it would have two competing implementations.

Java prohibits that class declaration.

With interfaces, a class can implement both branches and explicitly override the method to resolve conflicting defaults.

### ⚡ Last-minute self-test

- **Two pension objects** → two constructor chains, one initialization per class definition.
- **One more email parameter** → check old callers, overrides and `super` calls.
- **Same name with a new parameter list** → consider overloading.
- **Typo with `@Override`** → compiler error.
- **User and order** → HAS-A. **Super user and user** → IS-A.
- **B and C extend A** → hierarchical. **D extends both** → invalid class declaration.

### 📚 Further reading

[Java 21 class and inheritance rules](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.8) · [Interface method inheritance](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.4.1) · [Class initialization](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.4) · [Creation of new class instances](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.5)

---

[← Previous](28-Understanding-Inheritance-Day-29.md) · [Class index](README.md) · [Next →](30-Abstraction-Day-31.md)
