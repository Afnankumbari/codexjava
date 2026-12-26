<a id="lesson-09"></a>

## 09 - Methods - Day 10

[← Previous](08-Operators-Day-09.md) · [Class index](README.md) · [Next →](10-Access-Modifiers-Day-11.md)

**📖 What is a method?**

A method is a named block of code that performs a task when you call it.

A **parameter** receives input. An **argument** is the value you pass. A **return value** is the result sent back.

**💡 Example** — In `int square(int n) { return n * n; }`, the parameter is `n`. Calling `square(4)` returns 16.

# ☕ DAY 10 — Java Methods

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java

🎯 **Objective:** Understand method declaration, method calling, parameters, arguments, return types, code reusability and the Single Responsibility Principle.

> 📝 Based on your Day 10 lecture transcript. Programs are reconstructed from Sir's explanations. Additional explanations and technical corrections are marked with 💡.

---

# 📚 1. Revision of Previous Class

Sir started the lecture by revising Java operators.

| Operator | Purpose |
|---|---|
| `=` | Assignment |
| `+`, `-`, `*`, `/` | Arithmetic calculations |
| `>`, `<`, `>=`, `<=` | Comparison |
| `&&` | Logical AND |
| `\|\|` | Logical OR |
| `++`, `--` | Increment and decrement |
| `? :` | Conditional selection |

Sir explained that these operators will be used almost every day while developing applications and writing business logic.

---

# 🧑‍💻 2. What Does a Software Engineer Do?

Sir explained that software engineering involves two major activities.

- **Software Development**
- **Software Maintenance**

## 🟢 A. Software Development

Developing new features and functionality based on business requirements.

Examples:

- Developing a payment system.
- Creating a login functionality.
- Implementing order cancellation.
- Developing a fund transfer feature.

## 🔵 B. Software Maintenance

Maintaining existing applications to ensure they continue working correctly and efficiently.

Examples:

- Fixing bugs.
- Improving application performance.
- Monitoring CPU usage.
- Checking disk space.
- Updating existing functionality.

### 🧑‍🏫 Sir's Real-World Example

Just like a vehicle needs periodic servicing and maintenance, software applications also need continuous maintenance.

Applications such as Amazon have engineering teams responsible for maintaining existing functionality and introducing new features.

---

# 🟣 3. What is Business Logic?

### 📖 Interview Definition

**Business logic** means the rules a program follows to do its job. For example, a shop may limit a discount to ₹300.

### Example — Banking Application

Suppose a customer wants to transfer ₹100.

The application may need to:

- Verify the sender's account.
- Check the available balance.
- Validate the receiver's account.
- Deduct the amount from the sender.
- Credit the amount to the receiver.
- Return the transaction status.

All these operations are part of the business logic.

```mermaid
flowchart TD
    A["📥 Input Data"] --> B["Business Logic"]
    B --> C["Validate Input"]
    C --> D["Perform Calculations"]
    D --> E["Update Information"]
    E --> F["📤 Return Result"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#80CBC4,color:#000
    style F fill:#A5D6A7,color:#000
```

### ❓ Where do we write business logic in Java?

We usually write business logic inside **methods**.

---

# 🔥 4. What is a Method in Java?

### 📖 Interview Definition

A **method** is a named block of code in a class or interface. It can take input, perform a task and return a result.

### Simple Understanding

A method is a piece of reusable code that performs some work whenever it is called.

### Real-World Examples

| Method Name | Responsibility |
|---|---|
| `doTransaction()` | Perform a transaction |
| `calculateSalary()` | Calculate salary |
| `sendEmail()` | Send an email |
| `verifyOtp()` | Verify OTP |
| `placeOrder()` | Place an order |
| `calculateDiscount()` | Calculate discount |
| `getBalance()` | Retrieve account balance |

### 🎨 How a Method Works

```mermaid
flowchart LR
    A["📥 Input"] --> B["⚙️ Method"]
    B --> C["📤 Output"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#A5D6A7,color:#000
```

---

# 🧩 5. Anatomy of a Java Method

### General Syntax

```java
accessModifier static returnType methodName(parameters)
{
    // Business logic

    return value;
}
```

The `static` keyword is optional, and a `void` method does not return a value.

