<a id="lesson-15"></a>

## 15 - This and Super Keywords - Day 16

[← Previous](14-Eclipse-Debugging-and-Constructors-Day-15.md) · [Class index](README.md) · [Next →](16-Constructor-Chaining-Use-Cases-Day-17.md)

**📖 What do this and super mean?**

`this` refers to the current object. Use `super` to access a parent implementation or a hidden parent field.

In a constructor, `this(...)` calls another constructor of the same class. `super(...)` calls a direct parent constructor.

**💡 Example** — In `this.name = name;`, the left side is the object's field. The right side is the parameter.

# ☕ DAY 16 — Java `this` and `super` Keywords

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java — Constructors, Inheritance and Constructor Chaining

🎯 **Objective:** Understand logging, `this`, `this()`, `super`, `super()`, constructor chaining and the internal execution order of parent and child constructors.

> 📝 Based on your Day 16 lecture transcript. Programs are reconstructed from Sir's explanations. Exact video frames were unavailable for verification. Additional explanations and technical corrections are marked with 💡.

---

# 📚 1. Classroom Discussion and Career Advice

Sir started the Friday session by discussing interview preparation, industry expectations and debugging skills.

### 🧑‍🏫 Sir's Advice

- Companies expect developers to have strong technical fundamentals.
- Practise debugging every day.
- Debugging cannot be mastered in one or two sessions.
- Understand how applications behave internally.
- Develop the ability to investigate existing applications.
- Focus on practical knowledge alongside interview preparation.

Sir also discussed the importance of Java in existing enterprise applications and why companies cannot easily replace large, established systems whenever a new technology appears.

---

# 🔍 2. Debugging vs Logging

Sir explained an important real-world problem that developers face.

Suppose a customer placed an order on Amazon yesterday, but the order failed.

Today, the customer contacts customer support.

### ❓ Can we directly debug what happened yesterday?

The original execution has already completed. We cannot simply place a breakpoint today and inspect yesterday's execution.

This is where **logging** becomes important.

---

## 📖 What is Logging?

**Logging is the process of recording application events, execution details, warnings and errors so that developers can monitor and investigate application behaviour.**

### 🧑‍🏫 Sir's Real-World Example — Call History

Whenever you receive or make a phone call, your mobile maintains a call history containing:

- Phone number
- Date
- Time
- Duration
- Incoming or outgoing status

Similarly, software applications maintain logs to understand what happened during execution.

### 💡 Sample Application Logs

```text
INFO  Order request received
INFO  Order ID = ORD101
INFO  Validating delivery address
ERROR Delivery location unavailable
INFO  Order processing failed
```

Using these logs, a developer can understand why the order failed.

### 🎨 Real-World Logging Flow

```mermaid
flowchart TD
    A["Customer Places Order"] --> B["Application Server"]
    B --> C["Validate Order"]
    C --> D{"Valid Address?"}
    D -->|Yes| E["Process Order"]
    D -->|No| F["Order Failed"]
    E --> G["Record Success Log"]
    F --> H["Record Error Log"]
    G --> I["Application Logs"]
    H --> I
    I --> J["Developer Investigates"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#A5D6A7,color:#000
    style F fill:#EF9A9A,color:#000
    style I fill:#80CBC4,color:#000
```

---

## 📊 Debugging vs Logging

| Feature | Debugging | Logging |
|---|---|---|
| Purpose | Inspect program execution | Record application events |
| Execution | During a debugging session | During normal application execution |
| Breakpoint required | Commonly used | No |
| Inspect past events | Limited without recorded data | Yes, if recorded |
| Production investigation | More restricted | Commonly used |
| Example | Eclipse Debugger | Log4j, Logback |

### Logging Technologies

Sir mentioned professional logging tools used in Java applications.

- **Log4j**
- **SLF4J**

💡 SLF4J is a logging facade that can work with logging implementations such as Logback or Log4j 2.

### Important Development Practice

During learning, we frequently use:

```java
System.out.println("Method started");
```

In enterprise applications, developers commonly use logging frameworks.

```java
logger.info("Method started");
```

Avoid recording passwords, OTPs and sensitive customer information in application logs.

---

# 👤 3. Revision of User Constructor

Sir created a class named `User` containing customer information.

### 📄 User.java

```java
package com.kodewala.constructor;

public class User
{
    String userName;

    String userId;

    String mobile;

    public User(String _userName,
                String _userId,
                String _mobile)
    {
        this.userName = _userName;

        this.userId = _userId;

        this.mobile = _mobile;
    }
}
```

### 📄 Driver.java

