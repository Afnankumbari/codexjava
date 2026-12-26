<a id="lesson-16"></a>

## 16 - Constructor Chaining Use Cases - Day 17

[← Previous](15-This-and-Super-Keywords-Day-16.md) · [Class index](README.md) · [Next →](17-Control-Flow-If-Else-If-and-Else-Day-18.md)

**📖 What is constructor chaining?**

Constructor chaining means one constructor calls another to set up the same object.

A constructor can directly call either `this(...)` or `super(...)`. A chain cannot return to a constructor already in that chain.

**💡 Example** — Let `User()` call `this("Guest")`. Put the shared setup in `User(String name)` so you write it once.

# ☕ DAY 17 — Java Constructor Chaining Use Cases

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java — OOPs, Constructor Chaining and Inheritance

🎯 **Objective:** Understand practical applications of `this()` and `super()` using Netflix signup and e-commerce product management examples.

> 📝 Based on your Day 17 lecture transcript. Programs are reconstructed from Sir's explanations. Exact video frames were unavailable for verification. Additional explanations are marked with 💡.

---

# 📚 1. Revision of Previous Class

Sir started the lecture by revising constructor chaining.

| Keyword | Purpose |
|---|---|
| `this` | Refers to the current object |
| `this()` | Calls another constructor of the same class |
| `super` | Accesses superclass members |
| `super()` | Calls the immediate parent class constructor |

### 📖 Constructor Chaining — Interview Definition

**Constructor chaining** means one constructor calls another to set up the same object. The other constructor can belong to the same class or its direct parent.

### Two Types of Constructor Chaining

```mermaid
flowchart TD
    A["Constructor Chaining"] --> B["Same Class"]
    A --> C["Parent Class"]

    B --> D["this()"]
    C --> E["super()"]

    D --> F["Reuse Initialization Logic"]
    E --> G["Initialize Parent Class Fields"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#FFCC80,color:#000
```

Today's class focused mainly on **why and where we use constructor chaining in real applications**.

---

# 🎬 2. Real-World Use Case of this() — Netflix Signup

Sir explained the practical purpose of `this()` using an OTT application.

### OTT — Over-The-Top

Examples:

- Netflix
- Amazon Prime Video
- JioHotstar

### 🧑‍🏫 Sir's Requirement

Suppose we are developing a streaming application similar to Netflix.

Whenever a customer signs up, the system needs to represent that customer using a Java object.

Every user has certain information.

| Attribute | Data Type | Example |
|---|---|---|
| name | String | Afnan |
| type | String | Paid User |
| country | String | IN |

However, every customer may not be interested in providing complete information during signup.

Some customers want to explore the application before registering.

### Two Possible Scenarios

| Guest User | Registered User |
|---|---|
| Provides minimum information | Provides complete information |
| System supplies default values | User supplies actual values |
| Limited access | Access according to subscription |
| Guest profile | Personalised profile |

*This is Sir's hypothetical OTT application example.*

---

# 🧩 3. Problem Without Constructor Chaining

Suppose we have only a parameterized constructor.

```java
class User
{
    String name;
    String type;
    String country;

    User(String _name, String _type, String _country)
    {
        this.name = _name;

        this.type = _type;

        this.country = _country;
    }
}
```

### Registered User

```java
User user1 = new User(
        "Afnan",
        "Paid_User",
        "IN");
```

✅ Works successfully.

### Guest User

```java
User user2 = new User();
```

❌ Compilation error.

```text
The constructor User() is undefined
```

### Why?

The application needs three values to initialize the User object, but the guest user has not supplied those values.

The developer has also declared a parameterized constructor, so the compiler does not provide a default constructor automatically.

### ✅ Solution

Create a no-argument constructor and use `this()` to supply predefined guest values to the parameterized constructor.

---

# 💻 4. Sir's Main Program — Netflix Signup Using this()

Sir divided the application into three classes.

| Class | Responsibility |
|---|---|
| `User` | Represents and initializes user information |
| `Signup` | Handles signup operations |
| `Driver` | Starts application execution |

---

## 📄 File 1 — User.java

