<a id="lesson-10"></a>

## 10 - Access Modifiers - Day 11

[← Previous](09-Methods-Day-10.md) · [Class index](README.md) · [Next →](11-Eclipse-IDE-Demo-Day-12.md)

**📖 What are access modifiers?**

Access modifiers control which code can use a class or its members.

For members, `private` limits access to the enclosing top-level class and its nested types. No modifier gives package access. `protected` also allows subclass access under certain rules. `public` is the widest level.

**💡 Example** — Keep `balance` private. Let callers use a public `deposit` method that checks the amount.

# ☕ DAY 11 — Java Access Modifiers

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java

🎯 **Objective:** Understand access modifiers, visibility of classes and methods, packages, imports and communication between multiple Java classes.

> 📝 Based on your Day 11 lecture transcript. Programs are reconstructed from Sir's explanations because the exact video frames were unavailable for verification. Additional explanations are marked with 💡.

---

# 🔐 1. What are Access Modifiers?

### 📖 Interview Definition

**Access modifiers** control where you can use a class, field, method or constructor.

They determine which parts of an application can access a particular programming element.

### 🧑‍🏫 Sir's Real-World Examples

#### 🅿️ Private Parking

- Only authorised people can park.
- Outsiders cannot use the parking area.
- Access is restricted.

#### 🌳 Public Park

- Members of the public can enter.
- Access is generally available to everyone.

#### 📱 Social Media Privacy

When you create a social media account, you can decide:

- Who can view your profile?
- Who can see your posts?
- Who can comment?
- Who can access your information?

Similarly, a Java developer decides which classes can access a particular variable, method or class.

---

# 🌳 2. Types of Access Modifiers

Java provides **four access levels**.

```mermaid
flowchart TD
    A["🔐 Java Access Modifiers"] --> B["🔴 private"]
    A --> C["🟠 default"]
    A --> D["🔵 protected"]
    A --> E["🟢 public"]

    B --> F["Within Declaring Class"]
    C --> G["Within Same Package"]
    D --> H["Same Package and Subclasses"]
    E --> I["Accessible Across Packages"]

    style A fill:#CE93D8,color:#000
    style B fill:#EF9A9A,color:#000
    style C fill:#FFCC80,color:#000
    style D fill:#90CAF9,color:#000
    style E fill:#A5D6A7,color:#000
```

| Modifier | Accessibility |
|---|---|
| 🔴 `private` | Within the declaring class and its enclosing class hierarchy of nested types |
| 🟠 Default | Within the same package |
| 🔵 `protected` | Same package and qualifying subclass access outside the package |
| 🟢 `public` | Across packages, subject to class and module accessibility |

### Increasing Order of Accessibility

**private → default → protected → public**

---

# 🛒 3. Sir's First Program — Order Management

Sir explained access modifiers using an e-commerce application.

### 📋 Requirement

- Create an `OrderManagement` class.
- Create a method named `placeOrder()`.
- Accept the item name as input.
- Create another class named `Driver`.
- Call the method from the Driver class.

---

## 📄 File 1 — OrderManagement.java

```java
class OrderManagement
{
    public void placeOrder(String itemName)
    {
        System.out.println("Placing order for " + itemName);
    }
}
```

## 📄 File 2 — Driver.java

```java
class Driver
{
    public static void main(String[] args)
    {
        System.out.println("Driver.main started");

        OrderManagement obj = new OrderManagement();

        obj.placeOrder("Laptop");

        System.out.println("Driver.main ended");
    }
}
```

### Compilation

```cmd
javac OrderManagement.java
javac Driver.java
```

Alternatively, compile both together.

```cmd
javac OrderManagement.java Driver.java
```

### Execution

```cmd
java Driver
```

### 🟢 Expected Output

```text
Driver.main started
Placing order for Laptop
Driver.main ended
```

---

# 🚀 4. How Two Java Classes Communicate

This is an important concept because Sir has now started writing programs using multiple Java files.