```java
package com.kodewala.constructor;

public class Driver
{
    public static void main(String[] args)
    {
        User user = new User(
                "Afnan",
                "U101",
                "9800000001");

        System.out.println(user.userName);

        System.out.println(user.userId);

        System.out.println(user.mobile);
    }
}
```

### 🟢 Expected Output

```text
Afnan
U101
9800000001
```

### 🧠 Internal Working

```mermaid
flowchart TD
    A["Driver.main"] --> B["new User"]
    B --> C["User Constructor"]
    C --> D["this.userName = Afnan"]
    C --> E["this.userId = U101"]
    C --> F["this.mobile = 9800000001"]

    D --> G["Initialized User Object"]
    E --> G
    F --> G

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#CE93D8,color:#000
    style G fill:#A5D6A7,color:#000
```

---

# ⚠️ 4. Why Can't We Call User() Directly?

Consider the previous class containing only this constructor:

```java
User(String userName,
     String userId,
     String mobile)
{
    this.userName = userName;
    this.userId = userId;
    this.mobile = mobile;
}
```

Now suppose we write:

```java
User user = new User();
```

### ❌ Compilation Error

```text
The constructor User() is undefined
```

### Reason

The developer has already declared a parameterized constructor.

Therefore, the compiler does not automatically provide a default constructor.

### ✅ Solution

Either supply the required arguments:

```java
User user = new User("Afnan", "U101", "9800000001");
```

Or explicitly declare a no-argument constructor:

```java
User()
{
}
```

### Eclipse Shortcut Demonstrated by Sir

Hold **Ctrl** and click the constructor or method name to navigate to its declaration.

Alternatively, press **F3**.

This becomes useful when working with projects containing thousands of classes.

---

# 🌳 5. Understanding Parent and Child Classes

Sir introduced the relationship between parent and child classes before explaining `super()`.

### Example

```java
class SuperUser
{
}

class User extends SuperUser
{
}
```

Here:

- `SuperUser` → Parent class.
- `User` → Child class.
- `extends` → Establishes inheritance.

### 📖 Inheritance

Inheritance is an OOP mechanism through which a child class acquires accessible fields and methods from a parent class.

### Internal Hierarchy

```mermaid
flowchart TD
    A["java.lang.Object"] --> B["SuperUser"]
    B --> C["User"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
```

### 🧑‍🏫 Sir's Real-World Analogy

Sir explained inheritance using a family example.

A child may inherit properties from their parents, and the parents may have inherited properties from grandparents.

Similarly, Java allows a child class to inherit accessible properties and behaviour from its parent class.

### 💡 Important Technical Correction

When you create a child object:

```java
User user = new User();
```

Java creates **one User object** containing its own instance fields and inherited instance fields.

The parent constructor executes to initialize the parent portion of that same object.

Separate parent and grandparent objects are not automatically created.

---

# 🔥 6. The Four Most Important Concepts

Today's lecture mainly focused on these four expressions.

| Expression | Purpose |
|---|---|
| 🟢 `this` | Refers to the current object |
| 🔵 `this()` | Calls another constructor of the same class |
| 🟠 `super` | Accesses superclass members |
| 🟣 `super()` | Calls a constructor of the immediate superclass |

```mermaid
flowchart TD
    A["Java Keywords"] --> B["this"]
    A --> C["super"]

    B --> D["this.variable"]
    B --> E["this()"]

    C --> F["super.variable"]
    C --> G["super()"]

    D --> H["Current Object Member"]
    E --> I["Same Class Constructor"]
    F --> J["Superclass Member"]
    G --> K["Parent Class Constructor"]

    style A fill:#CE93D8,color:#000
    style B fill:#A5D6A7,color:#000
    style C fill:#90CAF9,color:#000
    style E fill:#FFE082,color:#000
    style G fill:#FFCC80,color:#000
```

---

# 🟢 7. What is the `this` Keyword?

### 📖 Interview Definition

`this` is a reference to the current object whose constructor or instance method is executing.

### Example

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

### Object Creation

```java
User user = new User("Afnan");
```

### Internal Assignment

```java
this.name = "Afnan";
```

| Expression | Represents |
|---|---|
| `this.name` | Current object's instance variable |
| `name` | Constructor parameter |
| `=` | Assignment operator |

### Why is `this` Required Here?

Without `this`:

```java
name = name;
```

The parameter is assigned to itself.

With `this`:

```java
this.name = name;
```

The parameter's value is assigned to the object's instance variable.

---

# 🔵 8. What is `this()`?

### 📖 Interview Definition

`this()` is an explicit constructor call used to call another constructor within the same class.

It helps reuse constructor initialization logic and avoid duplicate code.

### Syntax

```java
this();
```