```java
package com.kodewala.constructor;

/**
 * This class represents an OTT platform user.
 */

public class User
{
    String name;

    String type;

    String country;

    public User()
    {
        this("Guest_User101", "Guest_User", "IN");
    }

    public User(String _name,
                String _type,
                String _country)
    {
        this.name = _name;

        this.type = _type;

        this.country = _country;
    }

    public void displayUser()
    {
        System.out.println("Name: " + name);

        System.out.println("Type: " + type);

        System.out.println("Country: " + country);
    }
}
```

## 📄 File 2 — Signup.java

```java
package com.kodewala.constructor;

public class Signup
{
    public void doSignup()
    {
        User user = new User();

        user.displayUser();
    }
}
```

## 📄 File 3 — Driver.java

```java
package com.kodewala.constructor;

public class Driver
{
    public static void main(String[] args)
    {
        Signup signup = new Signup();

        signup.doSignup();
    }
}
```

### 🟢 Expected Output

```text
Name: Guest_User101
Type: Guest_User
Country: IN
```

The guest username and display method are illustrative additions to make the constructor behaviour visible.

---

# 🔍 5. Complete Line-by-Line Explanation

## Step 1 — Create Signup Object

```java
Signup signup = new Signup();
```

- `Signup` is a class.
- `signup` is a reference variable.
- `new Signup()` creates a Signup object.
- The compiler-provided default constructor executes because no constructor was explicitly declared in Signup.

## Step 2 — Call doSignup()

```java
signup.doSignup();
```

Control moves from the Driver class to the Signup class.

## Step 3 — Create User Object

```java
User user = new User();
```

Since no arguments are supplied, Java selects:

```java
public User()
```

## Step 4 — Constructor Chaining

```java
this("Guest_User101", "Guest_User", "IN");
```

This calls another constructor of the same class.

```java
public User(String _name,
            String _type,
            String _country)
```

## Step 5 — Initialize Instance Variables

```java
this.name = _name;

this.type = _type;

this.country = _country;
```

The current User object receives the supplied guest information.

## Step 6 — Display User Details

```java
user.displayUser();
```

The initialized information is displayed.

---

# 🚀 6. Complete Execution Flow — Netflix Signup

```mermaid
flowchart TD
    A["🚀 Driver.main"] --> B["Create Signup Object"]
    B --> C["signup.doSignup()"]
    C --> D["new User()"]

    D --> E["No-Argument Constructor"]

    E --> F["this with guest details"]

    F --> G["Parameterized Constructor"]

    G --> H["this.name = Guest_User101"]
    H --> I["this.type = Guest_User"]
    I --> J["this.country = IN"]

    J --> K["Return to No-Argument Constructor"]
    K --> L["User Object Initialized"]
    L --> M["displayUser()"]
    M --> N["Display Guest Details"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#80CBC4,color:#000
    style E fill:#FFCC80,color:#000
    style F fill:#CE93D8,color:#000
    style G fill:#A5D6A7,color:#000
    style N fill:#69F0AE,color:#000
```

---

# 🧪 7. Complete Dry Run

### Statement

```java
User user = new User();
```

### Initial Object State

| Instance Variable | Default Value |
|---|---|
| name | null |
| type | null |
| country | null |

### Constructor Invocation

```java
this("Guest_User101", "Guest_User", "IN");
```

### Parameter Mapping

| Constructor Parameter | Received Value |
|---|---|
| `_name` | Guest_User101 |
| `_type` | Guest_User |
| `_country` | IN |

### Changes During Initialization

| Execution Step | name | type | country |
|---|---|---|---|
| Object allocated | null | null | null |
| `this.name = _name` | Guest_User101 | null | null |
| `this.type = _type` | Guest_User101 | Guest_User | null |
| `this.country = _country` | Guest_User101 | Guest_User | IN |

### Important Observation

| Activity | Count |
|---|---:|
| User objects created | 1 |
| User constructors executed | 2 |
| User instance variables initialized | 3 |

> ⭐ Calling `this()` does not create another object. It invokes another constructor to initialize the same object.

---

# 🧠 8. Stack and Heap Memory Representation

### During Constructor Chaining

