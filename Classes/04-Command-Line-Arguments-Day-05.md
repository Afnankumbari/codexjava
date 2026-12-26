<a id="lesson-04"></a>

## 04 - Command Line Arguments - Day 05

[← Previous](03-JVM-JDK-and-JRE-Day-04.md) · [Class index](README.md) · [Next →](05-Identifiers-JAR-Files-and-Decompiler-Day-06.md)

**📖 What are command-line arguments?**

They are values you type after the program name when you start a program.

In `main(String[] args)`, each argument is a string. The first one is at index 0.

**💡 Example** — After `java Shop Book 3`, `args[0]` is `"Book"`. Use `Integer.parseInt(args[1])` to get the number 3.

# ☕ DAY 05 — Command Line Arguments in Java

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java

🎯 **Objective:** Understand dynamic inputs, command-line arguments, `String[] args`, array indexing, hardcoding and runtime exceptions.

> 📝 Based on your Day 05 lecture transcript. Programs are reconstructed from Sir's explanations. Additional explanations are marked with 💡.

---

# 📚 1. Revision of Previous Class

Sir started the lecture by revising the Java development and execution process.

Whenever we write a program, we are instructing the computer to perform some task.

### Examples

- Adding two numbers.
- Sending an email.
- Displaying employee information.
- Processing an order.
- Displaying account details.

### 🎨 Java Execution Process

```mermaid
flowchart TD
    A["📋 Requirement"] --> B["Development"]
    B --> C["Source Code .java"]
    C --> D["Compilation — javac"]
    D --> E["Bytecode .class"]
    E --> F["Start JVM — java"]
    F --> G["Load Class into Memory"]
    G --> H["Execute main Method"]
    H --> I["🖥️ Output"]

    style A fill:#FFF59D,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#CE93D8,color:#000
    style E fill:#80CBC4,color:#000
    style F fill:#FFCC80,color:#000
    style I fill:#A5D6A7,color:#000
```

### 🧠 JVM Memory Revision

| Memory Area | Responsibility |
|---|---|
| 🟣 Metaspace | Stores class metadata |
| 🟢 Heap | Stores objects and arrays |
| 🔵 Stack | Stores method frames and local variables |
| 🟠 PC Register | Tracks execution position |

Sir explained that when the JVM starts, it uses system memory to run the application.

The JVM has default memory settings, which can be customised according to application requirements.

---

# 💻 2. Employee Details Program — Hardcoding

Sir started with a simple requirement.

**Requirement:** Display the names of three employees.

### 📄 EmployeeDetails.java

```java
class EmployeeDetails
{
    public static void main(String[] args)
    {
        System.out.println("Ajay");
        System.out.println("Anil");
        System.out.println("Deepti");
    }
}
```

### Compilation

```cmd
javac EmployeeDetails.java
```

### Execution

```cmd
java EmployeeDetails
```

### 🟢 Output

```text
Ajay
Anil
Deepti
```

The program works successfully.

But what happens if the employee names change tomorrow?

We need to:

- Modify the source code.
- Save the program.
- Recompile the program.
- Test the program.
- Execute it again.

This problem is known as **Hardcoding**.

---

# 🔴 3. What is Hardcoding?

### 📖 Interview Definition

**Hardcoding** means writing a fixed value directly in the program. To change it, you must edit the code.

### Example

```java
String employeeName = "Ajay";
int salary = 50000;
```

Here, the employee name and salary are fixed inside the program.

### ❌ Disadvantages of Hardcoding

- Reduces flexibility.
- Increases maintenance cost.
- Needs code changes whenever input changes.
- Needs recompilation after source changes.
- Increases development and testing time.
- Reduces reusability.

### 🧑‍🏫 Sir's Industry Example

Suppose a company develops an application, and five developers work on it.

Whenever the customer's input changes, developers need to modify, compile, test and deploy the application again.

This unnecessarily increases development costs.

