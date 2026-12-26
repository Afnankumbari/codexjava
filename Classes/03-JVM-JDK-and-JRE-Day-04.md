<a id="lesson-03"></a>

## 03 - JVM, JDK and JRE - Day 04

[← Previous](02-Java-Code-and-Class-Naming-Day-03.md) · [Class index](README.md) · [Next →](04-Command-Line-Arguments-Day-05.md)

**📖 What are the JDK, JRE and JVM?**

The **JDK** is the Java Development Kit. It provides tools to build and run Java programs.

The **JRE** is the runtime environment. It includes the JVM and libraries. The **JVM** loads and runs Java bytecode.

**💡 Example** — The compiler `javac` creates a class file. The `java` command starts the JVM to run the program.

# ☕ DAY 04 — How JVM Works, JDK, JRE and JVM

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java

🎯 **Objective:** Understand how Java programs execute internally, JVM memory, the main method, naming conventions, Interpreter and JIT Compiler.

> 📝 **Source:** Based on your Day 04 lecture transcript. Programs are reconstructed from Sir's explanations. Exact video frames were unavailable for verification. Additional explanations are marked with 💡.

---

# 📚 1. Classroom Announcements

Sir started the session with some important announcements.

- Every Friday, there will be an **online class test**, starting after the introductory week.
- Students should practise programming every day.
- Sir will randomly check students' homework through screen sharing.
- Maintain a proper folder structure for daily programs.
- Focus on understanding internal working instead of simply getting output.

---

# 🏦 2. Real-World Example — SBI Bank

Sir explained how Java classes are used in real-world banking applications.

Consider an **SBI Net Banking Application**.

A customer has information such as:

- Account number
- Account holder name
- Account type
- Address
- Bank name

To represent this information in Java, we can create a class.

### 📖 Definition — Class

A **class** is a blueprint that defines the properties and behaviour of objects.

### 🎨 Real-World Representation

```mermaid
flowchart TD
    A["🏦 SBI Net Banking"] --> B["AccountInfo Class"]
    B --> C["Account Number"]
    B --> D["Account Holder Name"]
    B --> E["Account Type"]
    B --> F["Address"]
    B --> G["Bank Name"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#A5D6A7,color:#000
    style E fill:#FFE082,color:#000
    style F fill:#FFE082,color:#000
    style G fill:#80CBC4,color:#000
```

💡 Later, using OOP concepts, we can create separate objects for different account holders using the same class.

---

# 💻 3. Today's Java Program — Account Information

Sir demonstrated a program to display account information.

### 📄 Filename — `AccountInfo.java`

```java
class AccountInfo
{
    public static void main(String[] args)
    {
        System.out.println("Account Holder : Afnan");
        System.out.println("Account Number : 123456");
        System.out.println("Account Type : Current");
        System.out.println("Address : BTM Bangalore");
        System.out.println("Bank Name : SBI");
    }
}
```

*Sample name and account number are added for illustration.*

### 🟢 Expected Output

```text
Account Holder : Afnan
Account Number : 123456
Account Type : Current
Address : BTM Bangalore
Bank Name : SBI
```

### 🔍 Code Explanation

| Code | Purpose |
|---|---|
| `class` | Declares a class |
| `AccountInfo` | Meaningful class name |
| `main()` | Entry point of this program |
| `System.out.println()` | Displays information |
| `{ }` | Defines boundaries |
| `;` | Terminates a statement |

### Compilation

```cmd
javac AccountInfo.java
```

### Execution

```cmd
java AccountInfo
```

---

# 🧑‍💻 4. How Software Development Happens in Companies

Sir explained that whenever you join a company, you should first understand the requirement.

Avoid directly jumping into coding.

```mermaid
flowchart TD
    A["📋 Understand Requirement"] --> B["Think About Solution"]
    B --> C["💻 Development"]
    C --> D["🔨 Build"]
    D --> E["▶️ Execution"]
    E --> F["✅ Verify Output"]

    style A fill:#FFF59D,color:#000
    style B fill:#BBDEFB,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#FFCC80,color:#000
    style E fill:#80CBC4,color:#000
    style F fill:#A5D6A7,color:#000
```

| Phase | Meaning |
|---|---|
| **Requirement** | Understand what needs to be developed. |
| **Analysis** | Think about how to solve the problem. |
| **Development** | Write the Java code. |
| **Build** | Compile and package the application, often including tests. |
| **Execution** | Run the application. |
| **Verification** | Check whether the output meets the requirement. |

