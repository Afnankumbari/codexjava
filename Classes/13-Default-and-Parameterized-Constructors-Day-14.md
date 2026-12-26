<a id="lesson-13"></a>

## 13 - Default and Parameterized Constructors - Day 14

[← Previous](12-Constructor-Basics-Day-13.md) · [Class index](README.md) · [Next →](14-Eclipse-Debugging-and-Constructors-Day-15.md)

**📖 How do constructors differ?**

A **no-argument constructor** takes no inputs. A **parameterized constructor** takes one or more inputs.

For an ordinary class, Java supplies a **default constructor** only when you declare no constructors.

**💡 Example** — If you declare only `User(String name)`, then `new User()` fails to compile. Add `User()` if you need that call.

# ☕ DAY 14 — Default Constructor & Parameterized Constructor

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java — Object-Oriented Programming

🎯 **Objective:** Understand default constructors, no-argument constructors, parameterized constructors, constructor overloading, object initialization and constructor selection.

> 📝 Based on your Day 14 lecture transcript. Programs are reconstructed from Sir's explanations. Exact video frames were unavailable for verification. Additional explanations and corrections are marked with 💡.

---

# 📚 1. Revision of Previous Class

Sir started the lecture by revising constructors and object creation.

| Concept | Meaning |
|---|---|
| **Class** | Blueprint of an object |
| **Object** | Instance of a class |
| **Instance variable** | Holds object-specific information |
| **Method** | Performs business operations |
| **Constructor** | Initializes the state of an object |
| **`new`** | Initiates object creation |
| **`this`** | Refers to the current object |

### 🧑‍🏫 Sir's Explanation

Whenever we develop an application, we usually deal with:

- **Data** — Represented through variables.
- **Business logic** — Implemented through methods.
- **Initialization** — Performed using constructors and field initializers.

---

# 🌳 2. What is the Object Class in Java?

Sir introduced the **Object class** before continuing with constructors.

### 📖 Interview Definition

The `Object` class is the root class of the Java class hierarchy. Every ordinary Java class directly or indirectly inherits from `java.lang.Object`.

### Example

```java
class Account
{
}
```

When an ordinary class does not explicitly extend another class, Java implicitly considers `Object` its superclass.

Conceptually:

```java
class Account extends Object
{
}
```

### 🎨 Class Hierarchy

```mermaid
flowchart TD
    A["java.lang.Object"] --> B["Account"]
    A --> C["Student"]
    A --> D["Employee"]
    A --> E["Product"]
    B --> F["SavingsAccount"]
    B --> G["CurrentAccount"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#FFCC80,color:#000
    style F fill:#80CBC4,color:#000
    style G fill:#80CBC4,color:#000
```

### Important Methods of Object Class

| Method | Purpose |
|---|---|
| `toString()` | Returns a String representation of an object |
| `equals()` | Tests object equality |
| `hashCode()` | Returns a hash code |
| `getClass()` | Returns runtime class information |
| `clone()` | Supports object copying under specific conditions |
| `wait()` | Supports thread coordination |
| `notify()` | Wakes one waiting thread |
| `notifyAll()` | Wakes all waiting threads |

Sir mentioned that these methods will be explained in upcoming sessions.

---

# 🙋 3. Student Doubt — What if a Class Already Has a Parent?

### ❓ Student Question

If class B inherits from class A, will class B still inherit from the Object class?

### 🧑‍🏫 Sir's Explanation

Yes. Sir explained this using a family hierarchy.

- Grandparent
- Parent
- Child

A child is indirectly related to the grandparent through the parent.

### Example

```java
class A
{
}

class B extends A
{
}
```

### Internal Hierarchy

```mermaid
flowchart TD
    A["Object Class • Grandparent"] --> B["Class A • Parent"]
    B --> C["Class B • Child"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
```

| Class | Relationship with Object |
|---|---|
| A | Directly inherits Object |
| B | Indirectly inherits Object |

### ⭐ Interview Point

Java does not support multiple inheritance through classes, but it supports multilevel inheritance.

---

# 🏦 4. Real-World Example — Account Creation

Sir continued with the banking application example.

Suppose a bank has thousands of account holders.

Every customer has:

- Account holder name
- Account balance
- Other account information

The structure remains common, but the data changes for every customer.

```java
class Account
{
    int amount;
    String name;
}
```

### Different Customers

| Customer | Amount |
|---|---:|
| Customer 1 | ₹200 |
| Customer 2 | ₹10,000 |
| Customer 3 | ₹2,000 |