```mermaid
flowchart BT
    subgraph STACK["🔵 JVM Stack"]
        A["Driver.main Frame"]
        B["doSignup Frame"]
        C["User() Constructor Frame"]
        D["User(String, String, String) Frame"]

        A --> B
        B --> C
        C --> D
    end

    subgraph HEAP["🟢 Heap Memory"]
        E["Signup Object"]

        subgraph USER["User Object"]
            F["name = Guest_User101"]
            G["type = Guest_User"]
            H["country = IN"]
        end
    end

    A -.->|signup| E
    B -.->|this| E
    C -.->|this| USER
    D -.->|this| USER

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#E8F5E9,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#CE93D8,color:#000
    style USER fill:#A5D6A7,color:#000
```

### Important Points

- The Signup object and User object are separate objects.
- Both User constructors work on the same User object.
- Each constructor call has its own execution frame.
- After constructor execution completes, the User reference is assigned to `user`.
- The initialized object continues to exist while it remains reachable.

---

# 🎯 9. Why Companies Use this() — Business Understanding

Sir explained that users usually prefer applications requiring minimum information during registration.

Imagine two applications.

| Application A | Application B |
|---|---|
| Immediately asks for 20 details | Allows guest access |
| Lengthy registration process | Quick registration |
| User provides every detail | System provides initial defaults |
| Higher signup effort | Lower signup effort |

### Sir's Example

A customer starts using an OTT application as a guest.

The system may automatically assign:

```text
Name: Guest_User101
Type: Guest_User
Country: IN
```

The application could allow temporary access for 30 minutes and later request registration.

When the user provides complete details:

```java
User user = new User(
        "Afnan",
        "Paid_User",
        "IN");
```

The parameterized constructor can be used directly.

💡 The session timer, subscription verification and profile updates need separate business logic. Constructors only handle the initial object state in this demonstration.

### Advantages of this()

- Avoids duplicate initialization code.
- Supports multiple signup requirements.
- Provides default values.
- Improves maintainability.
- Centralizes initialization logic.

---

# 🙋 10. Student Doubt — Why Are Constructors Public?

A student asked why Sir had written `public` before the constructors.

```java
public User()
{
}
```

Sir removed `public` and demonstrated that object creation still worked within the same package.

```java
User()
{
}
```

### Why?

When no access modifier is specified, the constructor receives package-private access.

### Constructor Accessibility

| Constructor | Same Class | Same Package | Unrelated Class in Another Package |
|---|:---:|:---:|:---:|
| `private User()` | ✅ | ❌ | ❌ |
| `User()` | ✅ | ✅ | ❌ |
| `protected User()` | ✅ | ✅ | ❌ |
| `public User()` | ✅ | ✅ | ✅ |

The table assumes separate ordinary classes and an accessible User class.

### ❌ Example — Different Packages

```java
package com.kodewala.user;

public class User
{
    User()
    {
    }
}
```

```java
package com.kodewala.signup;

import com.kodewala.user.User;

public class Signup
{
    public void doSignup()
    {
        User user = new User();
    }
}
```

### Compilation Error

```text
The constructor User() is not visible
```

### ✅ Solution

```java
public User()
{
}
```

> ⭐ Making a class public does not automatically make its explicitly declared constructors public.

---

# 📝 11. Industry Coding Practice — Java Documentation

Sir explained that code written today may continue to be maintained for many years.

Future developers should understand why a class or method was created.

### Example

```java
/**
 * Represents a user of an OTT application.
 *
 * Stores the user's name, subscription type
 * and country information.
 */
public class User
{
}
```

### Method Documentation

```java
/**
 * Creates a guest user with default details.
 */
public void doSignup()
{
    User user = new User();
}
```

This style of documentation is called **Javadoc**.

### Advantages

- Improves code understanding.
- Helps new developers understand existing applications.
- Supports long-term maintenance.
- Provides documentation through IDE hover information.

Sir used the example of joining an existing company such as Uber, where a developer may need to understand code written years earlier.

---

# 🛒 12. Real-World Use Case of super() — E-Commerce Application

Sir moved to the second major example of today's lecture.

Suppose we are developing an e-commerce application similar to Amazon.

The application sells different categories of products:

- Electronic products.
- Clothing products.
- Food products.
- Home appliances.

Every product has some common attributes.

### Common Product Attributes

- Product name.
- Price.
- Product ID.

However, some attributes are specific to a particular category.

### Product Comparison

