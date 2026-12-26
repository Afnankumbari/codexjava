<a id="lesson-12"></a>

## 12 - Constructor Basics - Day 13

[← Previous](11-Eclipse-IDE-Demo-Day-12.md) · [Class index](README.md) · [Next →](13-Default-and-Parameterized-Constructors-Day-14.md)

**📖 What is a constructor?**

A constructor sets up a new object. It has the same name as the class and has no return type.

Java selects a constructor by matching the arguments you pass.

**💡 Example** — In `new User("Afnan")`, Java calls a matching constructor, such as `User(String name)`.

# ☕ DAY 13 — Java Constructor Basics

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java — Object-Oriented Programming

🎯 **Objective:** Understand constructors, object creation, object initialization, the `this` keyword, instance variables, heap memory and constructor execution through debugging.

> 📝 Based on your Day 13 lecture transcript. Programs are reconstructed from Sir's explanations. Exact video frames were unavailable for verification. Additional explanations and technical corrections are marked with 💡.

---

# 📚 1. Revision of Eclipse IDE

Sir started the session by revising the previous day's Eclipse demonstration.

- Creating a workspace.
- Creating a Java project.
- Creating packages and classes.
- Running Java applications.
- Applying breakpoints.
- Debugging using F6.
- Inspecting variable values.
- Passing command-line arguments.

### 🧑‍🏫 Announcement Regarding GitHub

Sir mentioned that from this session onwards, he would start uploading classroom programs to a central GitHub repository.

Students would be able to:

- Clone the repository.
- Pull updated programs.
- Refer to classroom source code.
- Learn basic Git and GitHub operations.

---

# ⚙️ 2. Program Arguments vs VM Arguments

Sir revisited Eclipse Run Configurations.

There are two important input sections:

- **Program Arguments**
- **VM Arguments**

## 🟢 A. Program Arguments

These are inputs supplied to the Java application.

```java
public static void main(String[] args)
{
    System.out.println(args[0]);
}
```

### Program Arguments

```text
Afnan
```

### Output

```text
Afnan
```

---

## 🔵 B. VM Arguments

VM arguments are configuration options supplied to the JVM to control its runtime behaviour.

They can configure:

- Heap memory.
- Stack memory.
- Metaspace.
- Garbage collection.
- Runtime system properties.

### 💡 Examples

| VM Argument | Purpose |
|---|---|
| `-Xms256m` | Initial heap size |
| `-Xmx1024m` | Maximum heap size |
| `-Xss1m` | Thread stack size |
| `-XX:MaxMetaspaceSize=256m` | Maximum Metaspace size |
| `-XX:+UseG1GC` | Select G1 garbage collector |

### 🎨 Internal Representation

```mermaid
flowchart TD
    A["Eclipse Run Configuration"] --> B["Program Arguments"]
    A --> C["VM Arguments"]

    B --> D["String Array args"]
    D --> E["Java Application"]

    C --> F["JVM Configuration"]
    F --> G["Heap Size"]
    F --> H["Stack Size"]
    F --> I["Garbage Collector"]
    F --> J["Metaspace"]

    style A fill:#CE93D8,color:#000
    style B fill:#A5D6A7,color:#000
    style C fill:#90CAF9,color:#000
    style E fill:#FFE082,color:#000
    style F fill:#FFCC80,color:#000
```

### Difference

| Feature | Program Arguments | VM Arguments |
|---|---|---|
| Input supplied to | Java application | JVM |
| Purpose | Business input | Runtime configuration |
| Received through `args` | ✅ Yes | ❌ No |
| Example | `Afnan 2000` | `-Xmx1024m` |

### 🧑‍🏫 Industry Explanation

When you join a company, you may receive an application setup document containing JVM configuration instructions required to run the project locally.

Sir asked students to explore the following terms:

- JVM Options
- `JAVA_OPTS`
- Heap Dump

💡 `JAVA_OPTS` is a commonly used environment variable convention in application startup scripts. Its effect depends on the script or tool using it.

---

# 🩻 3. What is a Heap Dump?

Sir briefly introduced this topic for students interested in exploring advanced Java concepts.

### 📖 Definition

A **Heap Dump** is a snapshot of objects present in JVM heap memory at a specific point in time.

### 🧑‍🏫 Sir's Real-World Analogy

When a doctor wants to understand what is happening inside the human body, they may use:

- X-ray
- MRI
- CT scan

Similarly, developers can examine JVM diagnostic information to understand what is happening inside an application.

### 💡 Heap Dump vs Thread Dump

