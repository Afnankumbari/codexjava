<a id="lesson-06"></a>

## 06 - Data Types - Day 07

[← Previous](05-Identifiers-JAR-Files-and-Decompiler-Day-06.md) · [Class index](README.md) · [Next →](07-Variables-Day-08.md)

**📖 What is a data type?**

A data type tells Java what kind of value a variable can hold and which operations are allowed.

A **primitive** holds a simple value. A **reference** can point to an object or hold `null`.

**💡 Example** — Use `int quantity = 3;` for a count and `String code = "003";` for a code whose leading zeros matter.

# ☕ DAY 07 — Java Data Types

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java

🎯 **Objective:** Understand primitive and non-primitive data types, memory sizes, ranges, default values and variable declaration.

> 📝 Based on your Day 07 lecture transcript. Programs are reconstructed from Sir's explanations. Additional explanations and technical corrections are marked with 💡.

---

# 📚 1. Revision of Previous Class

Sir started the lecture by revising the following concepts:

- What is decompilation?
- What is a JAR file?
- What is the purpose of `String[] args`?
- Where does the System class come from?
- What are identifiers?

### 🧑‍🏫 Sir's Correction

One student mentioned recompilation instead of decompilation.

| Term | Meaning |
|---|---|
| Compilation | Converting source code into bytecode |
| Recompilation | Compiling source code again |
| Decompilation | Reconstructing source code from bytecode |

---

# 🟢 2. What is Data?

### 📖 Definition

**Data** is any information that can be stored, processed and retrieved by a computer.

### 🧑‍🏫 Sir's Real-World Example — Amazon

Suppose you purchase an iPhone through Amazon.

Amazon needs different types of information:

- Customer name
- Product name
- Product price
- Delivery address
- PIN code
- Payment status
- Delivery date

All these pieces of information are called **data**.

### 🎨 How Applications Process Data

```mermaid
flowchart TD
    A["🛒 Customer Places Order"] --> B["Read Customer Data"]
    B --> C["Process Data"]
    C --> D["Calculate Price and Tax"]
    C --> E["Calculate Delivery Date"]
    D --> F["Save Order Information"]
    E --> F
    F --> G["✅ Order Confirmation"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFF59D,color:#000
    style C fill:#CE93D8,color:#000
    style F fill:#80CBC4,color:#000
    style G fill:#A5D6A7,color:#000
```

### ⭐ Every application generally performs these activities

1. **Read data**
2. **Process data**
3. **Store data**
4. **Provide a response**

---

# 🔥 3. What is a Data Type?

### 📖 Interview Definition

A **data type** specifies the kind of value a variable can store, its range of possible values and the operations that can be performed on it.

### Example

```java
int age = 22;

double price = 999.50;

char grade = 'A';

boolean isAvailable = true;

String name = "Afnan";
```

| Variable | Value | Data Type |
|---|---|---|
| age | 22 | int |
| price | 999.50 | double |
| grade | A | char |
| isAvailable | true | boolean |
| name | Afnan | String |

### Why Do We Need Data Types?

- To represent different kinds of information.
- To determine valid operations.
- To manage memory efficiently.
- To prevent incompatible assignments.
- To define the range of values.

---

# 🌳 4. Categories of Java Data Types

Java data types are broadly classified into two categories.

```mermaid
flowchart TD
    A["☕ Java Data Types"] --> B["🟢 Primitive"]
    A --> C["🔵 Non-Primitive / Reference"]

    B --> D["Integer Types"]
    B --> E["Floating-Point Types"]
    B --> F["Character Type"]
    B --> G["Boolean Type"]

    D --> H["byte"]
    D --> I["short"]
    D --> J["int"]
    D --> K["long"]

    E --> L["float"]
    E --> M["double"]

    F --> N["char"]
    G --> O["boolean"]

    C --> P["String"]
    C --> Q["Arrays"]
    C --> R["Classes"]
    C --> S["Interfaces"]

    style A fill:#FFCC80,color:#000
    style B fill:#A5D6A7,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#CE93D8,color:#000
    style E fill:#FFF59D,color:#000
    style F fill:#80CBC4,color:#000
    style G fill:#F48FB1,color:#000
```

---

