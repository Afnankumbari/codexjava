<a id="lesson-05"></a>

## 05 - Identifiers, JAR Files and Decompiler - Day 06

[← Previous](04-Command-Line-Arguments-Day-05.md) · [Class index](README.md) · [Next →](06-Data-Types-Day-07.md)

**📖 What are identifiers, JAR files and decompilers?**

An **identifier** is a name you give to a class, variable or method.

A **JAR** file groups class files and other resources. A **decompiler** turns bytecode into readable code that resembles the source.

**💡 Example** — In `int orderCount = 5;`, the identifier is `orderCount`. A decompiler may recover the calculation but lose comments or local names.

# ☕ DAY 06 — Java Identifiers, JAR Files & Decompiler

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java

🎯 **Objective:** Understand String-to-integer conversion, Java libraries, JAR files, decompilation, packages and identifier rules.

> 📝 Based on your Day 06 lecture transcript. Programs are reconstructed from Sir's explanations because the exact video frames were unavailable for verification. Additional explanations are marked with 💡.

---

# 📚 1. Revision of Previous Classes

Sir started the session by revising the Java program structure and asking students questions.

```java
class Account
{
    public static void main(String[] args)
    {
        System.out.println("Welcome");
    }
}
```

| Component | Purpose |
|---|---|
| `class` | Keyword used to declare a class |
| `Account` | Class name |
| `public` | Access modifier |
| `static` | Allows invocation without creating an object |
| `void` | Method does not return a value |
| `main` | Application entry point |
| `String[] args` | Receives command-line arguments |

### 🧑‍🏫 Sir's Revision Questions

- How do we compile a Java program?
- How do we execute a Java program?
- Why is the main method static?
- Why is the return type void?
- How do we supply dynamic input?
- What happens if we provide insufficient arguments?

---

# 🔥 2. Addition of Two Numbers Using Command Line Arguments

Sir gave students a task to write a flexible Java program to add two numbers without hardcoding.

## ❌ First Approach — Unexpected Output

### 📄 AddNumber.java

```java
class AddNumber
{
    public static void main(String[] args)
    {
        String firstNumber = args[0];
        String secondNumber = args[1];

        System.out.println(firstNumber + secondNumber);
    }
}
```

### Compilation

```cmd
javac AddNumber.java
```

### Execution

```cmd
java AddNumber 12 45
```

### 🔴 Output

```text
1245
```

### ❓ Why did we get 1245 instead of 57?

Because command-line arguments are always received as Strings.

```java
"12" + "45" = "1245"
```

The `+` operator performs **String concatenation** when a String operand is involved.

### 📖 String Concatenation

String concatenation is the process of joining strings together to form a single String.

```java
System.out.println("Java" + "Developer");
```

**Output**

```text
JavaDeveloper
```

---

# 🟢 3. Integer.parseInt() Method

To perform mathematical operations, Sir introduced the `Integer.parseInt()` method.

### 📖 Interview Definition

`Integer.parseInt()` is a static method of the Integer class that converts a valid numerical String into a primitive `int` value.

### Syntax

```java
int number = Integer.parseInt("100");
```

### 🎨 Internal Working

```mermaid
flowchart LR
    A["String 12"] --> B["Integer.parseInt"]
    B --> C["int 12"]
    D["String 45"] --> E["Integer.parseInt"]
    E --> F["int 45"]
    C --> G["Addition"]
    F --> G
    G --> H["57"]

    style A fill:#FFCC80,color:#000
    style D fill:#FFCC80,color:#000
    style B fill:#90CAF9,color:#000
    style E fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style F fill:#CE93D8,color:#000
    style H fill:#A5D6A7,color:#000
```

## ✅ Correct Program — Addition of Two Numbers

```java
class AddNumber
{
    public static void main(String[] args)
    {
        String firstNumber = args[0];
        String secondNumber = args[1];

        int number1 = Integer.parseInt(firstNumber);
        int number2 = Integer.parseInt(secondNumber);

        int sum = number1 + number2;

        System.out.println(sum);
    }
}
```