| Heap Dump | Thread Dump |
|---|---|
| Snapshot of heap objects | Snapshot of application threads |
| Investigates memory consumption | Investigates thread execution |
| Helps identify memory leaks | Helps identify deadlocks |
| Examines objects and references | Examines thread states and stack traces |

Sir mentioned that these topics would be explained in detail at an advanced stage.

---

# 🏦 4. Introduction to Objects Using Banking Application

Sir explained why we need objects using a real-world banking application.

Consider a bank with **1 lakh account holders**.

Every account holder has different information.

| Information | Customer 1 | Customer 2 |
|---|---|---|
| Name | Shubham | Afnan |
| Account number | 1001 | 1002 |
| Balance | ₹2,000 | ₹654 |
| Phone number | 98XXXXXX01 | 98XXXXXX02 |

To represent these customers in Java, we create a common class.

```java
class AccountHolder
{
    int amount;
    String accountNumber;
    String name;
    String phoneNumber;
}
```

Now we can create multiple objects using the same class.

### 🎨 Class and Object Relationship

```mermaid
flowchart TD
    A["🏦 AccountHolder Class"] --> B["👤 Object 1"]
    A --> C["👤 Object 2"]
    A --> D["👤 Object 3"]

    B --> E["Shubham • ₹2000"]
    C --> F["Afnan • ₹654"]
    D --> G["Rahul • ₹5000"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#90CAF9,color:#000
    style E fill:#A5D6A7,color:#000
    style F fill:#FFE082,color:#000
    style G fill:#80CBC4,color:#000
```

### 📖 Class

A class is a blueprint that defines the properties and behaviour of objects.

### 📖 Object

An object is an instance of a class that has its own identity, state and behaviour.

---

# 🧩 5. What Does a Class Contain?

Sir explained that an application mainly deals with two things.

- **Data**
- **Business logic**

Java classes can represent both.

```mermaid
flowchart TD
    A["AccountHolder Class"] --> B["📦 Data"]
    A --> C["⚙️ Business Logic"]

    B --> D["Instance Variables"]
    C --> E["Methods"]

    D --> F["name"]
    D --> G["amount"]
    D --> H["accountNumber"]

    E --> I["deposit"]
    E --> J["withdraw"]
    E --> K["checkBalance"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#80CBC4,color:#000
```

| Component | Responsibility |
|---|---|
| Variables | Hold data |
| Methods | Perform operations |
| Constructor | Initialize an object |
| Object | Represents an individual entity |
| Class | Defines the structure and behaviour |

---

# 🔥 6. Why Do We Need Constructors?

Suppose we create a class with hardcoded instance variable values.

```java
class AccountHolder
{
    int amount = 2000;

    String name = "Shubham";

    String accountNumber = "1001";
}
```

Now we create three objects.

```java
AccountHolder user1 = new AccountHolder();

AccountHolder user2 = new AccountHolder();

AccountHolder user3 = new AccountHolder();
```

### Initial Values

| Object | Name | Balance | Account Number |
|---|---|---:|---|
| user1 | Shubham | 2000 | 1001 |
| user2 | Shubham | 2000 | 1001 |
| user3 | Shubham | 2000 | 1001 |

### ❌ Problem

Every object initially receives the same hardcoded values.

But in real-world applications, customers have different information.

We need a mechanism to initialize each object using different values during object creation.

### ✅ Solution — Constructor

```java
AccountHolder user1 =
        new AccountHolder(2000, "1001", "Shubham");

AccountHolder user2 =
        new AccountHolder(654, "1002", "Afnan");
```

Each object can now receive different initial data.

---

# ⭐ 7. What is a Constructor in Java?

### 📖 Professional Interview Definition

A **constructor** sets the initial values of a new object. Java calls it when you create the object.

It has the same name as the class and does not declare a return type.

### 🧑‍🏫 Sir's Explanation

The word constructor comes from the idea of constructing or preparing something.

A constructor helps initialize the data associated with an object.

### Example

```java
class Student
{
    String name;

    Student(String studentName)
    {
        name = studentName;
    }
}
```

### Object Creation

```java
Student s1 = new Student("Afnan");
```

The constructor initializes the `name` variable with `"Afnan"`.

---

# 📋 8. Rules of Constructors

| Rule | Explanation |
|---|---|
| Same name as class | Constructor name must match the class name |
| No return type | Even `void` is not specified |
| Invoked during object creation | Commonly through a `new` expression |
| Can accept parameters | Allows different initialization values |
| Can be overloaded | Multiple constructors with different parameter lists |
| Can have access modifiers | public, private, protected or package-private |
| Cannot be static | Initializes an object |
| Cannot be inherited | Constructors belong to their declaring class |