| Attribute | Electronic Product | Clothing Product | Food Product |
|---|:---:|:---:|:---:|
| Product name | ✅ | ✅ | ✅ |
| Price | ✅ | ✅ | ✅ |
| Product ID | ✅ | ✅ | ✅ |
| Warranty | ✅ | — | — |
| Clothing size | — | ✅ | — |
| Clothing colour | — | ✅ | — |
| Expiry date | — | — | ✅ |
| Storage instructions | — | — | ✅ |

### 🎨 Application Design

```mermaid
flowchart TD
    A["📦 Product"] --> B["ElectronicProduct"]
    A --> C["ClothingProduct"]
    A --> D["FoodProduct"]

    A --> E["Common Fields"]
    E --> F["name"]
    E --> G["price"]
    E --> H["productId"]

    B --> I["warranty"]
    C --> J["size and colour"]
    D --> K["expiry and storage"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#FFCC80,color:#000
    style I fill:#80CBC4,color:#000
```

### 🧑‍🏫 Sir's Funny Example

Suppose you order paneer butter masala.

Would you ask for its clothing size, colour or two-year warranty?

These attributes do not make sense for that category.

Therefore, common data should be maintained in a parent class, while category-specific information should be maintained in child classes.

---

# 💻 13. Sir's Second Program — Product Management Using super()

## 📄 File 1 — Product.java

```java
package com.kodewala.product;

public class Product
{
    String name;

    double price;

    String productId;

    public Product(String _name,
                   double _price,
                   String _productId)
    {
        this.name = _name;

        this.price = _price;

        this.productId = _productId;
    }
}
```

This is the **parent class** containing common product attributes.

---

## 📄 File 2 — ElectronicProduct.java

```java
package com.kodewala.product;

public class ElectronicProduct extends Product
{
    int warranty;

    public ElectronicProduct(String _name,
                             double _price,
                             String _productId,
                             int _warranty)
    {
        super(_name, _price, _productId);

        this.warranty = _warranty;
    }
}
```

This is the **child class** containing an additional electronic-specific attribute.

---

## 📄 File 3 — Driver.java

```java
package com.kodewala.product;

public class Driver
{
    public static void main(String[] args)
    {
        ElectronicProduct product =
                new ElectronicProduct(
                        "iPhone",
                        80000,
                        "P001",
                        2);

        System.out.println("Product: "
                + product.name);

        System.out.println("Price: "
                + product.price);

        System.out.println("Product ID: "
                + product.productId);

        System.out.println("Warranty: "
                + product.warranty + " Years");
    }
}
```

### 🟢 Expected Output

```text
Product: iPhone
Price: 80000.0
Product ID: P001
Warranty: 2 Years
```

---

# 🔍 14. Complete Line-by-Line Explanation

## Step 1 — Inheritance

```java
public class ElectronicProduct extends Product
```

`ElectronicProduct` is a child class of `Product`.

It inherits the accessible members of Product.

### Inherited Fields

```java
String name;

double price;

String productId;
```

### Own Field

```java
int warranty;
```

---

## Step 2 — Object Creation

```java
new ElectronicProduct("iPhone", 80000, "P001", 2);
```

Four arguments are supplied.

| Argument | Value |
|---|---|
| `_name` | iPhone |
| `_price` | 80000.0 |
| `_productId` | P001 |
| `_warranty` | 2 |

---

## Step 3 — Calling Parent Constructor

```java
super(_name, _price, _productId);
```

This invokes:

```java
Product(String _name,
        double _price,
        String _productId)
```

The common fields are initialized inside the parent constructor.

```java
this.name = _name;

this.price = _price;

this.productId = _productId;
```

---

## Step 4 — Return to Child Constructor

After completing the Product constructor, execution returns to the ElectronicProduct constructor.

```java
this.warranty = _warranty;
```

The child-specific field receives its value.

---

## Step 5 — Display Information

```java
System.out.println(product.name);
```

Although `name` was declared inside Product, it is available through the ElectronicProduct object because of inheritance and its accessibility.

---

# 🚀 15. Complete Constructor Execution Flow

