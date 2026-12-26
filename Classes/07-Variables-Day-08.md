<a id="lesson-07"></a>

## 07 - Variables - Day 08

[← Previous](06-Data-Types-Day-07.md) · [Class index](README.md) · [Next →](08-Operators-Day-09.md)

**📖 What is a variable?**

A variable is a named place for a value. Each variable has a type.

A **local variable** belongs to a block or method. Each object has its own **instance fields**. A **static field** belongs to the class.

**💡 Example** — Two students can have different names but share one static institute name.

# ☕ DAY 08 — Java Variables

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java

🎯 **Objective:** Understand local, instance and static variables, variable scope, memory allocation, object creation and method calling.

> 📝 Based on your Day 08 lecture transcript. Programs are reconstructed from Sir's explanations. Additional explanations and technical corrections are marked with 💡.

---

# 📚 1. Revision of Previous Class

Sir started the lecture by revising Java data types.

Java provides two major categories of data types.

### 🟢 Primitive Data Types

| Data Type | Size |
|---|---:|
| byte | 1 byte |
| short | 2 bytes |
| int | 4 bytes |
| long | 8 bytes |
| float | 4 bytes |
| double | 8 bytes |
| char | 2 bytes |
| boolean | JVM-dependent storage |

### 🔵 Non-Primitive Data Types

- String
- Arrays
- Classes
- Interfaces

Sir explained that whenever we create our own class, we are also defining a new reference type.

```java
class Account
{
}
```

```java
Account acc = new Account();
```

Here, `Account` is a non-primitive data type.

---

# 🔥 2. What is a Variable?

### 📖 Interview Definition

A **variable** is a named storage location used to hold a value of a particular data type during program execution.

A variable allows us to store, get and modify information.

### Syntax

```java
dataType variableName = value;
```

### Example

```java
int amount = 100;
```

| Component | Meaning |
|---|---|
| `int` | Data type |
| `amount` | Variable name / Identifier |
| `=` | Assignment operator |
| `100` | Value assigned |
| `;` | Statement terminator |

### 🧠 Memory Representation

```mermaid
flowchart LR
    A["int amount = 100"] --> B["Variable • amount"]
    B --> C["Stored Value • 100"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#A5D6A7,color:#000
```

---

# 🟣 3. Declaration, Initialization and Reassignment

## A. Variable Declaration

Creating a variable by specifying its data type and name.

```java
int amount;
```

## B. Variable Initialization

Assigning the first value to a variable.

```java
amount = 100;
```

## C. Declaration and Initialization Together

```java
int amount = 100;
```

## D. Reassignment

Changing the existing value of a variable.

```java
amount = 200;
```

### 💻 Example

```java
class VariableDemo
{
    public static void main(String[] args)
    {
        int amount = 100;

        System.out.println(amount);

        amount = 200;

        System.out.println(amount);

        amount = 500;

        System.out.println(amount);
    }
}
```

### Output

```text
100
200
500
```

### 🎨 Internal Working

```mermaid
flowchart TD
    A["Declare amount"] --> B["amount = 100"]
    B --> C["Print 100"]
    C --> D["amount = 200"]
    D --> E["Print 200"]
    E --> F["amount = 500"]
    F --> G["Print 500"]

    style B fill:#A5D6A7,color:#000
    style D fill:#FFE082,color:#000
    style F fill:#90CAF9,color:#000
```

The same variable is reused, and its previous value is replaced.

---

# 💳 4. Sir's Real-World Program — Payment Application

Sir explained variables using a payment application.

### 📋 Requirement

- Available balance is ₹200.
- Transaction amount is ₹10.
- Display both values.

### 📄 Payment.java

```java
class Payment
{
    public static void main(String[] args)
    {
        int balance = 200;
        int amountToBeTransferred = 10;

        System.out.println("Balance is " + balance);

        System.out.println("Transaction amount is "
                + amountToBeTransferred);
    }
}
```

### Compilation

```cmd
javac Payment.java
```

### Execution

```cmd
java Payment
```

### 🟢 Output

```text
Balance is 200
Transaction amount is 10
```

### 🔍 Line-by-Line Explanation

| Statement | Explanation |
|---|---|
| `class Payment` | Declares a meaningful class |
| `int balance = 200;` | Stores available balance |
| `int amountToBeTransferred = 10;` | Stores transaction amount |
| `"Balance is "` | Fixed text |
| `+ balance` | Appends the variable value |
| `System.out.println()` | Displays the result |