### ✅ Valid Constructor

```java
class Account
{
    Account()
    {
        System.out.println("Object initialized");
    }
}
```

### ⚠️ This is a Method

```java
class Account
{
    void Account()
    {
        System.out.println("Hello");
    }
}
```

Because `void` is specified, Java treats `Account()` as an ordinary method.

This is a frequently asked interview question.

---

# 🧠 9. What is the State of an Object?

Sir repeatedly used the term **state of an object**.

### 📖 Definition

The state of an object is represented by the current values of its instance variables.

### Example

```java
class AccountHolder
{
    int amount;
    String name;
    String accountNumber;
}
```

Suppose an object contains:

| Instance Variable | Value |
|---|---|
| amount | 2000 |
| name | Shubham |
| accountNumber | 1001 |

Together, these values represent the object's current state.

### Three Characteristics of an Object

| Characteristic | Meaning | Example |
|---|---|---|
| Identity | Distinguishes one object from another | Individual account object |
| State | Current data | Balance of ₹2,000 |
| Behaviour | Operations the object can perform | Deposit, withdraw |

---

# 💻 10. Sir's Main Program — AccountHolder Constructor

Sir created an `AccountHolder` class containing four instance variables.

- Amount
- Account number
- Name
- Phone number

He then created a constructor to initialize them.

## 📄 File 1 — AccountHolder.java

```java
package com.kodewala.constructor;

public class AccountHolder
{
    int amount;

    String accountNumber;

    String name;

    String phoneNumber;

    public AccountHolder(
            int _amount,
            String _accountNumber,
            String _name,
            String _phoneNumber)
    {
        this.amount = _amount;

        this.accountNumber = _accountNumber;

        this.name = _name;

        this.phoneNumber = _phoneNumber;
    }
}
```

## 📄 File 2 — Driver.java

```java
package com.kodewala.constructor;

public class Driver
{
    public static void main(String[] args)
    {
        AccountHolder user1 = new AccountHolder(
                2000,
                "1001",
                "Shubham",
                "9800000001");

        AccountHolder user2 = new AccountHolder(
                654,
                "1002",
                "Afnan",
                "9800000002");
    }
}
```

The account numbers, phone numbers and second customer's name are illustrative values. The balances ₹2,000 and ₹654 follow the lecture demonstration.

### ❓ What Will Be the Output?

```text
No console output
```

### Why?

- Two objects are created.
- Their constructors execute.
- Instance variables are initialized.
- No `System.out.println()` statement is present.

Sir used the Eclipse debugger to observe the internal values.

---

# 🔍 11. Complete Line-by-Line Explanation

## Step 1 — Declare Instance Variables

```java
int amount;

String accountNumber;

String name;

String phoneNumber;
```

These variables belong to individual objects.

Every object receives its own set of instance fields.

## Step 2 — Declare Constructor

```java
public AccountHolder(
        int _amount,
        String _accountNumber,
        String _name,
        String _phoneNumber)
```

| Component | Meaning |
|---|---|
| `public` | Access modifier |
| `AccountHolder` | Constructor name |
| `_amount` | Amount received as input |
| `_accountNumber` | Account number received as input |
| `_name` | Customer name received as input |
| `_phoneNumber` | Phone number received as input |

Sir used an underscore before parameter names to avoid naming confusion.

## Step 3 — Initialize Instance Variables

```java
this.amount = _amount;
```

The value received through `_amount` is assigned to the current object's `amount` field.

Similarly:

```java
this.accountNumber = _accountNumber;

this.name = _name;

this.phoneNumber = _phoneNumber;
```

## Step 4 — Create First Object

```java
AccountHolder user1 = new AccountHolder(
        2000, "1001", "Shubham", "9800000001");
```

Java creates an object and calls the matching constructor with four arguments.

## Step 5 — Create Second Object

```java
AccountHolder user2 = new AccountHolder(
        654, "1002", "Afnan", "9800000002");
```

Another independent object is created using the same constructor.

---

# 🔥 12. Understanding Object Creation Statement

Consider:

```java
AccountHolder user1 = new AccountHolder(
        2000, "1001", "Shubham", "9800000001");
```

### Complete Breakdown

| Component | Purpose |
|---|---|
| `AccountHolder` | Reference data type |
| `user1` | Reference variable |
| `=` | Assignment operator |
| `new` | Initiates object creation |
| `AccountHolder(...)` | Constructor call |
| `2000` | First argument |
| `"1001"` | Second argument |
| `"Shubham"` | Third argument |
| `"9800000001"` | Fourth argument |