### 🧑‍🏫 Sir's Advice

Many beginners start worrying about how to develop a complicated application before properly understanding the requirement.

**First understand the problem. Then start thinking about the solution.**

---

# 🔥 5. JDK vs JRE vs JVM

One of the most frequently asked Java interview questions.

## 🟢 A. JDK — Java Development Kit

### 📖 Interview Definition

The **JDK** gives you the tools to write, compile, run and debug Java programs. It includes the compiler and the tools needed to run Java.

### Important Components

| Tool | Purpose |
|---|---|
| `javac` | Compiles Java source code |
| `java` | Launches Java applications |
| `javadoc` | Generates documentation |
| `jdb` | Debugs Java applications |
| `jar` | Creates and manages JAR files |

👨‍💻 **Primarily used by:** Java developers.

---

## 🔵 B. JRE — Java Runtime Environment

### 📖 Interview Definition

The **JRE** provides what a Java program needs to run. It includes the JVM, Java libraries and supporting files.

### Components

- JVM
- Java class libraries
- Runtime supporting files

The JRE alone does not normally include development tools such as `javac`.

💡 **Modern Java clarification:** Modern JDK distributions typically include runtime components directly, so you may not find a separate `jre` folder inside your JDK.

---

## 🟣 C. JVM — Java Virtual Machine

### 📖 Interview Definition

The **JVM** loads Java bytecode, checks it and runs it. It also manages memory while the program runs.

### Responsibilities

- Loads classes.
- Verifies bytecode.
- Executes bytecode.
- Manages memory.
- Performs garbage collection.
- Supports runtime optimisations.
- Handles runtime exceptions.

---

# 🎨 6. Relationship Between JDK, JRE and JVM

### Conceptual Architecture

```mermaid
flowchart TD
    subgraph JDK["🟢 JDK — Java Development Kit"]
        A["Development Tools"]
        B["javac"]
        C["javadoc"]
        D["jar"]
        A --> B
        A --> C
        A --> D

        subgraph JRE["🔵 Java Runtime Environment"]
            E["Java Libraries"]
            F["Runtime Supporting Files"]

            subgraph JVM["🟣 JVM — Java Virtual Machine"]
                G["Class Loader"]
                H["Runtime Memory"]
                I["Execution Engine"]
                J["Garbage Collector"]
            end
        end
    end

    style JDK fill:#C8E6C9,color:#000
    style JRE fill:#BBDEFB,color:#000
    style JVM fill:#E1BEE7,color:#000
```

### 🧠 Easy Way to Remember

**JDK = Runtime components + Development tools**

**JRE = JVM + Runtime libraries and supporting files**

**JVM = Bytecode execution environment**

### 📊 Difference Between JDK, JRE and JVM

| Feature | 🟢 JDK | 🔵 JRE | 🟣 JVM |
|---|---|---|---|
| Full form | Java Development Kit | Java Runtime Environment | Java Virtual Machine |
| Develop programs | ✅ | ❌ | ❌ |
| Compile source code | ✅ | ❌ | ❌ |
| Run Java programs | ✅ | ✅ | ✅ |
| Includes `javac` | ✅ | ❌ | ❌ |
| Contains JVM | ✅ | ✅ | Itself |
| Main purpose | Development | Runtime support | Bytecode execution |

---

# ⚙️ 7. How JVM Works Internally

Sir explained what happens when we execute:

```cmd
java AccountInfo
```

### Step 1 — Start JVM

The `java` launcher starts a JVM.

### Step 2 — Load the Class

The class loading mechanism locates and loads:

```text
AccountInfo.class
```

### Step 3 — Prepare Runtime Memory

The JVM uses different memory areas to store class information, objects and method execution details.

### Step 4 — Identify the Main Method

For the traditional program used in class, the launcher looks for:

```java
public static void main(String[] args)
```

### Step 5 — Execute Instructions

The JVM runs the instructions inside the main method.

### Step 6 — Display Output

Account information appears on the console.

### Step 7 — Termination

After the main method finishes, this simple application terminates.

💡 In larger applications, the JVM may continue running if other non-daemon threads are active.

---

## 🎨 Complete Java Execution Flow

