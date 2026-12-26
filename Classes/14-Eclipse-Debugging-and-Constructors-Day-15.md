<a id="lesson-14"></a>

## 14 - Eclipse Debugging and Constructors - Day 15

[← Previous](13-Default-and-Parameterized-Constructors-Day-14.md) · [Class index](README.md) · [Next →](15-This-and-Super-Keywords-Day-16.md)

**📖 What is debugging?**

Debugging means finding why a program behaves differently from what you expect.

A **breakpoint** pauses the program. **Step Into** opens a call. **Step Over** runs the call and pauses at the next step in the current method.

**💡 Example** — Pause at `new User()`. Step into the constructor and watch how each field changes.

# ☕ DAY 15 — Java Eclipse Debugging and Constructor

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java — Constructors, Static Variables and Debugging

🎯 **Objective:** Understand constructor execution, object initialization, static vs instance variables and practical debugging using F5, F6, F7 and F8 in Eclipse.

> 📝 Based on your Day 15 lecture transcript. Programs are reconstructed from Sir's explanations. Exact video frames were unavailable for verification. Additional explanations are marked with 💡.

---

# 📚 1. Revision of Previous Class

Sir started the session by revising constructors and object creation.

| Concept | Meaning |
|---|---|
| Class | Blueprint of an object |
| Object | Instance of a class |
| Constructor | Initializes the state of an object |
| Default constructor | Automatically provided when no constructor is declared |
| Parameterized constructor | Accepts input values |
| `this` | Refers to the current object |
| `new` | Initiates object creation |
| Object class | Root class of the Java class hierarchy |

Sir explained that once we understand object creation properly, we can start developing more complex business logic.

---

# 🌳 2. Revision of Object Class

Sir explained that if an ordinary Java class does not explicitly specify a parent class, Java implicitly considers `Object` its superclass.

```java
class Invoice
{
}
```

Conceptually equivalent to:

```java
class Invoice extends Object
{
}
```

### 🎨 Hierarchy

```mermaid
flowchart TD
    A["java.lang.Object"] --> B["Invoice"]
    A --> C["Account"]
    A --> D["Product"]
    A --> E["Customer"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#80CBC4,color:#000
```

### ⚠️ Important Difference

| `Object` | Object |
|---|---|
| Name of a predefined Java class | Instance of a class |
| Present in `java.lang` | Created during program execution |
| Root of the class hierarchy | Represents an individual entity |

```java
Invoice inv = new Invoice();
```

Here, `Invoice` is the class, `inv` is the reference variable and `new Invoice()` creates an object.

---

# 🧾 3. Sir's Real-World Example — Invoice Generation

Sir explained constructor initialization using an e-commerce invoice.

Whenever a customer purchases a product, an invoice contains information such as:

- Invoice amount
- Item name
- Billing address
- Customer ID
- Customer name
- GST percentage

### Example

| Attribute | Customer 1 | Customer 2 |
|---|---|---|
| Amount | ₹1,80,000 | ₹5,000 |
| Item name | iPhone 18 | Oppo |
| Billing address | BTM Bangalore | Bangalore |
| Customer ID | C101 | C102 |
| Customer name | Afnan | Ajay |
| GST | 18% | 18% |

*These are classroom example values. Some customer details have been added for illustration.*

### 🧑‍🏫 Sir's Explanation

Whenever we generate an invoice, we need to create an object containing information specific to that invoice.

The class defines the structure, and the constructor initializes its data.

```mermaid
flowchart TD
    A["🧾 Invoice Class"] --> B["Invoice Object 1"]
    A --> C["Invoice Object 2"]

    B --> D["iPhone 18"]
    B --> E["Amount ₹180000"]
    B --> F["Customer C101"]

    C --> G["Oppo"]
    C --> H["Amount ₹5000"]
    C --> I["Customer C102"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style E fill:#FFE082,color:#000
    style H fill:#FFE082,color:#000
```

---

# 🔥 4. Revision of Default Constructor

Initially, suppose we create an Invoice class without writing any constructor.

```java
class Invoice
{
    int amount;

    String itemName;

    String billingAddress;

    String customerId;

    String customerName;
}
```

### Object Creation

```java
Invoice inv = new Invoice();
```

✅ Compilation successful.

### Why?

The compiler provides a default constructor because the programmer has not declared any constructor.

Conceptually:

```java
Invoice()
{
    super();
}
```

### Initial Object State

| Variable | Default Value |
|---|---|
| amount | 0 |
| itemName | null |
| billingAddress | null |
| customerId | null |
| customerName | null |

---

## ❌ What Happens After Adding a Parameterized Constructor?

```java
class Invoice
{
    int amount;

    Invoice(int amount)
    {
        this.amount = amount;
    }
}
```

Now:

```java
Invoice inv = new Invoice();
```

### Compilation Error

```text
The constructor Invoice() is undefined
```