```java
this(100);
```

```java
this("Afnan", 101);
```

The argument list decides which compatible constructor is selected.

---

# 💻 9. Program — Calling Same-Class Constructor Using this()

This example follows Sir's demonstration of calling another User constructor.

```java
class User
{
    User()
    {
        System.out.println("No-argument constructor");
    }

    User(String name)
    {
        this();

        System.out.println("Parameterized constructor");

        System.out.println(name);
    }
}
```

### Driver.java

```java
class Driver
{
    public static void main(String[] args)
    {
        User user = new User("Afnan");
    }
}
```

### 🟢 Output

```text
No-argument constructor
Parameterized constructor
Afnan
```

---

## 🧪 Step-by-Step Dry Run

### Step 1

```java
User user = new User("Afnan");
```

Java selects:

```java
User(String name)
```

### Step 2

The first statement is:

```java
this();
```

This calls the no-argument constructor of the same class.

### Step 3

```java
User()
{
    System.out.println("No-argument constructor");
}
```

Output:

```text
No-argument constructor
```

### Step 4

Control returns to the parameterized constructor.

```java
System.out.println("Parameterized constructor");
System.out.println(name);
```

Output:

```text
Parameterized constructor
Afnan
```

---

## 🎨 Execution Flow

```mermaid
flowchart TD
    A["Driver.main"] --> B["new User with Afnan"]
    B --> C["User String Constructor"]
    C --> D["this()"]
    D --> E["User No-Argument Constructor"]
    E --> F["Print No-Argument Constructor"]
    F --> G["Return to String Constructor"]
    G --> H["Print Parameterized Constructor"]
    H --> I["Print Afnan"]
    I --> J["Object Initialization Complete"]

    style A fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#80CBC4,color:#000
    style G fill:#FFCC80,color:#000
    style J fill:#A5D6A7,color:#000
```

### ⭐ Important Understanding

| Activity | Count |
|---|---:|
| `new` expressions executed | 1 |
| User objects created | 1 |
| User constructors executed | 2 |
| References stored in main | 1 |

`this()` invokes another constructor for the same object.

---

# 🤔 10. Why Do We Need this() in Real Applications?

A student asked Sir why one constructor should call another constructor belonging to the same class.

### 🧑‍🏫 Sir's Real-World Example — User Registration

Suppose an application allows users to register without providing complete information.

Initially, the application may ask only for an email address.

Later, when the user opens **Edit Profile**, the application allows them to update:

- Name
- Phone number
- Address
- Country
- Other personal information

Until then, the system may provide default values.

Constructor chaining helps centralize this initialization logic.

---

## 💻 Practical Example — Institute Signup

💡 This example connects today's concept to your existing `Signup`, `User` and `Driver` practice.

### 📄 User.java

```java
package com.kodewala.constructor;

public class User
{
    String name;
    String plan;
    String country;

    public User()
    {
        this("Guest_User", "Free", "IN");
    }

    public User(String name)
    {
        this(name, "Free", "IN");
    }

    public User(String name, String plan, String country)
    {
        this.name = name;

        this.plan = plan;

        this.country = country;
    }

    public void display()
    {
        System.out.println(name);
        System.out.println(plan);
        System.out.println(country);
        System.out.println("----------------");
    }
}
```

### 📄 Driver.java

```java
package com.kodewala.constructor;

public class Driver
{
    public static void main(String[] args)
    {
        User user1 = new User();

        User user2 = new User("Afnan");

        User user3 = new User(
                "Rahul", "Premium", "US");

        user1.display();

        user2.display();

        user3.display();
    }
}
```

### 🟢 Output

```text
Guest_User
Free
IN
----------------
Afnan
Free
IN
----------------
Rahul
Premium
US
----------------
```

### Constructor Selection

| Object Creation | Constructor Chain |
|---|---|
| `new User()` | `User()` → `User(String, String, String)` |
| `new User("Afnan")` | `User(String)` → `User(String, String, String)` |
| `new User("Rahul", "Premium", "US")` | Directly calls three-argument constructor |

### 🎨 Visual Representation

```mermaid
flowchart TD
    A["new User()"] --> B["Guest Constructor"]
    C["new User with Afnan"] --> D["Single Argument Constructor"]
    E["new User with Rahul, Premium, US"] --> F["Three Argument Constructor"]

    B -->|this with default values| F
    D -->|this with name and defaults| F

    F --> G["Initialize name"]
    F --> H["Initialize plan"]
    F --> I["Initialize country"]

    style A fill:#90CAF9,color:#000
    style C fill:#90CAF9,color:#000
    style E fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style D fill:#FFE082,color:#000
    style F fill:#CE93D8,color:#000
    style G fill:#A5D6A7,color:#000
    style H fill:#A5D6A7,color:#000
    style I fill:#A5D6A7,color:#000
```