```mermaid
flowchart TD
    A["👨‍💻 AccountInfo.java"] --> B["javac Compiler"]
    B --> C["📦 AccountInfo.class"]
    C --> D["java AccountInfo"]

    subgraph JVM["🟣 JAVA VIRTUAL MACHINE"]
        E["Class Loader"]
        F["Bytecode Verification and Linking"]
        G["Runtime Memory"]
        H["main Method"]
        I["Execution Engine"]
        J["Interpreter"]
        K["JIT Compiler"]

        E --> F
        F --> G
        G --> H
        H --> I
        I --> J
        I --> K
    end

    D --> E
    J --> L["CPU Execution"]
    K --> L
    L --> M["🖥️ Output"]

    style A fill:#FFF59D,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#80CBC4,color:#000
    style JVM fill:#EDE7F6,color:#000
    style H fill:#FFCC80,color:#000
    style J fill:#CE93D8,color:#000
    style K fill:#F48FB1,color:#000
    style M fill:#A5D6A7,color:#000
```

---

# 🧠 8. JVM Memory — Introduction to Metaspace

Sir introduced a memory area called **Metaspace**.

### 📖 Definition

**Metaspace** is a memory area used by the HotSpot JVM to store class metadata, including information about loaded classes and their methods.

### 💡 Important JVM Memory Areas

| Memory Area | Stores |
|---|---|
| 🟣 **Metaspace** | Class metadata |
| 🟢 **Heap** | Objects and arrays |
| 🔵 **Stack** | Method frames and local variables |
| 🟠 **PC Register** | Current execution position for a thread |
| 🟡 **Native Method Stack** | Native method execution information |
| 🔴 **Code Cache** | JIT-compiled native machine code |

### Memory Representation of Today's Program

```mermaid
flowchart TD
    A["AccountInfo.class"] --> B["Class Loader"]

    subgraph JVM["JVM Runtime Memory"]
        C["🟣 Metaspace"]
        D["🔵 Stack"]
        E["🟢 Heap"]

        C --> F["AccountInfo Class Metadata"]
        C --> G["Method Information"]
        D --> H["main Method Frame"]
        H --> I["args Reference"]
        E --> J["String Array Object"]
        E --> K["String Objects"]
        I --> J
    end

    B --> C

    style C fill:#CE93D8,color:#000
    style D fill:#90CAF9,color:#000
    style E fill:#A5D6A7,color:#000
    style JVM fill:#F5F5F5,color:#000
```

> 🎯 **Interview Point:** Metaspace stores class metadata in native memory in HotSpot. Objects are usually allocated on the heap.

---

# 🔥 9. Complete Explanation of the Main Method

Sir explained every major keyword in the traditional main method.

```java
public static void main(String[] args)
```

| Keyword | Meaning |
|---|---|
| `public` | Access modifier |
| `static` | Associated with the class |
| `void` | Return type |
| `main` | Method name |
| `String[]` | Array of strings |
| `args` | Parameter name |

---

## 🟢 9.1 Why is main() Public?

The traditional Java launcher needs a publicly accessible main method.

```java
public static void main(String[] args)
```

### ❌ What if we make it private?

```java
private static void main(String[] args)
{
}
```

- Compilation can succeed.
- The method is not a valid traditional entry point.
- Launching the application fails if no other valid entry point exists.

---

## 🔵 9.2 Why is main() Static?

### 📖 Definition

A **static method** belongs to the class and can be called without creating an object of that class.

The traditional main method is static so execution can begin without first creating an object of the application class.

```java
class AccountInfo
{
    public static void main(String[] args)
    {
        System.out.println("Welcome");
    }
}
```

### Internal Understanding

```mermaid
flowchart LR
    A["Java Launcher"] --> B["AccountInfo Class"]
    B --> C["static main Method"]
    C --> D["Execution"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#A5D6A7,color:#000
```

✅ No `AccountInfo` object is required to invoke this static method.

---

## 🟠 9.3 Why is main() Void?

### 📖 Definition

The `void` return type specifies that a method does not return a value to its caller.

### 🧑‍🏫 Sir's Coffee Example

Suppose you ask someone to bring coffee.

- You give a task.
- The person performs the task.
- You receive coffee in return.

This is similar to a method returning a value.

```java
static int add()
{
    return 10 + 20;
}
```

Here, the method returns `30`.

However:

```java
static void display()
{
    System.out.println("Hello");
}
```

The method performs a task without returning a value.

The traditional Java main method follows this `void` return contract.

---

## 🟣 9.4 Why is the Method Name main?

The Java launcher recognises `main` as an application entry-point name.

Java is **case-sensitive**.