> 💰 **Sir's Advice:** Time is money. Make your application flexible so that changing input does not need changing the program.

💡 **Additional clarification:** Fixed constants are perfectly reasonable when they genuinely represent unchanging values. Avoid hardcoding information that is expected to change.

---

# 🟢 4. What are Command Line Arguments?

### 📖 Interview Definition

**Command-line arguments** are values you give a program when you start it. In a traditional Java main method, the program receives them as strings in the `args` array.

### Syntax

```cmd
java ClassName argument1 argument2 argument3
```

### Example

```cmd
java EmployeeDetails Ajay Anil Deepti
```

| Component | Meaning |
|---|---|
| `java` | Starts the Java application |
| `EmployeeDetails` | Class name |
| `Ajay` | First argument |
| `Anil` | Second argument |
| `Deepti` | Third argument |

### Advantages

- Provides dynamic input.
- Makes programs flexible.
- Reduces unnecessary code modifications.
- Improves reusability.
- Allows different inputs without recompilation.

---

# 🔥 5. Understanding String[] args

Until the previous class, we were writing:

```java
public static void main(String[] args)
```

Today, Sir explained the actual purpose of `String[] args`.

| Component | Meaning |
|---|---|
| `String` | Data type of the elements |
| `[]` | Represents an array |
| `args` | Name of the array parameter |

### 📖 What is an Array?

An **array** is a fixed-length data structure that stores multiple elements of the same type and provides access through indexes.

### Important Points

- Array indexing starts from **0**.
- Command-line arguments are received as strings.
- The array length depends on the number of supplied arguments.
- We can change the parameter name `args`.

---

# 🎨 6. How Command Line Arguments Work Internally

Consider the following execution command.

```cmd
java EmployeeDetails Ajay Anil Deepti
```

Java prepares a String array containing the supplied arguments.

### 🧠 Array Representation

| Index | `0` | `1` | `2` |
|---|---|---|---|
| Value | 🟢 Ajay | 🔵 Anil | 🟣 Deepti |
| Access | `args[0]` | `args[1]` | `args[2]` |

```mermaid
flowchart TD
    A["java EmployeeDetails Ajay Anil Deepti"] --> B["Java Launcher"]
    B --> C["String Array Created"]
    C --> D["args 0"]
    C --> E["args 1"]
    C --> F["args 2"]
    D --> G["Ajay"]
    E --> H["Anil"]
    F --> I["Deepti"]

    style A fill:#FFF59D,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#90CAF9,color:#000
    style G fill:#A5D6A7,color:#000
    style H fill:#80CBC4,color:#000
    style I fill:#FFCC80,color:#000
```

### Accessing Elements

```java
args[0]   // Ajay
args[1]   // Anil
args[2]   // Deepti
```

### 💡 Internal Understanding

Conceptually, the array contains values like these:

```java
String[] args = {"Ajay", "Anil", "Deepti"};
```

Java prepares this array before calling the traditional main method.

---

# 💻 7. Employee Details Using Command Line Arguments

Sir converted the previous hardcoded program into a flexible program.

### 📄 EmployeeDetails.java

```java
class EmployeeDetails
{
    public static void main(String[] args)
    {
        String emp1 = args[0];
        String emp2 = args[1];
        String emp3 = args[2];

        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
    }
}
```

### Compilation

```cmd
javac EmployeeDetails.java
```

### 🟢 Execution 1

```cmd
java EmployeeDetails Ajay Anil Deepti
```

**Output**

```text
Ajay
Anil
Deepti
```

### 🔵 Execution 2

```cmd
java EmployeeDetails Afnan Rahul Sohel
```

**Output**

```text
Afnan
Rahul
Sohel
```

### 🟣 Execution 3

```cmd
java EmployeeDetails Java Spring Hibernate
```

**Output**

```text
Java
Spring
Hibernate
```

✅ Same program.

