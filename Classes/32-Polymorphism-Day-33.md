<a id="lesson-32"></a>

## 32 - Polymorphism - Day 33

[← Previous](31-Method-Overriding-and-Overloading-Day-32.md) · [Class index](README.md) · [Next →](33-Polymorphism-Practice-Day-34.md)

**📖 What is polymorphism?**

Polymorphism lets the same method call behave differently for different objects.

A parent or interface reference can hold different child objects. Each object can supply its own method body.

**💡 Example** — For `Animal a = new Dog();`, calling `a.sound()` runs the dog's version if `Dog` overrides it.

# ☕ Polymorphism day 33


**The question that split the class**

```text
Employee e2 = new HRManager();
e2.markIn();
```

Some students predicted Employee.

Others picked HRManager. **Both classes matter, but at different stages.** The compiler checks whether an Employee reference can make the call.

At runtime the HRManager object supplies the override.

[OOP recap](#lesson-32-oop) · [Upcasting](#lesson-32-up) · [Downcasting](#lesson-32-down) · [Attendance](#lesson-32-attendance) · [Debugger walkthrough](#lesson-32-debug) · [Interview revision](#lesson-32-revision)

> **Source note.** The notes follow the available auto-captions through the closing Q&A. I checked editor previews from three parts of the recording. Playback stalled and the previews were too small to verify exact lines. The programs reconstruct the spoken examples, with additional exercises marked separately. Screen-only details may be missing. Discussions are paraphrased and outputs come from Java 21 runs.

<a id="lesson-32-oop"></a>
## 1. 🌱 From the four OOP concepts to polymorphism

Sir opened by asking about the Dasara holiday.

One student had spent the day sleeping in the PG.

Sir joked that at least they got some rest, then asked everyone to recall the three concepts already covered.

| Concept | Interview-ready definition | Example |
|---|---|---|
| **Encapsulation** | Group state and behaviour together and control access so the object can protect its rules. | A private balance changes through validated operations. |
| **Inheritance** | A subtype derives eligible members from a supertype and can specialize behaviour. | An HR manager is an employee. |
| **Abstraction** | Expose the operations a caller needs while keeping implementation details behind a contract. | A caller requests attendance marking without knowing the storage logic. |
| **Polymorphism** | A common operation can have different implementations. In runtime polymorphism, the actual receiver decides which override executes. | The same `markIn()` call runs differently for different employees. |

**Recap from Sir.** Private fields and controlled getters or setters can protect data.

Private helper methods can hide implementation steps.

Single, multilevel and hierarchical class inheritance are possible.

Java permits one direct superclass and multiple interfaces.

Recall the diamond problem from Day 30.

**Extra clarification.** A setter is optional. If a balance must never become negative, an unrestricted setter can defeat encapsulation. A method such as `withdraw` can enforce the rule.

### What does “many forms” mean?

Sir used one person in different situations.

In class you are a learner, at the airport a passenger, in a mall a buyer and on the field a sportsperson.

In Java, ask which object is receiving the call.

Different overrides may perform different work even when the printed result happens to be identical.

| Term | What it means |
|---|---|
| **Reference variable** | A variable that holds a reference to an object or `null`. |
| **Declared type** | The type written in the declaration. It limits which members the compiler allows through the variable. |
| **Runtime type** | The actual class of the object reached through a non-null reference. |
| **Receiver** | The object on which an instance method is invoked. |
| **Dynamic dispatch** | Runtime selection of the applicable instance-method implementation for the receiver. |

<a id="lesson-32-up"></a>
## 2. 🟢 User, AdminUser and automatic upcasting

Sir started with two independent classes and added `extends User` to establish the relationship. A variable such as `int n = 100` has a declared type. A reference variable also has a declared type, but its object may have a more specific class.

**Upcasting** is viewing a subtype object through a supertype reference. Java performs this widening reference conversion automatically in an assignment.

### Program 1 · Who is referring to the object?

```java
class UserDemo {
    public static void main(String[] args) {
        User u1 = new User();
        AdminUser au1 = new AdminUser();
        new AdminUser();
        User au2 = au1;
        User explicit = (User) au1;
        User finance = new FinanceUser();
        Object root = finance;
        System.out.println(u1.getClass().getSimpleName());
        System.out.println(au2.getClass().getSimpleName());
        System.out.println(au1 == au2);
        System.out.println(explicit == au2);
        System.out.println(root.getClass().getSimpleName());
    }
}
class User { }
class AdminUser extends User { int x = 10; }
class FinanceUser extends AdminUser { }
```

**Output**

```text
User
AdminUser
true
true
FinanceUser
```

**Walkthrough**

1. `u1` refers to a plain User. `au1` refers to an AdminUser.
2. `new AdminUser();` is legal. Its constructor runs, but this statement saves no reference. In this example the object can become eligible for garbage collection.
3. `User au2 = au1` copies a reference. No additional AdminUser is created.
4. `(User) au1` states the same widening conversion explicitly. The cast is redundant.
5. Sir considered FinanceUser directly under User and then under AdminUser. The program uses the second arrangement. User remains an ancestor.
6. `Object root = finance` widens again. `getClass()` still reports FinanceUser.

```mermaid
flowchart LR
    A["AdminUser au1"] --> O["AdminUser object • x = 10"]
    B["User au2"] --> O
    C["User explicit"] --> O
    F["User finance"] --> G["FinanceUser object"]
    R["Object root"] --> G
    style O fill:#dcfce7,color:#14532d
    style G fill:#dbeafe,color:#172554
```

**Student — Is there any data loss?** No. Both identity checks print true. The object retains its fields. Only the operations available through a particular expression change.

**Why does `String s = new AdminUser()` fail?** AdminUser is not a subtype of String. Sharing Object as an ancestor does not make the two classes interchangeable. Try Lab 1.

### Program 2 · Why does equals accept Object?

A student asked whether the root class could refer to child objects too. Sir connected this to the parameter of `equals(Object)`.

```java
class EqualityDemo {
    public static void main(String[] args) {
        Object first = "Java";
        Object second = new String("Java");
        Object third = new Person();
        System.out.println(first == second);
        System.out.println(first.equals(second));
        System.out.println(first.equals(third));
    }
}
class Person { }
```

**Output**

```text
false
true
false
```

- `==` compares object identity here. The second String is a distinct object.
- `first.equals(second)` is legal through Object. The receiver is a String, so String’s implementation compares character content.
- `first.equals(third)` also compiles. A Person is an acceptable argument, but String does not consider it equal.

**Extra interview point.** Declaring `equals(Person)` alone creates an overload.

To override Object’s method, declare `public boolean equals(Object other)` with `@Override` and provide a consistent `hashCode()`.

<a id="lesson-32-down"></a>
## 3. 🔵 Downcasting and the real purpose of a cast

**Downcasting** is an explicit narrowing conversion from a broader reference type to a more specific type.

The runtime checks whether the current object is compatible with the target. A cast does not manufacture the missing child properties.

Sir asked the class to reverse the earlier assignment. A parent may have many children, so the target type must be identified.

The closing debugging exercise established the second condition.

The object must already have the right type.

| Expression | Compilation | Execution |
|---|---|---|
| `User u = new AdminUser();` | Allowed automatically | Refers to an AdminUser |
| `AdminUser a = u;` | Rejected | No execution |
| `AdminUser a = (AdminUser) u;` | Allowed | Succeeds for that AdminUser |
| `AdminUser a = (AdminUser) new User();` | Allowed | Throws ClassCastException |
| `AdminUser a = (AdminUser) new FinanceUser();` | Allowed | Succeeds in Program 1’s hierarchy |

**Student — Where would I actually use this?** Sir asked the student to consider both directions. A producer may return a general type so it can supply several kinds of objects. A caller needing a specific operation must identify the actual result.

### Program 3 · The getObject factory example

A **factory** is code that creates or supplies an object based on a request. Sir suggested Person, Account, String, User and Delivery. The selection logic below fills in the details for practice.

```java
class FactoryDemo {
    static Object getObject(String type) {
        return switch (type) {
            case "ACC" -> new Account();
            case "PERSON" -> new Person();
            case "USER" -> new User();
            case "DELIVERY" -> new Delivery();
            case "TEXT" -> "Ready";
            default -> null;
        };
    }
    public static void main(String[] args) {
        Object obj = getObject("ACC");
        Account account = (Account) obj;
        account.open();
        for (String key : new String[]{"ACC", "PERSON", "UNKNOWN"}) {
            Object result = getObject(key);
            if (result instanceof Account a) a.open();
            else System.out.println(key + " has no account");
        }
    }
}
class Account {
    void open() { System.out.println("Account opened"); }
}
class Delivery { }
```

**Output**

```text
Account opened
Account opened
PERSON has no account
UNKNOWN has no account
```

**Dry run**

| Request | Actual result | Next action |
|---|---|---|
| First ACC | Account | Explicit cast succeeds. Call `open()`. |
| Loop ACC | Account | Pattern match binds `a`. Call `open()`. |
| PERSON | Person | Test fails. Skip the cast. |
| UNKNOWN | null | Test fails safely. |

Sir asked why the method could not simply return Person.

That declaration would exclude unrelated accounts and deliveries.

Returning Object permits all the illustrated results but sacrifices type information for the caller.

**Spring connection.** Sir compared this to requesting a bean from a container. A bean is an object managed by Spring. A name-only lookup such as `getBean("account")` returns Object. **Extra tip** — a typed lookup such as `getBean("account", Account.class)` lets the API return Account directly. Prefer a meaningful shared type when all results support the same operation.

### Program 4 · The student’s missing x field

During screen sharing a student had declared `x = 10` in AdminUser. Why did the editor refuse to offer `x` after creating an AdminUser?

```java
class FieldDemo {
    public static void main(String[] args) {
        User u = new AdminUser();
        AdminUser admin = (AdminUser) u;
        System.out.println(admin.x);
        admin.x = 25;
        if (u instanceof AdminUser same) {
            System.out.println(same.x);
            System.out.println(same == admin);
        }
    }
}
```

**Output**

```text
10
25
true
```

The compiler searches User for `u.x`.

User has no such field, so that expression fails before the program runs.

The cast gives a reference typed as AdminUser.

Updating through that reference changes the same object seen through `u`.

Fields are selected by the expression’s compile-time type.

Runtime overriding applies to instance methods.

**Practice break.** Sir gave the class five minutes to try both casts. Mehul reported a ClassCastException. Keep that observation in mind for the debugger section.

<a id="lesson-32-attendance"></a>
## 4. 🟣 Runtime polymorphism with Employee and HRManager

**Interview definition.** Runtime polymorphism allows the same instance-method call through a common type to execute different overriding implementations depending on the actual receiver.

Java checks the call during compilation and selects the applicable override during execution.

### Program 5 · Settle the classroom vote

```java
class AttendanceDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.markIn();
        Employee e2 = new HRManager();
        e2.markIn();
        HRManager hr = new HRManager();
        hr.markIn();
    }
}
class Employee {
    public void markIn() { System.out.println("Employee mark in"); }
}
class HRManager extends Employee {
    @Override public void markIn() { System.out.println("HR manager mark in"); }
}
```

**Output**

```text
Employee mark in
HR manager mark in
HR manager mark in
```

| Call | Declared type | Actual object | Body executed |
|---|---|---|---|
| `e1.markIn()` | Employee | Employee | Employee |
| `e2.markIn()` | Employee | HRManager | HRManager |
| `hr.markIn()` | HRManager | HRManager | HRManager |

**What happens at compilation?** The compiler checks that Employee exposes an accessible `markIn()` with matching arguments.

It can be declared there or inherited.

No actual employee object needs to exist during compilation.

**What happens at runtime?** The JVM calls the implementation for the actual receiver.

For `e2`, HRManager supplies its own override.

No explicit cast is needed to call an operation already available through Employee.

```mermaid
flowchart TD
    A["Compile e2.markIn()"] --> B{"Accessible method on Employee?"}
    B -->|No| C["Compilation fails"]
    B -->|Yes| D["Run the call on the receiver"]
    D --> E{"Receiver is null?"}
    E -->|Yes| F["NullPointerException"]
    E -->|No| G{"HRManager overrides markIn?"}
    G -->|Yes| H["Run HRManager body"]
    G -->|No| I["Run inherited Employee body"]
    style C fill:#fee2e2,color:#7f1d1d
    style H fill:#dcfce7,color:#14532d
```

This diagram assumes the HRManager example and a concrete Employee method. The null branch is an additional interview check.

### Student experiments

**Why don’t we see both parent and child messages?** The override supplies the implementation for that call.

To run the parent logic as part of the child, explicitly call `super.markIn()` inside the override.

**What if I remove the HRManager method?** The child inherits Employee’s implementation. The same expression now prints Employee’s message.

**What if I remove Employee’s method instead?** The compiler rejects `e2.markIn()` because the reference type no longer exposes the operation.

Removing `@Override` from HRManager only removes the annotation check.

It cannot add a missing method to Employee.

**Who decides which implementation runs?** The JVM performs dynamic dispatch.

The compiler has already selected the signature. A static method follows the class-level selection rules discussed on Day 32.

### Program 6 · Inherit, replace or extend the behaviour

```java
class LookupDemo {
    public static void main(String[] args) {
        Employee[] team = {new Trainee(), new HRManager(), new TeamLead()};
        for (Employee e : team) e.markIn();
    }
}
class Trainee extends Employee { }
class TeamLead extends Employee {
    @Override public void markIn() {
        super.markIn();
        System.out.println("Team lead check complete");
    }
}
```

**Output**

```text
Employee mark in
HR manager mark in
Employee mark in
Team lead check complete
```

- **Trainee** contributes one line via inheritance.
- **HRManager** contributes one line via its override.
- **TeamLead** contributes two lines because it deliberately calls the parent and then performs additional work.

### Program 7 · Where does hashCode come from?

Sir asked how an employee could call `hashCode()` even if neither class declared it.

Ordinary Java classes ultimately inherit from Object.

The sample constants make the selected implementation easy to see.

```java
class HashDemo {
    public static void main(String[] args) throws NoSuchMethodException {
        Employee e = new HRManager();
        System.out.println(e.getClass().getMethod("hashCode").getDeclaringClass().getName());
        Employee first = new PayrollManager();
        Employee second = new SeniorManager();
        System.out.println(first.hashCode());
        System.out.println(second.hashCode());
    }
}
class PayrollEmployee extends Employee {
    @Override public int hashCode() { return 5432; }
}
class PayrollManager extends PayrollEmployee { }
class SeniorManager extends PayrollEmployee {
    @Override public int hashCode() { return 56; }
}
```

**Output**

```text
java.lang.Object
5432
56
```

1. The first line uses reflection as an extra diagnostic. It prints the declaring class instead of a variable hash value.
2. PayrollManager inherits PayrollEmployee’s implementation. The result is 5432.
3. SeniorManager overrides it, so the result is 56.

**Interview caution.** A hash code is not guaranteed to be unique or to represent a memory address. Constant values here show lookup and are poor choices for normal hash-based collections.

## 5. 🧩 Why use a parent reference in a real application?

A student asked why the program needed a parent reference when `new HRManager()` was already written in the source.

Sir agreed that a hard-coded example makes the benefit difficult to see.

In an attendance system the next arrival could be an HR manager, an engineering manager or someone from a new department.

**Open/Closed Principle.** A software component should allow behaviour to be extended without repeatedly modifying its established logic.

Sir linked this to the O in SOLID and planned a fuller use case for the next class.

### Program 8 · Extra implementation of Sir’s department example

```java
class GateDemo {
    static void checkIn(Employee arriving) {
        arriving.markIn();
    }
    public static void main(String[] args) {
        Employee[] queue = {new HRManager(), new EngineeringManager(), new Director()};
        for (Employee person : queue) checkIn(person);
    }
}
class EngineeringManager extends Employee {
    @Override public void markIn() { System.out.println("Engineering check in"); }
}
class Director extends Employee {
    @Override public void markIn() { System.out.println("Director check in"); }
}
```

**Output**

```text
HR manager mark in
Engineering check in
Director check in
```

**Dry run.** The loop passes the first employee into `checkIn`.

The parameter receives a copy of the reference.

The HR body runs and control returns to the loop.

The same line then dispatches to EngineeringManager and Director.

No department-specific condition appears inside `checkIn`.

**What changes when a new department arrives?** Add the subtype and arrange for the application to supply it.

The shared gate logic stays unchanged.

Object creation or configuration still needs to know about the new type.

**Sir’s interview advice.** Expect this question under different class names.

Be able to explain the compiler’s job and the JVM’s job separately.

Sir encouraged students to speak up when stuck, warned against pretending everything was clear and gave another five-minute coding break.

<a id="lesson-32-debug"></a>
## 6. 🔴 Debugging the ClassCastException

**ClassCastException** is an unchecked exception thrown when a runtime cast attempts to treat a non-null object as an incompatible type.

A student had created a plain User and explicitly cast it to AdminUser. Sir asked them to reuse an existing User reference that actually held an AdminUser. The cast succeeded after that change.

### Program 9 · Same cast, different results

```java
class CastDemo {
    public static void main(String[] args) {
        User[] values = {new User(), new AdminUser(), new FinanceUser(), null};
        for (User value : values) {
            try {
                AdminUser admin = (AdminUser) value;
                System.out.println(admin == null ? "null" : admin.getClass().getSimpleName());
            } catch (ClassCastException ex) {
                System.out.println("ClassCastException");
            }
        }
    }
}
```

**Output**

```text
ClassCastException
AdminUser
FinanceUser
null
```

| Value | What the JVM checks | Result |
|---|---|---|
| Plain User | Is it an AdminUser? | No, cast fails |
| AdminUser | Same target type? | Yes |
| FinanceUser | Is it a subtype of AdminUser in Program 1? | Yes |
| null | No incompatible object is present | The result is null |

**Extra clarification.** The catch block allows the experiment to continue.

Without a handler, the exception propagates up the call stack and may end the thread. A cast of null succeeds, but calling an instance method on the resulting null reference throws NullPointerException.

**Student — Wasn’t the previous variable also declared User?** Yes.

Compare the value assigned on the right. `new User()` creates a plain user. `new AdminUser()` creates an admin even when the reference on the left says User.

Sir returned to the factory analogy.

The Account cast worked because the factory actually returned an Account.

### Program 10 · Why line 38 was never reached

In the last screen-sharing session a student suspected a static call on line 38.

Sir asked them to follow the stack trace to line 35, remove the later call and run again.

The failure remained.

These line numbers refer to the classroom discussion.

The reconstruction uses labels instead.

```java
class DebugDemo {
    public static void main(String[] args) {
        User u2 = new AdminUser();
        try {
            System.out.println("Before cast");
            AdminUser bad = (AdminUser) new User();
            System.out.println("After cast " + bad.x);
            AdminTools.doSomething();
        } catch (ClassCastException ex) {
            System.out.println("Failed at cast");
        }
        AdminUser fixed = (AdminUser) u2;
        System.out.println("Recovered x = " + fixed.x);
        AdminTools.doSomething();
    }
}
class AdminTools {
    static void doSomething() { System.out.println("Static operation"); }
}
```

**Output**

```text
Before cast
Failed at cast
Recovered x = 10
Static operation
```

**Read the missing output.** There is no “After cast” line. The invalid cast prevents the next two statements from running. The one static message comes from the final call after the correction. The helper class separates the static operation from the casting experiment.

**Eclipse checklist**

1. Read the exception type. Click the first relevant stack-trace entry in your own driver.
2. Set a breakpoint before the cast. Inspect the reference and its actual class.
3. Check the expression that created or returned the object. Reuse `u2` directly. Do not create another plain User.
4. Run again and print a value to confirm that execution passed the cast.
5. Call a static method through its declaring class. Sir’s example used `AdminUser.doSomething()`. Calling it through an object expression may compile with an IDE warning.

**Sir’s final tip.** He joked that the yellow warning was the compiler giving a slap and exaggerated how quickly a new employee might get into trouble.

The practical advice was to read warnings, remove unused code and build good habits during training.

He reassured students that exception handling would come later and asked them to concentrate on polymorphism first.

<a id="lesson-32-revision"></a>
## 7. 🎤 Interview revision

| Question | Answer to give |
|---|---|
| What is runtime polymorphism? | A common instance call can execute different overrides according to the actual receiver. |
| What is checked at compile time? | Accessible members, applicable argument types and the selected signature. |
| What is decided at runtime? | For an ordinary virtual call, which implementation of that signature runs. |
| Why upcast? | Let one variable, parameter or collection work with different subtypes. |
| Why downcast? | Recover access to subtype-specific operations when a broader reference holds a compatible object. |
| Does casting change the object? | No. The cast changes how the expression is typed and may perform a runtime check. |
| Can I avoid downcasting? | Yes, if the shared type exposes the operation. Use a checked pattern when genuinely subtype-specific work is needed. |
| Can static methods or fields be overridden? | No. Same-name fields and matching static methods can be hidden. |
| Does an override automatically call its parent? | No. Use `super.method()` deliberately when needed. |

### Day 32 meets Day 33

**Overloading** selects a signature at compile time using the types visible to the compiler. **Overriding** supplies a specialized instance implementation.

The two mechanisms can operate during the same call.

**Extra prediction exercise.** Suppose Employee declares `markIn()` and HRManager adds only `markIn(String location)`. What does `Employee e = new HRManager(); e.markIn();` print?

**Answer.** Employee’s no-argument method runs. The new parameter creates an overload. It does not replace the inherited no-argument method. Calling `e.markIn("Office")` fails if Employee exposes no matching overload.

## 8. 🧪 Run the examples and fix four compiler errors

The ZIP contains shared classes. Compile **all files in src together** with JDK 21. In Eclipse import the whole src folder into one Java project and run the desired class containing `main`.

```sh
javac *.java
java UserDemo
java AttendanceDemo
java GateDemo
java CastDemo
java DebugDemo
```

Compare your results with `expected`. The files under `compiler-lab` deliberately fail. Compile them separately, for example with `javac Lab1.java`. Compare the messages with `diagnostics.txt`.

| Lab | Error to predict | Repair |
|---|---|---|
| 1 | Assigning an admin to String | Use a compatible base type or Object. |
| 2 | Assigning a broad reference to a child without checking | Use `instanceof` and bind the child variable. |
| 3 | Accessing `x` through a reference whose type lacks it | Use a checked subtype reference or expose an appropriate operation. |
| 4 | Calling `markIn()` through a parent that lacks the method | Declare the shared operation in the parent and override in the child. |

**Last revision rule.** Read the left side to decide what compiles. Follow the actual object to decide which override executes. For a cast, ask whether that object already belongs to the target type.

[Java 21 reference conversions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.6) · [Runtime method selection](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4.4) · [Object API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html)

---

[← Previous](31-Method-Overriding-and-Overloading-Day-32.md) · [Class index](README.md) · [Next →](33-Polymorphism-Practice-Day-34.md)