| Method Name | Traditional entry point? |
|---|---|
| `main` | ✅ Yes, with the correct declaration |
| `Main` | ❌ No |
| `MAIN` | ❌ No |
| `mAin` | ❌ No |
| `start` | ❌ No |

### Sir's Experiment

```java
class Demo
{
    public static void Main(String[] args)
    {
        System.out.println("Hello");
    }
}
```

### Compilation

```cmd
javac Demo.java
```

✅ Successful.

### Execution

```cmd
java Demo
```

❌ Expected launch error:

```text
Main method not found in class Demo
```

### Why?

The compiler accepts `Main` as an ordinary valid method name. The launcher looks for the correctly named entry point `main`.

---

## 🟡 9.5 What is String[] args?

It is a parameter that receives command-line arguments as an array of strings.

```java
public static void main(String[] args)
```

### 💡 Example

```java
class Demo
{
    public static void main(String[] args)
    {
        System.out.println(args[0]);
        System.out.println(args[1]);
    }
}
```

### Execution

```cmd
java Demo Afnan Java
```

### Output

```text
Afnan
Java
```

| Index | Value |
|---|---|
| `args[0]` | Afnan |
| `args[1]` | Java |

Sir will explain command-line arguments in greater detail in the upcoming class.

---

# ⭐ 10. Important Modern Java Update

Sir discussed newer Java versions that allow simplified main methods.

### Traditional Main Method

```java
public static void main(String[] args)
{
    System.out.println("Hello");
}
```

### Modern Simplified Main Method

```java
void main()
{
    System.out.println("Hello");
}
```

