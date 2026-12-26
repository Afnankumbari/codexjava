<a id="lesson-08"></a>

## 08 - Operators - Day 09

[← Previous](07-Variables-Day-08.md) · [Class index](README.md) · [Next →](09-Methods-Day-10.md)

**📖 What is an operator?**

An operator tells Java to perform an action on one or more values.

Use `=` to assign a value, `==` to compare two numbers and `&&` to require two conditions.

**💡 Example** — For a 10% discount on ₹7,884, `7884 * 10 / 100.0` gives 788.4. With integer division, `10 / 100` gives 0.

# ☕ DAY 09 — Java Operators

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java

🎯 **Objective:** Understand assignment, arithmetic, relational, logical, unary and ternary operators, short-circuit evaluation and real-world programming logic.

> 📝 Based on your Day 09 lecture transcript. Programs are reconstructed from Sir's explanations. Additional explanations and technical corrections are marked with 💡.

---

# 📚 1. Revision of Previous Class

Sir started the lecture by revising the three types of variables.

| Variable | Belongs To | Default Value |
|---|---|---|
| 🟢 Local | Method or block | Not provided |
| 🔵 Instance | Object | Provided |
| 🟣 Static | Class | Provided |

```java
class Account
{
    int balance = 100;

    static int interestRate = 5;

    public static void main(String[] args)
    {
        int amount = 200;
    }
}
```

- `balance` → Instance variable.
- `interestRate` → Static variable.
- `amount` → Local variable.

Sir mentioned that instance variables and objects will be discussed in greater depth during upcoming sessions.

---

# 🔥 2. What is an Operator?

### 📖 Interview Definition

An **operator** is a symbol that works on values. In `a + b`, the operator is `+`. The values `a` and `b` are its **operands**.

### What is an Operand?

An **operand** is a value or expression on which an operator performs an operation.

### Example

```java
int result = 10 + 20;
```

| Component | Meaning |
|---|---|
| `10` | First operand |
| `20` | Second operand |
| `+` | Arithmetic operator |
| `=` | Assignment operator |
| `result` | Variable storing the result |

### Output

```text
30
```

---

# 🌳 3. Types of Operators in Java

```mermaid
flowchart TD
    A["☕ Java Operators"] --> B["Assignment"]
    A --> C["Arithmetic"]
    A --> D["Relational and Equality"]
    A --> E["Logical"]
    A --> F["Unary"]
    A --> G["Ternary"]

    B --> H["=, +=, -="]
    C --> I["+, -, *, /, %"]
    D --> J["Greater, Less, Equal"]
    E --> K["AND, OR, NOT"]
    F --> L["++, --"]
    G --> M["? :"]

    style A fill:#FFCC80,color:#000
    style B fill:#A5D6A7,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#CE93D8,color:#000
    style E fill:#FFE082,color:#000
    style F fill:#80CBC4,color:#000
    style G fill:#F48FB1,color:#000
```

### Classification Based on Number of Operands

| Type | Number of Operands | Example |
|---|---:|---|
| Unary | 1 | `a++` |
| Binary | 2 | `a + b` |
| Ternary | 3 | `a > b ? a : b` |

---

# 🟢 4. Assignment Operator (`=`)

### 📖 Definition

The **assignment operator** assigns the value of the right-hand expression to the variable on the left-hand side.

```java
int amount = 200;

int balance = 100;

int interestRate = 5;
```

### 🧑‍🏫 Sir's Explanation

Do not consider a single `=` as mathematical equality.

```java
int amount = 200;
```

This means we are assigning the value `200` to the variable `amount`.

## Difference Between `=` and `==`

| Operator | Name | Purpose |
|---|---|---|
| `=` | Assignment | Assigns a value |
| `==` | Equality | Checks equality |

```java
int amount = 200;

System.out.println(amount == 200);
```

### Output

```text
true
```

### 💡 Compound Assignment Operators

| Operator | Example | Equivalent for simple int variables |
|---|---|---|
| `+=` | `a += 5` | `a = a + 5` |
| `-=` | `a -= 5` | `a = a - 5` |
| `*=` | `a *= 5` | `a = a * 5` |
| `/=` | `a /= 5` | `a = a / 5` |
| `%=` | `a %= 5` | `a = a % 5` |