### Reason

Once the developer declares a constructor, Java does not automatically provide an additional default constructor.

### ✅ Correct Object Creation

```java
Invoice inv = new Invoice(180000);
```

---

# 💻 5. Sir's Main Program — Invoice Constructor

Sir created a parameterized constructor containing five parameters.

- One integer.
- Four Strings.

## 📄 File 1 — Invoice.java

```java
package com.kodewala.constructor;

public class Invoice
{
    int amount;

    String itemName;

    String billingAddress;

    String customerId;

    String customerName;

    static int gst = 18;

    public Invoice(int _amount,
                   String _itemName,
                   String _billingAddress,
                   String _customerId,
                   String _customerName)
    {
        this.amount = _amount;

        this.itemName = _itemName;

        this.billingAddress = _billingAddress;

        this.customerId = _customerId;

        this.customerName = _customerName;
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
        Invoice inv = new Invoice(
                180000,
                "iPhone 18",
                "BTM Bangalore",
                "C101",
                "Afnan");

        Invoice inv1 = new Invoice(
                5000,
                "Oppo",
                "Bangalore",
                "C102",
                "Ajay");

        System.out.println("First Invoice");

        System.out.println(inv.amount);
        System.out.println(inv.itemName);
        System.out.println(inv.customerId);
        System.out.println(Invoice.gst);

        System.out.println("Second Invoice");

        System.out.println(inv1.amount);
        System.out.println(inv1.itemName);
        System.out.println(inv1.customerId);
        System.out.println(Invoice.gst);
    }
}
```

### 🟢 Expected Output

```text
First Invoice
180000
iPhone 18
C101
18
Second Invoice
5000
Oppo
C102
18
```

---

# 🔍 6. Understanding Invoice Object Creation

Consider:

```java
Invoice inv = new Invoice(
        180000,
        "iPhone 18",
        "BTM Bangalore",
        "C101",
        "Afnan");
```

### Statement Breakdown

| Component | Meaning |
|---|---|
| `Invoice` | Reference data type |
| `inv` | Reference variable |
| `=` | Assignment operator |
| `new` | Initiates object creation |
| `Invoice(...)` | Constructor invocation |
| `180000` | First argument of type int |
| `"iPhone 18"` | Second argument of type String |
| `"BTM Bangalore"` | Third argument |
| `"C101"` | Fourth argument |
| `"Afnan"` | Fifth argument |

### Constructor Selection

The compiler looks for a compatible constructor.

```java
Invoice(int, String, String, String, String)
```

Since the required constructor exists, compilation succeeds.

---

# 🧠 7. What Happens Internally During Object Creation?

### Step 1 — Class Initialization

Before the first Invoice object is created, Java initializes the class.

```java
static int gst = 18;
```

The shared GST field receives its initial value.

### Step 2 — Memory Allocation

Memory is allocated for the new Invoice object.

### Step 3 — Default Initialization

Instance fields initially receive default values.

```text
amount         = 0
itemName       = null
billingAddress = null
customerId     = null
customerName   = null
```

### Step 4 — Constructor Invocation

Arguments are supplied to the constructor parameters.

### Step 5 — Instance Variable Initialization

```java
this.amount = _amount;

this.itemName = _itemName;

this.billingAddress = _billingAddress;

this.customerId = _customerId;

this.customerName = _customerName;
```

### Step 6 — Reference Assignment

After successful object initialization, the reference is assigned to `inv`.

---

## 🎨 Complete Execution Flow

```mermaid
flowchart TD
    A["🚀 Driver.main"] --> B["Initialize Invoice Class"]
    B --> C["Static GST = 18"]
    C --> D["Allocate Invoice Object"]
    D --> E["Default Instance Field Values"]

    E --> F["Invoke Constructor"]
    F --> G["Initialize amount"]
    G --> H["Initialize itemName"]
    H --> I["Initialize billingAddress"]
    I --> J["Initialize customerId"]
    J --> K["Initialize customerName"]

    K --> L["Constructor Completes"]
    L --> M["Assign Reference to inv"]

    style A fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#EF9A9A,color:#000
    style F fill:#80CBC4,color:#000
    style M fill:#A5D6A7,color:#000
```

---

# 🧪 8. Constructor Dry Run

### First Invoice

```java
Invoice inv = new Invoice(
        180000, "iPhone 18",
        "BTM Bangalore", "C101", "Afnan");
```

| Execution Step | amount | itemName | customerId | customerName |
|---|---:|---|---|---|
| Default initialization | 0 | null | null | null |
| Assign amount | 180000 | null | null | null |
| Assign item name | 180000 | iPhone 18 | null | null |
| Assign billing address | 180000 | iPhone 18 | null | null |
| Assign customer ID | 180000 | iPhone 18 | C101 | null |
| Assign customer name | 180000 | iPhone 18 | C101 | Afnan |