### Sir's Comparison with Primitive Variables

```java
int amount = 200;
```

```java
AccountHolder user1 = new AccountHolder(
        2000, "1001", "Shubham", "9800000001");
```

| Primitive Variable | Reference Variable |
|---|---|
| `int` | `AccountHolder` |
| `amount` | `user1` |
| Stores 200 | Stores an object reference |
| Primitive type | Non-primitive type |

### ⭐ Important Interview Point

The `new` expression creates the object and produces its reference.

The constructor initializes the object.

---

# 🟣 13. What is the `this` Keyword?

### 📖 Interview Definition

`this` is a reference to the current object whose constructor or instance method is executing.

### Sir's Approach

```java
class AccountHolder
{
    int amount;

    AccountHolder(int _amount)
    {
        this.amount = _amount;
    }
}
```

| Expression | Meaning |
|---|---|
| `this` | Current object |
| `this.amount` | Current object's instance variable |
| `_amount` | Constructor parameter |
| `=` | Assignment operator |

### 🎨 Internal Mapping

```mermaid
flowchart LR
    A["Argument 2000"] --> B["Parameter _amount = 2000"]
    B --> C["this.amount = _amount"]
    C --> D["Object amount = 2000"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#A5D6A7,color:#000
```

---

## 💡 Why Do We Write `this.name = name`?

This is an important concept for your constructor practice.

```java
class User
{
    String name;

    User(String name)
    {
        this.name = name;
    }
}
```

Here, both the instance variable and constructor parameter have the same name.

```java
this.name = name;
```

| Left Side | Right Side |
|---|---|
| `this.name` | `name` |
| Instance variable | Constructor parameter |
| Belongs to object | Belongs to constructor call |
| Receives value | Supplies value |

### ❌ Without this

```java
class User
{
    String name;

    User(String name)
    {
        name = name;
    }
}
```

The parameter is assigned to itself.

The instance variable remains `null`.

### ✅ With this

```java
class User
{
    String name;

    User(String name)
    {
        this.name = name;
    }
}
```

Now the object's instance variable receives the supplied value.

### Comparison

| Statement | Instance Variable Result |
|---|---|
| `name = name;` | `null` in this example |
| `this.name = name;` | `"Afnan"` |
| `name = _name;` | `"Afnan"` when `_name` is the parameter |
| `this.name = _name;` | `"Afnan"` |

---

# 🧠 14. What Happens Internally When an Object is Created?

🔥 **Most important concept of today's lecture.**

Consider:

```java
AccountHolder user1 = new AccountHolder(
        2000, "1001", "Shubham", "9800000001");
```

## Step 1 — Object Memory is Allocated

An object is created in the JVM's logical heap memory.

## Step 2 — Default Values Are Assigned

Before the constructor body assigns the supplied values, the instance variables receive their default values.

| Instance Variable | Default Value |
|---|---|
| amount | `0` |
| accountNumber | `null` |
| name | `null` |
| phoneNumber | `null` |

## Step 3 — Constructor Receives Arguments

| Parameter | Received Value |
|---|---|
| `_amount` | 2000 |
| `_accountNumber` | "1001" |
| `_name` | "Shubham" |
| `_phoneNumber` | "9800000001" |

## Step 4 — Constructor Initializes Fields

```java
this.amount = _amount;
```

```java
this.accountNumber = _accountNumber;
```

```java
this.name = _name;
```

```java
this.phoneNumber = _phoneNumber;
```

## Step 5 — Constructor Completes

Once initialization completes successfully, the `new` expression produces the reference that is assigned to `user1`.

---

## 🎨 Complete Object Creation Flow

```mermaid
flowchart TD
    A["Driver.main Starts"] --> B["new AccountHolder"]
    B --> C["Allocate Object Memory"]
    C --> D["Assign Default Field Values"]

    D --> E["Invoke Matching Constructor"]
    E --> F["Superclass Initialization"]
    F --> G["Execute Constructor Body"]

    G --> H["this.amount = 2000"]
    H --> I["this.accountNumber = 1001"]
    I --> J["this.name = Shubham"]
    J --> K["this.phoneNumber initialized"]

    K --> L["Constructor Completes"]
    L --> M["Assign Reference to user1"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFCC80,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#EF9A9A,color:#000
    style E fill:#CE93D8,color:#000
    style G fill:#80CBC4,color:#000
    style M fill:#A5D6A7,color:#000
```

