<a id="lesson-27"></a>

## 27 - Encapsulation - Day 28

[← Previous](26-Static-and-Instance-Initialization-Blocks-Day-27.md) · [Class index](README.md) · [Next →](28-Understanding-Inheritance-Day-29.md)

**📖 What is encapsulation?**

Encapsulation keeps data and the methods that use it together. The class controls how other code can change the data.

Private fields prevent direct changes. Public methods can check a value before saving it.

**💡 Example** — A bank account can reject a negative deposit. A public balance field would let a caller skip that check.

# ☕ Encapsulation Session day 28

**Kodewala • Core Java • OOP**

**An account starts with ₹1,000. A ₹200 credit produces ₹1,200. Why did Sir still reject the design?**

Because the driver could skip the credit method and write `payment.balance = 20_00_000;`. The correct output proved that one calculation worked. It said nothing about who controlled the balance. By the end of this lesson you should be able to close that gap, explain your design in an interview and test every route that can change the object.

> **Interview answer** — Encapsulation is the practice of grouping an object's state and the operations that manage it within a class, while controlling access to that state. In Java, I can keep fields private and expose methods that enforce business rules. For example, an account can let callers read the balance and request a withdrawal while preventing them from assigning an arbitrary balance.

[OOP and LLD](#lesson-27-oop) · [Four pillars](#lesson-27-pillars) · [Payment walkthrough](#lesson-27-payment) · [Student doubts](#lesson-27-doubts) · [Fund-transfer assignment](#lesson-27-task) · [Code review](#lesson-27-review) · [Interview practice](#lesson-27-interview)

**How these notes were prepared** — The lecture discussion is paraphrased in order from the available auto-captions through the final question.

The full-size Word slide confirmed the five highlighted design goals and the link to LLD.

Seven timeline previews showed later notes and Eclipse work.

The full-size image stayed on the slide when seeking, so the small code and console text could not be checked line by line.

Programs are **tested reconstructions or labelled extensions**.

Diagrams, dry runs and interview wording are study aids.

All output blocks come from Java 21.

**Run a program** — For Program 9, include Program 8 as instructed below.

For other programs, copy the complete Java block into a file named after the first class.

Keep any helper classes from the block in that file.

For Program 1, run `javac AmountDriver.java` and then `java AmountDriver`.

In Eclipse, run the class containing `main` as a Java application.

<a id="lesson-27-oop"></a>

## 1 🧠 Why Sir started OOP with a design question

Sir asked three things. What is OOP? Why use it? How does it help us implement a real requirement? A student expanded the acronym and named the four pillars. Sir pushed the class to explain what improves in the resulting code.

**Object-oriented programming (OOP)** is a way to organize software around objects that hold state and provide behaviour.

Objects collaborate by calling operations on one another.

In class, Sir used the familiar term **OOPs**.

| Term | Definition you can say in an interview | Payment example |
|---|---|---|
| Class | A declaration that defines the fields and behaviour of its instances. | `Payment` |
| Object | A particular instance of a class with its own identity and state. | The account created by `new Payment(1000)` |
| State | The values held by an object at a specific moment. | The current balance is ₹1,000. |
| Field or attribute | A variable declared as a member of a class. An instance field belongs to an object. | `private int balance` |
| Behaviour | Operations that an object provides to its callers. | `doCredit`, `doDebit`, `getBalance` |
| Caller | The code that invokes a method and may use its result. | `Driver.main` calls `payment.getBalance()`. |
| Responsibility | A decision or piece of work a component owns. | Payment decides whether a debit is valid. |

### The five goals highlighted on screen

| Goal | Sir's analogy | How to recognize it in code |
|---|---|---|
| **Reusable** | Refill a water bottle and use it again. | The app and ATM can call the same withdrawal method. |
| **Modular** | A modular kitchen has separate places for fruit, utensils and masala. | Payments, orders, invoices, PDF generation, accounts and users have clear responsibilities. |
| **Secure** | A customer should have no way to type a new bank balance from home. | An unrelated class cannot directly write the balance. Operations apply appropriate checks. |
| **Scalable** | More requirements and more users arrive over time. | New features fit without widespread changes. Handling greater traffic also needs suitable infrastructure and testing. |
| **Maintainable** | Buyers consider service centres and future repairs before choosing a car. | A developer can fix or extend a rule without breaking unrelated modules. |

**Class conversation** — Sir asked for the car lovers in the room, compared the convenience of different service networks and joked about how much repair work follows manufacturing.

He described upgrading a mid-range car with speakers and a screen on Bengaluru's JC Road. A useful design lets you make that kind of improvement without stopping the car from starting.

**Tight coupling** means one component depends heavily on another's internal details.

If every screen directly changes `balance`, changing its representation forces you to revisit those screens. A small, stable set of methods reduces that dependency.

**Technical perspective** — The five highlighted words are design goals.

Creating lots of classes does not automatically deliver security, scalability or easy maintenance.

Ask what each class owns and which mistakes its public methods make impossible.

### What an LLD interviewer is checking

**Low-level design (LLD)** describes the classes, data, methods, relationships and rules used to implement a specific feature. **High-level design (HLD)** describes the larger system, such as services, storage and communication between components.

Sir joked that he had worked at a product-based company for years before students taught him the abbreviation **PBC**.

He mentioned Swiggy, Instagram, Amazon and Bitly as examples of prompts. A short interview cannot recreate a product that thousands of engineers have worked on for years.

The interviewer wants to understand which part you choose, how you reason and how your solution can change.

| Prompt | Useful direction |
|---|---|
| Design Swiggy | Clarify whether the interviewer wants order placement, delivery tracking or another flow. |
| Focus on order placement | Identify who owns the items, total, payment result and order status. |
| A payment fails | Explain how the order stays unpaid and what a retry does. |
| A new payment method arrives | Identify which class changes and which classes remain untouched. |

**Extra worked LLD sketch** — Sir gave the order-placement prompt. This is one possible way to answer it.

```mermaid
flowchart TD
    U["Checkout screen"] --> C["Checkout service"]
    C --> O["Order calculates total"]
    C --> P["Payment processes amount"]
    P --> D{"Payment accepted?"}
    D -->|Yes| M["Order confirms payment"]
    D -->|No| R["Order stays unpaid"]
    style O fill:#dbeafe,color:#1e3a8a
    style M fill:#dcfce7,color:#14532d
    style R fill:#fee2e2,color:#7f1d1d
```

The important question is whether a caller can write `order.status = "PAID"` without a successful payment. Keep status private and let the order enforce its transition rules. Program 12 returns to this design.

<a id="lesson-27-pillars"></a>

## 2 🏛️ Four pillars of OOP

| Pillar | Interview-ready definition | Class illustration |
|---|---|---|
| **Encapsulation** | Keep state and its operations together and control access to the state. | A capsule holds related things in one unit. An account manages its balance. |
| **Inheritance** | A subclass derives from a superclass and can reuse or specialize inherited behaviour. | Reuse applicable, tested functionality instead of copying it. |
| **Polymorphism** | The same operation can have different implementations. With overriding, the actual object's type decides which implementation runs. | One person has different roles in class, at a PG, at the airport and on a sports ground. |
| **Abstraction** | Expose the essential operations a caller needs while keeping implementation details behind them. | A bank customer requests cash without handling the locker. A remote exposes a power button. |

**Sir's examples in context**

- In class you are a student, at the PG a tenant, at the airport a passenger, at home someone's child and on the field a player. Sir joked that the same student who has no money in class might confidently offer to pay for coffee outside. This is a memory aid for varying behaviour. Java's runtime dispatch depends on the receiver's actual class.
- A bank teller may need internal approvals and access to a locker. Customers need the withdrawal service. Likewise, pressing a projector's power button can trigger multiple internal steps.
- Inheritance can support reuse when the subclass really is a specialized kind of its parent. Constructors and private members are not inherited. A class can also reuse another object's behaviour by holding a reference to it.

**Encapsulation vs abstraction** — If you ask *what does the caller need to know?*, you are thinking about abstraction. If you ask *who is allowed to change the state, and under which rules?*, you are thinking about encapsulation. One method can serve both purposes.

<a id="lesson-27-payment"></a>

## 3 💳 Payment and Driver · Break the design first

Sir opened a new OOP project and separated the owner of the data from the class using it. When he said “you” or “someone else,” he meant a class in the program. The same developer may write both files today. Later, hundreds of callers may use the payment class.

### Program 1 · A driver directly changes another object's amount

```java
class AmountDriver {
    public static void main(String[] args) {
        OpenPayment payment = new OpenPayment();
        System.out.println(payment.amount);
        payment.amount = 1000;
        System.out.println(payment.amount);
    }
}
class OpenPayment {
    public int amount = 100;
}
```

**Output**

```text
100
1000
```

1. `new OpenPayment()` creates one instance. Its field initializer sets `amount` to 100.
2. The local variable `payment` holds a reference to that instance.
3. The driver reads the public field and prints its value.
4. The assignment changes the very same object's field. OpenPayment has no opportunity to validate this write.

**Vocabulary change during class** — The first example used an amount.

Sir then switched to a **balance** because a balance persists between operations.

An **amount** is the input for one credit or debit.

### Program 2 · The happy path passes, then the driver bypasses it

```java
class BypassDriver {
    public static void main(String[] args) {
        ExposedAccount payment = new ExposedAccount();
        payment.balance = 1000;
        payment.doCredit(200);
        System.out.println(payment.balance);
        payment.balance = 20_00_000;
        System.out.println(payment.balance);
    }
}
class ExposedAccount {
    public int balance;
    public void doCredit(int amount) { balance += amount; }
    public void doDebit(int amount) { balance -= amount; }
}
```

**Output**

```text
1200
2000000
```

**Student answer — ₹800?** Sir asked everyone to look at the receiver's side. Crediting ₹200 adds money, so ₹1,000 becomes ₹1,200. Debiting ₹200 from the original balance would give ₹800.

| Action | Who writes the field? | Balance |
|---|---|---:|
| Initial assignment | Driver | ₹1,000 |
| `doCredit(200)` | ExposedAccount | ₹1,200 |
| Direct assignment of twenty lakh | Driver | ₹20,00,000 |

The last line replaces the entire balance. There was no corresponding transaction. A driver can bypass every validation written inside `doCredit` if the field remains publicly writable.

```mermaid
flowchart LR
    D["Driver"] -->|intended| M["doCredit or doDebit"]
    M --> B["Public balance"]
    D -->|direct write| B
    style B fill:#fee2e2,color:#7f1d1d
```

### Program 3 · Private field, but a negative credit still works

Change the field to `private`. An unrelated top-level Driver can no longer read or assign it directly, even in the same package. A public method can still perform a bad update.

```java
class NegativeCredit {
    public static void main(String[] args) {
        UncheckedPayment p = new UncheckedPayment();
        p.doCredit(-200);
        System.out.println(p.getBalance());
    }
}
class UncheckedPayment {
    private int balance = 1000;
    public void doCredit(int amount) { balance += amount; }
    public int getBalance() { return balance; }
}
```

**Output**

```text
800
```

**Dry run** — `1000 + (-200) = 800`.

This time ₹800 really is the result.

The method has accidentally allowed a debit disguised as a credit. A negative debit would have the opposite problem because subtracting a negative number increases the balance.

**Interview term · Invariant** — A condition the object must preserve whenever an operation finishes.

In this exercise, the balance must remain nonnegative. A second business rule says only a positive amount may be credited or debited.

### Program 4 · Corrected class with controlled access

This reconstruction combines the positive credit check with Sir's later sufficient-balance condition.

The opening balance check and overflow protection are added safeguards.

The class uses whole rupees for clarity.

```java
class Driver {
    public static void main(String[] args) {
        Payment payment = new Payment(1000);
        payment.doCredit(200);
        System.out.println(payment.getBalance());
        payment.doCredit(-200);
        System.out.println(payment.getBalance());
        payment.doDebit(100_000);
        System.out.println(payment.getBalance());
        payment.doDebit(200);
        System.out.println(payment.getBalance());
    }
}
class Payment {
    private int balance;

    public Payment(int openingBalance) {
        if (openingBalance < 0) throw new IllegalArgumentException("Invalid opening balance");
        this.balance = openingBalance;
    }

    public void doCredit(int amount) {
        if (amount > 0) {
            this.balance = Math.addExact(this.balance, amount);
        }
    }

    public void doDebit(int amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
        }
    }

    public int getBalance() {
        return this.balance;
    }
}
```

**Output**

```text
1200
1200
1200
1000
```

| Line or condition | Why it exists |
|---|---|
| `private int balance` | Prevents other top-level classes from reading or writing the field directly. |
| Constructor | Establishes a valid starting state before the driver can use the object. |
| `amount > 0` | Rejects zero and negative requests. |
| `Math.addExact` | Throws on integer overflow before assigning a corrupted result. |
| `amount <= this.balance` | Allows spending the full balance and rejects overdrafts. |
| `this.balance -= amount` | Subtracts only after both checks pass. |
| `return this.balance` | Gives the caller an integer value it can store, compare or display. |

**Execution trace**

| Call | Before | Decision | After |
|---|---:|---|---:|
| `doCredit(200)` | 1,000 | Valid | 1,200 |
| `doCredit(-200)` | 1,200 | Negative amount | 1,200 |
| `doDebit(100_000)` | 1,200 | Insufficient balance | 1,200 |
| `doDebit(200)` | 1,200 | Valid | 1,000 |

```mermaid
flowchart TD
    A["Driver requests debit"] --> B{"Amount positive?"}
    B -->|No| X["Leave balance unchanged"]
    B -->|Yes| C{"Amount within balance?"}
    C -->|No| X
    C -->|Yes| D["Subtract once"]
    D --> E["Return to caller"]
    X --> E
    E --> F["Caller reads getBalance()"]
    style D fill:#dcfce7,color:#14532d
    style X fill:#fee2e2,color:#7f1d1d
```

**Design trade-off** — This `void` version silently ignores invalid amounts, matching the early exercise.

The caller can read the balance but receives no explicit failure reason.

The assignment solution below returns a result.

**Sir's control examples** — Check the amount, available balance, permitted limit and, where required, an authorization result such as successful PIN verification.

These examples show object design only. A private field is a Java access restriction. A real payment service also needs authentication, authorization and reliable transaction handling.


<a id="lesson-27-doubts"></a>

## 4 🙋 Student doubts and Sir's interview advice

### “We were already writing classes and methods. What changed?”

Earlier examples focused on obtaining an output.

This time Sir asked **who can modify the data**.

Program 2 puts fields and methods together, yet the driver can still bypass the methods.

Program 4 gives the owner control over every ordinary external update.

**Three steps from the discussion**

1. Keep related state and behaviour in one class.
2. Hide fields that callers should not manipulate directly.
3. Provide only the operations callers need. Check the business rules before updating state.

Sir paused for a short exercise and asked students to break the design first, then repair it.

During a playful interruption he reminded a student that childhood playtime was over and brought the discussion back to the two classes.

### “Does a setter have to start with set?”

A **getter** returns a value representing an object's state. A **setter** conventionally assigns a property, for example `setName(String name)`. A **mutator** is any operation that changes state.

Sir used “setter” broadly for a method that changes a field. In an interview, call `doCredit` and `doDebit` **domain operations** or **mutators**. Their names communicate the permitted action. A conventional JavaBeans setter follows the `setX` naming pattern.

### Program 5 · A private field can still have a weak API 🔍 Added comparison

```java
class SetterTrap {
    private int balance = 1000;
    public void setBalance(int value) {
        if (value >= 0) balance = value;
    }
    public int getBalance() { return balance; }

    public static void main(String[] args) {
        SetterTrap account = new SetterTrap();
        account.setBalance(20_00_000);
        System.out.println(account.getBalance());
    }
}
```

**Output**

```text
2000000
```

A nonnegative check accepts twenty lakh.

That value may be mathematically valid while the caller has no legitimate reason to replace the balance. **The wrong operation is exposed.** Removing an unrestricted setter is often the cleanest fix.

### “What does payment.doCredit(200) return?”

Sir clarified that his current method was `void`. It changes state without returning a value. Encapsulation does not prescribe a return type.

| Signature | What the caller learns |
|---|---|
| `void doCredit(int amount)` | No result value. The object may have changed. |
| `boolean doDebit(int amount)` | Whether the operation succeeded. |
| `int getBalance()` | The balance at the moment of the call. |
| `TransferResult transferTo(...)` | A specific success or rejection reason. |

### Program 6 · A getter returns a copy of a primitive 🔍 Added memory trace

```java
class BalanceCopy {
    private int balance = 1000;
    int getBalance() { return balance; }

    public static void main(String[] args) {
        BalanceCopy first = new BalanceCopy();
        BalanceCopy alias = first;
        int local = first.getBalance();
        local = 20_00_000;
        System.out.println(local);
        System.out.println(alias.getBalance());
        System.out.println(first == alias);
    }
}
```

**Output**

```text
2000000
1000
true
```

```mermaid
flowchart LR
    F["first"] --> A["Account object · balance 1000"]
    S["alias"] --> A
    A -. "getter copies int" .-> L["local initially 1000"]
    L --> V["local reassigned to 2000000"]
    style A fill:#dcfce7,color:#14532d
    style V fill:#fef3c7,color:#78350f
```

The two references point to one object. The integer returned by the getter is an independent value. Changing the local integer leaves the object alone. For a mutable object such as a list, returning a reference needs more care. See Program 13.

### Sir's warning about design interviews

A two-pointer problem often gives immediate evidence that the solution fails. A design can compile and produce the expected output while leaving a serious access problem.

Sir warned that a memorized Swiggy answer may look correct to the candidate even when the interviewer spots the flaw.

**A practical question to ask yourself** — If another developer receives only a reference to my object, can they put it into an invalid state using the methods I exposed?

**Class conversation and practice advice** — Sir explained why the course spent roughly 20–25 sessions on fundamentals before OOP.

He praised a student's day-wise GitHub practice, including days with 20–30 classes, joked that juniors could study from their PG and asked the student to keep the work public.

He encouraged everyone to write 10–20 small programs, or at least start by studying and redoing the questions.

No repository URL was clear enough to include.

<a id="lesson-27-task"></a>

## 5 📝 Sir's ten-minute assignment · Manage fund transfers

**Read the requirements before coding.** During the review, Sir repeatedly sent students back to the conditions they had missed.

| Requirement from class | Implementation decision |
|---|---|
| Store account holder name, account number and balance | Use private instance fields. Use a String for an identifier so leading zeros survive. |
| Allow a user to transfer an amount | Accept the amount as a method parameter. |
| Prevent other classes from changing the data directly | Keep the fields private and omit a general balance setter. |
| Let the caller read the balance after a transaction | Return a number from `getBalance()`. |
| Only positive amounts are allowed | Reject `amount <= 0`. |
| The amount must be less than or equal to the current balance | Reject `amount > balance`. Equality is valid. |
| Use meaningful names and Java conventions | `FundTransfer` for a class, `accountHolderName` for a field, `transferFunds` for a method. |

The wording about reading balance was corrected during class. The later getter review makes the intended rule clear. **Other classes may read the balance through a method. They cannot write the field directly.**

### Program 7 · Sender-side solution to the class requirements

This solution models the deduction that students were asked to validate. Program 8 adds the receiving account. All amounts in these programs are whole rupees.

```java
class TransferDriver {
    public static void main(String[] args) {
        FundTransfer ft1 = new FundTransfer("Afnan", "00101", 1000);
        int[] requests = {200, 0, -50, 801, 800, 1};
        for (int amount : requests) {
            boolean success = ft1.transferFunds(amount);
            int balance = ft1.getBalance();
            System.out.println(amount + " -> " + success + ", balance = " + balance);
        }
    }
}
class FundTransfer {
    private final String accountHolderName;
    private final String accountNumber;
    private int balance;

    public FundTransfer(String name, String number, int balance) {
        if (name == null || name.isBlank() || number == null || number.isBlank()) {
            throw new IllegalArgumentException("Missing account details");
        }
        if (balance < 0) throw new IllegalArgumentException("Negative opening balance");
        this.accountHolderName = name;
        this.accountNumber = number;
        this.balance = balance;
    }

    public boolean transferFunds(int amount) {
        if (amount <= 0 || amount > this.balance) return false;
        this.balance -= amount;
        return true;
    }

    public int getBalance() { return this.balance; }
}
```

**Output**

```text
200 -> true, balance = 800
0 -> false, balance = 800
-50 -> false, balance = 800
801 -> false, balance = 800
800 -> true, balance = 0
1 -> false, balance = 0
```

### Walk through the solution line by line

1. `new FundTransfer(...)` creates a valid account. The constructor rejects blank details and a negative opening balance. These opening checks are added practice.
2. `private final` makes the holder and number inaccessible to unrelated classes and prevents reassignment after initialization. This example treats those identifiers as fixed.
3. The balance stays mutable because transactions change it. `private` keeps the decision inside FundTransfer.
4. Each loop iteration supplies one new transaction amount. The same account receives all six requests.
5. The guard clause returns immediately on either invalid condition. No field has changed at that point.
6. Subtraction occurs once on the success path. The method returns `true` only after that update.
7. The driver stores the success flag and the balance separately. It decides how to present them.

| Request | Before | Reason | After |
|---:|---:|---|---:|
| 200 | 1,000 | Valid | 800 |
| 0 | 800 | Zero is not positive | 800 |
| −50 | 800 | Negative amount | 800 |
| 801 | 800 | Exceeds available balance by one | 800 |
| 800 | 800 | Exact balance is allowed | 0 |
| 1 | 0 | No balance left | 0 |

**Common mistake** — `amount > 0 || amount <= balance` accepts ₹1,00,000 against ₹1,000 because the first part is true. For a success condition use `amount > 0 && amount <= balance`. For a rejection condition use `amount <= 0 || amount > balance`.

### Program 8 · Transfer between two accounts 🔍 Extended solution

A sender-only deduction leaves a natural question. Where did the money go? This version checks both sides before changing either balance. The result tells the caller why an attempt failed.

```java
class TwoAccountDemo {
    public static void main(String[] args) {
        BankAccount a = new BankAccount("001", 1000);
        BankAccount b = new BankAccount("002", 500);
        System.out.println(a.transferTo(b, 200));
        System.out.println(a.getBalance() + " / " + b.getBalance());
        System.out.println(a.transferTo(b, 801));
        System.out.println(a.transferTo(a, 50));
        System.out.println(a.transferTo(b, -10));
        System.out.println(a.transferTo(b, 800));
        System.out.println(a.getBalance() + " / " + b.getBalance());
        System.out.println("Combined = " + (a.getBalance() + b.getBalance()));
    }
}
class BankAccount {
    enum Result { SUCCESS, INVALID_TARGET, INVALID_AMOUNT, INSUFFICIENT, OVERFLOW }
    private final String number;
    private int balance;

    BankAccount(String number, int opening) {
        if (number == null || number.isBlank() || opening < 0) {
            throw new IllegalArgumentException("Invalid account");
        }
        this.number = number;
        this.balance = opening;
    }

    public Result transferTo(BankAccount target, int amount) {
        if (target == null || number.equals(target.number)) return Result.INVALID_TARGET;
        if (amount <= 0) return Result.INVALID_AMOUNT;
        if (amount > balance) return Result.INSUFFICIENT;
        if (target.balance > Integer.MAX_VALUE - amount) return Result.OVERFLOW;
        this.balance -= amount;
        target.balance += amount;
        return Result.SUCCESS;
    }

    public int getBalance() { return balance; }
}
```

**Output**

```text
SUCCESS
800 / 700
INSUFFICIENT
INVALID_TARGET
INVALID_AMOUNT
SUCCESS
0 / 1500
Combined = 1500
```

**How can BankAccount access `target.balance` if it is private?** The code is inside the class declaring the field.

Java allows the class to access that field on another instance of the same class.

The separate top-level driver cannot do this.

This is a common interview follow-up.

| Stage | Sender | Receiver | Combined |
|---|---:|---:|---:|
| Start | 1,000 | 500 | 1,500 |
| Send 200 | 800 | 700 | 1,500 |
| Three invalid attempts | 800 | 700 | 1,500 |
| Send remaining 800 | 0 | 1,500 | 1,500 |

**Why check overflow first?** If the receiver cannot hold the new value, the sender must keep the money.

Both validations and the overflow check happen before either write.

The combined total stays fixed for a successful transfer in this fee-free example.

**Scope** — This is a single-threaded, in-memory Java exercise.

Deployed payment services need durable transactions and concurrency control.

For fractional amounts, use an appropriate exact representation such as integer paise or `BigDecimal` with a defined rounding policy.

### Program 9 · Automated checks for Program 8 🔍 Extra practice

Save this as `TransferChecks.java` beside `TwoAccountDemo.java`. Compile both with `javac TwoAccountDemo.java TransferChecks.java`. Run `java TransferChecks`.

```java
class TransferChecks {
    static void check(BankAccount a, BankAccount b, int amount,
                      BankAccount.Result expected, int left, int right) {
        BankAccount.Result actual = a.transferTo(b, amount);
        if (actual != expected || a.getBalance() != left ||
                (b != null && b.getBalance() != right)) {
            throw new AssertionError("Failed for amount " + amount);
        }
    }
    public static void main(String[] args) {
        BankAccount a = new BankAccount("A", 1000);
        BankAccount b = new BankAccount("B", 500);
        BankAccount full = new BankAccount("C", Integer.MAX_VALUE);
        check(a, b, 0, BankAccount.Result.INVALID_AMOUNT, 1000, 500);
        check(a, b, -1, BankAccount.Result.INVALID_AMOUNT, 1000, 500);
        check(a, b, 1001, BankAccount.Result.INSUFFICIENT, 1000, 500);
        check(a, null, 1, BankAccount.Result.INVALID_TARGET, 1000, 0);
        check(a, a, 1, BankAccount.Result.INVALID_TARGET, 1000, 1000);
        check(a, full, 1, BankAccount.Result.OVERFLOW, 1000, Integer.MAX_VALUE);
        check(a, b, 200, BankAccount.Result.SUCCESS, 800, 700);
        check(a, b, 800, BankAccount.Result.SUCCESS, 0, 1500);
        check(a, b, 1, BankAccount.Result.INSUFFICIENT, 0, 1500);
        System.out.println("9 transfer checks passed");
    }
}
```

**Output**

```text
9 transfer checks passed
```

The test checks the **result and balances**. A method that returns a rejection after already deducting money fails this test.

The `AssertionError` is thrown explicitly, so the checks work without a JVM assertion flag.

<a id="lesson-27-review"></a>

## 6 🔎 Live code review · What Sir corrected

### Program 10 · Is this.balance compulsory?

Students asked whether `balance` and `this.balance` mean the same thing. Sir preferred the explicit form to make the current object's field easy to recognize.

```java
class ThisDemo {
    private int balance;
    ThisDemo(int balance) { this.balance = balance; }

    void mistakenUpdate(int balance) { balance = balance; }
    void credit(int amount) { balance += amount; }

    public static void main(String[] args) {
        ThisDemo p = new ThisDemo(1000);
        p.mistakenUpdate(500);
        System.out.println(p.balance);
        p.credit(200);
        System.out.println(p.balance);
    }
}
```

**Output**

```text
1000
1200
```

| Expression | Meaning |
|---|---|
| `this.balance = balance` | Assign the constructor parameter to the current object's field. |
| `balance = balance` with a parameter of the same name | Assign the parameter to itself. The field stays unchanged. |
| `balance += amount` with no local balance | The field is found directly. Here it means `this.balance += amount`. |

**Why can main print `p.balance` here?** It is declared inside ThisDemo.

Moving that line to an unrelated driver would cause a visibility error.

Sir's preference for explicit `this` is a readability convention.

Shadowing is the case where qualification changes the meaning.

### Program 11 · Printing is for the reader. Returning is for the caller.

During Akash's screen share, a method printed the balance and the student expected the driver to receive it.

Sir asked who would sit at a production console and read out each customer's balance.

His joke about overusing `sysout` made the distinction memorable.

```java
class ReviewDriver {
    public static void main(String[] args) {
        ReviewAccount ft1 = new ReviewAccount();
        ft1.printBalance();
        double balance = ft1.getTransaction();
        System.out.println("Driver received " + balance);
        System.out.println("Can pay 900? " + (balance >= 900));
    }
}
class ReviewAccount {
    private double balance = 800.0;
    public void printBalance() {
        System.out.println(balance);
    }
    public double getTransaction() {
        return this.balance;
    }
}
```

**Output**

```text
800.0
Driver received 800.0
Can pay 900? false
```

```mermaid
sequenceDiagram
    participant D as Driver
    participant A as ReviewAccount
    participant C as Console
    D->>A: printBalance()
    A->>C: Display 800.0
    A-->>D: Return without a value
    D->>A: getTransaction()
    A-->>D: Return 800.0
    D->>D: Compare with 900
    D->>C: Display decision
```

1. `printBalance()` returns control to the caller without a value. The console displays a number.
2. `getTransaction()` returns a `double`. The name is retained from the classroom review. `getBalance()` describes its job more clearly.
3. The driver saves the result, prints it and uses it in a comparison. That last operation shows why returning matters.
4. `double balance = ft1.printBalance();` cannot compile. A `void` invocation supplies no value for assignment.

**Sir's feedback across the other screen shares**

- Check that the account fields are private. Expose only the reads the requirement calls for.
- Show the getter and its return statement. Know the type of your own field and match the receiving variable to the method result.
- Review every condition. Several submissions checked available balance while missing positivity or another requirement.
- Read the code in the driver and the account class together. Trace where the amount originates, where it changes the field and where the result goes.
- Sir reviewed several screens in succession, asked students to scroll to their conditions and expand a folded section, and joked about one student's bank name. Microphone feedback cut into the closing review.

**Final student question — Is the main purpose of encapsulation data hiding?** Sir agreed that hiding data from direct external access is central. A complete interview answer should add that the class owns the rules for reading and changing its state.

This is why a balance getter is compatible with encapsulation.

**Closing practice** — Sir asked everyone to practise more encapsulation problems before the next session.


<a id="lesson-27-interview"></a>

## 7 🎯 Additional interview practice

### Program 12 · Apply the same principle to Swiggy-style order placement

A customer can request cancellation. A paid order can be confirmed. Which class should decide whether a cancelled order can become paid?

```java
class OrderDemo {
    public static void main(String[] args) {
        Order first = new Order(450);
        System.out.println(first.confirmPayment(400));
        System.out.println(first.getStatus());
        System.out.println(first.confirmPayment(450));
        System.out.println(first.getStatus());
        System.out.println(first.confirmPayment(450));
        Order second = new Order(450);
        second.cancel();
        System.out.println(second.confirmPayment(450));
        System.out.println(second.getStatus());
    }
}
class Order {
    enum Status { PENDING, PAID, CANCELLED }
    private final int total;
    private Status status = Status.PENDING;

    Order(int total) {
        if (total <= 0) throw new IllegalArgumentException("Invalid total");
        this.total = total;
    }
    boolean confirmPayment(int received) {
        if (status != Status.PENDING || received != total) return false;
        status = Status.PAID;
        return true;
    }
    void cancel() {
        if (status == Status.PENDING) status = Status.CANCELLED;
    }
    Status getStatus() { return status; }
}
```

**Output**

```text
false
PENDING
true
PAID
false
false
CANCELLED
```

The first order rejects ₹400 and stays pending.

The correct ₹450 confirmation succeeds once. A repeat confirmation fails.

Cancellation closes the second order in this simplified model. A caller cannot set status directly.

In a backend, the confirmation must come from a verified payment result.

Matching a number alone is insufficient proof of payment.

### Program 13 · Can a getter leak private data?

```java
import java.util.ArrayList;
import java.util.List;

class HistoryDemo {
    public static void main(String[] args) {
        History history = new History();
        List<String> snapshot = history.entries();
        history.record("Credit 200");
        System.out.println(snapshot);
        System.out.println(history.entries());
        try {
            history.entries().clear();
        } catch (UnsupportedOperationException ex) {
            System.out.println("External edit rejected");
        }
        System.out.println(history.entries());
    }
}
class History {
    private final List<String> items = new ArrayList<>();
    void record(String entry) { items.add(entry); }
    List<String> entries() { return List.copyOf(items); }
}
```

**Output**

```text
[]
[Credit 200]
External edit rejected
[Credit 200]
```

**Connect this with Day 26** — `final` prevents reassignment of the list field.

The list itself remains mutable.

If the getter returned `items`, a caller could clear the original list. `List.copyOf` gives callers an unmodifiable snapshot.

It is a shallow copy, which works here because String elements are immutable. A real ledger would also restrict who can record entries.

### Quick interview answers

| Question | A precise answer |
|---|---|
| Is a class with fields and methods automatically well encapsulated? | No. It must control access and preserve its rules across all exposed operations. |
| Does every private field need a getter and a setter? | No. Provide only the operations required by callers. A computed value may have a getter without any setter. |
| Can a getter be public while the field is private? | Yes. A controlled read can be allowed while direct assignment remains prohibited. |
| Can a method that modifies state return void? | Yes. Return a result when the caller needs to make a decision based on the outcome. |
| How does encapsulation improve maintainability? | A validation rule has one owner. Callers use a stable operation while its implementation can evolve. |
| Does private make a field immutable? | No. Code with access can still change it. Immutability needs preventing observable state changes after construction. |
| Why use a constructor as well as methods? | Constructors establish a valid starting state. Methods preserve it as the object is used. |
| Is data hiding the same as encryption? | No. Java access control limits which code can directly access a member. It does not encrypt the stored value. |
| How would you test this class? | Check normal input, zero, negative amounts, the exact balance, one above the balance and unchanged state on failure. |

### Compiler lab · Predict the error before hovering in Eclipse

| Experiment | Reason for rejection |
|---|---|
| In Program 4, add `payment.balance = 999;` to Driver. | The balance is private in another top-level class. |
| In Program 4, print `payment.balance` directly from Driver. | Private access restricts reads as well as writes. |
| In Program 11, assign `ft1.printBalance()` to a double. | A void method provides no value to assign. |
| In Program 7, assign another number to `this.accountNumber` inside `transferFunds`. | The final field was already initialized by the constructor. |

### Practice without looking at the answers

1. **Student marks** — Accept 0 through 100. After rejecting 101, the previous mark should still be readable.
2. **Inventory** — A product has 12 units. Sell 12, then request one more. Prevent negative stock and reject negative restocks.
3. **OTT subscription** — Carry over the Day 27 viewer example. Hide the plan and expose only permitted upgrades. Reject a repeated upgrade.
4. **Food order** — Extend Program 12 with a delivered state. Decide whether a cancelled order can be delivered and write a test for your rule.
5. **Transaction history** — Add a read-only list of successful transfers to Program 8. Ensure failed requests leave both the balance and history unchanged.

### One-minute revision

- **State** belongs to an object. A method should enforce the rules for changing it.
- **Private** blocks direct access from unrelated classes. Poorly designed public methods can still allow invalid changes.
- **Getter** returns a value. **Mutator** requests a change. **Driver** uses the outcome.
- **Valid debit** needs `amount > 0 && amount <= balance`.
- **Best design check** — Try to break the rule through every exposed method and through the constructor. A rejected request should leave the object valid.

### 📚 References for the added Java explanations

[Java 21 · Access control](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.6) · [Return statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.17) · [Classes and fields](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) · [List.copyOf](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html#copyOf(java.util.Collection))

---

[← Previous](26-Static-and-Instance-Initialization-Blocks-Day-27.md) · [Class index](README.md) · [Next →](28-Understanding-Inheritance-Day-29.md)