The billing address is also assigned during its respective step.

### Second Invoice

```java
Invoice inv1 = new Invoice(
        5000, "Oppo",
        "Bangalore", "C102", "Ajay");
```

A separate object is created, containing independent instance fields.

### Final Values

| Variable | inv | inv1 |
|---|---|---|
| amount | 180000 | 5000 |
| itemName | iPhone 18 | Oppo |
| billingAddress | BTM Bangalore | Bangalore |
| customerId | C101 | C102 |
| customerName | Afnan | Ajay |
| gst | 18 | 18 |

---

# 🎨 9. Complete Stack and Heap Memory Diagram

```mermaid
flowchart LR
    subgraph STACK["🔵 Stack Memory"]
        A["inv Reference"]
        B["inv1 Reference"]
    end

    subgraph HEAP["🟢 Heap Memory"]
        subgraph FIRST["Invoice Object 1"]
            C["amount = 180000"]
            D["itemName = iPhone 18"]
            E["customerId = C101"]
            F["customerName = Afnan"]
        end

        subgraph SECOND["Invoice Object 2"]
            G["amount = 5000"]
            H["itemName = Oppo"]
            I["customerId = C102"]
            J["customerName = Ajay"]
        end
    end

    subgraph SHARED["🟣 Shared Class State"]
        K["Invoice.gst = 18"]
    end

    A --> FIRST
    B --> SECOND
    FIRST -.->|Shared| K
    SECOND -.->|Shared| K

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#E8F5E9,color:#000
    style FIRST fill:#A5D6A7,color:#000
    style SECOND fill:#FFE082,color:#000
    style SHARED fill:#E1BEE7,color:#000
    style K fill:#CE93D8,color:#000
```

💡 String references are represented using their values for simplicity. Billing addresses are omitted from the diagram for readability.

### Important Observations

- Two Invoice objects are created.
- Two separate references are maintained.
- The constructor executes twice.
- Every object receives its own instance fields.
- The static variable `gst` is shared.

---

# 🙋 10. Student Doubt — Is `this` Compulsory?

A student asked whether we always need to write `this` while assigning constructor parameters.

## 🟢 Case 1 — Different Variable Names

```java
class Invoice
{
    int amount;

    Invoice(int _amount)
    {
        amount = _amount;
    }
}
```

✅ Works successfully.

Because the instance variable and parameter have different names.

Java can identify the instance variable without explicitly writing `this`.

---

## 🔵 Case 2 — Using this

```java
class Invoice
{
    int amount;

    Invoice(int _amount)
    {
        this.amount = _amount;
    }
}
```

✅ Also works successfully.

Sir recommended this approach for better readability during learning.

---

## 🔴 Case 3 — Same Variable Names Without this

```java
class Invoice
{
    int amount;

    Invoice(int amount)
    {
        amount = amount;
    }
}
```

```java
Invoice inv = new Invoice(5000);

System.out.println(inv.amount);
```

### Output

```text
0
```

### Why?

The constructor parameter shadows the instance variable.

```java
amount = amount;
```

The parameter is assigned to itself.

The instance field remains at its default value.

---

## ✅ Correct Approach

```java
class Invoice
{
    int amount;

    Invoice(int amount)
    {
        this.amount = amount;
    }
}
```

### Output

```text
5000
```

### Comparison

| Statement | Result |
|---|---|
| `amount = _amount;` | ✅ Works |
| `this.amount = _amount;` | ✅ Works |
| `amount = amount;` | ❌ Incorrect initialization |
| `this.amount = amount;` | ✅ Works |

> ⭐ `this` refers to the current object and allows us to distinguish instance members from same-named local variables or parameters.

---

# 🔥 11. Static vs Instance Variables — Invoice Example

Sir used GST as an example of shared information.

Assume all invoices in this classroom example use the same GST percentage.

### Instance Variables

```java
int amount;

String itemName;

String billingAddress;

String customerId;

String customerName;
```

These values are specific to individual invoices.

### Static Variable

```java
static int gst = 18;
```

This value is shared across the class.

### Why Use Static?

Suppose we create 10,000 Invoice objects.

| Variable | Number of Copies |
|---|---:|
| amount | 10,000 |
| itemName | 10,000 |
| customerId | 10,000 |
| billingAddress | 10,000 |
| customerName | 10,000 |
| static gst | 1 |

Assuming one loaded Invoice class.

### 🧑‍🏫 Sir's Explanation

Different customers can have different names, addresses and purchase amounts.

When a value is genuinely common to all objects, we can consider making it static.

💡 In an actual invoicing application, tax rates may differ between products and dates. The example uses one shared rate to show Java behaviour.

---

# 🟣 12. Can We Change a Static Variable?

### ❓ Student Question

Can we modify the value of a static variable?

### 🧑‍🏫 Sir's Answer