### Example

```java
public static int addNumbers(int a, int b)
{
    int sum = a + b;

    return sum;
}
```

## 🔍 Complete Breakdown

| Component | Example | Purpose |
|---|---|---|
| Access modifier | `public` | Controls accessibility |
| Non-access modifier | `static` | Associates method with the class |
| Return type | `int` | Specifies the result type |
| Method name | `addNumbers` | Identifies the method |
| Parameters | `int a, int b` | Receives input values |
| Method body | `{ }` | Contains implementation |
| Business logic | `a + b` | Performs the task |
| Return statement | `return sum;` | Sends result to caller |

### ⭐ Method Naming Convention

Methods should follow **camelCase**.

| ❌ Poor Name | ✅ Recommended Name |
|---|---|
| `AddNumbers()` | `addNumbers()` |
| `DoTransaction()` | `doTransaction()` |
| `calculatesalary()` | `calculateSalary()` |
| `GetBalance()` | `getBalance()` |
| `abc()` | `processPayment()` |

Sir emphasised that method names should clearly communicate their responsibilities.

---

# 🏦 6. Sir's Main Program — Fund Transfer Application

Sir took a real-world banking example to explain how methods work.

## 📋 Requirement

Develop a method that transfers money from one account to another.

### Input

| Parameter | Data Type | Example |
|---|---|---|
| Transaction amount | `int` | 10 |
| Sender account number | `String` | `"1001"` |
| Receiver account number | `String` | `"1002"` |

### Output

| Return Value | Meaning |
|---|---|
| `true` | Transaction successful |
| `false` | Transaction failed |

### Business Logic

- Sender's initial balance = ₹100.
- Receiver's initial balance = ₹200.
- Transfer amount = ₹10.
- Deduct ₹10 from sender.
- Credit ₹10 to receiver.
- Return transaction status.

---

# 💻 7. Complete Fund Transfer Program

### 📄 FundTransfer.java

```java
class FundTransfer
{
    public static boolean doTransaction(
            int transactionAmount,
            String senderAccountNumber,
            String receiverAccountNumber)
    {
        System.out.println("Entered doTransaction method");

        int senderBalance = 100;

        int receiverBalance = 200;

        senderBalance = senderBalance - transactionAmount;

        receiverBalance = receiverBalance + transactionAmount;

        System.out.println("Sender Balance: "
                + senderBalance);

        System.out.println("Receiver Balance: "
                + receiverBalance);

        System.out.println("Ending doTransaction method");

        return true;
    }

    public static void main(String[] args)
    {
        System.out.println("Main method started");

        boolean result = FundTransfer.doTransaction(
                10, "1001", "1002");

        System.out.println("Is transaction successful? "
                + result);

        System.out.println("Main method ended");
    }
}
```

### Compilation

```cmd
javac FundTransfer.java
```

### Execution

```cmd
java FundTransfer
```

### 🟢 Expected Output

```text
Main method started
Entered doTransaction method
Sender Balance: 90
Receiver Balance: 210
Ending doTransaction method
Is transaction successful? true
Main method ended
```

> 💡 This is a simplified classroom simulation. The balances are local variables and the method always returns `true`. Actual banking applications need validation, persistent storage and transaction management.

---

# 🔍 8. Line-by-Line Explanation

## Step 1 — Method Declaration

```java
public static boolean doTransaction(
        int transactionAmount,
        String senderAccountNumber,
        String receiverAccountNumber)
```

- `public` → Method is publicly accessible.
- `static` → Can be called using the class name.
- `boolean` → Returns either true or false.
- `doTransaction` → Method name.
- Three parameters → Receive transaction information.

## Step 2 — Initialize Balances

```java
int senderBalance = 100;

int receiverBalance = 200;
```

Two local variables are created inside the method.

## Step 3 — Debit Sender

```java
senderBalance = senderBalance - transactionAmount;
```

Calculation:

```java
senderBalance = 100 - 10;

senderBalance = 90;
```

## Step 4 — Credit Receiver

```java
receiverBalance = receiverBalance + transactionAmount;
```

Calculation:

```java
receiverBalance = 200 + 10;

receiverBalance = 210;
```

## Step 5 — Return Result