```mermaid
flowchart TD
    A["🏦 Account Class"] --> B["Object 1"]
    A --> C["Object 2"]
    A --> D["Object 3"]

    B --> E["amount = 200"]
    C --> F["amount = 10000"]
    D --> G["amount = 2000"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#90CAF9,color:#000
    style E fill:#A5D6A7,color:#000
    style F fill:#FFE082,color:#000
    style G fill:#80CBC4,color:#000
```

To support different object initialization requirements, Java allows us to declare multiple constructors.

---

# 🔥 5. Types of Constructors in Java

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

| Constructor | Created By | Parameters |
|---|---|---|
| Default constructor | Compiler | Zero |
| Explicit no-argument constructor | Developer | Zero |
| Parameterized constructor | Developer | One or more |

---

# 🟢 6. Default Constructor

### 📖 Interview Definition

A **default constructor** is the constructor the compiler adds to an ordinary class when you write no constructors. It takes no arguments and calls the parent's no-argument constructor. That call must be allowed.

It accepts no arguments.

## 💻 Sir's Example

### 📄 Account.java

```java
package com.kodewala.constructor;

public class Account
{
    int amount;

    String name;
}
```

Notice that we have not written any constructor.

### 📄 Driver.java

```java
package com.kodewala.constructor;

public class Driver
{
    public static void main(String[] args)
    {
        Account acc = new Account();

        System.out.println(acc.amount);

        System.out.println(acc.name);
    }
}
```

### 🟢 Output

```text
0
null
```

### ❓ How Did This Program Compile Without a Constructor?

Because the compiler automatically provides a default constructor.

---

# 🧠 7. What Does the Compiler Do Behind the Scenes?

### Code Written by Developer

```java
public class Account
{
    int amount;

    String name;
}
```

### Conceptually Equivalent Code

```java
public class Account extends Object
{
    int amount;

    String name;

    public Account()
    {
        super();
    }
}
```

### Internal Working

```mermaid
flowchart TD
    A["Java Compiler"] --> B{"Any Constructor Declared?"}

    B -->|No| C["Provide Default Constructor"]
    B -->|Yes| D["Use Developer-Declared Constructors"]

    C --> E["Account Constructor"]
    E --> F["Call Object Constructor"]

    D --> G["No Automatic Default Constructor"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#CE93D8,color:#000
    style G fill:#FFCC80,color:#000
```

💡 **Technical clarification:** Instance fields receive their default values during object allocation. The compiler-generated default constructor itself does not need to explicitly assign `0` and `null`.

---

# 📊 8. Default Values During Object Creation

Consider:

```java
class Account
{
    int amount;
    String name;
    boolean status;
    double interestRate;
}
```

```java
Account acc = new Account();
```

### Initial Object State

| Instance Variable | Default Value |
|---|---|
| `amount` | `0` |
| `name` | `null` |
| `status` | `false` |
| `interestRate` | `0.0` |

### 🧠 Memory Representation

```mermaid
flowchart LR
    subgraph STACK["🔵 Stack Memory"]
        A["acc Reference"]
    end

    subgraph HEAP["🟢 Heap Memory"]
        subgraph OBJ["Account Object"]
            B["amount = 0"]
            C["name = null"]
            D["status = false"]
            E["interestRate = 0.0"]
        end
    end

    A --> OBJ

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#E8F5E9,color:#000
    style OBJ fill:#C8E6C9,color:#000
```

---

# 🔵 9. No-Argument Constructor

### 📖 Interview Definition

A **no-argument constructor** is a constructor that does not accept any parameters.

A programmer can explicitly write a no-argument constructor to provide custom initialization.

### Example

```java
class Account
{
    int amount;
    String name;

    Account()
    {
        amount = 500;

        name = "Guest User";

        System.out.println("Account created");
    }
}
```

### Driver Class

```java
class Driver
{
    public static void main(String[] args)
    {
        Account acc = new Account();

        System.out.println(acc.amount);

        System.out.println(acc.name);
    }
}
```

### Output

```text
Account created
500
Guest User
```

### Important Understanding

We have explicitly provided the initial values.

Therefore, after construction:

- `amount` contains 500.
- `name` contains `"Guest User"`.

---

# 🟣 10. Parameterized Constructor

### 📖 Interview Definition

A **parameterized constructor** is a constructor that accepts one or more parameters to initialize an object using values supplied during object creation.

### Example

```java
class Account
{
    int amount;
    String name;

    Account(int _amount, String _name)
    {
        this.amount = _amount;

        this.name = _name;
    }
}
```

### Object Creation

```java
Account acc = new Account(2000, "Kodewala");
```

### Internal Assignment

```java
this.amount = 2000;

this.name = "Kodewala";
```

### 🎨 Internal Working