✅ Different inputs.

✅ Different outputs.

✅ No recompilation required between these executions.

---

## 🔍 Line-by-Line Explanation

| Statement | Explanation |
|---|---|
| `String[] args` | Receives command-line arguments |
| `String emp1 = args[0];` | Assigns the first argument to emp1 |
| `String emp2 = args[1];` | Assigns the second argument to emp2 |
| `String emp3 = args[2];` | Assigns the third argument to emp3 |
| `System.out.println(emp1);` | Prints the first employee |
| `System.out.println(emp2);` | Prints the second employee |
| `System.out.println(emp3);` | Prints the third employee |

## 🧪 Dry Run

```cmd
java EmployeeDetails Afnan Rahul Sohel
```

| Step | Operation | Result |
|---|---|---|
| 1 | Java prepares arguments | `["Afnan", "Rahul", "Sohel"]` |
| 2 | `emp1 = args[0]` | Afnan |
| 3 | `emp2 = args[1]` | Rahul |
| 4 | `emp3 = args[2]` | Sohel |
| 5 | Print emp1 | Afnan |
| 6 | Print emp2 | Rahul |
| 7 | Print emp3 | Sohel |

---

# 🧠 8. Memory Representation of Command Line Arguments

💡 **Additional Explanation**

```java
String emp1 = args[0];
String emp2 = args[1];
String emp3 = args[2];
```

```mermaid
flowchart LR
    subgraph STACK["🔵 Stack — main Method"]
        A["args"]
        B["emp1"]
        C["emp2"]
        D["emp3"]
    end

    subgraph HEAP["🟢 Heap Memory"]
        E["String Array"]
        F["Afnan"]
        G["Rahul"]
        H["Sohel"]

        E -->|Index 0| F
        E -->|Index 1| G
        E -->|Index 2| H
    end

    A --> E
    B --> F
    C --> G
    D --> H

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#C8E6C9,color:#000
    style E fill:#FFE082,color:#000
    style F fill:#CE93D8,color:#000
    style G fill:#CE93D8,color:#000
    style H fill:#CE93D8,color:#000
```

### Important Understanding

- `args` holds a reference to the String array.
- The array contains references to String objects.
- `emp1`, `emp2` and `emp3` receive those references.
- Assigning `args[0]` to `emp1` does not create a duplicate String object.

---

# 📊 9. Hardcoding vs Dynamic Input

| Feature | 🔴 Hardcoding | 🟢 Dynamic Input |
|---|---|---|
| Values | Fixed in source code | Supplied while the program runs |
| Flexibility | Low | High |
| Recompilation for input changes | Required | Not required |
| Reusability | Lower | Higher |
| Maintenance | More difficult | Easier |
| Example | `"Afnan"` | `args[0]` |

### Hardcoded

```java
String name = "Afnan";
```

### Dynamic

```java
String name = args[0];
```

---

# 🟠 10. Types of Command Line Arguments

Sir introduced two categories of arguments.

```mermaid
flowchart TD
    A["Command Line"] --> B["Program Arguments"]
    A --> C["JVM Arguments"]
    B --> D["Application Input"]
    C --> E["Heap Size"]
    C --> F["Stack Size"]
    C --> G["Garbage Collector Settings"]

    style A fill:#CE93D8,color:#000
    style B fill:#A5D6A7,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#FFCC80,color:#000
    style F fill:#FFCC80,color:#000
    style G fill:#FFCC80,color:#000
```

## 🟢 A. Program Arguments

Arguments supplied to the application for processing.

```cmd
java EmployeeDetails Afnan Rahul Sohel
```

Received through:

```java
String[] args
```

## 🔵 B. JVM Arguments

Arguments supplied to configure the behaviour of the JVM.

Examples include:

- Changing heap size.
- Changing thread stack size.
- Selecting a garbage collector.

### 💡 Example