```java
return true;
```

Returns the boolean value `true` to the calling method.

## Step 6 — Capture Returned Value

```java
boolean result = FundTransfer.doTransaction(
        10, "1001", "1002");
```

After method execution, the assignment effectively becomes:

```java
boolean result = true;
```

---

# 🧪 9. Complete Dry Run

### Before Transaction

| Account | Balance |
|---|---:|
| Sender | ₹100 |
| Receiver | ₹200 |
| **Total** | **₹300** |

### After Transaction

| Account | Calculation | Balance |
|---|---|---:|
| Sender | 100 − 10 | ₹90 |
| Receiver | 200 + 10 | ₹210 |
| **Total** | 90 + 210 | **₹300** |

### 🎨 Visual Representation

```mermaid
flowchart TD
    subgraph BEFORE["Before Transaction"]
        A["Sender ₹100"]
        B["Receiver ₹200"]
    end

    A -->|Debit ₹10| C["Transfer ₹10"]
    C -->|Credit ₹10| D["Receiver ₹210"]
    A --> E["Sender ₹90"]
    B --> D

    subgraph AFTER["After Transaction"]
        E
        D
    end

    E --> F["Total ₹300"]
    D --> F

    style A fill:#90CAF9,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#FFE082,color:#000
    style E fill:#FFCC80,color:#000
    style D fill:#A5D6A7,color:#000
    style F fill:#CE93D8,color:#000
```

### 😂 Sir's Observation

Sir jokingly explained that money moves from one person to another while the total amount remains the same in this example.

---

# 🚀 10. How Method Calling Works Internally

🔥 **One of the most important concepts in today's lecture.**

Consider:

```java
boolean result = FundTransfer.doTransaction(
        10, "1001", "1002");
```

### Step-by-Step Execution

1. JVM starts executing the main method.
2. The first print statement executes.
3. The program encounters the `doTransaction()` method call.
4. Execution transfers to `doTransaction()`.
5. Arguments are assigned to parameters.
6. The transaction logic executes.
7. The method returns `true`.
8. Execution returns to `main()`.
9. The returned value is assigned to `result`.
10. Remaining statements inside `main()` execute.

### 🎨 Execution Flow Diagram

```mermaid
flowchart TD
    A["🚀 JVM Starts"] --> B["main Method"]
    B --> C["Print Main Started"]
    C --> D["Call doTransaction"]

    subgraph METHOD["doTransaction Method"]
        E["Receive Arguments"]
        F["Sender Balance = 100"]
        G["Receiver Balance = 200"]
        H["Debit 10"]
        I["Credit 10"]
        J["return true"]

        E --> F --> G --> H --> I --> J
    end

    D --> E
    J --> K["Return to main"]
    K --> L["boolean result = true"]
    L --> M["Print Result"]
    M --> N["Main Method Ends"]

    style A fill:#90CAF9,color:#000
    style D fill:#FFE082,color:#000
    style METHOD fill:#EDE7F6,color:#000
    style J fill:#A5D6A7,color:#000
    style K fill:#80CBC4,color:#000
    style N fill:#FFCC80,color:#000
```

### ⭐ Important Understanding

Writing a method above the main method does not mean it executes first.

Execution starts through the application entry point. Other methods execute when they are invoked.

---

# 🧠 11. Stack Memory During Method Execution

💡 **Additional explanation connecting Day 08 and Day 10.**

Whenever a method is called, a new method frame is created in the JVM stack.

## Stage 1 — Main Method Starts

```mermaid
flowchart TD
    subgraph STACK["🔵 JVM Stack"]
        A["main Method Frame"]
        B["args Reference"]
        A --> B
    end

    style STACK fill:#BBDEFB,color:#000
    style A fill:#90CAF9,color:#000
```

## Stage 2 — doTransaction() is Called

```mermaid
flowchart TD
    subgraph STACK["JVM Stack"]
        subgraph TOP["🟣 doTransaction Frame"]
            A["transactionAmount = 10"]
            B["senderBalance = 100"]
            C["receiverBalance = 200"]
            D["Account Number References"]
        end

        subgraph BOTTOM["🔵 main Frame"]
            E["Waiting for Method Result"]
        end
    end

    E --> TOP

    style TOP fill:#E1BEE7,color:#000
    style BOTTOM fill:#BBDEFB,color:#000
    style STACK fill:#F5F5F5,color:#000
```