Yes. A static variable can be modified unless it is declared `final` and has already been assigned.

### Example

```java
class Invoice
{
    static int gst = 18;

    public static void main(String[] args)
    {
        System.out.println(Invoice.gst);

        Invoice.gst = 28;

        System.out.println(Invoice.gst);
    }
}
```

### Output

```text
18
28
```

The shared value changes for the entire class.

### 🎨 Internal Working

```mermaid
flowchart TD
    A["Invoice Class"] --> B["Static GST = 18"]

    C["Invoice Object 1"] -.-> B
    D["Invoice Object 2"] -.-> B

    B --> E["Invoice.gst = 28"]

    E --> F["Shared GST = 28"]

    F --> G["Object 1 reads 28"]
    F --> H["Object 2 reads 28"]

    style A fill:#90CAF9,color:#000
    style B fill:#FFE082,color:#000
    style E fill:#CE93D8,color:#000
    style F fill:#A5D6A7,color:#000
```

---

## 💡 Static vs Final vs Static Final

| Feature | `static` | `final` | `static final` |
|---|---|---|---|
| Shared by class | ✅ | Only if also static | ✅ |
| Reassignable after initialization | ✅ | ❌ | ❌ |
| Common purpose | Shared information | Prevent reassignment | Shared constants |

```java
static int gst = 18;
```

Can be reassigned.

```java
static final int GST = 18;
```

Cannot be reassigned after initialization.

---

# 🚨 13. What Happens If We Initialize Static Variables Inside a Constructor?

A student asked whether a static variable can be initialized or assigned inside a constructor.

### Example

```java
class Invoice
{
    static int gst;

    Invoice(int gst)
    {
        Invoice.gst = gst;
    }
}
```

### Driver

```java
class Driver
{
    public static void main(String[] args)
    {
        Invoice inv1 = new Invoice(18);

        System.out.println(Invoice.gst);

        Invoice inv2 = new Invoice(28);

        System.out.println(Invoice.gst);
    }
}
```

### Output

```text
18
28
```

### 🧪 Dry Run

| Step | Shared gst |
|---|---:|
| Class initialization | 0 |
| First object created | 18 |
| Second object created | 28 |

### Why Is This Problematic?

Every constructor call modifies the same shared variable.

The second object's creation changes the value visible through the class for all objects.

Sir explained that information specific to an individual customer should usually be an instance variable.

### ⭐ Interview Point

Assigning a mutable static variable inside a constructor is legal Java, but it can produce unintended shared-state changes.

---

# ⏳ 14. When Are Static Variables Initialized?

### ❓ Student Question

When does a static variable get initialized?

### Explanation

Static field initializers execute during **class initialization**, before the first active use that triggers initialization.

For example:

```java
class Invoice
{
    static int gst = 18;

    Invoice()
    {
        System.out.println("Constructor called");
    }
}
```

```java
Invoice inv1 = new Invoice();

Invoice inv2 = new Invoice();
```

### Execution Order

```mermaid
flowchart TD
    A["First Active Use of Invoice"] --> B["Class Initialization"]
    B --> C["Initialize static gst = 18"]
    C --> D["Create Object 1"]
    D --> E["Execute Constructor"]
    E --> F["Create Object 2"]
    F --> G["Execute Constructor Again"]

    style A fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#FFE082,color:#000
    style F fill:#FFE082,color:#000
    style E fill:#A5D6A7,color:#000
    style G fill:#A5D6A7,color:#000
```

| Activity | Number of Executions |
|---|---:|
| Static initialization | Once |
| Object creation | Twice |
| Constructor execution | Twice |

---

# 🐞 15. Eclipse Debugging — Practical Demonstration

This was the second major topic of today's lecture.

### 📖 Interview Definition

**Debugging** means checking a running program to find why its result differs from the expected result. Watch the values change as you move through the code.

### Why Do We Debug?

- Understand program execution.
- Inspect variable values.
- Track object initialization.
- Identify incorrect business logic.
- Understand method calls.
- Find the root cause of application problems.

### 🧑‍🏫 Sir's Advice

Every program you write should be debugged during the learning stage.

Simply getting the expected output does not prove that you understand how the application works internally.

---

# 🔵 16. What is a Breakpoint?

A **breakpoint** is a marker placed on an executable statement where the debugger suspends program execution.

### How to Add a Breakpoint

- Double-click the left margin beside the line number.
- Alternatively, right-click the margin and select **Toggle Breakpoint**.
- Shortcut — `Ctrl + Shift + B`.

### Start Debugging

**Right-click Driver.java → Debug As → Java Application**

### Remove All Breakpoints

Open the **Breakpoints** view and select **Remove All Breakpoints**.

---

# 🔥 17. F5 vs F6 vs F7 vs F8

⭐⭐⭐ **Most important practical concept of today's lecture.**