# 🟢 5. Primitive Data Types

### 📖 Definition

**Primitive data types** are the eight basic built-in Java types used to represent basic values such as numbers, characters and boolean values.

Java provides exactly **8 primitive data types**.

## ⭐ Complete Data Types Table

| Data Type | Size | Range / Values | Default Field Value |
|---|---:|---|---|
| 🟢 `byte` | 1 byte | -128 to 127 | `0` |
| 🔵 `short` | 2 bytes | -32,768 to 32,767 | `0` |
| 🟣 `int` | 4 bytes | -2,147,483,648 to 2,147,483,647 | `0` |
| 🟠 `long` | 8 bytes | -2⁶³ to 2⁶³−1 | `0L` |
| 🟡 `float` | 4 bytes | About ±3.4 × 10³⁸ | `0.0f` |
| 🔴 `double` | 8 bytes | About ±1.8 × 10³⁰⁸ | `0.0d` |
| 🟤 `char` | 2 bytes | 0 to 65,535 | `'\u0000'` |
| 🩷 `boolean` | JVM-dependent storage | `true` or `false` | `false` |

⚠️ **Important:** Default values apply to fields and array elements. Local variables must be assigned before use.

---

# 🔵 6. Non-Primitive Data Types

### 📖 Definition

**Non-primitive data types**, also called **reference types**, are types whose variables hold references to objects or the value `null`.

### Examples

```java
String name = "Afnan";

int[] numbers = {10, 20, 30};

Student student = new Student();
```

### Primitive vs Non-Primitive

| Feature | Primitive | Non-Primitive |
|---|---|---|
| Stores | Basic value | Object reference |
| Number of types | 8 | Many |
| Can contain `null` | ❌ No | ✅ Yes |
| Has instance methods | ❌ No | ✅ Objects do |
| Examples | int, byte, char | String, arrays, classes |
| Default field value | Depends on type | `null` |

### 🧠 Memory Representation

```java
int age = 22;
String name = "Afnan";
```

```mermaid
flowchart LR
    subgraph STACK["🔵 Local Variables in Method Frame"]
        A["age = 22"]
        B["name = Reference"]
    end

    subgraph HEAP["🟢 Heap Memory"]
        C["String Object — Afnan"]
    end

    B --> C

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#C8E6C9,color:#000
    style A fill:#FFE082,color:#000
    style B fill:#CE93D8,color:#000
```

💡 A primitive variable contains its value directly. A reference variable contains a reference to an object.

---

# 📝 7. Variable Declaration and Initialization

Sir explained how to store a value such as `20` in Java.

### 📖 Variable

A **variable** is a named storage location used to hold a value of a specified data type.

### Syntax

```java
dataType variableName = value;
```

### Example

```java
int amount = 20;
```

| Component | Meaning |
|---|---|
| `int` | Data type |
| `amount` | Variable name / Identifier |
| `=` | Assignment operator |
| `20` | Integer literal |
| `;` | Statement terminator |

### A. Declaration

```java
int amount;
```

### B. Initialization

```java
amount = 20;
```

### C. Declaration and Initialization Together

```java
int amount = 20;
```

---

## ⚠️ Difference Between `=` and `==`

Sir specifically explained this difference.

| Operator | Name | Purpose |
|---|---|---|
| `=` | Assignment operator | Assigns a value |
| `==` | Equality operator | Compares values for equality |

```java
int amount = 20;

System.out.println(amount == 20);
```

### Output

```text
true
```

💡 For reference types, `==` compares references. Use `.equals()` when comparing String contents.

---

# 🟢 8. byte Data Type

### 📖 Definition

`byte` is an **8-bit signed integer data type** used to store small whole numbers.

| Property | Value |
|---|---|
| Size | 1 byte |
| Bits | 8 bits |
| Minimum value | -128 |
| Maximum value | 127 |
| Default field value | 0 |

### 💻 Sir's Program

```java
class DataTypes
{
    public static void main(String[] args)
    {
        byte amount = 20;

        System.out.println(amount);
    }
}
```

### Output

```text
20
```

---

## 🔢 9. How is the Range of byte Calculated?

Sir explained the mathematical calculation behind the range.

### Remember