### 🧪 Dry Run

| Step | Statement | Result |
|---|---|---|
| 1 | Enter main method | Execution starts |
| 2 | `balance = 200` | Balance becomes 200 |
| 3 | `amountToBeTransferred = 10` | Amount becomes 10 |
| 4 | First print statement | Balance is 200 |
| 5 | Second print statement | Transaction amount is 10 |

---

# 🟠 5. Understanding the + Operator

Sir explained the difference between fixed text and changing values.

```java
System.out.println("Balance is " + balance);
```

| Component | Type |
|---|---|
| `"Balance is "` | Fixed String |
| `balance` | Variable value |
| `+` | String concatenation operator here |

```mermaid
flowchart LR
    A["Fixed Text • Balance is"] --> C["String Concatenation"]
    B["Dynamic Value • 200"] --> C
    C --> D["Balance is 200"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#A5D6A7,color:#000
```

💡 **Technical clarification:** Sir described `+` as a separator between fixed and dynamic information. Technically, it performs String concatenation in this example.

### Addition vs Concatenation

```java
System.out.println(10 + 20);

System.out.println("10" + 20);

System.out.println("Balance " + 10 + 20);

System.out.println("Balance " + (10 + 20));
```

### Output

```text
30
1020
Balance 1020
Balance 30
```

---

## 🙋 Student Doubt — Is Space Required After +?

### ❓ Question

Sir, should we always give a space after the `+` operator?

### 🧑‍🏫 Sir's Answer

No. Spaces around operators are usually provided for readability.

Both statements are valid.

```java
System.out.println("Balance is "+balance);
```

```java
System.out.println("Balance is " + balance);
```

The second approach is more readable.

⚠️ Spaces **inside double quotes** affect the output. Spaces outside usually affect code formatting.

---

# 🌳 6. Types of Variables in Java

🔥 **Most important topic of today's lecture.**

Sir explained three commonly used types of variables.

```mermaid
flowchart TD
    A["☕ Java Variables"] --> B["🟢 Local Variable"]
    A --> C["🔵 Instance Variable"]
    A --> D["🟣 Static Variable"]

    B --> E["Inside Method, Block or Constructor"]
    C --> F["Inside Class, Outside Methods"]
    D --> G["Inside Class with static Keyword"]

    E --> H["Specific to Execution Scope"]
    F --> I["Belongs to Object"]
    G --> J["Belongs to Class"]

    style A fill:#FFCC80,color:#000
    style B fill:#A5D6A7,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#CE93D8,color:#000
    style H fill:#C8E6C9,color:#000
    style I fill:#BBDEFB,color:#000
    style J fill:#E1BEE7,color:#000
```

---

# 🟢 7. Local Variables

### 📖 Interview Definition

A **local variable** is a variable declared inside a method, constructor or block. Its scope is limited to the applicable block in which it is declared.

### Characteristics

- Declared inside a method, constructor or block.
- Accessible only within its scope.
- Must be initialized before reading its value.
- Does not receive an automatic default value.
- Commonly used for temporary calculations.
- Declared without the `static` keyword.

### 💻 Example

```java
class Payment
{
    public static void main(String[] args)
    {
        int balance = 200;

        int transactionAmount = 10;

        System.out.println(balance);
        System.out.println(transactionAmount);
    }
}
```

### Output

```text
200
10
```

Here, both `balance` and `transactionAmount` are local variables.

---

# 📍 8. What is Variable Scope?

### 📖 Definition

**Scope** is the region of a program where a declared variable can be accessed using its name.

### 🧑‍🏫 Sir's Real-World Example

Sir explained the meaning of local using a geographical example.

When we say someone is a local person, we usually mean they belong to a particular village, town or city.

Similarly, a local variable belongs to a particular method or block.

### 🎨 Scope Representation

```mermaid
flowchart TD
    subgraph CLASS["Payment Class"]
        subgraph MAIN["main Method"]
            A["int balance = 200"]
            B["Access balance ✅"]
            A --> B
        end

        subgraph METHOD["display Method"]
            C["Access balance ❌"]
        end

        A -.->|Outside Scope| C
    end

    style CLASS fill:#EDE7F6,color:#000
    style MAIN fill:#C8E6C9,color:#000
    style METHOD fill:#FFCDD2,color:#000
    style C fill:#EF9A9A,color:#000
```