---

# 🔵 5. Arithmetic Operators

Arithmetic operators perform mathematical calculations.

Assume:

```java
int a = 10;
int b = 3;
```

| Operator | Operation | Expression | Result |
|---|---|---|---:|
| `+` | Addition | `a + b` | 13 |
| `-` | Subtraction | `a - b` | 7 |
| `*` | Multiplication | `a * b` | 30 |
| `/` | Division | `a / b` | 3 |
| `%` | Remainder | `a % b` | 1 |

### 💡 Important Interview Point

```java
System.out.println(10 / 3);
System.out.println(10.0 / 3);
System.out.println(10 % 3);
```

### Output

```text
3
3.3333333333333335
1
```

- `10 / 3` performs integer division.
- `10.0 / 3` performs floating-point division.
- `10 % 3` gives the remainder.

---

# 🟣 6. Relational and Equality Operators

### 📖 Interview Definition

Relational operators compare values to determine their ordering. Equality operators check whether values are equal or unequal. These comparisons produce a **boolean result**.

The result will always be either:

- ✅ `true`
- ❌ `false`

### Operators Table

Assume:

```java
int a = 20;
int b = 10;
```

| Operator | Meaning | Example | Result |
|---|---|---|---|
| `>` | Greater than | `a > b` | true |
| `<` | Less than | `a < b` | false |
| `>=` | Greater than or equal to | `a >= b` | true |
| `<=` | Less than or equal to | `a <= b` | false |
| `==` | Equal to | `a == b` | false |
| `!=` | Not equal to | `a != b` | true |

---

# 🚗 7. Sir's Real-World Example — Driving Licence Application

Sir explained relational operators using a driving licence application.

### 📋 Classroom Requirement

- Minimum age variable = 18.
- Compare the applicant's age against the minimum age.
- Display whether the applicant satisfies the condition.

*The age conditions below are classroom programming examples, not official licence eligibility rules.*

### 📄 Operators.java

```java
class Operators
{
    public static void main(String[] args)
    {
        int minimumAge = 18;
        int userAge = 20;

        System.out.println(minimumAge < userAge);
    }
}
```

### Output

```text
true
```

### 🧪 Dry Run

```java
minimumAge < userAge

18 < 20

true
```

If we change the applicant's age:

```java
int userAge = 15;
```

### Output

```text
false
```

Because:

```java
18 < 15   // false
```

---

# 💻 8. Making the Driving Licence Program Dynamic

Sir modified the program to accept the applicant's name and age through command-line arguments.

### 📄 Operators.java

```java
class Operators
{
    public static void main(String[] args)
    {
        int minimumAge = 18;

        String name = args[0];

        int userAge = Integer.parseInt(args[1]);

        System.out.println("Applying DL for " + name);

        System.out.println("Allowed to apply: "
                + (minimumAge < userAge));
    }
}
```

### Compilation

```cmd
javac Operators.java
```

### 🟢 Execution 1

```cmd
java Operators Suraj 25
```

```text
Applying DL for Suraj
Allowed to apply: true
```

### 🔴 Execution 2

```cmd
java Operators Afnan 15
```

```text
Applying DL for Afnan
Allowed to apply: false
```

### 🧠 Internal Working

```mermaid
flowchart TD
    A["java Operators Suraj 25"] --> B["String Array"]
    B --> C["args 0 = Suraj"]
    B --> D["args 1 = 25 as String"]
    D --> E["Integer.parseInt"]
    E --> F["userAge = 25"]
    F --> G{"18 < 25?"}
    G -->|True| H["Allowed"]
    G -->|False| I["Not Allowed"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style E fill:#FFE082,color:#000
    style H fill:#A5D6A7,color:#000
    style I fill:#EF9A9A,color:#000
```

### ⚠️ Important Boundary Condition

Sir demonstrated a strict greater-than comparison.

| User Age | `age > 18` | `age >= 18` |
|---:|---|---|
| 15 | false | false |
| 17 | false | false |
| 18 | false | true |
| 19 | true | true |
| 25 | true | true |

💡 If your requirement says **18 years or above**, use `>= 18`.