**1 Byte = 8 Bits**

Each bit can represent either `0` or `1`.

Total possible combinations:

\[
2^8 = 256
\]

For a signed integer with \(n\) bits:

\[
\text{Minimum}=-2^{n-1}
\]

\[
\text{Maximum}=2^{n-1}-1
\]

### Calculation for byte

\[
\text{Minimum}=-2^{8-1}=-128
\]

\[
\text{Maximum}=2^{8-1}-1=127
\]

### 🎨 Range Distribution

| Negative Values | Zero | Positive Values |
|---|---|---|
| -128 to -1 | 0 | 1 to 127 |
| 128 values | 1 value | 127 values |

**Total = 128 + 1 + 127 = 256 values**

### ❓ Why is the maximum 127 instead of 128?

Because zero also occupies one of the available combinations in the two's complement representation.

---

# 🔴 10. What Happens When byte Exceeds Its Range?

Sir changed the value from `20` to `220`.

```java
class DataTypes
{
    public static void main(String[] args)
    {
        byte amount = 220;

        System.out.println(amount);
    }
}
```

### ❌ Compilation Error

```text
error: incompatible types:
possible lossy conversion from int to byte
```

### Why?

- `220` is an integer literal of type `int`.
- The maximum value of `byte` is `127`.
- Java cannot directly assign this out-of-range literal to a byte.

### Practice Examples

| Declaration | Result |
|---|---|
| `byte a = 20;` | ✅ Valid |
| `byte a = 100;` | ✅ Valid |
| `byte a = 127;` | ✅ Valid |
| `byte a = 128;` | ❌ Compilation error |
| `byte a = -128;` | ✅ Valid |
| `byte a = -129;` | ❌ Compilation error |
| `byte a = 220;` | ❌ Compilation error |

---

# 🧠 11. When Should We Use byte Instead of int?

This was one of the most important discussions in today's class.

### 🧑‍🏫 Sir's Question

How many of you have actually used `byte` in your programs?

Most students generally use `int`.

### Why?

For ordinary mathematical calculations, Java promotes `byte` and `short` operands to `int`.

However, when storing a large amount of small numerical data, using `byte` arrays can save significant memory.

## Real-World Example — Storing Millions of Values

Suppose we want to store **1 crore (10 million) small numbers**.

All values are between -100 and 100.

### Using int Array

```java
int[] numbers = new int[10000000];
```

\[
10,000,000 \times 4 = 40,000,000\text{ bytes}
\]

Approximately **40 MB**.

### Using byte Array

```java
byte[] numbers = new byte[10000000];
```

\[
10,000,000 \times 1 = 10,000,000\text{ bytes}
\]

Approximately **10 MB**.

### 📊 Memory Comparison

| Data Type | Memory for 1 Crore Elements |
|---|---:|
| 🟢 byte | 10 MB |
| 🔵 short | 20 MB |
| 🟣 int | 40 MB |
| 🟠 long | 80 MB |

*Approximate element storage, excluding array headers and alignment.*

### Memory Savings

\[
40-10=30\text{ MB}
\]

**75% memory saved compared with an int array.**

### Practical Uses of byte

- Image processing
- File handling
- Network data
- Binary data
- Large arrays of small numbers

---

# ⚡ 12. Automatic Promotion of byte to int

💡 **Additional Explanation based on Sir's discussion**

Consider:

```java
byte a = 10;
byte b = 20;

byte result = a + b;
```

❌ Compilation error.

Even though `30` is within the byte range, Java promotes the operands to `int` during arithmetic.

```mermaid
flowchart TD
    A["byte a = 10"] --> C["Promoted to int"]
    B["byte b = 20"] --> D["Promoted to int"]
    C --> E["10 + 20"]
    D --> E
    E --> F["int Result = 30"]

    style A fill:#A5D6A7,color:#000
    style B fill:#A5D6A7,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#90CAF9,color:#000
    style F fill:#FFCC80,color:#000
```

### ✅ Correct Program

```java
byte a = 10;
byte b = 20;

int result = a + b;

System.out.println(result);
```

### Output

```text
30
```

> 🎯 **Interview Point:** `byte + byte` produces an `int` result through binary numeric promotion.

---