---

# 🔴 9. Can We Access a Local Variable from Another Method?

### Sir's Demonstration

```java
class Payment
{
    public static void main(String[] args)
    {
        int amountToBeTransferred = 10;

        System.out.println(amountToBeTransferred);
    }

    public static void display()
    {
        System.out.println(amountToBeTransferred);
    }
}
```

### ❌ Compilation Error

```text
error: cannot find symbol

symbol: variable amountToBeTransferred
location: class Payment
```

### Why?

- `amountToBeTransferred` is declared inside `main()`.
- Its scope is limited to that method's block.
- The `display()` method cannot access it directly.

### 💡 Solution — Pass the Value as an Argument

```java
class Payment
{
    public static void main(String[] args)
    {
        int amount = 10;

        display(amount);
    }

    public static void display(int value)
    {
        System.out.println(value);
    }
}
```

### Output

```text
10
```

---

# 🧠 10. Where Are Local Variables Stored?

Sir introduced the concept of **Stack Memory and Method Call Frames**.

Whenever a method is called, the JVM creates a frame for that method invocation.

### 📖 Stack Frame

A **stack frame** is a runtime structure created for a method call that contains its local variables, operand stack and other execution information.

### Example

```java
public static void main(String[] args)
{
    int balance = 200;
    int amount = 10;
}
```

### Memory Representation

```mermaid
flowchart TD
    subgraph STACK["🔵 JVM Stack"]
        subgraph FRAME["main Method Frame"]
            A["args • Array Reference"]
            B["balance = 200"]
            C["amount = 10"]
        end
    end

    D["main Method Completes"] --> E["Frame Removed"]

    style STACK fill:#BBDEFB,color:#000
    style FRAME fill:#E3F2FD,color:#000
    style B fill:#A5D6A7,color:#000
    style C fill:#FFE082,color:#000
    style E fill:#FFCDD2,color:#000
```

### Execution Flow

1. JVM starts executing `main()`.
2. A method frame is created.
3. Local variables are assigned values.
4. Statements are executed.
5. The method completes.
6. Its frame is removed from the stack.

---

# ⚠️ 11. Why Must Local Variables Be Initialized?

### ❌ Incorrect Program

```java
class Payment
{
    public static void main(String[] args)
    {
        int balance;

        System.out.println(balance);
    }
}
```

### Compilation Error

```text
variable balance might not have been initialized
```

### ✅ Correct Program

```java
class Payment
{
    public static void main(String[] args)
    {
        int balance = 200;

        System.out.println(balance);
    }
}
```

### Output

```text
200
```

### 🙋 Student Doubt

Why does Java provide default values to instance variables but force us to initialize local variables?

### Explanation

Local variables are temporary variables controlled by the code inside the method.

Java needs the compiler to verify that a local variable has definitely been assigned before its value is read.

This prevents accidental use of uninitialized values.

### Important Cases

| Code | Result |
|---|---|
| `int a;` | ✅ Valid declaration |
| `int a; System.out.println(a);` | ❌ Compilation error |
| `int a = 10; System.out.println(a);` | ✅ Successful |
| `int a; a = 20; System.out.println(a);` | ✅ Successful |

---

# 🔵 12. Instance Variables — Non-Static Variables

### 📖 Interview Definition

An **instance variable** is a variable declared inside a class but outside methods, constructors and blocks, without the `static` keyword.

It belongs to an individual object, and every object has its own copy.

### Example

```java
class Account
{
    int balance = 100;
}
```

Here, `balance` is an instance variable.

### Characteristics

- Belongs to an object.
- Each object has its own copy.
- Receives a default value if not explicitly initialized.
- Can be accessed using an object reference.
- Exists as part of the object.
- Usually stored in heap memory as part of the object.

---

## 🏦 13. Sir's Real-World Example — SBI YONO Application

Suppose multiple customers log into the SBI YONO application.

Every customer has a different account balance.

| Customer | Balance |
|---|---:|
| Customer 1 | ₹1,200 |
| Customer 2 | ₹100 |
| Customer 3 | ₹5,000 |

The same class can represent all customers, but their balance values must remain independent.