```cmd
java -Xms256m -Xmx1024m EmployeeDetails Afnan Rahul Sohel
```

| Argument | Meaning |
|---|---|
| `-Xms256m` | Initial heap size of 256 MB |
| `-Xmx1024m` | Maximum heap size of 1024 MB |
| `Afnan Rahul Sohel` | Program arguments |

### Difference

| Feature | Program Arguments | JVM Arguments |
|---|---|---|
| Purpose | Provide application input | Configure JVM |
| Position | After class name | Before class name |
| Received through `args` | ✅ Yes | ❌ No |
| Example | `Afnan` | `-Xmx1024m` |

Sir mentioned that JVM arguments will be covered in greater detail during advanced Java topics.

---

# 🛒 11. Classroom Assignment — Order Details

Sir gave students a requirement similar to an e-commerce application.

### 📋 Requirement

Display the following information dynamically:

- Order ID
- Product name
- Placed by
- Delivery address

### 📄 OrderDetails.java

```java
class OrderDetails
{
    public static void main(String[] args)
    {
        String orderId = args[0];
        String productName = args[1];
        String placedBy = args[2];
        String deliveryAddress = args[3];

        System.out.println("Order ID : " + orderId);
        System.out.println("Product : " + productName);
        System.out.println("Placed By : " + placedBy);
        System.out.println("Address : " + deliveryAddress);
    }
}
```

### Compilation

```cmd
javac OrderDetails.java
```

### Execution

```cmd
java OrderDetails 101 Laptop Afnan "BTM Layout Bangalore"
```

### 🟢 Output

```text
Order ID : 101
Product : Laptop
Placed By : Afnan
Address : BTM Layout Bangalore
```

---

# 🔥 12. How to Pass Arguments Containing Spaces?

Sir intentionally made the previous requirement slightly complicated by including an address containing multiple words.

## ❌ Without Double Quotes

```cmd
java OrderDetails 101 Laptop Afnan BTM Layout Bangalore
```

The command-line input is separated into individual arguments.

| Index | Value |
|---|---|
| `args[0]` | 101 |
| `args[1]` | Laptop |
| `args[2]` | Afnan |
| `args[3]` | BTM |
| `args[4]` | Layout |
| `args[5]` | Bangalore |

The program prints only `BTM` as the address because it accesses `args[3]`.

## ✅ With Double Quotes

```cmd
java OrderDetails 101 Laptop Afnan "BTM Layout Bangalore"
```

| Index | Value |
|---|---|
| `args[0]` | 101 |
| `args[1]` | Laptop |
| `args[2]` | Afnan |
| `args[3]` | BTM Layout Bangalore |

### ⭐ Golden Rule

Whenever an argument contains spaces, surround it with double quotes in CMD so that it is passed as a single argument.

### Another Example

```cmd
java OrderDetails 102 "Gaming Laptop" "Afnan Kumbari" "BTM 2nd Stage Bangalore"
```

**Total arguments = 4**

---

# 🔴 13. ArrayIndexOutOfBoundsException

This was an important student doubt discussed during the class.

### 📖 Interview Definition

**ArrayIndexOutOfBoundsException** is a runtime exception that occurs when a program attempts to access an array index outside its valid range.

### Example

```java
class EmployeeDetails
{
    public static void main(String[] args)
    {
        String emp1 = args[0];
        String emp2 = args[1];
        String emp3 = args[2];

        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
    }
}
```

### Execution

```cmd
java EmployeeDetails Afnan Rahul
```

We supplied only two arguments, but the program is trying to access three.

### 🧠 Internal Representation

| Index | Value | Status |
|---|---|---|
| `args[0]` | Afnan | ✅ Valid |
| `args[1]` | Rahul | ✅ Valid |
| `args[2]` | Does not exist | ❌ Invalid |