```mermaid
flowchart TD
    A["🚀 JVM Starts"] --> B["Driver Class"]
    B --> C["main Method"]
    C --> D["Create OrderManagement Object"]
    D --> E["obj.placeOrder"]
    
    subgraph ORDER["OrderManagement Class"]
        F["placeOrder Method"]
        G["Receive itemName = Laptop"]
        H["Print Placing order for Laptop"]
        F --> G --> H
    end

    E --> F
    H --> I["Return to Driver.main"]
    I --> J["Print Driver.main ended"]

    style A fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#FFE082,color:#000
    style ORDER fill:#E8F5E9,color:#000
    style H fill:#A5D6A7,color:#000
    style J fill:#80CBC4,color:#000
```

### 🧪 Dry Run

| Step | Statement | Internal Working |
|---|---|---|
| 1 | `java Driver` | JVM launches Driver |
| 2 | `main()` | Execution starts |
| 3 | First print statement | Prints start message |
| 4 | `new OrderManagement()` | Creates an object |
| 5 | `obj.placeOrder("Laptop")` | Invokes instance method |
| 6 | `itemName` | Receives Laptop |
| 7 | `println()` | Displays order information |
| 8 | Method completes | Control returns to main |
| 9 | Final print statement | Displays end message |

### ⭐ Important Understanding

Every Java class does not need a main method.

- `Driver` contains the application entry point.
- `OrderManagement` contains business functionality.
- `Driver` calls the required method through an object.

---

# 🟢 5. Public Access Modifier

### 📖 Interview Definition

The `public` access modifier provides the widest accessibility. A public member can be accessed from other classes and packages when its declaring type is accessible.

### Example

```java
class OrderManagement
{
    public void placeOrder(String itemName)
    {
        System.out.println(itemName);
    }
}
```

```java
class Driver
{
    public static void main(String[] args)
    {
        OrderManagement obj = new OrderManagement();

        obj.placeOrder("Mobile");
    }
}
```

### Output

```text
Mobile
```

✅ Compilation successful.

✅ Execution successful.

The public method is accessible from the Driver class.

---

# 🔴 6. Private Access Modifier

### 📖 Interview Definition

The `private` access modifier restricts direct access to members within their declaring class and associated nested classes.

Sir changed the access modifier of `placeOrder()` from public to private.

## 📄 OrderManagement.java

```java
class OrderManagement
{
    private void placeOrder(String itemName)
    {
        System.out.println("Placing order for " + itemName);
    }
}
```

## 📄 Driver.java

```java
class Driver
{
    public static void main(String[] args)
    {
        OrderManagement obj = new OrderManagement();

        obj.placeOrder("Laptop");
    }
}
```

### ❌ Compilation Error

```text
error: placeOrder(String) has private access
in OrderManagement
```

### Why?

- `placeOrder()` belongs to `OrderManagement`.
- The method is declared private.
- `Driver` is a separate class.
- Therefore, `Driver` cannot directly call the private method.

```mermaid
flowchart LR
    A["Driver Class"] --> B["OrderManagement Object"]
    B --> C{"Access Modifier?"}

    C -->|public| D["✅ Access Allowed"]
    C -->|private| E["❌ Compilation Error"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#A5D6A7,color:#000
    style E fill:#EF9A9A,color:#000
```

### 🧑‍🏫 Sir's Advice

Whenever a compilation error occurs, read:

- Filename.
- Line number.
- Error description.
- Which method or variable is causing the issue.
- Why access is restricted.

---

# 🔐 7. Can We Access a Private Method Inside the Same Class?

✅ Yes.

```java
class OrderManagement
{
    private void placeOrder(String itemName)
    {
        System.out.println("Placing order for " + itemName);
    }

    public static void main(String[] args)
    {
        OrderManagement obj = new OrderManagement();

        obj.placeOrder("Laptop");
    }
}
```

### Output

```text
Placing order for Laptop
```

### Why Does This Work?

Both the private method and the calling code belong to the same class.

| Access Location | Private Method |
|---|---|
| Same class | ✅ Allowed |
| Separate class in same package | ❌ Not allowed |
| Separate subclass | ❌ No direct access |
| Unrelated class in different package | ❌ Not allowed |