```mermaid
flowchart TD
    A["🏦 Account Class"] --> B["Customer 1 Object"]
    A --> C["Customer 2 Object"]
    A --> D["Customer 3 Object"]

    B --> E["balance = 1200"]
    C --> F["balance = 100"]
    D --> G["balance = 5000"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#90CAF9,color:#000
    style E fill:#A5D6A7,color:#000
    style F fill:#FFE082,color:#000
    style G fill:#80CBC4,color:#000
```

### 🧑‍🏫 Sir's Explanation

If 10,000 account objects are created, there will be 10,000 separate copies of the instance variable `balance`.

Each customer can maintain a different balance.

---

# 💻 14. Creating an Object and Accessing Instance Variables

Sir introduced basic object creation.

```java
Account acc = new Account();
```

### 🔍 Statement Breakdown

| Component | Meaning |
|---|---|
| `Account` | Reference data type |
| `acc` | Reference variable |
| `=` | Assignment operator |
| `new` | Creates a new object |
| `Account()` | Constructor invocation |

### Example Program

```java
class Account
{
    int balance = 100;

    public static void main(String[] args)
    {
        Account acc = new Account();

        System.out.println(acc.balance);
    }
}
```

### Output

```text
100
```

### 🧠 Memory Representation

```mermaid
flowchart LR
    subgraph STACK["🔵 Stack Memory"]
        A["main Method"]
        B["acc • Reference"]
        A --> B
    end

    subgraph HEAP["🟢 Heap Memory"]
        C["Account Object"]
        D["balance = 100"]
        C --> D
    end

    B -->|References| C

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#C8E6C9,color:#000
    style B fill:#CE93D8,color:#000
    style D fill:#FFE082,color:#000
```

### ⭐ Important Understanding

- `acc` is a reference variable.
- `new Account()` creates an object.
- The object contains the instance variable `balance`.
- `acc.balance` accesses that object's balance.

---

# 🟣 15. Static Variables — Class Variables

### 📖 Interview Definition

A **static variable** is a field declared with `static`. It belongs to the class. All objects of that class share the same field.

### Syntax

```java
class Account
{
    static int interestRate = 5;
}
```

### Characteristics

- Declared using the `static` keyword.
- Belongs to the class.
- Shared among objects of the same loaded class.
- Receives a default value.
- Can be accessed using the class name.
- Does not need object creation for access.

### Access Syntax

```java
ClassName.variableName
```

### Example

```java
Account.interestRate
```

---

# 🏦 16. Sir's Banking Example — Static vs Instance

Suppose a bank offers the same interest rate to all customers in a particular account category.

However, each customer has a different account balance.

| Information | Variable Type | Reason |
|---|---|---|
| Account balance | Instance | Different for each account |
| Customer name | Instance | Different for each customer |
| Account number | Instance | Unique to each account |
| Common interest rate | Static | Shared across these accounts |
| Common transfer limit | Static | Same for all accounts in this example |

### 🎨 Internal Representation

```mermaid
flowchart TD
    A["🏦 Account Class"] --> B["Static interestRate = 5%"]

    A --> C["Account Object 1"]
    A --> D["Account Object 2"]
    A --> E["Account Object 3"]

    C --> F["balance = 1200"]
    D --> G["balance = 100"]
    E --> H["balance = 5000"]

    C -.->|Shared| B
    D -.->|Shared| B
    E -.->|Shared| B

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style F fill:#A5D6A7,color:#000
    style G fill:#FFE082,color:#000
    style H fill:#80CBC4,color:#000
```

### Number of Copies

| Objects Created | Instance Variable Copies | Static Variable Copies |
|---:|---:|---:|
| 1 | 1 | 1 |
| 10 | 10 | 1 |
| 100 | 100 | 1 |
| 1,000 | 1,000 | 1 |
| 10,000 | 10,000 | 1 |

Assuming a single loaded class and one instance field.

---

# 🔥 17. Complete Program — All Three Types of Variables

💡 Combined program based on Sir's banking examples.

```java
class Account
{
    // Instance variable
    int balance;

    // Static variable
    static int interestRate = 5;

    public static void main(String[] args)
    {
        // Local variable
        int transactionAmount = 100;

        Account acc1 = new Account();

        Account acc2 = new Account();

        acc1.balance = 1200;

        acc2.balance = 500;

        System.out.println("Account 1: " + acc1.balance);

        System.out.println("Account 2: " + acc2.balance);

        System.out.println("Interest Rate: "
                + Account.interestRate);

        System.out.println("Transaction Amount: "
                + transactionAmount);
    }
}
```