```mermaid
flowchart TD
    A["String Array — Length 2"] --> B["Index 0"]
    A --> C["Index 1"]
    A -.-> D["Index 2"]
    B --> E["Afnan"]
    C --> F["Rahul"]
    D --> G["❌ ArrayIndexOutOfBoundsException"]

    style A fill:#90CAF9,color:#000
    style B fill:#A5D6A7,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#EF9A9A,color:#000
    style G fill:#EF5350,color:#fff
```

### Expected Error

```text
Exception in thread "main"
java.lang.ArrayIndexOutOfBoundsException:
Index 2 out of bounds for length 2
```

### 🔍 Understanding the Error

- **Index 2** → Index we are trying to access.
- **Length 2** → Total number of elements available.
- **Valid indexes** → 0 and 1.
- **Invalid index** → 2.

### ⭐ Important Formula

```java
First Index = 0

Last Index = Array Length - 1
```

| Array Length | First Index | Last Index |
|---:|---:|---:|
| 1 | 0 | 0 |
| 2 | 0 | 1 |
| 3 | 0 | 2 |
| 5 | 0 | 4 |
| 10 | 0 | 9 |

---

# 🛡️ 14. How to Avoid This Exception?

💡 **Additional Explanation — Recommended Programming Practice**

Check the number of arguments before accessing them.

```java
class EmployeeDetails
{
    public static void main(String[] args)
    {
        if (args.length < 3)
        {
            System.out.println("Please enter 3 employee names");
            return;
        }

        System.out.println(args[0]);
        System.out.println(args[1]);
        System.out.println(args[2]);
    }
}
```

### Execution 1

```cmd
java EmployeeDetails Afnan Rahul
```

```text
Please enter 3 employee names
```

### Execution 2

```cmd
java EmployeeDetails Afnan Rahul Sohel
```

```text
Afnan
Rahul
Sohel
```

### What is args.length?

`args.length` returns the total number of elements in the argument array.

```java
System.out.println(args.length);
```

⚠️ Remember that arrays use `length`, without parentheses.

---

# 🙋 15. What Happens If We Supply Extra Arguments?

### Student Question

If a program needs four arguments and we supply five, what happens?

Consider:

```java
System.out.println(args[0]);
System.out.println(args[1]);
System.out.println(args[2]);
System.out.println(args[3]);
```

### Execution

```cmd
java Demo A B C D E
```

### Output

```text
A
B
C
D
```

The fifth argument is present in the array, but the program never accesses it.

| Arguments supplied | Program accesses four elements | Result |
|---:|---|---|
| 0 | 4 | ❌ Exception |
| 2 | 4 | ❌ Exception |
| 3 | 4 | ❌ Exception |
| 4 | 4 | ✅ Successful |
| 5 | 4 | ✅ Extra value unused |
| 10 | 4 | ✅ Extra values unused |

---

# 🏢 16. Real-World Example — Processing Customer Files

Sir explained another industry-level use case.

Suppose a company collects customer information through stalls at different shopping malls.

- Total malls — **200**
- Customers per mall — **100**
- Total customer records — **20,000**

Each mall may provide customer information in a separate file.

```mermaid
flowchart TD
    A["🏢 Mall 1"] --> D["CustomerData1.txt"]
    B["🏢 Mall 2"] --> E["CustomerData2.txt"]
    C["🏢 Mall 200"] --> F["CustomerData200.txt"]

    D --> G["Java Application"]
    E --> G
    F --> G

    G --> H["Process Customer Information"]
    H --> I["Analyse Data"]

    style A fill:#90CAF9,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#90CAF9,color:#000
    style G fill:#CE93D8,color:#000
    style H fill:#FFE082,color:#000
    style I fill:#A5D6A7,color:#000
```

### ❌ Hardcoded Approach

```java
String fileName = "NexusMall.txt";
```

Whenever the filename changes, the program must be modified.

### ✅ Dynamic Approach

```java
String fileName = args[0];
```

The application can now receive different filenames without modifying its source code.

---