If your requirement says **above 18 years**, use `> 18`.

---

# 🔴 9. Classroom Interview Questions — Runtime Exceptions

Sir asked students to predict what would happen when incorrect inputs were supplied.

## Case 1 — Insufficient Arguments

```cmd
java Operators Suraj
```

### Internal Situation

| Index | Value |
|---|---|
| `args[0]` | Suraj |
| `args[1]` | Does not exist |

The program tries to execute:

```java
Integer.parseInt(args[1]);
```

### Error

```text
java.lang.ArrayIndexOutOfBoundsException:
Index 1 out of bounds for length 1
```

### Reason

We are trying to access an index that does not exist.

---

## Case 2 — Invalid Numerical Input

```cmd
java Operators Afnan Suraj
```

Internally:

```java
Integer.parseInt("Suraj");
```

### Error

```text
java.lang.NumberFormatException:
For input string: "Suraj"
```

### Reason

The String `"Suraj"` cannot be converted into an integer.

---

## 📊 Difference Between Both Exceptions

| Feature | ArrayIndexOutOfBoundsException | NumberFormatException |
|---|---|---|
| Cause | Invalid array index | Invalid numerical conversion |
| Example | `args[5]` when length is 2 | `Integer.parseInt("ABC")` |
| Occurs during | Runtime | Runtime |
| Prevention | Validate array length | Validate numerical input |

### 🧑‍🏫 Sir's Advice

When an interviewer asks what happens while the program runs, avoid simply saying **"Error will come."**

Explain:

- Which exception occurs?
- Why does it occur?
- Which statement causes it?
- How can it be prevented?

---

# 🟡 10. Logical Operators

### 📖 Interview Definition

Logical operators combine or reverse true or false values. For example, `!` changes true to false.

| Operator | Name | Meaning |
|---|---|---|
| `&&` | Logical AND | Both conditions must be true |
| `\|\|` | Logical OR | At least one condition must be true |
| `!` | Logical NOT | Reverses the boolean result |

---

# 🟢 11. Logical AND Operator (`&&`)

The AND operator returns true only when both conditions are true.

## Truth Table

| Condition A | Condition B | A && B |
|---|---|---|
| true | true | 🟢 true |
| true | false | 🔴 false |
| false | true | 🔴 false |
| false | false | 🔴 false |

### 🧑‍🏫 Sir's Driving Licence Example

Sir added another condition to the existing program.

- Minimum age = 18.
- Maximum age = 60.
- Applicant must satisfy both conditions.

```java
class Operators
{
    public static void main(String[] args)
    {
        int minimumAge = 18;
        int maximumAge = 60;

        String name = args[0];

        int userAge = Integer.parseInt(args[1]);

        boolean result = userAge > minimumAge
                         && userAge < maximumAge;

        System.out.println("Applicant: " + name);

        System.out.println("Allowed: " + result);
    }
}
```

### Execution

```cmd
java Operators Suraj 25
```

### Output

```text
Applicant: Suraj
Allowed: true
```

### 🧪 Dry Run

```java
userAge > minimumAge && userAge < maximumAge

25 > 18 && 25 < 60

true && true

true
```

### Different Test Cases

| Age | `age > 18` | `age < 60` | Final Result |
|---:|---|---|---|
| 15 | false | true | ❌ false |
| 18 | false | true | ❌ false |
| 20 | true | true | ✅ true |
| 25 | true | true | ✅ true |
| 59 | true | true | ✅ true |
| 60 | true | false | ❌ false |
| 65 | true | false | ❌ false |

The table shows the mathematical result of each individual comparison. Java may skip evaluating the second comparison through short-circuiting.

---

# 🔵 12. Logical OR Operator (`||`)

The OR operator returns true when at least one condition is true.

## Truth Table

| Condition A | Condition B | A \|\| B |
|---|---|---|
| true | true | 🟢 true |
| true | false | 🟢 true |
| false | true | 🟢 true |
| false | false | 🔴 false |

### 🧑‍🏫 Sir's Real-World Example — Coffee or Tea

Suppose someone asks you to bring:

**Coffee OR Tea**

- Coffee available → Acceptable.
- Tea available → Acceptable.
- Both available → Acceptable.
- Neither available → Not acceptable.