## Stage 3 — Method Returns

```mermaid
flowchart TD
    A["doTransaction returns true"] --> B["doTransaction Frame Removed"]
    B --> C["main Frame Resumes"]
    C --> D["result = true"]
    D --> E["main Completes"]
    E --> F["main Frame Removed"]

    style A fill:#A5D6A7,color:#000
    style B fill:#FFCC80,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#CE93D8,color:#000
```

### Important Points

- Every method invocation gets its own frame.
- Local variables belong to their respective method frames.
- The calling method waits for the called method to complete in this ordinary synchronous example.
- Method frames are removed when their execution completes.
- The stack follows **LIFO — Last In, First Out**.

---

# 🟡 12. Parameters vs Arguments

Sir explained that a method expects some information from its caller.

## 📖 Parameter

A **parameter** is a variable declared in a method definition to receive an input value.

## 📖 Argument

An **argument** is an actual value or expression supplied during a method call.

### Method Declaration

```java
static int addNumbers(int a, int b)
{
    return a + b;
}
```

Here, `a` and `b` are parameters.

### Method Calling

```java
addNumbers(10, 20);
```

Here, `10` and `20` are arguments.

### 🎨 Internal Mapping

```mermaid
flowchart TD
    A["addNumbers 10, 20"] --> B["Argument 10"]
    A --> C["Argument 20"]
    B --> D["Parameter a = 10"]
    C --> E["Parameter b = 20"]
    D --> F["return a + b"]
    E --> F
    F --> G["30"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#CE93D8,color:#000
    style E fill:#CE93D8,color:#000
    style G fill:#A5D6A7,color:#000
```

| Parameter | Argument |
|---|---|
| Declared in method definition | Supplied during method call |
| Represents expected input | Represents actual input |
| `int a, int b` | `10, 20` |
| Also called formal parameter | Also called actual argument |

---

# 🟠 13. What is a Return Type?

### 📖 Interview Definition

The **return type** tells you what kind of value a method sends back. Use `void` when it sends back no value.

Java is a strongly typed language, so the returned value must be compatible with the declared return type.

| Return Type | Example Method | Possible Result |
|---|---|---|
| `int` | `addNumbers()` | 30 |
| `double` | `calculateDiscount()` | 250.50 |
| `boolean` | `doTransaction()` | true |
| `String` | `getCustomerName()` | "Afnan" |
| `char` | `getGrade()` | 'A' |
| `void` | `displayMessage()` | No returned value |

## A. Method Returning int

```java
static int add(int a, int b)
{
    return a + b;
}
```

## B. Method Returning boolean

```java
static boolean isEligible(int age)
{
    return age >= 18;
}
```

## C. Method Returning String

```java
static String getMessage()
{
    return "Welcome to Kodewala";
}
```

## D. Method Returning void

```java
static void display()
{
    System.out.println("Hello");
}
```

---

# ⚠️ 14. Difference Between return and println()

💡 **Very important beginner and interview concept.**

## Using System.out.println()

```java
static void add(int a, int b)
{
    System.out.println(a + b);
}
```

This displays the result on the console.

## Using return

```java
static int add(int a, int b)
{
    return a + b;
}
```

This sends the result back to the caller.

### Example

```java
int result = add(10, 20);

System.out.println(result);

System.out.println(result * 2);
```

### Output

```text
30
60
```

| `return` | `System.out.println()` |
|---|---|
| Sends a value back to the caller | Displays information |
| Ends the current method execution | Normally continues execution |
| Returned value can be reused | Printed output is not a returned result |
| Can support further calculations | Used for displaying information |

> ⭐ Printing a result and returning a result are two different operations.

---

# 🔵 15. Why Did Sir Use String for Account Numbers?

### ❓ Classroom Question

Why are sender and receiver account numbers declared as Strings when they contain digits?

```java
String senderAccountNumber = "00123456789";
```

### 🧑‍🏫 Sir's Explanation

We usually do not perform mathematical operations on account numbers.

An account number is an identifier.

### 💡 Additional Reasons