| Shortcut | Name | Purpose |
|---|---|---|
| 🟢 `F5` | Step Into | Enter the method or constructor being called |
| 🔵 `F6` | Step Over | Run the current statement without normally entering called methods |
| 🟠 `F7` | Step Return | Complete the current method and return to its caller |
| 🟣 `F8` | Resume | Continue until the next breakpoint or termination |

These are the standard Eclipse Java debugging shortcuts discussed in class.

---

## 🟢 F5 — Step Into

Suppose execution is suspended here:

```java
Invoice inv = new Invoice(5000);
```

Press **F5**.

Control enters the constructor.

```java
Invoice(int amount)
{
    this.amount = amount;
}
```

### When Should You Use F5?

- Understand constructor assignments.
- Inspect method parameters.
- Investigate method implementation.
- Follow business logic inside another method.

---

## 🔵 F6 — Step Over

```java
int amount = 200;

System.out.println(amount);

doSomething();
```

Pressing F6 runs the current statement and normally moves to the next statement.

If the current statement calls a method, F6 usually completes that method without stepping through its internal statements.

⚠️ An active breakpoint inside the method can still suspend execution.

---

## 🟠 F7 — Step Return

Suppose you entered a method containing 500 lines.

After checking the first few lines, you realise the method is working correctly.

Instead of pressing F6 hundreds of times, press **F7**.

The debugger runs the remaining method and normally returns to the caller.

### Important

F7 does not cancel or skip the remaining business logic. It allows the remaining code to execute.

---

## 🟣 F8 — Resume

F8 allows the program to continue executing until:

- Another breakpoint is reached.
- Another configured suspension occurs.
- The application terminates.

### Easy Memory Trick

| Key | Remember |
|---|---|
| F5 | Go inside |
| F6 | Go next |
| F7 | Come outside |
| F8 | Continue running |

---

# 📲 18. Sir's Second Program — Notification Service

Sir created a notification service to show debugging and method execution.

### Real-World Requirement

Whenever a customer performs an activity on an e-commerce application, the system may send notifications through:

- SMS
- Email
- WhatsApp

Examples:

- Order placed.
- Payment completed.
- Product delivered.
- Order returned.

### Application Design

```mermaid
flowchart TD
    A["🛒 Order Placed"] --> B["NotificationService"]
    B --> C["sendNotification"]
    C --> D{"Notification Type?"}
    D -->|SMS| E["sendSMS"]
    D -->|EMAIL| F["sendEmail"]
    D -->|Other| G["sendWhatsApp"]

    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#FFE082,color:#000
    style E fill:#A5D6A7,color:#000
    style F fill:#FFCC80,color:#000
    style G fill:#80CBC4,color:#000
```

Sir used `if-else` and `equals()` in this program but mentioned that these concepts would be explained separately in upcoming classes.

The main objective was debugging.

---

# 💻 19. Complete Notification Service Program

## 📄 File 1 — NotificationService.java

```java
package com.kodewala.notification;

public class NotificationService
{
    public void sendNotification(String _type)
    {
        System.out.println("sendNotification started");

        if ("SMS".equals(_type))
        {
            sendSMS();
        }
        else if ("EMAIL".equals(_type))
        {
            sendEmail();
        }
        else
        {
            sendWhatsApp();
        }

        System.out.println("sendNotification ended");
    }

    private void sendSMS()
    {
        System.out.println("SMS started");

        System.out.println("Sending SMS");

        System.out.println("SMS ended");
    }

    private void sendEmail()
    {
        System.out.println("Email started");

        System.out.println("Sending Email");

        System.out.println("Email ended");
    }

    private void sendWhatsApp()
    {
        System.out.println("WhatsApp started");

        System.out.println("Sending WhatsApp");

        System.out.println("WhatsApp ended");
    }
}
```

## 📄 File 2 — Driver.java

```java
package com.kodewala.notification;

public class Driver
{
    public static void main(String[] args)
    {
        NotificationService obj =
                new NotificationService();

        obj.sendNotification("SMS");

        obj.sendNotification("EMAIL");

        obj.sendNotification("WHATSAPP");
    }
}
```

### 🟢 Expected Output

```text
sendNotification started
SMS started
Sending SMS
SMS ended
sendNotification ended

sendNotification started
Email started
Sending Email
Email ended
sendNotification ended

sendNotification started
WhatsApp started
Sending WhatsApp
WhatsApp ended
sendNotification ended
```

Blank lines are added for readability. This classroom program simulates notifications using print statements.

---

# 🔍 20. Understanding the Notification Program

## A. Why is sendNotification() Public?

```java
public void sendNotification(String _type)
```

Because another class, such as `Driver`, needs to call this method.

## B. Why Are Other Methods Private?

```java
private void sendSMS()

private void sendEmail()

private void sendWhatsApp()
```

These methods represent internal implementation details.

The calling class only needs to specify which notification it wants.