---

# 💰 8. Access Modifiers with Variables

Sir also demonstrated that access modifiers can control access to variables.

## 🟢 Public Variable

```java
class Account
{
    public int balance = 5000;
}
```

```java
class Driver
{
    public static void main(String[] args)
    {
        Account acc = new Account();

        System.out.println(acc.balance);
    }
}
```

### Output

```text
5000
```

## 🔴 Private Variable

```java
class Account
{
    private int balance = 5000;
}
```

```java
class Driver
{
    public static void main(String[] args)
    {
        Account acc = new Account();

        System.out.println(acc.balance);
    }
}
```

### Compilation Error

```text
balance has private access in Account
```

---

## 💡 Professional Approach — Controlled Access

Instead of exposing a balance directly, we can provide a public method to read it.

```java
class Account
{
    private int balance = 5000;

    public int getBalance()
    {
        return balance;
    }
}
```

```java
class Driver
{
    public static void main(String[] args)
    {
        Account acc = new Account();

        System.out.println(acc.getBalance());
    }
}
```

### Output

```text
5000
```

### 🎨 Internal Working

```mermaid
flowchart TD
    A["Driver Class"] --> B{"Access Account Balance"}

    B -->|acc.balance| C["❌ Direct Access Blocked"]
    B -->|acc.getBalance| D["✅ Public Method"]

    subgraph ACCOUNT["Account Class"]
        D --> E["🔐 private balance = 5000"]
        E --> F["return 5000"]
    end

    F --> G["Display 5000"]

    style A fill:#90CAF9,color:#000
    style C fill:#EF9A9A,color:#000
    style D fill:#A5D6A7,color:#000
    style ACCOUNT fill:#EDE7F6,color:#000
    style E fill:#FFE082,color:#000
```

This is an introduction to **Encapsulation**, an important OOP concept.

---

# 🧠 9. Object Creation and Memory Representation

Consider:

```java
OrderManagement obj = new OrderManagement();

obj.placeOrder("Laptop");
```

### Memory Representation

```mermaid
flowchart LR
    subgraph STACK["🔵 JVM Stack"]
        A["Driver.main Frame"]
        B["obj Reference"]
        C["placeOrder Frame"]
        D["itemName Reference"]
        A --> B
        C --> D
    end

    subgraph HEAP["🟢 Heap Memory"]
        E["OrderManagement Object"]
        F["Laptop String Object"]
    end

    B --> E
    D --> F

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#C8E6C9,color:#000
    style B fill:#CE93D8,color:#000
    style E fill:#FFE082,color:#000
```

### Important Points

- `obj` is a reference variable.
- `new OrderManagement()` creates an object.
- `obj.placeOrder()` calls the instance method.
- The method receives the String argument.
- Creating an object does not automatically provide access to its private members.

---

# 🟣 10. Introduction to the `this` Keyword

During the classroom discussion, Sir briefly explained the `this` keyword.

### 📖 Definition

`this` is a reference to the current object inside an instance method or constructor.

### Example

```java
class OrderManagement
{
    public void placeOrder()
    {
        System.out.println("Order placed");
    }

    public void processOrder()
    {
        this.placeOrder();
    }
}
```

Here:

```java
this.placeOrder();
```

calls the method on the current object.

We can also write:

```java
placeOrder();
```

When there is no ambiguity, Java implicitly uses the current object for this instance method call.

### 💡 Example with Variables

```java
class Account
{
    int balance;

    void setBalance(int balance)
    {
        this.balance = balance;
    }
}
```

| Expression | Meaning |
|---|---|
| `this.balance` | Instance variable |
| `balance` | Method parameter |

⚠️ `this` cannot be used inside a static method because a static method has no current object.

---

# 📦 11. What is a Package in Java?

### 📖 Interview Definition

A **package** groups related classes and interfaces under one name. It also lets different packages use the same simple class name.

### Why Do We Need Packages?

- Organise large applications.
- Avoid class name conflicts.
- Control accessibility.
- Improve maintainability.
- Group related functionality.
- Make classes easier to locate.