- Preserves leading zeros.
- Supports long identifiers.
- Avoids numeric overflow.
- Can support letters and other permitted characters.

### Example

```java
String accountNumber = "00123456";

System.out.println(accountNumber);
```

### Output

```text
00123456
```

### Similar Use Cases

| Information | Suitable Type |
|---|---|
| Account number | String |
| Phone number | String |
| PIN code | String |
| Employee ID | String |
| Customer name | String |
| Transaction status | boolean |
| Exact monetary calculations | BigDecimal |

💡 Using `String` alone does not make sensitive information secure.

---

# 🟣 16. Static vs Non-Static Methods

Sir explained that he initially declared `doTransaction()` as static to simplify method calling.

## 🟢 Static Method

```java
class Payment
{
    static void doPayment()
    {
        System.out.println("Payment initiated");
    }

    public static void main(String[] args)
    {
        Payment.doPayment();
    }
}
```

## 🔵 Non-Static Method

```java
class Payment
{
    void doPayment()
    {
        System.out.println("Payment initiated");
    }

    public static void main(String[] args)
    {
        Payment obj = new Payment();

        obj.doPayment();
    }
}
```

### Comparison

| Feature | Static Method | Instance Method |
|---|---|---|
| Belongs to | Class | Object |
| Object required | ❌ | ✅ |
| Calling syntax | `ClassName.method()` | `object.method()` |
| Direct instance variable access | ❌ | ✅ |
| Can use `this` | ❌ | ✅ |

Sir mentioned that declaring the transaction method static was a temporary teaching simplification.

---

# 🏗️ 17. SOLID Design Principles — Introduction

🔥 Sir introduced an important software engineering concept called **SOLID**.

SOLID represents five object-oriented design principles used to improve code maintainability and flexibility.

| Letter | Principle |
|---|---|
| **S** | Single Responsibility Principle |
| **O** | Open/Closed Principle |
| **L** | Liskov Substitution Principle |
| **I** | Interface Segregation Principle |
| **D** | Dependency Inversion Principle |

Sir primarily discussed the first principle.

---

# 🟢 18. Single Responsibility Principle — SRP

### 📖 Interview Definition

The **Single Responsibility Principle** states that a class should have one reason to change. Its responsibilities should belong to one coherent purpose.

### 🧑‍🏫 Sir's Example

Suppose we have a class named `FundTransfer`.

It should contain functionality related to fund transfers.

Avoid mixing unrelated business responsibilities inside the same class.

### ❌ Poor Design

```java
class FundTransfer
{
    void transferMoney()
    {
    }

    void openAccount()
    {
    }

    void applyForLoan()
    {
    }

    void createFixedDeposit()
    {
    }
}
```

This class handles multiple unrelated responsibilities.

### ✅ Improved Design

```java
class FundTransfer
{
    void transferMoney()
    {
    }
}

class AccountService
{
    void openAccount()
    {
    }
}

class LoanService
{
    void applyForLoan()
    {
    }
}

class DepositService
{
    void createFixedDeposit()
    {
    }
}
```

### 🎨 Visual Representation

```mermaid
flowchart TD
    A["🏦 Banking Application"] --> B["FundTransfer"]
    A --> C["AccountService"]
    A --> D["LoanService"]
    A --> E["DepositService"]

    B --> F["transferMoney"]
    C --> G["openAccount"]
    D --> H["applyForLoan"]
    E --> I["createFixedDeposit"]

    style A fill:#FFCC80,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#CE93D8,color:#000
    style E fill:#80CBC4,color:#000
```

### ⚠️ Important Clarification

Single responsibility does **not** mean a class must contain only one method.

A class can contain multiple related methods.

```java
class FundTransfer
{
    void validateTransfer()
    {
    }

    void transferMoney()
    {
    }

    void getTransferStatus()
    {
    }
}
```

### Advantages

- Easier maintenance.
- Better readability.
- Easier debugging.
- Easier testing.
- Fewer unrelated changes.

Sir explained that developers should think about whether their code will remain maintainable even after many years.

---

# 💻 19. Sir's Classroom Assignment — Add Two Numbers Using a Method

### 📋 Requirements