```mermaid
flowchart TD
    A["new Account with 2000 and Kodewala"] --> B["Parameterized Constructor"]

    B --> C["_amount = 2000"]
    B --> D["_name = Kodewala"]

    C --> E["this.amount = 2000"]
    D --> F["this.name = Kodewala"]

    E --> G["Initialized Account Object"]
    F --> G

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#FFE082,color:#000
    style G fill:#A5D6A7,color:#000
```

---

# 🚨 11. Most Important Constructor Rule

⭐⭐⭐ **Frequently asked in Java interviews.**

Sir repeatedly explained this concept.

> If the developer does not declare any constructor, the compiler provides a default constructor. Once the developer declares a constructor, the compiler does not automatically provide an additional default constructor.

Let's understand this through different scenarios.

---

## 🟢 Case 1 — No Constructor Declared

```java
class Account
{
    int amount;
    String name;
}
```

```java
Account acc = new Account();
```

✅ Compilation successful.

### Reason

Compiler provides a default constructor.

---

## 🔴 Case 2 — Only Parameterized Constructor Declared

```java
class Account
{
    int amount;

    Account(int amount)
    {
        this.amount = amount;
    }
}
```

```java
Account acc = new Account();
```

❌ Compilation error.

### Typical Eclipse Error

```text
The constructor Account() is undefined
```

### Why?

The class contains:

```java
Account(int amount)
```

But we are trying to call:

```java
Account()
```

There is no matching zero-argument constructor.

### ✅ Solution 1 — Pass Required Argument

```java
Account acc = new Account(2000);
```

### ✅ Solution 2 — Explicitly Add a No-Argument Constructor

```java
class Account
{
    int amount;

    Account()
    {
    }

    Account(int amount)
    {
        this.amount = amount;
    }
}
```

Now both statements are valid.

```java
Account acc1 = new Account();

Account acc2 = new Account(2000);
```

---

## 🔴 Case 3 — Only No-Argument Constructor Declared

```java
class Account
{
    Account()
    {
    }
}
```

```java
Account acc = new Account(2000);
```

❌ Compilation error.

There is no constructor accepting an integer argument.

---

## 🟢 Case 4 — Both Constructors Declared

```java
class Account
{
    int amount;

    Account()
    {
    }

    Account(int amount)
    {
        this.amount = amount;
    }
}
```

```java
Account acc1 = new Account();

Account acc2 = new Account(2000);
```

✅ Both statements compile successfully.

---

# 📊 12. Constructor Selection Cheat Sheet

| Constructors Declared | `new Account()` | `new Account(100)` |
|---|---|---|
| No constructor declared | ✅ | ❌ |
| `Account()` | ✅ | ❌ |
| `Account(int amount)` | ❌ | ✅ |
| Both constructors | ✅ | ✅ |

### ⭐ Golden Rule

Java must find an accessible constructor whose parameter list is compatible with the arguments supplied during object creation.

---

# 🔥 13. Sir's Main Program — Multiple Constructors

Sir demonstrated how to create two objects using different constructors.

## 📄 Account.java

```java
package com.kodewala.constructor;

public class Account
{
    int amount;

    String name;

    public Account()
    {
    }

    public Account(int _amount, String _name)
    {
        this.amount = _amount;

        this.name = _name;
    }
}
```

## 📄 Driver.java

```java
package com.kodewala.constructor;

public class Driver
{
    public static void main(String[] args)
    {
        Account acc = new Account();

        System.out.println(acc.amount);
        System.out.println(acc.name);

        Account acc1 = new Account(2000, "Kodewala");

        System.out.println(acc1.amount);
        System.out.println(acc1.name);
    }
}
```

### 🟢 Expected Output

```text
0
null
2000
Kodewala
```

---

# 🔍 14. Complete Execution Flow

## Step 1 — JVM Starts main()

```java
public static void main(String[] args)
```

Program execution begins.

## Step 2 — First Object Creation

```java
Account acc = new Account();
```

Java uses the constructor accepting zero arguments.

```java
public Account()
{
}
```

No custom field assignments occur.

Therefore:

```java
amount = 0;
name = null;
```

## Step 3 — Print First Object

```java
System.out.println(acc.amount);
System.out.println(acc.name);
```

Output:

```text
0
null
```

## Step 4 — Second Object Creation

```java
Account acc1 = new Account(2000, "Kodewala");
```

Java uses the constructor accepting:

- First parameter → `int`
- Second parameter → `String`

```java
public Account(int _amount, String _name)
{
    this.amount = _amount;

    this.name = _name;
}
```

## Step 5 — Initialize Second Object

```java
this.amount = 2000;

this.name = "Kodewala";
```

## Step 6 — Print Second Object

```java
System.out.println(acc1.amount);
System.out.println(acc1.name);
```

Output:

```text
2000
Kodewala
```

---

# 🎨 15. Constructor Execution Diagram

