<a id="lesson-17"></a>

## 17 - Control Flow - If, Else If and Else - Day 18

[← Previous](16-Constructor-Chaining-Use-Cases-Day-17.md) · [Class index](README.md) · [Next →](18-Arrays-and-For-Loops-Day-19.md)

**📖 How does an if-else chain work?**

An `if` statement runs code when its condition is true.

Java checks the conditions in order. In one chain, it runs the first matching branch. The final `else` handles the remaining cases.

**💡 Example** — If 6 or more tickets get 15% off and 3 or more get 10%, check 6 first. Otherwise 6 tickets could get only 10%.

# ☕ 17 - Control Flow — if, else if, and else day 18

**Kodewala Java | Day 18**

A passenger count of **6** is allowed. A count of **7** must be rejected.

An airfare of **₹10,000** earns ₹1,000 off, but ₹10,001 reaches the discount cap.

The skill in this class is turning words such as **above**, **at most** and **otherwise** into Java conditions that work at the boundaries.

[Control flow](#lesson-17-flow) · [Booking](#lesson-17-booking) · [Methods and memory](#lesson-17-methods) · [Trip planner](#lesson-17-trip) · [Discount challenge](#lesson-17-discount) · [Code review](#lesson-17-review) · [Practice](#lesson-17-practice)

> **Source and scope** — These notes follow the uploaded Day 18 captions in lecture order. Sir’s examples, classroom exchanges and code reviews are paraphrased. The Java programs reconstruct the spoken requirements. Screen-only details, exact variable names and the original PNR were unavailable. **Extra** sections expand the lesson with tests or alternative implementations. Travel, ticketing and discount rules are classroom scenarios.

**How to run the examples** — Each block is a separate Java file.

In Eclipse, use a separate class for each named example and choose **Run As → Java Application**.

On Java 21 you can also run a source file directly with `java FareCheck.java`.

The first class in each file contains `main`.

Read the rule, predict the output and then step through the code.

<a id="lesson-17-flow"></a>

## 🟦 1. What is control flow?

Rain moved this class online.

After checking the audio and asking students to report network problems, Sir opened with a travel decision.

If the fare is low enough, book a flight.

If time is short, flying might also make sense.

With less money, take a train.

He joked that with plenty of time and no money, you could walk.

**Control flow** is the order in which a program executes statements.

Java normally executes statements in sequence. A decision can select a branch, a loop can repeat work and a method can return control to its caller.

| Interview term | Definition | In the travel example |
|---|---|---|
| Statement | An instruction that Java executes | Print a travel suggestion |
| Expression | Code that evaluates to a value | `fare < 5000` |
| Condition | An expression used to make a true-or-false decision | Is the fare below ₹5,000? |
| Boolean | A logical value that is either `true` or `false` | ₹4,999 passes that test |
| Block | Statements grouped between curly braces | The code that recommends a flight |
| Branch | One path selected by a decision | Fly, take the train or stay home |
| Execution path | The sequence of statements actually reached in one run | Check fare → choose flight → continue |
| Business rule | A requirement that decides what an application should do | Reject a booking above the group limit |

In Sir’s drawing, **yellow** identified the question and **green** identified the work to perform. Keep those two parts separate when you read a requirement.

```mermaid
flowchart TD
    A["Read fare"] --> B{"Fare below ₹5,000?"}
    B -->|Yes| C["Suggest a flight"]
    B -->|No| D["Skip the flight suggestion"]
    C --> E["Continue with the next statement"]
    D --> E
    style B fill:#fef3c7,color:#713f12
    style C fill:#dcfce7,color:#14532d
    style E fill:#dbeafe,color:#1e3a8a
```

### Translate English into an exact comparison

| Requirement | Java | What happens at equality? |
|---|---|---|
| More than 60% marks | `marks > 60` | 60 fails |
| At least 60% | `marks >= 60` | 60 passes |
| Flight below ₹5,000 | `fare < 5000` | ₹5,000 fails |
| At most six passengers | `passengers <= 6` | Six passes |
| Reject above six | `passengers > 6` | Six is safe from this rejection |
| Exactly six | `passengers == 6` | Only six passes |
| Any count other than six | `passengers != 6` | Six fails |

**Extra clarification** — Sir used both “minimum purchase ₹2,000” and “above ₹2,000” when discussing a ₹100 coupon. Those rules differ at ₹2,000. A developer should settle that question before implementing the offer. In the examples below, **above** means strictly greater.

## 🟩 2. A single if statement

**Definition** — An `if` statement evaluates a boolean condition.

When it is true, Java runs the controlled statement or block.

When it is false, Java skips the block.

Either path can continue to the code following the block.

#### Program 1 · `FareCheck.java`

```java
class FareCheck {
    public static void main(String[] args) {
        int fare = 4999;
        if (fare < 5000) {
            System.out.println("Flight fits the budget");
        }
        System.out.println("Fare checked");
    }
}
```

**Output**

```text
Flight fits the budget
Fare checked
```

**Walkthrough** — The first line stores the input.

The comparison is true, so the first print runs.

The last statement is outside the braces.

Change the fare to 5000 and only `Fare checked` appears. A false condition does not end a method.

### Extra demonstration — Independent decisions

Suppose the program must check a student’s marks and a separate shopping coupon. These decisions are independent. Passing one test should never prevent checking the other.

#### Program 2 · `IndependentChecks.java`

```java
class IndependentChecks {
    public static void main(String[] args) {
        int marks = 61;
        int orderValue = 2001;
        if (marks > 60) {
            System.out.println("Student shortlisted");
        }
        if (orderValue > 2000) {
            System.out.println("Coupon applied");
            orderValue -= 100;
        }
        System.out.println("Pay " + orderValue);
    }
}
```

**Output**

```text
Student shortlisted
Coupon applied
Pay 1901
```

**Walkthrough** — Both blocks run. `orderValue -= 100` subtracts the discount and stores the result.

An `else if` in place of the second `if` would skip the coupon whenever the marks test succeeded.

That would incorrectly connect unrelated decisions.

**Syntax traps**

- `=` assigns a value. `==` compares values. Java needs a boolean result in an `if` condition, so `if (marks)` fails when `marks` is an integer.
- The semicolon in `if (marks > 60);` creates an empty controlled statement. A following block then runs independently.
- Without braces an `if` controls only the next statement. Adding another indented line does not put it inside the branch.
- If a boolean variable already holds the answer, `if (confirmed)` directly tests it.

<a id="lesson-17-booking"></a>

## 🚆 3. Booking system — Begin with the rejection case

Sir created a project and a booking class.

His requirement was to take a source, a destination and a passenger count.

In the example, a single **PNR** (Passenger Name Record) can cover at most six passengers. A larger group needs another booking.

### Design the method before writing the branch

| Part | Example | Purpose |
|---|---|---|
| Class | `BookingFirstPass` | Groups related booking operations |
| Method | `bookTicket` | Attempts one booking |
| Parameters | `String from, String to, int passengers` | Names and types accepted by the method |
| Arguments | `"Bangalore", "Delhi", 7` | Actual values supplied in this call |
| Return type | `String` | Holds the sample PNR when successful |
| Local variable | `String pnr = null` | Keeps the result inside this invocation |
| Caller | `main` | Supplies the arguments and receives the result |

**Method** — A named block of code declared in a class that can accept parameters, perform a task and optionally return a value. **Return type** states the kind of result promised to the caller. A `void` method returns no value.

Sir started by thinking about the operation and then selected a string result because the caller needed the PNR.

He recommended putting meaningful comments around business rules and documenting what a method returns.

### First version — Deliberately incomplete

Recreate the moment in class before Sir added the success branch. Predict the result for five passengers.

#### Program 3 · `BookingFirstPass.java`

```java
class BookingFirstPass {
    public static void main(String[] args) {
        BookingFirstPass service = new BookingFirstPass();
        System.out.println(service.bookTicket("Bangalore", "Delhi", 7));
        System.out.println(service.bookTicket("Bangalore", "Delhi", 5));
    }
    String bookTicket(String from, String to, int passengers) {
        String pnr = null;
        if (passengers > 6) {
            System.out.println("Maximum six passengers per PNR");
        }
        return pnr;
    }
}
```

**Output**

```text
Maximum six passengers per PNR
null
null
```

**Walkthrough** — The first call prints a rejection, then the caller prints the returned null reference.

The second call skips the rejection.

Nothing assigns a success value, so the second call returns null as well. **Skipping a rejection does not automatically create a booking.**

### Line-by-line debug trace

| Step | 7 passengers | 5 passengers |
|---|---|---|
| Enter method | New local variables | Another fresh set of local variables |
| Initialize `pnr` | `null` | `null` |
| Evaluate `passengers > 6` | `true` | `false` |
| Rejection print | Runs | Skipped |
| Value at `return pnr` | `null` | `null` |

**What is `null`?** A special reference value showing that a variable currently points to no object. It differs from an empty string `""`, which is a real String object. Printing a null reference can display `null`. Calling `pnr.length()` on that reference would throw a `NullPointerException`.

**Why did the editor complain about a missing return?** A non-void method cannot fall off the end without producing its promised value.

Returning only inside a single `if` leaves the false path uncovered.

Also, local variables must be definitely assigned before being read.

Initializing `pnr` solved the assignment problem.

The success branch still needed to be written.

<a id="lesson-17-methods"></a>

## 🧩 4. Student doubt — Why do we need non-static methods?

Sir paused to answer a question asked before the class.

Different users can have different account data. A method that debits one person’s balance needs to know which account it belongs to.

An interest calculation that uses only the amount and rate supplied by the caller can be a class-level utility.

| Property | Static method | Instance method |
|---|---|---|
| Definition | A method associated with the class | A method invoked on an object |
| Typical invocation | `AccountDemo.interest(1000, 5)` | `first.debit(200)` |
| Current object | No implicit `this` | `this` denotes the receiving object |
| Instance fields | Needs an object reference | Can access its own fields directly |
| Useful example | Compute a percentage | Change one account’s balance |

### Extra runnable illustration of Sir’s banking example

#### Program 4 · `AccountDemo.java`

```java
class AccountDemo {
    public static void main(String[] args) {
        AccountDemo first = new AccountDemo();
        AccountDemo second = new AccountDemo();
        first.balance = 1000;
        second.balance = 700;
        first.debit(200);
        System.out.println(first.balance);
        System.out.println(second.balance);
        System.out.println(AccountDemo.interest(1000, 5));
    }
    int balance;
    void debit(int amount) {
        this.balance -= amount;
    }
    static double interest(int principal, int percent) {
        return principal * (percent / 100.0);
    }
}
```

**Output**

```text
800
700
50.0
```

**Walkthrough** — The two `new` expressions create distinct objects.

The call `first.debit(200)` makes `this` refer to the first account.

Subtracting 200 leaves it with 800.

The other account remains at 700.

The static method computes one period’s simple interest from its parameters.

This small example omits transaction validation.

### Conceptual memory view after the debit

```mermaid
flowchart LR
    subgraph M["main · local references"]
        F["first"]
        S["second"]
    end
    subgraph H["Heap · two objects"]
        A["Account A · balance 800"]
        B["Account B · balance 700"]
    end
    F --> A
    S --> B
    style A fill:#dcfce7,color:#14532d
    style B fill:#dbeafe,color:#1e3a8a
```

**Extra clarification** — Having parameters does not force a method to be static.

An instance method can use parameters and object state together. A static method can work with an object explicitly passed to it.

Choose the design based on what the operation belongs to.

**Can the caller use a different variable name?** Yes.

The method may return a local variable called `pnr` and the caller may store that value in `bookingReference`.

Names have local scope.

The receiving type must be compatible with the returned value.

## 🟨 5. Adding else — Two alternative outcomes

Sir used the example of visiting a friend. If the book is available, read it. Otherwise, buy a copy and read it. The decision decides which action happens first.

**Definition** — An `if-else` statement chooses between two branches using one condition.

Exactly one branch is entered when the condition evaluates normally.

The `else` branch has no separate condition.

### Booking with the missing success path restored

#### Program 5 · `BookingDemo.java`

```java
class BookingDemo {
    public static void main(String[] args) {
        BookingDemo service = new BookingDemo();
        String bookingReference = service.bookTicket("Bangalore", "Delhi", 5);
        System.out.println("PNR = " + bookingReference);
        System.out.println("PNR = " + service.bookTicket("Bangalore", "Delhi", 15));
    }
    String bookTicket(String from, String to, int passengers) {
        String pnr;
        if (passengers > 6) {
            System.out.println("Group exceeds the limit");
            pnr = null;
        } else {
            System.out.println(from + " to " + to + " confirmed");
            pnr = "DEMO123";
        }
        return pnr;
    }
}
```

**Output**

```text
Bangalore to Delhi confirmed
PNR = DEMO123
Group exceeds the limit
PNR = null
```

**Walkthrough** — Both branches now assign `pnr` before the common return.

The first call takes the success path.

The second takes the rejection path. `DEMO123` stands in for a generated booking reference.

This demonstration assumes a positive passenger count.

```mermaid
flowchart TD
    A["Call bookTicket"] --> B{"Passengers greater than 6?"}
    B -->|Yes| C["Print rejection and assign null"]
    B -->|No| D["Confirm and assign sample PNR"]
    C --> E["Return pnr"]
    D --> E
    E --> F["Caller receives bookingReference"]
    style B fill:#fef3c7,color:#713f12
    style C fill:#fee2e2,color:#991b1b
    style D fill:#dcfce7,color:#14532d
```

### Recreate the Eclipse debugging session

1. Set a breakpoint on the condition. Start **Debug As → Java Application** and use **F5** to step into the method when paused at its call.
2. Inspect `from`, `to` and `passengers` in the Variables view. Change the call between runs to try 7, 5 and 15.
3. Select `passengers > 6` and press **Ctrl + Shift + I** to inspect the boolean result while paused in that scope.
4. Use **F6** to step over the next statement. Observe which print statement is reached and what `pnr` contains just before returning.
5. Return to the caller and inspect the variable that received the result. A highlighted line usually marks the next statement to execute.

### Extra boundary test — Zero and negative passengers

`passengers > 6` rejects large groups but lets 0 and −1 through. Add a lower bound for a complete validity check.

#### Program 6 · `PassengerRange.java`

```java
class PassengerRange {
    public static void main(String[] args) {
        System.out.println(allowed(-1));
        System.out.println(allowed(0));
        System.out.println(allowed(1));
        System.out.println(allowed(6));
        System.out.println(allowed(7));
    }
    static boolean allowed(int passengers) {
        return passengers >= 1 && passengers <= 6;
    }
}
```

**Output**

```text
false
false
true
true
false
```

**Walkthrough** — `&&` needs both comparisons to succeed. Java stops evaluating the expression as soon as the first comparison is false. The equivalent rejection rule is `passengers < 1 || passengers > 6`. With `||`, one true comparison is enough.

<a id="lesson-17-trip"></a>

## 🧳 6. Multiple alternatives with else if

Two outcomes were enough for the booking limit. The next requirement has four possible suggestions. Sir asked what should happen at budgets such as ₹500, ₹1,100, ₹3,000, ₹3,500 and ₹8,000.

**Else-if ladder** — A sequence of conditional branches evaluated from top to bottom.

Java enters the first branch whose test succeeds and skips the remaining alternatives. A final `else` handles whatever is left.

Without that final branch, zero branches can execute.

**Important distinction** — Several conditions may be **evaluated** in one run. At most one branch body is **executed** in a single ladder. Watch those two counts separately in the debugger.

| Budget rule | Exact interval | Recommendation |
|---|---|---|
| At most ₹1,000 | 0 through 1,000 | Stay home |
| Above ₹1,000 through ₹3,000 | 1,001–3,000 for integer budgets | Visit Lalbagh or see a movie |
| Above ₹3,000 through ₹5,000 | 3,001–5,000 | Hire a taxi and visit Mysore |
| Above ₹5,000 | 5,001 upward | Visit Goa |

The captions alternate between “less than 5,000” and “above 5,000” for adjacent ranges. This reconstruction includes exactly ₹5,000 in the Mysore range so that no budget falls through a gap. The numbers show the lesson and are not current travel prices.

### Reconstruct the trip planner

Sir passed a route and a budget from the driver. The **budget** chooses the branch. The source and destination provide travel context.

#### Program 7 · `TripPlanner.java`

```java
class TripPlanner {
    public static void main(String[] args) {
        TripPlanner planner = new TripPlanner();
        String response = planner.suggestPlan("Bangalore", "Goa", 400);
        System.out.println(response);
        System.out.println(planner.suggestPlan("Bangalore", "Goa", 2100));
        System.out.println(planner.suggestPlan("Bangalore", "Goa", 3200));
        System.out.println(planner.suggestPlan("Bangalore", "Goa", 6000));
    }
    String suggestPlan(String source, String destination, int budget) {
        String suggestion;
        if (budget <= 1000) {
            suggestion = "Stay home";
        } else if (budget > 1000 && budget <= 3000) {
            suggestion = "Visit Lalbagh or watch a movie in " + source;
        } else if (budget > 3000 && budget <= 5000) {
            suggestion = "Hire a taxi and visit Mysore";
        } else {
            suggestion = "Visit " + destination;
        }
        return suggestion;
    }
}
```

**Output**

```text
Stay home
Visit Lalbagh or watch a movie in Bangalore
Hire a taxi and visit Mysore
Visit Goa
```

**Walkthrough** — The driver creates a planner once.

Each invocation gets a new `budget` and a fresh local `suggestion`.

All paths assign the variable, so no initial null value is necessary.

The method returns a string and the driver decides when to display it.

### Follow Sir’s ₹3,250 debug run

```mermaid
flowchart TD
    A["budget = 3250"] --> B{"At most 1000?"}
    B -->|Yes| H["Home"]
    B -->|No| C{"At most 3000?"}
    C -->|Yes| L["Lalbagh or movie"]
    C -->|No| D{"At most 5000?"}
    D -->|Yes| M["Mysore"]
    D -->|No| G["Goa"]
    style A fill:#dbeafe,color:#1e3a8a
    style M fill:#dcfce7,color:#14532d
```

1. `3250 <= 1000` is false. Java skips the first assignment.
2. `3250 > 1000` is true but `3250 <= 3000` is false. The combined test fails.
3. `3250 > 3000` and `3250 <= 5000` are both true. The third branch assigns the Mysore suggestion.
4. The final `else` is skipped. The method returns the assigned suggestion to the driver.

| Input | First test | Second test | Third test | Returned destination |
|---:|---|---|---|---|
| ₹400 or ₹1,000 | True | Skipped | Skipped | Home |
| ₹2,100 or ₹3,000 | False | True | Skipped | Local outing |
| ₹3,200 or ₹3,250 | False | False | True | Mysore |
| ₹5,000 | False | False | True | Mysore |
| ₹6,000 or ₹20,000 | False | False | False | Goa |

### Why was the same message printed twice?

During the demo, Sir printed the suggestion in the method and printed the returned string again in the driver. Here is a small reproduction.

#### Program 8 · `DoublePrint.java`

```java
class DoublePrint {
    public static void main(String[] args) {
        String answer = suggest();
        System.out.println(answer);
    }
    static String suggest() {
        String suggestion = "Stay home";
        System.out.println(suggestion);
        return suggestion;
    }
}
```

**Output**

```text
Stay home
Stay home
```

**Walkthrough** — The method executes once.

Its own print produces the first line. `return` carries the string back without printing.

The caller’s print produces the second line.

Remove the print inside `suggest` to keep a single output.

### Extra — Simplify a ladder using earlier failures

When the first check fails, we already know the budget exceeds ₹1,000.

We can omit that lower bound in the next check.

An early `return` also leaves the method immediately, so later tests apply only to inputs that remain.

#### Program 9 · `BudgetEdges.java`

```java
class BudgetEdges {
    public static void main(String[] args) {
        System.out.println(plan(-1));
        System.out.println(plan(1000));
        System.out.println(plan(1001));
        System.out.println(plan(3000));
        System.out.println(plan(3001));
        System.out.println(plan(5000));
        System.out.println(plan(5001));
    }
    static String plan(int budget) {
        if (budget < 0) return "Invalid";
        if (budget <= 1000) return "Home";
        if (budget <= 3000) return "Local";
        if (budget <= 5000) return "Mysore";
        return "Goa";
    }
}
```

**Output**

```text
Invalid
Home
Local
Local
Mysore
Mysore
Goa
```

**Walkthrough** — The negative check is an added guard clause. A **guard clause** handles a special or invalid case early so the normal logic remains easy to read. The ascending order matters. Testing `budget <= 5000` before the smaller ranges would absorb all three lower categories.

### Extra — Why separate if statements can surprise you

#### Program 10 · `OverlappingRules.java`

```java
class OverlappingRules {
    public static void main(String[] args) {
        int budget = 400;
        if (budget <= 1000) System.out.println("Home");
        if (budget <= 3000) System.out.println("Local");
        if (budget <= 5000) System.out.println("Mysore");
        else System.out.println("Goa");
    }
}
```

**Output**

```text
Home
Local
Mysore
```

**Walkthrough** — All three comparisons are true.

The last `else` belongs to the nearest unmatched `if`.

Use a ladder when the output must be one recommendation.

Use independent tests when several actions can legitimately apply.

<a id="lesson-17-discount"></a>

## ✈️ 7. MakeMyTrip discount challenge

Sir asked students to listen to the entire requirement before coding.

He allowed **12 minutes** and said he would review the design, calculation and return value.

The driver must be able to use the discount in a later calculation.

**Caption clarification** — The middle percentage was initially spoken as 5% and then revised to 10%.

The later review refers to 10% and 15%.

These programs follow the final discussion, use ₹1,250 as the maximum per customer and give exactly ₹10,000 the 10% rate.

| Airfare | Discount rate | Example |
|---|---:|---|
| ₹0 through ₹5,000 | 0% | ₹5,000 → ₹0 |
| Above ₹5,000 through ₹10,000 | 10% | ₹7,884 → ₹788.40 |
| Above ₹10,000 | 15% before the cap | ₹15,000 → ₹2,250 before the cap |
| Any valid fare | At most ₹1,250 | ₹15,000 → ₹1,250 after the cap |
| Negative fare | Invalid | Reject −1 before selecting a slab |

**Slab** means a range of inputs sharing one rule. **Cap** means the maximum permitted result. Here one rate applies to the whole airfare. The cap is applied after calculating that percentage.

| Quantity | Formula for ₹15,000 | Result |
|---|---|---:|
| Gross fare | User input | ₹15,000 |
| Raw discount | 15,000 × 15 ÷ 100 | ₹2,250 |
| Allowed discount | Smaller of 2,250 and 1,250 | ₹1,250 |
| Final payable fare | 15,000 − 1,250 | ₹13,750 |

### Extra — Three versions of the same arithmetic

The ₹7,884 example is included to show why assigning an expression to a `double` does not undo integer division.

#### Program 11 · `DiscountMath.java`

```java
class DiscountMath {
    public static void main(String[] args) {
        int fare = 7884;
        double first = fare * (10 / 100);
        double second = fare * 10 / 100;
        double third = fare * 10.0 / 100;
        System.out.println(first);
        System.out.println(second);
        System.out.println(third);
    }
}
```

**Output**

```text
0.0
788.0
788.4
```

**Walkthrough** — In the first expression, integer division evaluates `10 / 100` to 0.

In the second, `78840 / 100` truncates the fraction.

In the third, `10.0` causes floating-point arithmetic before division.

The correct discount is ₹788.40.

Two decimal places are a formatting choice.

## 🧑‍💻 8. Complete worked solution with driver and calculator

**Single responsibility** means a class has one main reason to change.

The calculator owns fare rules.

The driver owns example inputs and output formatting.

Changing how amounts print should leave the business rules untouched.

**Read the contract first** — `calculateDiscount` accepts a valid finite fare, returns the discount amount and rejects invalid values.

It does not return the final fare.

The exception and finite-number check are extra defensive handling for the corner cases raised in class.

#### Program 12 · `DiscountDemo.java`

```java
class DiscountDemo {
    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();
        show(calculator, 5000);
        show(calculator, 7884);
        show(calculator, 10000);
        show(calculator, 10001);
        show(calculator, 15000);
        show(calculator, 20000);
    }
    static void show(DiscountCalculator calculator, double fare) {
        double discount = calculator.calculateDiscount(fare);
        double payable = fare - discount;
        System.out.printf(java.util.Locale.ROOT,
            "Fare %.2f | Discount %.2f | Pay %.2f%n", fare, discount, payable);
    }
}
class DiscountCalculator {
    double calculateDiscount(double fare) {
        if (!Double.isFinite(fare) || fare < 0) {
            throw new IllegalArgumentException("Invalid fare");
        }
        double discount;
        if (fare <= 5000) {
            discount = 0;
        } else if (fare <= 10000) {
            discount = fare * 0.10;
        } else {
            discount = fare * 0.15;
        }
        // Maximum discount for one customer
        if (discount > 1250) {
            discount = 1250;
        }
        return discount;
    }
}
```

**Output**

```text
Fare 5000.00 | Discount 0.00 | Pay 5000.00
Fare 7884.00 | Discount 788.40 | Pay 7095.60
Fare 10000.00 | Discount 1000.00 | Pay 9000.00
Fare 10001.00 | Discount 1250.00 | Pay 8751.00
Fare 15000.00 | Discount 1250.00 | Pay 13750.00
Fare 20000.00 | Discount 1250.00 | Pay 18750.00
```

**Walkthrough** — The second class can live in the same source file for this demo. In an Eclipse project the two classes can also be kept in separate files in the same package. Run the driver.

### Walk through the important lines

1. `new DiscountCalculator()` creates a service object. The driver reuses it across the sample fares.
2. Each `show` call passes one fare and the calculator reference. The method waits for `calculateDiscount` to return before computing the final bill.
3. `!Double.isFinite(fare)` checks for a non-finite number. The `||` operator also catches a negative fare. An exception stops this invocation before any discount can be applied.
4. The ladder assigns exactly one raw discount. Equality is handled by the upper bounds. The last branch covers fares above ₹10,000.
5. The cap is a **separate if**. It must run after the selected branch. Attaching it as another alternative would prevent a matched fare from being capped.
6. `return discount` sends a number to `show`. That method can subtract it from the fare and format three values using `%.2f`.
7. `%n` ends the output line. The locale argument makes the decimal point predictable for this sample.

```mermaid
flowchart TD
    A["Driver supplies fare"] --> B{"Valid fare?"}
    B -->|No| X["Reject input"]
    B -->|Yes| C{"At most 5000?"}
    C -->|Yes| D["Discount = 0"]
    C -->|No| E{"At most 10000?"}
    E -->|Yes| F["Calculate 10%"]
    E -->|No| G["Calculate 15%"]
    D --> H{"Discount above 1250?"}
    F --> H
    G --> H
    H -->|Yes| I["Set discount to 1250"]
    H -->|No| J["Return discount"]
    I --> J
    J --> K["Driver subtracts discount"]
    style X fill:#fee2e2,color:#991b1b
    style H fill:#fef3c7,color:#713f12
    style J fill:#dcfce7,color:#14532d
```

### Dry run with intermediate values

| Fare | ≤ 5,000? | ≤ 10,000? | Before cap | After cap | Payable |
|---:|---|---|---:|---:|---:|
| 5,000 | Yes | Skipped | 0 | 0 | 5,000 |
| 5,001 | No | Yes | 500.10 | 500.10 | 4,500.90 |
| 7,884 | No | Yes | 788.40 | 788.40 | 7,095.60 |
| 10,000 | No | Yes | 1,000 | 1,000 | 9,000 |
| 10,001 | No | No | 1,500.15 | 1,250 | 8,751 |
| 20,000 | No | No | 3,000 | 1,250 | 18,750 |

**Extra observation** — A fare just above ₹10,000 already has a raw 15% discount above ₹1,500.

Every fare in the third slab therefore hits the cap.

The payable amount drops at the slab boundary.

Ask the business owner whether that jump is intentional before changing a stated rule.

**Precision note** — This exercise uses `double` to keep the control flow visible.

Binary floating-point does not represent every decimal fraction exactly.

For exact currency calculations define the rounding policy and use integer minor units or `BigDecimal`.

<a id="lesson-17-review"></a>

## 🔍 9. Screen-sharing review and student questions

Sir called students in groups and checked their classes, method names, test values and return types. He asked several students to run ₹15,000 or ₹20,000. A particularly useful test was **−1**.

| Question or issue | Sir’s feedback and the reason |
|---|---|
| Where is the driver? | Show where the calculation is called and what the caller receives. |
| The program prints “10% discount”. Is that enough? | The method must calculate the amount. The caller cannot subtract a printed message from a fare. |
| Can I return a String? | Use a numeric type for the discount. Format text at the display boundary. |
| Why avoid `void` here? | A void calculator supplies no number to the caller. A display-only method such as `show` can use void. |
| The percentage works. Why test ₹20,000? | It produces ₹3,000 before the cap, so a missing maximum becomes obvious. |
| Should my method start with a capital letter? | Use `calculateDiscount`. Lower camel case is the method naming convention. Case sensitivity explains why different spellings identify different names. |
| Why test −1? | A negative fare can accidentally fall into the first slab and look like a normal transaction. Handle it explicitly. |
| What should a comment explain? | A rule such as the per-customer limit or a reason for a decision. Repeating an obvious assignment adds little. |

Sir also showed how double-clicking the editor tab can maximize the code view.

During a review he asked whether a solution was written using ChatGPT.

The student said they wrote it themselves.

The discussion returned to the capital letter in the method name and the importance of being able to explain the code.

### Extra — Make invalid inputs visible without stopping the other tests

#### Program 13 · `FareValidation.java`

```java
class FareValidation {
    public static void main(String[] args) {
        check(-1);
        check(0);
        check(5001);
        check(Double.NaN);
    }
    static void check(double fare) {
        if (!Double.isFinite(fare) || fare < 0) {
            System.out.println("Rejected");
            return;
        }
        System.out.println("Accepted " + fare);
    }
}
```

**Output**

```text
Rejected
Accepted 0.0
Accepted 5001.0
Rejected
```

**Walkthrough** — The early `return;` ends this `void` helper call only.

The driver still calls the helper with the next value.

This small validation exercise uses a printed status.

The calculator above signals invalid input with an exception so callers cannot mistake a rejection for a discount.

<a id="lesson-17-practice"></a>

## 📚 10. Homework — Apply the same reasoning to a new business

Sir suggested an Amazon or Flipkart calculation, a product tax calculation or a three-slab exercise. The goal was to get comfortable with `if`, `else if` and `else` before the next class on loops.

### Extra solved practice — A fictional delivery charge

For practice, reject negative order values, charge ₹60 below ₹500, charge ₹30 from ₹500 up to ₹999 and offer free delivery from ₹1,000. These are invented practice rates.

#### Program 14 · `DeliveryFee.java`

```java
class DeliveryFee {
    public static void main(String[] args) {
        System.out.println(fee(499));
        System.out.println(fee(500));
        System.out.println(fee(999));
        System.out.println(fee(1000));
    }
    static int fee(int orderValue) {
        if (orderValue < 0) throw new IllegalArgumentException("Invalid order");
        if (orderValue < 500) {
            return 60;
        } else if (orderValue < 1000) {
            return 30;
        } else {
            return 0;
        }
    }
}
```

**Output**

```text
60
30
30
0
```

**Walkthrough** — Trace 500 carefully.

The first price condition fails at equality.

The next succeeds, so 30 is returned.

At 1000 both are false and the fallback returns zero.

The caller can now add the fee to the order total.

### Try these independently

- [ ] **Marks filter** — Shortlist students scoring more than 60%. Reject impossible percentages before checking eligibility. Test −1, 0, 60, 61, 100 and 101.
- [ ] **Coupon wording** — Implement “above ₹2,000” and “at least ₹2,000” as two methods. Find the one whole-rupee input where the results differ.
- [ ] **Booking** — Distinguish an invalid passenger count from a group that needs multiple bookings. Explain where exactly six goes.
- [ ] **Three-slab tax exercise** — Choose fictional practice rates. Write all boundaries on paper, calculate the tax amount and return it to a separate driver.
- [ ] **Debugging** — Predict how many tests run for each trip budget. Check those predictions with the Eclipse debugger.

## 🎓 11. Interview revision

| Question | Answer to practise |
|---|---|
| Can an `if` exist without `else`? | Yes. When false, control moves to the next statement after the block. |
| Can a ladder execute no branch? | Yes, if all tests fail and there is no final else. |
| Why test narrow conditions before broader ones? | A broad earlier condition can absorb values intended for a later branch. |
| How does `&&` differ from `||`? | AND needs both conditions. OR needs at least one. Both can skip the right operand when the result is already known. |
| Why is an extra `if` correct for the cap? | Selecting a rate and enforcing a maximum are two successive decisions. |
| What is a boundary test? | An input on a rule’s threshold or just to either side of it. |
| What is a dry run? | Manually tracing values, decisions and outputs in execution order. |
| Can a method return and print the same value? | Yes. Printing has a visible effect. Returning transfers a value to the caller. Using both can duplicate output. |
| What is the cost of the four-range planner? | A fixed number of comparisons and local variables gives O(1) time and O(1) auxiliary space for this example. |

**Final self-check** — Can you explain why a five-passenger booking once returned null, why ₹3,250 chooses Mysore, why the ₹20,000 discount is ₹1,250 and why a caller needs the numeric result?

If you can trace all four without running the code, you understand the main decisions in this class.

**Next lesson** — Day 19 · Arrays and for loops applies conditions to many values in one pass.

---

[← Previous](16-Constructor-Chaining-Use-Cases-Day-17.md) · [Class index](README.md) · [Next →](18-Arrays-and-For-Loops-Day-19.md)