```mermaid
flowchart TD
    A["🚀 Driver.main"] --> B["new ElectronicProduct"]
    B --> C["ElectronicProduct Constructor"]

    C --> D["super with name, price, productId"]

    D --> E["Product Constructor"]
    E --> F["Implicit super()"]
    F --> G["Object Constructor"]

    G --> H["Return to Product"]

    H --> I["Initialize name"]
    I --> J["Initialize price"]
    J --> K["Initialize productId"]

    K --> L["Return to ElectronicProduct"]

    L --> M["Initialize warranty"]

    M --> N["Object Initialization Complete"]

    N --> O["Display Product Details"]

    style A fill:#90CAF9,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#CE93D8,color:#000
    style E fill:#80CBC4,color:#000
    style G fill:#F48FB1,color:#000
    style M fill:#A5D6A7,color:#000
    style N fill:#69F0AE,color:#000
```

---

# 🧪 16. Product Constructor Dry Run

### Object Creation

```java
ElectronicProduct product =
        new ElectronicProduct(
                "iPhone", 80000, "P001", 2);
```

### Initial State

| Variable | Default Value |
|---|---|
| name | null |
| price | 0.0 |
| productId | null |
| warranty | 0 |

### Step-by-Step Initialization

| Execution Step | name | price | productId | warranty |
|---|---|---:|---|---:|
| Object allocation | null | 0.0 | null | 0 |
| Object constructor completes | null | 0.0 | null | 0 |
| Parent assigns name | iPhone | 0.0 | null | 0 |
| Parent assigns price | iPhone | 80000.0 | null | 0 |
| Parent assigns product ID | iPhone | 80000.0 | P001 | 0 |
| Child assigns warranty | iPhone | 80000.0 | P001 | 2 |

### Constructor Invocation Order

`ElectronicProduct()` → `Product()` → `Object()`

### Constructor Completion Order

`Object()` → `Product()` → `ElectronicProduct()`

Here, the constructor names represent their respective invocations with the required arguments.

---

# 🎨 17. Constructor Calling Sequence Diagram

```mermaid
sequenceDiagram
    participant D as Driver.main
    participant E as ElectronicProduct
    participant P as Product
    participant O as Object

    D->>E: Create electronic product
    activate E

    E->>P: super(name, price, productId)
    activate P

    P->>O: Implicit super()
    activate O

    O-->>P: Complete initialization
    deactivate O

    P->>P: Initialize common fields

    P-->>E: Return control
    deactivate P

    E->>E: Initialize warranty

    E-->>D: Construction complete
    deactivate E

    D->>D: Display product information
```

---

# 🧠 18. Stack and Heap Memory Representation

```mermaid
flowchart LR
    subgraph STACK["🔵 Stack Memory"]
        A["Driver.main"]
        B["product Reference"]
        A --> B
    end

    subgraph HEAP["🟢 Heap Memory"]

        subgraph OBJ["ElectronicProduct Object"]

            subgraph PARENT["Inherited Product Fields"]
                C["name = iPhone"]
                D["price = 80000"]
                E["productId = P001"]
            end

            subgraph CHILD["ElectronicProduct Fields"]
                F["warranty = 2"]
            end

        end

    end

    B --> OBJ

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#E8F5E9,color:#000
    style OBJ fill:#FFF9C4,color:#000
    style PARENT fill:#E1BEE7,color:#000
    style CHILD fill:#A5D6A7,color:#000
```

### Important Interview Observation

| Component | Count |
|---|---:|
| ElectronicProduct objects | 1 |
| Separate Product objects automatically created | 0 |
| Product constructor executions | 1 |
| ElectronicProduct constructor executions | 1 |
| Object constructor executions | 1 |
| Inherited instance fields | 3 |
| Child-specific instance fields | 1 |
| Total instance fields in the example | 4 |

💡 The parent constructor initializes the inherited portion of the same ElectronicProduct object.

---

# ⚠️ 19. What Happens If We Remove super()?

Consider the following parent class.

```java
class Product
{
    Product(String name, double price, String id)
    {
        System.out.println(name);
    }
}
```

### Child Class

```java
class ElectronicProduct extends Product
{
    int warranty;

    ElectronicProduct(int warranty)
    {
        this.warranty = warranty;
    }
}
```

### ❌ Compilation Error

```text
Implicit super constructor Product()
is undefined.

Must explicitly invoke another constructor.
```