Sir also highlighted the difference between English **OR** and the Hindi word **Aur**, which normally means AND.

### 💡 Java Example

```java
class Beverage
{
    public static void main(String[] args)
    {
        boolean coffee = false;
        boolean tea = true;

        System.out.println(coffee || tea);
    }
}
```

### Output

```text
true
```

---

# 💳 13. Sir's Fund Transfer Example

Sir explained logical operators using a payment transaction scenario.

Suppose our sample application has the following limits:

- Minimum transfer amount — ₹1.
- Maximum transfer amount — ₹2,000.

### 📄 FundTransfer.java

```java
class FundTransfer
{
    public static void main(String[] args)
    {
        int minimumAmount = 1;

        int maximumAmount = 2000;

        int amount = Integer.parseInt(args[0]);

        boolean allowed = amount >= minimumAmount
                          && amount <= maximumAmount;

        System.out.println("Transfer allowed: " + allowed);
    }
}
```

### Execution 1

```cmd
java FundTransfer 500
```

```text
Transfer allowed: true
```

### Execution 2

```cmd
java FundTransfer -1
```

```text
Transfer allowed: false
```

### Execution 3

```cmd
java FundTransfer 2500
```

```text
Transfer allowed: false
```

## ⚠️ Why Should We Avoid OR for This Requirement?

Consider:

```java
amount >= 1 || amount <= 2000
```

Suppose:

```java
int amount = -1;
```

### Dry Run

```java
-1 >= 1 || -1 <= 2000

false || true

true
```

This incorrectly accepts a negative amount.

### Correct Logic

```java
amount >= 1 && amount <= 2000
```

### 🧠 Golden Rule

| Requirement | Operator |
|---|---|
| Value must be inside a range | `&&` |
| Value is outside a range | `\|\|` |

```java
// Inside range
amount >= 1 && amount <= 2000
```

```java
// Outside range
amount < 1 || amount > 2000
```

💡 These limits are hypothetical programming requirements used to practise operators.

---

# 🔥 14. Short-Circuit Evaluation

⭐ **Very important Java interview question.**

### 📖 Interview Definition

**Short-circuit evaluation** means Java skips the second condition when the first one decides the answer. For `&&`, it stops at false. For `||`, it stops at true.

---

## 🟢 Short-Circuit AND (`&&`)

If the first condition is false, Java skips the second condition.

```java
false && true
```

The result will always be false.

```mermaid
flowchart TD
    A["Evaluate First Condition"] --> B{"First Condition True?"}
    B -->|No| C["Skip Second Condition"]
    C --> D["Result = false"]
    B -->|Yes| E["Evaluate Second Condition"]
    E --> F{"Second Condition True?"}
    F -->|Yes| G["Result = true"]
    F -->|No| D

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#FFCC80,color:#000
    style D fill:#EF9A9A,color:#000
    style G fill:#A5D6A7,color:#000
```

### Example

```java
int age = 15;

boolean result = age > 18 && age < 60;
```

### Dry Run

```java
15 > 18 && 15 < 60

false && skipped

false
```

---

## 🔵 Short-Circuit OR (`||`)

If the first condition is true, Java skips the second condition.

```java
true || false
```

The result will always be true.

```mermaid
flowchart TD
    A["Evaluate First Condition"] --> B{"First Condition True?"}
    B -->|Yes| C["Skip Second Condition"]
    C --> D["Result = true"]
    B -->|No| E["Evaluate Second Condition"]
    E --> F{"Second Condition True?"}
    F -->|Yes| D
    F -->|No| G["Result = false"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#FFCC80,color:#000
    style D fill:#A5D6A7,color:#000
    style G fill:#EF9A9A,color:#000
```

### ⭐ Short-Circuit Cheat Sheet

| Expression | Second Condition Executed? | Result |
|---|---|---|
| `false && condition` | ❌ No | false |
| `true && condition` | ✅ Yes | Depends on second |
| `true \|\| condition` | ❌ No | true |
| `false \|\| condition` | ✅ Yes | Depends on second |

---

# 💡 15. Practical Importance of Short-Circuiting

Consider the following program.