- Accept two numbers through command-line arguments.
- Create a separate method for addition.
- Return the sum from that method.
- Print the returned result inside `main()`.
- Follow proper naming conventions.

### 📄 AddNumbers.java

```java
class AddNumbers
{
    public static int doAddition(
            int firstNumber, int secondNumber)
    {
        int sum = firstNumber + secondNumber;

        return sum;
    }

    public static void main(String[] args)
    {
        int number1 = Integer.parseInt(args[0]);

        int number2 = Integer.parseInt(args[1]);

        int result = AddNumbers.doAddition(
                number1, number2);

        System.out.println("Sum is " + result);
    }
}
```

### Compilation

```cmd
javac AddNumbers.java
```

### Execution

```cmd
java AddNumbers 20 30
```

### Output

```text
Sum is 50
```

## 🧪 Complete Dry Run

| Step | Operation | Result |
|---|---|---|
| 1 | `args[0]` | `"20"` |
| 2 | `args[1]` | `"30"` |
| 3 | `Integer.parseInt(args[0])` | 20 |
| 4 | `Integer.parseInt(args[1])` | 30 |
| 5 | `doAddition(20,30)` | Method called |
| 6 | `firstNumber` | 20 |
| 7 | `secondNumber` | 30 |
| 8 | `sum = 20 + 30` | 50 |
| 9 | `return sum` | Returns 50 |
| 10 | `result = 50` | Value stored |
| 11 | Print result | Sum is 50 |

### 🎨 Execution Flow

```mermaid
flowchart TD
    A["java AddNumbers 20 30"] --> B["main Method"]
    B --> C["Convert String to int"]
    C --> D["number1 = 20"]
    C --> E["number2 = 30"]
    D --> F["Call doAddition"]
    E --> F
    F --> G["sum = 20 + 30"]
    G --> H["return 50"]
    H --> I["main receives result"]
    I --> J["Print Sum is 50"]

    style A fill:#90CAF9,color:#000
    style C fill:#FFE082,color:#000
    style F fill:#CE93D8,color:#000
    style H fill:#80CBC4,color:#000
    style J fill:#A5D6A7,color:#000
```

---

# 🔥 20. Why Do We Need Methods? — Code Reusability

Sir demonstrated that the same method can be called multiple times with different inputs.

```java
class Calculator
{
    static int add(int a, int b)
    {
        return a + b;
    }

    public static void main(String[] args)
    {
        System.out.println(add(10, 20));

        System.out.println(add(100, 200));

        System.out.println(add(500, 600));
    }
}
```

### Output

```text
30
300
1100
```

### Internal Representation

```mermaid
flowchart TD
    A["add 10, 20"] --> D["Reusable add Method"]
    B["add 100, 200"] --> D
    C["add 500, 600"] --> D

    D --> E["return a + b"]

    E --> F["30"]
    E --> G["300"]
    E --> H["1100"]

    style D fill:#CE93D8,color:#000
    style E fill:#90CAF9,color:#000
    style F fill:#A5D6A7,color:#000
    style G fill:#A5D6A7,color:#000
    style H fill:#A5D6A7,color:#000
```

### 🧑‍🏫 Sir's Explanation

If you need to perform the same operation 100 times, you don't have to write the same logic 100 times.

Write the method once and call it whenever required.

### Advantages of Methods

- **Code reusability**
- Reduced code duplication
- Better readability
- Easier maintenance
- Easier debugging
- Improved modularity
- Easier unit testing

---

# 📂 21. Types of Methods

Sir introduced two major categories of methods.

## 🟢 A. Predefined Methods

Methods already provided by Java libraries.

```java
System.out.println("Hello");

Integer.parseInt("100");

Math.max(10, 20);

"Java".length();
```

## 🔵 B. User-Defined Methods

Methods created by developers according to application requirements.

```java
static int calculateSquare(int number)
{
    return number * number;
}
```

| Feature | Predefined | User-Defined |
|---|---|---|
| Created by | Library developers | Application developers |
| Purpose | Common functionality | Custom requirements |
| Examples | `parseInt()`, `length()` | `doTransaction()`, `calculateSalary()` |

---

# 🧩 22. Four Possible Method Combinations

💡 **Additional Explanation — Important for upcoming classes.**