```mermaid
flowchart TD
    A["🚀 Driver.main Starts"] --> B["new Account without arguments"]
    B --> C["Account No-Argument Constructor"]
    C --> D["Object 1"]
    D --> E["amount = 0"]
    D --> F["name = null"]

    E --> G["Print First Object"]
    F --> G

    G --> H["new Account with 2000 and Kodewala"]
    H --> I["Account Parameterized Constructor"]

    I --> J["this.amount = 2000"]
    I --> K["this.name = Kodewala"]

    J --> L["Object 2 Initialized"]
    K --> L

    L --> M["Print Second Object"]
    M --> N["Program Ends"]

    style A fill:#90CAF9,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#FFCC80,color:#000
    style I fill:#CE93D8,color:#000
    style L fill:#A5D6A7,color:#000
    style N fill:#80CBC4,color:#000
```

---

# 🧠 16. Stack and Heap Memory Representation

```java
Account acc = new Account();

Account acc1 = new Account(2000, "Kodewala");
```

```mermaid
flowchart LR
    subgraph STACK["🔵 Stack Memory"]
        subgraph MAIN["Driver.main Frame"]
            A["acc Reference"]
            B["acc1 Reference"]
        end
    end

    subgraph HEAP["🟢 Heap Memory"]
        subgraph OBJ1["Account Object 1"]
            C["amount = 0"]
            D["name = null"]
        end

        subgraph OBJ2["Account Object 2"]
            E["amount = 2000"]
            F["name Reference"]
        end

        G["String Object • Kodewala"]
        F --> G
    end

    A --> OBJ1
    B --> OBJ2

    style STACK fill:#BBDEFB,color:#000
    style MAIN fill:#E3F2FD,color:#000
    style HEAP fill:#E8F5E9,color:#000
    style OBJ1 fill:#FFE082,color:#000
    style OBJ2 fill:#A5D6A7,color:#000
    style G fill:#CE93D8,color:#000
```

### 🧪 Complete Dry Run

| Execution Step | acc.amount | acc.name | acc1.amount | acc1.name |
|---|---:|---|---:|---|
| First object created | 0 | null | — | — |
| First object printed | 0 | null | — | — |
| Second object allocated | 0 | null | 0 | null |
| Amount initialized | 0 | null | 2000 | null |
| Name initialized | 0 | null | 2000 | Kodewala |

### 🧑‍🏫 Sir's Question

After creating the second object, what will happen if we print:

```java
System.out.println(acc.name);
```

### Answer

```text
null
```

### Why?

Because `acc` and `acc1` refer to two different objects.

Every object maintains its own copy of instance variables.

---

# ⭐ 17. Constructor Overloading

Sir demonstrated constructor overloading by creating multiple constructors inside the same class.

### 📖 Interview Definition

**Constructor overloading** is the process of defining multiple constructors within the same class using different parameter lists to provide different ways of initializing objects.

### Example

```java
class Account
{
    int amount;
    String name;

    Account()
    {
    }

    Account(int amount)
    {
        this.amount = amount;
    }

    Account(int amount, String name)
    {
        this.amount = amount;
        this.name = name;
    }
}
```

### Object Creation

```java
Account a1 = new Account();

Account a2 = new Account(500);

Account a3 = new Account(2000, "Afnan");
```

### Result

| Object | Constructor Called | amount | name |
|---|---|---:|---|
| a1 | `Account()` | 0 | null |
| a2 | `Account(int)` | 500 | null |
| a3 | `Account(int, String)` | 2000 | Afnan |

### 🎨 Constructor Selection

```mermaid
flowchart TD
    A["Object Creation"] --> B{"Arguments Supplied?"}

    B -->|Zero| C["Account()"]
    B -->|One int| D["Account(int)"]
    B -->|int and String| E["Account(int, String)"]

    C --> F["0, null"]
    D --> G["500, null"]
    E --> H["2000, Afnan"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#80CBC4,color:#000
    style E fill:#A5D6A7,color:#000
```

---

# 🔥 18. Does the Order of Constructor Arguments Matter?

### ❓ Sir's Question

Suppose we have the following constructor:

```java
Account(int amount, String name)
{
    this.amount = amount;
    this.name = name;
}
```

### ✅ Correct

```java
Account acc = new Account(2000, "Afnan");
```

### ❌ Incorrect

```java
Account acc = new Account("Afnan", 2000);
```

### Why?

The declared constructor expects:

```java
(int, String)
```

But we supplied:

```java
(String, int)
```

Java cannot find a matching constructor.

### Solution

Provide another constructor accepting the reversed parameter types.

```java
Account(String name, int amount)
{
    this.name = name;
    this.amount = amount;
}
```

Now both object creation statements are valid.

---

## Rules of Constructor Overloading