### Execution

```cmd
javac AddNumber.java
java AddNumber 12 45
```

### 🟢 Output

```text
57
```

## 🧪 Dry Run

| Step | Statement | Value | Data Type |
|---|---|---|---|
| 1 | `args[0]` | `"12"` | String |
| 2 | `args[1]` | `"45"` | String |
| 3 | `firstNumber` | `"12"` | String |
| 4 | `secondNumber` | `"45"` | String |
| 5 | `number1` | 12 | int |
| 6 | `number2` | 45 | int |
| 7 | `sum` | 57 | int |

---

## ⚠️ What Happens If We Pass Invalid Input?

💡 **Additional Explanation**

```cmd
java AddNumber Afnan 45
```

Java cannot convert `"Afnan"` into an integer.

### Error

```text
java.lang.NumberFormatException:
For input string: "Afnan"
```

### 📖 NumberFormatException

A runtime exception that occurs when an application attempts to convert an invalid String into a numeric type.

| Input | Result |
|---|---|
| `Integer.parseInt("100")` | ✅ 100 |
| `Integer.parseInt("-50")` | ✅ -50 |
| `Integer.parseInt("007")` | ✅ 7 |
| `Integer.parseInt("12.5")` | ❌ Exception |
| `Integer.parseInt("Java")` | ❌ Exception |
| `Integer.parseInt("12A")` | ❌ Exception |

---

# 🟣 4. Why Does Java Provide Predefined Classes?

Sir asked an interesting question.

> We created the `AddNumber` class. But who created the String class, Integer class and System class?

We didn't develop these classes ourselves.

Java provides predefined classes containing commonly required functionality.

```java
String name = "Afnan";

int number = Integer.parseInt("100");

System.out.println(number);
```

| Class | Responsibility |
|---|---|
| `String` | Represents and manipulates text |
| `Integer` | Provides integer-related functionality |
| `System` | Provides access to system-related facilities |
| `Math` | Provides mathematical operations |
| `Scanner` | Reads and parses input |

### 🧑‍🏫 Sir's Explanation

Suppose every developer needs to convert a String into an integer.

Instead of every developer writing the conversion logic independently, Java provides a reusable method.

```java
Integer.parseInt()
```

This saves development time and encourages **code reusability**.

---

# 🌱 5. Understanding JRE with a Real-World Example

Sir explained the Java Runtime Environment using a plant-growing analogy.

To grow a plant, you need a suitable environment:

- Soil
- Water
- Sunlight
- Air
- Fertiliser

Similarly, Java applications need a suitable runtime environment.

```mermaid
flowchart TD
    A["🌱 Plant"] --> B["Suitable Environment"]
    B --> C["Water"]
    B --> D["Soil"]
    B --> E["Sunlight"]

    F["☕ Java Application"] --> G["Java Runtime Environment"]
    G --> H["JVM"]
    G --> I["Java Libraries"]
    G --> J["Supporting Components"]

    style A fill:#A5D6A7,color:#000
    style B fill:#C8E6C9,color:#000
    style F fill:#FFCC80,color:#000
    style G fill:#90CAF9,color:#000
    style H fill:#CE93D8,color:#000
    style I fill:#80CBC4,color:#000
```

### 📖 Definition — Java Library

A **Java library** is a collection of reusable classes, interfaces and other components that provide predefined functionality to Java applications.

---

# 📦 6. What is a JAR File?

### JAR — Java Archive

### 📖 Interview Definition

A **JAR file** is a Java archive. It uses the ZIP format to pack class files, settings and other resources into one file.

### 🧑‍🏫 Sir's Real-World Example

Suppose you have 30 documents and want to share them with someone.

Instead of sending each document individually, you can combine them into a ZIP file and share one file.

Similarly, Java uses JAR files to bundle multiple files together.