# 💻 17. Classroom Assignment — File Processing

Sir asked students to receive a filename through command-line arguments and display processing messages.

Actual file reading was outside the scope of this assignment.

### 📄 FileProcessor.java

```java
class FileProcessor
{
    public static void main(String[] args)
    {
        String fileName = args[0];

        System.out.println("Processing file : " + fileName);

        System.out.println("Data analysis completed");

        System.out.println("File processed successfully");
    }
}
```

### Execution 1

```cmd
java FileProcessor NexusMall.txt
```

### Output

```text
Processing file : NexusMall.txt
Data analysis completed
File processed successfully
```

### Execution 2

```cmd
java FileProcessor "J Square Mall Data.txt"
```

### Output

```text
Processing file : J Square Mall Data.txt
Data analysis completed
File processed successfully
```

💡 This program only displays simulated processing messages. It does not actually open, read or analyse a file.

---

# 🔵 18. Difference Between Arguments and Parameters

This was one of the last discussions in the lecture.

### 📖 Parameter

A **parameter** is a variable declared in a method definition to receive input values.

### 📖 Argument

An **argument** is an actual value supplied when calling a method.

### Example

```java
static void display(String name)
{
    System.out.println(name);
}
```

```java
display("Afnan");
```

| Component | Type |
|---|---|
| `String name` | Parameter |
| `"Afnan"` | Argument |

### In Main Method

```java
public static void main(String[] args)
```

Here, `String[] args` is a parameter.

```cmd
java Demo Afnan Rahul
```

Here, `Afnan` and `Rahul` are command-line arguments.

### 🧑‍🏫 Sir's Simple Explanation

- **Parameter** → What you expect.
- **Argument** → What you supply.

---

# 🙋 19. Student Doubts and Sir's Answers

### ❓ Q1. Why don't we specify the size of String[] args?

Java prepares the array according to the number of arguments supplied during execution.

```cmd
java Demo A B C
```

Array length = 3.

```cmd
java Demo A B C D E
```

Array length = 5.

---

### ❓ Q2. Can we change the name args?

✅ Yes.

```java
public static void main(String[] input)
```

```java
public static void main(String[] employeeNames)
```

Both are valid.

Sir encouraged students to use meaningful names.

---

### ❓ Q3. What happens if no arguments are supplied?

```cmd
java Demo
```

The argument array has a length of zero.

```java
args.length   // 0
```

Accessing `args[0]` throws `ArrayIndexOutOfBoundsException`.

---

### ❓ Q4. Can we supply numbers through command-line arguments?

✅ Yes. However, they are received as strings.

```cmd
java Demo 10 20
```

```java
args[0]   // "10"
args[1]   // "20"
```

---

# 💡 20. Important Interview Trick — Adding Two Numbers

This is an additional example to understand why command-line arguments are strings.

### Program 1

```java
class Addition
{
    public static void main(String[] args)
    {
        System.out.println(args[0] + args[1]);
    }
}
```

### Execution

```cmd
java Addition 10 20
```

### Output

```text
1020
```

### ❓ Why is it 1020 instead of 30?

Because both values are strings.

```java
"10" + "20" = "1020"
```

The `+` operator performs **String concatenation**.

### ✅ Correct Program for Addition

```java
class Addition
{
    public static void main(String[] args)
    {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);

        int sum = a + b;

        System.out.println(sum);
    }
}
```

### Output

```text
30
```

### Dry Run

| Step | Value |
|---|---|
| `args[0]` | `"10"` |
| `args[1]` | `"20"` |
| `Integer.parseInt(args[0])` | `10` |
| `Integer.parseInt(args[1])` | `20` |
| `a + b` | `30` |

`Integer.parseInt()` converts a valid integer String into an `int`.

---