💡 Superclass initialization is included for technical completeness. Constructor chaining and `super()` will make this clearer in upcoming lectures.

---

# 🧪 15. Constructor Dry Run — First Object

```java
AccountHolder user1 = new AccountHolder(
        2000, "1001", "Shubham", "9800000001");
```

### Step-by-Step Changes in Object State

| Execution Step | amount | accountNumber | name | phoneNumber |
|---|---:|---|---|---|
| Default initialization | 0 | null | null | null |
| `this.amount = _amount` | 2000 | null | null | null |
| `this.accountNumber = _accountNumber` | 2000 | 1001 | null | null |
| `this.name = _name` | 2000 | 1001 | Shubham | null |
| `this.phoneNumber = _phoneNumber` | 2000 | 1001 | Shubham | 9800000001 |

This is the behaviour Sir demonstrated using Eclipse debugging.

---

# 🧪 16. Constructor Dry Run — Second Object

```java
AccountHolder user2 = new AccountHolder(
        654, "1002", "Afnan", "9800000002");
```

### Step-by-Step Changes

| Execution Step | amount | accountNumber | name | phoneNumber |
|---|---:|---|---|---|
| Default initialization | 0 | null | null | null |
| Assign amount | 654 | null | null | null |
| Assign account number | 654 | 1002 | null | null |
| Assign name | 654 | 1002 | Afnan | null |
| Assign phone number | 654 | 1002 | Afnan | 9800000002 |

### ❓ Why Did amount Become 0 Again?

Because we created a **new object**.

Java provides a separate set of instance variables for the second object.

The first object's values remain unchanged.

| Object | Amount | Name |
|---|---:|---|
| user1 | 2000 | Shubham |
| user2 | 654 | Afnan |

---

# 🎨 17. Complete Stack and Heap Memory Diagram

Consider both object creation statements.

```java
AccountHolder user1 = new AccountHolder(
        2000, "1001", "Shubham", "9800000001");

AccountHolder user2 = new AccountHolder(
        654, "1002", "Afnan", "9800000002");
```

```mermaid
flowchart LR
    subgraph STACK["🔵 Stack Memory"]
        subgraph MAIN["Driver.main Frame"]
            A["user1 Reference"]
            B["user2 Reference"]
        end
    end

    subgraph HEAP["🟢 Heap Memory"]
        subgraph OBJ1["AccountHolder Object 1"]
            C["amount = 2000"]
            D["accountNumber = 1001"]
            E["name = Shubham"]
            F["phoneNumber = 9800000001"]
        end

        subgraph OBJ2["AccountHolder Object 2"]
            G["amount = 654"]
            H["accountNumber = 1002"]
            I["name = Afnan"]
            J["phoneNumber = 9800000002"]
        end
    end

    A --> OBJ1
    B --> OBJ2

    style STACK fill:#BBDEFB,color:#000
    style MAIN fill:#E3F2FD,color:#000
    style HEAP fill:#E8F5E9,color:#000
    style OBJ1 fill:#C8E6C9,color:#000
    style OBJ2 fill:#FFE082,color:#000
```

### Important Observations

- One class declaration.
- Two objects.
- Two reference variables.
- Two constructor executions.
- Two independent sets of instance variables.
- Each object contains four instance fields.

💡 String field values are displayed directly for simplicity. Internally, those fields contain references to String objects.

---

# 🔥 18. How Does `this` Know Which Object to Initialize?

When the first object is being initialized:

```java
AccountHolder user1 = new AccountHolder(
        2000, "1001", "Shubham", "9800000001");
```

`this` refers to the newly created first object.

When the second object is being initialized:

```java
AccountHolder user2 = new AccountHolder(
        654, "1002", "Afnan", "9800000002");
```

`this` refers to the newly created second object.

```mermaid
flowchart TD
    A["Same Constructor Definition"] --> B["First Constructor Invocation"]
    A --> C["Second Constructor Invocation"]

    B --> D["this refers to Object 1"]
    C --> E["this refers to Object 2"]

    D --> F["amount = 2000"]
    E --> G["amount = 654"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#A5D6A7,color:#000
    style E fill:#FFE082,color:#000
    style F fill:#A5D6A7,color:#000
    style G fill:#FFE082,color:#000
```

> ⭐ The constructor code is written once, but it executes separately for each object creation.

---

# 🙋 19. Student Doubt — Will Both Objects Have the Same Address?

### ❓ Student Question

Sir, will the two objects have the same memory address or different addresses?