### Advantages

- Avoids duplicate initialization logic.
- Provides default values.
- Improves code reusability.
- Simplifies maintenance.
- Supports multiple object creation requirements.

---

# 🔴 11. What Happens If the Matching Constructor Does Not Exist?

Sir intentionally modified a constructor to show this error.

```java
class User
{
    User(int age)
    {
        System.out.println(age);
    }

    User(String name)
    {
        this();

        System.out.println(name);
    }
}
```

### ❌ Compilation Error

```text
The constructor User() is undefined
```

### Reason

```java
this();
```

is searching for:

```java
User()
```

But the class contains only:

```java
User(int age)

User(String name)
```

No matching no-argument constructor exists.

### ✅ Solution 1

Pass an integer argument.

```java
User(String name)
{
    this(22);

    System.out.println(name);
}
```

### ✅ Solution 2

Declare a no-argument constructor.

```java
User()
{
    System.out.println("Default details");
}
```

---

# 🟠 12. What is the `super` Keyword?

### 📖 Interview Definition

`super` is a Java keyword used inside an instance context to access members of a superclass or invoke a superclass constructor.

### 💡 Accessing Parent-Class Variables

```java
class SuperUser
{
    String role = "Admin";
}

class User extends SuperUser
{
    String role = "Customer";

    void display()
    {
        System.out.println(this.role);

        System.out.println(super.role);
    }
}
```

### Driver

```java
class Driver
{
    public static void main(String[] args)
    {
        User user = new User();

        user.display();
    }
}
```

### Output

```text
Customer
Admin
```

| Expression | Value |
|---|---|
| `this.role` | Customer |
| `super.role` | Admin |

💡 `super` accesses the superclass version of the member on the same object.

---

# 🟣 13. What is `super()`?

### 📖 Interview Definition

`super()` is an explicit constructor call used to call a constructor of the immediate superclass.

### Syntax

```java
super();
```

Calls the parent class's no-argument constructor.

```java
super(100);
```

Calls a compatible parent constructor accepting an integer.

```java
super("Afnan");
```

Calls a compatible parent constructor accepting a String.

---

# 💻 14. Sir's Program — Parent and Child Constructor

Sir created a parent class called `SuperUser` and a child class called `User`.

### 📄 SuperUser.java

```java
class SuperUser
{
    SuperUser()
    {
        System.out.println("SuperUser constructor");
    }
}
```

### 📄 User.java

```java
class User extends SuperUser
{
    User()
    {
        super();

        System.out.println("User constructor");
    }
}
```

### 📄 Driver.java

```java
class Driver
{
    public static void main(String[] args)
    {
        User user = new User();
    }
}
```

### 🟢 Output

```text
SuperUser constructor
User constructor
```

### ❓ Why Does the Parent Constructor Execute First?

The child constructor calls the parent constructor to initialize the inherited part of the object before completing its own initialization.

### 🎨 Constructor Execution Flow

```mermaid
flowchart TD
    A["Driver.main"] --> B["new User()"]
    B --> C["Enter User Constructor"]
    C --> D["super()"]
    D --> E["Enter SuperUser Constructor"]
    E --> F["Implicit super()"]
    F --> G["Object Constructor"]
    G --> H["Return to SuperUser"]
    H --> I["Print SuperUser constructor"]
    I --> J["Return to User"]
    J --> K["Print User constructor"]
    K --> L["Object Initialization Complete"]

    style A fill:#90CAF9,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#CE93D8,color:#000
    style E fill:#80CBC4,color:#000
    style G fill:#F48FB1,color:#000
    style I fill:#A5D6A7,color:#000
    style K fill:#A5D6A7,color:#000
```

### ⭐ Important Difference

| Constructor Entry Order | Constructor Body Completion Order |
|---|---|
| User | Object |
| SuperUser | SuperUser |
| Object | User |

The child constructor is entered first, but the parent initialization completes before the remaining child constructor body executes.

---

# 🔥 15. Does Java Automatically Add super()?

**Yes, under the normal constructor rules.**

Sir explained that if an ordinary constructor does not explicitly invoke another constructor using `this(...)` or `super(...)`, Java implicitly calls the superclass's no-argument constructor.

## Code Written by Developer

```java
class User extends SuperUser
{
    User()
    {
        System.out.println("User created");
    }
}
```

## Conceptually Equivalent Code

```java
class User extends SuperUser
{
    User()
    {
        super();

        System.out.println("User created");
    }
}
```