---

# 🛒 12. Sir's Real-World Example — Multiple User Classes

Sir explained that a large application may contain thousands of classes.

Consider an e-commerce application containing different types of users.

- Customer
- Retail user
- Reseller
- Marketplace user
- Administrator
- Super user

Different teams may want to create a class named `User`.

### ❌ Problem

If two top-level classes have the same name in the same package, Java cannot distinguish them.

### ✅ Solution — Different Packages

```mermaid
flowchart TD
    A["E-Commerce Application"] --> B["com.company.retail"]
    A --> C["com.company.reseller"]
    A --> D["com.company.admin"]

    B --> E["User.java"]
    C --> F["User.java"]
    D --> G["User.java"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#FFE082,color:#000
```

All three classes have the same simple name but different fully qualified names.

```java
com.company.retail.User

com.company.reseller.User

com.company.admin.User
```

✅ No naming conflict between these package declarations.

### 🧑‍🏫 Sir's Classroom Analogy

Suppose two students have the same name, Ajay.

To distinguish them, we can call them:

- Ajay B
- Ajay K

Similarly, packages help distinguish classes having the same name.

---

# 🌐 13. Package Naming Convention

Sir explained that package names commonly follow the reverse-domain naming convention.

### Example

Suppose a company's domain is:

```text
tcs.com
```

The corresponding package prefix could be:

```java
com.tcs
```

### Examples

```java
com.tcs.account

com.tcs.payment

com.kodewala.users

com.kodewala.account

com.kodewala.order
```

### Package Naming Rules and Conventions

- Use lowercase letters by convention.
- Separate package components using dots.
- Follow valid Java identifier rules.
- Avoid reserved keywords.
- Use meaningful names.
- Keep related classes together.

---

# 💻 14. How to Create a Package in Java

Sir created a package similar to the following.

```java
package com.kodewala.users;
```

### 📄 User.java

```java
package com.kodewala.users;

public class User
{
    public void displayUser()
    {
        System.out.println("Displaying user details");
    }
}
```

### Folder Structure

```mermaid
flowchart TD
    A["📁 Project"] --> B["📁 com"]
    B --> C["📁 kodewala"]
    C --> D["📁 users"]
    D --> E["📄 User.java"]

    style A fill:#FFE082,color:#000
    style B fill:#FFCC80,color:#000
    style C fill:#FFCC80,color:#000
    style D fill:#90CAF9,color:#000
    style E fill:#A5D6A7,color:#000
```

### Important Points

- Package declaration appears before import statements and class declarations.
- Comments can appear before the package declaration.
- The package name normally corresponds to the folder structure.

---

# 📥 15. What is an Import Statement?

### 📖 Interview Definition

An **import statement** lets you use a short type name such as `Scanner` instead of writing `java.util.Scanner` each time. Access rules still apply.

### Syntax

```java
import packageName.ClassName;
```

### Example

```java
import java.util.Scanner;
```

```java
import com.kodewala.account.Account;
```

### Without Import

```java
com.kodewala.account.Account acc =
        new com.kodewala.account.Account();
```

### With Import

```java
import com.kodewala.account.Account;
```

```java
Account acc = new Account();
```

Both approaches can refer to the same class.

> ⭐ Importing a class does not override its access restrictions.

---

# 🔥 16. Sir's Main Example — Accessing Classes from Different Packages

Sir created two packages:

- `com.kodewala.users`
- `com.kodewala.account`

### Project Structure

```mermaid
flowchart TD
    A["📁 Java Project"] --> B["📁 com"]
    B --> C["📁 kodewala"]

    C --> D["📁 users"]
    C --> E["📁 account"]

    D --> F["User.java"]
    E --> G["Account.java"]

    F -.->|import and access| G

    style A fill:#FFE082,color:#000
    style D fill:#90CAF9,color:#000
    style E fill:#CE93D8,color:#000
    style F fill:#A5D6A7,color:#000
    style G fill:#A5D6A7,color:#000
```

---

## 🔴 Case 1 — Class Without Import

### Account.java