### 🧑‍🏫 Sir's Explanation

Sir compared objects with two different people living at different addresses.

Two separately created objects have different identities.

### 💡 Technical Demonstration

```java
class Account
{
    public static void main(String[] args)
    {
        Account a1 = new Account();

        Account a2 = new Account();

        System.out.println(a1 == a2);
    }
}
```

### Output

```text
false
```

Because `a1` and `a2` refer to different objects.

### What If We Copy the Reference?

```java
Account a1 = new Account();

Account a2 = a1;

System.out.println(a1 == a2);
```

### Output

```text
true
```

```mermaid
flowchart LR
    A["a1 Reference"] --> C["Account Object"]
    B["a2 Reference"] --> C

    style A fill:#90CAF9,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
```

### Difference

| Statement | New Object Created? |
|---|---|
| `Account a1 = new Account();` | ✅ Yes |
| `Account a2 = new Account();` | ✅ Yes |
| `Account a3 = a1;` | ❌ No |

💡 Java does not normally expose raw object memory addresses. The object IDs displayed by Eclipse are debugger identifiers, and the garbage collector may relocate objects internally.

---

# 🐞 20. Debugging Constructors in Eclipse

Sir strongly recommended using the debugger to understand object creation.

### 🧑‍🏫 Sir's Advice

> Consider the debugger your best friend. Understand the execution process instead of memorising everything.

## Step 1 — Apply Breakpoints

Inside `Driver.java`, place a breakpoint on:

```java
AccountHolder user1 = new AccountHolder(
        2000, "1001", "Shubham", "9800000001");
```

Inside `AccountHolder.java`, place another breakpoint on:

```java
this.amount = _amount;
```

## Step 2 — Start Debugging

Right-click `Driver.java`.

**Debug As → Java Application**

## Step 3 — Enter the Constructor

Press **F5 — Step Into**.

Alternatively, use F6 with an active breakpoint inside the constructor, as demonstrated in class.

## Step 4 — Inspect Variables

The Variables view will show information similar to:

| Variable | Value |
|---|---|
| `this` | Current AccountHolder object |
| `_amount` | 2000 |
| `_accountNumber` | "1001" |
| `_name` | "Shubham" |
| `_phoneNumber` | "9800000001" |

Expand `this` before running the first assignment.

| Instance Variable | Value |
|---|---|
| amount | 0 |
| accountNumber | null |
| name | null |
| phoneNumber | null |

## Step 5 — Press F6 Repeatedly

Observe each field changing from its default value to its assigned value.

```mermaid
flowchart TD
    A["🔵 Breakpoint in Driver"] --> B["Enter Constructor"]
    B --> C["Inspect this"]
    C --> D["Default Values Visible"]
    D --> E["Press F6"]
    E --> F["amount becomes 2000"]
    F --> G["Press F6"]
    G --> H["Account Number Initialized"]
    H --> I["Initialize Remaining Fields"]
    I --> J["Return to Driver"]
    J --> K["Create Second Object"]

    style A fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#EF9A9A,color:#000
    style F fill:#A5D6A7,color:#000
    style I fill:#80CBC4,color:#000
    style K fill:#FFE082,color:#000
```

### Debugging Shortcuts

| Shortcut | Purpose |
|---|---|
| `F5` | Step Into |
| `F6` | Step Over |
| `F7` | Step Return |
| `F8` | Resume |
| `F11` | Start debugging |
| `Ctrl + Shift + B` | Toggle breakpoint |
| `Ctrl + F2` | Terminate execution |

---

# ⚠️ 21. Multiple JVM Processes During Debugging

Sir explained an important practical problem students were experiencing.

Whenever you launch a Java application, Eclipse can start a new JVM process.

If you repeatedly start debugging without terminating previous suspended sessions, multiple JVM processes can remain active.

```mermaid
flowchart TD
    A["💻 Your Computer"] --> B["Eclipse IDE"]
    B --> C["Debug Session 1"]
    B --> D["Debug Session 2"]
    B --> E["Debug Session 3"]

    C --> F["JVM Process 1"]
    D --> G["JVM Process 2"]
    E --> H["JVM Process 3"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style F fill:#FFCC80,color:#000
    style G fill:#FFCC80,color:#000
    style H fill:#FFCC80,color:#000
```

### Problems

- Additional RAM consumption.
- Confusion between debugging sessions.
- Difficulties identifying the active execution.
- Slower system performance.

### Recommended Solution

- Terminate unnecessary debugging sessions.
- Select the correct active thread.
- Remove terminated launches from the Debug view.
- Start a fresh debugging session.
- Use a readable editor theme.