| Type | Parameters | Returns Value |
|---|---|---|
| Type 1 | ❌ | ❌ |
| Type 2 | ✅ | ❌ |
| Type 3 | ❌ | ✅ |
| Type 4 | ✅ | ✅ |

## Type 1 — No Parameters, No Return Value

```java
static void greet()
{
    System.out.println("Welcome");
}
```

Calling:

```java
greet();
```

## Type 2 — Parameters, No Return Value

```java
static void greet(String name)
{
    System.out.println("Welcome " + name);
}
```

Calling:

```java
greet("Afnan");
```

## Type 3 — No Parameters, Returns Value

```java
static int getBalance()
{
    return 5000;
}
```

Calling:

```java
int balance = getBalance();
```

## Type 4 — Parameters and Return Value

```java
static int add(int a, int b)
{
    return a + b;
}
```

Calling:

```java
int result = add(10, 20);
```

---

# 🔗 23. One Method Calling Another Method

Towards the end of the lecture, Sir explained how execution can move from one method to another.

### Example

```java
class MethodDemo
{
    static void first()
    {
        System.out.println("First started");

        second();

        System.out.println("First ended");
    }

    static void second()
    {
        System.out.println("Second started");

        System.out.println("Second ended");
    }

    public static void main(String[] args)
    {
        System.out.println("Main started");

        first();

        System.out.println("Main ended");
    }
}
```

### Output

```text
Main started
First started
Second started
Second ended
First ended
Main ended
```

### 🎨 Method Calling Sequence

```mermaid
sequenceDiagram
    participant JVM
    participant M as main()
    participant F as first()
    participant S as second()

    JVM->>M: Start execution
    activate M
    M->>F: Call first()
    activate F
    F->>S: Call second()
    activate S
    S-->>F: Return control
    deactivate S
    F-->>M: Return control
    deactivate F
    M-->>JVM: Complete execution
    deactivate M
```

### 🧠 Stack Execution Order

| Step | Active Method Frames, bottom to top |
|---|---|
| 1 | main |
| 2 | main, first |
| 3 | main, first, second |
| 4 | main, first |
| 5 | main |
| 6 | Execution completed |

---

# ⚠️ 24. Common Mistakes While Writing Methods

## ❌ Mistake 1 — Missing Return Statement

```java
static int add(int a, int b)
{
    int sum = a + b;
}
```

Compilation error:

```text
missing return statement
```

### ✅ Correction

```java
return sum;
```

## ❌ Mistake 2 — Incorrect Return Type

```java
static int getNumber()
{
    return "100";
}
```

A String cannot be returned directly from a method declared to return `int`.

## ❌ Mistake 3 — Incorrect Number of Arguments

```java
add(10);
```

If the method requires two parameters:

```java
static int add(int a, int b)
```

The correct invocation is:

```java
add(10, 20);
```

## ❌ Mistake 4 — Assigning a void Result

```java
static void display()
{
    System.out.println("Hello");
}
```

```java
int result = display();
```

Compilation error because `display()` does not return a value.

---

# 🧑‍🏫 25. Sir's Classroom Discussions and Advice

Sir spent a significant portion of the lecture checking students' programs through screen sharing.

### Things Sir Checked

- Class name.
- Method name.
- Variable names.
- Return type.
- Method parameters.
- Business logic.
- Compilation commands.
- Execution commands.
- Code readability.
- Whether students followed the required approach.

### Important Advice

- Write programs independently.
- Avoid blindly generating solutions using AI.
- Do not hide compilation problems.
- Learn how to open CMD and execute programs.
- Practise **10–20 Java classes every day**.
- Maintain properly organised day-wise folders.
- Develop confidence by explaining your code.

Sir mentioned that he would periodically check students' practice files and their modification times.

He also reminded students that the **class test was scheduled for the following day**.

---