```java
class ShortCircuit
{
    public static void main(String[] args)
    {
        int number = 0;

        boolean result = number != 0
                         && 100 / number > 5;

        System.out.println(result);
    }
}
```

### Output

```text
false
```

### Why No ArithmeticException?

```java
number != 0

0 != 0

false
```

Since the first condition is false, Java skips:

```java
100 / number > 5
```

Therefore, division by zero never occurs.

## Difference Between `&` and `&&`

| Feature | `&` | `&&` |
|---|---|---|
| Name | AND | Short-circuit AND |
| Boolean operands supported | ✅ | ✅ |
| Evaluates both boolean operands normally | ✅ | ❌ May skip second |
| Integer bitwise operations | ✅ | ❌ |

```java
int number = 0;

System.out.println(number != 0 & 100 / number > 5);
```

### Error

```text
java.lang.ArithmeticException: / by zero
```

The same distinction applies to `|` and `||` with boolean operands.

---

# 🟠 16. Logical NOT Operator (`!`)

💡 **Additional Explanation**

The NOT operator reverses a boolean value.

| Input | Result |
|---|---|
| `!true` | false |
| `!false` | true |

### Example

```java
boolean isLoggedIn = false;

System.out.println(!isLoggedIn);
```

### Output

```text
true
```

Real-world usage:

```java
boolean isAccountBlocked = false;

boolean canLogin = !isAccountBlocked;
```

---

# 🩷 17. Ternary Operator (`? :`)

### 📖 Interview Definition

The **ternary operator** chooses between two expressions. In `condition ? a : b`, Java evaluates `a` if the condition is true. Otherwise it evaluates `b`.

It is called ternary because it takes three operands.

### Syntax

```java
condition ? valueIfTrue : valueIfFalse;
```

### 🎨 Internal Working

```mermaid
flowchart TD
    A["Evaluate Condition"] --> B{"True or False?"}
    B -->|True| C["Evaluate First Expression"]
    B -->|False| D["Evaluate Second Expression"]
    C --> E["Return Selected Value"]
    D --> E

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#EF9A9A,color:#000
    style E fill:#CE93D8,color:#000
```

---

## 💻 Sir's Driving Licence Program Using Ternary Operator

```java
class Operators
{
    public static void main(String[] args)
    {
        int minimumAge = 18;

        String name = args[0];

        int userAge = Integer.parseInt(args[1]);

        String message = userAge > minimumAge
                         ? "Allowed"
                         : "Not Allowed";

        System.out.println("Applicant: " + name);

        System.out.println(message);
    }
}
```

### 🟢 Execution 1

```cmd
java Operators Afnan 22
```

```text
Applicant: Afnan
Allowed
```

### 🔴 Execution 2

```cmd
java Operators Rahul 12
```

```text
Applicant: Rahul
Not Allowed
```

### Dry Run

```java
String message = 22 > 18 ? "Allowed" : "Not Allowed";
```

```java
String message = true ? "Allowed" : "Not Allowed";
```

```java
String message = "Allowed";
```

### 💡 Combining AND with Ternary

```java
String message = age > 18 && age < 60
                 ? "Allowed"
                 : "Not Allowed";
```

---

# 🟤 18. Unary Operators

Sir briefly introduced unary operators towards the end of the lecture.

### 📖 Definition

A unary operator is an operator that works on a single operand.

| Operator | Name | Purpose |
|---|---|---|
| `++` | Increment | Increase by 1 |
| `--` | Decrement | Decrease by 1 |
| `!` | Logical NOT | Reverse boolean value |
| `-` | Unary minus | Negate numerical value |
| `+` | Unary plus | Numeric unary promotion |

## A. Post-Increment (`i++`)

```java
int i = 10;

System.out.println(i++);

System.out.println(i);
```

### Output

```text
10
11
```

First use the existing value, then increment.

## B. Pre-Increment (`++i`)

```java
int i = 10;

System.out.println(++i);

System.out.println(i);
```

### Output

```text
11
11
```

First increment, then use the updated value.

## C. Post-Decrement (`i--`)

```java
int i = 10;

System.out.println(i--);

System.out.println(i);
```

### Output

```text
10
9
```

## D. Pre-Decrement (`--i`)