```mermaid
flowchart TD
    A["Account.class"] --> E["📦 Banking.jar"]
    B["Payment.class"] --> E
    C["Customer.class"] --> E
    D["Login.class"] --> E
    F["Configuration Files"] --> E
    E --> G["Distribution"]
    E --> H["Deployment"]
    E --> I["Code Reusability"]

    style A fill:#90CAF9,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#90CAF9,color:#000
    style E fill:#FFCC80,color:#000
    style G fill:#A5D6A7,color:#000
    style H fill:#A5D6A7,color:#000
    style I fill:#A5D6A7,color:#000
```

### Advantages of JAR Files

- Easy distribution.
- Easy deployment.
- Bundles multiple classes together.
- Supports compression.
- Encourages code reusability.
- Simplifies dependency management.

---

# 🔥 7. What is rt.jar?

Sir demonstrated how Java's predefined classes were stored in older Java versions.

### rt.jar — Runtime JAR

In traditional JDK 8 installations, `rt.jar` contains many core Java runtime classes.

### Traditional Location

```text
JDK
 └── jre
      └── lib
           └── rt.jar
```

### 🎨 Internal Representation

```mermaid
flowchart TD
    A["📦 rt.jar"] --> B["java.lang"]
    A --> C["java.util"]
    A --> D["java.io"]

    B --> E["String.class"]
    B --> F["Integer.class"]
    B --> G["System.class"]

    C --> H["Scanner.class"]
    C --> I["ArrayList.class"]

    D --> J["File.class"]

    style A fill:#FFCC80,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#80CBC4,color:#000
    style E fill:#A5D6A7,color:#000
    style F fill:#A5D6A7,color:#000
    style G fill:#A5D6A7,color:#000
```

### ⚠️ Important Technical Update