### 🎨 Access Representation

```mermaid
flowchart TD
    A["Driver Class"] --> B["Public sendNotification"]

    subgraph SERVICE["NotificationService"]
        B --> C["🔐 private sendSMS"]
        B --> D["🔐 private sendEmail"]
        B --> E["🔐 private sendWhatsApp"]
    end

    A -.->|Direct Access Blocked| C
    A -.->|Direct Access Blocked| D
    A -.->|Direct Access Blocked| E

    style A fill:#90CAF9,color:#000
    style B fill:#A5D6A7,color:#000
    style SERVICE fill:#EDE7F6,color:#000
    style C fill:#EF9A9A,color:#000
    style D fill:#EF9A9A,color:#000
    style E fill:#EF9A9A,color:#000
```

💡 This is a practical introduction to **encapsulation and implementation hiding**.

---

## C. What is equals()?

```java
"SMS".equals(_type)
```

The `equals()` method compares String contents.

```java
"SMS".equals("SMS");     // true

"SMS".equals("EMAIL");   // false

"SMS".equals("sms");     // false
```

String comparison using `equals()` is case-sensitive.

💡 The program follows Sir's demonstration by sending other values to the WhatsApp branch. In a real application, unsupported notification types should be validated explicitly.

---

# 🧪 21. Complete Notification Program Dry Run

## 🟢 First Call

```java
obj.sendNotification("SMS");
```

| Step | Operation | Result |
|---|---|---|
| 1 | `_type` receives value | SMS |
| 2 | `"SMS".equals(_type)` | true |
| 3 | Call `sendSMS()` | SMS method executes |
| 4 | Method completes | Returns to sendNotification |
| 5 | Print ending message | Method ends |
| 6 | Return to main | Next statement executes |

## 🔵 Second Call

```java
obj.sendNotification("EMAIL");
```

| Condition | Result |
|---|---|
| `"SMS".equals(_type)` | false |
| `"EMAIL".equals(_type)` | true |
| Method called | `sendEmail()` |

## 🟣 Third Call

```java
obj.sendNotification("WHATSAPP");
```

| Condition | Result |
|---|---|
| `"SMS".equals(_type)` | false |
| `"EMAIL".equals(_type)` | false |
| Else block | Executes |
| Method called | `sendWhatsApp()` |

---

# 🎨 22. Complete Method Execution Sequence

```mermaid
sequenceDiagram
    participant D as Driver.main
    participant N as sendNotification
    participant S as sendSMS
    participant E as sendEmail
    participant W as sendWhatsApp

    D->>N: SMS
    activate N
    N->>S: Call sendSMS
    activate S
    S-->>N: Return
    deactivate S
    N-->>D: Return
    deactivate N

    D->>N: EMAIL
    activate N
    N->>E: Call sendEmail
    activate E
    E-->>N: Return
    deactivate E
    N-->>D: Return
    deactivate N

    D->>N: WHATSAPP
    activate N
    N->>W: Call sendWhatsApp
    activate W
    W-->>N: Return
    deactivate W
    N-->>D: Return
    deactivate N
```

### Important Observation

The same `NotificationService` object is used three times.

| Component | Count |
|---|---:|
| NotificationService objects created | 1 |
| Constructor executions | 1 |
| Calls to sendNotification | 3 |
| Calls to sendSMS | 1 |
| Calls to sendEmail | 1 |
| Calls to sendWhatsApp | 1 |

---

# 🧠 23. Stack Memory During Notification Execution

When the following statement executes:

```java
obj.sendNotification("SMS");
```

The method calls `sendSMS()` internally.

### Stack Representation

```mermaid
flowchart BT
    subgraph STACK["🔵 JVM Stack"]
        A["Frame 1 • Driver.main"]
        B["Frame 2 • sendNotification"]
        C["Frame 3 • sendSMS"]

        A --> B
        B --> C
    end

    subgraph HEAP["🟢 Heap Memory"]
        D["NotificationService Object"]
    end

    A -.->|obj| D
    B -.->|this| D
    C -.->|this| D

    style STACK fill:#BBDEFB,color:#000
    style A fill:#90CAF9,color:#000
    style B fill:#CE93D8,color:#000
    style C fill:#FFE082,color:#000
    style HEAP fill:#C8E6C9,color:#000
```

### Stack Execution Order

| Stage | Active Frames — Bottom to Top |
|---|---|
| Main starts | main |
| Notification method called | main → sendNotification |
| SMS method called | main → sendNotification → sendSMS |
| SMS completes | main → sendNotification |
| Notification completes | main |
| Application completes | Main frame removed |

The stack follows **LIFO — Last In, First Out**.

---

# 🐞 24. Practical Debugging Exercise — F5, F6, F7 and F8

This is the exercise Sir asked everyone to perform.

## Step 1 — Apply Breakpoints

### Breakpoint 1