```java
int i = 10;

System.out.println(--i);

System.out.println(i);
```

### Output

```text
9
9
```

### 📊 Complete Comparison

Assuming each example starts independently with `i = 10`.

| Expression | Value Used | Final Value of i |
|---|---:|---:|
| `i++` | 10 | 11 |
| `++i` | 11 | 11 |
| `i--` | 10 | 9 |
| `--i` | 9 | 9 |

---

# 🛒 19. Sir's Real-World Practice Questions

Sir gave three important use cases and asked students to build programming logic using operators.

The following are sample solutions to those classroom requirements.

## 🟢 Use Case 1 — Zepto Free Delivery

### Requirement

Provide free delivery if the order value exceeds ₹500.

```java
class Zepto
{
    public static void main(String[] args)
    {
        int orderValue = Integer.parseInt(args[0]);

        String delivery = orderValue > 500
                          ? "Free Delivery"
                          : "Delivery Charges Applicable";

        System.out.println(delivery);
    }
}
```

### Execution

```cmd
java Zepto 750
```

```text
Free Delivery
```

| Order Value | Result |
|---:|---|
| ₹300 | Delivery charges applicable |
| ₹500 | Delivery charges applicable |
| ₹501 | Free delivery |
| ₹1,000 | Free delivery |

---

## 🔵 Use Case 2 — Amazon Prime Delivery

### Requirement

Provide same-day delivery to Prime customers in this example.

```java
class Amazon
{
    public static void main(String[] args)
    {
        boolean isPrimeUser = true;

        String delivery = isPrimeUser
                          ? "Same Day Delivery"
                          : "Standard Delivery";

        System.out.println(delivery);
    }
}
```

### Output

```text
Same Day Delivery
```

---

## 🟣 Use Case 3 — Transaction Charges

### Classroom Requirement

Calculate a 3% transaction charge if the transaction amount exceeds ₹2,000.

```java
class Transaction
{
    public static void main(String[] args)
    {
        double amount = Double.parseDouble(args[0]);

        double charges = amount > 2000
                         ? amount * 3 / 100
                         : 0;

        System.out.println("Amount: " + amount);

        System.out.println("Charges: " + charges);
    }
}
```

### Execution

```cmd
java Transaction 5000
```

### Output

```text
Amount: 5000.0
Charges: 150.0
```

### Dry Run

\[
\text{Charges}=\frac{5000\times3}{100}
\]

\[
\text{Charges}=150
\]

| Amount | Charges |
|---:|---:|
| ₹1,000 | ₹0 |
| ₹2,000 | ₹0 |
| ₹3,000 | ₹90 |
| ₹5,000 | ₹150 |
| ₹10,000 | ₹300 |

💡 These are hypothetical classroom requirements, not verified current Zepto, Amazon or UPI policies.

---

# 🙋 20. Student Doubts and Classroom Discussions

### ❓ When does short-circuiting happen?

- With `&&`, when the first condition is false.
- With `||`, when the first condition is true.

### ❓ Why do we convert command-line arguments into integers?

Command-line arguments are received as Strings. Numerical comparison needs suitable numerical values.

```java
int age = Integer.parseInt(args[1]);
```

### ❓ What happens if a local variable is not initialized?

Reading an uninitialized local variable causes a compilation error.

### ❓ What happens if the array index does not exist?

Java throws `ArrayIndexOutOfBoundsException`.

### 🧑‍🏫 Other Classroom Discussions

- Sir helped an online student with screen sharing.
- Students were asked to explain programs and predict outputs.
- Sir randomly selected students for technical questions.
- Students were asked to introduce themselves within one minute.
- Introductions included name, hobbies, graduation year and learning journey.
- Sir explained that regular speaking practice would reduce interview fear.

---