| Difference | Overloading Possible? |
|---|---|
| Different number of parameters | ✅ Yes |
| Different parameter types | ✅ Yes |
| Different order of different parameter types | ✅ Yes |
| Only different parameter names | ❌ No |
| Only different access modifiers | ❌ No |

### ❌ Invalid Overloading

```java
Account(int amount)
{
}
```

```java
Account(int balance)
{
}
```

Both constructors have the same parameter type.

```java
Account(int)
```

Therefore, Java considers them duplicate constructors.

---

# 🙋 19. Student Doubt — What Does `this` Represent?

### ❓ Student Question

Sir, what is the purpose of `this.amount` and `this.name`?

### 🧑‍🏫 Sir's Answer

`this` represents the current object being initialized.

```java
class Account
{
    int amount;
    String name;

    Account(int _amount, String _name)
    {
        this.amount = _amount;

        this.name = _name;
    }
}
```

| Expression | Meaning |
|---|---|
| `this.amount` | Current object's instance variable |
| `_amount` | Constructor parameter |
| `this.name` | Current object's name field |
| `_name` | Constructor parameter |

### Why Did Sir Use Underscore?

Sir used underscore-prefixed parameters so beginners could easily distinguish parameters from instance variables.

Both approaches are valid.

### Sir's Style

```java
Account(int _amount)
{
    this.amount = _amount;
}
```

### Common Professional Style

```java
Account(int amount)
{
    this.amount = amount;
}
```

---

# 🔐 20. Access Modifiers with Constructors

Sir also revised access modifiers from Day 11.

Constructors can have access modifiers.

| Modifier | Accessibility |
|---|---|
| `private` | Within the declaring class and associated nested types |
| Default | Same package |
| `protected` | Same package and permitted subclass construction |
| `public` | Accessible across packages when the class is accessible |

### Example

```java
class Account
{
    private Account()
    {
        System.out.println("Account created");
    }
}
```

Now an unrelated class cannot directly create the object.

```java
class Driver
{
    public static void main(String[] args)
    {
        Account acc = new Account();
    }
}
```

### Compilation Error

```text
Account() has private access in Account
```

💡 Private constructors are useful for controlling object creation. You will encounter them later in design patterns and utility classes.

---

# 🛒 21. Sir's Classroom Assignment — Product Management

🔥 **This was the main practical assignment of today's lecture.**

Sir gave students about 10 minutes to complete the program and then checked students' code individually.

## 📋 Requirements

Create a product containing four attributes:

- Product name
- Price
- Description
- Quantity

The application should allow another class to create products in three different ways.

| Scenario | Required Inputs |
|---|---|
| Scenario 1 | Product name, price, description and quantity |
| Scenario 2 | Product name and description |
| Scenario 3 | Without any input |

### Additional Instructions

- Use meaningful class names.
- Follow Java naming conventions.
- Create three constructors.
- Create three objects.
- Initialize the appropriate variables.
- Print the values of each object.
- Maintain separate classes for product data and execution.

---

# 💻 22. Complete Solution — Product Constructor Overloading

💡 **Solution based on Sir's classroom requirements.**

## 📄 File 1 — Product.java

```java
package com.kodewala.constructor;

public class Product
{
    String productName;

    double price;

    String description;

    int quantity;

    // Constructor 1 : All attributes

    public Product(String _productName,
                   double _price,
                   String _description,
                   int _quantity)
    {
        this.productName = _productName;

        this.price = _price;

        this.description = _description;

        this.quantity = _quantity;
    }

    // Constructor 2 : Name and description

    public Product(String _productName,
                   String _description)
    {
        this.productName = _productName;

        this.description = _description;
    }

    // Constructor 3 : No arguments

    public Product()
    {
    }

    public void displayProduct()
    {
        System.out.println("Product Name: " + productName);

        System.out.println("Price: " + price);

        System.out.println("Description: " + description);

        System.out.println("Quantity: " + quantity);

        System.out.println("----------------------");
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
        Product product1 = new Product(
                "Laptop",
                55000,
                "Dell Gaming Laptop",
                2);

        Product product2 = new Product(
                "Mobile",
                "Samsung Smartphone");

        Product product3 = new Product();

        product1.displayProduct();

        product2.displayProduct();

        product3.displayProduct();
    }
}
```

### 🟢 Expected Output

```text
Product Name: Laptop
Price: 55000.0
Description: Dell Gaming Laptop
Quantity: 2
----------------------
Product Name: Mobile
Price: 0.0
Description: Samsung Smartphone
Quantity: 0
----------------------
Product Name: null
Price: 0.0
Description: null
Quantity: 0
----------------------
```

---

# 🧪 23. Product Program — Complete Dry Run

## 🟢 Object 1 — All Attributes