Inside `Driver.java`:

```java
obj.sendNotification("SMS");
```

### Breakpoint 2

Inside `NotificationService.java`:

```java
System.out.println("SMS started");
```

### Breakpoint 3

```java
System.out.println("Email started");
```

### Breakpoint 4

```java
System.out.println("WhatsApp started");
```

---

## Step 2 — Start Debugging

**Right-click Driver.java → Debug As → Java Application**

## Step 3 — Follow This Sequence

| Step | Press | Expected Behaviour |
|---|---|---|
| 1 | F5 | Enter `sendNotification()` |
| 2 | F6 | Execute the start message |
| 3 | F6 | Evaluate the SMS condition |
| 4 | F5 | Enter `sendSMS()` |
| 5 | F6 | Execute the first SMS statement |
| 6 | F7 | Complete sendSMS and return |
| 7 | F8 | Continue until the next active breakpoint |
| 8 | F6 | Execute a statement inside Email |
| 9 | F7 | Return from the Email method |
| 10 | F8 | Continue to the WhatsApp breakpoint |
| 11 | F8 | Complete the program |

Exact stopping positions can vary slightly depending on breakpoint placement and Eclipse settings.

---

# 🏢 25. Real-World Industry Example — Debugging Customer Complaints

Sir explained why debugging is essential for backend developers.

## Scenario 1 — Customer Cannot Place an Order

A customer contacts support and says:

> I am unable to place an order.

A developer investigates:

- Customer information.
- Delivery address.
- Product availability.
- Country restrictions.
- Application conditions.
- Business validation rules.

After checking the internal state, the developer may discover that the requested delivery location is unsupported.

---

## Scenario 2 — Customer Is Not Receiving WhatsApp Notifications

The customer complains:

> My friend receives WhatsApp notifications, but I receive only emails.

### Developer's Investigation

```mermaid
flowchart TD
    A["Customer Complaint"] --> B["Reproduce Issue"]
    B --> C["Apply Breakpoint"]
    C --> D["Inspect User Preferences"]
    D --> E{"WhatsApp Enabled?"}
    E -->|Yes| F["Investigate Notification Service"]
    E -->|No| G["Identify Preference Issue"]
    G --> H["Explain Required Setting"]

    style A fill:#EF9A9A,color:#000
    style C fill:#90CAF9,color:#000
    style D fill:#CE93D8,color:#000
    style E fill:#FFE082,color:#000
    style G fill:#FFCC80,color:#000
    style H fill:#A5D6A7,color:#000
```

The developer discovers that the customer has enabled only email notifications.

The application may be functioning correctly according to the customer's configuration.

### ⭐ Important Learning

Debugging helps determine whether the problem is caused by:

- Incorrect code.
- Incorrect input.
- User configuration.
- Missing information.
- Business rules.
- Unexpected application state.

---

# 🙋 26. Student Doubts and Debugging Problems

## ❓ Q1. Does applying a breakpoint change execution order?

**Sir's Answer:** No.

A breakpoint suspends execution so the developer can inspect the application's internal state.

The normal logical execution sequence remains the same for these examples.

---

## ❓ Q2. Why is my breakpoint not getting hit?

During screen sharing, Sir identified that a student had written a method but never called it.

```java
class Demo
{
    public void display()
    {
        System.out.println("Hello");
    }

    public static void main(String[] args)
    {
        Demo obj = new Demo();
    }
}
```

A breakpoint inside `display()` will not be reached.

### Correct Program

```java
class Demo
{
    public void display()
    {
        System.out.println("Hello");
    }

    public static void main(String[] args)
    {
        Demo obj = new Demo();

        obj.display();
    }
}
```

Now the method is called, and the breakpoint can be reached.

---

## ❓ Q3. Does Every Class Require main()?

No.

Sir explained that students should avoid putting everything inside one class.

### Recommended Structure

| Class | Responsibility |
|---|---|
| Driver | Starts application execution |
| Invoice | Represents invoice information |
| NotificationService | Handles notification logic |

---

## ❓ Q4. What if F5, F6, F7 and F8 Are Not Working?

💡 **Additional troubleshooting for your Windows laptop**

- Try `Fn + F5`, `Fn + F6`, `Fn + F7`, `Fn + F8`.
- Check whether Function Lock is enabled.
- Ensure the application is suspended during debugging.
- Select the correct thread and stack frame.
- Use the debugging toolbar buttons.
- Check **Window → Preferences → General → Keys**.

---