# 🎯 21. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What is an operator? | A symbol that performs an operation on operands. |
| 2 | What is an operand? | A value or expression on which an operator acts. |
| 3 | Difference between `=` and `==`? | Assignment and equality comparison. |
| 4 | What do relational operators return? | Boolean values. |
| 5 | When does AND return true? | When both conditions are true. |
| 6 | When does OR return false? | When both conditions are false. |
| 7 | What is short-circuit evaluation? | Skipping an unnecessary second operand. |
| 8 | When does `&&` skip its second operand? | When the first operand is false. |
| 9 | When does `\|\|` skip its second operand? | When the first operand is true. |
| 10 | What is the ternary operator? | A conditional operator using three operands. |
| 11 | What is a unary operator? | An operator working on one operand. |
| 12 | Difference between `++i` and `i++`? | Increment before use versus after use. |
| 13 | What does `%` return? | Remainder. |
| 14 | What does `!` do? | Reverses a boolean value. |
| 15 | What is `10 / 3` in Java? | 3 |
| 16 | What is `10 % 3`? | 1 |
| 17 | Can short-circuiting prevent runtime exceptions? | Yes, by skipping unsafe expressions. |
| 18 | Can we combine logical and ternary operators? | Yes. |

---

# 📝 22. Additional Practice Questions

Try solving these independently using only operators and ternary expressions.

### 🟢 Question 1 — Even or Odd

Accept a number through command-line arguments.

```cmd
java EvenOdd 25
```

Expected output:

```text
Odd
```

**Hint:** Use `%` and `?:`.

### 🟢 Question 2 — Student Result

- Marks greater than or equal to 35 → Pass.
- Otherwise → Fail.

### 🟡 Question 3 — Shopping Discount

- Order amount above ₹1,000 → 10% discount.
- Otherwise → No discount.

Display the discount and final payable amount.

### 🟡 Question 4 — Login Validation

A user can log in only when:

- Username is valid.
- Password is valid.
- Account is not blocked.

**Hint**

```java
validUsername && validPassword && !isBlocked
```

### 🔴 Question 5 — Predict the Output

```java
class Test
{
    public static void main(String[] args)
    {
        int a = 10;
        int b = 20;

        boolean result = a > b && ++a > 5;

        System.out.println(result);
        System.out.println(a);
        System.out.println(b);
    }
}
```

Think carefully about **short-circuit evaluation** before checking the answer.

<details>
<summary>💡 Show Answer</summary>

```text
false
10
20
```

`a > b` means `10 > 20`, which is false.

Because the operator is `&&`, Java skips `++a > 5`.

Therefore, `a` remains 10.

</details>

---

# ⚡ 23. One-Minute Revision Cheat Sheet

| Operator | Meaning |
|---|---|
| `=` | Assignment |
| `==` | Equal to |
| `!=` | Not equal to |
| `>` | Greater than |
| `<` | Less than |
| `>=` | Greater than or equal |
| `<=` | Less than or equal |
| `&&` | Both conditions must be true |
| `\|\|` | At least one condition must be true |
| `!` | Reverse boolean |
| `%` | Remainder |
| `++i` | Increment before use |
| `i++` | Increment after use |
| `--i` | Decrement before use |
| `i--` | Decrement after use |
| `?:` | Conditional selection |

## 🧠 Important Logic Cheat Sheet

| Requirement | Java Expression |
|---|---|
| Positive number | `number > 0` |
| Negative number | `number < 0` |
| Even number | `number % 2 == 0` |
| Odd number | `number % 2 != 0` |
| Between 18 and 60 inclusive | `age >= 18 && age <= 60` |
| Outside 18–60 | `age < 18 \|\| age > 60` |
| Maximum of two numbers | `a > b ? a : b` |
| Minimum of two numbers | `a < b ? a : b` |
| Pass or Fail | `marks >= 35 ? "Pass" : "Fail"` |
| Account active | `!isBlocked` |

---

# 🏆 Sir's Final Advice

- Practise operators using real-world applications.
- Observe how Amazon, Zepto and payment applications make decisions.
- Identify 10–20 additional use cases yourself.
- Write every line of code independently.
- Predict the output before execution.
- Explain exceptions using their exact technical names.
- Improve communication skills alongside programming skills.
- Prepare for the **Friday class test** announced during the lecture.

> ⭐ **Most important takeaway:** Programming logic becomes easier when you learn to convert real-world requirements into conditions using relational, logical and ternary operators.

**✅ DAY 09 — COMPLETED**

---

[← Previous](07-Variables-Day-08.md) · [Class index](README.md) · [Next →](09-Methods-Day-10.md)
