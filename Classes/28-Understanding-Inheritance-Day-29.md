<a id="lesson-28"></a>

## 28 - Understanding Inheritance - Day 29

[← Previous](27-Encapsulation-Day-28.md) · [Class index](README.md) · [Next →](29-Deep-Dive-into-Inheritance-Day-30.md)

**📖 What is inheritance?**

Inheritance lets a child class use fields and methods it inherits from a parent class.

Use `extends` for an **is-a** relationship. A class can directly extend only one class.

**💡 Example** — A `Car` is a `Vehicle`. A car has an engine, so keep an `Engine` field inside `Car`.

# ☕ Understanding Inheritance day 29

**Kodewala • Core Java • OOP**

**Why does adding `extends Product` sometimes make a perfectly valid class stop compiling?** A student hit that problem while adding size and colour to a clothing product. The fields were fine. The constructor Java supplied was trying to call a parent constructor that did not exist. [Jump to the fix](#lesson-28-constructor).

> **Interview answer** — Inheritance is an object-oriented mechanism through which a subclass derives from a superclass and inherits eligible fields and methods. In Java we use `extends` to establish an **IS-A** relationship. The subclass can reuse existing behaviour, add its own features and override eligible instance methods. For example, a savings account is an account, so it can reuse the common account-opening process.

[Recap](#lesson-28-recap) · [Why reuse matters](#lesson-28-reuse) · [IS-A vs HAS-A](#lesson-28-isa) · [Savings account](#lesson-28-account) · [Employee and Manager](#lesson-28-employee) · [Product project](#lesson-28-product) · [Constructor error](#lesson-28-constructor) · [Interview revision](#lesson-28-revision)

**Source note** — These notes follow the available auto-captions from the opening recap through the last student question.

The full-size Word slide confirmed the security highlight, reusability discussion and SMS/email requirement.

Six timeline previews showed further Word notes and Eclipse demonstrations.

The full-size screen stayed on the same slide while seeking, so the small editor and console text could not be verified line by line.

The code is reconstructed from the lesson, with additional exercises identified separately.

Outputs were captured on Java 21.

Notification and banking examples only print messages.

**Run the examples** — Each numbered program stands alone.

Save the entire Java block with the first class name as its filename.

For example, run `javac AccountDriver.java` followed by `java AccountDriver`.

In Eclipse, select the class with `main` and choose **Run As → Java Application**.

The companion ZIP contains the runnable files and separate examples of compiler errors.

<a id="lesson-28-recap"></a>

## 1 🔐 Day 28 recap · From whom are we hiding data?

Sir opened with a question a student had raised.

If the developer can see the balance in the source code, how can it be hidden?

The answer depends on **who is trying to access the field**.

Java checks whether the calling code has permission to access it. A programmer reading the file can still see the declaration.

**Encapsulation** groups data and the operations that manage it in one class. Private fields and carefully chosen methods let the owning class control state changes.

| Term | Meaning in the classroom example |
|---|---|
| Field | The balance stored for an account |
| Getter | A method that returns the current value to a caller |
| Setter or mutator | A method that changes state. A debit is a specific kind of mutator. |
| Controlled access | The account checks conditions before changing money. |
| Direct access | A caller writes a value to the field without going through the checks. |

Sir used PhonePe as an analogy. A friend trying to transfer ₹10,000 needs enough balance.

The app can request a transaction.

It should have no general operation that replaces a bank balance with any chosen number.

### Program 1 · A controlled debit

```java
class BalanceDriver {
    public static void main(String[] args) {
        Wallet friend = new Wallet(10_000);
        System.out.println(friend.debit(10_001));
        System.out.println(friend.getBalance());
        System.out.println(friend.debit(10_000));
        System.out.println(friend.getBalance());
    }
}
class Wallet {
    private int balance;
    Wallet(int opening) {
        if (opening < 0) throw new IllegalArgumentException();
        balance = opening;
    }
    public boolean debit(int amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }
    public int getBalance() { return balance; }
}
```

**Output**

```text
false
10000
true
0
```

**Dry run** — The first request exceeds the available amount by ₹1.

The early return leaves ₹10,000 untouched.

The second request equals the balance, so the debit succeeds and leaves zero.

The caller can read the result through `getBalance()`. A direct assignment such as `friend.balance = 50000;` fails compilation.

**Connection to today's class** — Suppose a specialized account needs the same debit rule. Can we let it reuse the method while the balance stays private? Yes. Program 7 shows exactly how.

<a id="lesson-28-reuse"></a>

## 2 📩 The manager's request · Add SMS and email updates

The instructor's slide introduced a notification requirement.

Imagine joining a team whose application has been running for five to seven years.

The new order module needs to send SMS and email updates. A different module may already have a working notification service.

**Reusability** means using an existing implementation to solve another suitable requirement, without maintaining another copy of the same logic.

Sir compared it with repeatedly filling a water bottle someone else manufactured.

### Why the team searches the existing system first

| Decision | Build from scratch | Reuse a suitable existing implementation |
|---|---|---|
| Development | Write the delivery logic | Connect the order flow to an existing operation |
| Testing | Test delivery behaviour and integration | Retest the new integration and any changed assumptions |
| Reliability | New code may encounter unfamiliar production cases | Existing behaviour has a track record, with limits that still need checking |
| Cost | Includes development, testing, fixes and release coordination | Usually less duplicated effort when the existing contract fits |
| Maintenance | Two implementations can drift apart | A common fix can benefit several callers |

**Sir's time estimate** — He contrasted roughly two months of development and stabilization with around five to seven days for a suitable reuse case.

These were examples for discussion.

Actual timelines depend on integration work, testing and release schedules.

### What happens between writing code and releasing it?

```mermaid
flowchart TD
    A["Develop order updates"] --> B["QA tests the feature"]
    B --> C{"Defect found?"}
    C -->|Yes| D["Developer fixes it"]
    D --> B
    C -->|No| E["System integration testing"]
    E --> F["User acceptance testing"]
    F --> G["Pre-production checks"]
    G --> H{"Release slot available?"}
    H -->|Yes| I["Production rollout"]
    H -->|Urgent change first| J["Integrate changes and retest"]
    J --> E
    style D fill:#fee2e2,color:#7f1d1d
    style I fill:#dcfce7,color:#14532d
```

- **QA** checks expected behaviour and edge cases. Sir described several rounds of finding bugs, returning code and verifying fixes.
- **System integration testing** checks whether modules work together. An order may be saved correctly while its notification still fails.
- **UAT** means user acceptance testing. Business representatives check whether the delivered behaviour satisfies their requirements.
- **Pre-production** is an environment used for final checks before live deployment. **Production** is the live system customers use.
- **Release coordination** can delay finished work. Sir compared a shared release path to a railway track. An urgent train gets priority. A waiting team may need to incorporate that release and test again.

**Class discussion about trust** — Sir used the evolution of e-commerce order failures and missed emails to explain why reliability takes time.

He joked that even a simple addition can seem to produce the wrong result after deployment.

His point was that real input and integration scenarios can surprise developers.

Consistent delivery builds trust, which can lead to more work.

**Engineering clarification** — Sir's advice about leaving working systems alone is useful when deciding whether a rewrite is justified.

Known defects still deserve assessment and a tested fix. A proven component also needs tests for its new use.

### Program 2 · Reuse without a misleading inheritance relationship

**Added design example** — The lecture used notifications to motivate reuse and later insisted that inheritance must be natural.

Here an order service **uses** a notification service.

An order service is not a kind of notification service.

```java
class NotificationDemo {
    public static void main(String[] args) {
        NotificationService existing = new NotificationService();
        OrderService orders = new OrderService(existing);
        orders.update("ORD-101", "Shipped");
    }
}
class NotificationService {
    void sendSms(String text) { System.out.println("SMS - " + text); }
    void sendEmail(String text) { System.out.println("Email - " + text); }
}
class OrderService {
    private final NotificationService notifications;
    OrderService(NotificationService notifications) {
        this.notifications = notifications;
    }
    void update(String id, String status) {
        String text = id + " " + status;
        notifications.sendSms(text);
        notifications.sendEmail(text);
    }
}
```

**Output**

```text
SMS - ORD-101 Shipped
Email - ORD-101 Shipped
```

1. The driver creates the service whose behaviour already exists.
2. The constructor receives that object and stores its reference. Supplying a dependency through the constructor is called **constructor injection**.
3. The order service prepares one message from the order ID and status.
4. The existing service handles the two channels. The order service delegates delivery instead of copying its implementation.

**Student question revisited later — What if no notification service exists?** Sir said someone has to implement the missing functionality first.

That first version can then become the reusable component.

He joked about looking for another family to adopt you if the property you wanted did not exist.

<a id="lesson-28-isa"></a>

## 3 🌳 Parent, child and the IS-A test

Sir compared inheritance with a parent owning 100 acres. A child who receives those acres can build on them and add another 100.

The child need not acquire the first 100 all over again.

His Range Rover joke made the same point about wanting to inherit something valuable.

**Where the analogy stops** — The parent class keeps its implementation.

Java does not transfer ownership or paste its source into the child.

Each ordinary object has its own instance state, while static fields belong to the class declaring them.

| Java term | Meaning |
|---|---|
| Superclass, parent or base class | A class from which a subclass derives |
| Subclass, child or derived class | A more specific type that extends another class |
| `extends` | Declares the direct superclass of a class |
| IS-A | A subtype relationship. A child instance can be used where its parent type is expected. |
| HAS-A | An object contains or holds a reference to another object that supplies part of its behaviour. |
| Code duplication | The same logic is maintained separately in several places. Changes must then be coordinated. |

### Which relationship sounds natural?

| Requirement | Design | Reason |
|---|---|---|
| Manager and employee | `Manager extends Employee` | A manager is an employee in this model. |
| Savings account and account | `SavingsAccount extends Account` | A savings account is a kind of account. |
| Car and vehicle | `Car extends Vehicle` | A car satisfies the vehicle role. |
| Cricket and sport | `Cricket extends Sport` | Cricket is a sport. |
| Air passenger and passenger | `AirPassenger extends Passenger` | An air passenger is a passenger. |
| Car and engine | A `Car` holds an `Engine` | An engine is one component of a car. |
| Customer and order | A customer places orders | Neither is a specialization of the other. |
| Order and invoice | An invoice refers to an order | Association is enough for this requirement. |

**Sir's LLD warning** — An interviewer may hand you Order, Invoice, Customer, Purchase and SuperAdmin and ask for relationships.

Resist the urge to connect every pair with `extends`.

Read the proposed sentence aloud, then check whether a caller expecting the parent could safely receive the child.

### Program 3 · IS-A and HAS-A in one example

```java
class VehicleDemo {
    public static void main(String[] args) {
        Car car = new Car();
        Vehicle vehicle = car;
        vehicle.travel();
        car.start();
        System.out.println(vehicle == car);
    }
}
class Vehicle {
    void travel() { System.out.println("Vehicle can travel"); }
}
class Engine {
    void ignite() { System.out.println("Engine started"); }
}
class Car extends Vehicle {
    private final Engine engine = new Engine();
    void start() { engine.ignite(); }
}
```

**Output**

```text
Vehicle can travel
Engine started
true
```

```mermaid
classDiagram
    Vehicle <|-- Car
    Car *-- Engine
    class Vehicle {
        +travel()
    }
    class Car {
        -Engine engine
        +start()
    }
    class Engine {
        +ignite()
    }
```

The triangle points to the more general type.

The filled diamond marks the owner of the engine in this example.

Assigning `car` to `vehicle` copies a reference.

The last line confirms both references identify one Car. `vehicle.start()` would fail because Vehicle does not declare that operation.

<a id="lesson-28-account"></a>

## 4 🏦 Reusing an existing account-opening method

Imagine another developer wrote a 500-line account-opening operation two years ago.

It already accepts a name, address and account type.

Your task is to support savings accounts.

Sir represented the large workflow with a print statement so the class could concentrate on how the call reaches the existing method.

### Program 4 · Account, SavingsAccount and Driver

```java
class AccountDriver {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount();
        account.openSavingAccount("Afnan", "Bengaluru");
        System.out.println("Back in driver");
    }
}
class Account {
    public void openBankAccount(String name, String address, String type) {
        System.out.println("Opening " + type + " account");
        System.out.println(name + " - " + address);
    }
}
class SavingsAccount extends Account {
    public void openSavingAccount(String name, String address) {
        super.openBankAccount(name, address, "SAVINGS");
        System.out.println("Savings account opened");
    }
}
```

**Output**

```text
Opening SAVINGS account
Afnan - Bengaluru
Savings account opened
Back in driver
```

| Statement | What happens |
|---|---|
| `new SavingsAccount()` | Constructs one instance. The constructor chain initializes the Account part too. |
| `account.openSavingAccount(...)` | Enters the child-specific method with two arguments. |
| `super.openBankAccount(...)` | Selects the superclass implementation and supplies the third argument. |
| Parent prints the details | Represents shared processing in the established system. |
| Child prints confirmation | Execution resumes after the parent method call. |
| Driver prints its final line | The child's method has returned. |

```mermaid
sequenceDiagram
    participant D as Driver
    participant S as SavingsAccount method
    participant A as Account method
    D->>S: openSavingAccount(name, address)
    S->>A: openBankAccount(name, address, SAVINGS)
    A-->>S: Shared steps complete
    S-->>D: Savings steps complete
```

These participants represent **executing methods**. The parent and child methods operate on the same receiver.

**Eclipse walkthrough from class**

1. Put a breakpoint on the driver's `openSavingAccount` call. Add one inside the parent's `openBankAccount` method.
2. Launch **Debug As → Java Application**. Press **F5** to step into the child method.
3. Check the Variables view. The child received the name and address. Step into the superclass call and inspect `type`.
4. Use **F6** to step over print statements. Use **F7** to return from a method. Follow the call stack back to the driver.
5. Sir paused for five minutes of practice. Try predicting the four output lines before running it again.

### Program 5 · Student doubt about calling the inherited method directly

```java
class DirectCall {
    public static void main(String[] args) {
        SavingPlan plan = new SavingPlan();
        plan.openBankAccount("SAVINGS");
    }
}
class BasePlan {
    public void openBankAccount(String type) {
        System.out.println("Opening " + type);
    }
}
class SavingPlan extends BasePlan { }
```

**Output**

```text
Opening SAVINGS
```

**Can the child use it directly?** Yes.

The child declares no method here.

The public inherited method is still callable.

Inside an instance method of the child, an unqualified `openBankAccount(...)` works too if no override changes the selection.

**Why keep a wrapper in Program 4?** It gives callers a convenient operation that supplies the savings type.

There is a design limitation.

The original parent method remains public, so a caller could supply a different type directly.

If the type must be fixed, a better design can let the parent accept it at construction and expose only a no-argument opening operation.

Program 11 shows that improvement.


<a id="lesson-28-employee"></a>

## 5 🧑‍💼 Employee and Manager · Which members can the child use?

A student asked whether static properties could be reused.

Sir briefly introduced method hiding and said the topic would return later.

He then put parent and child classes in the same file to make their relationship easier to see.

### Program 6 · Use inherited fields and attendance behaviour

```java
class EmployeeDriver {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.doSomething();
    }
}
class Employee {
    protected String name = "Afnan";
    protected String address = "Bangalore";
    public void markIn() {
        System.out.println(name + " marked present");
    }
}
class Manager extends Employee {
    public void doSomething() {
        System.out.println(name);
        System.out.println(address);
        markIn();
    }
}
```

**Output**

```text
Afnan
Bangalore
Afnan marked present
```

**What to notice** — Manager declares only `doSomething()`.

Eclipse can still suggest `name`, `address` and `markIn()` because the superclass provides them.

Sir used a generic method name while experimenting.

In a project a name such as `showDetailsAndMarkAttendance` would explain the purpose better.

**Break it deliberately**

- Remove `extends Employee`. The three unqualified references in Manager become unresolved.
- Restore the inheritance relationship and change `name` to `private`. The direct read inside Manager now fails. Employee's own `markIn()` can still read the field.
- Restore the example, then rewrite it with private fields and getters. That combines yesterday's encapsulation lesson with today's inheritance lesson.

### Access modifier comparison

| Member declared in parent | Child in same package | Child in another package |
|---|---|---|
| `public` | Yes | Yes, assuming the parent type is accessible |
| `protected` | Yes | Yes, subject to the cross-package protected access rule |
| No modifier · package access | Yes | No direct inheritance from a parent in another package |
| `private` | No direct access from a separate top-level child | No direct access |

**Precision for interviews** — Sir emphasized the private restriction using nearby classes.

Package access also matters when the classes are separated.

In another package, a subclass can use a protected instance member through `this` or an appropriate subclass reference.

An arbitrary superclass reference does not give the same permission.

### Program 7 · Reuse the behaviour and protect the state

```java
class SecureDriver {
    public static void main(String[] args) {
        SavingsWallet wallet = new SavingsWallet(1000);
        System.out.println(wallet.withdraw(250));
        System.out.println(wallet.withdraw(900));
        wallet.printSummary();
    }
}
class ProtectedBalance {
    private int balance;
    ProtectedBalance(int initial) {
        if (initial < 0) throw new IllegalArgumentException();
        balance = initial;
    }
    public final boolean withdraw(int amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }
    public int getBalance() { return balance; }
}
class SavingsWallet extends ProtectedBalance {
    SavingsWallet(int opening) { super(opening); }
    void printSummary() {
        System.out.println("Available = " + getBalance());
    }
}
```

**Output**

```text
true
false
Available = 750
```

**Added bridge to Day 28** — ₹1,000 becomes ₹750. A request for ₹900 is rejected and the previous value remains.

The child inherits the final method and can call it.

It cannot override that method.

The parent's private field exists within the object's state, and the parent's own methods control it.

### Program 8 · Static method hiding vs instance method overriding

**Additional demonstration of Sir's short answer**

```java
class DispatchDemo {
    public static void main(String[] args) {
        Staff ref = new TeamLead();
        ref.category();
        ref.work();
        TeamLead.category();
        System.out.println(Staff.office == TeamLead.office);
    }
}
class Staff {
    static final Object office = new Object();
    static void category() { System.out.println("Staff category"); }
    void work() { System.out.println("Staff work"); }
}
class TeamLead extends Staff {
    static void category() { System.out.println("Lead category"); }
    @Override void work() { System.out.println("Lead work"); }
}
```

**Output**

```text
Staff category
Lead work
Lead category
true
```

| Expression | Selection rule |
|---|---|
| `ref.category()` | Static method selection uses the declared type Staff. The object-style call is intentional for this puzzle. Prefer `Staff.category()` in normal code. |
| `ref.work()` | Runtime dispatch selects the TeamLead override on the actual object. |
| `TeamLead.category()` | Calling by class name selects the child's static method. |
| `Staff.office == TeamLead.office` | Both names refer to the one field declared by Staff. No child field was declared. |

**Hiding** occurs when a subclass declares a matching static method that hides an accessible superclass static method.

Simply calling an inherited static method does not create hiding. **Overriding** provides a new implementation of an eligible inherited instance method.

<a id="lesson-28-product"></a>

## 6 🛒 Main classroom project · E-commerce products

Sir asked what counts as a product.

The class considered phones, laptops, chargers, vegetables, packaged food and clothing. A common catalogue needs a name, description, quantity and availability status.

The fields that distinguish a particular category belong in its subclass.

| Class | Common data it uses | Specific data it adds |
|---|---|---|
| `Product` | Product name, description, quantity, status | Shared display method |
| `ElectronicProduct` | All four parts of the product state | Warranty available, warranty years |
| `ClothingProduct` | All four parts of the product state | Size, colour |

A student suggested a model number, and the class also discussed texture, material and clothing categories.

The exercise settled on two extra fields per subclass.

Size and colour match the final student question.

```mermaid
classDiagram
    Product <|-- ElectronicProduct
    Product <|-- ClothingProduct
    class Product {
        -String productName
        -String description
        -int quantity
        -String status
        +viewProductDetails()
    }
    class ElectronicProduct {
        -boolean warrantyAvailable
        -int warrantyYears
        +viewElectronicDetails()
    }
    class ClothingProduct {
        -String size
        -String colour
        +viewClothingDetails()
    }
```

This is **hierarchical inheritance**. Two subclasses have one direct parent. Electronics and clothing are siblings. A clothing product does not inherit warranty fields from its sibling.

### Program 9 · Product, electronics and the completed clothing assignment

Sir demonstrated the generic and electronic portions and gave students about seven minutes to complete clothing.

This reconstruction keeps the common fields private and reuses the parent's display method.

The sample descriptions, stock quantities and clothing values are illustrative.

```java
class ProductDriver {
    public static void main(String[] args) {
        Product generic = new Product("iPhone", "Phone", 5, "IN STOCK");
        generic.viewProductDetails();

        ElectronicProduct phone = new ElectronicProduct(
            "iPhone", "Phone", 5, "IN STOCK", true, 2);
        phone.viewElectronicDetails();

        ElectronicProduct cable = new ElectronicProduct(
            "Cable", "USB-C", 8, "IN STOCK", false, 0);
        cable.viewElectronicDetails();

        ClothingProduct shirt = new ClothingProduct(
            "Shirt", "Cotton", 3, "IN STOCK", "M", "Blue");
        shirt.viewClothingDetails();
    }
}
class Product {
    private final String productName;
    private final String description;
    private final int quantity;
    private final String status;

    Product(String productName, String description, int quantity, String status) {
        this.productName = productName;
        this.description = description;
        this.quantity = quantity;
        this.status = status;
    }

    public void viewProductDetails() {
        System.out.println(productName + " | " + description
                + " | Qty " + quantity + " | " + status);
    }
}
class ElectronicProduct extends Product {
    private final boolean warrantyAvailable;
    private final int warrantyYears;

    ElectronicProduct(String name, String description, int quantity,
                      String status, boolean warrantyAvailable, int warrantyYears) {
        super(name, description, quantity, status);
        this.warrantyAvailable = warrantyAvailable;
        this.warrantyYears = warrantyYears;
    }

    public void viewElectronicDetails() {
        super.viewProductDetails();
        System.out.println("Warranty = " + warrantyAvailable
                + ", years = " + warrantyYears);
    }
}
class ClothingProduct extends Product {
    private final String size;
    private final String colour;

    ClothingProduct(String name, String description, int quantity,
                    String status, String size, String colour) {
        super(name, description, quantity, status);
        this.size = size;
        this.colour = colour;
    }

    public void viewClothingDetails() {
        super.viewProductDetails();
        System.out.println("Size = " + size + ", colour = " + colour);
    }
}
```

**Output**

```text
iPhone | Phone | Qty 5 | IN STOCK
iPhone | Phone | Qty 5 | IN STOCK
Warranty = true, years = 2
Cable | USB-C | Qty 8 | IN STOCK
Warranty = false, years = 0
Shirt | Cotton | Qty 3 | IN STOCK
Size = M, colour = Blue
```

### Read the important lines in execution order

1. The first `new Product(...)` creates a generic product. Its display method prints the four shared values. There is no warranty information in this object.
2. `new ElectronicProduct(...)` receives six values. The first four are passed to `super(...)`. Product initializes its own fields.
3. The electronic constructor assigns the two remaining values. In the phone case those values are `true` and `2`.
4. `viewElectronicDetails()` asks Product to print the common part once and then prints the warranty. The cable follows the same path with `false` and `0`.
5. The clothing constructor passes the same kind of four common values to Product. Its own assignments store `"M"` and `"Blue"`.
6. The clothing display method reuses the same parent method. A change to the shared output format now belongs in one place.

### Memory diagram · How many objects does super create?

```mermaid
flowchart LR
    P["phone reference"] --> E["One ElectronicProduct object"]
    E --> F["Product fields · iPhone, Phone, 5, IN STOCK"]
    E --> W["Electronics fields · true, 2"]
    S["shirt reference"] --> C["One ClothingProduct object"]
    C --> G["Product fields · Shirt, Cotton, 3, IN STOCK"]
    C --> H["Clothing fields · M, Blue"]
    style E fill:#dbeafe,color:#1e3a8a
    style C fill:#dcfce7,color:#14532d
```

The boxes on the right group fields for explanation.

They do not represent separate parent objects.

Each of the two shown references identifies one object. `super(...)` initializes the parent portion of that same object.

The full driver constructs four product instances, including the separate generic product and cable.

**What duplication did we remove?** Without a shared parent, both categories might declare four common fields, repeat four assignments and maintain identical display formatting.

With this design, both subclasses still accept the data their constructors need.

The common assignments and display logic have one owner.

**Student — Can you show Driver again?** Sir explained that the driver creates objects and calls their methods.

ProductDriver has no reason to extend Product.

It uses product objects.

If you want to practise, hide the driver code above and reconstruct it by reading the constructor parameter lists.

**Eclipse tip** — Sir used the Source menu to generate a constructor.

For the subclasses, check the selected superclass constructor and the generated `super(...)` arguments.

Verify the order carefully when several arguments share type `String`.

Java can compile swapped name and description values even though the output is wrong.

<a id="lesson-28-constructor"></a>

## 7 🚨 Closing doubt · Why did the compiler ask for a constructor?

The student had just added `String size` and `String colour`. Sir traced the error back to the parent constructor. Here is a minimal reproduction. This block intentionally fails.

```text
class ParentProduct {
    ParentProduct(String name) { }
}
class Shirt extends ParentProduct {
    String size;
    String colour;
}
```

**What Java 21 tries to do**

| Step | Consequence |
|---|---|
| ParentProduct declares a constructor taking a String. | Java supplies no default constructor for ParentProduct. |
| Shirt declares no constructor. | Java supplies a default constructor for Shirt. |
| The generated constructor implicitly calls `super()`. | The compiler looks for an accessible ParentProduct constructor with no arguments. |
| Only `ParentProduct(String)` exists. | Compilation fails before `main` can run. |

The important part of the compiler diagnostic is **required String, found no arguments**.

Deleting size and colour leaves the same error.

Declaring an empty `Shirt() { }` still leaves the implicit `super()` call.

### Program 10 · Fix the chain and print the order

```java
class ConstructorTrace {
    public static void main(String[] args) {
        new Shirt("Cotton shirt", "L", "Green");
    }
}
class ParentProduct {
    private final String name;
    ParentProduct(String name) {
        this.name = name;
        System.out.println("Parent initialized " + this.name);
    }
}
class Shirt extends ParentProduct {
    private final String size;
    private final String colour;
    Shirt(String name, String size, String colour) {
        super(name);
        this.size = size;
        this.colour = colour;
        System.out.println("Child initialized " + this.size + " " + this.colour);
    }
}
```

**Output**

```text
Parent initialized Cotton shirt
Child initialized L Green
```

```mermaid
sequenceDiagram
    participant D as Driver
    participant C as Shirt
    participant P as ParentProduct
    participant O as Object
    D->>C: new Shirt with three values
    C->>P: super(name)
    P->>O: implicit super()
    O-->>P: return
    P-->>C: name initialized
    C-->>D: size and colour initialized
```

**Connect to Day 27** — Calls travel up the chain.

The visible initialization work finishes from the superclass down to the subclass in this example.

Constructors participate in object initialization.

They are **never inherited**.

| Easily confused terms | Difference |
|---|---|
| Default constructor vs no-argument constructor | The compiler supplies a default constructor when an ordinary class declares none. A programmer can explicitly write a no-argument constructor. |
| `super(...)` vs `super.method()` | The first invokes a direct superclass constructor. The second invokes a superclass method implementation. |
| `this(...)` vs `super(...)` | The first delegates to another constructor of the same class. The second delegates to the superclass. |
| Inheritance vs constructor chaining | Inheritance defines the type relationship. Chaining initializes the object through constructor calls. |

**Alternative fix** — Add an accessible no-argument parent constructor only if meaningful default values exist.

For a product that must have a name, forwarding a real name is preferable to inventing an empty product.


<a id="lesson-28-revision"></a>

## 8 🎯 Extra interview lab and revision

### Program 11 · Keep the account type consistent

**Added design exercise** — Program 4 lets a caller supply any account type through a public parent method. Here the constructor fixes the type once and the common opening operation uses it.

```java
class FixedAccountDemo {
    public static void main(String[] args) {
        BankPlan account = new Savings();
        account.open();
    }
}
abstract class BankPlan {
    private final String type;
    protected BankPlan(String type) { this.type = type; }
    public final void open() { System.out.println("Opening " + type); }
}
class Savings extends BankPlan {
    Savings() { super("SAVINGS"); }
}
```

**Output**

```text
Opening SAVINGS
```

The abstract parent supplies common behaviour.

The child chooses the type.

The caller can open the account through a BankPlan reference without being given an operation to replace its type.

The final method is inherited and callable, although the subclass cannot override it.

### Program 12 · Check the product design with automated tests

**Added exercise** — Program 9 trusts the incoming warranty and stock values.

This version uses warranty years as the single source of truth.

Zero means no warranty.

It also derives availability from quantity.

This avoids storing contradictory values.

```java
class CatalogueChecks {
    static int passed;
    static void check(boolean condition) {
        if (!condition) throw new AssertionError("Check failed");
        passed++;
    }
    static void expectInvalid(int quantity, int years) {
        try {
            new Device(quantity, years);
            throw new AssertionError("Invalid device accepted");
        } catch (IllegalArgumentException expected) {
            passed++;
        }
    }
    public static void main(String[] args) {
        Device phone = new Device(5, 2);
        Device cable = new Device(0, 0);
        StockItem item = phone;
        check(item.inStock());
        check(phone.hasWarranty());
        check(!cable.inStock());
        check(!cable.hasWarranty());
        check(item == phone);
        expectInvalid(-1, 2);
        expectInvalid(5, -1);
        System.out.println(passed + " checks passed");
    }
}
class StockItem {
    private final int quantity;
    StockItem(int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Negative quantity");
        this.quantity = quantity;
    }
    boolean inStock() { return quantity > 0; }
}
class Device extends StockItem {
    private final int years;
    Device(int quantity, int years) {
        super(quantity);
        if (years < 0) throw new IllegalArgumentException("Negative warranty");
        this.years = years;
    }
    boolean hasWarranty() { return years > 0; }
}
```

**Output**

```text
7 checks passed
```

The first four checks cover positive and zero values.

The fifth confirms that a superclass reference can identify the same child instance.

The sixth fails construction in StockItem.

The seventh passes the parent check and fails in Device.

Each class validates the state it owns.

### Interview questions worth saying aloud

| Question | Answer |
|---|---|
| What is the main practical advantage of inheritance? | Shared behaviour can be implemented once and reused across valid subtypes, reducing duplicate code and maintenance effort. |
| Is every example of reuse inheritance? | No. An order service can reuse an existing notification service by calling it through a reference. |
| What is the first test before using extends? | The child should be a genuine kind of the parent and honour the behaviour expected from that parent. |
| Can a child inherit private fields? | No. The object still contains state declared by its superclass. Accessible superclass methods can work with that private state. |
| Can a parent directly access a child-only method? | A parent-typed reference exposes operations known to the parent type. A child-only method needs an appropriate child type. |
| Can a subclass inherit a final method? | Yes, if accessible and inheritable. It cannot override the final implementation. |
| Does extending a class run its constructor immediately? | A declaration alone creates no object. Ordinary child construction invokes a superclass constructor as part of its chain. |
| Can a class extend two classes? | Java permits one direct superclass. A class may implement multiple interfaces. |
| What if a parent declares only a parameterized constructor? | The subclass must arrange a call to an accessible matching constructor, directly or through another constructor of the subclass. |
| What is the cost of inheritance? | The subclass depends on the parent's contract and sometimes its implementation. A parent change can affect many children. |

### Compiler lab · Four errors reproduced with Java 21

| Lab | Deliberate mistake | Compiler finding | Repair |
|---|---|---|---|
| 1 | Assign to a private wallet balance from the driver | Private access | Use the controlled operation. |
| 2 | Remove the parent relationship while keeping the attendance call | Cannot find the method | Restore a valid relationship or use a collaborator. |
| 3 | Read a private Employee field directly in a child | Private access | Use an accessible method declared by Employee. |
| 4 | Extend a product whose only constructor takes a name | Required String, found no arguments | Supply `super(name)` in the child constructor. |

### Sir's closing advice and practice plan

Sir encouraged students to build a habit of writing **20–30 small classes daily**.

He emphasized learning the underlying idea well enough to recognize it years later.

The clothing exercise required only one extra class once the common product design was understood.

He said the next session would add complexity.

**Extra practice inspired by class**

1. Create `CurrentAccount` beside `SavingsAccount`. Keep account opening in one place. Explain why the two children are siblings.
2. Write `Passenger` and `AirPassenger`. Give the parent a name and the child a boarding gate. Remove the parent's no-argument constructor and fix the child.
3. Add a grocery category with an expiry date. Check that you only implement the common product display once.
4. Move Employee and Manager into separate packages. Compare private, package, protected and public access.
5. Design an order update that uses email and SMS. Explain why the design does not need `Order extends NotificationService`.

**One-minute recap** — Use `extends` for a natural subtype.

Share common behaviour in the parent, keep category-specific work in the child, and preserve encapsulation.

When Java complains immediately after adding `extends`, inspect the available superclass constructors before changing unrelated fields.

### 📚 Java 21 reference notes

[Class members and inheritance](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.2) · [Overriding and hiding](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.8) · [Default constructors](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.8.9) · [Protected access](https://docs.oracle.com/javase/specs/jls/se21/html/jls-6.html#jls-6.6.2) · [Object creation](https://docs.oracle.com/javase/specs/jls/se21/html/jls-12.html#jls-12.5)

---

[← Previous](27-Encapsulation-Day-28.md) · [Class index](README.md) · [Next →](29-Deep-Dive-into-Inheritance-Day-30.md)