# 🎯 21. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What are command-line arguments? | Values supplied when launching an application. |
| 2 | How are they received in Java? | Through the `String[] args` parameter. |
| 3 | What is the data type of each argument? | String. |
| 4 | Can we rename args? | Yes. |
| 5 | What is the first index of an array? | 0. |
| 6 | What is the last valid index? | `length - 1`. |
| 7 | How do we count arguments? | `args.length`. |
| 8 | What happens if no arguments are supplied? | An empty array is received. |
| 9 | What happens if fewer arguments are accessed than supplied? | Remaining arguments stay unused. |
| 10 | What happens if we access an invalid index? | `ArrayIndexOutOfBoundsException`. |
| 11 | How do we pass an argument containing spaces? | Use double quotes in CMD. |
| 12 | What is hardcoding? | Writing fixed values directly in source code. |
| 13 | What is a JVM argument? | An option used to configure JVM behaviour. |
| 14 | Can we change arguments without recompiling? | Yes. |
| 15 | How do we convert String into int? | `Integer.parseInt()`. |

---

# 📝 22. Practice Programs

Try these independently.

### 🟢 Practice 1 — Student Details

```cmd
java StudentDetails Afnan 101 CSE Bangalore
```

**Expected output**

```text
Name : Afnan
Roll Number : 101
Branch : CSE
City : Bangalore
```

### 🟢 Practice 2 — Product Details

```cmd
java ProductDetails 101 "Gaming Laptop" 55000 Dell
```

Display all four values with meaningful labels.

### 🟡 Practice 3 — Flight Booking

```cmd
java FlightBooking Afnan Bangalore Delhi "Air India"
```

Display passenger name, source, destination and airline.

### 🟡 Practice 4 — Argument Count

Write a program that prints the total number of supplied arguments.

```cmd
java ArgumentCount Java Spring Boot Hibernate SQL
```

**Expected output**

```text
Total Arguments : 5
```

### 🟠 Practice 5 — Exception Handling Experiment

Create a program that accesses four arguments.

Execute it with:

- Zero arguments.
- Two arguments.
- Four arguments.
- Six arguments.

Observe and explain the result of each execution.

---

# ⚡ 23. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| 🔴 Hardcoding | Fixed values inside code |
| 🟢 Dynamic input | Values supplied while the program runs |
| 📦 `String[] args` | Receives command-line arguments |
| 🔢 `args[0]` | First argument |
| 🔢 `args[1]` | Second argument |
| 📏 `args.length` | Total arguments |
| 🎯 Last index | `args.length - 1` |
| 📝 Argument with spaces | Use double quotes |
| ❌ Invalid index | `ArrayIndexOutOfBoundsException` |
| ➕ Extra arguments | Remain unused unless accessed |
| ⚙️ JVM arguments | Configure JVM |
| 🔄 `Integer.parseInt()` | String to int |
| 📥 Parameter | Expected input |
| 📤 Argument | Actual supplied value |

---

## 🏆 Most Important Takeaway of Day 05

```mermaid
flowchart TD
    A["Application Input Changes"] --> B["Hardcoded Program"]
    A --> C["Dynamic Program"]

    B --> D["Modify Source Code"]
    D --> E["Recompile"]
    E --> F["Retest"]
    F --> G["Execute"]

    C --> H["Supply New Arguments"]
    H --> I["Execute Same Program"]

    style A fill:#CE93D8,color:#000
    style B fill:#EF9A9A,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#FFCCBC,color:#000
    style E fill:#FFCCBC,color:#000
    style F fill:#FFCCBC,color:#000
    style H fill:#80CBC4,color:#000
    style I fill:#69F0AE,color:#000
```

> 🎯 **Sir's main message:** Design flexible applications so that whenever the input changes, you don't need to modify the source code.

**✅ DAY 05 — COMPLETED**

---

[← Previous](03-JVM-JDK-and-JRE-Day-04.md) · [Class index](README.md) · [Next →](05-Identifiers-JAR-Files-and-Decompiler-Day-06.md)