# 🎯 27. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What is debugging? | Analysing runtime behaviour to identify problems. |
| 2 | What is a breakpoint? | A marker that suspends program execution. |
| 3 | What is Step Into? | Enters the called method or constructor. |
| 4 | What is Step Over? | Runs the current statement without normally entering called methods. |
| 5 | What is Step Return? | Completes the current method and returns to its caller. |
| 6 | What is Resume? | Continues execution until another suspension or termination. |
| 7 | Does a breakpoint call a method automatically? | No. |
| 8 | Can a static variable be modified? | Yes, unless reassignment is prohibited by `final`. |
| 9 | When are static field initializers executed? | During class initialization. |
| 10 | Can we assign a static variable inside a constructor? | Yes, if it is mutable. |
| 11 | How many copies of a static variable exist? | One per loaded class. |
| 12 | Does every object have separate instance variables? | Yes. |
| 13 | Is `this` always compulsory? | No, but it resolves field shadowing. |
| 14 | What happens in `amount = amount` with a same-named parameter? | The parameter is assigned to itself. |
| 15 | What does `equals()` compare for Strings? | String contents. |
| 16 | Can a public method call a private method of the same class? | Yes. |
| 17 | What is the purpose of private methods? | Restrict access to internal implementation details. |
| 18 | Why does a breakpoint sometimes remain inactive? | The relevant execution path may never be reached. |
| 19 | What decides which constructor is selected? | Compatible argument types, number and order. |
| 20 | What is the root class of Java's class hierarchy? | `java.lang.Object`. |

---

# 📝 28. Practice Programs for You

## 🟢 Practice 1 — Invoice Application

Create three Invoice objects with different:

- Amounts
- Item names
- Billing addresses
- Customer IDs
- Customer names

Maintain a common static field.

Debug each constructor invocation.

---

## 🟢 Practice 2 — Static Variable Prediction

```java
class Test
{
    static int x = 10;

    int y = 20;

    public static void main(String[] args)
    {
        Test t1 = new Test();

        Test t2 = new Test();

        t1.y = 100;

        Test.x = 500;

        System.out.println(Test.x);

        System.out.println(t1.y);

        System.out.println(t2.y);
    }
}
```

<details>
<summary>💡 Show Answer</summary>

```text
500
100
20
```

`x` is shared, while `y` belongs to each object independently.

</details>

---

## 🟡 Practice 3 — Payment Service

Create a `PaymentService` class with:

```java
public void makePayment(String type)

private void payUsingUPI()

private void payUsingCard()

private void payUsingNetBanking()
```

Simulate each operation with print statements and practise all four debugging shortcuts.

---

## 🟠 Practice 4 — Constructor Debugging

Create a `Student` class containing:

```java
String name;
int rollNumber;
String branch;

static String collegeName = "ABC College";
```

Create three objects.

Observe:

- Default instance field values.
- Constructor parameter values.
- Changes in `this`.
- Shared college name.
- Independent student information.

---

## 🔴 Practice 5 — Predict the Output

```java
class Demo
{
    static int count = 0;

    Demo()
    {
        count++;
    }

    public static void main(String[] args)
    {
        Demo d1 = new Demo();

        Demo d2 = new Demo();

        Demo d3 = new Demo();

        System.out.println(Demo.count);
    }
}
```

<details>
<summary>💡 Show Answer and Dry Run</summary>

### Output

```text
3
```

| Operation | count |
|---|---:|
| Class initialization | 0 |
| First object creation | 1 |
| Second object creation | 2 |
| Third object creation | 3 |

The constructor executes three times, updating the same static variable.

</details>

---

# ⚡ 29. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| Constructor | Initializes object state |
| `new` | Initiates object creation |
| `this` | Current object |
| Instance variable | Separate copy per object |
| Static variable | Shared class-level copy |
| `final` | Prevents reassignment after initialization |
| `static final` | Shared non-reassignable field |
| Static initialization | During class initialization |
| Object memory | Heap |
| Method frames | Stack |
| `equals()` | String content comparison |
| Breakpoint | Suspends execution |
| `F5` | Step Into |
| `F6` | Step Over |
| `F7` | Step Return |
| `F8` | Resume |
| `F11` | Debug |
| `Ctrl + F2` | Terminate |
| `Ctrl + Shift + B` | Toggle breakpoint |

---

# 🏆 Sir's Final Advice

- Spend today's practice time understanding debugging deeply.
- Debug every program you write.
- Understand execution flow instead of memorising output.
- Learn how to inspect object and variable values.
- Practise F5, F6, F7 and F8 repeatedly.
- Make sure methods are actually being called.
- Avoid writing all functionality inside `main()`.
- Develop confidence in sharing your screen and explaining problems.
- Understand why a problem occurs before attempting to fix it.

Sir strongly emphasised that good debugging skills make a developer significantly more effective in real-world projects.

> ⭐ **Most important takeaway:** A good Java developer should be able to trace execution from `main()` into constructors and methods, inspect object state, identify incorrect values and explain the root cause of a problem.

**✅ DAY 15 — COMPLETED**

---

[← Previous](13-Default-and-Parameterized-Constructors-Day-14.md) · [Class index](README.md) · [Next →](15-This-and-Super-Keywords-Day-16.md)