```java
package com.kodewala.account;

public class Account
{
    public void displayAccount()
    {
        System.out.println("Account details");
    }
}
```

### User.java

```java
package com.kodewala.users;

public class User
{
    public static void main(String[] args)
    {
        Account acc = new Account();

        acc.displayAccount();
    }
}
```

### Compilation Error

```text
error: cannot find symbol

symbol: class Account
```

### Reason

`Account` belongs to another package, and its simple name has not been imported or otherwise made available.

### Solution

```java
import com.kodewala.account.Account;
```

---

## 🔴 Case 2 — Imported Class Without Public Modifier

### Account.java

```java
package com.kodewala.account;

class Account
{
    public void displayAccount()
    {
        System.out.println("Account details");
    }
}
```

### User.java

```java
package com.kodewala.users;

import com.kodewala.account.Account;

public class User
{
    public static void main(String[] args)
    {
        Account acc = new Account();

        acc.displayAccount();
    }
}
```

### Compilation Error

```text
Account is not public in com.kodewala.account;
cannot be accessed from outside package
```

### Reason

Although the class is imported, `Account` has default access.

Therefore, it cannot be used from another package.

---

## 🔴 Case 3 — Public Class but Default Method

```java
package com.kodewala.account;

public class Account
{
    void displayAccount()
    {
        System.out.println("Account details");
    }
}
```

Now the class is accessible, but the method has default access.

```java
acc.displayAccount();
```

### Compilation Error

```text
displayAccount() is not public in Account;
cannot be accessed from outside package
```

---

## 🟢 Case 4 — Public Class and Public Method

### 📄 Account.java

```java
package com.kodewala.account;

public class Account
{
    public void displayAccount()
    {
        System.out.println("Displaying account details");
    }
}
```

### 📄 User.java

```java
package com.kodewala.users;

import com.kodewala.account.Account;

public class User
{
    public static void main(String[] args)
    {
        Account acc = new Account();

        acc.displayAccount();
    }
}
```

### Output

```text
Displaying account details
```

✅ Class accessible.

✅ Method accessible.

✅ Program executes successfully.

---

# 🚀 17. How to Compile and Execute Packaged Java Programs

💡 **Practical Windows CMD example**

Assuming CMD is open in the project root containing the `com` folder.

### Step 1 — Compile Account.java

```cmd
javac com\kodewala\account\Account.java
```

### Step 2 — Compile User.java

```cmd
javac com\kodewala\users\User.java
```

### Step 3 — Execute User Class

```cmd
java com.kodewala.users.User
```

### Output

```text
Displaying account details
```

### Why Do We Provide the Complete Package Name?

Because the full identity of the class includes its package name.

```java
com.kodewala.users.User
```

This is called the **Fully Qualified Class Name (FQCN)**.

| Component | Value |
|---|---|
| Package | `com.kodewala.users` |
| Class | `User` |
| Fully qualified name | `com.kodewala.users.User` |

---

# 🟠 18. Default Access Modifier — Package-Private

### 📖 Interview Definition

An ordinary class member with no access modifier has **package-private** access. Code in the same package can use it directly.

### Example

```java
class Account
{
    int balance = 5000;

    void displayBalance()
    {
        System.out.println(balance);
    }
}
```

Here:

- `Account` → Default access.
- `balance` → Default access.
- `displayBalance()` → Default access.

### ⚠️ Important

We do not explicitly write the keyword `default` to declare package-private access.

### ❌ Incorrect

```java
default int balance = 5000;
```

### ✅ Correct

```java
int balance = 5000;
```

### Visual Representation

```mermaid
flowchart TD
    subgraph P1["📦 com.kodewala.account"]
        A["Account Class"]
        B["displayBalance — default"]
        C["Customer Class"]
        A --> B
        C -->|✅ Allowed| B
    end

    subgraph P2["📦 com.kodewala.users"]
        D["User Class"]
    end

    D -.->|❌ Blocked| B

    style P1 fill:#C8E6C9,color:#000
    style P2 fill:#BBDEFB,color:#000
    style B fill:#FFE082,color:#000
```