```java
Product product1 = new Product(
        "Laptop",
        55000,
        "Dell Gaming Laptop",
        2);
```

### Constructor Selected

```java
Product(String, double, String, int)
```

| Variable | Value |
|---|---|
| productName | Laptop |
| price | 55000.0 |
| description | Dell Gaming Laptop |
| quantity | 2 |

All four instance variables are explicitly initialized.

---

## 🔵 Object 2 — Two Attributes

```java
Product product2 = new Product(
        "Mobile",
        "Samsung Smartphone");
```

### Constructor Selected

```java
Product(String, String)
```

| Variable | Value |
|---|---|
| productName | Mobile |
| price | 0.0 |
| description | Samsung Smartphone |
| quantity | 0 |

Only two fields are explicitly initialized.

The remaining fields retain their default values.

---

## 🟣 Object 3 — No Attributes

```java
Product product3 = new Product();
```

### Constructor Selected

```java
Product()
```

| Variable | Value |
|---|---|
| productName | null |
| price | 0.0 |
| description | null |
| quantity | 0 |

The empty no-argument constructor performs no custom assignments.

---

# 🎨 24. Product Program — Internal Working

```mermaid
flowchart TD
    A["Driver.main"] --> B["Create product1"]
    A --> C["Create product2"]
    A --> D["Create product3"]

    B --> E["Four-Argument Constructor"]
    C --> F["Two-Argument Constructor"]
    D --> G["No-Argument Constructor"]

    E --> H["Laptop • 55000 • Dell Gaming Laptop • 2"]
    F --> I["Mobile • 0.0 • Samsung Smartphone • 0"]
    G --> J["null • 0.0 • null • 0"]

    H --> K["displayProduct"]
    I --> K
    J --> K

    style A fill:#90CAF9,color:#000
    style E fill:#A5D6A7,color:#000
    style F fill:#FFE082,color:#000
    style G fill:#CE93D8,color:#000
    style H fill:#C8E6C9,color:#000
    style I fill:#FFF9C4,color:#000
    style J fill:#E1BEE7,color:#000
    style K fill:#80CBC4,color:#000
```

---

# 🧠 25. Product Program — Memory Diagram

```mermaid
flowchart LR
    subgraph STACK["🔵 Stack Memory"]
        A["product1 Reference"]
        B["product2 Reference"]
        C["product3 Reference"]
    end

    subgraph HEAP["🟢 Heap Memory"]

        subgraph P1["Product Object 1"]
            D["productName = Laptop"]
            E["price = 55000"]
            F["description = Dell Gaming Laptop"]
            G["quantity = 2"]
        end

        subgraph P2["Product Object 2"]
            H["productName = Mobile"]
            I["price = 0.0"]
            J["description = Samsung Smartphone"]
            K["quantity = 0"]
        end

        subgraph P3["Product Object 3"]
            L["productName = null"]
            M["price = 0.0"]
            N["description = null"]
            O["quantity = 0"]
        end
    end

    A --> P1
    B --> P2
    C --> P3

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#F1F8E9,color:#000
    style P1 fill:#A5D6A7,color:#000
    style P2 fill:#FFE082,color:#000
    style P3 fill:#CE93D8,color:#000
```

### Important Observations

| Property | Count |
|---|---:|
| Product classes | 1 |
| Constructor declarations | 3 |
| Objects created | 3 |
| Product constructor invocations | 3 |
| Instance fields per object | 4 |
| Total instance field slots | 12 |
| Product reference variables in main | 3 |

String values are shown directly to simplify the memory diagram.

---

# 🐞 26. How to Debug This Program in Eclipse

Apply breakpoints inside all three constructors.

### Breakpoint 1

```java
this.productName = _productName;
```

Inside the four-argument constructor.

### Breakpoint 2

```java
this.productName = _productName;
```

Inside the two-argument constructor.

### Breakpoint 3

Place a breakpoint on:

```java
Product product3 = new Product();
```

The empty constructor body may not have a suitable executable statement for a line breakpoint.

### Debugging Steps

1. Right-click `Driver.java`.
2. Select **Debug As → Java Application**.
3. Press `F5` to enter a constructor.
4. Expand `this` in the Variables view.
5. Observe default field values.
6. Press `F6` and observe each assignment.
7. Press `F7` to return to the caller.
8. Press `F8` to continue to the next breakpoint.

### What Should You Observe?

- Which constructor executes for each object?
- Why does the second object's price remain `0.0`?
- Why does the third object's name remain `null`?
- Does creating `product3` change the values of `product1`?
- How does `this` change between constructor invocations?

---

# 📊 27. Default vs No-Argument vs Parameterized Constructor

⭐⭐⭐ **Important Interview Comparison**