# 🔵 13. short Data Type

`short` is a **16-bit signed integer data type**.

| Property | Value |
|---|---|
| Size | 2 bytes |
| Bits | 16 |
| Minimum | -32,768 |
| Maximum | 32,767 |
| Default field value | 0 |

### Range Calculation

\[
-2^{15}=-32768
\]

\[
2^{15}-1=32767
\]

### Example

```java
short amount = 220;

System.out.println(amount);
```

### Output

```text
220
```

Remember that `220` failed with `byte`, but works with `short` because its range is larger.

---

# 🟣 14. int and long Data Types

## A. int

`int` is a **32-bit signed integer data type** commonly used for general-purpose integer calculations.

```java
int salary = 50000;
int age = 22;
int quantity = 100;
```

## B. long

`long` is a **64-bit signed integer data type** used when values exceed the range of `int`.

```java
long population = 8000000000L;
```

### Difference

| Feature | int | long |
|---|---|---|
| Size | 4 bytes | 8 bytes |
| Bits | 32 | 64 |
| Range | -2³¹ to 2³¹−1 | -2⁶³ to 2⁶³−1 |
| Default field value | 0 | 0L |
| Literal suffix | None required | `L` |

💡 Prefer uppercase `L` because lowercase `l` looks similar to the digit `1`.

---

# 🟠 15. float and double Data Types

Both data types represent numbers containing decimal points.

## A. float

```java
float percentage = 85.5f;
```

## B. double

```java
double percentage = 85.5;
```

### 📊 float vs double

| Feature | float | double |
|---|---|---|
| Size | 4 bytes | 8 bytes |
| Bits | 32 | 64 |
| Precision | About 6–7 decimal digits | About 15–16 decimal digits |
| Suffix | `f` or `F` | `d` or `D` optional |
| Default field value | `0.0f` | `0.0d` |

### ❓ Why Do We Need f?

```java
float price = 99.99;
```

❌ Compilation error.

Java treats decimal literals as `double` by default.

### Correct

```java
float price = 99.99f;

double amount = 99.99;
```

💡 For exact financial calculations in backend applications, `BigDecimal` is usually preferred over `float` or `double`.

---

# 🟤 16. char Data Type

Sir introduced `char` while discussing the eight primitive data types.

💡 **Additional Explanation**

`char` is a **16-bit unsigned UTF-16 code unit**.

```java
char grade = 'A';

char symbol = '#';

char digit = '5';
```

### Important Points

- Uses single quotes.
- Occupies 2 bytes.
- Range is 0 to 65,535.
- Default field value is `'\u0000'`.

| Declaration | Result |
|---|---|
| `char ch = 'A';` | ✅ Valid |
| `char ch = '5';` | ✅ Valid |
| `char ch = 65;` | ✅ Represents A |
| `char ch = "A";` | ❌ Invalid |
| `char ch = 'AB';` | ❌ Invalid |

---

# 🩷 17. boolean Data Type

### 📖 Definition

`boolean` is a primitive data type that represents one of two logical values.

- `true`
- `false`

### Real-World Examples

```java
boolean isLoggedIn = true;

boolean isPaymentCompleted = false;

boolean isValid = true;

boolean isAvailable = false;
```

### 💻 Sir's Example

```java
class DataTypes
{
    static boolean status = true;

    public static void main(String[] args)
    {
        System.out.println(status);
    }
}
```

### Output

```text
true
```

Now remove the assigned value.

```java
class DataTypes
{
    static boolean status;

    public static void main(String[] args)
    {
        System.out.println(status);
    }
}
```

### Output

```text
false
```

### 😂 Classroom Moment

Sir initially saw the old output because the updated program had not been saved and recompiled properly.

This demonstrated the earlier lesson about executing old bytecode.

### ⚠️ Important Interview Point

```java
boolean status = null;
```

❌ Invalid.

Primitive `boolean` can contain only `true` or `false`.

💡 The wrapper class `Boolean` can hold a `null` reference.

---

# 🔥 18. Default Values of Data Types

Sir demonstrated how Java automatically provides default values to class-level fields.

### 💻 Complete Program