---

# 🔵 19. Protected Access Modifier

Sir briefly introduced protected access and mentioned that it would become clearer after learning inheritance.

### 📖 Interview Definition

The `protected` access modifier allows access within the same package and provides additional access to subclasses located in different packages, subject to Java's inheritance access rules.

### Accessibility

- Same class → ✅
- Same package → ✅
- Different package subclass → ✅ With restrictions
- Different package unrelated class → ❌

### 💡 Example Using Inheritance

#### Account.java

```java
package com.kodewala.account;

public class Account
{
    protected int balance = 5000;
}
```

#### SavingsAccount.java

```java
package com.kodewala.users;

import com.kodewala.account.Account;

public class SavingsAccount extends Account
{
    public void display()
    {
        System.out.println(balance);
    }

    public static void main(String[] args)
    {
        SavingsAccount obj = new SavingsAccount();

        obj.display();
    }
}
```

### Output

```text
5000
```

### Why Does This Work?

`SavingsAccount` inherits from `Account` using the `extends` keyword.

```mermaid
flowchart TD
    subgraph P1["Package 1 — account"]
        A["Parent Class • Account"]
        B["protected balance = 5000"]
        A --> B
    end

    subgraph P2["Package 2 — users"]
        C["Child Class • SavingsAccount"]
        D["Unrelated Class • User"]
    end

    C -->|extends| A
    C -->|✅ Inherited Access| B
    D -.->|❌ Blocked| B

    style P1 fill:#E1BEE7,color:#000
    style P2 fill:#BBDEFB,color:#000
    style B fill:#FFE082,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#EF9A9A,color:#000
```

⚠️ Outside the package, a subclass cannot freely access a protected instance member through an arbitrary parent-class object.

---

# 🔥 20. Complete Access Modifiers Comparison

⭐⭐⭐ **Most important table for Java interviews.**

| Access Location | 🔴 private | 🟠 default | 🔵 protected | 🟢 public |
|---|:---:|:---:|:---:|:---:|
| Same class | ✅ | ✅ | ✅ | ✅ |
| Different class, same package | ❌ | ✅ | ✅ | ✅ |
| Subclass, same package | ❌ | ✅ | ✅ | ✅ |
| Subclass, different package | ❌ | ❌ | ✅* | ✅ |
| Unrelated class, different package | ❌ | ❌ | ❌ | ✅ |

\* Protected access across packages follows inheritance restrictions. The table assumes ordinary separate classes and accessible declaring types.

### 🧠 Easy Memory Trick

| Modifier | Remember |
|---|---|
| 🔴 Private | My class |
| 🟠 Default | My package |
| 🔵 Protected | My package + subclasses |
| 🟢 Public | Across packages |

---

# 📊 21. Where Can We Apply Access Modifiers?

💡 **Additional Interview Preparation**

| Java Component | private | default | protected | public |
|---|:---:|:---:|:---:|:---:|
| Top-level class | ❌ | ✅ | ❌ | ✅ |
| Member nested class | ✅ | ✅ | ✅ | ✅ |
| Instance variable | ✅ | ✅ | ✅ | ✅ |
| Static variable | ✅ | ✅ | ✅ | ✅ |
| Ordinary class method | ✅ | ✅ | ✅ | ✅ |
| Ordinary class constructor | ✅ | ✅ | ✅ | ✅ |
| Local variable | ❌ | ❌ | ❌ | ❌ |

### ❓ Can We Declare a Top-Level Class Private?

```java
private class Account
{
}
```

❌ Compilation error.

Only `public` or package-private access is allowed for ordinary top-level classes.

### Can We Declare a Member Nested Class Private?

```java
class Bank
{
    private class Account
    {
    }
}
```

✅ Valid.

Sir mentioned that nested classes would be explained later.

---

# 🟤 22. Default Package vs Default Access Modifier

A student asked about programs where no package is declared.

These are two different concepts.

| Default Package | Default Access |
|---|---|
| No package declaration | No explicit access modifier |
| Also called unnamed package | Also called package-private |
| Describes package membership | Describes accessibility |