💡 **Technical clarification:** Java 25 standardised compact source files and instance main methods. Earlier releases introduced versions of this feature through previews. [Dev.java](https://dev.java/learn/first-steps/using-ides/intellij-idea/?utm_source=chatgpt.com)

For your current Java backend interview preparation, understand the traditional declaration thoroughly.

```java
public static void main(String[] args)
```

---

# 🟢 11. Java Naming Conventions

Sir explained that professional developers should always follow naming conventions.

## A. Class Naming Convention — PascalCase

Every word starts with a capital letter.

| ❌ Poor Convention | ✅ Recommended |
|---|---|
| `accountinfo` | `AccountInfo` |
| `paymentservice` | `PaymentService` |
| `customerDetails` | `CustomerDetails` |
| `orderdelivery` | `OrderDelivery` |

## B. Method Naming Convention — camelCase

The first word starts with a lowercase letter. Every subsequent word starts with a capital letter.

| ❌ Poor Convention | ✅ Recommended |
|---|---|
| `DoPayment()` | `doPayment()` |
| `GetAccountInfo()` | `getAccountInfo()` |
| `DisplayDetails()` | `displayDetails()` |
| `ProcessOrder()` | `processOrder()` |

### 💡 Complete Naming Convention Table

| Component | Convention | Example |
|---|---|---|
| Class | PascalCase | `AccountInfo` |
| Method | camelCase | `getAccountInfo()` |
| Variable | camelCase | `accountNumber` |
| Constant | UPPER_SNAKE_CASE | `MAX_BALANCE` |
| Package | lowercase | `com.kodewala.bank` |
| Interface | PascalCase | `PaymentService` |

---

# 🔴 12. Does the Compiler Check Naming Conventions?

### ❓ Sir's Question

Will the following program compile?

```java
class accountinfo
{
    public static void main(String[] args)
    {
        System.out.println("Hello");
    }
}
```

✅ Yes, it compiles.

Although `accountinfo` breaks the recommended class naming convention, it remains a valid Java identifier.

### Syntax vs Naming Convention

| Feature | Syntax | Naming Convention |
|---|---|---|
| Meaning | Language rules | Recommended coding standards |
| Compulsory for compilation | ✅ Yes | ❌ Usually no |
| Checked by compiler | ✅ Yes | ❌ Usually no |
| Violation | Compilation error | Poor readability |
| Example | Missing semicolon | `accountinfo` |

> 🧑‍🏫 **Sir's Advice:** The compiler may accept poor naming conventions, but interviewers and code reviewers will notice them.

---

# ⚡ 13. Interpreter and JIT Compiler

## 🔵 A. Interpreter

### 📖 Definition

An **Interpreter** is a component of the JVM execution engine that executes bytecode instructions at runtime.

It processes bytecode instructions and performs the corresponding operations.

### Limitation

Repeatedly interpreting frequently executed instructions can reduce performance.

---

## 🟠 B. JIT Compiler — Just-In-Time Compiler

### 📖 Interview Definition

The **JIT compiler** turns frequently used bytecode into machine code while the program runs. The processor can then run that code directly.

### 🧑‍🏫 Sir's Loop Example

Consider a loop running 10,000 times.

```java
for (int i = 1; i <= 10000; i++)
{
    System.out.println(i);
}
```

The loop repeatedly executes similar instructions.

The JIT compiler can identify frequently executed code and optimise it.

### 🎨 Internal Working

```mermaid
flowchart TD
    A["Java Bytecode"] --> B["Interpreter"]
    B --> C{"Frequently Executed Code?"}
    C -->|No| D["Continue Interpretation"]
    C -->|Yes| E["JIT Compiler"]
    E --> F["Optimised Machine Code"]
    F --> G["Code Cache"]
    G --> H["Faster Subsequent Execution"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#FFF59D,color:#000
    style E fill:#FFCC80,color:#000
    style F fill:#80CBC4,color:#000
    style H fill:#A5D6A7,color:#000
```

💡 **Technical clarification:** The JIT compiler decides what to optimise using runtime profiling. A loop does not automatically get compiled exactly once, and compiled code can be optimised again.

---

## 📊 Interpreter vs JIT Compiler

| Feature | Interpreter | JIT Compiler |
|---|---|---|
| Full form | Interpreter | Just-In-Time Compiler |
| Input | Bytecode | Bytecode |
| Working | Executes bytecode instructions | Generates native machine code |
| Startup | Quick initial execution | Needs compilation time |
| Repeated execution | Usually slower | Usually faster after optimisation |
| Part of JVM | ✅ | ✅ |

### 🔥 javac vs JIT

| `javac` Compiler | JIT Compiler |
|---|---|
| Java source to bytecode | Bytecode to native machine code |
| Works before conventional execution | Works while the program runs |
| Part of JDK development tools | Part of JVM execution engine |
| Produces `.class` files | Produces native code in memory |

---

# 🙋 14. Student Doubts and Sir's Answers

### ❓ Q1. Can we write two main methods in the same class?

✅ Yes, through **method overloading**.

```java
class Demo
{
    public static void main(String[] args)
    {
        System.out.println("Original Main");
    }

    public static void main(int number)
    {
        System.out.println("Overloaded Main");
    }
}
```

### Output

```text
Original Main
```

The `main(int number)` method must be explicitly called in this example.

Two methods with exactly the same signature are not allowed.

---

### ❓ Q2. Can we change the name of args?

✅ Yes.

```java
public static void main(String[] afnan)
```

```java
public static void main(String[] input)
```

Both are valid because `args` is a parameter name.

---

### ❓ Q3. Can we write square brackets after args?

✅ Yes.

```java
public static void main(String[] args)
```

```java
public static void main(String args[])
```

Both declare a string array parameter.

The first format is generally preferred.

---

### ❓ Q4. Is the Interpreter part of JVM?

✅ Yes. In common JVM implementations such as HotSpot, the interpreter is part of the execution engine.

---

### ❓ Q5. Can we write String args without square brackets?

```java
public static void main(String args)
```

✅ Valid ordinary Java method.

❌ Invalid traditional application entry point because it accepts a single string instead of a string array.

---

### ❓ Q6. Can we change the return type of main to int?

```java
public static int main(String[] args)
{
    return 10;
}
```

- ✅ Compilation is possible.
- ❌ It is not a valid Java application entry point.

---

# 🧑‍🏫 15. Sir's Homework and Important Advice

During the last part of the lecture, Sir randomly asked students to share their screens and show their previous work.

### Sir's Expectations

- Write **10–20 Java classes daily** as a practice target.
- Maintain day-wise folders.
- Practise whatever has been taught.
- Avoid copying code blindly from ChatGPT.
- Ask technical questions actively.
- Develop confidence through regular practice.
- Follow naming conventions from the beginning.

### Recommended Folder Structure

```mermaid
flowchart TD
    A["📁 Java Practice"] --> B["📁 Day 02"]
    A --> C["📁 Day 03"]
    A --> D["📁 Day 04"]
    B --> E["HelloWorld.java"]
    C --> F["Welcome.java"]
    D --> G["AccountInfo.java"]
    D --> H["PaymentService.java"]
    D --> I["CustomerDetails.java"]

    style A fill:#FFCC80,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#A5D6A7,color:#000
```

---

# 🎯 16. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What is JDK? | Development kit containing Java tools and runtime components. |
| 2 | What is JRE? | Environment required to run Java applications. |
| 3 | What is JVM? | Virtual machine that executes Java bytecode. |
| 4 | Who generates bytecode? | Java compiler (`javac`). |
| 5 | Who loads classes? | Class loading mechanism in the JVM. |
| 6 | What is Metaspace? | Memory used by HotSpot for class metadata. |
| 7 | Why is traditional main static? | To invoke it without creating an object. |
| 8 | Why is main void? | Its entry-point contract does not return a value. |
| 9 | Can we overload main? | Yes. |
| 10 | Can we rename args? | Yes. |
| 11 | What is JIT? | Runtime compiler that optimises frequently executed bytecode. |
| 12 | Is JVM platform-dependent? | JVM implementations are platform-specific. |
| 13 | Is bytecode platform-independent? | Yes, with a compatible JVM. |
| 14 | Does the compiler enforce naming conventions? | Usually no. |
| 15 | Where are objects stored? | Usually on the heap. |

---

# 💻 17. Practice Programs

Try these independently without looking at solutions.

### 🟢 Practice 1 — Employee Information

Create an `EmployeeInfo` class and display:

```text
Employee Name : Afnan
Employee ID : 101
Department : Java Backend
Location : Bangalore
```

### 🟢 Practice 2 — Naming Conventions

Create five meaningful classes:

- `CustomerDetails`
- `PaymentService`
- `OrderManagement`
- `BankAccount`
- `ProductInformation`

### 🟡 Practice 3 — Main Method Experiments

Change one thing at a time and observe both compilation and execution.

- Change `main` to `Main`.
- Change `args` to `input`.
- Change `void` to `int` and return a value.
- Change `String[]` to `String`.
- Change `public` to `private`.

### 🟡 Practice 4 — Main Method Overloading

Create three methods inside one class.

```java
main(String[] args)
main(int number)
main(double amount)
```

Find out which method executes automatically.

---

# ⚡ 18. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| 🟢 JDK | Development tools + Runtime |
| 🔵 JRE | JVM + Runtime libraries |
| 🟣 JVM | Executes bytecode |
| 📄 `.java` | Source code |
| 📦 `.class` | Bytecode |
| 🔨 `javac` | Source code → Bytecode |
| ▶️ `java` | Starts Java application |
| 🧠 Metaspace | Class metadata |
| 🟢 Heap | Objects and arrays |
| 🔵 Stack | Method frames |
| ⚡ JIT | Optimises runtime performance |
| 🔄 Interpreter | Executes bytecode instructions |
| 🏠 Class naming | PascalCase |
| 🛠️ Method naming | camelCase |
| `public` | Accessibility |
| `static` | Object not required |
| `void` | No return value |
| `main` | Entry-point name |
| `String[] args` | Command-line arguments |

---

# 🏆 Entire Day 04 in One Diagram

```mermaid
flowchart TD
    A["👨‍💻 Java Developer"] --> B["Source Code"]
    B --> C["JDK — javac"]
    C --> D["Bytecode"]

    D --> E["Java Runtime"]

    subgraph JVM["🟣 JVM"]
        F["Class Loader"]
        G["Runtime Memory"]
        H["Metaspace"]
        I["Heap"]
        J["Stack"]
        K["Execution Engine"]
        L["Interpreter"]
        M["JIT Compiler"]
        N["Garbage Collector"]

        F --> G
        G --> H
        G --> I
        G --> J
        G --> K
        K --> L
        K --> M
        N --> I
    end

    E --> F
    L --> O["CPU Execution"]
    M --> O
    O --> P["✅ Output"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFF59D,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#80CBC4,color:#000
    style JVM fill:#EDE7F6,color:#000
    style H fill:#CE93D8,color:#000
    style I fill:#A5D6A7,color:#000
    style J fill:#90CAF9,color:#000
    style M fill:#FFCC80,color:#000
    style P fill:#69F0AE,color:#000
```

> ⭐ **Most important takeaway from today's class:** Getting output is only the beginning. As a Java backend developer, you should be able to explain what happens internally from writing source code to executing it inside the JVM.

**✅ DAY 04 — COMPLETED**

---

[← Previous](02-Java-Code-and-Class-Naming-Day-03.md) · [Class index](README.md) · [Next →](04-Command-Line-Arguments-Day-05.md)