### Why?

The compiler implicitly attempts to invoke:

```java
super();
```

But the Product class contains only:

```java
Product(String, double, String)
```

There is no matching no-argument constructor.

### ✅ Solution

```java
ElectronicProduct(String name,
                  double price,
                  String id,
                  int warranty)
{
    super(name, price, id);

    this.warranty = warranty;
}
```

### ⭐ Golden Rule

When the parent class contains only parameterized constructors, the child constructor chain must eventually explicitly invoke an accessible parent constructor with compatible arguments.

---

# 🙋 20. Student Doubt — Why Create Multiple Classes?

### ❓ Student Question

Sir, we created three classes:

- Product
- ElectronicProduct
- Driver

Can we write everything inside one or two classes?

### 🧑‍🏫 Sir's Explanation

Technically, we can put the code together.

However, the purpose of creating a common Product class is to reuse it across multiple product categories.

The Driver class is used to run the application.

The other two classes represent the actual product structure.

---

## ❌ Poor Design — Everything in One Class

```java
class Product
{
    String name;

    double price;

    String productId;

    int warranty;

    String size;

    String colour;

    String expiryDate;

    String storageInstructions;
}
```

### Problems

- Food products unnecessarily contain warranty.
- Electronic products unnecessarily contain food storage instructions.
- Every product contains unrelated attributes.
- The class becomes difficult to maintain.
- Adding new categories increases complexity.

---

## ✅ Improved Design — Separate Classes

```java
class Product
{
    String name;

    double price;

    String productId;
}
```

```java
class ElectronicProduct extends Product
{
    int warranty;
}
```

```java
class ClothingProduct extends Product
{
    String size;

    String colour;
}
```

```java
class FoodProduct extends Product
{
    String expiryDate;

    String storageInstructions;
}
```

### Advantages

- Code reusability.
- Reduced duplication.
- Better maintainability.
- Clear separation of responsibilities.
- Easier addition of new product categories.

This connects with the **Single Responsibility Principle** discussed on Day 10.

---

# ⚡ 21. Eclipse Shortcut — Generate Constructor Automatically

Sir demonstrated how to generate a constructor using Eclipse.

### Step 1 — Declare Instance Variables

```java
public class Product
{
    String name;

    double price;

    String productId;
}
```

### Step 2 — Generate Constructor

**Right-click inside class → Source → Generate Constructor using Fields**

### Step 3

- Select the required fields.
- Choose the appropriate access modifier.
- Click **Generate**.

### Generated Constructor

```java
public Product(String name,
               double price,
               String productId)
{
    super();

    this.name = name;

    this.price = price;

    this.productId = productId;
}
```

### Useful Eclipse Shortcuts

| Shortcut | Purpose |
|---|---|
| `Alt + Shift + S` | Open Source menu |
| `Ctrl + Shift + F` | Format code |
| `Ctrl + Shift + O` | Organize imports |
| `Ctrl + Space` | Code suggestions |
| `F3` | Open declaration |
| `F5` | Step Into |
| `F6` | Step Over |
| `F7` | Step Return |
| `F8` | Resume execution |

---

# 🐞 22. Practical Debugging Exercise

Use today's Product application.

### Apply Breakpoints

**Breakpoint 1 — Driver.java**

```java
ElectronicProduct product =
        new ElectronicProduct(
                "iPhone", 80000, "P001", 2);
```

**Breakpoint 2 — ElectronicProduct.java**

```java
super(_name, _price, _productId);
```

**Breakpoint 3 — Product.java**

```java
this.name = _name;
```

**Breakpoint 4 — ElectronicProduct.java**

```java
this.warranty = _warranty;
```

### Debugging Steps

| Step | Action | Observe |
|---|---|---|
| 1 | Debug As Java Application | Driver execution starts |
| 2 | F5 | Enter child constructor |
| 3 | F5 | Enter parent constructor |
| 4 | F6 | Initialize product name |
| 5 | F6 | Initialize price |
| 6 | F6 | Initialize product ID |
| 7 | F7 | Return to child constructor |
| 8 | F6 | Initialize warranty |
| 9 | F7 | Return to Driver |
| 10 | F8 | Display output |

The precise stopping positions depend on your breakpoint configuration.