### Example

```java
class Student
{
    int age = 22;
}
```

Here:

- `Student` belongs to the unnamed package.
- `Student` has package-private access.
- `age` also has package-private access.

### Example with Named Package

```java
package com.kodewala.student;

class Student
{
    int age = 22;
}
```

Now the class belongs to a named package, while its access level remains package-private.

### ⚠️ Important Interview Point

```java
com.kodewala
```

and

```java
com.kodewala.account
```

are different packages.

A subpackage does not automatically receive package-private access to its parent package.

---

# 🙋 23. Student Doubts and Sir's Answers

## ❓ Q1. Is it compulsory for every class to contain main()?

No.

A Java application can contain hundreds of classes while only one selected entry point starts the application.

Other classes provide business functionality.

---

## ❓ Q2. Can we access a private method by creating an object?

An object of another class does not bypass private access restrictions.

```java
obj.privateMethod();
```

This fails when called from an unrelated class.

---

## ❓ Q3. What happens if we don't specify an access modifier?

For ordinary class members, Java provides package-private access.

---

## ❓ Q4. Can a class be private?

- Top-level class → ❌ No.
- Member nested class → ✅ Yes.

---

## ❓ Q5. Why does a Java program execute on one computer but fail on another?

Sir discussed checking the installed Java runtime version.

Possible reasons include:

- Incompatible Java versions.
- Missing dependencies.
- Incorrect classpath.
- Missing runtime components.
- Different environment configurations.

### Check Java Version

```cmd
java -version
```

### Check Compiler Version

```cmd
javac -version
```

💡 Example: A class compiled for Java 21 cannot normally run on a Java 17 runtime.

It may produce:

```text
UnsupportedClassVersionError
```

---

# 🎯 24. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What are access modifiers? | Mechanisms controlling accessibility of Java types and members. |
| 2 | How many access levels exist? | Four. |
| 3 | Which is the most restrictive modifier? | private |
| 4 | Which is the least restrictive modifier? | public |
| 5 | What is default access? | Package-private access. |
| 6 | Is default access explicitly written using `default`? | No. |
| 7 | Can a top-level class be private? | No. |
| 8 | Can a nested member class be private? | Yes. |
| 9 | Can a constructor be private? | Yes. |
| 10 | Can a local variable be public? | No. |
| 11 | Can private methods be accessed directly from unrelated classes? | No. |
| 12 | Can protected members be accessed outside their package? | Yes, through qualifying subclass access. |
| 13 | What is a package? | A namespace used to organise related Java types. |
| 14 | Why do we use packages? | Organisation, access control and avoiding naming conflicts. |
| 15 | What is an import statement? | Allows accessible types to be referenced using simple names. |
| 16 | Does importing a class bypass access restrictions? | No. |
| 17 | What is FQCN? | Fully Qualified Class Name. |
| 18 | Can two classes have the same name in different packages? | Yes. |
| 19 | Does every Java class need main()? | No. |
| 20 | What does `this` represent? | The current object. |

---

# 💻 25. Practice Programs for You

## 🟢 Practice 1 — Same Package Access

Create a package:

```java
package com.kodewala.bank;
```

Create two classes:

- `Account`
- `Driver`

Inside `Account`, declare:

```java
private int balance = 5000;

int accountNumber = 101;

protected int interestRate = 5;

public String bankName = "SBI";
```

Create an object inside `Driver` and check which variables are accessible.

---

## 🟢 Practice 2 — Different Package Access

Create the following packages:

```java
com.kodewala.bank
```

```java
com.kodewala.customer
```

Move the Driver class into the customer package and test all four access levels again.

---

## 🟡 Practice 3 — Order Management

Create three classes:

- `OrderManagement`
- `Payment`
- `Driver`

Create these methods:

```java
public void placeOrder()

private void validateOrder()

void cancelOrder()

protected void updateOrder()
```

Check which methods can be called from Driver.

---

## 🟡 Practice 4 — Predict Compilation

