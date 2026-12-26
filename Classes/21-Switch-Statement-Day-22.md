<a id="lesson-21"></a>

## 21 - Switch Statement - Day 22

[← Previous](20-Git-Introduction-and-Basic-Commands-Day-21.md) · [Class index](README.md) · [Next →](22-Strings-Day-23.md)

**📖 What is a switch statement?**

A `switch` selects code based on a value.

A `case` identifies a match. The `default` branch handles other values. With traditional colon cases, `break` stops execution from continuing into the next case.

**💡 Example** — For a shop, match `"gold"`, `"silver"` or `"regular"` to choose the discount rate.

# ☕ 22 - Switch Statemen day 22

**Kodewala Java | Day 22** · Java switch statements

**How can the input 1 produce Friday instead of Monday?** Sir used this bug to show what happens after a switch finds a match.

Later in class, the same mistake could change a Gold customer’s discount from 20% to 5%.

[Definitions](#lesson-21-basics) · [Weekdays](#lesson-21-days) · [Fall-through](#lesson-21-fall) · [Eclipse](#lesson-21-debug) · [Discount exercise](#lesson-21-shop) · [Working solution](#lesson-21-solution) · [Code review](#lesson-21-review) · [Interview revision](#lesson-21-revision)

> **Source and scope** — The heading preserves the YouTube title. These notes follow the uploaded Day 22 captions in class order. Programs reconstruct the spoken examples. Exact source code on the instructor’s screen was unavailable. **Extra** sections add runnable demonstrations, corrections and practice. The discount assumptions appear before the solution.

**Run each example independently.** Save the block under its displayed filename.

On Java 21, run the command shown below it.

In Eclipse, enter only the values after the filename in **Program arguments**.

For `java DayDriver.java 3`, enter just `3`.

<a id="lesson-21-basics"></a>

## 🟦 1. Where switch fits in control flow

Sir opened by asking which loops the class already knew. He then returned to the `if`, `else if` and `else` examples from the previous control-flow lesson.

**Control flow** is the order in which statements execute. **Selection** chooses an action. **Iteration** repeats an action. A switch performs selection. A loop can execute that switch once for each customer in an array.

| Requirement | Natural choice | Reason |
|---|---|---|
| Reject a purchase below ₹1,000 | `if` | One threshold |
| Confirm or reject a booking | `if-else` | Two possible outcomes |
| Select a travel plan by budget | `if-else if-else` | Different ranges of amounts |
| Map 1 to Monday and 2 to Tuesday | `switch` | One number with discrete values |
| Visit all customers | `for` | Repeat the check for each record |

### Interview definitions

| Term | Meaning | Example |
|---|---|---|
| Switch statement | A selection statement that evaluates a selector and transfers control to a matching label or applicable fallback | `switch (number)` |
| Selector | The expression whose value decides where execution starts | `number` with value 3 |
| Case label | A label identifying a possible match | `case 3:` |
| Case body | Statements reached through a case | Print Wednesday |
| Default | A fallback for an unmatched ordinary value | Unknown day for 11 |
| Break | An unlabelled statement that exits the nearest enclosing loop or switch statement | Stop after Wednesday |
| Fall-through | Continuing into later statements of a colon-style switch without requiring another match | Monday continues into Tuesday |
| Return | Ends the current method call and optionally sends a value back | `return "Wednesday";` |
| Switch expression | A switch that produces a value for use in another expression | Assign the selected rate to a variable |

**Sir’s main point** — When the same value occurs in many equality checks, a switch places the shared selector in one location.

You can read the possible inputs down the left side and see what each one does.

### Program 1 · DayIfElse.java

**Extra comparison** — Start with the familiar ladder before converting the decision into a switch.

```java
class DayIfElse {
    public static void main(String[] args) {
        int number = Integer.parseInt(args[0]);
        if (number == 1) {
            System.out.println("Monday");
        } else if (number == 2) {
            System.out.println("Tuesday");
        } else if (number == 3) {
            System.out.println("Wednesday");
        } else if (number == 4) {
            System.out.println("Thursday");
        } else if (number == 5) {
            System.out.println("Friday");
        } else if (number == 6) {
            System.out.println("Saturday");
        } else if (number == 7) {
            System.out.println("Sunday");
        } else {
            System.out.println("Unknown day");
        }
    }
}
```

**Run** — `java DayIfElse.java 4`

```text
Thursday
```

The first three comparisons fail. The fourth passes. Java skips the remaining alternatives once that branch has executed. The ladder needs no break between alternatives. That difference becomes important in the next program.

<a id="lesson-21-days"></a>

## 📅 2. Identify a day from a command-line number

Sir asked the class to map numbers **1 through 7** to weekdays. A student supplied Monday for 1.

Later he used 11 to show an unmatched input.

The captions mention zero once in an error message, but no weekday is assigned to 0.

| Value | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
|---|---|---|---|---|---|---|---|
| Result | Monday | Tuesday | Wednesday | Thursday | Friday | Saturday | Sunday |

### Program 2 · DayDriver.java

This version preserves the classroom structure. A driver creates an object, converts the command-line value and calls a non-static method.

It assumes one valid integer argument.

Program 8 adds validation.

```java
class DayDriver {
    public static void main(String[] args) {
        DayDriver driver = new DayDriver();
        int day = Integer.parseInt(args[0]);
        driver.identifyDay(day);
    }

    void identifyDay(int number) {
        switch (number) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Unknown day. Enter 1 to 7.");
                break;
        }
    }
}
```

**Run** — `java DayDriver.java 3`

```text
Wednesday
```

### Line-by-line walkthrough

1. `main(String[] args)` receives an array of strings. A value that looks numeric still arrives as text.
2. `new DayDriver()` creates the object that will receive the call. The local variable `driver` holds the reference.
3. `args[0]` reads the first supplied argument. The zero is the array position. The content of that position is `"3"`.
4. `Integer.parseInt` interprets the String as an integer and returns the primitive value 3.
5. `driver.identifyDay(day)` passes the value of `day` to the parameter called `number`.
6. `switch (number)` evaluates its selector. With 3, control enters at `case 3:`.
7. The print writes Wednesday. The following `break` takes control beyond the closing brace of the switch.
8. Since there is no more code in the method, it finishes. Control returns to `main`.
9. With input 11, no numbered label matches. The default group prints the error message.

Sir explained matching by asking whether 3 equals 1, 2 or 3.

That is a useful way to reason about the result.

The JVM can implement selection without performing a source-order search through every label.

```mermaid
flowchart TD
    A["Read the first argument"] --> B["Convert String to int"]
    B --> C["Call identifyDay"]
    C --> D{"Which label matches?"}
    D -->|3| E["Print Wednesday"]
    D -->|4| F["Print Thursday"]
    D -->|Other valid number| G["Print its day"]
    D -->|Unmatched integer| H["Print Unknown day"]
    E --> I["Exit switch"]
    F --> I
    G --> I
    H --> I
    style D fill:#fef3c7,color:#713f12
    style E fill:#dcfce7,color:#14532d
    style H fill:#fee2e2,color:#991b1b
```

### Student doubt — Can I call a non-static method without typing an object name?

An **instance method** runs with a receiver object.

Inside another instance method, a call like `identifyDay(3)` can use the current receiver implicitly.

You could write `this.identifyDay(3)`.

Static `main` has no current instance.

Sir created the object explicitly there.

If a suitable object already exists, reuse it.

The weekday calculation itself uses no instance fields, so a static helper would also be reasonable.

Program 2 keeps the instance method because the class was revising object creation.

### Program 3 · ArgumentTrace.java

**Extra demonstration** — Why does the variable become `number` inside the method when the caller called it `day`?

```java
class ArgumentTrace {
    public static void main(String[] args) {
        String raw = args[0];
        int day = Integer.parseInt(raw);
        System.out.println(raw + 1);
        System.out.println(day + 1);
        show(day);
        System.out.println("Caller still has " + day);
    }

    static void show(int number) {
        System.out.println("Received " + number);
        number++;
        System.out.println("Inside method " + number);
    }
}
```

**Run** — `java ArgumentTrace.java 3`

```text
31
4
Received 3
Inside method 4
Caller still has 3
```

| Operation | Result | Explanation |
|---|---|---|
| `raw + 1` | `"31"` | The String operand causes text concatenation |
| `day + 1` | 4 | Both operands are numbers |
| `show(day)` | Parameter starts at 3 | Java copies the argument value |
| `number++` | The parameter becomes 4 | Only the method’s own variable changes |
| Read `day` again | 3 | The caller still has the original value |

**Pass-by-value** means Java copies the value of an argument into a parameter.

For a primitive, it copies the primitive value.

For a reference, it copies the reference value.

Sir pointed out that the caller could even use `x` and the receiver `y`.

Their names belong to different scopes.

### Conceptual memory view during Program 2

```mermaid
flowchart LR
    subgraph Main["main call"]
        A["args reference"]
        B["day = 3"]
        C["driver reference"]
    end
    subgraph Objects["Heap objects"]
        D["String array with one element"]
        E["String containing 3"]
        F["DayDriver instance"]
    end
    subgraph Call["identifyDay call"]
        G["number = 3"]
        H["this reference"]
    end
    A --> D
    D -->|index 0| E
    C --> F
    B -->|copy value| G
    H --> F
    style B fill:#dbeafe,color:#1e3a8a
    style G fill:#dcfce7,color:#14532d
```

The two variables holding 3 are distinct. The references `driver` and `this` lead to the same object. When `identifyDay` finishes, its parameter goes out of scope.

<a id="lesson-21-fall"></a>

## 🟧 3. Is break compulsory?

**Interview answer** — Java permits a traditional colon-style case to continue into statements below it.

Use `break` to exit the switch and continue after it. A `return` or `throw` can also prevent fall-through.

Arrow-style rules have no implicit fall-through.

Sir’s warning was about obtaining the intended result. When you want one weekday per input, omitting an exit can change the answer even though the code compiles.

### Program 4 · FallThroughPrint.java

The breaks after Monday and Tuesday are intentionally missing.

```java
class FallThroughPrint {
    public static void main(String[] args) {
        int day = Integer.parseInt(args[0]);
        switch (day) {
            case 1:
                System.out.println("Monday");
            case 2:
                System.out.println("Tuesday");
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Unknown day");
        }
        System.out.println("After switch");
    }
}
```

**Run** — `java FallThroughPrint.java 1`

```text
Monday
Tuesday
Wednesday
After switch
```

| Step | Action | Value of day |
|---|---|---:|
| 1 | Enter at case 1 and print Monday | 1 |
| 2 | Continue into the next print without another comparison | 1 |
| 3 | Print Wednesday and reach the first break | 1 |
| 4 | Skip default and run the statement after the switch | 1 |

**Why does Tuesday print even though the number is 1?** A label marks where execution can begin.

It does not act like an independent `if` protecting every line beneath it.

Once Java starts at case 1, execution follows the statements until something stops it.

### Program 5 · LastAssignment.java

Sir changed the question. Suppose the program assigns a variable inside each case and prints only after returning. What will the caller see?

```java
class LastAssignment {
    public static void main(String[] args) {
        int day = Integer.parseInt(args[0]);
        System.out.println(findDay(day));
    }

    static String findDay(int day) {
        String result;
        switch (day) {
            case 1: result = "Monday";
            case 2: result = "Tuesday";
            case 3: result = "Wednesday";
            case 4: result = "Thursday";
            case 5: result = "Friday"; break;
            default: result = "Unknown";
        }
        return result;
    }
}
```

**Run** — `java LastAssignment.java 1`

```text
Friday
```

| Statement reached | Before assignment | After assignment |
|---|---|---|
| Case 1 | Unassigned | Monday |
| Case 2 | Monday | Tuesday |
| Case 3 | Tuesday | Wednesday |
| Case 4 | Wednesday | Thursday |
| Case 5 | Thursday | Friday |
| Break and return | Friday | Caller receives Friday |

The method’s **return type** is String.

Its **returned value** is Friday.

Program 4 displays every intermediate action.

Program 5 displays only the last assigned value.

The same bug can silently overwrite a percentage in the discount exercise.

### Program 6 · DefaultPosition.java

**Student doubt — Does default need a break?** Sir placed default in the middle and passed 11. This small reproduction makes both messages visible.

```java
class DefaultPosition {
    public static void main(String[] args) {
        int day = Integer.parseInt(args[0]);
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            default:
                System.out.println("Unknown day");
            case 2:
                System.out.println("Tuesday");
                break;
        }
    }
}
```

**Run** — `java DefaultPosition.java 11`

```text
Unknown day
Tuesday
```

| Input | Entry point | Result |
|---|---|---|
| 1 | Case 1 | Monday |
| 2 | Case 2 | Tuesday |
| 11 | Default | Unknown day followed by Tuesday |

When 2 matches, Java starts directly at case 2 even though default appears earlier.

With 11, Java enters default and continues into case 2.

Add `break;` after the unknown-day message to fix it. A final group can finish by reaching the closing brace.

**Is default mandatory?** A classic integer switch statement can omit it.

With no matching label, control simply passes beyond the switch. A switch expression must be exhaustive, which usually needs a default for unrestricted integer input.

### Program 7 · WeekGroup.java

**Extra — Deliberate sharing of a case body**

```java
class WeekGroup {
    public static void main(String[] args) {
        int day = Integer.parseInt(args[0]);
        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid day");
        }
    }
}
```

**Run** — `java WeekGroup.java 6`

```text
Weekend
```

Case 6 has no statement before the next label.

Both 6 and 7 lead to one shared print.

The first five labels similarly lead to one weekday action.

Grouping labels avoids duplicating five identical statements.

<a id="lesson-21-debug"></a>

## 🐞 4. Follow the instructor’s Eclipse debugging session

1. Save `DayDriver.java`. Right-click the intended class and choose **Run As → Java Application**.
2. Open **Debug Configurations**. Check the project and main class under **Java Application**.
3. In **Arguments → Program arguments**, enter `3`. Leave out the class name and the word `java`.
4. Apply the configuration. Put a breakpoint on the parsing line and launch in Debug mode.
5. Expand `args` in Variables. Index 0 contains the String `"3"`. Step over conversion to see integer `day = 3`.
6. Pause at the method call. Sir asked which key goes inside the method. Press **F5** and inspect `number`.
7. Step to the Wednesday print and the following break. The next statement is outside the switch or back in the caller.
8. Rerun with 11 to see the fallback. Then debug Program 5 and watch the same variable change five times.

| Eclipse action | Common shortcut | When to use it |
|---|---|---|
| Step Into | F5 | Enter your method |
| Step Over | F6 | Execute the current line |
| Step Return | F7 | Complete the current method and return to its caller |
| Resume | F8 | Continue to another breakpoint or completion |

**Correction** — F8 resumes a suspended process. The red End action stops a launch. If several programs are open, select the relevant process before stopping it.

### Program 8 · SafeDay.java

**Extra — Three different input failures.** The default label handles unmatched numbers. Missing and nonnumeric arguments need earlier checks.

```java
class SafeDay {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Supply exactly one day number");
            return;
        }
        try {
            int day = Integer.parseInt(args[0]);
            System.out.println(nameOf(day));
        } catch (NumberFormatException ex) {
            System.out.println("Enter a whole number");
        }
    }

    static String nameOf(int number) {
        switch (number) {
            case 1: return "Monday";
            case 2: return "Tuesday";
            case 3: return "Wednesday";
            case 4: return "Thursday";
            case 5: return "Friday";
            case 6: return "Saturday";
            case 7: return "Sunday";
            default: return "Unknown day";
        }
    }
}
```

**Run** — `java SafeDay.java three`

```text
Enter a whole number
```

| Arguments | Decision | Result |
|---|---|---|
| None or `3 4` | Length check fails | Supply exactly one day number |
| `three` | Parsing fails | Enter a whole number |
| `0` or `11` | Default label | Unknown day |
| `3` | Case 3 | Wednesday |
| `7` | Case 7 | Sunday |

Each `return` immediately leaves `nameOf` with a String. A break immediately following it would be unreachable. The caller remains responsible for displaying the answer.

<a id="lesson-21-shop"></a>

## 🛒 5. Classroom assignment — E-commerce discount calculator

After giving everyone five minutes to practise the weekday program, Sir asked the class to build a discount feature.

He wanted the program to accept different inputs without editing the source.

Students later tested their solutions through screen sharing.

### Convert the spoken requirement into rules

| Requirement | Implementation |
|---|---|
| Customer type | Gold, Silver or Regular |
| Gold rate | 20% |
| Silver rate | 10% |
| Regular rate | 5% in this reconstruction |
| Minimum qualifying purchase | ₹1,000 inclusive |
| Maximum discount | ₹2,500 per calculation |
| Input | Customer type followed by purchase amount as command-line arguments |
| Output | Numeric discount returned by the calculator, printed by the driver |

> **Two details to verify against the class screen** — The Regular percentage is unclear in the captions. The examples use **5%**, consistent with the earlier shop exercise. The instructor said both “above 1,000” and “1,000 and above,” then clarified that purchases below ₹1,000 receive no discount. These notes therefore include exactly ₹1,000. Changing the rate or the equality rule modifies one part of the solution.

**Extra validation decisions** — Reject unrecognized customer types, negative amounts and malformed input.

Accept mixed-case tier names.

In the complete worked solution, a customer type must be valid even when the purchase is below the minimum.

### Definitions for the exercise

| Term | Meaning |
|---|---|
| Eligibility | The condition that must be satisfied before an offer applies |
| Rate | Discount percentage selected for the customer |
| Raw discount | Purchase amount multiplied by the percentage and divided by 100 |
| Cap | The upper limit on the benefit |
| Applied discount | The smaller of the raw discount and the cap, provided the order qualifies |
| Payable amount | Original purchase minus applied discount |
| Normalization | Converting equivalent inputs into one consistent representation |
| Guard clause | An early check that rejects an invalid input or handles a special case |

### Decide what belongs in switch

**Which customer is this?** A named category is a natural switch selector. **Is the amount large enough?** A threshold is a natural `if` comparison. **Does the calculated discount exceed the limit?** A separate condition or `Math.min` handles that.

A customer can be Gold **and** have a purchase below ₹1,000. These are independent dimensions. Selecting a category cannot replace the eligibility check.

```mermaid
flowchart TD
    A["Read customer type and amount"] --> B{"Inputs valid?"}
    B -->|No| X["Report the input error"]
    B -->|Yes| C["Normalize customer type"]
    C --> D{"Select rate"}
    D -->|Gold| G["20 percent"]
    D -->|Silver| S["10 percent"]
    D -->|Regular| R["5 percent assumed"]
    D -->|Other| X
    G --> E{"Amount at least ₹1,000?"}
    S --> E
    R --> E
    E -->|No| Z["Return zero"]
    E -->|Yes| F["Calculate raw discount"]
    F --> H["Apply maximum ₹2,500"]
    H --> I["Return discount and show payable amount"]
    style E fill:#fef3c7,color:#713f12
    style X fill:#fee2e2,color:#991b1b
    style H fill:#dcfce7,color:#14532d
```

### Program 9 · CustomerRate.java

Start with the smallest part of the problem. Sir later recommended converting input to one case before matching. This example accepts `gold`, `GOLD` and `GoLd`.

```java
import java.util.Locale;

class CustomerRate {
    public static void main(String[] args) {
        String type = args[0].trim().toLowerCase(Locale.ROOT);
        int percentage;
        switch (type) {
            case "gold":
                percentage = 20;
                break;
            case "silver":
                percentage = 10;
                break;
            case "regular":
                percentage = 5;
                break;
            default:
                System.out.println("Unknown customer type");
                return;
        }
        System.out.println(percentage + "%");
    }
}
```

**Run** — `java CustomerRate.java GoLd`

```text
20%
```

1. `args[0]` contains the supplied category. This small program assumes the argument exists.
2. `trim()` removes surrounding ordinary spaces. A quoted argument such as `"  GOLD  "` reaches the program as one value.
3. `toLowerCase(Locale.ROOT)` produces a consistent lower-case identifier independent of the machine’s language setting.
4. String switching matches text by content. The case labels must use the same normalized form.
5. Each valid branch sets the percentage and exits. The default branch exits the method after reporting an unsupported type.
6. The final print is reached only when a percentage was assigned.

**Why not use `==` for strings?** Reference equality asks whether two variables refer to the same String object. A user-supplied string can contain the same characters as a literal and still be a different object.

Use `equals` for text comparison in an if statement.

Java’s String switch performs value matching.

### Program 10 · DiscountBug.java

**Extra — What happens if we forget the breaks in the shop exercise?**

```java
class DiscountBug {
    public static void main(String[] args) {
        String type = args[0];
        int amount = Integer.parseInt(args[1]);
        int rate = 0;
        switch (type) {
            case "gold": rate = 20;
            case "silver": rate = 10;
            case "regular": rate = 5; break;
            default: System.out.println("Unknown type"); return;
        }
        System.out.println("Rate = " + rate);
        System.out.println("Discount = " + amount * rate / 100.0);
    }
}
```

**Run** — `java DiscountBug.java gold 3000`

```text
Rate = 5
Discount = 150.0
```

The customer should receive **₹600**.

The method selects 20, overwrites it with 10 and finally stores 5.

The program compiles and produces plausible-looking numbers.

It underpays the discount by ₹450.

This is the same defect as Monday becoming Friday.

The program deliberately isolates that defect and omits eligibility and cap logic.

### Program 11 · PercentageMath.java

**Extra — Why can a correct switch still produce zero?** Check the arithmetic separately from the selected case.

```java
class PercentageMath {
    public static void main(String[] args) {
        int amount = 7884;
        int rate = 10;
        double first = amount * (rate / 100);
        double second = amount * rate / 100;
        double third = amount * rate / 100.0;
        System.out.println(first);
        System.out.println(second);
        System.out.println(third);
    }
}
```

**Run** — `java PercentageMath.java`

```text
0.0
788.0
788.4
```

| Expression | Intermediate result | Explanation |
|---|---|---|
| `amount * (rate / 100)` | `10 / 100` gives 0 | Both operands are integers |
| `amount * rate / 100` | `78840 / 100` gives 788 | Integer division discards the fraction |
| `amount * rate / 100.0` | 788.4 | The decimal divisor preserves the fractional part for this example |

Assigning to a double after an integer calculation cannot restore lost digits.

For very large integer inputs, the multiplication itself could overflow before the division.

The following classroom solution uses a double amount.

An exact-decimal alternative appears later.

<a id="lesson-21-solution"></a>

## 🧑‍💻 6. Full solution — Driver and discount calculator

Sir repeatedly asked students to move calculation out of `main`.

The driver should read the inputs and display the result.

The calculator should know the customer rates, minimum and cap.

Passing in arguments lets you run the same code with many test cases.

### Program 12 · ShopDriver.java

For a direct source-file run, keep both top-level classes in this one file. In Eclipse, you may put `DiscountCalculator` in its own file in the same package.

```java
import java.util.Locale;

class ShopDriver {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: ShopDriver <type> <amount>");
            return;
        }

        String customerType = args[0];
        try {
            double purchase = Double.parseDouble(args[1]);
            DiscountCalculator calculator = new DiscountCalculator();
            double discount = calculator.calculateDiscount(customerType, purchase);
            double payable = purchase - discount;
            System.out.printf(Locale.ROOT, "Discount = %.2f%n", discount);
            System.out.printf(Locale.ROOT, "Payable = %.2f%n", payable);
        } catch (NumberFormatException ex) {
            System.out.println("Enter a numeric purchase amount");
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }
}

class DiscountCalculator {
    private static final double MIN_PURCHASE = 1000;
    private static final double MAX_DISCOUNT = 2500;

    double calculateDiscount(String customerType, double purchase) {
        if (!Double.isFinite(purchase) || purchase < 0) {
            throw new IllegalArgumentException("Invalid purchase amount");
        }
        int rate = percentageFor(customerType);
        if (purchase < MIN_PURCHASE) {
            return 0;
        }
        double discount = purchase * (rate / 100.0);
        if (discount > MAX_DISCOUNT) {
            discount = MAX_DISCOUNT;
        }
        return discount;
    }

    private int percentageFor(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Customer type is required");
        }
        switch (type.trim().toLowerCase(Locale.ROOT)) {
            case "gold": return 20;
            case "silver": return 10;
            case "regular": return 5;
            default: throw new IllegalArgumentException("Unknown customer type");
        }
    }
}
```

**Run** — `java ShopDriver.java GOLD 50000`

```text
Discount = 2500.00
Payable = 47500.00
```

### Read the driver line by line

| Statement | Why it appears here |
|---|---|
| `args.length != 2` | Reject missing or extra fields before indexing the array |
| `String customerType = args[0]` | Keep Gold, Silver or Regular as text |
| `Double.parseDouble(args[1])` | Convert the second argument into a numeric amount |
| `new DiscountCalculator()` | Create the object that owns the discount policy |
| `calculateDiscount(customerType, purchase)` | Pass both inputs and receive the numeric discount |
| `purchase - discount` | Derive the amount the customer pays |
| `printf` with `%.2f` | Display two digits after the decimal point |
| First catch block | Handle a value such as `gold` in the numeric position |
| Second catch block | Display validation errors raised by the calculator |

**Extra Java detail** — `NumberFormatException` is a subclass of `IllegalArgumentException`. Catch the more specific exception first. Reversing the order would make the second catch unreachable.

### Read the calculator line by line

1. The two named constants show where the policy values live. A change to the maximum should need changing one declaration.
2. `Double.isFinite` rejects special values such as NaN and infinity. The negative check prevents a negative purchase from silently receiving zero.
3. `percentageFor` validates and normalizes the customer type. Each matching case returns an integer percentage immediately. There is no path that falls into the next tier.
4. `purchase < MIN_PURCHASE` returns zero for an ineligible purchase. At exactly 1,000 the comparison is false, so the calculation continues.
5. `rate / 100.0` converts 20 into 0.20. Multiplying by the purchase gives the raw discount.
6. The cap is a separate check after the calculation. Any valid tier can reach this step.
7. The helper returns the discount amount. The caller can display it, subtract it or use it in a test.

### Dry run A — Gold customer spends ₹900

Sir specifically asked for **900**, correcting the test when it was entered as 9,000. The smaller value tests eligibility. The larger value tests an ordinary discount.

| Step | Value or result |
|---|---|
| Command | `java ShopDriver.java gold 900` |
| `args[0]` and `args[1]` | `"gold"` and `"900"` |
| Parsed purchase | 900.0 |
| Rate | 20 |
| Is 900 below 1,000? | Yes |
| Discount | ₹0.00 |
| Payable | ₹900.00 |

### Dry run B — Silver customer spends ₹3,000

The selector matches Silver and returns 10.

The minimum test fails because 3,000 is eligible.

Multiplying 3,000 by 0.10 gives ₹300.

This is below the maximum, so the driver prints a payable amount of ₹2,700.

### Dry run C — Gold customer spends ₹50,000

| Step | Calculation | Result |
|---|---|---:|
| Select rate | Gold | 20% |
| Check minimum | 50,000 ≥ 1,000 | Eligible |
| Raw discount | 50,000 × 20 ÷ 100 | ₹10,000 |
| Enforce maximum | Smaller of ₹10,000 and ₹2,500 | ₹2,500 |
| Subtract applied discount | 50,000 − 2,500 | ₹47,500 |

The maximum applies to the **discount**. Limiting the purchase itself to ₹2,500 before applying 20% would incorrectly yield a discount of only ₹500.

## 🧪 7. Test the boundary cases

A **boundary test** checks a value at a rule’s threshold and nearby values on both sides. A **negative test** checks how the program responds to invalid input.

| Program arguments | Raw result before cap, if eligible | Applied discount | Payable |
|---|---:|---:|---:|
| `gold 900` | Ineligible | ₹0.00 | ₹900.00 |
| `gold 999` | Ineligible | ₹0.00 | ₹999.00 |
| `gold 1000` | ₹200.00 | ₹200.00 | ₹800.00 |
| `gold 1001` | ₹200.20 | ₹200.20 | ₹800.80 |
| `silver 3000` | ₹300.00 | ₹300.00 | ₹2,700.00 |
| `regular 3000` | ₹150.00 | ₹150.00 | ₹2,850.00 |
| `GoLd 9000` | ₹1,800.00 | ₹1,800.00 | ₹7,200.00 |
| `gold 12500` | ₹2,500.00 | ₹2,500.00 | ₹10,000.00 |
| `gold 12501` | ₹2,500.20 | ₹2,500.00 | ₹10,001.00 |
| `silver 25000` | ₹2,500.00 | ₹2,500.00 | ₹22,500.00 |
| `regular 50000` | ₹2,500.00 | ₹2,500.00 | ₹47,500.00 |
| `GOLD 50000` | ₹10,000.00 | ₹2,500.00 | ₹47,500.00 |

**When does each tier reach the maximum?** Divide the maximum by the rate written as a fraction. Gold reaches ₹2,500 at ₹12,500, Silver at ₹25,000 and Regular at ₹50,000 under the assumed 5% rate.

**Why ₹50,000 alone is a weak test** — All three tiers produce the same applied discount there.

Even a wrong rate may pass.

At ₹3,000 the three expected discounts are ₹600, ₹300 and ₹150.

Use both amounts to test different parts of the logic.

| Invalid input | Expected message | Where the program stops |
|---|---|---|
| `gold` | Usage: ShopDriver <type> <amount> | Argument count |
| `3000 gold` | Enter a numeric purchase amount | Parsing the second argument |
| `gold -1` | Invalid purchase amount | Amount validation |
| `silver NaN` | Invalid purchase amount | Finite-number check |
| `bronze 3000` | Unknown customer type | Default in percentageFor |

### Extra — Exact decimal arithmetic for currency

Program 12 keeps the classroom logic easy to follow.

Binary floating-point can produce small representation differences.

If a business needs exact decimal amounts, define a rounding rule and use decimal arithmetic.

### Program 13 · MoneyDemo.java

This small example isolates rounding.

It assumes valid inputs, a whole percentage supplied as the second argument and a practice rule of rounding half up to two decimal places.

It does not repeat the full customer policy.

```java
import java.math.BigDecimal;
import java.math.RoundingMode;

class MoneyDemo {
    public static void main(String[] args) {
        BigDecimal amount = new BigDecimal(args[0]);
        BigDecimal rate = new BigDecimal(args[1]);
        BigDecimal raw = amount.multiply(rate).movePointLeft(2);
        BigDecimal discount = raw.min(new BigDecimal("2500"))
                                 .setScale(2, RoundingMode.HALF_UP);
        System.out.println("Raw = " + raw);
        System.out.println("Discount = " + discount);
        System.out.println("Payable = " + amount.subtract(discount));
    }
}
```

**Run** — `java MoneyDemo.java 1000.05 10`

```text
Raw = 100.0050
Discount = 100.01
Payable = 900.04
```

Reading the number directly from text preserves the decimal input.

Multiplication followed by moving the decimal point left twice divides by 100.

The cap applies before the example rounding step.

Rounding the third decimal digit 5 upward changes ₹100.005 to ₹100.01.

<a id="lesson-21-review"></a>

## 🔍 8. Screen-sharing review and student questions

Sir called students in groups beginning with P, Q, R, S and T, moved through later initials and finally asked for a few volunteers.

He checked the driver, inputs, method names, calculation and separate classes.

Several students could produce output but still needed to explain how their solution worked.

### Why did the instructor object to hardcoding?

One student changed a value in the source when asked to run with 3,000.

Sir wanted flexible input.

Store fixed policy values such as the maximum discount in named constants.

Pass the changing customer type and amount through the command line.

You can now test `gold 900` and `gold 50000` without recompiling a different program.

### Why use calculateDiscount instead of API as the method name?

An **API** is an interface through which software exposes operations. A Java method can be part of an API.

The name `calculateDiscount` tells the caller what that particular operation does.

Sir repeatedly asked students to use descriptive method names.

| Element | Example | Convention |
|---|---|---|
| Class | `DiscountCalculator` | Upper camel case |
| Method | `calculateDiscount` | Lower camel case, usually a verb |
| Parameter | `purchaseAmount` | Lower camel case, meaningful noun |
| Constant | `MAX_DISCOUNT` | Uppercase words with underscores |

### Student doubt — Does single responsibility mean one method per class?

**Single Responsibility Principle (SRP)** means a class should have one primary reason to change.

Sir described it as one coherent functionality.

Related methods can work together to carry out that responsibility.

He used a fund-transfer feature.

Checking a balance, debiting, crediting and coordinating the operation can involve several methods.

The number of methods alone tells you very little about the design.

In this exercise, a change to the customer rates belongs in the calculator. A change to console output belongs in the driver.

| Class | What it owns | Examples |
|---|---|---|
| `ShopDriver` | Command-line input and display | Check argument count, parse purchase, print payable |
| `DiscountCalculator` | Discount policy | Select rate, check eligibility, apply maximum |
| Optional `Customer` | Customer information | Store a name or customer tier when more data is needed |

A student already had the customer type as a local variable.

Sir asked why they were also reaching through an object for the same information.

Use one clear source of the value.

An extra object helps when it represents meaningful related data.

### The Gold exception and the old driver

A student’s console showed a conversion failure involving `gold`.

Sir asked the student to read the error, follow the clickable `Driver.java` line and inspect what was actually being executed.

The selected launch configuration was running an older driver.

**Reproduce the symptom** — Run `java ShopDriver.java 3000 gold`. The calculator expects numeric text at index 1. Attempting to parse `"gold"` fails before any customer switch can run. The complete solution catches the error and displays a readable message.

| Symptom | Likely cause | First check |
|---|---|---|
| Numeric conversion fails for Gold | Wrong argument position or launch | Inspect both arguments and the selected main class |
| Changing the visible code has no effect | Old driver is running | Run the intended file directly and reopen its configuration |
| `ArrayIndexOutOfBoundsException` | An argument is missing | Check `args.length` before indexing |
| Gold falls into default | Case or whitespace mismatch | Inspect the normalized String |
| Gold receives 5% | Missing break or overwritten result | Watch the percentage after each assignment |
| A ₹900 purchase receives a discount | Minimum check missing or reversed | Inspect the comparison at 999 and 1,000 |
| ₹50,000 gives ₹10,000 off | Cap omitted | Inspect the final amount before return |
| Editor shows syntax errors | Missing semicolon or brace | Fix the first compiler diagnostic before debugging |
| Multiple debug sessions appear | Previous launches still exist | Choose the correct process and stop obsolete sessions |

### Is a breakpoint in main compulsory?

No. A breakpoint can be placed on an executable line inside the method that interests you.

Sir described a larger application where clicking a button may call several possible classes.

Set breakpoints in likely handlers, perform the action and inspect the call stack when execution pauses.

For this exercise, try a breakpoint directly inside `percentageFor`.

### Other classroom discussion

- Sir asked students sitting near the door to move to available seats and focus on the demonstration.
- Several screen-sharing and joining problems interrupted the review. He suggested checking the meeting client and network, trying a hotspot and keeping the development laptop free of unwanted software.
- He asked some students to show work completed after class over the previous five to ten days. Reopening only the classroom file made it difficult to show independent practice.
- He questioned whether a student understood a more advanced switch expression. Be prepared to explain the code you choose and predict its behaviour.
- He emphasized that logic improves through repeated attempts. His final question was when to choose switch over an if-else ladder.

## 🟪 9. When should you choose switch?

Sir said a few branches may be simplest with if-else.

With 20 or 30 named customer types, a switch can make the alternatives easier to inspect.

There is no mandatory number of cases.

Choose according to the shape of the decision.

| Situation | Good fit | Reason |
|---|---|---|
| One day number maps to a name | Switch | Discrete labels |
| Amount lies between two thresholds | If-else | Direct comparisons express ranges |
| Customer tier selects a percentage | Switch | All alternatives inspect one value |
| Tier, location and amount combine | If statements or separate helpers | Multiple conditions contribute |
| Several inputs share one result | Grouped labels | Avoid repeated bodies |

**Extra type notes for Java 21** — The traditional constant-label examples commonly use `byte`, `short`, `char`, `int`, their wrappers, String and enum values. A classic `int` switch cannot use `case number > 5:` as a range check.

Ordinary constant labels must be compatible with the selector and unique.

Java 21 also supports pattern matching in switch, a separate topic beyond the lecture. A plain String switch without null handling can throw a NullPointerException before default is reached.

### Program 14 · RateExpression.java

**Extra — Modern switch expression**. A student’s alternative syntax came up during the screen review. This independent example shows the equivalent rate selection using arrows.

```java
import java.util.Locale;

class RateExpression {
    public static void main(String[] args) {
        String type = args[0].trim().toLowerCase(Locale.ROOT);
        int rate = switch (type) {
            case "gold" -> 20;
            case "silver" -> 10;
            case "regular" -> 5;
            default -> throw new IllegalArgumentException("Unknown type");
        };
        System.out.println("Rate = " + rate + "%");
    }
}
```

**Run** — `java RateExpression.java SILVER`

```text
Rate = 10%
```

The selected rule supplies a value for `rate`.

The semicolon after the closing brace ends the variable declaration.

No rule falls into the next one.

If a rule uses a block to calculate a result, `yield` supplies that result to the switch expression.

### Program 15 · SwitchInLoop.java

**Extra — Connect Day 19 arrays and Day 20 loop control to today’s switch.** Predict whether the first break stops all processing.

```java
class SwitchInLoop {
    public static void main(String[] args) {
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "skip":
                    continue;
                case "stop":
                    return;
                default:
                    System.out.println("Type = " + args[i]);
                    break;
            }
            System.out.println("Finished index " + i);
        }
        System.out.println("All done");
    }
}
```

**Run** — `java SwitchInLoop.java gold skip silver stop regular`

```text
Type = gold
Finished index 0
Type = silver
Finished index 2
```

| Index | Argument | Transfer of control |
|---:|---|---|
| 0 | gold | Default prints Gold’s type. Break exits the switch. The loop still prints the index. |
| 1 | skip | Continue moves to the loop update and skips the index print. |
| 2 | silver | Default prints the type. Break exits only the switch. |
| 3 | stop | Return exits main. The final “All done” statement is skipped. |
| 4 | regular | Never reached |

<a id="lesson-21-revision"></a>

## 🎓 10. Interview revision and independent practice

| Question | Short answer |
|---|---|
| How often is the selector evaluated? | Once each time execution enters that switch. |
| What is fall-through? | Execution continues into later colon-style case statements without another match. |
| Can default appear in the middle? | Yes in the classic switch shown here. Its position affects where execution can continue. |
| Can the same case value appear twice? | Duplicate constant case values in one switch cause a compile-time error. |
| Why does default fail to catch a nonnumeric argument? | Parsing an integer can fail before the switch begins. |
| How does break differ from return? | Break leaves the nearest switch or loop. Return leaves the current method. |
| Why normalize a customer type? | Different spellings such as GOLD and Gold should reach one rule. |
| Why use a separate calculator? | The same business rule can be reused independently of the console interface. |
| Does SRP restrict the number of methods? | No. Several related methods can support one responsibility. |
| How do you test a maximum discount? | Test below, exactly at and above the amount that produces the cap. |

### Predict before running

1. Program 4 receives 2. Which lines print?
2. Program 5 receives 3. What does the caller receive?
3. Program 6 receives 2. Will the unknown-day message appear?
4. Program 12 receives `gold 1000`. What changes if the business rule becomes strictly above ₹1,000?
5. A student tests only `gold 50000` and `silver 50000`. Can the test prove that the two rates differ?

<details>
<summary><strong>Reveal answers</strong></summary>

1. Tuesday, Wednesday and After switch.
2. Friday. The Wednesday assignment is overwritten twice.
3. No. The case for 2 matches directly.
4. With the inclusive minimum the discount is ₹200. A strict minimum gives zero. Change the early return condition to `purchase <= MIN_PURCHASE` for that rule.
5. No. Both reach the ₹2,500 cap. At ₹3,000 the discounts differ, so that input distinguishes them.

</details>

### Practice checklist

- [ ] Write the weekday program without looking. Test 0, 1, 3, 7 and 11.
- [ ] Remove two breaks, predict the prints and inspect each executed line with F6.
- [ ] Debug `gold 900` and `gold 9000` without editing the source between runs.
- [ ] Test an unknown type and reversed arguments. Explain why they fail in different places.
- [ ] Add a fictional Platinum tier at 25%. Keep the minimum and maximum unchanged. Work out its cap threshold before running.
- [ ] Rebuild the calculator in your own Eclipse project using separate Driver and DiscountCalculator classes. Explain each method’s responsibility aloud.

**Final recall** — A case label decides where execution enters.

The following statements decide how far it travels.

In the shop example, select one rate, check the minimum, calculate the amount, enforce the cap and return the numeric result.

**Previous class** — Day 21 · Git introduction and basic commands

---

[← Previous](20-Git-Introduction-and-Basic-Commands-Day-21.md) · [Class index](README.md) · [Next →](22-Strings-Day-23.md)