### Important Rule

The immediate superclass must have an accessible no-argument constructor for this implicit invocation to work.

---

# 🚨 16. What If the Parent Has Only a Parameterized Constructor?

🔥 **Very important interview question demonstrated by Sir.**

### Parent Class

```java
class SuperUser
{
    SuperUser(int age)
    {
        System.out.println(age);
    }
}
```

### Child Class

```java
class User extends SuperUser
{
    User()
    {
        System.out.println("User created");
    }
}
```

### ❌ Compilation Error

```text
Implicit super constructor SuperUser()
is undefined.

Must explicitly invoke another constructor.
```

### Why?

Internally, the child constructor behaves like:

```java
User()
{
    super();

    System.out.println("User created");
}
```

But the parent class does not contain:

```java
SuperUser()
```

It contains:

```java
SuperUser(int age)
```

Therefore, constructor chaining fails during compilation.

---

## ✅ Solution 1 — Explicitly Call Parameterized Parent Constructor

```java
class SuperUser
{
    SuperUser(int age)
    {
        System.out.println("Age: " + age);
    }
}

class User extends SuperUser
{
    User()
    {
        super(23);

        System.out.println("User created");
    }
}

class Driver
{
    public static void main(String[] args)
    {
        User user = new User();
    }
}
```

### Output

```text
Age: 23
User created
```

---

## ✅ Solution 2 — Add a No-Argument Parent Constructor

```java
class SuperUser
{
    SuperUser()
    {
        System.out.println("Parent constructor");
    }

    SuperUser(int age)
    {
        System.out.println(age);
    }
}
```

Now the child's implicit `super()` invocation can succeed.

---

# 🔗 17. What is Constructor Chaining?

### 📖 Professional Interview Definition

**Constructor chaining** means one constructor calls another to set up the same object. The other constructor can belong to the same class or its direct parent.

### Types of Constructor Chaining

```mermaid
flowchart TD
    A["Constructor Chaining"] --> B["Same Class"]
    A --> C["Parent Class"]

    B --> D["this()"]
    C --> E["super()"]

    D --> F["Reuse Constructor Logic"]
    E --> G["Initialize Inherited State"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#FFCC80,color:#000
```

### Purpose

- Reuse initialization logic.
- Initialize inherited variables.
- Reduce code duplication.
- Maintain consistent object state.
- Support multiple construction scenarios.

---

# 💻 18. Complete Program — Combining this() and super()

💡 **Additional example combining today's concepts.**

### 📄 SuperUser.java

```java
class SuperUser
{
    SuperUser()
    {
        System.out.println("1. Parent constructor");
    }
}
```

### 📄 User.java

```java
class User extends SuperUser
{
    String name;

    User()
    {
        this("Guest");

        System.out.println("3. User no-argument constructor");
    }

    User(String name)
    {
        super();

        this.name = name;

        System.out.println("2. User parameterized constructor");
    }
}
```

### 📄 Driver.java

```java
class Driver
{
    public static void main(String[] args)
    {
        User user = new User();

        System.out.println("4. Name: " + user.name);
    }
}
```

### 🟢 Output

```text
1. Parent constructor
2. User parameterized constructor
3. User no-argument constructor
4. Name: Guest
```

---

# 🧪 19. Complete Constructor Chaining Dry Run

### Step 1

```java
User user = new User();
```

Calls:

```java
User()
```

### Step 2

Inside `User()`:

```java
this("Guest");
```

Calls:

```java
User(String name)
```

### Step 3

Inside `User(String name)`:

```java
super();
```

Calls:

```java
SuperUser()
```

### Step 4

Inside `SuperUser()`:

```java
super();
```

The implicit call reaches:

```java
Object()
```

### Step 5

The `Object` constructor completes.

### Step 6

Control returns to `SuperUser()`.

```text
1. Parent constructor
```

### Step 7

Control returns to `User(String name)`.

```java
this.name = name;
```

```text
2. User parameterized constructor
```

### Step 8

Control returns to `User()`.

```text
3. User no-argument constructor
```

### Step 9

Control returns to `main()`.

```text
4. Name: Guest
```

---

# 🎨 20. Complete Constructor Calling Sequence

```mermaid
sequenceDiagram
    participant D as Driver.main
    participant U1 as User()
    participant U2 as User(String)
    participant S as SuperUser()
    participant O as Object()

    D->>U1: new User()
    activate U1

    U1->>U2: this("Guest")
    activate U2

    U2->>S: super()
    activate S

    S->>O: Implicit super()
    activate O

    O-->>S: Return
    deactivate O

    S->>S: Print parent message
    S-->>U2: Return
    deactivate S

    U2->>U2: Initialize name
    U2->>U2: Print parameterized message
    U2-->>U1: Return
    deactivate U2

    U1->>U1: Print no-argument message
    U1-->>D: Construction complete
    deactivate U1

    D->>D: Print Guest
```