### 🟢 Expected Output

```text
Account 1: 1200
Account 2: 500
Interest Rate: 5
Transaction Amount: 100
```

## 🧪 Dry Run

| Step | Operation | Result |
|---|---|---|
| 1 | Class initialization | `interestRate = 5` |
| 2 | Main method starts | Method frame created |
| 3 | Local variable initialized | `transactionAmount = 100` |
| 4 | First object created | `acc1.balance = 0` |
| 5 | Second object created | `acc2.balance = 0` |
| 6 | Assign first balance | `acc1.balance = 1200` |
| 7 | Assign second balance | `acc2.balance = 500` |
| 8 | Print values | Output displayed |
| 9 | Main method completes | Main frame removed |

## 🧠 Complete Memory Diagram

```mermaid
flowchart TD
    subgraph STACK["🔵 Stack — main Method"]
        A["transactionAmount = 100"]
        B["acc1 Reference"]
        C["acc2 Reference"]
    end

    subgraph HEAP["🟢 Heap Memory"]
        D["Account Object 1"]
        E["Account Object 2"]
        F["balance = 1200"]
        G["balance = 500"]
        D --> F
        E --> G
    end

    subgraph CLASS["🟣 Shared Class State"]
        H["Account.interestRate = 5"]
    end

    B --> D
    C --> E
    D -.->|Shared| H
    E -.->|Shared| H

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#C8E6C9,color:#000
    style CLASS fill:#E1BEE7,color:#000
    style A fill:#FFE082,color:#000
    style H fill:#CE93D8,color:#000
```

💡 The diagram shows logical ownership. Static fields are associated with the loaded class. In modern HotSpot JVMs, static field values are associated with the class mirror on the heap, while class metadata is stored in Metaspace.

---

# ⚡ 18. What Happens If We Change a Static Variable?

```java
class Account
{
    static int interestRate = 5;

    public static void main(String[] args)
    {
        Account acc1 = new Account();
        Account acc2 = new Account();

        System.out.println(Account.interestRate);

        Account.interestRate = 8;

        System.out.println(Account.interestRate);
    }
}
```

### Output

```text
5
8
```

The shared interest rate changes for the entire class.

| Object | Before Change | After Change |
|---|---:|---:|
| acc1 | 5% | 8% |
| acc2 | 5% | 8% |

This is because a single static field is shared.

---

# 📊 19. Local vs Instance vs Static Variables

🔥 **Very important interview comparison.**

| Feature | 🟢 Local | 🔵 Instance | 🟣 Static |
|---|---|---|---|
| Declared | Inside method/block | Inside class, outside methods | Inside class with static |
| Belongs to | Method execution | Object | Class |
| Default value | ❌ No | ✅ Yes | ✅ Yes |
| Number of copies | Per applicable execution | Per object | Per loaded class |
| Typical memory model | Stack frame | Heap object | Shared class state |
| Object required | No | Yes | No |
| Access | Variable name | Object reference | Class name |
| `static` allowed | ❌ | ❌ | ✅ |
| Access modifiers | ❌ | ✅ | ✅ |
| Lifetime | Applicable execution | Object lifetime | Loaded class lifetime |
| Example | Transaction amount | Account balance | Common interest rate |

### 🧠 Easy Way to Remember

- 🟢 **Local** → Temporary information.
- 🔵 **Instance** → Individual object's information.
- 🟣 **Static** → Common information shared by the class.

---

# 🔴 20. Why Can't We Access Instance Variables Directly from Main?

### ❌ Incorrect Program

```java
class Account
{
    int balance = 100;

    public static void main(String[] args)
    {
        System.out.println(balance);
    }
}
```

### Compilation Error

```text
non-static variable balance cannot be
referenced from a static context
```

### Reason

- `main()` is static.
- `balance` belongs to an object.
- Multiple objects can have different balances.
- Java needs to know which object's balance to access.

### ✅ Correct Program

```java
class Account
{
    int balance = 100;

    public static void main(String[] args)
    {
        Account acc = new Account();

        System.out.println(acc.balance);
    }
}
```

### Output

```text
100
```

---

# 🟡 21. Dot Operator in Java

Sir explained that whenever we want to access a member of an object or class, we commonly use the **dot operator (`.`)**.