```java
class DefaultValues
{
    static byte a;
    static short b;
    static int c;
    static long d;
    static float e;
    static double f;
    static char g;
    static boolean h;
    static String name;

    public static void main(String[] args)
    {
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println((int) g);
        System.out.println(h);
        System.out.println(name);
    }
}
```

### Expected Output

```text
0
0
0
0
0.0
0.0
0
false
null
```

The character is converted to `int` so that its default numeric value is visible.

### ⭐ Default Values Cheat Sheet

| Data Type | Default Field Value |
|---|---|
| byte | `0` |
| short | `0` |
| int | `0` |
| long | `0L` |
| float | `0.0f` |
| double | `0.0d` |
| char | `'\u0000'` |
| boolean | `false` |
| String | `null` |
| Object reference | `null` |

---

# 🙋 19. Student Doubt — Why Don't Local Variables Get Default Values?

🔥 **One of the most important interview questions from today's lecture.**

A student asked why declaring a variable inside the main method produces a compilation error when printing it without initialization.

## 🔴 Case 1 — Local Variable

```java
class Demo
{
    public static void main(String[] args)
    {
        int amount;

        System.out.println(amount);
    }
}
```

### Compilation Error

```text
variable amount might not have been initialized
```

### Reason

A local variable must be definitely assigned before its value is read.

---

## 🟡 Case 2 — Declared but Never Used

```java
class Demo
{
    public static void main(String[] args)
    {
        int amount;
    }
}
```

✅ Compilation successful.

Why?

Because we declared the variable but never tried to read its value.

---

## 🟢 Case 3 — Static Variable

```java
class Demo
{
    static int amount;

    public static void main(String[] args)
    {
        System.out.println(amount);
    }
}
```

### Output

```text
0
```

Java automatically provides a default value to this field.

### 🎨 Internal Understanding

```mermaid
flowchart TD
    A["Variable Declared"] --> B{"Where is it declared?"}

    B -->|Inside Method| C["Local Variable"]
    B -->|Class Level| D["Field"]

    C --> E{"Assigned Before Reading?"}
    E -->|Yes| F["Use Assigned Value"]
    E -->|No| G["Compilation Error"]

    D --> H{"Explicit Initializer?"}
    H -->|Yes| I["Use Initialized Value"]
    H -->|No| J["Default Value Available"]

    style A fill:#90CAF9,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#CE93D8,color:#000
    style G fill:#EF9A9A,color:#000
    style F fill:#A5D6A7,color:#000
    style J fill:#A5D6A7,color:#000
```

### 📊 Local vs Static vs Instance Variables

| Feature | Local | Static | Instance |
|---|---|---|---|
| Declared | Inside method/block | Inside class with `static` | Inside class without `static` |
| Automatic default value | ❌ | ✅ | ✅ |
| Belongs to | Method/block scope | Class | Object |
| Object required for direct field access | — | ❌ | ✅ |
| Must assign before reading | ✅ | ❌ | ❌ |

---

# 🟠 20. Student Doubt — Accessing Non-Static Variables

A student removed `static` from a class-level variable.

```java
class Demo
{
    int amount;

    public static void main(String[] args)
    {
        System.out.println(amount);
    }
}
```

### ❌ Compilation Error

```text
non-static variable amount cannot be
referenced from a static context
```

### 🧑‍🏫 Sir's Explanation

A non-static variable belongs to an object.

To access it from the static main method, we need an object reference.

### 💡 Correct Program

```java
class Demo
{
    int amount;

    public static void main(String[] args)
    {
        Demo obj = new Demo();

        System.out.println(obj.amount);
    }
}
```

### Output

```text
0
```

Sir mentioned that objects and non-static members will be covered in detail during OOPs.

---

# 🔴 21. Student Doubt — Can We Use null as a Variable Name?

A student attempted to declare a variable using `null`.

```java
int null = 10;
```

❌ Compilation error.

### Reason

`null` cannot be used as an identifier.

💡 **Technical correction:** Sir referred to `null` as a reserved keyword. Technically, `null` is a **null literal** in Java. Similarly, `true` and `false` are boolean literals.

None of these can be used as identifiers.