### ⭐ Remember These Two Orders

**Constructor invocation order**

`User()` → `User(String)` → `SuperUser()` → `Object()`

**Constructor completion order**

`Object()` → `SuperUser()` → `User(String)` → `User()`

---

# 🧠 21. Stack and Heap Memory During Constructor Chaining

```java
User user = new User();
```

### During Constructor Execution

```mermaid
flowchart BT
    subgraph STACK["🔵 JVM Stack"]
        A["Driver.main Frame"]
        B["User() Frame"]
        C["User(String) Frame"]
        D["SuperUser() Frame"]
        E["Object() Frame"]

        A --> B
        B --> C
        C --> D
        D --> E
    end

    subgraph HEAP["🟢 Heap Memory"]
        F["Single User Object"]
        G["Inherited Fields"]
        H["name initially null"]

        F --> G
        F --> H
    end

    B -.->|this| F
    C -.->|this| F
    D -.->|this| F
    E -.->|this| F

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#E8F5E9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#80CBC4,color:#000
    style E fill:#F48FB1,color:#000
    style F fill:#A5D6A7,color:#000
```

### After Constructor Execution

| Property | Result |
|---|---:|
| User objects created | 1 |
| User constructors invoked | 2 |
| SuperUser constructors invoked | 1 |
| Object constructors invoked | 1 |
| Total constructor invocations | 4 |
| Final name | Guest |

> 🎯 **Interview Point:** Multiple constructor invocations during constructor chaining initialize the same object.

---

# ⚠️ 22. Can We Use this() and super() Together?

This was an important student question at the end of today's lecture.

### ❓ Student Question

Sir, can we at the same time call `this()` and `super()` inside the same constructor?

### 🧑‍🏫 Sir's Answer

No. A constructor can directly invoke either another constructor of the same class or a superclass constructor.

### ❌ Invalid Program

```java
class User extends SuperUser
{
    User()
    {
        this(100);

        super();
    }

    User(int age)
    {
        System.out.println(age);
    }
}
```

### Why is it Invalid?

A constructor cannot contain both explicit constructor invocations.

### ✅ Correct Approach

```java
class User extends SuperUser
{
    User()
    {
        this(100);
    }

    User(int age)
    {
        super();

        System.out.println(age);
    }
}
```

Now:

- `User()` calls another constructor using `this(100)`.
- `User(int)` calls the parent constructor using `super()`.

```mermaid
flowchart TD
    A["User()"] -->|this 100| B["User(int age)"]
    B -->|super| C["SuperUser()"]
    C --> D["Object()"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#CE93D8,color:#000
```

✅ Both keywords are used in the same class through different constructors.

---

# 📌 23. Must this() and super() Be the First Statement?

Sir explained the traditional Java rule that constructor calls should be the first statement.

### ❌ Invalid in Java 8, 17 and 21

```java
User()
{
    System.out.println("Hello");

    this(100);
}
```

### ✅ Correct Traditional Approach

```java
User()
{
    this(100);

    System.out.println("Hello");
}
```

### 💡 Important Java Version Update