# 🎯 26. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What is a method? | A named block of code that performs a specific task. |
| 2 | Why are methods used? | Reusability, modularity and maintainability. |
| 3 | What is business logic? | Rules and operations implementing business requirements. |
| 4 | What is a parameter? | A variable declared in a method definition. |
| 5 | What is an argument? | An actual value supplied during a method call. |
| 6 | What is a return type? | The type of value returned by a method. |
| 7 | What is `void`? | Shows that a method returns no value. |
| 8 | Can a method call another method? | Yes. |
| 9 | Can a method be called multiple times? | Yes. |
| 10 | Can a static method be called without an object? | Yes. |
| 11 | How do we call a non-static method? | Through an object reference. |
| 12 | Where are method frames created? | JVM stack. |
| 13 | What is the purpose of `return`? | Return control and optionally a value to the caller. |
| 14 | What is a predefined method? | A method provided by an existing library. |
| 15 | What is a user-defined method? | A method written by a developer. |
| 16 | What is SRP? | Single Responsibility Principle. |
| 17 | Can a class have multiple methods under SRP? | Yes, when their responsibilities are cohesive. |
| 18 | What naming convention is used for methods? | camelCase. |
| 19 | Can a void method contain `return;`? | Yes, without a value. |
| 20 | What is a method signature? | Method name and parameter types, including their order, for ordinary non-generic methods. |

---

# 📝 27. Practice Programs for You

Based on Sir's teaching style, complete these independently.

## 🟢 Practice 1 — Addition

```java
static int addNumbers(int a, int b)
```

Accept two numbers using command-line arguments and return their sum.

## 🟢 Practice 2 — Even or Odd

```java
static boolean isEven(int number)
```

Return `true` if the number is even.

## 🟡 Practice 3 — Driving Licence Eligibility

```java
static boolean isEligible(int age)
```

Use the classroom condition of age 18 to 60 inclusive.

## 🟡 Practice 4 — MakeMyTrip Discount

```java
static double getDiscountForTrip(double budget)
```

- Budget above ₹5,000 → 10% discount.
- Otherwise → No discount.

### Expected Result

```text
Budget: 7884
Discount: 788.4
```

## 🟡 Practice 5 — Ticket Booking

```java
static double calculateDiscount(
        int tickets, double totalAmount)
```

| Tickets | Discount |
|---|---:|
| 0–2 | No discount |
| 3–5 | 10% |
| 6 or more | 15% |

Maximum discount allowed is ₹300.

## 🔴 Practice 6 — Banking Application

Create separate methods:

```java
static boolean validateAmount(int amount)

static int debit(int balance, int amount)

static int credit(int balance, int amount)

static void displayBalance(int balance)
```

Call these methods from `main()` and observe the execution order.

---

# ⚡ 28. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| Method | Reusable block of code |
| Business logic | Application rules and calculations |
| Parameter | Expected input |
| Argument | Actual input |
| Return type | Expected output type |
| `return` | Sends result/control to caller |
| `void` | No returned value |
| Static method | Belongs to class |
| Instance method | Belongs to object |
| Method naming | camelCase |
| Method calling | Invocation |
| Calling method | Caller |
| Called method | Callee |
| Method memory | Stack frame |
| Stack operation | LIFO |
| SRP | Single Responsibility Principle |
| Predefined method | Provided by library |
| User-defined method | Created by developer |

---

# 🏆 Entire Day 10 in One Diagram

```mermaid
flowchart TD
    A["📋 Business Requirement"] --> B["Create Meaningful Class"]
    B --> C["Declare Method"]

    C --> D["Parameters"]
    C --> E["Return Type"]
    C --> F["Business Logic"]

    G["🚀 main Method"] --> H["Supply Arguments"]
    H --> I["Invoke Method"]
    I --> J["Create Method Frame"]

    D --> J
    J --> F
    F --> K["Calculate Result"]
    E --> L["Return Value"]
    K --> L
    L --> M["Resume Caller"]
    M --> N["Display or Reuse Result"]

    style A fill:#FFE082,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style G fill:#80CBC4,color:#000
    style J fill:#FFCC80,color:#000
    style L fill:#A5D6A7,color:#000
    style N fill:#69F0AE,color:#000
```

> ⭐ **Most important takeaway from today's class:** Write the business logic once inside a meaningful method and reuse it whenever required. Understand how input travels from the caller to the method and how the result returns to the caller.

**✅ DAY 10 — COMPLETED**

---

[← Previous](08-Operators-Day-09.md) · [Class index](README.md) · [Next →](10-Access-Modifiers-Day-11.md)