```java
class Account
{
    private int balance = 1000;

    public int getBalance()
    {
        return balance;
    }
}

class Driver
{
    public static void main(String[] args)
    {
        Account obj = new Account();

        System.out.println(obj.balance);

        System.out.println(obj.getBalance());
    }
}
```

### Questions

- Will this program compile?
- Which statement causes the problem?
- Will the second print statement execute?
- How can you correct the program?

<details>
<summary>💡 Show Answer</summary>

The program fails to compile because `balance` is private.

```java
System.out.println(obj.balance);
```

Remove this statement.

The remaining statement accesses the public method.

```java
System.out.println(obj.getBalance());
```

Output:

```text
1000
```

</details>

---

## 🔴 Practice 5 — Mini Banking Application

Create the following packages and classes.

```mermaid
flowchart TD
    A["com.kodewala"] --> B["account"]
    A --> C["transaction"]
    A --> D["application"]

    B --> E["Account.java"]
    C --> F["FundTransfer.java"]
    D --> G["Driver.java"]

    G -->|Calls| F
    F -->|Uses| E

    style A fill:#FFCC80,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#A5D6A7,color:#000
```

### Requirements

- Keep `balance` private.
- Create a public `getBalance()` method.
- Create a public `deposit()` method.
- Create a public `withdraw()` method.
- Access the account through another package.
- Observe what happens when public methods are changed to default.

---

# ⚡ 26. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| 🔴 `private` | Declaring class and associated nested types |
| 🟠 Default | Same package |
| 🔵 `protected` | Same package + qualifying subclass access |
| 🟢 `public` | Widest accessibility |
| Package-private | No explicit modifier |
| Top-level class | public or default |
| Member nested class | All four access levels |
| Local variables | No access modifiers |
| `package` | Organises classes |
| `import` | Allows simpler type names |
| FQCN | Package name + class name |
| `this` | Current object |
| `new` | Creates an object |
| `.` | Member access |
| `cannot find symbol` | Compiler cannot resolve a name |
| `has private access` | Private access restriction |
| `is not public` | Package-level accessibility restriction |

---

# 🧑‍🏫 27. Sir's Final Advice and Announcements

- Practise access modifiers using multiple Java files.
- Create different packages manually.
- Change access modifiers and observe compilation errors.
- Spend enough time understanding today's concepts.
- Maintain consistency in daily practice.
- Upcoming classes will begin using **Eclipse IDE**.
- Understand packages thoroughly because upcoming OOP concepts depend on them.

### 📝 Class Test Instructions

Sir announced a class test after the session.

- The test link and password would be shared in the group.
- Students should enter their proper names.
- Attempt questions independently.
- Avoid copying answers or using external help.
- Focus on conceptual understanding rather than marks.

---

# 🏆 Entire Day 11 in One Diagram

```mermaid
flowchart TD
    A["☕ Java Access Control"] --> B["Access Modifiers"]
    A --> C["Packages"]
    A --> D["Multiple Classes"]

    B --> E["🔴 private"]
    B --> F["🟠 default"]
    B --> G["🔵 protected"]
    B --> H["🟢 public"]

    E --> I["Within Class"]
    F --> J["Same Package"]
    G --> K["Package and Subclasses"]
    H --> L["Across Packages"]

    C --> M["Organise Classes"]
    C --> N["Prevent Naming Conflicts"]
    C --> O["Control Visibility"]

    D --> P["Create Object"]
    P --> Q["Check Accessibility"]
    Q --> R["Invoke Method"]

    style A fill:#FFCC80,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#80CBC4,color:#000
    style E fill:#EF9A9A,color:#000
    style F fill:#FFE082,color:#000
    style G fill:#90CAF9,color:#000
    style H fill:#A5D6A7,color:#000
```

> ⭐ **Most important takeaway:** As a Java backend developer, always provide the minimum accessibility required for a class, method or variable. Keep internal data private and expose necessary functionality through appropriate methods.

**✅ DAY 11 — COMPLETED**

---

[← Previous](09-Methods-Day-10.md) · [Class index](README.md) · [Next →](11-Eclipse-IDE-Demo-Day-12.md)