Java 25 introduced **Flexible Constructor Bodies**, allowing certain statements before explicit `this(...)` or `super(...)` invocations under specific restrictions. [docs.oracle.com](https://docs.oracle.com/en/java/javase/25/language/flexible-constructor-bodies.html?utm_source=chatgpt.com)

For your current beginner-level practice and traditional Java interview questions, continue placing constructor invocations first.

The restriction against directly calling both `this()` and `super()` in one constructor still applies.

---

# 🔴 24. Circular Constructor Chaining

💡 **Additional explanation — Important interview question.**

Circular constructor chaining occurs when constructors directly or indirectly attempt to call themselves through `this()`.

## ❌ Example 1 — Direct Recursion

```java
class User
{
    User()
    {
        this();
    }
}
```

### Compilation Error

```text
Recursive constructor invocation
```

## ❌ Example 2 — Indirect Recursion

```java
class User
{
    User()
    {
        this(100);
    }

    User(int amount)
    {
        this();
    }
}
```

### Internal Problem

```mermaid
flowchart TD
    A["User()"] -->|this 100| B["User(int)"]
    B -->|this| A

    C["❌ Recursive Constructor Invocation"]

    A -.-> C

    style A fill:#FFCC80,color:#000
    style B fill:#EF9A9A,color:#000
    style C fill:#EF5350,color:#fff
```

Java detects this circular dependency during compilation.

### ✅ Correct Version

```java
class User
{
    User()
    {
        this(100);
    }

    User(int amount)
    {
        super();

        System.out.println(amount);
    }
}
```

A valid constructor chain must eventually reach the superclass constructor chain and end at `Object`.

---

# 📊 25. this vs super

| Feature | `this` | `super` |
|---|---|---|
| Represents | Current object | Superclass access on current object |
| Access variables | `this.amount` | `super.amount` |
| Access methods | `this.display()` | `super.display()` |
| Can be used in static methods | ❌ | ❌ |
| Main purpose | Access current-object members | Access superclass members |
| Resolves | Variable shadowing | Hidden fields and overridden methods |

---

# 📊 26. this() vs super()

⭐⭐⭐ **Important Interview Comparison**

| Feature | `this()` | `super()` |
|---|---|---|
| Purpose | Calls same-class constructor | Calls immediate parent constructor |
| Constructor chaining | Within same class | Across superclass hierarchy |
| Automatically inserted | ❌ No | ✅ Implicit no-argument call when applicable |
| Accepts arguments | ✅ Yes | ✅ Yes |
| Used inside ordinary methods | ❌ No | ❌ No |
| Creates another object | ❌ No | ❌ No |
| Both directly in same constructor | ❌ No | ❌ No |
| Main benefit | Reuse initialization logic | Initialize superclass state |

---

# 🐞 27. How to Debug Constructor Chaining in Eclipse

Use the program from Section 18.

### Step 1 — Apply Breakpoints

Place breakpoints on:

```java
User user = new User();
```

```java
this("Guest");
```

```java
super();
```

```java
this.name = name;
```

### Step 2 — Start Debugging

**Right-click Driver.java → Debug As → Java Application**

### Step 3 — Observe Execution

| Shortcut | Expected Behaviour |
|---|---|
| F5 | Enter constructor |
| F5 | Follow constructor chaining |
| F6 | Execute individual assignments |
| F7 | Complete current constructor and return |
| F8 | Continue to next breakpoint |

### Observe the Following

- Which constructor is entered first?
- Which constructor completes first?
- What is the initial value of `name`?
- When does `name` become `"Guest"`?
- Does `this` refer to the same object across constructors?
- How many method frames are visible in Debug view?

---

# 🎯 28. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What is `this`? | Reference to the current object. |
| 2 | What is `this()`? | Calls another constructor of the same class. |
| 3 | What is `super`? | Used to access superclass members. |
| 4 | What is `super()`? | Calls the immediate superclass constructor. |
| 5 | What is constructor chaining? | Calling one constructor from another during object initialization. |
| 6 | Can we use `this()` and `super()` directly in the same constructor? | No. |
| 7 | Can both be used in the same class? | Yes, in different constructors. |
| 8 | Does Java automatically insert `this()`? | No. |
| 9 | Does Java automatically invoke `super()`? | Yes, when applicable and no explicit constructor call exists. |
| 10 | What is the root class in Java? | `java.lang.Object`. |
| 11 | Can `this` be used in a static method? | No. |
| 12 | Can `super` be used in a static method? | No. |
| 13 | Can we pass arguments to `super()`? | Yes. |
| 14 | What happens if the parent has no accessible no-argument constructor? | The child must ultimately invoke an accessible parent constructor explicitly. |
| 15 | Can constructors recursively call themselves using `this()`? | No, compilation fails. |
| 16 | Does `this()` create another object? | No. |
| 17 | Does `super()` create a separate parent object? | No. |
| 18 | Can we call `super()` inside an ordinary method? | No. |
| 19 | What is logging? | Recording application events and diagnostic information. |
| 20 | Why do we use constructor chaining? | Reuse initialization code and maintain consistent object state. |

---

# 📝 29. Practice Programs

## 🟢 Question 1 — Predict the Output

```java
class Test
{
    Test()
    {
        this(10);

        System.out.println("A");
    }

    Test(int a)
    {
        System.out.println("B");
    }

    public static void main(String[] args)
    {
        Test t = new Test();
    }
}
```

<details>
<summary>💡 Show Answer</summary>

```text
B
A
```

`Test()` calls `Test(int)` through `this(10)`.

After the integer constructor completes, control returns to the no-argument constructor.

</details>

---

## 🟢 Question 2 — Parent and Child Constructor

```java
class Parent
{
    Parent()
    {
        System.out.println("Parent");
    }
}

class Child extends Parent
{
    Child()
    {
        System.out.println("Child");
    }

    public static void main(String[] args)
    {
        Child c = new Child();
    }
}
```

<details>
<summary>💡 Show Answer</summary>

```text
Parent
Child
```

The child constructor contains an implicit `super()` invocation.

</details>

---

## 🟡 Question 3 — Multiple Constructor Chaining

```java
class Demo
{
    Demo()
    {
        this(10);

        System.out.println("A");
    }

    Demo(int a)
    {
        this("Java");

        System.out.println("B");
    }

    Demo(String name)
    {
        System.out.println("C");
    }

    public static void main(String[] args)
    {
        Demo obj = new Demo();
    }
}
```

<details>
<summary>💡 Show Answer</summary>

```text
C
B
A
```

### Execution Flow

```mermaid
flowchart TD
    A["Demo()"] --> B["Demo(int)"]
    B --> C["Demo(String)"]
    C --> D["Print C"]
    D --> E["Print B"]
    E --> F["Print A"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#A5D6A7,color:#000
    style E fill:#A5D6A7,color:#000
    style F fill:#A5D6A7,color:#000
```

</details>

---

## 🔴 Question 4 — Find the Error

```java
class Parent
{
    Parent(int a)
    {
        System.out.println(a);
    }
}

class Child extends Parent
{
    Child()
    {
        System.out.println("Child");
    }
}
```

<details>
<summary>💡 Show Answer</summary>

The child constructor implicitly invokes `super()`.

However, the parent only contains `Parent(int)`.

### Correction

```java
Child()
{
    super(100);

    System.out.println("Child");
}
```

</details>

---

## 🔴 Question 5 — Institute Signup Application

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

Use constructor chaining to avoid duplicate initialization logic.

### Expected Output

```text
Welcome to Institute!

Student 1
Name: Guest_User101
Plan: Free
Country: IN

Student 2
Name: Afnan
Plan: Basic
Country: IN

Student 3
Name: Rahul
Plan: Premium
Country: US
```

### Conditions

- Use `this()` for constructor chaining.
- Use `this.variable` for instance variable initialization.
- Create objects inside `doSignup()`.
- Invoke `doSignup()` from Driver.
- Debug the complete execution using F5, F6 and F7.

---

# ⚡ 30. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| `this` | Current object |
| `this.name` | Current object's field |
| `this.display()` | Current object's method |
| `this()` | Same-class no-argument constructor |
| `this(100)` | Same-class parameterized constructor |
| `super` | Superclass member access |
| `super.name` | Superclass field |
| `super.display()` | Superclass method implementation |
| `super()` | Parent no-argument constructor |
| `super(100)` | Parent parameterized constructor |
| Constructor chaining | One constructor calling another |
| Circular chaining | Compilation error |
| Implicit `this()` | ❌ No |
| Implicit `super()` | ✅ When applicable |
| Same constructor containing both calls | ❌ Invalid |
| Root class | Object |
| Debugging | Inspect runtime execution |
| Logging | Record application events |

---

# 🧑‍🏫 31. Sir's Final Advice and Class Test

- Practise `this()` and `super()` using different constructor combinations.
- Understand constructor execution through debugging.
- Avoid memorising output without understanding the flow.
- Explore constructor chaining independently.
- Understand the importance of logging in enterprise applications.
- Practise writing meaningful variable and class names.

Sir also announced the class test and instructed students to attempt it honestly.

He explained that the test was intended to evaluate their own understanding and identify areas requiring improvement.

---

# 🏆 Entire Day 16 in One Diagram

```mermaid
flowchart TD
    A["new User()"] --> B["User No-Argument Constructor"]

    B --> C["this with default values"]

    C --> D["User Parameterized Constructor"]

    D --> E["super()"]

    E --> F["SuperUser Constructor"]

    F --> G["Object Constructor"]

    G --> H["Complete Parent Initialization"]

    H --> I["Initialize User Instance Fields"]

    I --> J["Complete Remaining Constructor Code"]

    J --> K["Return Reference to Driver"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#FFCC80,color:#000
    style E fill:#80CBC4,color:#000
    style F fill:#90CAF9,color:#000
    style G fill:#F48FB1,color:#000
    style I fill:#A5D6A7,color:#000
    style K fill:#69F0AE,color:#000
```

### ⭐ Four Golden Rules to Remember

1. **`this` represents the current object.**
2. **`this()` invokes another constructor of the same class.**
3. **`super()` calls the immediate parent class constructor.**
4. **Constructor chaining initializes a single object through multiple constructor invocations.**

**✅ DAY 16 — COMPLETED**

---

[← Previous](14-Eclipse-Debugging-and-Constructors-Day-15.md) · [Class index](README.md) · [Next →](16-Constructor-Chaining-Use-Cases-Day-17.md)