### Things to Observe

- Expand `this` in the Variables view.
- Observe the default values.
- Check how parent fields are initialized.
- Check when warranty receives its value.
- Observe whether the object identity changes during constructor chaining.

---

# 📊 23. Practical Difference Between this() and super()

| Feature | `this()` | `super()` |
|---|---|---|
| Calls | Same-class constructor | Immediate parent constructor |
| Main purpose | Reuse initialization logic | Initialize superclass fields |
| Today's example | OTT signup | E-commerce product |
| Scenario | Guest user registration | Electronic product creation |
| Inheritance required | ❌ No | Uses superclass relationship |
| Creates another object | ❌ No | ❌ No |
| Accepts arguments | ✅ Yes | ✅ Yes |
| Automatically inserted | ❌ No | Implicit no-argument invocation when applicable |

### Easy Way to Remember

🟢 **this()** — I already have another constructor in my class. Let me reuse it.

🔵 **super()** — My parent class already knows how to initialize common information. Let me invoke its constructor.

---

# 🎯 24. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What is constructor chaining? | Calling one constructor from another during object initialization. |
| 2 | What is the practical use of `this()`? | Reuse initialization logic and supply default values. |
| 3 | What is the practical use of `super()`? | Initialize inherited fields through the parent constructor. |
| 4 | Can `this()` accept arguments? | Yes. |
| 5 | Can `super()` accept arguments? | Yes. |
| 6 | Does `this()` create another object? | No. |
| 7 | Does `super()` create a separate parent object? | No. |
| 8 | Can both be directly called in the same constructor? | No. |
| 9 | What happens when neither is explicitly written? | An implicit `super()` invocation is normally provided. |
| 10 | What if the parent has no accessible no-argument constructor? | Explicitly invoke a compatible parent constructor. |
| 11 | What happens if we remove public from a constructor? | It receives package-private access. |
| 12 | Can a public class contain a private constructor? | Yes. |
| 13 | Can we overload constructors? | Yes. |
| 14 | Can we inherit constructors? | No. |
| 15 | What is the root class of ordinary Java classes? | `java.lang.Object`. |
| 16 | What is Javadoc? | Documentation written using structured documentation comments. |
| 17 | Why create a parent Product class? | To reuse common attributes and behaviour. |
| 18 | What is the responsibility of the Driver class? | Start execution and invoke application functionality. |
| 19 | Which constructor completes first during normal inheritance initialization? | The superclass constructor. |
| 20 | What is the difference between `this` and `this()`? | Current object reference versus same-class constructor invocation. |

💡 Sir taught the traditional rule of placing `this()` or `super()` first in a constructor. Follow this approach for Java 8, 17 and 21 practice. Java 25 introduced flexible constructor bodies with restrictions.

---

# 📝 25. Practice Programs for You

## 🟢 Practice 1 — JioHotstar Signup

Sir suggested changing the application example and practising independently.

Create three classes:

- `User`
- `Signup`
- `Driver`

### Constructor Requirements

```java
User()

User(String name)

User(String name, String plan, String country)
```

Use `this()` to initialize default values.

### Expected Output

```text
Name: Guest_User101
Plan: Free
Country: IN

Name: Afnan
Plan: Free
Country: IN

Name: Rahul
Plan: Premium
Country: US
```

---

## 🟢 Practice 2 — Clothing Product

Create a parent class:

```java
Product
```

Common fields:

```java
String name;
double price;
String productId;
```

Create a child class:

```java
ClothingProduct extends Product
```

Additional fields:

```java
String size;
String colour;
```

Initialize common fields using `super()`.

### Expected Output

```text
Product: T-Shirt
Price: 799.0
Product ID: C101
Size: XL
Colour: Black
```

---

## 🟡 Practice 3 — Food Product

Create a parent class named `Product` and a child class named `FoodProduct`.

Additional fields:

```java
String expiryDate;
String storageInstructions;
```

### Expected Output

```text
Product: Ice Cream
Price: 150.0
Product ID: F101
Expiry Date: 20-01-2027
Storage: Keep in freezer
```

---

## 🟠 Practice 4 — Predict the Output