Starting from **Java 9**, `rt.jar` was removed as Java introduced a modular runtime structure. [docs.oracle.com](https://docs.oracle.com/en/java/javase/24/migrate/migrating-jdk-8-later-jdk-releases.html?embed=1\&utm_source=chatgpt.com)

| Java Version | Core runtime organisation |
|---|---|
| Java 8 | `rt.jar` |
| Java 11 | Modules |
| Java 17 | Modules |
| Java 21 | Modules |
| Java 25 | Modules |

If you are using Java 21 or above, you will not find `rt.jar`.

Core classes such as `String`, `Integer` and `System` belong to the **`java.base` module**.

---

# 💻 8. Important JAR Commands

Sir emphasised learning practical commands that developers use while working in companies.

## 🟢 A. View Contents of a JAR File

```cmd
jar -tvf Banking.jar
```

### Example Output

```text
META-INF/
META-INF/MANIFEST.MF
Account.class
Payment.class
Customer.class
Login.class
```

### Command Explanation

| Option | Meaning |
|---|---|
| `t` | List archive contents |
| `v` | Verbose output |
| `f` | Specify archive filename |

## 🔵 B. Extract a JAR File

```cmd
jar -xvf Banking.jar
```

## 🟣 C. Create a JAR File

💡 Additional practical example.

```cmd
jar -cvf Banking.jar *.class
```

## 🟠 D. Execute a Runnable JAR

```cmd
java -jar Banking.jar
```

The JAR must have a valid application entry point configured in its manifest for this command.

### Quick Revision

| Command | Purpose |
|---|---|
| `jar -tvf App.jar` | List contents |
| `jar -xvf App.jar` | Extract files |
| `jar -cvf App.jar *.class` | Create archive |
| `java -jar App.jar` | Execute runnable JAR |

### 🧑‍🏫 Sir's Industry Advice

Imagine your manager sends you a JAR file and asks which classes are inside it.

You should know how to inspect it using the command line.

Sir stressed that practical working knowledge is equally important alongside DSA preparation.

He also jokingly mentioned **PIP — Performance Improvement Plan** while discussing workplace expectations.

---

# 🔍 9. What is a Java Decompiler?

### 📖 Interview Definition

A **Java decompiler** is a tool that reconstructs human-readable Java source code from compiled Java bytecode.

### Compilation vs Decompilation

```mermaid
flowchart LR
    A["📄 AddNumber.java"] -->|Compiler| B["📦 AddNumber.class"]
    B -->|Decompiler| C["📄 Reconstructed Java Code"]

    style A fill:#A5D6A7,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#FFCC80,color:#000
```

### 🧑‍🏫 Sir's Real-World Scenario

Suppose a company developed an application 10 years ago.

- The application is running successfully in production.
- The original developers have left the company.
- The source code has been misplaced.
- The company still possesses the compiled `.class` or `.jar` files.
- A new requirement arrives.

How can developers understand the existing application?

A decompiler can help reconstruct and understand the application's logic.

---

## 💻 Decompilation Example

### Original Source Code

```java
class AddNumber
{
    public static void main(String[] args)
    {
        int firstNumber = Integer.parseInt(args[0]);
        int secondNumber = Integer.parseInt(args[1]);

        int sum = firstNumber + secondNumber;

        System.out.println(sum);
    }
}
```

### Possible Decompiled Code

```java
class AddNumber
{
    public static void main(String[] var0)
    {
        int var1 = Integer.parseInt(var0[0]);
        int var2 = Integer.parseInt(var0[1]);

        int var3 = var1 + var2;

        System.out.println(var3);
    }
}
```

### What Changed?

| Original | Decompiled |
|---|---|
| `args` | `var0` |
| `firstNumber` | `var1` |
| `secondNumber` | `var2` |
| `sum` | `var3` |

The reconstructed program may preserve the logic while using different variable names.

### ⚠️ Limitations of Decompilation

- Original comments are generally lost.
- Variable names may change.
- Original formatting may change.
- Some source constructs may be reconstructed differently.
- Exact original source code is not guaranteed.

### Compiler vs Decompiler

| Feature | Compiler | Decompiler |
|---|---|---|
| Input | `.java` | `.class` |
| Output | Bytecode | Reconstructed source code |
| Purpose | Prepare code for execution | Understand compiled code |
| Example | `javac` | JD-GUI |

💡 **Best practice:** Maintain source code using version-control systems such as Git, GitHub or Bitbucket. Decompilation is a recovery option for code you are authorised to inspect.

---

# 🏢 10. JDK vs JRE in Development and Production

Sir explained how applications move through different environments in companies.

```mermaid
flowchart TD
    A["👨‍💻 Development"] --> B["Compilation and Build"]
    B --> C["🧪 QA and Testing"]
    C --> D["📦 Application Package"]
    D --> E["🚀 Production"]
    E --> F["End Users"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#FFCC80,color:#000
    style E fill:#A5D6A7,color:#000
    style F fill:#80CBC4,color:#000
```

| Environment | Purpose |
|---|---|
| Development | Developers write and compile code |
| Testing/QA | Testers verify application behaviour |
| Production | Application serves actual users |

### ❓ Do we need JDK in production?

To execute an already compiled Java application, the required Java runtime components are sufficient.

| Requirement | JDK | Runtime only |
|---|---|---|
| Write and compile Java code | ✅ | ❌ |
| Execute compiled code | ✅ | ✅ |
| Generate bytecode using javac | ✅ | ❌ |
| Run an existing application | ✅ | ✅ |

💡 Modern production systems may use a full JDK, a runtime distribution or a customised runtime image depending on deployment requirements.

---

# 📂 11. Introduction to Java Packages

### 📖 Interview Definition

A **package** groups related classes and interfaces under one name. It also lets different packages use the same simple class name.

### Examples

| Package | Common Classes |
|---|---|
| `java.lang` | String, Integer, System, Math |
| `java.util` | Scanner, ArrayList, HashMap |
| `java.io` | File, FileReader, BufferedReader |
| `java.time` | LocalDate, LocalTime |
| `java.sql` | DriverManager, Date |

---

## 🔥 Why Don't We Import String, Integer and System?

Consider:

```java
class Demo
{
    public static void main(String[] args)
    {
        String name = "Afnan";

        int number = Integer.parseInt("100");

        System.out.println(name);
        System.out.println(number);
    }
}
```

We have used three predefined classes without writing an import statement.

### Reason

Java automatically imports the public types of the **`java.lang`** package into ordinary source files.

Conceptually:

```java
import java.lang.*;
```

This is known as an **implicit import**.

### What About Scanner?

```java
import java.util.Scanner;
```

`Scanner` belongs to `java.util`, so in a traditional Java source file, we normally import it explicitly.

| Class | Package | Explicit import normally required? |
|---|---|---|
| String | java.lang | ❌ |
| Integer | java.lang | ❌ |
| System | java.lang | ❌ |
| Math | java.lang | ❌ |
| Scanner | java.util | ✅ |
| ArrayList | java.util | ✅ |
| File | java.io | ✅ |

---

# 🙋 12. Student Doubt — Is String a Class?

### ❓ Student Question

If String is a class, shouldn't we create its object using the `new` keyword?

Then how does this work?

```java
String name = "Afnan";
```

### 🧑‍🏫 Sir's Answer

String objects can be obtained using two common approaches.

### 🟢 Using String Literal

```java
String name = "Afnan";
```

### 🔵 Using new Keyword

```java
String name = new String("Afnan");
```

### 🧠 Memory Representation

```mermaid
flowchart LR
    subgraph STACK["🔵 Stack"]
        A["name1"]
        B["name2"]
    end

    subgraph HEAP["🟢 Heap Memory"]
        subgraph POOL["String Pool"]
            C["Afnan"]
        end

        D["New String Object — Afnan"]
    end

    A --> C
    B --> D

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#C8E6C9,color:#000
    style POOL fill:#FFE082,color:#000
    style D fill:#CE93D8,color:#000
```

💡 A String literal can reuse an existing pooled String object. Using `new String(...)` creates a separate String object.

Sir mentioned that String object creation will be discussed in detail in upcoming classes.

---

# 🔥 13. Java Identifiers

This was the main new language concept discussed in the second half of today's lecture.

### 📖 Interview Definition

An **identifier** is a name used to identify a programming element such as a class, method, variable, interface or package in Java.

### Example

```java
class AddNumber
{
    public static void main(String[] args)
    {
        int number1 = 10;
        int number2 = 20;

        int sum = number1 + number2;

        System.out.println(sum);
    }
}
```

### Identify the Identifiers

| Identifier | Represents |
|---|---|
| `AddNumber` | Class name |
| `main` | Method name |
| `String` | Predefined class name |
| `args` | Array parameter name |
| `number1` | Variable name |
| `number2` | Variable name |
| `sum` | Variable name |
| `System` | Predefined class name |
| `out` | Field name |
| `println` | Method name |

### 🧑‍🏫 Sir's Real-World Example

Suppose there are two students named Shubham in a classroom.

If Sir calls only Shubham, both students might respond.

If Sir uses the complete name, identifying the intended student becomes easier.

Similarly, Java uses identifiers to distinguish programming elements within their applicable scopes.

---

# 📋 14. Rules for Java Identifiers

## 🟢 Rule 1 — Identifiers Can Contain Letters

```java
int age;
int salary;
int employeeId;
```

✅ Valid.

---

## 🟢 Rule 2 — Digits Are Allowed After the First Character

```java
int number1;
int employee2;
int account123;
```

✅ Valid.

---

## 🔴 Rule 3 — Identifiers Cannot Start with a Digit

```java
int 1number;
int 2salary;
int 123account;
```

❌ Invalid.

---

## 🟢 Rule 4 — Underscore and Dollar Sign Are Allowed

```java
int _salary;
int $amount;
int employee_id;
int total$Amount;
```

✅ Valid.

💡 Although `$` is permitted, avoid using it in ordinary application identifiers.

A single underscore `_` is not permitted as an ordinary identifier in Java 9 and later.

---

## 🔴 Rule 5 — Spaces Are Not Allowed

```java
int employee salary;
int account number;
```

❌ Invalid.

### Correct

```java
int employeeSalary;
int accountNumber;
```

---

## 🔴 Rule 6 — Ordinary Special Characters Are Not Allowed

```java
int amount#;
int user@name;
int total-amount;
int salary%;
```

❌ Invalid.

---

## 🔴 Rule 7 — Reserved Keywords Cannot Be Used

```java
int class;
int public;
int static;
int return;
int void;
```

❌ Invalid.

These words already have predefined meanings in Java.

---

## 🟢 Rule 8 — Identifiers Are Case-Sensitive

```java
int age = 20;
int Age = 30;
int AGE = 40;
```

All three are different variables.

### Output

```java
System.out.println(age);
System.out.println(Age);
System.out.println(AGE);
```

```text
20
30
40
```

---

# 📊 15. Valid vs Invalid Identifiers — Cheat Sheet

| Identifier | Valid? | Reason |
|---|---|---|
| `salary` | ✅ | Starts with a letter |
| `salary1` | ✅ | Digit at the end |
| `1salary` | ❌ | Starts with digit |
| `_salary` | ✅ | Underscore allowed |
| `$salary` | ✅ | Dollar sign allowed |
| `employee_id` | ✅ | Underscore allowed |
| `employee id` | ❌ | Contains space |
| `employee-id` | ❌ | Contains hyphen |
| `amount#` | ❌ | Invalid character |
| `class` | ❌ | Reserved keyword |
| `Class` | ✅ | Case-sensitive, though confusing |
| `int` | ❌ | Reserved keyword |
| `integer` | ✅ | Not a reserved keyword |
| `true` | ❌ | Boolean literal |
| `null` | ❌ | Null literal |
| `main` | ✅ | Not a reserved keyword |
| `_` | ❌ | Reserved since Java 9 |
| `__` | ✅ | Multiple underscores allowed |
| `₹amount` | ✅ | Unicode currency symbol |

💡 Java supports Unicode identifiers. The beginner rule about letters, digits, `_` and `$` covers the most commonly used English identifiers.

---

# 🟠 16. Identifier Rules vs Naming Conventions

| Feature | Identifier Rules | Naming Conventions |
|---|---|---|
| Meaning | Language restrictions | Recommended coding standards |
| Compulsory | ✅ Yes | ❌ Generally no |
| Compiler checks | ✅ Yes | ❌ Generally no |
| Violation | Compilation error | Poor readability |

### Example

```java
class employeeinformation
{
}
```

✅ Valid identifier.

❌ Poor naming convention.

### Recommended

```java
class EmployeeInformation
{
}
```

### Professional Naming Conventions

| Component | Convention | Example |
|---|---|---|
| Class | PascalCase | `EmployeeDetails` |
| Interface | PascalCase | `PaymentService` |
| Method | camelCase | `calculateSalary()` |
| Variable | camelCase | `employeeName` |
| Constant | UPPER_SNAKE_CASE | `MAX_SALARY` |
| Package | lowercase | `com.kodewala.employee` |

---

# 🎯 17. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What is an identifier? | A name used to identify a programming element. |
| 2 | Can an identifier start with a digit? | No. |
| 3 | Is Java case-sensitive? | Yes. |
| 4 | Is `main` a keyword? | No, it is a method name. |
| 5 | Is `String` a keyword? | No, it is a class. |
| 6 | Is `Integer` a class? | Yes, it is the wrapper class for `int`. |
| 7 | What is `parseInt()`? | A static method that converts a numerical String into an int. |
| 8 | What is a JAR file? | An archive containing Java classes and resources. |
| 9 | What is `rt.jar`? | A runtime library archive used in older Java versions. |
| 10 | Is `rt.jar` available in Java 21? | No. |
| 11 | What is a decompiler? | A tool that reconstructs source code from bytecode. |
| 12 | Which package is automatically imported? | `java.lang` in ordinary Java source files. |
| 13 | Which package contains Scanner? | `java.util`. |
| 14 | Can a decompiler recover exact original code? | Not guaranteed. |
| 15 | What happens when we add two numerical Strings? | String concatenation occurs. |
| 16 | Which exception occurs for invalid integer conversion? | `NumberFormatException`. |
| 17 | Which command displays JAR contents? | `jar -tvf App.jar`. |
| 18 | Can we use `$` in an identifier? | Yes. |

---

# 📝 18. Practice Questions

## 🟢 Practice 1 — Predict the Output

```java
System.out.println("10" + "20");
System.out.println(10 + 20);
System.out.println("10" + 20);
System.out.println(10 + 20 + "30");
System.out.println("10" + 20 + 30);
```

## 🟢 Practice 2 — Identify Valid Identifiers

```java
int _price;
int 2price;
int price2;
int $price;
int total-amount;
int class;
int Class;
int employee_name;
int public;
int main;
```

## 🟡 Practice 3 — Calculator

Write a program that accepts two command-line arguments and performs:

- Addition
- Subtraction
- Multiplication
- Division

```cmd
java Calculator 100 20
```

### Expected Output

```text
Addition : 120
Subtraction : 80
Multiplication : 2000
Division : 5
```

## 🟡 Practice 4 — JAR File

- Create three Java classes.
- Compile all three classes.
- Create a JAR file.
- Display its contents.
- Extract it into a separate folder.

## 🟠 Practice 5 — Decompilation

- Write your own `AddNumber.java` program.
- Compile it.
- Decompile the generated class file.
- Compare the reconstructed code with the original source code.
- Observe changes in variable names and formatting.

---

# 🧑‍🏫 19. Sir's Final Advice

- Practise Java commands regularly.
- Write programs independently before taking help from AI.
- Understand how predefined Java classes work.
- Learn practical skills alongside DSA.
- Follow proper naming conventions.
- Be prepared for random classroom questions.
- Weekly tests will begin once enough syllabus has been completed.

Sir also discussed taking additional classes depending on his availability and energy.

---

# ⚡ 20. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| `"12" + "45"` | `"1245"` |
| `12 + 45` | `57` |
| `Integer.parseInt()` | String → int |
| Invalid numerical String | `NumberFormatException` |
| JAR | Java Archive |
| `rt.jar` | Older Java runtime archive |
| Java 9 onwards | Modular runtime |
| `jar -tvf` | View JAR contents |
| `jar -xvf` | Extract JAR |
| `jar -cvf` | Create JAR |
| Compiler | Source code → Bytecode |
| Decompiler | Bytecode → Reconstructed source |
| `java.lang` | Automatically imported |
| `java.util` | Scanner, ArrayList, HashMap |
| Identifier | Name of a programming element |
| First character | Cannot be a digit |
| Keywords | Cannot be used as identifiers |
| Java | Case-sensitive |

---

## 🏆 Entire Day 06 in One Diagram

```mermaid
flowchart TD
    A["☕ DAY 06"] --> B["String Conversion"]
    A --> C["Java Libraries"]
    A --> D["JAR Files"]
    A --> E["Decompilation"]
    A --> F["Identifiers"]

    B --> G["Integer.parseInt"]
    G --> H["Mathematical Operations"]

    C --> I["java.lang"]
    I --> J["String, Integer, System"]

    D --> K["Bundle Class Files"]
    K --> L["Distribution and Deployment"]

    E --> M["Bytecode to Source Code"]

    F --> N["Naming Rules"]
    F --> O["Naming Conventions"]

    style A fill:#FFCC80,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#CE93D8,color:#000
    style E fill:#F48FB1,color:#000
    style F fill:#80CBC4,color:#000
```

> ⭐ **Most important takeaway:** A Java developer should understand how to write code, reuse existing libraries, inspect packaged applications and follow professional naming standards.

**✅ DAY 06 — COMPLETED**

---

[← Previous](04-Command-Line-Arguments-Day-05.md) · [Class index](README.md) · [Next →](06-Data-Types-Day-07.md)