This is especially useful for your **8 GB RAM laptop**.

---

# 📊 22. Constructor vs Method

💡 **Important Interview Comparison**

| Feature | Constructor | Method |
|---|---|---|
| Main purpose | Initialize objects | Perform operations |
| Name | Same as class | Any valid method name |
| Return type | No declared return type | Required, including void |
| Invocation | During object creation or constructor chaining | Through method call |
| Static allowed | ❌ No | ✅ Yes |
| Inheritance | ❌ No | ✅ Subject to Java rules |
| Overloading | ✅ Yes | ✅ Yes |
| Overriding | ❌ No | ✅ For eligible instance methods |
| Compiler-generated default | Possible | No ordinary default business method |
| Access modifiers | Supported | Supported |

### Constructor Example

```java
class Account
{
    Account()
    {
        System.out.println("Constructor called");
    }
}
```

### Method Example

```java
class Account
{
    void display()
    {
        System.out.println("Method called");
    }
}
```

---

# 🧩 23. Types of Constructors — Introduction

💡 These concepts will be explored further in upcoming constructor lectures.

```mermaid
flowchart TD
    A["Java Constructors"] --> B["Compiler-Provided"]
    A --> C["Programmer-Defined"]

    B --> D["Default Constructor"]
    C --> E["No-Argument Constructor"]
    C --> F["Parameterized Constructor"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#80CBC4,color:#000
    style F fill:#FFCC80,color:#000
```

## 🟢 A. Default Constructor

If no constructor is explicitly declared in a class, Java provides a default constructor for an ordinary class.

```java
class Student
{
    int age;
}
```

Object creation:

```java
Student s1 = new Student();
```

## 🔵 B. No-Argument Constructor

A programmer explicitly declares a constructor without parameters.

```java
class Student
{
    Student()
    {
        System.out.println("Student created");
    }
}
```

## 🟣 C. Parameterized Constructor

A constructor that accepts parameters.

```java
class Student
{
    String name;

    Student(String name)
    {
        this.name = name;
    }
}
```

Object creation:

```java
Student s1 = new Student("Afnan");
```

### ⭐ Important Interview Point

Every compiler-provided default constructor is a no-argument constructor, but every no-argument constructor is not compiler-provided.

---

# 🚨 24. Common Constructor Mistakes

## ❌ Mistake 1 — Adding a Return Type

```java
class Student
{
    void Student()
    {
        System.out.println("Hello");
    }
}
```

This becomes a method.

## ❌ Mistake 2 — Incorrect Constructor Name

```java
class Student
{
    Students()
    {
    }
}
```

Compilation error because the constructor name does not match the class name.

## ❌ Mistake 3 — Incorrect Number of Arguments

```java
class Student
{
    Student(String name)
    {
    }
}
```

```java
Student s1 = new Student();
```

Compilation error because no matching zero-argument constructor exists.

### ✅ Correct

```java
Student s1 = new Student("Afnan");
```

## ❌ Mistake 4 — Incorrect Assignment

```java
Student(String name)
{
    name = name;
}
```

### ✅ Correct

```java
Student(String name)
{
    this.name = name;
}
```

---

# 🎯 25. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What is a constructor? | A special declaration used to initialize an object. |
| 2 | Why do we need constructors? | To establish an object's initial state. |
| 3 | What is object state? | Current values of instance variables. |
| 4 | Can a constructor have a return type? | No. |
| 5 | Can a constructor be static? | No. |
| 6 | Can constructors be overloaded? | Yes. |
| 7 | Can constructors be inherited? | No. |
| 8 | Can constructors be overridden? | No. |
| 9 | Can a constructor be private? | Yes. |
| 10 | When is a constructor invoked? | During object initialization, including constructor chaining. |
| 11 | What is `this`? | Reference to the current object. |
| 12 | What does `new` do? | Initiates object creation and initialization. |
| 13 | Where are objects stored? | Logically in heap memory. |
| 14 | Where are local reference variables represented? | In method stack frames. |
| 15 | What happens before field assignments in a constructor? | Fields initially receive their default values. |
| 16 | Can multiple objects have different values? | Yes, through independent instance fields. |
| 17 | Does assigning one reference to another create an object? | No. |
| 18 | What happens in `name = name` with a same-named parameter? | The parameter is assigned to itself. |
| 19 | Does a constructor return an object reference? | No. The object creation expression produces the reference. |
| 20 | Can we use `this` inside a static method? | No. |

---