### Accessing an Instance Variable

```java
acc.balance
```

### Accessing a Static Variable

```java
Account.interestRate
```

### Calling an Instance Method

```java
acc.doNothing();
```

### Calling a Static Method

```java
Account.doSomething();
```

| Member | Recommended Access |
|---|---|
| Instance variable | `object.variable` |
| Static variable | `ClassName.variable` |
| Instance method | `object.method()` |
| Static method | `ClassName.method()` |

---

# 💻 22. Calling Static and Non-Static Methods

Towards the end of the lecture, Sir started explaining how to move code outside the main method.

He demonstrated two methods:

- `doSomething()` — Static method.
- `doNothing()` — Instance method.

### 📄 Account.java

```java
class Account
{
    public static void doSomething()
    {
        System.out.println("Do Something is called");
    }

    public void doNothing()
    {
        System.out.println("Do Nothing is called");
    }

    public static void main(String[] args)
    {
        Account.doSomething();

        Account acc = new Account();

        acc.doNothing();
    }
}
```

### 🟢 Output

```text
Do Something is called
Do Nothing is called
```

### 🎨 Execution Flow

```mermaid
flowchart TD
    A["🚀 main Method Starts"] --> B["Account.doSomething"]
    B --> C["Static Method Executes"]
    C --> D["Print Do Something"]
    D --> E["Return to main"]
    E --> F["Create Account Object"]
    F --> G["acc.doNothing"]
    G --> H["Instance Method Executes"]
    H --> I["Print Do Nothing"]
    I --> J["Return to main"]
    J --> K["Program Ends"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#CE93D8,color:#000
    style F fill:#FFE082,color:#000
    style G fill:#80CBC4,color:#000
    style H fill:#80CBC4,color:#000
    style K fill:#A5D6A7,color:#000
```

### Static vs Non-Static Methods

| Feature | Static Method | Non-Static Method |
|---|---|---|
| Belongs to | Class | Object |
| Keyword | `static` | No static keyword |
| Object required | ❌ No | ✅ Yes |
| Access | Class name | Object reference |
| Direct instance member access | ❌ | ✅ |
| Direct static member access | ✅ | ✅ |
| Can use `this` | ❌ | ✅ |

---

# 🙋 23. Important Student Doubts

### ❓ Q1. Can a local variable be accessed from another method?

No. Its scope is limited to the applicable block. However, its value can be passed as an argument.

### ❓ Q2. Can we declare a local variable without initializing it?

Yes, but it must be assigned before its value is read.

### ❓ Q3. Where should we declare a balance used by credit and debit methods?

An instance variable is appropriate when the balance belongs to a particular account object.

### ❓ Q4. Why should a common interest rate be static?

Because all applicable accounts share the same rate, so a separate copy for each object is unnecessary.

### ❓ Q5. Can we access static variables using objects?

Yes, Java permits it, but accessing static variables through the class name is recommended.

```java
Account.interestRate;
```

Here, `Account.interestRate` is the access expression and should be used within an assignment, calculation or print statement.

### ❓ Q6. What happens if no objects are created?

- Instance fields have no object-specific copies.
- Static fields can still be accessed through the class.
- Local variables can exist when static methods execute.

---

# 🧑‍🏫 24. Sir's Advice and Classroom Discussions

- Programming logic develops through regular practice.
- Understand why a variable is required before declaring it.
- Practise accessing local variables outside their scope and observe errors.
- Read compiler messages carefully.
- Follow proper naming conventions.
- Use indentation and spacing for readability.
- Continue sharing useful technical learning on LinkedIn.
- Keep your development environment ready during class.

Sir mentioned that the class would gradually move towards using **Eclipse IDE** and writing more methods outside `main()`.

---