| Declaration | Result |
|---|---|
| `int null = 10;` | ❌ |
| `int true = 10;` | ❌ |
| `int false = 10;` | ❌ |
| `int public = 10;` | ❌ |
| `int amount = 10;` | ✅ |

---

# 🎯 22. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | How many primitive data types are there? | 8 |
| 2 | What is the smallest integer data type? | byte |
| 3 | What is the range of byte? | -128 to 127 |
| 4 | What is the size of int? | 4 bytes |
| 5 | What is the size of char? | 2 bytes |
| 6 | What is the default integer literal type? | int |
| 7 | What is the default decimal literal type? | double |
| 8 | What is the result type of byte + byte? | int |
| 9 | What is the default value of a boolean field? | false |
| 10 | Can primitive boolean store null? | No |
| 11 | Do local variables receive automatic default values? | No |
| 12 | Can we declare a local variable without initializing it? | Yes, but assign it before reading. |
| 13 | Why use byte instead of int? | To save memory in suitable large arrays. |
| 14 | What is the default value of a String field? | null |
| 15 | Is String primitive? | No, it is a reference type. |
| 16 | Why use F with float? | Decimal literals are double by default. |
| 17 | What is the difference between `=` and `==`? | Assignment and equality comparison. |
| 18 | Can static methods directly access instance variables without an object? | No. |

---

# 💻 23. Practice Questions

## 🟢 Practice 1 — Predict Compilation Results

```java
byte a = 127;
byte b = 128;
short c = 32000;
short d = 40000;
int e = 500000;
long f = 8000000000L;
float g = 10.50;
double h = 10.50;
```

Identify which statements compile successfully.

## 🟢 Practice 2 — Default Values

Create a class containing all eight primitive data types as static fields.

- Do not initialize them.
- Print all their default values.
- Repeat the experiment using local variables.

## 🟡 Practice 3 — Predict the Output

```java
class Test
{
    static int amount;
    static boolean status;
    static double price;

    public static void main(String[] args)
    {
        System.out.println(amount);
        System.out.println(status);
        System.out.println(price);
    }
}
```

## 🟡 Practice 4 — Real-World Employee Program

Create an `EmployeeDetails` class using appropriate data types.

```text
Employee ID : 101
Employee Name : Afnan
Age : 22
Salary : 50000.50
Grade : A
Permanent Employee : true
```

## 🔴 Practice 5 — Interview Challenge

Explain why the following program fails.

```java
class Test
{
    public static void main(String[] args)
    {
        byte a = 50;
        byte b = 20;

        byte result = a + b;

        System.out.println(result);
    }
}
```

Try correcting it without changing the values of `a` and `b`.

---

# ⚡ 24. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| 🟢 byte | 1 byte |
| 🔵 short | 2 bytes |
| 🟣 int | 4 bytes |
| 🟠 long | 8 bytes |
| 🟡 float | 4 bytes |
| 🔴 double | 8 bytes |
| 🟤 char | 2 bytes |
| 🩷 boolean | true / false |
| Integer default field value | 0 |
| Decimal default field value | 0.0 |
| boolean default field value | false |
| Reference default field value | null |
| Local variables | Assign before reading |
| `byte + byte` | int |
| `=` | Assignment |
| `==` | Equality |
| `//` | Single-line comment |
| `L` | Long literal |
| `F` | Float literal |

### 🧠 Memory Trick

**Integer data types**

| byte | short | int | long |
|---:|---:|---:|---:|
| **1** | **2** | **4** | **8** |

**Decimal data types**

| float | double |
|---:|---:|
| **4** | **8** |

---

## 🧑‍🏫 Sir's Final Assignment and Advice

- Practise all eight primitive data types.
- Experiment with minimum and maximum values.
- Check the default values of different fields.
- Understand the difference between local and class-level variables.
- Keep your laptop and development environment ready before class.

Sir also explained that if one student wastes one minute in a classroom of 100 students, collectively **100 minutes of learning time** are lost.

> ⭐ **Most important takeaway:** Choose a data type according to the nature of the data, its required range, precision and memory requirements.

**✅ DAY 07 — COMPLETED**

---

[← Previous](05-Identifiers-JAR-Files-and-Decompiler-Day-06.md) · [Class index](README.md) · [Next →](07-Variables-Day-08.md)