# 📝 26. Practice Programs

## 🟢 Practice 1 — Student Constructor

Create a `Student` class with:

- `name`
- `rollNumber`
- `college`
- `branch`

Initialize all fields using a constructor and create three objects.

## 🟢 Practice 2 — Employee Constructor

Create an `Employee` class with:

```java
int employeeId;
String employeeName;
double salary;
String companyName;
```

Initialize the fields using a parameterized constructor.

Create two employees with different values.

---

## 🟡 Practice 3 — Predict the Output

```java
class Test
{
    int amount;

    Test(int amount)
    {
        amount = amount;
    }

    public static void main(String[] args)
    {
        Test obj = new Test(500);

        System.out.println(obj.amount);
    }
}
```

<details>
<summary>💡 Show Answer</summary>

### Output

```text
0
```

The constructor parameter is assigned to itself.

The instance variable remains at its default value.

Correct statement:

```java
this.amount = amount;
```

</details>

---

## 🟡 Practice 4 — Predict Object Values

```java
class Account
{
    int balance;

    Account(int balance)
    {
        this.balance = balance;
    }

    public static void main(String[] args)
    {
        Account a1 = new Account(1000);

        Account a2 = new Account(2000);

        a1.balance = 5000;

        System.out.println(a1.balance);

        System.out.println(a2.balance);
    }
}
```

<details>
<summary>💡 Show Answer</summary>

```text
5000
2000
```

Both objects have independent copies of the instance variable.

</details>

---

## 🔴 Practice 5 — Institute Signup Application

Create two classes:

- `User`
- `Signup`

### User Class

```java
String name;
String plan;
String country;
```

Initialize these fields using a constructor.

### Signup Class

Create three users.

```java
User user1 = new User("Afnan", "Free", "IN");

User user2 = new User("Rahul", "Basic", "IN");

User user3 = new User("Sohel", "Premium", "US");
```

### Expected Output

```text
Welcome to Institute!

Name: Afnan
Plan: Free
Country: IN

Name: Rahul
Plan: Basic
Country: IN

Name: Sohel
Plan: Premium
Country: US
```

Debug all three object creations and observe how `this` changes for each object.

---

# ⚡ 27. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| Class | Blueprint |
| Object | Instance of a class |
| Instance variable | Object-specific data |
| Method | Performs operations |
| Constructor | Initializes object state |
| Constructor name | Same as class name |
| Constructor return type | None |
| `new` | Object creation |
| `this` | Current object |
| `this.name` | Instance variable |
| `name` | Parameter when declared in constructor |
| Object storage | Heap |
| Local references | Method stack frame |
| Default int value | 0 |
| Default String reference | null |
| Two `new` expressions | Two distinct objects in these examples |
| `F5` | Enter constructor |
| `F6` | Execute current statement |
| `F7` | Return from current invocation |
| `F8` | Resume execution |

---

# 🏆 Entire Day 13 in One Diagram

```mermaid
flowchart TD
    A["☕ AccountHolder Class"] --> B["Instance Variables"]
    A --> C["Parameterized Constructor"]

    D["Driver.main"] --> E["new AccountHolder"]
    E --> F["Allocate Object Memory"]
    F --> G["Default Values"]
    G --> C

    C --> H["Receive Input Parameters"]
    H --> I["this refers to Current Object"]
    I --> J["Initialize Instance Variables"]

    J --> K["Object 1 • Shubham"]
    J --> L["Object 2 • Afnan"]

    K --> M["Balance ₹2000"]
    L --> N["Balance ₹654"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#80CBC4,color:#000
    style G fill:#EF9A9A,color:#000
    style I fill:#FFCC80,color:#000
    style K fill:#A5D6A7,color:#000
    style L fill:#A5D6A7,color:#000
```

---

## 🧑‍🏫 Sir's Final Advice

- Make the debugger your best friend.
- Understand the object creation process instead of memorising definitions.
- Observe default values before constructor assignments.
- Create multiple objects with different values.
- Ask questions without worrying whether they are right or wrong.
- Learn to communicate and explain technical problems.
- Terminate unnecessary debugging sessions.
- Practise everything demonstrated in Eclipse.

> ⭐ **Most important takeaway:** A class defines the structure, an object represents an individual entity, a constructor initializes its state, and `this` identifies the current object being initialized.

**✅ DAY 13 — COMPLETED**

---

[← Previous](11-Eclipse-IDE-Demo-Day-12.md) · [Class index](README.md) · [Next →](13-Default-and-Parameterized-Constructors-Day-14.md)