# 🎯 25. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What is a variable? | A named storage location that holds a value. |
| 2 | What are the three common variable types? | Local, instance and static. |
| 3 | What is variable scope? | The region where a variable can be accessed by name. |
| 4 | Do local variables get default values? | No. |
| 5 | Where are local variables represented? | In method stack frames in the JVM execution model. |
| 6 | Where are instance variables stored? | As part of objects on the heap. |
| 7 | What is an instance variable? | A variable belonging to an individual object. |
| 8 | What is a static variable? | A variable belonging to the class. |
| 9 | How many static copies exist for 100 objects? | One per loaded class. |
| 10 | How many instance field copies exist for 100 objects? | 100 copies of each instance field. |
| 11 | Can a local variable be static? | No. |
| 12 | Can local variables have access modifiers? | No. |
| 13 | Can a static method access instance variables? | Yes, through an object reference. |
| 14 | What is the dot operator used for? | Accessing members of objects and classes. |
| 15 | What does the new keyword do? | Creates a new object or array. |
| 16 | What is a reference variable? | A variable holding an object reference or null. |
| 17 | Can a static method use `this`? | No. |
| 18 | Can an instance method access static variables? | Yes. |

---

# 📝 26. Practice Programs

## 🟢 Practice 1 — Employee Application

Create an `Employee` class.

| Variable | Type |
|---|---|
| employeeName | Instance |
| employeeId | Instance |
| salary | Instance |
| companyName | Static |
| monthlyBonus | Local |

Create three employee objects and display their information.

---

## 🟢 Practice 2 — Student Application

Create a `Student` class containing:

- Student name — Instance variable.
- Roll number — Instance variable.
- College name — Static variable.
- Exam marks — Local variable.

Create two objects and print their details.

---

## 🟡 Practice 3 — Predict the Output

```java
class Test
{
    int x = 10;

    static int y = 20;

    public static void main(String[] args)
    {
        Test t1 = new Test();
        Test t2 = new Test();

        t1.x = 100;
        t2.x = 200;

        Test.y = 500;

        System.out.println(t1.x);
        System.out.println(t2.x);
        System.out.println(Test.y);
    }
}
```

---

## 🟠 Practice 4 — Find the Errors

```java
class Demo
{
    int balance = 500;

    public static void main(String[] args)
    {
        int amount;

        System.out.println(amount);

        System.out.println(balance);
    }
}
```

Identify both compilation errors and correct them.

---

## 🔴 Practice 5 — Banking Application

Create a class named `BankAccount`.

### Variables

- Account holder name — Instance.
- Balance — Instance.
- Bank name — Static.
- Interest rate — Static.
- Transaction amount — Local.

### Methods

```java
credit()

debit()

displayBalance()
```

Create two account objects and perform different transactions on each.

---

# ⚡ 27. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| 🟢 Local variable | Belongs to method/block scope |
| 🔵 Instance variable | Belongs to object |
| 🟣 Static variable | Belongs to class |
| Local default value | Not provided |
| Instance default value | Provided |
| Static default value | Provided |
| Local variable storage | Method frame |
| Instance field storage | Heap object |
| Static variable copies | One per loaded class |
| Instance variable copies | One per object |
| Object creation | `new Account()` |
| Reference variable | `Account acc` |
| Instance member access | `acc.balance` |
| Static member access | `Account.interestRate` |
| Static method call | `Account.doSomething()` |
| Instance method call | `acc.doNothing()` |
| Assignment | `=` |
| String concatenation | `+` |
| Member access | `.` |

---

# 🏆 Entire Day 08 in One Diagram

```mermaid
flowchart TD
    A["☕ Java Variables"] --> B["🟢 Local"]
    A --> C["🔵 Instance"]
    A --> D["🟣 Static"]

    B --> E["Inside Method"]
    E --> F["transactionAmount = 100"]
    F --> G["Temporary Value"]

    C --> H["Account Objects"]
    H --> I["Account 1 • Balance 1200"]
    H --> J["Account 2 • Balance 500"]

    D --> K["Account Class"]
    K --> L["interestRate = 5%"]

    I -.->|Shares| L
    J -.->|Shares| L

    style A fill:#FFCC80,color:#000
    style B fill:#A5D6A7,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#CE93D8,color:#000
    style G fill:#C8E6C9,color:#000
    style I fill:#BBDEFB,color:#000
    style J fill:#BBDEFB,color:#000
    style L fill:#E1BEE7,color:#000
```

### ⭐ Three Questions to Ask Before Declaring Any Variable

| Question | Choose |
|---|---|
| Do I need this value temporarily inside a method? | 🟢 Local variable |
| Should every object have its own value? | 🔵 Instance variable |
| Should all objects share the same value? | 🟣 Static variable |

**✅ DAY 08 — COMPLETED**

---

[← Previous](06-Data-Types-Day-07.md) · [Class index](README.md) · [Next →](08-Operators-Day-09.md)