| Feature | Default Constructor | Explicit No-Argument Constructor | Parameterized Constructor |
|---|---|---|---|
| Created by | Compiler | Developer | Developer |
| Parameters | Zero | Zero | One or more |
| Custom initialization | No explicit custom body | Possible | Possible |
| Automatically provided | ✅ | ❌ | ❌ |
| Can contain developer-written logic | ❌ | ✅ | ✅ |
| Example | Implicit `Account()` | Explicit `Account()` | `Account(int amount)` |
| Available when another constructor is declared | ❌ Automatically | ✅ If written | ✅ If written |

### ⚠️ Common Interview Mistake

```java
class Account
{
    Account()
    {
    }
}
```

Many beginners call this a default constructor.

Technically, this is a **developer-defined no-argument constructor** because it was explicitly written.

---

# 🚨 28. Common Constructor Mistakes

## ❌ Mistake 1 — Adding a Return Type

```java
class Account
{
    void Account()
    {
        System.out.println("Hello");
    }
}
```

This is a method.

### ✅ Correct

```java
Account()
{
    System.out.println("Hello");
}
```

---

## ❌ Mistake 2 — Forgetting the No-Argument Constructor

```java
class Account
{
    Account(int amount)
    {
    }
}
```

```java
Account obj = new Account();
```

Compilation fails because the required no-argument constructor does not exist.

---

## ❌ Mistake 3 — Incorrect Argument Order

```java
Account(int amount, String name)
{
}
```

```java
new Account("Afnan", 100);
```

Incorrect argument order.

### ✅ Correct

```java
new Account(100, "Afnan");
```

---

## ❌ Mistake 4 — Incorrect Assignment

```java
Account(int amount)
{
    amount = amount;
}
```

The parameter is assigned to itself.

### ✅ Correct

```java
Account(int amount)
{
    this.amount = amount;
}
```

---

## ❌ Mistake 5 — Assuming All Constructors Execute

```java
class Test
{
    Test()
    {
        System.out.println("No argument");
    }

    Test(int a)
    {
        System.out.println("Parameterized");
    }
}
```

```java
Test obj = new Test(100);
```

### Output

```text
Parameterized
```

Only the matching `Test(int)` constructor is directly selected.

The other constructor does not automatically execute. Additional constructor calls can happen through constructor chaining, which will be discussed in upcoming classes.

---

# 🎯 29. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What is a default constructor? | A constructor automatically provided when no constructor is declared. |
| 2 | Who provides the default constructor? | Java compiler. |
| 3 | What is a no-argument constructor? | A constructor accepting zero arguments. |
| 4 | What is a parameterized constructor? | A constructor accepting one or more parameters. |
| 5 | Does the compiler always provide a default constructor? | No. |
| 6 | What happens if the developer writes a parameterized constructor? | No automatic default constructor is provided. |
| 7 | Can we declare multiple constructors? | Yes. |
| 8 | What is constructor overloading? | Multiple constructors with different parameter lists. |
| 9 | Can we overload constructors by changing parameter names? | No. |
| 10 | Does parameter order matter? | Yes, different type sequences can select different constructors. |
| 11 | Can constructors be private? | Yes. |
| 12 | Can constructors be static? | No. |
| 13 | Can constructors be inherited? | No. |
| 14 | Can constructors be overridden? | No. |
| 15 | What is the parent class of ordinary Java classes? | `java.lang.Object`, directly or indirectly. |
| 16 | What does `this` represent? | The current object. |
| 17 | When is constructor overload selection performed? | At compile time. |
| 18 | Can a class contain no explicitly written constructor? | Yes. |
| 19 | Does every object have its own instance variables? | Yes. |
| 20 | Can two objects have identical field values? | Yes, while maintaining separate identities. |

---

# 📝 30. Practice Programs for You

## 🟢 Practice 1 — Student Management

Create a `Student` class containing:

- Name
- Roll number
- College
- Branch

Create three constructors:

```java
Student()

Student(String name)

Student(String name, int rollNumber,
        String college, String branch)
```

Create three objects and print their respective values.

---

## 🟢 Practice 2 — Employee Management

Create an Employee class with:

```java
int employeeId;
String employeeName;
double salary;
String department;
```

Support object creation with:

- No information.
- Employee name and ID.
- All four attributes.

---

## 🟡 Practice 3 — Predict the Output

```java
class Test
{
    int amount;

    Test()
    {
        amount = 100;
    }

    Test(int amount)
    {
        this.amount = amount;
    }

    public static void main(String[] args)
    {
        Test t1 = new Test();

        Test t2 = new Test(500);

        System.out.println(t1.amount);

        System.out.println(t2.amount);
    }
}
```

<details>
<summary>💡 Show Answer</summary>