```java
class A
{
    A()
    {
        System.out.println("A");
    }
}

class B extends A
{
    B()
    {
        this(100);

        System.out.println("B");
    }

    B(int x)
    {
        super();

        System.out.println("C");
    }
}

class Driver
{
    public static void main(String[] args)
    {
        B obj = new B();
    }
}
```

<details>
<summary>💡 Show Answer and Execution Flow</summary>

### Output

```text
A
C
B
```

### Execution Flow

```mermaid
flowchart TD
    A["new B()"] --> B["B()"]
    B -->|this 100| C["B(int)"]
    C -->|super| D["A()"]
    D --> E["Print A"]
    E --> F["Return to B(int)"]
    F --> G["Print C"]
    G --> H["Return to B()"]
    H --> I["Print B"]

    style B fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#A5D6A7,color:#000
    style G fill:#A5D6A7,color:#000
    style I fill:#A5D6A7,color:#000
```

</details>

---

## 🔴 Practice 5 — Banking Application

Combine both `this()` and `super()` using separate constructors.

### Parent Class — Account

```java
String accountNumber;
String accountHolderName;
```

### Child Class — SavingsAccount

```java
double balance;
double interestRate;
```

### Requirements

- Create a no-argument SavingsAccount constructor.
- Use `this()` to provide default customer information.
- Use `super()` in the parameterized constructor to initialize parent fields.
- Initialize balance and interest rate.
- Create two objects.
- Debug the complete constructor chain.

---

# ⚡ 26. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| `this` | Current object |
| `this()` | Same-class constructor |
| `super` | Superclass member access |
| `super()` | Parent constructor |
| Constructor chaining | Constructor calling another constructor |
| `extends` | Establishes inheritance |
| Guest signup | Practical use of `this()` |
| Product categories | Practical use of `super()` |
| Common attributes | Parent class |
| Specific attributes | Child class |
| Constructor without access modifier | Package-private |
| Constructor inheritance | ❌ No |
| Constructor overloading | ✅ Yes |
| Multiple constructor calls | Can initialize one object |
| Javadoc | Documents classes and methods |
| F5 | Enter constructor |
| F6 | Execute current statement |
| F7 | Return to caller |
| F8 | Resume |

---

# 🧑‍🏫 27. Sir's Final Advice

- Understand the business requirement before writing code.
- While developing a program, think from a developer's perspective.
- While testing the application, think from an end user's perspective.
- Practise the same concept using different applications.
- Avoid concentrating exclusively on output.
- Understand why multiple classes are required.
- Write reusable and maintainable code.
- Practise constructor chaining until the execution flow becomes clear.

Sir mentioned that the upcoming topics would include **control flow, conditional statements and loops**.

---

# 🏆 Entire Day 17 in One Diagram

```mermaid
flowchart TD
    A["☕ Constructor Chaining"] --> B["this()"]
    A --> C["super()"]

    B --> D["OTT Application"]
    D --> E["Guest Signup"]
    E --> F["Supply Default Values"]
    F --> G["Call Same Class Constructor"]
    G --> H["Initialize User Object"]

    C --> I["E-Commerce Application"]
    I --> J["ElectronicProduct"]
    J --> K["Call Product Constructor"]
    K --> L["Initialize Common Fields"]
    L --> M["Initialize Warranty"]

    H --> N["Reusable Initialization Logic"]
    M --> N

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#FFCC80,color:#000
    style I fill:#FFE082,color:#000
    style H fill:#80CBC4,color:#000
    style M fill:#80CBC4,color:#000
    style N fill:#69F0AE,color:#000
```

### ⭐ Most Important Takeaway

| Business Requirement | Java Concept |
|---|---|
| Provide guest-user details automatically | `this()` |
| Reuse another constructor's initialization | `this()` |
| Initialize common product attributes | `super()` |
| Initialize category-specific attributes | `this.variable` |
| Share common properties between classes | Inheritance |
| Avoid duplicate constructor logic | Constructor chaining |

**DAY 16 taught you how `this()` and `super()` work. DAY 17 taught you why and where to use them in real-world applications.**

**✅ DAY 17 — COMPLETED**

---

[← Previous](15-This-and-Super-Keywords-Day-16.md) · [Class index](README.md) · [Next →](17-Control-Flow-If-Else-If-and-Else-Day-18.md)