```text
100
500
```

`t1` uses the no-argument constructor.

`t2` uses the parameterized constructor.

</details>

---

## 🟠 Practice 4 — Find the Compilation Error

```java
class Demo
{
    Demo(int a)
    {
        System.out.println(a);
    }

    public static void main(String[] args)
    {
        Demo d = new Demo();
    }
}
```

<details>
<summary>💡 Show Answer</summary>

The class contains only:

```java
Demo(int a)
```

The compiler does not provide a default constructor.

Either declare `Demo()` explicitly or pass an integer.

```java
Demo d = new Demo(100);
```

</details>

---

## 🔴 Practice 5 — Institute Signup Application

This is particularly useful for your existing `com.kodewala.constructor` practice.

### Requirement

Create three classes:

- `User`
- `Signup`
- `Driver`

### User Attributes

```java
String name;
String plan;
String country;
```

### Constructor Requirements

| Constructor | Purpose |
|---|---|
| `User()` | Create a guest user |
| `User(String name)` | Create a registered free user |
| `User(String name, String plan, String country)` | Create a fully customized user |

### Object Creation

```java
User user1 = new User();

User user2 = new User("Afnan");

User user3 = new User("Rahul", "Premium", "US");
```

### Expected Output

```text
Welcome to Institute!

Name: guest_user101
Plan: Free
Country: IN

Name: Afnan
Plan: Free
Country: IN

Name: Rahul
Plan: Premium
Country: US
```

Try implementing this without constructor chaining first. This will prepare you for the upcoming `this()` and `super()` concepts.

---

# 🧑‍🏫 31. Sir's Classroom Discussions and Advice

Sir spent a significant portion of today's class checking students' Product programs through screen sharing.

### What Sir Checked

- Meaningful class names.
- Proper constructor declarations.
- Correct parameter order.
- Appropriate variable data types.
- Initialization of instance variables.
- All three object creation scenarios.
- Separate execution and product classes.
- Printing the initialized values.
- Code readability and naming conventions.

### Important Advice

- Listen to the complete requirement before writing code.
- Avoid copying solutions blindly from AI.
- Write programs independently.
- Understand the difference between instance variables and constructor parameters.
- Maintain readable code for future developers.
- Practise regularly during the first two months.
- Keep your laptop, internet connection and power backup ready.
- Develop the confidence to share your screen and explain your code.

Sir also discussed the importance of communication skills during technical interviews.

---

# ⚡ 32. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| Root class | `java.lang.Object` |
| Constructor | Initializes object state |
| Default constructor | Compiler-provided |
| No-argument constructor | Zero parameters |
| Parameterized constructor | One or more parameters |
| Constructor name | Same as class |
| Constructor return type | None |
| Multiple constructors | Constructor overloading |
| Constructor selection | Compatible argument types and order |
| `this` | Current object |
| `this.amount` | Instance variable |
| `_amount` | Parameter in Sir's examples |
| Default int value | 0 |
| Default double value | 0.0 |
| Default String value | null |
| Default boolean value | false |
| Object location | Heap |
| Local reference variable | Method frame |
| Constructor inheritance | ❌ |
| Constructor overloading | ✅ |
| Constructor overriding | ❌ |

---

# 🏆 Entire Day 14 in One Diagram

```mermaid
flowchart TD
    A["☕ Java Class"] --> B["Inherits Object Directly or Indirectly"]
    A --> C{"Constructor Declared?"}

    C -->|No| D["Compiler Provides Default Constructor"]
    C -->|Yes| E["Developer-Defined Constructors"]

    E --> F["No-Argument Constructor"]
    E --> G["Parameterized Constructor"]

    F --> H["Initialize Without Arguments"]
    G --> I["Initialize Using Supplied Values"]

    D --> J["Object Creation"]
    H --> J
    I --> J

    J --> K["Independent Instance Variables"]
    K --> L["Object 1"]
    K --> M["Object 2"]
    K --> N["Object 3"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#A5D6A7,color:#000
    style E fill:#FFCC80,color:#000
    style F fill:#80CBC4,color:#000
    style G fill:#90CAF9,color:#000
    style J fill:#CE93D8,color:#000
    style K fill:#A5D6A7,color:#000
```

### ⭐ Three Golden Rules to Remember

1. **If you declare no constructor, the compiler provides a default constructor.**
2. **If you declare any constructor, the compiler does not add another default constructor automatically.**
3. **During object creation, Java selects the matching constructor based on the supplied arguments, and every object receives its own instance fields.**

**✅ DAY 14 — COMPLETED**

---

[← Previous](12-Constructor-Basics-Day-13.md) · [Class index](README.md) · [Next →](14-Eclipse-Debugging-and-Constructors-Day-15.md)
