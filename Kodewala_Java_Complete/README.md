<a id="start"></a>

# Kodewala · Core Java to backend engineering

**340 source pages · 33 study chapters · 99 answered interview questions · 33 guided exercises · 12 Java labs**

[Start at chapter 1](#ch1) · [Ten stream problems](#ch19) · [Spring](#ch24) · [Capstone](#project) · [Mock interview](#mock) · [Original notes](#archive)

**How to use this book** — Pick a chapter. Read the English explanation and retell the Hinglish reminder in your own words. Predict the lab output on paper. Try the exercise before expanding the hint and solution. Use the page links for the class wording, original assignments and additional interview prompts.

**Source and additions** — The archive converts the selectable text of *All Notes - Kodewala(Core & Advance).pdf* in page order. The study chapters, adapted programs and project are added teaching material. The archive retains the source’s wording, including older setup instructions and simplifications. Line breaks, bullets and table order can shift in conversion. Use the original layout for exact code and tables. The new answers cover the curated interview questions. Some original homework and interview prompts remain open for practice.

Keep the images, pages and labs directories beside this file. Each chapter is also available separately in the chapters directory.

**Running the labs** — Use JDK 21. Save a complete program with its public class name, for example `TrackOrder.java`. From its folder run `javac TrackOrder.java` and then `java TrackOrder 101`. In Eclipse create a Java project, add the class under src and choose Run As → Java Application. Printed outputs below use no arguments. Spring, JUnit and SQL fragments are exercises requiring their own dependencies.

## Study map

| Chapter | PDF pages | Lab |
|---|---|---|
| [01 · From source to a running JVM](#ch1) | [1–10](#src1) | — |
| [02 · Arguments, identifiers and parsing](#ch2) | [11–17](#src2) | TrackOrder |
| [03 · Data types, state and scope](#ch3) | [18–30](#src3) | — |
| [04 · Operators and interactive input](#ch4) | [31–36](#src4) | TicketDiscount |
| [05 · Methods and access control](#ch5) | [37–54](#src5) | — |
| [06 · Branches, loops and early exits](#ch6) | [55–68](#src6) | — |
| [07 · Break, continue and arrays](#ch7) | [69–79](#src7) | ProductScan |
| [08 · String identity and immutability](#ch8) | [80–90](#src8) | StringPool |
| [09 · Text processing and mutable builders](#ch9) | [91–103](#src9) | — |
| [10 · Encapsulation and construction](#ch10) | [104–115](#src10) | AccountDemo |
| [11 · Inheritance and abstraction](#ch11) | [116–128](#src11) | — |
| [12 · Overloading and dynamic dispatch](#ch12) | [129–140](#src12) | PaymentDemo |
| [13 · Interfaces and functional contracts](#ch13) | [141–155](#src13) | — |
| [14 · Exceptions and recovery](#ch14) | [156–163](#src14) | — |
| [15 · JDBC and transaction boundaries](#ch15) | [164–171](#src15) | StudentJdbc |
| [16 · Choosing a list, queue or deque](#ch16) | [172–180](#src16) | — |
| [17 · Sets, maps and key equality](#ch17) | [181–192](#src17) | Cart |
| [18 · Stream pipelines and collectors](#ch18) | [193–206](#src18) | — |
| [19 · Ten Stream interview programs](#ch19) | [207–209](#src19) | StreamTen |
| [20 · Maven and reproducible builds](#ch20) | [210–217](#src20) | — |
| [21 · JUnit and boundary tests](#ch21) | [218–221](#src21) | — |
| [22 · Thread safety and locking](#ch22) | [222–228](#src22) | Counter |
| [23 · Coordination, executors and futures](#ch23) | [229–236](#src23) | Mailbox |
| [24 · Spring IoC, injection and bean lifetime](#ch24) | [237–250](#src24) | — |
| [25 · Spring Data JPA and persistence](#ch25) | [251–260](#src25) | — |
| [26 · Spring MVC and HTTP responses](#ch26) | [261–273](#src26) | — |
| [27 · Spring Security and access decisions](#ch27) | [274–285](#src27) | — |
| [28 · AOP, validation and caching](#ch28) | [286–294](#src28) | — |
| [29 · Spring Boot configuration and test scope](#ch29) | [295–304](#src29) | — |
| [30 · Service boundaries and migration](#ch30) | [305–314](#src30) | — |
| [31 · Kafka partitions, offsets and delivery](#ch31) | [315–325](#src31) | OrderEvents |
| [32 · Distributed data, CQRS and sagas](#ch32) | [326–334](#src32) | — |
| [33 · Gateway, BFF and resilient releases](#ch33) | [335–340](#src33) | — |

<a id="ch1"></a>

## 01 · From source to a running JVM

[PDF pages 1–10](#src1) · [Study map](#start) · [Separate chapter](chapters/01.md)

A JDK supplies development tools and a runtime. Compile HelloWorld.java with `javac HelloWorld.java`, inspect the resulting bytecode with `javap -c HelloWorld`, then launch with `java HelloWorld`. The JVM loads classes, verifies bytecode and executes it. A JIT compiler may turn frequently executed paths into native instructions.

> **Hinglish** · Pehle source se bytecode banta hai. Machine ke hisaab se JVM usse chalati hai.

### 🎯 Interview round

<details>
<summary>1. Why can the same class file run on Linux and Windows?</summary>

Both JVMs understand the class-file format. They must support its version and required libraries. Native dependencies and hard-coded paths can still break portability.

</details>

<details>
<summary>2. What does “could not find or load main class” suggest?</summary>

Check the classpath root, package and case. For package shop, launch shop.HelloWorld from the directory above shop.

</details>

<details>
<summary>3. Is JRE a separate installation requirement?</summary>

It describes the runtime role. A full JDK already runs applications. Runtime packaging varies by distribution.

</details>

### ✍️ Practice

Break the spelling of println, then restore it and launch the wrong class. Classify each failure.

<details>
<summary>Hint</summary>

Identify which command fails.

</details>

<details>
<summary>Solution and reasoning</summary>

The compiler rejects an unknown method. The launcher cannot locate the second class even though compilation succeeded.

</details>

<a id="ch2"></a>

## 02 · Arguments, identifiers and parsing

[PDF pages 11–17](#src2) · [Study map](#start) · [Separate chapter](chapters/02.md)

An argument is text supplied by the caller. In `java TrackOrder 00102`, the first argument is the five-character string 00102. Parsing converts it to 102. The switch returns Shipped. If leading zeros identify a customer, keep the identifier as text.

> **Hinglish** · Input ka format aur business meaning alag cheezein hain.

### 🧪 [TrackOrder.java](labs/TrackOrder.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class TrackOrder {
    static String trackOrder(int id) {
        return switch (id) {
            case 101 -> "Packed";
            case 102 -> "Shipped";
            default -> "Unknown";
        };
    }
    public static void main(String[] args) {
        String raw = args.length == 0 ? "102" : args[0];
        try {
            int id = Integer.parseInt(raw.trim());
            System.out.println(trackOrder(id));
        } catch (NumberFormatException ex) {
            System.out.println("Enter a valid integer");
        }
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
Shipped
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

No arguments selects "102". Parsing yields the integer 102. The second switch arm returns Shipped. For abc the parser throws before lookup, so the catch branch prints the input message.

**Change one thing** — Pass " 101 " as one quoted argument, then pass an empty string.

</details>

### 🎯 Interview round

<details>
<summary>4. What happens with no arguments?</summary>

The array has length zero in a normal launch. Accessing index zero fails. The lab checks length and chooses a demonstration value.

</details>

<details>
<summary>5. Is 2ndOrder a valid name?</summary>

No. A digit cannot start a Java identifier. Use secondOrder or order2. Keywords such as class cannot name a variable.

</details>

<details>
<summary>6. Does parsing validate an order?</summary>

It validates the numeric representation and int range. Existence and permission checks are separate.

</details>

### ✍️ Practice

Try 101, 999, abc and 2147483648. Predict which inputs reach the switch.

<details>
<summary>Hint</summary>

An int has a maximum of 2147483647.

</details>

<details>
<summary>Solution and reasoning</summary>

Packed, Unknown, then two input errors. Only the first two reach the switch.

</details>

<a id="ch3"></a>

## 03 · Data types, state and scope

[PDF pages 18–30](#src3) · [Study map](#start) · [Separate chapter](chapters/03.md)

A field belongs to an object or class. A local variable belongs to its declaring block. Give Employee a shared company name, an individual salary and a local bonus. Two employees may share the company and still retain different salaries. A reference variable contains a reference value. Assigning it does not clone an object.

> **Hinglish** · Company sabki common hai, salary har employee ki apni hai.

### 🎯 Interview round

<details>
<summary>7. Why does a local int need initialization?</summary>

The compiler requires definite assignment before a read. Fields and array elements have default values.

</details>

<details>
<summary>8. What does static share?</summary>

One field for the defining class in its class loader. It does not provide thread safety.

</details>

<details>
<summary>9. Why can byte addition fail to compile?</summary>

Arithmetic on two byte variables normally promotes them to int. Narrowing the result may lose information. Check its range before converting.

</details>

### ✍️ Practice

Set int n to 50000. Compare long x = n*n with long y = (long)n*n.

<details>
<summary>Hint</summary>

Check the operand types before the assignment.

</details>

<details>
<summary>Solution and reasoning</summary>

x is −1794967296 due to int overflow. y is 2500000000 because multiplication uses long.

</details>

<a id="ch4"></a>

## 04 · Operators and interactive input

[PDF pages 31–36](#src4) · [Study map](#start) · [Separate chapter](chapters/04.md)

For a ₹7,884 subtotal, `10 / 100` in integer arithmetic gives zero. Multiplying first gives ₹788.40 before a cap. The lab works in paise and uses the ticket exercise with 10% for 3–5 and 15% for 6+. A ₹300 cap is reached by ₹3,000 at even the lower positive rate, so bounding the input there also prevents multiplication overflow.

> **Hinglish** · Pehle eligible rate nikalo, phir discount, phir cap lagao.

### 🧪 [TicketDiscount.java](labs/TicketDiscount.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class TicketDiscount {
    // Whole paise. Fractional paise round down by policy.
    static long discount(long subtotal, int tickets) {
        if (subtotal < 0 || tickets < 0) throw new IllegalArgumentException();
        int rate = tickets >= 6 ? 15 : tickets >= 3 ? 10 : 0;
        if (rate == 0) return 0;
        return Math.min(30_000L, Math.multiplyExact(Math.min(subtotal, 300_000L), rate) / 100);
    }
    public static void main(String[] args) {
        for (int n : new int[]{2, 3, 5, 6})
            System.out.println(n + " tickets -> " + discount(100_000, n) + " paise");
        System.out.println("Capped -> " + discount(788_400, 6));
        if (discount(Long.MAX_VALUE, 6) != 30_000) throw new AssertionError();
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
2 tickets -> 0 paise
3 tickets -> 10000 paise
5 tickets -> 10000 paise
6 tickets -> 15000 paise
Capped -> 30000
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

For 100000 paise and five tickets, rate is 10. Multiplication gives 1000000. Division gives 10000, which is below 30000. Six tickets select 15 instead. The final assertion checks that the protective bound also handles Long.MAX_VALUE.

**Change one thing** — Move the cap from ₹300 to ₹500. Recalculate the safe input bound before changing the constant.

</details>

### 🎯 Interview round

<details>
<summary>10. Why use &amp;&amp; in a null check?</summary>

`s != null && !s.isBlank()` skips the right operand when the left side is false.

</details>

<details>
<summary>11. Why can nextLine return immediately after nextInt?</summary>

The line separator can remain. Reading complete lines and parsing them gives consistent input handling.

</details>

<details>
<summary>12. What if the discount has fractional paise?</summary>

State a rounding rule. The lab truncates nonnegative fractions. A real invoice should use the agreed policy.

</details>

### ✍️ Practice

Test 199999, 200000 and 200001 paise for six tickets. Explain repeated outputs.

<details>
<summary>Hint</summary>

Calculate 15% with integer division.

</details>

<details>
<summary>Solution and reasoning</summary>

29999, 30000 and 30000. Truncation and the cap make nearby inputs produce the same output.

</details>

<a id="ch5"></a>

## 05 · Methods and access control

[PDF pages 37–54](#src5) · [Study map](#start) · [Separate chapter](chapters/05.md)

A method defines a callable operation with parameters and a result or side effect. For trackOrder, isolate parsing from lookup and display. This lets a test call the lookup without reading from a keyboard. Choose the narrowest visibility callers need.

> **Hinglish** · Method ko ek clear kaam do. Input aur printing alag rakhoge toh test easy hoga.

### 🎯 Interview round

<details>
<summary>13. Can return type alone distinguish overloads?</summary>

No. A caller may ignore the result. The parameter lists must distinguish these ordinary methods.

</details>

<details>
<summary>14. Can a method replace my object?</summary>

Java passes a copy of the reference. Mutation is visible through aliases. Reassigning the parameter changes only the local copy.

</details>

<details>
<summary>15. How does protected differ from package access?</summary>

Both allow same-package access. Across packages, protected also permits qualifying subclass access, subject to receiver restrictions for instance members.

</details>

### ✍️ Practice

Write a utility to calculate a total and an instance method to deposit it. Explain the boundary.

<details>
<summary>Hint</summary>

Ask which operation requires stored state.

</details>

<details>
<summary>Solution and reasoning</summary>

A static total can depend solely on arguments. deposit needs the selected account and must enforce its rules.

</details>

<a id="ch6"></a>

## 06 · Branches, loops and early exits

[PDF pages 55–68](#src6) · [Study map](#start) · [Separate chapter](chapters/06.md)

An if chain chooses the first true condition. Order overlapping discount thresholds from highest to lowest. A switch maps discrete choices such as membership categories. For repeated input, define the condition that guarantees progress before writing the loop.

> **Hinglish** · Agar pehli condition sabko match kar gayi toh agla discount kabhi nahi milega.

### 🎯 Interview round

<details>
<summary>16. Which loop for three retries?</summary>

A for loop makes the maximum explicit. For an unknown number of input lines use a while condition that reads the next line.

</details>

<details>
<summary>17. How does classic switch fall through?</summary>

After a matching colon label, execution can continue into following cases without break or return. Arrow cases have no such fall-through.

</details>

<details>
<summary>18. What boundary hides in “above ₹10000”?</summary>

Exactly ₹10000 is excluded by >. Confirm whether the business intended >= before coding.

</details>

### ✍️ Practice

Design Silver 5%, Gold 10%, Premium 20%, unknown 0%. Handle mixed case and null.

<details>
<summary>Hint</summary>

Guard null before normalizing with Locale.ROOT.

</details>

<details>
<summary>Solution and reasoning</summary>

Normalize once, switch on the normalized value and return one rate. Check GOLD, gold, blank and null.

</details>

<a id="ch7"></a>

## 07 · Break, continue and arrays

[PDF pages 69–79](#src7) · [Study map](#start) · [Separate chapter](chapters/07.md)

An array stores a fixed number of elements indexed from zero. For the page 70 search stop at the first apple16. For page 73 count every eligible item. A break in the second scan would skip bag. Both scans take O(n) worst-case time and O(1) extra space.

> **Hinglish** · Break loop ko rokta hai. Continue sirf current item ko skip karta hai.

### 🧪 [ProductScan.java](labs/ProductScan.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class ProductScan {
    public static void main(String[] args) {
        String[] products = {"tv", "apple15", "apple16", "bag", "apple16"};
        int first = -1, count = 0;
        for (int i = 0; i < products.length; i++) {
            if ("apple16".equals(products[i])) {
                first = i;
                break;
            }
        }
        for (String p : products) {
            if (p == null || p.startsWith("apple")) continue;
            count++;
        }
        System.out.println(first + " / " + count);
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
2 / 2
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

The first loop stops at index 2. The count is still zero. The next loop starts from the beginning, increments for tv, skips two apple entries, increments for bag and skips the final apple16.

**Change one thing** — Add null and Apple16. Explain how case sensitivity affects each loop.

</details>

### 🎯 Interview round

<details>
<summary>19. Why return −1 for a missing index?</summary>

Zero is a valid match. A negative sentinel distinguishes absence, but callers must check before indexing.

</details>

<details>
<summary>20. Does a final array prevent edits?</summary>

It prevents reassignment of that reference. Individual elements can still change.

</details>

<details>
<summary>21. Can a two-dimensional array have uneven rows?</summary>

Yes. Java uses arrays of arrays. Read each row’s own length and decide how to treat null rows.

</details>

### ✍️ Practice

Trace tv, apple15, apple16, bag, apple16. Then remove both matches.

<details>
<summary>Hint</summary>

Keep separate first and count variables.

</details>

<details>
<summary>Solution and reasoning</summary>

First scan visits indices 0, 1, 2. Second counts tv and bag. Without both matches the result is −1 and 2.

</details>

<a id="ch8"></a>

## 08 · String identity and immutability

[PDF pages 80–90](#src8) · [Study map](#start) · [Separate chapter](chapters/08.md)

String represents an immutable sequence. Distinguish the number of reference variables from the number of distinct objects. With an already pooled Kodewala literal, two explicit new expressions create two fresh String objects. Counting the literal too gives three distinct strings in this scenario. Ignore implementation details such as internal arrays.

> **Hinglish** · Naam same ho sakta hai, object alag ho sakta hai.

```mermaid
flowchart TD
    L["literal"] --> P["Canonical Kodewala"]
    A["a"] --> X["Fresh String A"]
    B["b"] --> Y["Fresh String B"]
    I["a.intern() result"] --> P
```

### 🧪 [StringPool.java](labs/StringPool.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class StringPool {
    public static void main(String[] args) {
        String literal = "Kodewala";
        String a = new String(literal), b = new String(literal);
        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(a.intern() == literal);
        a.concat(" Academy");
        System.out.println(a);
        StringBuilder label = new StringBuilder(a);
        String snapshot = label.toString();
        label.append(" Academy");
        System.out.println(snapshot + " | " + label);
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
false
true
true
Kodewala
Kodewala | Kodewala Academy
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

Both new expressions create fresh references. Identity fails and content equality passes. intern finds the canonical reference. concat returns an unused result. The builder changes after snapshot creation, so printing both shows the original and extended names.

**Change one thing** — Replace new String(literal) with literal on both sides and predict the first comparison.

</details>

### 🎯 Interview round

<details>
<summary>22. Why does == fail for equal text?</summary>

It compares reference identity for objects. String.equals compares content. Objects.equals handles two nullable references.

</details>

<details>
<summary>23. Does concat change a?</summary>

No. The returned string must be captured. The old reference continues to identify its original value.

</details>

<details>
<summary>24. Is the pool separate from all heap objects?</summary>

Think of interning as finding the canonical reference. A pooled String is still an object. The three-object diagram is a reference model.

</details>

### ✍️ Practice

Predict the results for a = "Ko" + "dewala" and b = new String(a).

<details>
<summary>Hint</summary>

Literal concatenation here is a constant expression.

</details>

<details>
<summary>Solution and reasoning</summary>

a == "Kodewala" is true, a == b is false and a.equals(b) is true.

</details>

<a id="ch9"></a>

## 09 · Text processing and mutable builders

[PDF pages 91–103](#src9) · [Study map](#start) · [Separate chapter](chapters/09.md)

Split an order line, trim the fields, validate the expected count and only then parse quantities. StringBuilder lets a loop append to a mutable buffer. A snapshot made with toString stays unchanged after later edits. Repeatedly copying an ever-growing immutable prefix can cost quadratic time.

> **Hinglish** · Loop mein pieces jodo aur end mein final string banao.

### 🎯 Interview round

<details>
<summary>25. Why does split lose a final empty field?</summary>

The default drops trailing empty strings. Use `line.split(",", -1)` for simple delimiter-separated input. Quoted CSV needs a CSV parser.

</details>

<details>
<summary>26. Does length count visible symbols?</summary>

It counts UTF-16 code units. Supplementary code points use two. A displayed grapheme may combine several code points.

</details>

<details>
<summary>27. Does StringBuffer make a check and append atomic?</summary>

Individual synchronized calls do not protect a multi-call rule. Prefer a local builder or protect the entire operation.

</details>

### ✍️ Practice

Parse "101,UPI," while preserving a missing address.

<details>
<summary>Hint</summary>

Compare the lengths with and without the negative limit.

</details>

<details>
<summary>Solution and reasoning</summary>

The default yields two fields. The negative limit yields three. Reject the third if a nonblank address is mandatory.

</details>

<a id="ch10"></a>

## 10 · Encapsulation and construction

[PDF pages 104–115](#src10) · [Study map](#start) · [Separate chapter](chapters/10.md)

An invariant is a condition that must hold after every successful operation. For this account, balance must stay nonnegative. Constructors check starting state and withdraw validates before subtraction. A rejected withdrawal leaves the balance at 380. Both variables point to that same account.

> **Hinglish** · Balance ko private rakho aur har change se pehle rule check karo.

### 🧪 [AccountDemo.java](labs/AccountDemo.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class AccountDemo {
    static class Account {
        private long balance;
        Account() { this(0); }
        Account(long initial) {
            if (initial < 0) throw new IllegalArgumentException();
            balance = initial;
        }
        void withdraw(long amount) {
            if (amount <= 0 || amount > balance)
                throw new IllegalArgumentException("Invalid withdrawal");
            balance -= amount;
        }
        long balance() { return balance; }
    }
    public static void main(String[] args) {
        Account account = new Account(500);
        Account alias = account;
        alias.withdraw(120);
        try { account.withdraw(400); }
        catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
        System.out.println(account.balance());
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
Invalid withdrawal
380
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

Construction stores 500. Assigning alias copies the reference. The first withdrawal changes the shared account to 380. The second request is too large, so the guard throws before subtraction. The catch prints the reason and execution continues.

**Change one thing** — Try to withdraw exactly 380 after the first withdrawal and explain why no error appears.

</details>

### 🎯 Interview round

<details>
<summary>28. Why avoid a public balance setter?</summary>

It could bypass validation, limits or audit events. A domain operation captures the intent.

</details>

<details>
<summary>29. Is every no-argument constructor a default constructor?</summary>

The compiler supplies a default constructor when no constructor is declared for an ordinary class. A manually written no-arg constructor is explicit.

</details>

<details>
<summary>30. Can this() and super() both be invoked directly in one constructor?</summary>

No. Delegation through this eventually reaches a constructor that invokes the superclass. Cycles are rejected.

</details>

### ✍️ Practice

Test initial −1, withdrawal 0, exact balance and one above balance on fresh accounts.

<details>
<summary>Hint</summary>

Check state after failure as well as the exception.

</details>

<details>
<summary>Solution and reasoning</summary>

Reject the first two. An exact withdrawal leaves zero. An excessive withdrawal must leave the original balance intact.

</details>

<a id="ch11"></a>

## 11 · Inheritance and abstraction

[PDF pages 116–128](#src11) · [Study map](#start) · [Separate chapter](chapters/11.md)

An abstract account can enforce shared withdrawal rules and delegate fee calculation to a subclass. A savings account and current account can share this contract if each satisfies the promised behavior. If fees vary independently, inject a fee policy instead of creating a subclass for every combination.

> **Hinglish** · Common rule parent mein rakho. Jo rule alag badalta hai usko separate policy do.

### 🎯 Interview round

<details>
<summary>31. Can an abstract class have a constructor?</summary>

Yes. Constructing a concrete subclass initializes its superclass portion first. An abstract class cannot be instantiated directly.

</details>

<details>
<summary>32. What is the interface diamond conflict?</summary>

Two unrelated inherited defaults with the same signature require an explicit override. It may delegate to a direct parent interface using A.super.method().

</details>

<details>
<summary>33. Are constructors inherited?</summary>

No. A subclass constructor invokes a superclass constructor, explicitly or implicitly.

</details>

### ✍️ Practice

A child adds a ₹10 fee to withdraw(100) while the base contract promises an exact ₹100 debit. Is it substitutable?

<details>
<summary>Hint</summary>

Review what a caller can rely on.

</details>

<details>
<summary>Solution and reasoning</summary>

No. Expose the fee in the contract or separate quoting and debit so callers can predict the total.

</details>

<a id="ch12"></a>

## 12 · Overloading and dynamic dispatch

[PDF pages 129–140](#src12) · [Study map](#start) · [Separate chapter](chapters/12.md)

Overload resolution chooses a signature at compile time. Overriding selects an implementation of that signature using the runtime receiver. The page 135 payment exercise combines both. For Payment p = new Upi(), process(p) selects process(Payment). Inside it, p.pay invokes Upi.pay.

> **Hinglish** · Compiler reference type dekhta hai. Override ke time actual object decide karta hai.

```mermaid
flowchart TD
    A["process(p)"] --> B{"Declared argument type?"}
    B -->|Payment| C["process(Payment)"]
    B -->|Upi| D["process(Upi)"]
    C --> E["Invoke pay on actual receiver"]
    D --> E
    E --> F["Upi.pay for a Upi object"]
```

### 🧪 [PaymentDemo.java](labs/PaymentDemo.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class PaymentDemo {
    interface Payment { String pay(int amount); }
    static class Upi implements Payment {
        public String pay(int amount) { return "UPI " + amount; }
    }
    static class Card implements Payment {
        public String pay(int amount) { return "Card " + amount; }
    }
    static void process(Payment p) { System.out.println("General " + p.pay(100)); }
    static void process(Upi p) { System.out.println("Specific " + p.pay(100)); }
    public static void main(String[] args) {
        Payment p = new Upi();
        process(p);
        process(new Upi());
        process(new Card());
        process(amount -> "Wallet " + amount);
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
General UPI 100
Specific UPI 100
General Card 100
General Wallet 100
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

The four calls select General, Specific, General and General. The receiver then supplies UPI, UPI, Card and Wallet. Only the second expression has the declared Upi type at the call site.

**Change one thing** — Add a variable of type Payment holding a Card. Explain whether adding process(Card) changes process(variable).

</details>

### 🎯 Interview round

<details>
<summary>34. Can an override narrow visibility?</summary>

No. Callers using the base contract must retain access. A compatible covariant reference return type is allowed.

</details>

<details>
<summary>35. Can an override add a checked exception?</summary>

It cannot introduce a broader checked exception outside the inherited contract. It may narrow or omit one.

</details>

<details>
<summary>36. How do static methods behave?</summary>

A subclass can hide a static method. Selection uses compile-time type information.

</details>

### ✍️ Practice

Design booking by name, name plus email, and name plus phone. Why do two overloads clash?

<details>
<summary>Hint</summary>

Parameter names do not appear in the signature.

</details>

<details>
<summary>Solution and reasoning</summary>

Both contact overloads would be (String, String). Use bookByEmail and bookByPhone or distinct Email and Phone value types.

</details>

<a id="ch13"></a>

## 13 · Interfaces and functional contracts

[PDF pages 141–155](#src13) · [Study map](#start) · [Separate chapter](chapters/13.md)

An interface specifies behavior a caller can use across implementations. Give checkout a Payment dependency. A test can pass a lambda that records the amount. Keep mutable per-customer state in an object, since interface fields are constants.

> **Hinglish** · Caller ko bas contract pata hona chahiye. Implementation change karna easy ho jata hai.

### 🎯 Interview round

<details>
<summary>37. What makes an interface functional?</summary>

One abstract method contract after inheritance and Object-method rules. Static and default helpers do not count. @FunctionalInterface makes the compiler verify it.

</details>

<details>
<summary>38. How do Predicate, Function and Consumer differ?</summary>

Predicate tests and returns boolean. Function transforms T to R. Consumer accepts T and returns no result.

</details>

<details>
<summary>39. What is a marker interface?</summary>

It signals a property through type membership. Serializable is an example. It does not itself define a conversion method.

</details>

### ✍️ Practice

Choose contracts to filter paid orders, extract order IDs and print them.

<details>
<summary>Hint</summary>

Write the input and output of each operation.

</details>

<details>
<summary>Solution and reasoning</summary>

Predicate<Order>, Function<Order, Integer>, Consumer<Integer>. Use a method reference for printing.

</details>

<a id="ch14"></a>

## 14 · Exceptions and recovery

[PDF pages 156–163](#src14) · [Study map](#start) · [Separate chapter](chapters/14.md)

An exception interrupts normal flow until a matching handler is found. Catch where a useful action is possible. Preserve the original cause when converting an infrastructure failure into a domain exception. Use try-with-resources for closeable resources.

> **Hinglish** · Error ko chupao mat. Jahan handle kar sakte ho wahin catch karo.

### 🎯 Interview round

<details>
<summary>40. What does checked mean?</summary>

The compiler requires a checked exception to be caught or declared. RuntimeException and Error families are unchecked.

</details>

<details>
<summary>41. Does finally always run?</summary>

It normally runs on return and exception unwinding. Abrupt JVM termination can prevent it. Returning in finally can mask an earlier exception.

</details>

<details>
<summary>42. What if close also fails?</summary>

With try-with-resources, a failure from the body stays primary and close failures are suppressed. Inspect getSuppressed().

</details>

### ✍️ Practice

Design invalid amount, insufficient balance and unavailable database responses.

<details>
<summary>Hint</summary>

Separate bad input, business conflict and infrastructure failure.

</details>

<details>
<summary>Solution and reasoning</summary>

Reject malformed values before mutation. Report insufficient funds as a business outcome. Preserve the database cause and avoid telling the user a failed write succeeded.

</details>

<a id="ch15"></a>

## 15 · JDBC and transaction boundaries

[PDF pages 164–171](#src15) · [Study map](#start) · [Separate chapter](chapters/15.md)

JDBC is the Java API for relational database access. In the student insert, acquire a connection, bind id, name and address to placeholders, execute and inspect the affected row count. The helper owns its statement. The caller owns the transaction. The lab deliberately rolls back.

> **Hinglish** · Statement ka kaam query chalana hai. Commit ka decision transaction owner leta hai.

**Optional database exercise** · In a disposable MySQL schema, create a transactional table with `CREATE TABLE students (id INT PRIMARY KEY, name VARCHAR(80), address VARCHAR(160)) ENGINE=InnoDB;`. Provide the driver on your classpath and set LAB_JDBC_URL, LAB_USER and LAB_PASSWORD locally. Never commit credentials. With a free ID, expect an update count of 1 and no persisted row after rollback. Only the no-database path was run here.

### 🧪 [StudentJdbc.java](labs/StudentJdbc.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class StudentJdbc {
    static int insert(java.sql.Connection connection, int id, String name, String address)
            throws java.sql.SQLException {
        String sql = "INSERT INTO students (id, name, address) VALUES (?, ?, ?)";
        try (var ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, address);
            return ps.executeUpdate();
        }
    }
    public static void main(String[] args) throws Exception {
        String url = System.getenv("LAB_JDBC_URL");
        if (url == null) {
            System.out.println("No database configured");
            return;
        }
        try (var c = java.sql.DriverManager.getConnection(url,
                System.getenv("LAB_USER"), System.getenv("LAB_PASSWORD"))) {
            c.setAutoCommit(false);
            try { System.out.println(insert(c, 101, "Afnan", "Gokak")); }
            finally { c.rollback(); } // disposable demo, leave no inserted row
        }
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
No database configured
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

Without LAB_JDBC_URL the program prints a message and returns. With a database, the insert helper binds positions 1, 2 and 3, executes once and closes the statement. The finally block requests rollback before the connection closes.

**Change one thing** — Compare a fresh primary key with a duplicate in an isolated test schema.

</details>

### 🎯 Interview round

<details>
<summary>43. Why PreparedStatement?</summary>

Values are bound separately from SQL structure. Dynamic table or column names need an explicit set of allowed choices.

</details>

<details>
<summary>44. Is Class.forName always required?</summary>

JDBC drivers supporting automatic registration can be discovered on the classpath. Check driver packaging when no suitable driver is found.

</details>

<details>
<summary>45. When do I use executeQuery?</summary>

For a result set. Advance with next before reading columns. executeUpdate returns an affected-row count for ordinary insert, update or delete operations.

</details>

### ✍️ Practice

Insert student 101 twice with id as a primary key in one transaction. What should remain after a rollback?

<details>
<summary>Hint</summary>

Start with no 101 and use a transactional table.

</details>

<details>
<summary>Solution and reasoning</summary>

The duplicate fails. Roll back the entire transaction and verify no 101 exists using another connection.

</details>

<a id="ch16"></a>

## 16 · Choosing a list, queue or deque

[PDF pages 172–180](#src16) · [Study map](#start) · [Separate chapter](chapters/16.md)

Choose by operations. A resizable array gives constant-time indexed reads and amortized constant-time appends. A linked list walks to an index before relinking nodes. For a queue of incoming orders, use ArrayDeque with offerLast and pollFirst. For scheduling by urgency use a priority queue with an explicit tie-breaker.

> **Hinglish** · Pehle decide karo ki index chahiye, queue chahiye ya priority.

### 🎯 Interview round

<details>
<summary>46. Why is append only amortized O(1)?</summary>

A resize may copy O(n) references. Geometric growth spreads those copies over many appends. Capacity is distinct from size.

</details>

<details>
<summary>47. When does LinkedList insertion cost O(1)?</summary>

At a known end or through an already positioned iterator. Finding an arbitrary index typically costs O(n).

</details>

<details>
<summary>48. Why can a linked list loop take quadratic time?</summary>

Repeated get(i) repeats traversal. An iterator advances one node at a time for O(n) total.

</details>

### ✍️ Practice

Implement a support queue with two regular requests and one urgent request. Define removal order.

<details>
<summary>Hint</summary>

Use both ends of a deque.

</details>

<details>
<summary>Solution and reasoning</summary>

offerLast A, offerLast B, offerFirst U. Poll U, A, B, then null. Continuous urgent work can starve ordinary requests.

</details>

<a id="ch17"></a>

## 17 · Sets, maps and key equality

[PDF pages 181–192](#src17) · [Study map](#start) · [Separate chapter](chapters/17.md)

A map associates one value with each key. In the cart lab, two equal product records generate the same hash code. The map locates a bucket and checks equality before merging counts. If a product name can change, key by stable ID instead. LinkedHashMap keeps first insertion order by default.

> **Hinglish** · Hash bucket tak le jaata hai. Equality decide karti hai ki key same hai ya nahi.

| Need | Choice | Typical cost and limitation |
|---|---|---|
| Index by position | ArrayList | O(1) get, O(n) middle insertion |
| FIFO or stack | ArrayDeque | Amortized O(1) at ends, no null |
| Unique membership | HashSet | Expected O(1) lookup, unspecified order |
| Stable key iteration | LinkedHashMap | Expected O(1) lookup, extra links |
| Sorted keys | TreeMap | O(log n) lookup and updates |
| Next smallest task | PriorityQueue | O(1) peek, O(log n) poll, iteration has no sorted guarantee |

### 🧪 [Cart.java](labs/Cart.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class Cart {
    record Product(int id, String name) {}
    public static void main(String[] args) {
        Map<Product,Integer> units = new LinkedHashMap<>();
        for (Product p : List.of(new Product(1,"Phone"), new Product(2,"TV"),
                                 new Product(1,"Phone")))
            units.merge(p, 1, Integer::sum);
        units.forEach((p, n) -> System.out.println(p.name() + " x " + n));
        List<Integer> ids = new ArrayList<>(List.of(2, 0, 1));
        ids.remove(Integer.valueOf(0));
        System.out.println(ids);
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
Phone x 2
TV x 1
[2, 1]
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

The map starts empty. Product 1 gets count 1, product 2 gets count 1, then an equal product 1 merges to 2. Iteration keeps Phone before TV. Removing the boxed zero from the list retains 2 and 1.

**Change one thing** — Change only the final product name. Observe why a record with two components is a poor key if only id defines identity.

</details>

### 🎯 Interview round

<details>
<summary>49. Does the same hash imply equality?</summary>

No. Distinct keys may collide. Equal keys must have equal hashes. Avoid changing equality fields while a key is stored.

</details>

<details>
<summary>50. Why can TreeSet lose a different product?</summary>

It treats a comparison result of zero as equivalent. A price-only comparator collapses same-price products. Add an ID tie-breaker.

</details>

<details>
<summary>51. Is an unmodifiable view a snapshot?</summary>

Collections.unmodifiableList reflects changes made through the backing list. List.copyOf gives an unmodifiable shallow copy and rejects null elements.

</details>

### ✍️ Practice

Explain why removing 0 from [2,0,1] might remove 2.

<details>
<summary>Hint</summary>

Look at remove(int) and remove(Object).

</details>

<details>
<summary>Solution and reasoning</summary>

remove(0) deletes index zero. remove(Integer.valueOf(0)) deletes the first equal value.

</details>

<a id="ch18"></a>

## 18 · Stream pipelines and collectors

[PDF pages 193–206](#src18) · [Study map](#start) · [Separate chapter](chapters/18.md)

A stream describes a traversal. Intermediate operations build a pipeline. A terminal operation requests a result. For [3,4,6,8], filter even, square, limit to two, then collect. A sequential traversal rejects 3, emits 16 and 36, and can stop before 8. Sorting before limiting may require seeing all inputs.

> **Hinglish** · Terminal operation aane par processing start hoti hai. Har step par list banana zaroori nahi.

### 🎯 Interview round

<details>
<summary>52. How does flatMap differ from map?</summary>

map transforms each input into one result. flatMap turns each input into a stream and flattens those streams. Use it for all items across orders.

</details>

<details>
<summary>53. Can I reuse a stream after count?</summary>

No. Build another stream from the source. Use a collection if you need repeated traversal.

</details>

<details>
<summary>54. Why avoid mutating an external list from parallel forEach?</summary>

Concurrent updates may race and order may change. Use a collector with the required ordering semantics.

</details>

### ✍️ Practice

Compute filter-even then limit-two and reverse the operations on [3,4,6,8].

<details>
<summary>Hint</summary>

Count how many inputs reach the filter.

</details>

<details>
<summary>Solution and reasoning</summary>

Filtering first yields [4,6]. Limiting first leaves [3,4], so only [4] passes.

</details>

<a id="ch19"></a>

## 19 · Ten Stream interview programs

[PDF pages 207–209](#src19) · [Study map](#start) · [Separate chapter](chapters/19.md)

For each question decide the duplicate rule, ordering and empty-input behavior before choosing operations. On [9,9,6,4,4], sorting and skipping one yields 9. Distinct first yields [9,6,4], so the second distinct maximum is 6. For a large stream, keeping two distinct running maxima can avoid sorting.

> **Hinglish** · Second highest poochha toh pehle clarify karo ki duplicate count karna hai ya nahi.

### Try each task before opening the code

| # | Task | Hint | Time for the lab approach |
|---|---|---|---|
| 1 | Second distinct maximum | Deduplicate, reverse sort, skip one | O(n + k log k) expected |
| 2 | Character counts | Code points and counting | O(n) expected |
| 3 | Each duplicate once | Filter counts above one | O(n) expected |
| 4 | Reverse each word | Split, reverse, join | O(n) for ordinary spaces |
| 5 | Longest word | Compare lengths | O(n) |
| 6 | Sort by length | Stable comparator | O(n log n) |
| 7 | Merge uniquely | Concat and distinct | O(n + m) expected |
| 8 | First unique character | Retain encounter order | O(n) expected |
| 9 | Group by length | Sorted group keys | O(n log(k+1)) |
| 10 | Sum even squares | Widen before multiplication | O(n) |

Here n and m count input elements or text units, and k counts distinct keys. Counts use O(k) map space. Sorting and grouped output can require O(n) space. The maximum and sum reductions use O(1) working state. Task 4 assumes ordinary space-separated words. Code points in tasks 2 and 8 may still be parts of one visible symbol.

### 🧪 [StreamTen.java](labs/StreamTen.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class StreamTen {
    static Map<String,Long> counts(String text) {
        return text.codePoints().mapToObj(Character::toString)
            .collect(Collectors.groupingBy(s -> s, LinkedHashMap::new, Collectors.counting()));
    }
    public static void main(String[] args) {
        List<Integer> nums = List.of(9, 9, 6, 4, 4);
        List<String> words = List.of("UPI", "card", "pay");
        String text = "swiss";

        // 1. Second distinct maximum
        System.out.println(nums.stream().distinct().sorted(Comparator.reverseOrder())
            .skip(1).findFirst());

        // 2. Frequency in first encounter order
        System.out.println(counts(text));

        // 3. Each repeated value once
        var freq = nums.stream().collect(Collectors.groupingBy(
            n -> n, LinkedHashMap::new, Collectors.counting()));
        System.out.println(freq.entrySet().stream().filter(e -> e.getValue() > 1)
            .map(Map.Entry::getKey).toList());

        // 4. Reverse letters within words, normalizing ordinary spaces
        System.out.println(Arrays.stream("pay by card".split(" +"))
            .map(w -> new StringBuilder(w).reverse().toString())
            .collect(Collectors.joining(" ")));

        // 5. Longest by UTF-16 length
        System.out.println(words.stream().max(Comparator.comparingInt(String::length)));

        // 6. Stable length sort
        System.out.println(words.stream().sorted(Comparator.comparingInt(String::length)).toList());

        // 7. Union retaining encounter order
        System.out.println(Stream.concat(nums.stream(), Stream.of(6, 2)).distinct().toList());

        // 8. First unique code point
        System.out.println(counts(text).entrySet().stream().filter(e -> e.getValue() == 1L)
            .map(Map.Entry::getKey).findFirst());

        // 9. Group by length, sorted keys
        var grouped = words.stream().collect(Collectors.groupingBy(
            String::length, TreeMap::new, Collectors.toList()));
        System.out.println(grouped);

        // 10. Sum of even squares for small inputs
        System.out.println(nums.stream().filter(n -> n % 2 == 0).mapToLong(n -> (long)n*n).sum());
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
Optional[6]
{s=3, w=1, i=1}
[9, 4]
yap yb drac
Optional[card]
[UPI, pay, card]
[9, 6, 4, 2]
Optional[w]
{3=[UPI, pay], 4=[card]}
68
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

The ten output lines follow the numbered tasks. For swiss, counts progress through s=1, w=1, i=1, s=2, s=3. The first unique key is w. Even values 6, 4 and 4 contribute 36 + 16 + 16 = 68.

**Change one thing** — Replace swiss with aabb and test a list containing just one distinct number.

</details>

### 🎯 Interview round

<details>
<summary>55. Why LinkedHashMap for first unique?</summary>

A frequency map remembers counts. Encounter order makes the first count of one correspond to the earliest unique character.

</details>

<details>
<summary>56. Why use Optional?</summary>

Empty input or just one distinct element may have no answer. A sentinel like −1 can also be a legitimate input.

</details>

<details>
<summary>57. What does widening before squaring fix?</summary>

It avoids intermediate int overflow. A sum of many long squares can still overflow. State input bounds or use exact arithmetic.

</details>

### ✍️ Practice

Change the numbers to [4,4] and the text to aabb. Predict tasks 1, 3, 8 and 10.

<details>
<summary>Hint</summary>

Distinct applies to task 1 but every occurrence contributes to task 10.

</details>

<details>
<summary>Solution and reasoning</summary>

Optional.empty, [4], Optional.empty and 32.

</details>

<a id="ch20"></a>

## 20 · Maven and reproducible builds

[PDF pages 210–217](#src20) · [Study map](#start) · [Separate chapter](chapters/20.md)

A POM describes project coordinates, dependencies and plugins. In a typical Java project, put production classes in src/main/java and tests in src/test/java. Run mvn -version to inspect the Java installation used by Maven. Run mvn clean verify from the directory containing pom.xml.

> **Hinglish** · IDE se chale toh bhi clean build karke check karo.

### 🎯 Interview round

<details>
<summary>58. What is a transitive dependency?</summary>

A library required by a dependency. Inspect mvn dependency:tree to see which version and path were selected.

</details>

<details>
<summary>59. How do package and install differ?</summary>

Package creates the artifact. Install also places it in the local Maven repository for other local projects.

</details>

<details>
<summary>60. Why test scope?</summary>

JUnit is needed for compiling and running tests. Application code should not require the test framework at runtime.

</details>

### ✍️ Practice

The IDE builds, but Maven fails on a record. Investigate.

<details>
<summary>Hint</summary>

Compare toolchains and configured compiler release.

</details>

<details>
<summary>Solution and reasoning</summary>

Check mvn -version, project compiler settings and IDE language level. Align them and rerun a clean build.

</details>

<a id="ch21"></a>

## 21 · JUnit and boundary tests

[PDF pages 218–221](#src21) · [Study map](#start) · [Separate chapter](chapters/21.md)

A useful test states the behavior, sets up only the necessary input, performs one operation and checks a visible outcome. For TicketDiscount use independent expected amounts. Repeating the production formula inside a test can reproduce the same bug.

> **Hinglish** · Expected answer khud nikalo. Code ka formula test mein copy mat karo.

### 🎯 Interview round

<details>
<summary>61. What does assertThrows prove?</summary>

That the supplied operation throws a matching exception type. Check the object afterward if unchanged state matters.

</details>

<details>
<summary>62. Why use parameterized tests?</summary>

One behavior can be checked with many input-output pairs, each reported separately.

</details>

<details>
<summary>63. What needs an integration test?</summary>

Database constraints, actual mapping and transaction behavior require the relevant infrastructure. A unit test can verify local branching independently.

</details>

### ✍️ Practice

Write cases that catch changing >= 6 to > 6 and removing the cap.

<details>
<summary>Hint</summary>

One case should stay below the cap.

</details>

<details>
<summary>Solution and reasoning</summary>

At 100000 paise and six tickets expect 15000. At 400000 paise and six tickets expect 30000.

</details>

<a id="ch22"></a>

## 22 · Thread safety and locking

[PDF pages 222–228](#src22) · [Study map](#start) · [Separate chapter](chapters/22.md)

A race appears when correctness depends on timing. With stock one, both buyers can read one before either writes zero. Both may report success. compareAndSet atomically checks the expected value and updates it. This lab protects one in-memory variable in one process.

> **Hinglish** · Check aur update ke beech dusra thread aa sakta hai.

### 🧪 [Counter.java](labs/Counter.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class Counter {
    public static void main(String[] args) throws Exception {
        AtomicInteger stock = new AtomicInteger(1);
        Callable<Boolean> buy = () -> stock.compareAndSet(1, 0);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            Future<Boolean> a = pool.submit(buy);
            Future<Boolean> b = pool.submit(buy);
            int sold = (a.get() ? 1 : 0) + (b.get() ? 1 : 0);
            System.out.println("Sold " + sold + ", remaining " + stock.get());
        } finally { pool.shutdown(); }
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
Sold 1, remaining 0
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

If worker B wins, its compareAndSet changes 1 to 0 and returns true. A sees 0 and fails. Reversing the schedule changes the winning identity but preserves the sum of one. Waiting for both futures makes the final observation meaningful.

**Change one thing** — Submit ten attempts and count the successful futures. Keep the starting stock at one.

</details>

### 🎯 Interview round

<details>
<summary>64. Why does volatile fail for count++?</summary>

Visibility does not combine read, add and write into one atomic operation. Use an atomic counter or a shared lock.

</details>

<details>
<summary>65. What does synchronized lock?</summary>

An instance method locks its receiver. A static synchronized method locks the Class object. Different receivers usually have different monitors.

</details>

<details>
<summary>66. How can a deadlock be prevented?</summary>

Acquire multiple locks in a consistent global order. Avoid holding them during slow external calls. Release explicit locks in finally.

</details>

### ✍️ Practice

Two counters start at 0. One is shared and one is local to each worker. Which detects total purchases?

<details>
<summary>Hint</summary>

Ask which memory is shared.

</details>

<details>
<summary>Solution and reasoning</summary>

Local counts require a final reduction. A shared count needs safe updates. For the last item, also make the stock condition and update atomic together.

</details>

<a id="ch23"></a>

## 23 · Coordination, executors and futures

[PDF pages 229–236](#src23) · [Study map](#start) · [Separate chapter](chapters/23.md)

A one-slot mailbox has two conditions. A producer waits while occupied and a consumer waits while empty. wait releases the monitor and reacquires it before returning. The loop rechecks the condition after waking. The lab transfers 1, 2 and 3 exactly once in a normal run.

> **Hinglish** · Notification milne par bhi condition dobara check karo.

### 🧪 [Mailbox.java](labs/Mailbox.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class Mailbox {
    static class Slot {
        private Integer item;
        synchronized void put(int n) throws InterruptedException {
            while (item != null) wait();
            item = n;
            notifyAll();
        }
        synchronized int take() throws InterruptedException {
            while (item == null) wait();
            int value = item;
            item = null;
            notifyAll();
            return value;
        }
    }
    public static void main(String[] args) throws Exception {
        Slot s = new Slot();
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            Future<Void> writer = pool.submit(() -> {
                for (int i = 1; i <= 3; i++) s.put(i);
                return null;
            });
            Future<Integer> reader = pool.submit(() -> s.take() + s.take() + s.take());
            System.out.println(reader.get(5, TimeUnit.SECONDS));
            writer.get(5, TimeUnit.SECONDS);
        } finally { pool.shutdownNow(); }
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
6
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

One possible sequence is put(1), take(), put(2), take(), put(3), take(). Each take resets the slot before notification. If the writer gets ahead it waits. The reader adds the received values to produce 6.

**Change one thing** — Change the producer count to two without changing the reader. Explain the timed wait and how the executor is stopped.

</details>

### 🎯 Interview round

<details>
<summary>67. What distinguishes wait from sleep?</summary>

wait requires monitor ownership and releases that monitor while waiting. sleep pauses the thread while retaining held monitors.

</details>

<details>
<summary>68. Why might a single worker stall this lab?</summary>

A producer may fill the slot and wait again while the consumer is queued behind it. Provide concurrent workers or redesign the interaction.

</details>

<details>
<summary>69. What does Future.get do?</summary>

It waits for completion and returns the result, or reports failure. A timed get bounds the caller’s wait. A timeout alone does not cancel the task.

</details>

### ✍️ Practice

Replace the slot with a library queue. Preserve capacity and backpressure.

<details>
<summary>Hint</summary>

Look for a blocking queue.

</details>

<details>
<summary>Solution and reasoning</summary>

Use new ArrayBlockingQueue<Integer>(1), put and take. Decide how interruption and shutdown signal termination.

</details>

<a id="ch24"></a>

## 24 · Spring IoC, injection and bean lifetime

[PDF pages 237–250](#src24) · [Study map](#start) · [Separate chapter](chapters/24.md)

Inversion of control gives the container responsibility for building and connecting components. Dependency injection supplies collaborators from outside. For checkout, create a Payment implementation, inject it through the service constructor and inject the service into the controller. A unit test can still construct the service directly.

> **Hinglish** · Service apne andar dependency banane ke bajay constructor se leti hai.

### 🎯 Interview round

<details>
<summary>70. Why does a bean go missing?</summary>

Check registration, component scanning, profile activation and conditional configuration. Inspect the required type and the deepest cause in the startup error.

</details>

<details>
<summary>71. What if two implementations match?</summary>

Use a qualifier for a specific choice or designate a primary default. A collection of implementations works for dynamic routing.

</details>

<details>
<summary>72. Is a singleton safe for request data?</summary>

The default singleton is shared per bean definition per container. Store request-specific state in local variables or an appropriate scope.

</details>

### ✍️ Practice

A prototype is injected once into a singleton. Why is the same instance reused?

<details>
<summary>Hint</summary>

Consider when the dependency is resolved.

</details>

<details>
<summary>Solution and reasoning</summary>

Construction resolves it once. Use a provider to request a new instance each time if fresh state is required.

</details>

<a id="ch25"></a>

## 25 · Spring Data JPA and persistence

[PDF pages 251–260](#src25) · [Study map](#start) · [Separate chapter](chapters/25.md)

JPA defines persistence contracts, Hibernate can implement them, and Spring Data JPA supplies repository abstractions. Within a transaction a loaded entity can be managed. Dirty checking detects changes at flush. Flush can send SQL before commit. A rollback can still undo that transaction.

> **Hinglish** · Entity change, SQL flush aur commit teen alag stages hain.

### 🎯 Interview round

<details>
<summary>73. How does optimistic locking detect a lost update?</summary>

With a version field, an update checks the previously read version. A stale writer must reload and re-evaluate the business action.

</details>

<details>
<summary>74. What is N+1?</summary>

One query loads parents and subsequent access issues one query per parent. Inspect SQL counts. Fetch the required association with a suitable fetch join, graph or projection.

</details>

<details>
<summary>75. Does readOnly guarantee writes fail?</summary>

Treat it as a transaction hint. Use actual database permissions or enforcement where write prevention is essential.

</details>

### ✍️ Practice

Two buyers read stock 1, version 7. A commits before B. Trace B.

<details>
<summary>Hint</summary>

Inspect the update predicate.

</details>

<details>
<summary>Solution and reasoning</summary>

A advances the version. B matches no row with version 7 and gets a conflict. Reloading shows zero available. Do not retry a debit blindly.

</details>

<a id="ch26"></a>

## 26 · Spring MVC and HTTP responses

[PDF pages 261–273](#src26) · [Study map](#start) · [Separate chapter](chapters/26.md)

DispatcherServlet finds a handler, binds inputs, invokes the controller and delegates response handling. A REST controller typically returns a DTO serialized through a message converter. A view controller can return a logical view name. Keep business rules in the service so another entry point can reuse them.

> **Hinglish** · Controller request samajhta hai, service rule lagati hai, repository data laati hai.

```mermaid
flowchart TD
    A["Request"] --> B["Security filters"]
    B --> C["DispatcherServlet"]
    C --> D["Handler mapping and argument binding"]
    D --> E{"Valid?"}
    E -->|Yes| F["Controller and service"]
    E -->|No| G["Error handling"]
    F --> H["DTO to JSON"]
    G --> I["4xx response"]
```

### 🎯 Interview round

<details>
<summary>76. Path variable or query parameter?</summary>

Use /orders/101 to identify one order and /orders?status=PAID to filter a collection.

</details>

<details>
<summary>77. What does idempotent mean?</summary>

Repeating an identical operation has the same intended effect. A second DELETE can return a different response even if the resource remains absent.

</details>

<details>
<summary>78. Where should domain errors be mapped?</summary>

A shared @RestControllerAdvice can translate domain exceptions into consistent status codes and safe response bodies.

</details>

### ✍️ Practice

Specify create, fetch missing, invalid body and version conflict responses.

<details>
<summary>Hint</summary>

Distinguish validation from current state.

</details>

<details>
<summary>Solution and reasoning</summary>

201 with Location for creation, 404 for missing, 400 for invalid data and 409 for a conflicting update.

</details>

<a id="ch27"></a>

## 27 · Spring Security and access decisions

[PDF pages 274–285](#src27) · [Study map](#start) · [Separate chapter](chapters/27.md)

Authentication establishes identity. Authorization checks whether that identity may perform this operation on this resource. For /orders/101, check ownership or an appropriate staff permission even when the caller has a valid login. Use framework-supported authentication and keep secrets out of logs.

> **Hinglish** · Login hone ka matlab har order dekhne ki permission nahi hai.

### 🎯 Interview round

<details>
<summary>79. What distinguishes 401 and 403?</summary>

401 indicates missing or invalid authentication credentials. 403 indicates refused access, often for a known user lacking permission.

</details>

<details>
<summary>80. How do session and bearer-token approaches differ?</summary>

A session commonly uses a cookie identifying server-side state. A bearer token grants access to whoever presents it. Expiry, revocation and browser behavior guide design.

</details>

<details>
<summary>81. Is OAuth 2.0 a login protocol?</summary>

It provides delegated authorization. OpenID Connect adds an identity layer. A signed JWT is not inherently confidential.

</details>

### ✍️ Practice

Test reading order 101 anonymously, as owner and as another customer.

<details>
<summary>Hint</summary>

Check both identity and object-level permission.

</details>

<details>
<summary>Solution and reasoning</summary>

For a protected API expect 401, 200 and 403 respectively, or a consistent 404 policy to conceal existence.

</details>

<a id="ch28"></a>

## 28 · AOP, validation and caching

[PDF pages 286–294](#src28) · [Study map](#start) · [Separate chapter](chapters/28.md)

An aspect applies shared work such as timing around selected calls. A proxy can intercept a call from another bean. Validation checks incoming constraints. A cache reuses a previous result under a key. These solve separate problems. A cache hit must still respect access rules.

> **Hinglish** · Cache key mein woh sab rakho jisse result badalta hai.

### 🎯 Interview round

<details>
<summary>82. Why may an annotation appear ignored?</summary>

With proxy-based interception, a call through this can bypass advice. Check the call path, bean registration and whether the feature is enabled.

</details>

<details>
<summary>83. What is BindingResult?</summary>

It exposes binding and validation errors for the associated argument when placed immediately after it in a supported MVC method signature.

</details>

<details>
<summary>84. How do Cacheable, CachePut and CacheEvict differ?</summary>

Cacheable can skip work on a hit. CachePut executes and stores the result. CacheEvict removes entries.

</details>

### ✍️ Practice

A price changes but GET still shows the old value. Diagnose.

<details>
<summary>Hint</summary>

Compare lookup and invalidation keys and transaction timing.

</details>

<details>
<summary>Solution and reasoning</summary>

Check tenant, product, currency and cache nodes. Invalidate after successful commit, handle stale concurrent fills and bound staleness with expiry.

</details>

<a id="ch29"></a>

## 29 · Spring Boot configuration and test scope

[PDF pages 295–304](#src29) · [Study map](#start) · [Separate chapter](chapters/29.md)

Boot assembles a Spring application with starters and conditional auto-configuration. @SpringBootApplication combines configuration, component scanning and auto-configuration. A class placed above the feature packages can discover them. Check active profiles and the effective property source when behavior differs across machines.

> **Hinglish** · Starter libraries laata hai. Auto-configuration conditions dekh kar beans banati hai.

### 🎯 Interview round

<details>
<summary>85. Does a starter guarantee a bean?</summary>

No. A condition may depend on other classes, properties or an existing user-defined bean. Inspect the conditions report.

</details>

<details>
<summary>86. Which test for JSON and status codes?</summary>

A WebMvcTest focuses on the web layer. Supply the controller’s collaborators and account for any active security filters.

</details>

<details>
<summary>87. What does SpringBootTest cover?</summary>

It loads an application context. A real listening server requires a suitable web environment such as RANDOM_PORT.

</details>

### ✍️ Practice

A controller test passes but a deployed endpoint is missing. List checks.

<details>
<summary>Hint</summary>

Compare the application entry package and real request path.

</details>

<details>
<summary>Solution and reasoning</summary>

Inspect scanning, active profile, context path, actual HTTP method, mapping and deployed artifact. Confirm with a full-context test.

</details>

<a id="ch30"></a>

## 30 · Service boundaries and migration

[PDF pages 305–314](#src30) · [Study map](#start) · [Separate chapter](chapters/30.md)

A microservice owns a business capability and can be released independently. Extract order tracking only when independent scaling, ownership or release needs justify network and operational costs. A modular monolith can preserve clear boundaries with local transactions.

> **Hinglish** · Har class ko service mat banao. Pehle business boundary samjho.

### 🎯 Interview round

<details>
<summary>88. Can microservices still have a single point of failure?</summary>

Yes. A gateway, shared database or synchronous dependency can fail many flows. Plan redundancy and degraded behavior.

</details>

<details>
<summary>89. What does a gateway do?</summary>

It routes requests and can centralize cross-cutting behavior. Keep business state with the owning service.

</details>

<details>
<summary>90. Why use timeouts and retry limits?</summary>

A caller otherwise ties up resources waiting. Retry only suitable operations with a bounded budget and backoff to limit extra load.

</details>

### ✍️ Practice

Extract order tracking while checkout stays in the old application.

<details>
<summary>Hint</summary>

Start with read-only traffic.

</details>

<details>
<summary>Solution and reasoning</summary>

Build a read model, compare shadow responses, route a small share, monitor correctness and latency, then increase or reverse routing.

</details>

<a id="ch31"></a>

## 31 · Kafka partitions, offsets and delivery

[PDF pages 315–325](#src31) · [Study map](#start) · [Separate chapter](chapters/31.md)

A topic is partitioned into ordered logs. A consumer group shares partition assignments. For an order history, choose a consistent order key and a stable partitioning scheme. The lab models duplicate delivery using event IDs. It has no broker and loses its memory on restart.

> **Hinglish** · Order ID sequence ke liye hai. Event ID duplicate pehchanne ke liye hai.

### 🧪 [OrderEvents.java](labs/OrderEvents.java)

<details>
<summary>Show Java solution</summary>

```java
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.stream.*;

public class OrderEvents {
    record Event(String eventId, int orderId, int units) {}
    public static void main(String[] args) {
        Set<String> processed = new HashSet<>();
        Map<Integer,Integer> totals = new TreeMap<>();
        for (Event e : List.of(new Event("a",101,2), new Event("a",101,2),
                               new Event("b",101,3))) {
            if (!processed.add(e.eventId())) continue;
            totals.merge(e.orderId(), e.units(), Integer::sum);
        }
        System.out.println(totals);
    }
}
```

</details>

<details>
<summary>Check the output</summary>

```text
{101=5}
```

</details>

<details>
<summary>Dry run · follow the state changes</summary>

The first a enters the set and creates total 2. The second a fails the add check and skips mutation. Event b has a new ID for the same order. Its 3 units raise the total to 5.

**Change one thing** — Reuse event a with a different payload. Decide how a production system should record a conflicting duplicate.

</details>

### 🎯 Interview round

<details>
<summary>91. Six consumers and four partitions in one normal group. How many read actively?</summary>

At most four receive partition assignments for that topic at once. Extra members can take over after changes.

</details>

<details>
<summary>92. Why can a record be processed twice?</summary>

A consumer may commit database work then fail before committing its offset. Reprocessing should detect the event ID in durable storage.

</details>

<details>
<summary>93. Does Kafka exactly-once cover an external database automatically?</summary>

No. Kafka transactions can coordinate Kafka writes and consumed offsets. External effects need their own consistency design.

</details>

### ✍️ Practice

Trace events a(+2), a(+2), b(+3) for order 101. What happens after restart?

<details>
<summary>Hint</summary>

Separate the identity of the event from the order.

</details>

<details>
<summary>Solution and reasoning</summary>

The in-memory lab totals 5. Persist the unique processed ID and business update together to avoid replaying committed effects after a restart.

</details>

<a id="ch32"></a>

## 32 · Distributed data, CQRS and sagas

[PDF pages 326–334](#src32) · [Study map](#start) · [Separate chapter](chapters/32.md)

CQRS separates command and query responsibilities. They can share storage. Event sourcing records state changes as events and can build projections. A saga coordinates local transactions with compensating actions. A refund is a new business action with its own failure modes.

> **Hinglish** · Distributed flow mein har step ka failure aur compensation pehle socho.

```mermaid
flowchart TD
    A["Order pending"] --> B["Authorize payment"]
    B --> C{"Stock available?"}
    C -->|Yes| D["Confirm order"]
    C -->|No| E["Release authorization"]
    E --> F{"Confirmed?"}
    F -->|Yes| G["Cancel order"]
    F -->|No| H["Retry or reconcile"]
```

### 🎯 Interview round

<details>
<summary>94. How do choreography and orchestration differ?</summary>

Choreography lets services react to events. Orchestration gives a coordinator explicit responsibility for the next step, deadlines and recovery.

</details>

<details>
<summary>95. Why can a new order disappear from the read screen?</summary>

A projection may lag. Return the created ID and pending state, monitor lag and give the user a way to refresh.

</details>

<details>
<summary>96. What does an outbox solve?</summary>

Store the business update and pending event in one local transaction. A relay publishes later. Delivery can repeat, so consumers still need deduplication.

</details>

### ✍️ Practice

Payment succeeds but stock reservation fails. Design the next states.

<details>
<summary>Hint</summary>

Do not report a refund until it succeeds.

</details>

<details>
<summary>Solution and reasoning</summary>

Enter REFUND_PENDING, request an idempotent refund, then move to REFUNDED. Persist failures for retry and reconciliation.

</details>

<a id="ch33"></a>

## 33 · Gateway, BFF and resilient releases

[PDF pages 335–340](#src33) · [Study map](#start) · [Separate chapter](chapters/33.md)

A backend for frontend shapes data for one client. A gateway can route old and new paths during a strangler migration. A circuit breaker temporarily rejects calls after repeated failures. External configuration separates deployable code from environment choices. A consumer contract captures the response a real client requires.

> **Hinglish** · Release ko chhote steps mein karo. Har step ke baad result aur rollback check karo.

### 🎯 Interview round

<details>
<summary>97. How do circuit breaker states work?</summary>

Closed allows calls and measures failures. Open fails fast. Half-open permits limited probes before recovery or reopening.

</details>

<details>
<summary>98. What does a consumer-driven contract verify?</summary>

Provider tests verify interactions required by consumers. They complement integration tests for real network, data and deployment behavior.

</details>

<details>
<summary>99. What is risky about live configuration changes?</summary>

Invalid or inconsistent values can affect many instances. Validate, version, stage and provide rollback. Refresh behavior depends on the implementation.

</details>

### ✍️ Practice

A mobile client needs status but a provider renames it to state. Plan a compatible release.

<details>
<summary>Hint</summary>

Keep the old consumer running during migration.

</details>

<details>
<summary>Solution and reasoning</summary>

Add state alongside status, verify both contracts, migrate clients, measure old-field use and remove only when supported clients have moved.

</details>

<a id="project"></a>

## 🧩 Capstone · An order desk for a Java backend interview

**Your brief** — Create a ticket order, calculate the page 58–inspired discount from chapter 4, look up the status like page 43 and notify a downstream reader once the order is stored. Start with one application and one relational database. Add a broker only after the local version passes its tests.

```mermaid
flowchart TD
    A["POST /orders"] --> B{"Valid request and caller?"}
    B -->|No| C["Return an appropriate 4xx"]
    B -->|Yes| D["Order service computes discount"]
    D --> E{"Enough stock?"}
    E -->|No| F["409 conflict"]
    E -->|Yes| G["Commit stock, order and outbox together"]
    G --> H["201 with order ID"]
    G --> I["Relay publishes OrderCreated"]
    I --> J["Consumer deduplicates and updates tracking"]
```

### 1 · Make the inputs precise

Use a server-side price of 50,000 paise per ticket. For six tickets the subtotal is 300,000 paise, 15% is 45,000 and the cap reduces the discount to 30,000. The customer owes **270,000 paise**. Reject zero quantities at the API boundary even though the arithmetic helper accepts zero.

| Request | Expected result | Reason |
|---|---|---|
| POST /orders with quantity 3 | 201, payable 135000 | Lower threshold |
| POST /orders with quantity 6 | 201, payable 270000 | Cap |
| POST /orders with quantity 0 | 400 | Invalid quantity |
| Repeat same customer, request ID and payload | Original order ID, no extra debit | Idempotent replay |
| Reuse that key with different quantity | 409 | Conflicting request |
| GET /orders/101 as its owner | 200 with public DTO | Avoid exposing entity internals |

### 2 · Implement one slice at a time

The following fragments are design exercises. They require a Spring Boot project with Spring Web, Validation, Data JPA, a database driver and test dependencies. Add imports, persistence mappings, authentication and error handling in your project.

```java
record CreateOrder(@jakarta.validation.constraints.Min(1)
                   @jakarta.validation.constraints.Max(20) int quantity) {}
record OrderView(long id, long payablePaise, String status) {}

@RestController
@RequestMapping("/orders")
class Orders {
    private final OrderService service;
    Orders(OrderService service) { this.service = service; }

    @PostMapping
    ResponseEntity<OrderView> create(@Valid @RequestBody CreateOrder body,
            @RequestHeader("Idempotency-Key") String key, Principal caller) {
        OrderView view = service.create(caller.getName(), key, body.quantity());
        return ResponseEntity.created(URI.create("/orders/" + view.id())).body(view);
    }
}
```

Require authentication before this method runs. Validate a nonblank, bounded request key. The controller delegates, so a service test can call create directly. In the service, validate again for non-HTTP callers, compute prices from the catalogue and place all database writes in one transaction.

```sql
UPDATE inventory
SET available = available - ?
WHERE product_id = ? AND available >= ?;
```

Bind the requested quantity twice, on either side of the product ID. Require one changed row. If zero rows change, distinguish missing stock from insufficient inventory as required. Give the orders table a unique constraint on (customer_id, request_key). On a concurrent duplicate, roll back the losing transaction and read the existing result in a fresh transaction. Compare the normalized request before returning that result.

### 3 · Prove the boundaries

```java
// JUnit Jupiter fragment in the same package as TicketDiscount
@ParameterizedTest
@CsvSource({"100000,2,0", "100000,3,10000", "100000,5,10000",
            "100000,6,15000", "400000,6,30000"})
void appliesRateAndCap(long subtotal, int count, long expected) {
    assertEquals(expected, TicketDiscount.discount(subtotal, count));
}
```

- [ ] Unit test the pricing rule and negative inputs. Mutate one comparison to confirm that a test fails.
- [ ] Send invalid JSON and quantity zero to a web test. Verify the service receives no call.
- [ ] Run two concurrent requests for the final ticket against a disposable database. Expect one order, one outbox entry and zero remaining.
- [ ] Force the outbox insert to fail. Verify inventory and order changes roll back too.
- [ ] Simulate a relay crash after publishing but before marking a row sent. Deliver the event twice. Use a unique event ID in the same transaction as the consumer update.
- [ ] Measure request latency, conflicting orders, oldest unsent outbox entry and consumer lag. Explain which signal reveals a stalled relay.

**Interview follow-up** — Why not put a Java synchronized block around checkout? It protects callers sharing that monitor in one JVM. A second application instance has its own monitor. A conditional database update and unique constraint coordinate writers at the shared persistence boundary.

<a id="mock"></a>

## 🎤 Mock interview and revision plan

| Week | Chapters | Deliverable |
|---|---|---|
| 1 | 1–7 | Rebuild the input, discount and search programs without copying |
| 2 | 8–14 | Draw String references and explain the payment dispatch trace aloud |
| 3 | 15–19 | Explain the insert lifecycle and solve all ten stream tasks |
| 4 | 20–23 | Write boundary tests, then reproduce and fix a race |
| 5 | 24–29 | Implement and test one protected order endpoint |
| 6 | 30–33 | Trace a duplicate event and defend a recovery design |

**45-minute mock** — Spend 5 minutes explaining the project, 10 tracing overload resolution and map equality, 15 coding the second distinct maximum without sorting, 10 explaining a duplicate order after a timeout and 5 reviewing mistakes.

<details>
<summary>Reference solution for the coding round</summary>

```java
static OptionalInt secondDistinct(int[] a) {
    Integer best = null, next = null;
    for (int x : a) {
        if (best == null || x > best) {
            next = best;
            best = x;
        } else if (x < best && (next == null || x > next)) {
            next = x;
        }
    }
    return next == null ? OptionalInt.empty() : OptionalInt.of(next);
}
```

After each item, best is the largest observed number and next is the largest strictly smaller one if it exists. A new maximum pushes the old maximum into second place. An equal maximum changes nothing. For [4, 9, 9, 6] the pairs are (4, absent), (9, 4), (9, 4), (9, 6). Time O(n), auxiliary space O(1). Test an empty input, [5,5] and [0,Integer.MIN_VALUE]. The last test catches invalid sentinel choices.

</details>

**Score yourself** — Award 0 for missing, 1 for partial and 2 for clear evidence in each category. Check definition, execution trace, edge cases, complexity or operational cost, and failure recovery. Redo anything below 8/10 tomorrow. Record the input that exposed the mistake and the rule that fixed it.


<a id="archive"></a>

## 📚 Page-by-page class notes

Expand a page to read the converted text. For full-text search use the Markdown source in an editor.

<a id="src1"></a>

### PDF 1–10 · From source to a running JVM

[Study chapter](#ch1) · [Study map](#start)

<details>
<summary>Page 1 · includes visual material</summary>

**Core Java &amp; Advance Java**

[View page 1 in its original layout](pages/001.jpg) · [Image 1](images/p001-0.png)

![Page 1 with original visuals](pages/001.jpg)

</details>

<details>
<summary>Page 2</summary>

**Overview of Java**

**What is Java?**

A high-level, platform-independent, object-oriented programming language developed by Sun Microsystems (now owned by Oracle).

**History and Evolution of Java:**

Java was developed in 1991 and released in 1995

Versions from Java 1.0 to the latest LTS (e.g., Java 21).

LTS (Long Term Support) releases, meaning they receive extended support from Oracle and other vendors.

**Why Do we use Java?**

Use cases: Web development, mobile apps (Android), enterprise applications (large-scale software), game development, etc.

Note: Oracle Corporation acquired Sun Microsystems in 2010. Since then, Java has been licensed and maintained by Oracle Corporation.

**Features of Java:**

**1.**

Platform Independent: Run code anywhere with JVM on any operating system (Window, Linux, Mac etc.).

When we write and compile a Java program, the result is a .class file, which contains the bytecode. This bytecode is platform-independent, meaning it can be compiled on one operating system and executed on any other operating system. This concept is known as WORA (Write Once, Run Anywhere)

[View page 2 in its original layout](pages/002.jpg)

</details>

<details>
<summary>Page 3 · includes visual material</summary>

2. Object-Oriented: Java is an object-oriented programming (OOP) language, where everything is treated as an object. OOP means organizing software into different objects that combine both data and behaviour.

OOP simplifies software development and maintenance by following a set of principles, which are:

Object: An instance of a class, containing both data and methods.

Class: A blueprint for creating objects, defining their properties and behaviours.

Inheritance: A way for one class to inherit properties and behaviours from another.

Polymorphism: The ability for different objects to respond to the same method in their own way.

Abstraction: Hiding complex implementation details, showing only essential features.

Encapsulation: Bundling data and methods together, restricting access to the internal state of objects.

**3. Robust and Secure: Java offers built-in garbage collection, strong memory management,**

and runtime error checking to enhance program efficiency and reliability.

4. High Performance: With Just-In-Time (JIT) compilation.

[View page 3 in its original layout](pages/003.jpg) · [Image 1](images/p003-0.png)

![Page 3 with original visuals](pages/003.jpg)

</details>

<details>
<summary>Page 4</summary>

**Industry Experience (Real-World Example)**

- "Write Once, Run Anywhere" (WORA) principle has been a game-changer. Applications built on Windows servers can seamlessly run on Linux-based servers without modification.

- Java's built-in garbage collection and runtime error checks helped ensure smooth operation in applications that handle millions of transactions daily (e.g., payment gateways or banking systems).

**Interview Experience**

- If you have compiled the java code in window machine, would you be able to run on Linux?

- What is WORA, and how does Java achieve it?

- Explain the significance of Java being platform-independent.

[View page 4 in its original layout](pages/004.jpg)

</details>

<details>
<summary>Page 5 · includes visual material</summary>

**Your First Java Code: Hello World**

Prerequisite: Installation of Java, Notepad++

**Steps to Implement Java Program**

- Write the java program (Creating the java class)

- Compile the program (Using javac command)

- Run / Execute the program (using java command)

**Write the java program (Creating the java class)**

Note: We will be creating the java program using Notepad++.

**1. Class Definition**

This line uses the keyword class to declare that a new class is being defined.

public class HelloWorld

{ // Statements, Methods, Logics etc. }

[View page 5 in its original layout](pages/005.jpg) · [Image 1](images/p005-0.png)

![Page 5 with original visuals](pages/005.jpg)

</details>

<details>
<summary>Page 6</summary>

**2. HelloWorld**

“HelloWorld” is the name of the class and in java everything will be between the opening curly brace ”{” and the closing curly brace “}“.

**3. main() Method**

In the Java, every application must have a main method. The main method is the entry point of your Java application, and it is mandatory in a Java program.

**4. Explanation of the main method Syntax**

- public: JVM can call the method from anywhere with in Java universe.

- static: The main method is to be called without an object creation. The modifiers are public and static can be written in either order.

- void: The main method does not return anything.

- main(): Name configured in the JVM. The main method must be inside the class definition. The JVM executes the codes starting always from the main function.

1. String[] : The main method accepts a single argument, an array of elements of type String. This would be used to receive a command line argument for the application.

**5. Code inside the main() method**

The statement can be broken into 3 parts which can be understood separately:

1. System: It is a predefined java class.

2. out: This is an instance of PrintStream type, which is a public and static member field of the System class.

3. println(): This is a method in PrintStream. It prints any argument passed to it and adds a new line to the output. public static void main(String[] args)

System.out.println("Welcome to the Kodewala!");

[View page 6 in its original layout](pages/006.jpg)

</details>

<details>
<summary>Page 7 · includes visual material</summary>

**Now Let’s compile and run the program.**

**1.**

**Compiling the Program**

- After successfully setting up the environment, we can open a terminal in Mac/Windows/Unix and go to the directory where the file, “HelloWorld.java” is present.

- Now, to compile the “HelloWorld” program, execute the compiler – javac, to specify the name of the source file on the command line, as shown below.

- Once you run the above command, the compiler compile the code and create “HelloWorld.class” in the same directory. The .class contains the bytecode version of the program.

2.

**Running / Executing the Program**

- Now, to execute our program, JVM (Java Virtual Machine) needs to be called using Java, specifying the name of the class file on the command line, as shown below.

- This will print “Welcome to the Kodewala!” to the command screen.

- Compile and run in window

- With this you are able to code and run the Java HelloWorld program. Fantastic New!

Point To Note: “In java file name and class name should be the same”. When the above law is violated a compiler error message will appear as below. We will discuss about the file name rules in next sessions. As of now just remember the rule: “Class Name should be same as file Name” &lt;You program directory&gt; javac HelloWorld.java

&lt;You program directory&gt; java HelloWorld

[View page 7 in its original layout](pages/007.jpg) · [Image 1](images/p007-0.png)

![Page 7 with original visuals](pages/007.jpg)

</details>

<details>
<summary>Page 8</summary>

**Industry Experience**

- Debugging the code and understanding the error and exception.

- Improve debugging skills.

- Run without main method.

- Verify the generate bytecode / class files.

**Interview Experience**

- Why main method is static?

- Can we run the program without main method?

- What is the command used to compile and run the java program?

- What is the purpose the String args[] ?

- Explain the System.out.println()

- File Name vs Class name

- How many class files will be created for each java file?

[View page 8 in its original layout](pages/008.jpg)

</details>

<details>
<summary>Page 9</summary>

**JDK, JRE, and JVM**

**JDK**

Definition: JDK stands for Java Development Kit, which is a complete toolkit for Java development. It includes everything needed to develop Java applications.

**The main components of the JDK (Java Development Kit) are:**

- JRE: JDK includes the Java Runtime Environment, which provides the runtime libraries and JVM required to run Java programs.

- Compilers: JDK contains a compiler (javac) that translates Java source code into bytecode.

- Development Tools: JDK provides additional tools such as javap (disassembler), javadoc (document generator), and jdb (debugger), which are essential for building, debugging, and documenting Java programs.

- Libraries: JDK comes with a set of standard libraries (Java API) that provide functionality like I/O operations, networking, database connections, etc.

- JVM: JDK includes the Java Virtual Machine, which is responsible for running the bytecode.

Purpose: JDK is primarily used by developers to write, compile, and debug Java applications. It is required for anyone developing Java programs from scratch.

**JRE (Java Runtime Environment):**

Definition: JRE stands for Java Runtime Environment. It provides the necessary environment for running Java applications but does not include development tools.

**The main components of the JRE (Java Runtime Environment) are:**

- JVM: JRE includes the Java Virtual Machine, which interprets and runs the compiled Java bytecode.

- Libraries: JRE provides the core set of libraries required to run Java programs, such as the Java standard library (java.lang, java.util, etc.).

- Native Libraries: JRE also includes platform-specific native libraries needed for running Java applications.

Purpose: JRE is used by users or systems that only need to run Java applications, not develop them. It does not include compilers, debuggers, or other development tools that are part of the JDK.

[View page 9 in its original layout](pages/009.jpg)

</details>

<details>
<summary>Page 10</summary>

**JVM**

- JVM stands for Java Virtual Machine, which is not visible to the user.

- It is a part of the JRE (Java Runtime Environment).

- JVM is responsible for executing Java programs.

- It allocates memory required for program execution.

- JVM de-allocates memory when it's no longer needed.

- It converts bytecode into a machine-understandable format.

- JVM will be created when user execute the “java” command and it will be destroyed once program is executed.

**Summary of Differences:**

- JDK is a development toolkit that includes tools for compiling and debugging Java applications, and it contains JRE.

- JRE is the runtime environment for running Java applications; it includes the JVM but does not have development tools like compilers.

- JVM is the virtual machine that executes Java bytecode and manages memory during execution, and it is a key component of JRE.

**Industry Experience**

- The JRE is sufficient whenever the need is limited to running Java applications without development or debugging requirements.

- JDK is required for development

**Interview Experience**

- Can we install JRE without JDK?

- An application runs fine on one system but fails on another. Both have the JRE installed. What could be the problem?

[View page 10 in its original layout](pages/010.jpg)

</details>

<a id="src2"></a>

### PDF 11–17 · Arguments, identifiers and parsing

[Study chapter](#ch2) · [Study map](#start)

<details>
<summary>Page 11 · includes visual material</summary>

**Command Line Arguments in Java**

**About it**

Java command-line argument is an argument, passed at the time of running the Java program (java HelloWorld “arg1” “arg2”).

In Java, the command line arguments passed from the console can be received in the Java program and they can be used as input to perform various activities. The users can pass the arguments during the execution bypassing the command-line arguments inside the main() method. This is used to make the program flexible and dynamic.

**How to pass command line Args?**

We need to pass the arguments as space-separated values. We can pass both strings and primitive data types (int, double, float, char, etc) as command-line arguments. These arguments convert into a string array and are provided to the main (String args[]) function as a string array argument. User need to convert back to desired format as per need.

When user supply the command line args, JVM will wraps up these command-line arguments into the args[ ] array that we pass into the main() method.

**Write a program to read the command line arguments**

[View page 11 in its original layout](pages/011.jpg) · [Image 1](images/p011-0.png)

![Page 11 with original visuals](pages/011.jpg)

</details>

<details>
<summary>Page 12 · includes visual material</summary>

**How to pass command line arguments?**

While running the java program, user need to pass the arguments as below.

**Important Points to Remember:**

- String Input: It takes input in the space separated format.

- Dynamic-input: Allows user to pass dynamic inputs.

- Length: We can check the length using .length property of the array.

- Indexes: We can take the values just using the indexes args[0] args[1] args[2] args[n]

**Industry Experience**

- If you are developing any application like reading file, user can pass file name as a command line argument.

- If you are developing the simple application like calculator, user can pass input using command line arguments.

- If you feel that any input may change in future, like data, filename etc. Use the command line arguments.

**Interview Experience**

- If you are developing the utility to read the file. What would be your approach to read the path, considering the path may change in future

- What will happed if you are readding the command line arguments but not passing them?

- How will you make sure that command line arguments are passed and in case user missed to pass the args, throw the warning. i.e “Please enter the input” &lt;location&gt;java &lt;class name&gt; &lt;arg0&gt; &lt;arg1&gt; &lt;arg2&gt; &lt;arg...n&gt;

Arg0 Arg1

Arg0 Arg1

[View page 12 in its original layout](pages/012.jpg) · [Image 1](images/p012-0.png) · [Image 2](images/p012-1.png) · [Image 3](images/p012-2.png) · [Image 4](images/p012-5.png) · [Image 5](images/p012-6.png)

![Page 12 with original visuals](pages/012.jpg)

</details>

<details>
<summary>Page 13</summary>

**Java Identifiers**

**About it**

**An identifier in Java is the name given to Variables, Classes, Methods, Packages, Interfaces,**

etc. These are the unique names and every Java Variables must be identified with unique names.

**Let’s understand with simple example**

In the above program, we have total 6 identifiers as below.

- Kodewala: Class name

- main: Method name

- String: Predefined Class name

- args: Variable name

- balance: Variable name

- location: Variable name

In Java, there are rules for the identifiers

Java identifiers must adhere to the following rules, otherwise you will get compile time error/failure.

1. Allowed Characters: Identifiers can only include alphanumeric characters ([A-Z], [a-z], [0-9]), the dollar sign ($), and the underscore (\_). For example, “Kodewala#” is not valid because it contains the special character #.

2. Starting Character: Identifiers cannot begin with a digit ([0-9]). For instance, “12Kodewala” is invalid because it starts with a number.

3. Case Sensitivity: Java identifiers are case-sensitive, meaning Example and example would be considered different. public class Kodewala { public static void main(String[] args) { int balance = 1200;

String location =”Bangalore”; } }

[View page 13 in its original layout](pages/013.jpg)

</details>

<details>
<summary>Page 14</summary>

4. Length: There is no restriction on the maximum length of an identifier. However, it is recommended to keep the length between 4 and 15 characters for better readability and maintainability.

5. Reserved Words: Reserved words in Java cannot be used as identifiers. For example, the statement int for = 1230; is invalid because while is a reserved word. Java has 50+ reserved words that cannot be used as identifiers.

**Here are some examples of identifiers in Java.**

**Valid                                                                            Invalid**

FirstName

FIRSTNAME

firstname

y

j

y1

firstname

$firstname

total\_sum

code123 Test Name             // contains a space

34kodewala          // Begins with a digit

ca+t                        // plus sign is not an alphanumeric character

variable-5              // hyphen is not an alphanumeric character

last\_&amp;\_first          // ampersand is not an alphanumeric character

[View page 14 in its original layout](pages/014.jpg)

</details>

<details>
<summary>Page 15 · includes visual material</summary>

**Reserved Words in Java**

In programming languages, certain words are reserved to represent specific functionalities defined by the language. These are known as reserved words.

[View page 15 in its original layout](pages/015.jpg) · [Image 1](images/p015-0.png)

![Page 15 with original visuals](pages/015.jpg)

</details>

<details>
<summary>Page 16 · includes visual material</summary>

**Important Points to Remember:**

Always write code that is easy to read and self-explanatory. Let’s understand with below example.

Class Name: FundTransfer

- The class name is concise and descriptive. It clearly indicates that the class is designed to handle the process of transferring funds between accounts.

- Why it matters: The name provides clarity and helps other developers understand the class's purpose immediately, improving the readability of the code.

**Method Name: transfer**

- The method name transfer directly describes the action performed by the method - transferring money from one account to another.

- Why it matters: The method name is intuitive and easy to understand, making the code more readable and maintainable. It follows the principle of "self-describing" method names, where the method name communicates what it does.

Parameters: fromAccount, toAccount, amount

- fromAccount and toAccount: These parameters represent the account numbers involved in the transfer. Their names are straightforward and clearly indicate their purpose.

- amount: This parameter represents the amount to be transferred. It is also named clearly to avoid ambiguity.

- Why it matters: Descriptive parameter names enhance the readability of the code and help other developers understand what values are expected by the method.

[View page 16 in its original layout](pages/016.jpg) · [Image 1](images/p016-0.jpeg)

![Page 16 with original visuals](pages/016.jpg)

</details>

<details>
<summary>Page 17</summary>

**Industry Experience**

- Always give meaningful name for variable and classes, methods.

- If you are providing the meaningful name, it will be more readable and easier to debug the issues.

**Interview Experience**

- There would be question about writing the clean code and maintainability.

**Class work**

- Write a program to display employee details provided through command-line arguments, ensuring adherence to Java naming conventions.

**Assignment**

- Write a program demonstrating the use of various conventions and rules for naming identifiers.

[View page 17 in its original layout](pages/017.jpg)

</details>

<a id="src3"></a>

### PDF 18–30 · Data types, state and scope

[Study chapter](#ch3) · [Study map](#start)

<details>
<summary>Page 18 · includes visual material</summary>

**Java Data Types**

**About it**

Java is strongly typed language. In java each type of the data is predefined and it should be defined with one of the java data types.

**Java has two categories in which data types are segregated.**

1. Primitive Data Type: Including data types such as boolean, char, int, short, byte, long, float, and double.

2. Non-Primitive or Object Data type: such as String, Array, Person, Account etc.

A table displaying the primitive data types along with their size, range, and default value.

Note: Boolean size is specific to JVM. Many JVM store Boolean using 8 bits.

Let’s write a program and explore the data types.

**boolean:**

[View page 18 in its original layout](pages/018.jpg) · [Image 1](images/p018-0.png) · [Image 2](images/p018-1.jpeg)

![Page 18 with original visuals](pages/018.jpg)

</details>

<details>
<summary>Page 19 · includes visual material</summary>

**byte**

**short**

**Int:**

[View page 19 in its original layout](pages/019.jpg) · [Image 1](images/p019-0.png) · [Image 2](images/p019-1.png) · [Image 3](images/p019-2.jpeg)

![Page 19 with original visuals](pages/019.jpg)

</details>

<details>
<summary>Page 20 · includes visual material</summary>

**long**

**Explore the “byte” data type.**

**Industry Experience**

- Always choose the data type based on memory requirements and avoid using it without consideration.

**Interview Experience**

- In a large-scale application where memory usage is a concern, how would you decide between using int and long for storing numerical values?

- Suppose you are developing a system that tracks millions of user data, including large numerical identifiers. Which data type would you choose for user IDs, and why?

**Class work**

- Write a program to explore the primitive data types and print the employee’s salary details if permitted (use boolean).

**Assignment**

- Write a program to explores all the primitive data types and prints their default values, sizes, and ranges.

[View page 20 in its original layout](pages/020.jpg) · [Image 1](images/p020-0.jpeg) · [Image 2](images/p020-1.png)

![Page 20 with original visuals](pages/020.jpg)

</details>

<details>
<summary>Page 21 · includes visual material</summary>

**Java Data Types (Non-Primitive)**

**About it**

Known as reference types, are data types that store references (memory addresses) to the actual data, rather than the data itself. These types are either built-in (e.g - String, Array) or all user-defined classes.

**Key Features**

- Reference-Based: Store memory addresses pointing to the data.

- Defined by Java or the User: Includes classes, arrays, interfaces, and enums.

- Default Value: Can be null if not initialized.

- Dynamic in Nature: Unlike primitive types, non-primitive types have no fixed size and can grow dynamically.

Creating the data type of String and Account

[View page 21 in its original layout](pages/021.jpg) · [Image 1](images/p021-0.jpeg)

![Page 21 with original visuals](pages/021.jpg)

</details>

<details>
<summary>Page 22 · includes visual material</summary>

**Difference Between Primitive and Non-Primitive Data Types**

**Industry Experience**

- Handle non-primitive types carefully to avoid “NullPointerException”. Always validate before accessing reference variables.

**Interview Experience**

- What is the default value of a non-primitive variable?

**Class work**

- Write a program to explore the non-primitive data types default value.

**Assignment**

- Write a program to check if the non-primitive data type has null value or not.

[View page 22 in its original layout](pages/022.jpg) · [Image 1](images/p022-0.png)

![Page 22 with original visuals](pages/022.jpg)

</details>

<details>
<summary>Page 23 · includes visual material</summary>

**Java Variables**

**About it**

Variables are like containers used to store data values. You can also think of them as names for specific memory locations where data is kept. Every variable has:

- Data Type – The type of data that it can hold. e.g - int, Boolean, string, float, char, etc.

- Variable Name – To identify the variable uniquely. (within the scope)

- Value – The data assigned to the variable

**How to Declare Variables?**

Another way, Declare the variable and assign the value later. Data Type Name Value

[View page 23 in its original layout](pages/023.jpg) · [Image 1](images/p023-0.jpeg) · [Image 2](images/p023-1.jpeg)

![Page 23 with original visuals](pages/023.jpg)

</details>

<details>
<summary>Page 24 · includes visual material</summary>

**Types of Java Variables**

- Local Variables

- Instance Variables

- Static Variables

**Local Variables:**

- Local variables are defined with in methods or blocks (if, else etc) or constructors.

- The scope of local variables is with-in methods, blocks or constructors.

- Initialization of local variable is must. If you do not initialize it, you will get compile error.

**Instance Variables:**

- Instance variables are declared in a class but outside of method, block, constructor.

- Instance var are created when obj of class is created &amp; destroyed when obj is destroyed.

- Initialization of an instance variable is not mandatory. Default value will be assigned as per data type. If it is type of int then default value would be 0.

- Instance variables should be accessed only by creating objects.

- We initialize instance variables using constructors while creating an object.

- We can initialize the instance variable inside initialization block as well.

Declaring and assigning the instance variable

Creating Object Using the instance variable

[View page 24 in its original layout](pages/024.jpg) · [Image 1](images/p024-0.jpeg) · [Image 2](images/p024-1.png)

![Page 24 with original visuals](pages/024.jpg)

</details>

<details>
<summary>Page 25 · includes visual material</summary>

**Static Variables:**

Static variables are also called class variables.

- Static variables are declared like instance variables but use the static keyword. These variables are written inside a class but outside any method, constructor.

- There is only one copy of a static variable for the whole class, no matter how many objects of the class you create.

- Static variables are created when the program starts and are destroyed when the program ends.

- You cannot declare static variables inside instance methods.

- You can use static blocks to initialize static variables Static keyword used

[View page 25 in its original layout](pages/025.jpg) · [Image 1](images/p025-0.png) · [Image 2](images/p025-1.jpeg)

![Page 25 with original visuals](pages/025.jpg)

</details>

<details>
<summary>Page 26 · includes visual material</summary>

- If you don’t mention the class name when accessing a static variable, the compiler will add it for you. However, to access a static variable from another class, you must use the class name because different classes may have static variables with the same name.

**Instance Variables vs Static Variables**

**Industry Experience**

- Instance variables are used in scenarios where each object of a class needs its own unique set of values. For example, in an e-commerce(amazon) app, each user's shopping cart might use instance variables to store item details. (quantify and total prices etc.)

- Static variables are commonly used for shared resources or constants, like maintaining a global counter for the number of active users in an application.

- Using instance variables where static variables are needed can lead to higher memory consumption.

[View page 26 in its original layout](pages/026.jpg) · [Image 1](images/p026-0.png) · [Image 2](images/p026-1.png)

![Page 26 with original visuals](pages/026.jpg)

</details>

<details>
<summary>Page 27</summary>

**Interview Experience**

- What is the difference between instance variables and static variables?

- How does the JVM manage memory for instance and static variables?

- Can a static method access instance variable directly? Why or why not?

- Design a class to represent a bank account where each account has a balance (instance variable), and all accounts share a single interest rate (static variable).

- How would you use static variables to count the total number of objects created for a class?

- What happens if an instance variable and static variable have the same name in a class?

**Class work**

- Write a program to use the instance and static variable and display the details. Instance variable can be employee detail like name, age, and department. Use company code as a static variable. Display the details in the console.

**Assignment**

- Write a program to count the total number of objects created for a class using a static variable.

- Create a class Student with the following details:

Instance variables: name, rollNumber, marks.

**Static variable: schoolName.**

Write a method to display student details and assign a common school name for all students.

[View page 27 in its original layout](pages/027.jpg)

</details>

<details>
<summary>Page 28 · includes visual material</summary>

**Scope of Variables**

**About it**

In java there are mainly two category of variables, Member Variable (Instance and Static) and Local Variables.

**Member Variable (Class Variable):**

- These variables should be declared within the class but outside of any method. They can be accessed directly from anywhere within the class. Let’s explore this with an example.

- We can declare member/class variables anywhere in class, but outside methods.

- Access specified of member variables doesn’t affect scope of them within a class.

- Member variables can be accessed outside a class with following rules.

[View page 28 in its original layout](pages/028.jpg) · [Image 1](images/p028-0.png) · [Image 2](images/p028-1.jpeg)

![Page 28 with original visuals](pages/028.jpg)

</details>

<details>
<summary>Page 29 · includes visual material</summary>

**Local Variables (Method Level Scope)**

- Variables declared inside a method have method level scope and can’t be accessed outside the method.

**Key Points Regarding Variable Scope:**

- Local variables don’t exist after method’s execution is over.

- In general, a set of curly brackets { } defines a scope.

- Any variable defined in a class outside of any method can be used by all member methods.

**Industry Experience**

**Member Variables:**

- Frequently used in real-world projects to define state or properties of objects, such as configuration settings, user details, or application state.

- Example: In a banking application, a BankAccount class may have member variables like accountNumber and balance that are accessed across multiple methods for transactions.

**Local Variables:**

- Commonly used in industry to perform temporary calculations, store method- specific data, or process intermediate results.

- Example: In a payment gateway, local variables are used within methods to hold temporary values like the transaction ID during a specific operation.

**Interview Experience**

- What are member variables, and how do they differ from local variables?

- Explain the scope and lifecycle of local variables.

- Why can’t local variables have access modifiers in Java?

[View page 29 in its original layout](pages/029.jpg) · [Image 1](images/p029-0.png)

![Page 29 with original visuals](pages/029.jpg)

</details>

<details>
<summary>Page 30</summary>

**Class work**

- Create a class Employee with member variables like name, id, and salary. Write methods to update and display the values of these variables.

- Practice writing methods that calculate and return values using only local variables, such as a method to compute the sum of two numbers.

**Assignment**

- Create a Car class, write a method that calculates the final price after applying a discount. Use local variables to:

➢ Store the discount rate (e.g., 10%).

➢ Calculate the discounted price and return it.

[View page 30 in its original layout](pages/030.jpg)

</details>

<a id="src4"></a>

### PDF 31–36 · Operators and interactive input

[Study chapter](#ch4) · [Study map](#start)

<details>
<summary>Page 31 · includes visual material</summary>

**Java Operators (Commonly Used in Industry)**

**About**

Operators are special symbols that perform operations on variables or values.

**Assignment Operator:**

Assignment (=) operator is used to assign a value to any variable. Value given on the right- hand side of the operator is assigned to the variable on the left.

The format of the assignment operator is:

**Relational Operators**

Relational operators are used to compare values, such as checking if they are equal, greater than, or less than. They return a true or false result after the comparison and are commonly used in loops and if-else conditions.

The format of the relational operator is:

Relational operators compare values and return “boolean” results. variable = value;

**variable relation\_operator value**

[View page 31 in its original layout](pages/031.jpg) · [Image 1](images/p031-0.png) · [Image 2](images/p031-1.png) · [Image 3](images/p031-2.png)

![Page 31 with original visuals](pages/031.jpg)

</details>

<details>
<summary>Page 32 · includes visual material</summary>

There are 6 type of the relational operators which we use generally in the industry.

- == , Equal to.

- != , Not equal to.

- &lt; , Less than.

- &lt;= , Less than or equal to.

- &gt; , Greater than.

- &gt;= , Greater than or equal to.

Let’s understand these with the below example.

**Logical Operators**

Logical operators are used to perform "AND" and "OR" operations, similar to how they work in digital circuits. They also have a shortcut feature where the second condition is skipped if the result can already be determined from the first.

Logical operators are:

- &amp;&amp;, Logical AND: returns true when both conditions are true.

- ||, Logical OR: returns true if at least one condition is true.

- !, Logical NOT: returns true when a condition is false and vice-versa

[View page 32 in its original layout](pages/032.jpg) · [Image 1](images/p032-0.png)

![Page 32 with original visuals](pages/032.jpg)

</details>

<details>
<summary>Page 33 · includes visual material</summary>

Let’s understand the logical operators with an example:

**Industry Experience**

- Logical and relational operators are extensively used to validate user input or process data. For example, ensuring a user's age is within a certain range: if (age &gt; 18 &amp;&amp; age &lt; 60).

- Access Control: Checking multiple conditions for user authentication, such as username and password validation or role-based access (if (isUserAdmin || isUserManager)).

**Interview Experience**

- What happens if the first condition in a logical AND (&amp;&amp;) operation is false?

- Write a program to determine if a number is divisible by both 3 and 5 using logical and relational operators.

- Given a range of temperatures (pass from command line), identify days where the temperature was both above 30°C and humidity below 50%.

**Class work**

- Basic Example: Write a program to check if a number is positive and even.

**Assignment**

- Write a program to check if a number is within a specific range (e.g., 10 to 50).

- Write a program to validate a user's age for driving eligibility (e.g., age &gt; 18 &amp;&amp; age &lt; 70).

[View page 33 in its original layout](pages/033.jpg) · [Image 1](images/p033-0.png)

![Page 33 with original visuals](pages/033.jpg)

</details>

<details>
<summary>Page 34 · includes visual material</summary>

**User Input – Interactive way**

**About**

In our previous session, we captured user input using command-line arguments with String[] args. While this method works, it isn't interactive because all inputs need to be provided upfront when the program is executed.

To make the program more interactive, we can use the Scanner class. The Scanner class allows us to read input dynamically during program execution, making it more engaging for users.

**Advantages of Using the Scanner Class**

The Scanner class can:

- Read input from various sources like the console, files etc.

- Support different data types such as int, float, String, etc.

- Provide methods for handling multiple types of input effectively (e.g., nextInt(), nextLine()).

**Follow below steps to take user input using Scanner class:**

- Import the Scanner class using import java.util.Scanner;

- Create the “Scanner” object and connect Scanner with “System.in” by passing it as an

**argument i.e. Scanner scanner = new Scanner(System.in);**

- Display a message prompting the user for input, and use appropriate methods from the Scanner class, such as nextInt(), nextLine(), next(), or nextDouble(), depending on the type of input required.

**Let’s understand with an example:**

[View page 34 in its original layout](pages/034.jpg) · [Image 1](images/p034-0.jpeg)

![Page 34 with original visuals](pages/034.jpg)

</details>

<details>
<summary>Page 35 · includes visual material</summary>

How can I validate user input? For example, what if the user enters a junk string instead of a valid integer (like for age)?

To handle cases where a user enters invalid input, such as a junk string instead of a valid integer (like for age), you can use the hasNextInt() method of the Scanner class. This method checks whether the next input token is a valid integer. If it's not, you can prompt the user to enter the input again.

**Industry Experience**

- In a real-world application, validating user input is crucial to ensure data integrity and prevent errors. For example, in an e-commerce platform, when users enter their age or date of birth during registration, the system must validate that the input is a valid number and not some random text. Incorrect or invalid data can lead to issues like incorrect user records or system crashes.

**Interview Experience**

- During an interview, you may be asked to demonstrate how you handle user input validation. For example, if the interviewer asks you to write a program that reads the user’s age and ensures it is an integer, they will assess how you handle input errors.

**Class work**

- Write a program that reads multiple types of inputs, such as age (integer), name (string), and salary (double) and display it on console.

**Assignment**

- Write a program that reads multiple types of inputs, such as age (integer), name (string), and salary (double), and then validates them.

[View page 35 in its original layout](pages/035.jpg) · [Image 1](images/p035-0.png)

![Page 35 with original visuals](pages/035.jpg)

</details>

<details>
<summary>Page 36 · includes visual material</summary>

**Core Java - Week 2 &amp; 3**

[View page 36 in its original layout](pages/036.jpg) · [Image 1](images/p036-0.png)

![Page 36 with original visuals](pages/036.jpg)

</details>

<a id="src5"></a>

### PDF 37–54 · Methods and access control

[Study chapter](#ch5) · [Study map](#start)

<details>
<summary>Page 37 · includes visual material</summary>

**Java Methods**

**About**

Java Methods are blocks of code that perform a specific task. A method allows user to reuse the code. All methods in Java must belong to a class. Methods expose the behavior of objects.

**Let’s understand the method created in above code.**

sayHello() is a simple method that prints a message “Hello, Kodewala!!”. The method “sayHello()” has no parameters and does not return anything.

**Syntax of a Java Method**

&lt;access\_modifier&gt; &lt;return\_type&gt; &lt;method\_name&gt;( list\_of\_parameters) { //   Method body: This is where your code or logic resides. In the industry, this is often referred to as business logic. }

[View page 37 in its original layout](pages/037.jpg) · [Image 1](images/p037-0.png)

![Page 37 with original visuals](pages/037.jpg)

</details>

<details>
<summary>Page 38 · includes visual material</summary>

**Elements of a Method Declaration:**

1. Access Modifier: Defines the visibility of the method (e.g., public, private, protected, or default). This means who can call the method.

2. Return Type: Specifies the type of value the method will return (e.g., int, void, String). Use void if the method does not return anything.

3. Method Name: A unique identifier for the method, following Java naming conventions (e.g., camelCase).  e.g – sayHello()

4. Parameter List(Optional): Enclosed in parentheses, it specifies the input parameters the method accepts, including their data types. If no parameters are needed, the parentheses remain empty.

5. Exception List (Optional): Declares exceptions the method might throw, using the throws keyword.

6. Method Body: The block of code enclosed within curly braces {} that contains the logic or operations to be performed.

**Parameter List**

**Method Name**

**Return Type**

**Access Modifier**

**Method Body. Your code / Logic goes here.**

**Return Value**

[View page 38 in its original layout](pages/038.jpg) · [Image 1](images/p038-0.png)

![Page 38 with original visuals](pages/038.jpg)

</details>

<details>
<summary>Page 39 · includes visual material</summary>

**Types of Methods in Java**

**1. Built-In Methods**

- Built-In methods are the method that is already defined in the Java class libraries. It is also known as the standard library method or predefined method.

Example: random() and parseInt() are the built in methods.

**2. User Defined Methods**

- The method written by java developer is known as “user defined method”. Developer can modify these methods as per the requirement.

Example: sayHello() and addTwoNumbers() are the built in methods which we written / developed in our previous example.

**Various Ways to Define Java Methods**

In Java, methods can be created in two ways:

1. Instance Method: Defined within a class, these methods access instance data through an object reference.

**Example:**

// Instance Method

void methodName() {

// Instance method body

}

[View page 39 in its original layout](pages/039.jpg) · [Image 1](images/p039-0.jpeg) · [Image 2](images/p039-1.jpeg)

![Page 39 with original visuals](pages/039.jpg)

</details>

<details>
<summary>Page 40</summary>

2. Static Method: Defined within a class using the “static” keyword, these methods access static data through the class name.

**Example:**

**Method Signature**

The method signature includes the method name and the parameter list, which specifies:

- Number of Parameters: The total count of parameters.

- Type of Parameters: The data types of the parameters.

- Order of Parameters: The sequence in which the parameters are defined.

Note: The return type and exceptions are not part of the method signature.

Method Signature of the above function:

Method Name Number of Parameters Type of Parameters

**addTwoNumbers**

**2**

**int**

**Naming a Method**

In Java, method names are typically either a single lowercase verb or a multi-word phrase that begins with a verb in lowercase, followed by an adjective or noun. In multi-word method names, the first letter of each subsequent word should be capitalized.(camelCase)

**Rules for Naming a Method:**

- The method name must be a verb and start with a lowercase letter. // Static Method

static void methodName() {

// Static method body

}

int addTwoNumbers(int a, int b)

[View page 40 in its original layout](pages/040.jpg)

</details>

<details>
<summary>Page 41 · includes visual material</summary>

- If the method name consists of multiple words, the first word should be a verb, followed by an adjective or noun.

- For multi-word method names, capitalize the first letter of each word except the first one. Examples include addTwoNumbers, sayHello, doSomething, and printMessage.

- Typically, a method name is unique within its class, but Java allows method overloading, so multiple methods in the same class can have the same name, as long as their parameter lists differ. Method Overloading will be covered in next sessions.

**Method Calling**

Method calling enables code reuse. To use a method's functionality, it must be explicitly called. There are three scenarios where a method returns control to the calling code:

1. When it completes all the statements in the method body.

2. When it encounters a return statement.

3. When it throws an exception.

**Example: Method Calling Using an Object**

In Java, instance methods are called using objects of the class in which the method is defined. The object acts as a reference to access the method and its functionality.

**Explanation:**

1. Method Declaration: The displayMessage() method is defined as an instance method inside the Kodewala class.

2. Object Creation: An object obj of the Kodewala class is instantiated using the new keyword.

3. Method Call: The displayMessage() method is invoked using the object reference

**(obj.displayMessage()).**

**Method**

**Calling the instance method using object**

[View page 41 in its original layout](pages/041.jpg) · [Image 1](images/p041-0.jpeg)

![Page 41 with original visuals](pages/041.jpg)

</details>

<details>
<summary>Page 42</summary>

**Advantages of Methods**

- Reusability: Methods enable you to write code once and reuse it multiple times, reducing redundancy and enhancing efficiency.

- Abstraction: Methods help abstract away complex logic, providing a simplified interface for other parts of the program or for external users to interact with.

- Encapsulation: Methods allow the encapsulation of complex logic and data, ensuring that the implementation details are hidden while exposing only the necessary functionality.

- Modularity: By dividing code into smaller, more manageable units, methods enhance modularity, making the code easier to understand, maintain, and debug.

- Customization: Methods can be easily tailored to perform specific tasks, making the program more flexible and adaptable.

- Improved Performance: Organizing code into well-structured methods improves readability and reduces repetition, which can lead to more efficient execution and easier optimization.

**Industry Experience**

- Reusable Business Logic: In real-world applications, methods simplify repetitive tasks. For instance, in a food delivery app, a method like calculateDeliveryFee(double distance) can be used to compute delivery charges for multiple orders based on the distance.

**Interview Experience**

- Why do we need methods in Java?

- What is the significance of a method signature?

- Explain the difference between static and instance methods with examples.

- Write a method to calculate the total price of items in a shopping cart.

- Create a method sendEmail(String recipient, String message) to simulate sending emails.

**Class work**

- Implement utility methods like validateInput(String input) to check user input for errors.

**Assignment**

- Simple Calculator:

- Write methods to perform basic operations like addition, subtraction, multiplication, and division.

- Use an object to call these methods from the main program.

- Bank Application:

- Implement methods like deposit(double amount) and checkBalance() for basic banking operations.

[View page 42 in its original layout](pages/042.jpg)

</details>

<details>
<summary>Page 43</summary>

- Order Tracking System:

- Write a method trackOrder(int orderId) that simulates fetching the current status of an order.

[View page 43 in its original layout](pages/043.jpg)

</details>

<details>
<summary>Page 44 · includes visual material</summary>

**Java Access Modifier**

**About**

In Java, access modifiers are used to control the visibility and accessibility of classes, constructors, variables, methods, and attributes. They help protect data, control who can access certain parts of a program, and provide security.

In this session, we will explore the different types of access modifiers in Java and how they are used.

**Types of Access Modifiers**

1. Default – No keyword required →

2. Private  →

3. Protected →

4. Public →

Let’s understand with code example:

1. Default: When no access modifier is specified for a class, method, or data member, it is given the default access modifier. The default access modifier allows access only within the same package.

**Example: Demonstrating Default Access Modifier Within the Same Package**

Let's use a real-world example involving a ‘Customer’ class and an ‘Order’ class in the same package to demonstrate the default access modifier.

**File 1: Customer.java**

**String sayHello()**

**private String sayHello()**

**protected String sayHello()**

**public String sayHello()**

[View page 44 in its original layout](pages/044.jpg) · [Image 1](images/p044-0.png)

![Page 44 with original visuals](pages/044.jpg)

</details>

<details>
<summary>Page 45 · includes visual material</summary>

**File 2: Order.java**

**Explanation:**

- The Customer and Order classes are in the same package.

- The ‘customerName’ variable and ‘sayHello’ method in the Customer class have the default access modifier, meaning they can be accessed from the ‘Order’ class since both classes are in the same package.

Note: Program will result in a compile-time error when attempting to access a class with a default access modifier from a different package.

[View page 45 in its original layout](pages/045.jpg) · [Image 1](images/p045-0.png)

![Page 45 with original visuals](pages/045.jpg)

</details>

<details>
<summary>Page 46 · includes visual material</summary>

**2. Private Access Modifier**

The private access modifier is used with the ‘private’ keyword. Methods or variable declared as private are only accessible within the class where they are defined.

- Any other class of the same package will not be able to access these members.

**Example: Private Access Modifier**

In this example, I demonstrate how the private access modifier restricts access to a method and a data member, allowing them to be accessed only within the class where they are declared.

**File: BankAccount.java**

**File: Main.java**

[View page 46 in its original layout](pages/046.jpg) · [Image 1](images/p046-0.jpeg) · [Image 2](images/p046-1.jpeg)

![Page 46 with original visuals](pages/046.jpg)

</details>

<details>
<summary>Page 47 · includes visual material</summary>

**Explanation:**

- The balance variable and the updateBalance method are marked as private, meaning they can only be accessed within the BankAccount class.

- The deposit method is public, and it provides access to the private updateBalance method, allowing for controlled access to the private members.

- In the Main class, we cannot access the balance directly or call the updateBalance method because they are private. Attempting to do so will result in a compile-time error.

3. Protected Access Modifier: The protected access modifier is specified using the keyword protected. Methods or variables declared as protected are accessible within the same package and also in subclasses located in different packages.

Example: Protected Access Modifier : Let’s use the package ‘com.kodewala.example’ for the base class and create another package ‘com.kodewala.client’ for the subclass and main class to demonstrate the protected access modifier.

**File: Employee.java (in com.kodewala.example package)**

Now let’s access the method of super class in the subclass which is declared in the different package.

[View page 47 in its original layout](pages/047.jpg) · [Image 1](images/p047-0.jpeg) · [Image 2](images/p047-1.jpeg)

![Page 47 with original visuals](pages/047.jpg)

</details>

<details>
<summary>Page 48</summary>

4. Public Access Modifier: The public access modifier is specified using the keyword public.

The public access modifier has the broadest scope of all access modifiers. Classes, methods, or variables declared as public can be accessed from anywhere in the program, without any restrictions on their accessibility.

**Industry Experience**

1. Private: In a banking application, the account balance is kept private to prevent unauthorized modifications. Only specific methods like deposit or withdraw can update the balance after proper validation.

2. Protected: In a payroll system, the bonus calculation logic is marked protected, allowing subclasses for different employee types (e.g., Manager, Developer) to implement custom bonus rules.

3. Default: In an e-commerce platform, helper methods for inventory updates are default, ensuring they are accessible only to classes in the same package, like the InventoryManager

**and OrderProcessor.**

4. Public: In a hotel application, APIs like searchHotel() or bookHotel() are public to allow access to all users.

**Interview Experience**

- Difference between protected and default.

- Can a private method be overridden?

- How do you allow access within the same package and to subclasses in other packages?

**Class work**

- Create a Person class with all access modifiers and test them across classes in the same and different packages.

- Highlight how protected and default behave differently in inheritance and package access.

**Assignment**

- Design a BankAccount class where the balance is private, a protected method calculates the interest, and a public method displays the account details. Explain why each access modifier is used.

[View page 48 in its original layout](pages/048.jpg)

</details>

<details>
<summary>Page 49 · includes visual material</summary>

**How to Call a Method?**

**About**

Calling a method / function helps us reuse code and keep our programs organized. In Java, methods are a group of statements that perform a specific task( i.e addTwoNumbers() , println() and calculateInterest() etc.) and can return a result. In this session, we will learn how to call different types of methods in Java with simple real-time examples.

1. Instance Method (method that belongs to an object)

Let's define a method. Since we are creating it ourselves, it is called a "user-defined method." After defining the method, we will call it (using object).

2. Static Method (method that belongs to a class)

Now, let's define a static method. Since it belongs to the class itself, it is called a "static method." After defining the method, we will call it using the class name.

[View page 49 in its original layout](pages/049.jpg) · [Image 1](images/p049-0.png) · [Image 2](images/p049-1.png)

![Page 49 with original visuals](pages/049.jpg)

</details>

<details>
<summary>Page 50</summary>

**Explanation:**

- The class MathOperations contains a static method multiplyNumbers(), which multiplies two numbers.

- The static method is called in the main method using the class name MathOperations.multiplyNumbers(10, 5) without needing to create an object.

- The result is printed after calling the method.

**Industry Experience: Calling Methods in Real-World Scenarios**

- In the software development industry, methods are used extensively to break down complex tasks into manageable pieces.

- Calling methods is crucial for maintaining clean, reusable, and modular code. Methods such as mathematical calculations, data processing, and utility functions are frequently used in real-world applications.

**Interview Experience**

- What is the difference between calling a static method and an instance method?

- Can you give an example where you would use a static method vs an instance method? [Hint]: Use static methods for tasks that don't depend on specific object data, and use instance methods when the task needs data from a specific object.

**Assignment**

- Write a program that calls a method to compute the area of a rectangle. The method should take length and width as parameters and return the area.

[View page 50 in its original layout](pages/050.jpg)

</details>

<details>
<summary>Page 51 · includes visual material</summary>

**Static vs Instance Method?**

**About**

In Java, methods are mainly of two types based on their relationship with the class:

1. Static method: This method belongs to the class itself, and you can call it without creating an object of the class.

2. Instance method: This method belongs to a specific object, and you need to create an object of the class to call it.

In simple terms, static methods are for general actions related to the class, while instance methods are for actions tied to specific objects.

**Static Method Example:**

In a banking system, a static method in the Bank class could be used to calculate interest for all accounts, as the calculation is common to all and does not depend on specific account data.

A static method is created using the static keyword and can be called without creating an object of the class. It is accessed by using the class name.

Static methods are stored in the class's memory (Permanent Generation space), not in an object's memory. They can be called directly using ClassName.methodName(args). Local variables and arguments used in static methods are stored in the stack.

Let’s explore this with the following example.

[View page 51 in its original layout](pages/051.jpg) · [Image 1](images/p051-0.png) · [Image 2](images/p051-1.png)

![Page 51 with original visuals](pages/051.jpg)

</details>

<details>
<summary>Page 52 · includes visual material</summary>

**Explanation:**

- The static method calculateTax belongs to the class TaxCalculator.

- It is called directly using the class name TaxCalculator.calculateTax() without needing an instance/object.

**Point to Remember:**

- Static methods are common to all instances of a class.

- Since they are resolved at compile time using static binding, they cannot be overridden.

- If both a superclass and a subclass define static methods with the same name, this is known as method hiding, where the subclass method hides the superclass method, but it doesn't override it.

**Instance Method Example:**

In the same system (Banking), an instance method(non-static) in the Account class could be used to update or get the balance of a specific account.

Instance methods require an object of the class to be created before they can be called. To use an instance method, you first need to create an object of that class.

Instance methods are stored in the class's memory area (until Java 7, it was the Permanent Generation space, now replaced by Metaspace from Java 8). Their parameters, local variables, and return values are stored in the stack.

They can be accessed within the class or from other classes, depending on the method's access level.

Let’s explore this with the following example.

In a banking system, an instance method could be used to deposit money into a customer's account.

[View page 52 in its original layout](pages/052.jpg) · [Image 1](images/p052-0.png)

![Page 52 with original visuals](pages/052.jpg)

</details>

<details>
<summary>Page 53 · includes visual material</summary>

**Explanation:**

- The deposit method is an instance method because it operates on the balance of a specific BankAccount object.

- The method updates the balance for that particular account.

**Point to Remember:**

- Instance methods are tied to objects and require an object to be called.

- These methods use this pointer to refer to their specific object.

- They are stored in one memory location and can be overridden because they use dynamic binding at runtime, meaning the method to be called is decided during program execution.

**Industry Experience:**

- In industry, static methods are commonly used for utility functions, like calculating tax or logging messages, where the logic doesn’t depend on specific objects. Instance methods are used for operations that modify or interact with specific data, like processing an order or updating a bank account balance.

**Interview Experience**

- What is the difference between an instance method and a static method?

- Interviewers may ask for examples of when to use static methods and whether they can be overridden or not.

- How would you manage global settings in a class using static methods?

- Can you explain how instance methods are used to manage specific object data?

- Can you override a static method in Java? Why or why not?

- Can an instance method be called without creating an object?

[View page 53 in its original layout](pages/053.jpg) · [Image 1](images/p053-0.png)

![Page 53 with original visuals](pages/053.jpg)

</details>

<details>
<summary>Page 54</summary>

- How would you implement a utility function (like a calculation) in a system that doesn’t require object-specific data?

- Share some of the examples where you have used static methods in your projects.

[View page 54 in its original layout](pages/054.jpg)

</details>

<a id="src6"></a>

### PDF 55–68 · Branches, loops and early exits

[Study chapter](#ch6) · [Study map](#start)

<details>
<summary>Page 55 · includes visual material</summary>

**Control Flow**

**If Statement**

The Java if statement is the simplest decision-making statement. It is used to decide whether a specific block of code will execute based on a given condition. If the condition is true, the block of code runs, otherwise, it is skipped.

**Syntax:**

**Working of the if statement:**

1. The program checks the condition.

2. If the condition is true, the code inside the if block runs.

3. If the condition is false, the code inside the if block is skipped.

4. The program continues with the next statement after the if block.

Let's understand this with a code example if(condition) { // Statements to execute if condition is true, otherwise it is skipped }

[View page 55 in its original layout](pages/055.jpg) · [Image 1](images/p055-0.png)

![Page 55 with original visuals](pages/055.jpg)

</details>

<details>
<summary>Page 56 · includes visual material</summary>

**Explanation:**

1. Main Method: The main method initializes the variable number and calls the method

**checkIfPositive.**

2. Method: The checkIfPositive method contains the logic to check whether the number is positive or not.

3. Industry Standard: The function is defined with private static as it's utility-like and doesn't depend on instance variables.

**If-else Statement**

The if-else statement in Java is a simple way to make decisions in your program. It checks a condition, and if the condition is true, it runs one set of code. If the condition is false, it runs a different set of code. This helps control what the program does based on specific situations.

**Syntax:**

Let's understand this with a code example. if(condition) { // Statements to execute if condition is true. }

else

{

// Code to execute if the condition is false

}

[View page 56 in its original layout](pages/056.jpg) · [Image 1](images/p056-0.png)

![Page 56 with original visuals](pages/056.jpg)

</details>

<details>
<summary>Page 57 · includes visual material</summary>

**Explanation:**

1. Class Name: DecisionMakingExample (follows class naming convention, as used in the industry).

2. Main Method: The entry point of the program.

3. Logic: The if condition checks whether the number is greater than 0. Based on the condition, it decides which block of code to execute.

**if-else-if Statement**

The if-else-if in Java is used when you need to test multiple conditions sequentially. It allows the program to check multiple conditions one by one and execute the corresponding block of code for the first true condition.

**Syntax:**

Let's understand this with a code example. if (condition1) {

// Code to execute if condition1 is true

} else if (condition2) {

// Code to execute if condition2 is true

} else if (condition3) {

// Code to execute if condition3 is true

} else {

// Code to execute if none of the conditions are true

}

[View page 57 in its original layout](pages/057.jpg) · [Image 1](images/p057-0.png)

![Page 57 with original visuals](pages/057.jpg)

</details>

<details>
<summary>Page 58</summary>

**Explanation**

- The program uses the if-else-if ladder to check conditions in sequence.

- It executes the first true condition and ignores the rest.

- If none of the conditions are true, the final else block runs, displaying "No discount available."

**Industry Experience:**

- In online platforms like Amazon, if-else-if is used to determine discounts. For example, orders above ₹10,000 get a 20% discount, while orders below ₹1,000 get no discount.

**Interview Experience:**

- In real-world software development, conditional statements are used everywhere, from determining access control (permissions i.e isAdmin , isManager etc.) to handling user input, performing calculations, and making business decisions based on input data.

**Class Work:**

- Write a program to check whether a number is even or odd using if-else. Hint: Use number % 2 == 0 for even numbers.

**Home Work:**

- Write a program to calculate the shipping cost based on the order amount:

- Orders above ₹5,000: Free shipping.

- Orders between ₹2,000 and ₹5,000: ₹100 shipping fee.

- Orders below ₹2,000: ₹200 shipping fee.

[View page 58 in its original layout](pages/058.jpg)

</details>

<details>
<summary>Page 59 · includes visual material</summary>

**For Loop in Java**

**Foor Loop**

A for loop in Java is a way to repeat a block of code multiple times. It runs the code as long as a specific condition is true. For loops are useful for going through a range of values, repeating tasks, or working with arrays and collections efficiently.

**Syntax:**

**Explanation:**

1. Initialization: This is executed only once, at the start of the loop. It’s used to initialize the loop variable.

2. Condition: This is checked before each iteration. If the condition is true, the loop continues; otherwise, it stops.

3. Update: This is executed after each iteration. It updates the loop variable.

Let’s print the 10 numbers using for loop.

Let’s understand each step:

1. The program begins execution.

2. The for loop initializes i to 1.

3. The condition i &lt;= 10 is checked:

- If true:

- The statement inside the loop runs, printing the current value of i.

- The value of i is incremented by 1.

- If false:

- The loop ends, and the program continues.

4. These steps repeat until i reaches 11, at which point the condition i &lt;= 10 fails.

5. Program completed. for (initialization; condition; update) {

// Code to execute repeatedly

}

[View page 59 in its original layout](pages/059.jpg) · [Image 1](images/p059-0.png)

![Page 59 with original visuals](pages/059.jpg)

</details>

<details>
<summary>Page 60 · includes visual material</summary>

Let’s write a program to print "Welcome to Kodewala Academy" 20 times using a for loop.

Nested Loops (Loop Inside Loop): A nested loop is a loop that occurs inside another loop. In other words, it is a loop within a loop. The outer loop runs once, and for each iteration of the outer loop, the inner loop will run completely.

Let’s understand the nested loop with star pattern problem. Refer below.

**Explanation:**

- The outer loop controls the number of rows.

- The inner loop prints the stars in each row. For each iteration of the outer loop, the number of stars printed increases by one.

- After printing the stars in each row, System.out.println() is used to move to the next line.

[View page 60 in its original layout](pages/060.jpg) · [Image 1](images/p060-0.png) · [Image 2](images/p060-1.png) · [Image 3](images/p060-2.png)

![Page 60 with original visuals](pages/060.jpg)

</details>

<details>
<summary>Page 61</summary>

**Industry Experience:**

- Loops help automate repetitive tasks and process data efficiently. For example, a developer in banking might use loops to calculate the total transaction amount for many customers or process account details.

**Interview Experience:**

- In Java interviews, questions involving loops are common. Interviewers often test a candidate’s understanding of using loops for simple tasks like summing an array, printing patterns, or working with data structures.

- Loops are also commonly used in questions related to string manipulation, array operations, and algorithm implementation.

- Example - Write a program to find the sum of all even numbers in an array using a loop.

**Class Work:**

- Print numbers from 1 to 10 using a loop.

**Home Work:**

- Sum of Odd Numbers in an Array

- Count Even Numbers in an Array

[View page 61 in its original layout](pages/061.jpg)

</details>

<details>
<summary>Page 62 · includes visual material</summary>

**While Loop in Java**

**While Loop**

A while loop is used to execute a block of code repeatedly as long as a given condition is true. The condition is checked before the code inside the loop is executed, which means the loop might not run at all if the condition is false at the start.

**Syntax:**

**Explanation:**

1. Condition: A boolean expression that is evaluated before each iteration. If it is true, the loop continues; if false, the loop stops.

. Let’s print the 5 numbers using while loop.

Let’s understand each step:

1. Initialization: The variable i is set to 1.

2. Condition Check: The loop checks if i &lt;= 5. If true, it executes the loop body.

**3. Loop Body:**

- Prints the current value of i

- Increments i by 1

4. Repeat: This process repeats until i exceeds 5.

5. Exit: When i &gt; 5, the loop stops. while (condition) {

// Code to be executed

}

[View page 62 in its original layout](pages/062.jpg) · [Image 1](images/p062-0.png)

![Page 62 with original visuals](pages/062.jpg)

</details>

<details>
<summary>Page 63 · includes visual material</summary>

Let's Understand How a While Loop Can Be Used to Create a Number Guessing Game. User need to guess any single digit number (0 to 9)

**Explanation**

**Initialize Variables:**

- userGuess = 0: Start with an initial guess of 0.

- expectedNumber = 5: Set the correct number to 5.

**Setup Scanner:**

- Scanner sc = new Scanner(System.in);  →  Create a Scanner to read user input.

**While Loop:**

- The loop runs while userGuess is not equal to expectedNumber.

**Get User Input:**

- userGuess = sc.nextInt();: Get the user's guess.

**Check Guess:**

- If the guess is correct (userGuess == expectedNumber), print success message.

- If incorrect, print a try-again message.

Exit:

- The loop stops when the user guesses correctly.

[View page 63 in its original layout](pages/063.jpg) · [Image 1](images/p063-0.png)

![Page 63 with original visuals](pages/063.jpg)

</details>

<details>
<summary>Page 64</summary>

**When to use for Loop and When to use While Loop?**

for loop: Use when you know how many times the loop should run.

o Example: Printing a set of numbers from 1 to 5.

while loop: Use when the number of iterations is unknown, and you want the loop to continue until a certain condition is met.

o Example: Repeating actions until a user guesses the correct number.

**Do While Loop**

- In Java, the do-while loop is an exit-controlled loop. This means it checks the condition after running the code inside the loop, so the loop will always run at least once.

**Syntax**

**Explanation:**

1. The code inside the do block runs at least once, even if the condition is false initially.

2. After executing the code, the condition is checked.

3. If the condition is true, the loop repeats; otherwise, it stops.

**Why Use a do-while Loop?**

- Guarantees that the code inside the loop will run at least once.

- Useful in scenarios where you want to perform an action first and check the condition afterward. do {

// Code to be executed

} while (condition);

[View page 64 in its original layout](pages/064.jpg)

</details>

<details>
<summary>Page 65</summary>

**Industry Experience:**

- In real-world applications, a while loop is useful when you need to repeat a task until a condition changes. For example, in a banking system, you might use a while loop to continuously check a user’s account balance until it drops below a certain threshold.

**Interview Experience:**

- What is the difference between a for loop and a while loop, and in which scenario should each be used?

**Class Work:**

- Print numbers from 1 to 5 using a while loop:

**Home Work:**

- Ask the user to input a number greater than 10 using a while loop

[View page 65 in its original layout](pages/065.jpg)

</details>

<details>
<summary>Page 66</summary>

**Switch Statements**

**Switch Statements**

The switch statement is used to handle multiple conditions in a simpler and more readable way compared to an if-else-if ladder. It allows you to execute different blocks of code based on the value of an expression.

The switch statement works with data types like byte, short, char, int, long, String, enums, or their wrapper classes (Integer, Short, Byte, Long). It makes code easier to manage when you need to choose between multiple options.

**Syntax:**

**Explanation:**

1. switch (expression): The expression is evaluated, and its value is compared with each case.

2. case value1: If the expression matches value1, the code in this block is executed.

3. break: Exits the switch block. Without it, the execution continues to the next case.

4. default: Optional, executed if no case matches. Think of it like the "else" block in an if-else statement. switch (expression) {

case value1:

// Code to execute if expression matches value1

break; // Optional, exits the switch

case value2:

// Code to execute if expression matches value2

break;

// You can add more cases as needed

default:

// Code to execute if no cases match

break;

}

[View page 66 in its original layout](pages/066.jpg)

</details>

<details>
<summary>Page 67 · includes visual material</summary>

Let’s understand it with example

**Steps:**

1. The variable day is assigned a value of 3.

2. The switch statement evaluates the expression (day).

3. It matches day = 3 with case 3.

4. The code inside case 3 is executed: System.out.println("Wednesday");

5. The break prevents further execution of other cases.

**6. Output: Wednesday.**

If day was 5 (not matching any case), the default block would execute: System.out.println("Invalid day");.

**Industry Experience:**

- The switch statement is often used in applications where you need to handle multiple predefined options efficiently. For example, in a billing system, the switch statement can determine the discount percentage based on a customer’s membership type (e.g., Silver, Gold, Platinum).

**Interview Experience:**

- Explain what happens if you omit the break statement in a switch. Write a program to demonstrate the concept of "fall-through" [Hint]: If break is missing, execution continues to the next case, regardless of whether the condition matches or not. This is called "fall-through." Cases

[View page 67 in its original layout](pages/067.jpg) · [Image 1](images/p067-0.png)

![Page 67 with original visuals](pages/067.jpg)

</details>

<details>
<summary>Page 68</summary>

**Class Work:**

- Write a Java program to print the name of the day based on the number input (1 for Monday, 7 for Sunday). If the input is not between 1 and 7, print "Invalid day".

**Home Work:**

- Write a program to display the month name based on the number input:

[View page 68 in its original layout](pages/068.jpg)

</details>

<a id="src7"></a>

### PDF 69–79 · Break, continue and arrays

[Study chapter](#ch7) · [Study map](#start)

<details>
<summary>Page 69 · includes visual material</summary>

**Break Statements**

**Break Statements**

The break statement is a control flow statement used to stop the execution of a loop or a switch case. When the break statement is encountered inside a loop, it immediately exits the loop and moves control to the first statement after the loop.

**Syntax:**

**How break Works in Loops:**

1. The break statement is encountered inside the loop body.

2. When executed, it immediately terminates the loop, regardless of the remaining iterations.

3. The control is transferred to the first statement after the loop.

The following code shows how the break statement is used to terminate a for loop when the value of i equals 5. for (initialization; condition; update)

{

if (conditionToBreak)

{

break;  // Exits the loop

}

}

[View page 69 in its original layout](pages/069.jpg) · [Image 1](images/p069-0.png)

![Page 69 with original visuals](pages/069.jpg)

</details>

<details>
<summary>Page 70 · includes visual material</summary>

Let’s understand the use case:

Write a Java program to search for the product "apple16" in an array. Stop once the first occurrence of "apple16" is found using the break statement. Display a message when the product is found.

Explanation: The program searches for the product "apple16" in an array. It prints each product during the search and stops when "apple16" is found, using the break statement to terminate the loop early.

**Industry Experience:**

- In real-world applications, the break statement is often used to stop searching through large datasets or collections once the required result is found. For example, in an e-commerce system, a loop can stop searching for a product once it's located in the inventory.

**Interview Experience:**

- You may be asked to explain how the break statement works in loops or switch cases. Common coding questions include tasks like stopping a loop when a specific condition is met.

**Class Work:**

- Write a program to print numbers from 1 to 10, but stop the loop when the number 5 is reached using the break statement.

[View page 70 in its original layout](pages/070.jpg) · [Image 1](images/p070-0.png)

![Page 70 with original visuals](pages/070.jpg)

</details>

<details>
<summary>Page 71</summary>

**Home Work:**

- Write a program to search for a specific number in an array. Stop the search and print "Number found" as soon as the number is located using break. If not found, print "Number not found."

[View page 71 in its original layout](pages/071.jpg)

</details>

<details>
<summary>Page 72 · includes visual material</summary>

**Continue Statements**

**Continue Statements**

The continue statement is used within loops like for, while, and do-while to skip the current iteration and jump directly to the next one.

**Syntax:**

**How continue Works in Loops:**

1. The continue statement is encountered inside the loop body, often within a conditional block.

2. When executed, it skips the current iteration and moves to the next iteration of the loop.

3. Control is transferred to the next iteration, checking the loop condition again (or updating in a for loop).

The following code shows When i equals 3, the loop skips printing 3 and continues with the next iteration. for (initialization; condition; update) {

if (conditionToSkip) {

continue; // Skips the current iteration and moves to the next

}

// Code to execute if the conditionToSkip is false

}

[View page 72 in its original layout](pages/072.jpg) · [Image 1](images/p072-0.png)

![Page 72 with original visuals](pages/072.jpg)

</details>

<details>
<summary>Page 73 · includes visual material</summary>

Let’s understand the use case:

Write a program to count the total number of products in an array, excluding those that start with "apple". Use the continue statement to skip the iteration for products starting with "apple" and print the total count of other products.

Explanation: The continue statement skips products starting with "apple" and doesn’t add them to the count. This makes the code efficient by avoiding unnecessary processing.

**Industry Experience:**

- In an e-commerce application, the continue statement might be used to skip over invalid or empty records when processing customer orders. This ensures that only valid data is processed and stored.

**Interview Experience:**

- How would you use the continue statement in a loop to skip certain iterations based on a condition.

**Class Work:**

- printing numbers from 1 to 10, but skipping multiples of 3 using the continue statement.

**Home Work:**

- Implement a loop that processes a list of student grades and skips those below a passing threshold (e.g., 50%) using the continue statement.

[View page 73 in its original layout](pages/073.jpg) · [Image 1](images/p073-0.png)

![Page 73 with original visuals](pages/073.jpg)

</details>

<details>
<summary>Page 74 · includes visual material</summary>

**Java Arrays**

**Array**

- A Java array is an object that stores elements of the same type (i. e. int, String ).

- These elements are kept in a continuous block of memory, making it easy to access them using their index.

- Arrays in Java are used to store a fixed number of similar items, meaning the size of the array is set when it is created and cannot be changed. This means, you need to decide the size of array while compile time and it cannot be changed at runtime.

- In Java, arrays are index-based, with the first element at index 0, the second element at index 1, and so on.

- This indexing system allows you to efficiently access elements by their position in the array.

**Benefits**

- Code Optimization: It makes the code optimized, we can store, retrieve or sort the data efficiently.

- Random access: We can get any data located at an index position.

**Drawbacks**

- Size Limit: Arrays have a fixed size and do not grow dynamically at runtime. If we are creating an array of size 10, this would not be change later.

**Fundamental of Arrays**

**1. Array Declaration**

To declare an array in Java, you use the following structure:

datatype[] arrayName; → int[] numbers;

Alternatively, it can be written as:

datatype arrayName[]; → int numbers [];

[View page 74 in its original layout](pages/074.jpg) · [Image 1](images/p074-0.jpeg)

![Page 74 with original visuals](pages/074.jpg)

</details>

<details>
<summary>Page 75</summary>

datatype: The data type of the array elements (e.g., int, String).

arrayName: The name of the array. This would be used to access an array.

**2. Create an Array**

To create an array, we need to allocate memory using ‘new’ keywords. Here we are creating an array of 10 integers.

This statement initializes an array called numbers with space for 10 integers. By default, each element in the array will be assigned the value 0. Please note: int default value is zero (0)

**3. Assign the values to created array**

**4. Access an Element of an Array**

To access the values in an array, you use the index of the array.

**5. Reassign / Change the value of the array**

To reassign values in an array, use the index of the array and assign a new value to it. For example:

**6. Get the length of array**

// Creating an array of 10 integers

int[] numbers = new int[10];

numbers[0] = 5;

numbers[1] = 10;

numbers[2] = 15;

// Continue assigning values for other index.

System.out.println(numbers[0]); // Accesses the first element (5)

System.out.println(numbers[2]); // Accesses the third element (15)

numbers[0] = 50; // Reassign the first element to 50

numbers[2] = 100; // Reassign the third element to 100

int[] numbers = {5, 10, 15, 20, 25};

int length = numbers.length;

System.out.println(length); // Outputs: 5

[View page 75 in its original layout](pages/075.jpg)

</details>

<details>
<summary>Page 76 · includes visual material</summary>

**Ways to initialize an array**

1. Directly Assign the Values

2. Dynamic Initialization (using new keyword)

Let’s look at a code example that shows how to declare an array, initialize it, and assign values to its elements.

**Things to Remember:**

**1. Indexing in Java Arrays:**

- Array indexing starts from 0. For an array of size 5, the valid indices are 0 to 4.

- Trying to access an index outside this range (e.g., numbers[5]) will result in an

**ArrayIndexOutOfBoundsException.**

**2. Default Values:**

- If you don’t explicitly assign values to the array, all elements remain initialized to 0 (default for int type).

**3. Accessing Array Elements:**

- Use numbers[index] to retrieve or modify the value at a specific position in the array. int[] oddNumbers = { 0, 2, 4, 6, 8 };  → // Directly assign values to the array during initialization:

int[] evenNumbers = new int[5];→ // Array of size 5, all elements are 0 by default

[View page 76 in its original layout](pages/076.jpg) · [Image 1](images/p076-0.png)

![Page 76 with original visuals](pages/076.jpg)

</details>

<details>
<summary>Page 77 · includes visual material</summary>

Now, let’s retrieve / read access the values from the array ‘numbers’.

**1. Accessing the values using index.**

Directly use the array name and the desired index to read specific elements from the array. In this example, we are retrieving and reading the values at indexes 0 and 4.

2. Accessing the values using loop (Iteration).

[View page 77 in its original layout](pages/077.jpg) · [Image 1](images/p077-0.png) · [Image 2](images/p077-1.png)

![Page 77 with original visuals](pages/077.jpg)

</details>

<details>
<summary>Page 78 · includes visual material</summary>

**Explanation**

1. Creating an array with 4 elements.

2. Storing employee names in the array.

3. Looping through the array to check if the name entered by the user exists.

Let’s work on some coding challenges!

Write a program to store the prices of electronic items in an array along with their names in another array. Your task is to:

1. Find the product with the highest price.

2. Print the name of the product and its price.

[View page 78 in its original layout](pages/078.jpg) · [Image 1](images/p078-0.png) · [Image 2](images/p078-1.png)

![Page 78 with original visuals](pages/078.jpg)

</details>

<details>
<summary>Page 79</summary>

**Industry Experience:**

- Arrays are used to store the inventory of products, enabling quick lookups when customers add items to their cart.

**Interview Experience:**

- How do you declare an array in Java?

- What is the default value of an array element in Java?

- What is the difference between an array and an ArrayList?

- How do you find the length of an array in Java?

- What happens if you try to access an array index out of bounds?

- Can an array in Java hold different data types?

- How do you initialize an array in Java?

- What is the purpose of the Arrays.sort() method?

- How would you reverse an array in Java?

**Class Work:**

- Creating, initializing, and printing electronic product items using arrays.

**Home Work:**

- Declare two arrays: one for storing the book titles and the other for storing their prices.

- Initialize the arrays with some sample book titles and prices.

- Print the list of books with their titles and prices in a formatted manner.

[View page 79 in its original layout](pages/079.jpg)

</details>

<a id="src8"></a>

### PDF 80–90 · String identity and immutability

[Study chapter](#ch8) · [Study map](#start)

<details>
<summary>Page 80 · includes visual material</summary>

**Core Java Week - 4**

[View page 80 in its original layout](pages/080.jpg) · [Image 1](images/p080-0.png)

![Page 80 with original visuals](pages/080.jpg)

</details>

<details>
<summary>Page 81 · includes visual material</summary>

**Java String**

**String**

- A String in Java is an object that represents a sequence of characters.

- Strings are immutable, meaning once created, their content cannot be changed.

- If you try to change the string, in result you will get new object.

**How to Create String**

There are two ways to create string object.

**1. Using String literals:**

2. Using the new keyword:

**String Memory Management**

1. String Constant Pool (If Objects are Created using String Literals)

- In Java, strings are stored in a special memory area called the String Constant Pool.

- When we create a string object using a literal (String s1 = “Kodewala”), Java checks if the same string(“Kodewala”) already exists in the pool. If it does, it reuses the same reference to save memory.

- No matter how many times you create a string with the same content, such as "Kodewala", only one object will be created in the String Pool.

Let’s understand with an example: String s1 = "Kodewala";

String s2 = new String("Kodewala");

[View page 81 in its original layout](pages/081.jpg) · [Image 1](images/p081-0.png) · [Image 2](images/p081-1.png) · [Image 3](images/p081-2.png) · [Image 4](images/p081-3.png)

![Page 81 with original visuals](pages/081.jpg)

</details>

<details>
<summary>Page 82</summary>

**Explanation**

1. When the code String s1 = "Kodewala"; is executed, JVM checks if the string literal "Kodewala" is already present in the string constant pool (SCP).

2. Since "Kodewala" is not present in the pool initially, it creates a new String object and stores

**it in the string constant pool (SCP).**

3. For the String s2 = "Kodewala"; and String s3 = "Kodewala"; ,  the JVM finds that the string literal "Kodewala" is already present in the string pool, so it does not create new objects. Instead, s2 and s3 are simply references to the same String object stored in the pool.

4. Number of String Objects Created: Only one String object ("Kodewala") is created and stored in the string pool.

5. Number of References: Three references (s1, s2, and s3) point to the same String object in the string pool.

6. Since s1, s2, and s3 all reference the same String object in the string pool, both comparisons will return true.

Note: The == operator in Java is used to compare references of objects to check if they point to the same memory location. When applied to objects, it does not compare the actual content or values of the objects, but rather the memory addresses they refer to.

2. String Objects in the Heap (If Objects are Created using “new” keyword)

**String s1 = new String("Kodewala");**

- The new keyword explicitly creates a new String object on the heap.

- Unlike string literals, using the new keyword does not reuse objects from the String Constant Pool.

- Each call to new creates a distinct object on heap, even if the content is same.

- The object created using new keyword is allocated in the heap memory. This ensures that each object has its own memory space on the heap.

- If the string literal (e.g., "Kodewala") used in the new constructor is not already in the String Constant Pool, it gets added to the pool. This means one object created in String Constant Pool.

- Comparing strings created with new using == checks the memory addresses.

[View page 82 in its original layout](pages/082.jpg)

</details>

<details>
<summary>Page 83 · includes visual material</summary>

- Using new increases, the number of objects in memory, potentially impacting performance and memory usage.

- It is generally recommended to use string literals for common strings to take advantage of

**the String Constant Pool.**

Let’s understand this with an example:

**Let’s go through each step:**

**First call: new String("Kodewala")**

- The string literal "Kodewala" is checked against the String Constant Pool.

- Since we are assuming "Kodewala" is not already in the pool, it gets added to the String Constant Pool.

- Heap Object: A new object is created in the heap because of the new keyword. This is a separate object from the String Constant Pool object.

- At this point, two objects have been created: one in the String Constant Pool and one

**in the heap. This will be asked in each and every interview.**

**Second call: new String("Kodewala")**

- The string literal "Kodewala" is already in the String Constant Pool (from the first call), so no new object is added to the pool.

- Another Heap Object: The new String("Kodewala") creates another new heap object even though the content is the same as the first one.

[View page 83 in its original layout](pages/083.jpg) · [Image 1](images/p083-0.png)

![Page 83 with original visuals](pages/083.jpg)

</details>

<details>
<summary>Page 84</summary>

**Total How many objects will be created?**

3 objects will be created:

1. One object in the String Constant Pool: The string "Kodewala" is added to the pool (if it's not already there).

2. Two distinct objects in the heap: One for s1 and another for s2. Both are created by the new keyword.

**Points to Note:**

String Constant Pool: The string literal "Kodewala" is added to the String Constant Pool the first time it is encountered (if it’s not already there). This happens when you use the new keyword with the string literal, but the pool only holds one copy of the string "Kodewala" in memory.

Heap Memory: The new String("Kodewala") explicitly creates a new object in the heap. Each call to new creates a distinct object on the heap, even if the string content is the same.

**Memory(address) Comparison:**

- s1 == s2 will be false because both s1 and s2 point to different objects in heap memory.

- s1.equals(s2) will be true because .equals() compares the content (the value of the string), not the memory address.

**Summary of Object Creation:**

**3 objects:**

- One in the String Constant Pool (if "Kodewala" is not already there).

- Two objects in the heap, one for each new String("Kodewala").

**Why This Happens:**

- The String Constant Pool helps save memory by ensuring that duplicate string literals are not stored multiple times in memory.

- The new keyword always creates a new object on the heap, even if the content of the string is the same. This is why two new String("Kodewala") calls create two distinct heap objects, even though the content is identical.

[View page 84 in its original layout](pages/084.jpg)

</details>

<details>
<summary>Page 85 · includes visual material</summary>

Let us break down each step of the above program.

**Step 1: String s1 = "Kodewala";**

- The literal "Kodewala" is checked in the String Constant Pool.

- Since "Kodewala" is not already in the pool, Object is created in the pool.

- Objects created so far: 1 object in the String Constant Pool.

**Step 2: String s2 = "Kodewala";**

- The literal "Kodewala" is already present in the String Constant Pool (from Step 1).

- No new object is created. Instead, s2 refers to the same object as s1 in the pool.

- Objects created so far: Still 1 object in the String Constant Pool.

**Step 3: String s3 = new String("Kodewala");**

- The new keyword creates a new object in the heap with the content "Kodewala".

- The literal "Kodewala" is already present in the String Constant Pool, so no new object is added to the pool.

- Objects created so far (2 Objects): 1 object in the String Constant Pool and 1 new object in the heap for s3.

**Step 4: String s4 = new String("Kodewala");**

- The new keyword creates another new object in the heap with the same content, "Kodewala".

- The literal "Kodewala" is already present in the String Constant Pool, so no new object is added to the pool.

- Objects created so far 1 object in the String Constant Pool and 2 distinct objects in the heap (one for s3 and another for s4).

[View page 85 in its original layout](pages/085.jpg) · [Image 1](images/p085-0.png)

![Page 85 with original visuals](pages/085.jpg)

</details>

<details>
<summary>Page 86</summary>

**Total Number of Objects Created:**

**1. 1 Object in the String Constant Pool:**

- "Kodewala" is stored in the pool and shared by all literals with the same value.

**2. 2 Objects in the Heap:**

- One for s3 and another for s4, both created with the new keyword.

**Total: 3 objects.**

**Why is String Immutable in Java?**

In Java, strings are immutable, meaning that once a String object is created, it cannot be changed. If any modification is attempted, a new String object is created instead of altering the existing one. This immutability is achieved by design for efficiency, security, and thread safety.

Let us break it down further for better understanding:

**How String Immutability Works:**

**1. String object creation in the String Constant Pool (SCP):**

- When we create a string using a string literal, it is stored in a special memory area called the String Constant Pool.

- If a string with the same value already exists in the pool, the new reference will point to the existing object instead of creating a new one. This helps in memory optimization.

- If strings were mutable, modifying s1 would unintentionally modify s2 as well, leading to unexpected behavior.

**2. Heap and SCP Behavior:**

- When we create a string using the new keyword, it creates a new object in the heap with the same value. As we know that, this is separate from the SCP.

- Even in this case, immutability ensures that the content of the string in the heap cannot be modified, and any change results in a new object. String s1 = "Kodewala"; // Stored in SCP

String s2 = "Kodewala"; // Points to the same object in SCP

String s1 = new String("Kodewala"); // Creates a new object in the heap

String s2 = s1.concat(" Academy");  // Creates another new object in the heap

[View page 86 in its original layout](pages/086.jpg)

</details>

<details>
<summary>Page 87 · includes visual material</summary>

- s1 still points to "Kodewala", and s2 points to a new object with "Kodewala Academy". The original string remains unchanged. This means String is immutable. Once created cannot be changed.

Let’s understand the immutability with a code example. Please go through the comments written along with code carefully.

Here is the detailed explanation of the above code.

**Immutability:**

- "Kodewala" is stored in the String Constant Pool (SCP).

- s1.concat(" Academy") creates a new string ("Kodewala Academy") in the heap, not modifying the original "Kodewala".

**Memory Allocation:**

- s1 points to "Kodewala" in the SCP.

- s2 points to a new string ("Kodewala Academy") in the heap.

**Result:**

- s1 remains unchanged, and s2 is a new string. Hence, s1 == s2 returns false because they reference different memory locations.

[View page 87 in its original layout](pages/087.jpg) · [Image 1](images/p087-0.png) · [Image 2](images/p087-1.png)

![Page 87 with original visuals](pages/087.jpg)

</details>

<details>
<summary>Page 88 · includes visual material</summary>

Why Did Java (Sun MicroSystems / Oracle) Designed Strings Immutable?  Reason listed below.

- Security: Immutable strings protect sensitive data from being altered.

- Performance: They allow shared references, reducing memory usage.

- Thread Safety: Safe to use across multiple threads without data corruption.

- Hashing: Ensures consistent hash codes, especially in collections like HashMap.

- String Pool: Prevents unexpected changes in the string literal pool.

- Optimization: JVM can optimize memory by reusing immutable strings.

**String Interning**

**What is String Interning?**

String interning is a memory optimization technique where Java ensures that only one copy of each string literal exists in memory. This copy is stored in the String Constant Pool (SCP), allowing the JVM to reuse it.

**How Does Interning Work?**

1. When a string literal like "Kodewala" is used, Java checks if it's already in the SCP:

a. If it's not, it's added to the pool.

b. If it exists, Java reuses the reference from the pool.

2. The intern() method is used to add a string to the pool or return the reference if it already exists.

Let’s understand with an example:

**Explanation:**

**1. String s1 = "Kodewala Academy";:**

- "Kodewala Academy" is added to the SCP.

**2. String s2 = new String("Kodewala Academy");:**

[View page 88 in its original layout](pages/088.jpg) · [Image 1](images/p088-0.png)

![Page 88 with original visuals](pages/088.jpg)

</details>

<details>
<summary>Page 89</summary>

- This creates a new object on the heap. The string "Kodewala Academy" is already in the SCP, but this new object is not automatically added to the SCP.

**3. s2.intern():**

- intern() checks if "Kodewala Academy" is in the SCP.

- Since it's already there, intern() returns the reference to the string in the SCP, and s3 points to the SCP object.

- The heap object (s2) is not moved to the SCP. Only s3 is now pointing to the SCP reference.

**Summary:**

- new String("Kodewala Academy") creates two objects:

- One in the String Constant Pool (SCP) for the literal "Kodewala Academy".

- One on the heap for the object created by new String("Kodewala Academy").

- The intern() method ensures that any string you create can reuse a reference from the SCP, avoiding duplicate string objects. It does not affect the original heap object but ensures the string is in the SCP and references are shared.

**Industry Experience:**

In the industry, strings are widely used for tasks like:

- Handling User Input: Strings are used to capture data like names, addresses, or other details from users.

- Data Processing: Strings are frequently manipulated when processing files (e.g., reading and writing data to CSV or JSON files) or cleaning data.

**Strings are everywhere, and they’re not going anywhere. You’ll be working with them in almost**

**every part of your program!**

**Interview Experience:**

- What is the difference between String, StringBuilder, and StringBuffer in Java?

- What is String immutability, and why is String immutable in Java?

- How does the intern() method work in Java?

- What is the difference between == and .equals() when comparing strings?

- What is the String Constant Pool (SCP) in Java?

- How do you concatenate strings in Java? What is the most efficient way?

- What happens when you use the new String("Hello") constructor in Java?

- What is the significance of the intern() method?

- Explain the concept of String immutability and how it affects performance.

- What are the performance implications of using String vs StringBuilder?

- How do you reverse a string in Java?

- Explain how to check if a string is a palindrome in Java.

- What will happen if you compare two different string objects with ==?

[View page 89 in its original layout](pages/089.jpg)

</details>

<details>
<summary>Page 90 · includes visual material</summary>

**Class Work:**

- Create a string using both string literal and new String(). Compare them using both == and .equals(). What do you notice about how the comparisons?

- Write a program that demonstrates the use of the String Pool and interning. Create two strings with the same value and check if they refer to the same memory location.

**Home Work:**

- Count the total number of String objects created in the below code.

- Identify which objects are stored in the String Constant Pool (SCP) and which are on the

**heap.**

- Explain the role of intern() in this example.

[View page 90 in its original layout](pages/090.jpg) · [Image 1](images/p090-0.png)

![Page 90 with original visuals](pages/090.jpg)

</details>

<a id="src9"></a>

### PDF 91–103 · Text processing and mutable builders

[Study chapter](#ch9) · [Study map](#start)

<details>
<summary>Page 91 · includes visual material</summary>

**Commonly Used String Method**

**1. Length and Character Access**

- length(): Returns the length of the string.

- charAt(int index): Returns the character at the specified index.

**2. String Comparison**

- equals(Object obj): Compares the content of two strings for equality.

- equalsIgnoreCase(String anotherStr): Compares two strings, ignoring case.

[View page 91 in its original layout](pages/091.jpg) · [Image 1](images/p091-0.png) · [Image 2](images/p091-1.png) · [Image 3](images/p091-2.png) · [Image 4](images/p091-3.png)

![Page 91 with original visuals](pages/091.jpg)

</details>

<details>
<summary>Page 92 · includes visual material</summary>

**3. Searching and Substrings**

- indexOf(String str): Returns the first occurrence index of a substring.

- lastIndexOf(String str): Returns the last occurrence index of a substring.

- substring(int beginIndex): Returns the substring from the specified index to the end.

- substring(int beginIndex, int endIndex): Returns the substring from beginIndex (inclusive) to endIndex (exclusive).

[View page 92 in its original layout](pages/092.jpg) · [Image 1](images/p092-0.png) · [Image 2](images/p092-1.png) · [Image 3](images/p092-2.png) · [Image 4](images/p092-3.png)

![Page 92 with original visuals](pages/092.jpg)

</details>

<details>
<summary>Page 93 · includes visual material</summary>

**4. String Modification**

- toUpperCase(): Converts all characters to uppercase.

- toLowerCase(): Converts all characters to lowercase.

- trim(): Removes leading and trailing whitespace.

- replace(char oldChar, char newChar): Replaces all occurrences of a character with another character.

[View page 93 in its original layout](pages/093.jpg) · [Image 1](images/p093-0.png) · [Image 2](images/p093-1.png) · [Image 3](images/p093-2.png) · [Image 4](images/p093-3.png)

![Page 93 with original visuals](pages/093.jpg)

</details>

<details>
<summary>Page 94 · includes visual material</summary>

**5. Splitting**

- split(String regex): Splits the string into an array of substrings based on a delimiter(i.e  , | $ # etc).

**6. Checking String Content**

- contains(CharSequence s): Checks if the string contains a specific sequence.

- startsWith(String prefix): Checks if the string starts with a specified prefix.

- endsWith(String suffix): Checks if the string ends with a specified suffix.

[View page 94 in its original layout](pages/094.jpg) · [Image 1](images/p094-0.png) · [Image 2](images/p094-1.png) · [Image 3](images/p094-2.png) · [Image 4](images/p094-3.png)

![Page 94 with original visuals](pages/094.jpg)

</details>

<details>
<summary>Page 95 · includes visual material</summary>

**7. Conversions**

- toCharArray(): Converts the string to a character array.

8. String Concatenation: String concatenation is the process of joining two or more strings together.

- Using the + Operator :  The simplest and most commonly used way to concatenate strings.

- Using concat() Method : This method concatenates the specified string to the end of the current string.

[View page 95 in its original layout](pages/095.jpg) · [Image 1](images/p095-0.png) · [Image 2](images/p095-1.png) · [Image 3](images/p095-2.png)

![Page 95 with original visuals](pages/095.jpg)

</details>

<details>
<summary>Page 96</summary>

**Industry Experience:**

- length(): Commonly used to validate user input, like checking if a password meets minimum length requirements.

- equals() and equalsIgnoreCase(): Used to compare strings in APIs, like verifying usernames or search keywords.

- concat(): Useful when appending fixed strings to form file paths or dynamic messages.

- substring(): Used in data extraction tasks, like parsing account numbers or substrings from logs.

- toUpperCase() and toLowerCase(): Frequently used for standardizing user input (e.g., email normalization).

**Interview Experience:**

- indexOf(): Asked in questions like finding the first occurrence of a character or substring.

- lastIndexOf(): Interviewers often ask how to find the last occurrence of a character in a string.

- replace(): Used in string manipulation problems, like replacing all spaces with underscores.

- split(): Frequently tested in tasks like splitting CSV lines into fields or tokenizing a sentence.

- trim(): A simple but common question to remove leading and trailing whitespaces.

**Class Work:**

- charAt(): Write a program to print each character of a string using a loop.

- substring(): Extract a portion of a string, such as extracting a domain name from an email.

- replace(): Replace all spaces in a sentence with hyphens (-).

- split(): Split a comma-separated string into an array and iterate through it.

- concat(): Concatenate multiple strings and observe the result.

**Home Work:**

- toCharArray(): Write a program to convert a string to a character array and count the vowels.

- contains(): Check if a given string contains a specific word or character.

- startsWith() and endsWith(): Write a program to validate if a file name starts with a prefix like "IMG\_" or ends with ".jpg".

[View page 96 in its original layout](pages/096.jpg)

</details>

<details>
<summary>Page 97 · includes visual material</summary>

**StringBuffer**

StringBuffer is a class used to create and work with strings that can be changed. Unlike the String class, which creates a new object every time you modify it, StringBuffer lets you change the content of a string without creating a new object. StringBuffer is mutable (This mean it can be changed)

**Key Features of the StringBuffer Class**

- StringBuffer objects are mutable, that means, you can change the contents of the buffer without creating a new object.

- StringBuffer is thread-safe, meaning all its methods are synchronized to ensure safe access in multithreaded environments. We will read more about synchronization in upcoming sessions. As of now just remember that StringBuffer is synchronized.

- Since StringBuffer is thread-safe(synchronized), its operations may be slower compared to non-thread-safe alternatives due to the overhead of synchronization.

- The append() method in StringBuilder is used to add characters, strings, or other data types to the end of the current sequence, allowing efficient string concatenation.

Let's create a simple example using StringBuffer.

- A StringBuffer object is created with an initial string.

- The object (sb) itself is stored in the heap.

[View page 97 in its original layout](pages/097.jpg) · [Image 1](images/p097-0.png) · [Image 2](images/p097-1.png)

![Page 97 with original visuals](pages/097.jpg)

</details>

<details>
<summary>Page 98 · includes visual material</summary>

- The append() method is used to add new data to the end of the existing string in the buffer.

- StringBuffer modifies the string in-place without creating new objects, making it more efficient than using String for frequent changes.

- Unlike String, StringBuffer is mutable, meaning its content can be changed without creating a new object

**Advantages of using StringBuffer in Java:**

- Mutable: StringBuffer is mutable, meaning you can change its content after creation, unlike String which is immutable.

- Efficient: StringBuffer is more efficient for frequent modifications since it doesn't create new objects each time, unlike String which creates a new object with every change.

Note: Both String and StringBuffer are thread-safe.

- StringBuffer is synchronized, making it thread-safe, but concurrent access may affect performance.

- String is immutable, making it automatically thread-safe since its state cannot be changed.

Conclusion: If you need to make multiple modifications to a string, StringBuffer is more efficient than using regular String objects.

**Commonly Used Methods of Java StringBuffer Class**

[View page 98 in its original layout](pages/098.jpg) · [Image 1](images/p098-0.png)

![Page 98 with original visuals](pages/098.jpg)

</details>

<details>
<summary>Page 99 · includes visual material</summary>

append() method : The append() method concatenates the given argument with this string.

insert() method : The insert() method inserts the given string with this string at the given position.

Capacity: If the capacity of a StringBuffer exceeds its current limit, the StringBuffer automatically increases its capacity to accommodate the new content. This process ensures that the StringBuffer can continue to store and modify strings without any issues.

- The default initial capacity of a StringBuffer is 16 characters, unless a custom capacity or initial string is provided.

- When the content exceeds the current capacity, StringBuffer allocates a new internal storage

**array with increased capacity.**

- Formula used for capacity calculation: New Capacity = (Current Capacity \* 2) + 2

[View page 99 in its original layout](pages/099.jpg) · [Image 1](images/p099-0.png) · [Image 2](images/p099-1.png) · [Image 3](images/p099-2.png)

![Page 99 with original visuals](pages/099.jpg)

</details>

<details>
<summary>Page 100</summary>

Please make sure to try all the methods with examples at home and practice them.

**Industry Experience:**

- In a real-world application, StringBuffer is used to efficiently manage dynamic text updates in a user interface. For example, when a user is typing in a chat application, the application needs to frequently update the displayed text without creating new string objects each time.

**Interview Experience:**

- Interviewers often ask about StringBuffer when discussing performance optimizations in string handling. Be prepared to explain why StringBuffer is preferred over String in scenarios that involve frequent modifications, due to its mutable nature.

- When would you use StringBuffer instead of String or StringBuilder?

- What are the performance considerations when using StringBuffer?

- Why is the StringBuffer class declared as final?

- What happens if the capacity of a StringBuffer exceeds its limit?

- What is the difference between String and StringBuffer?

**Class Work:**

- Write a program to manipulate strings, focusing on methods like append(), insert(), and delete().

**Home Work:**

Create a Simple To-Do List:

- Objective: Use StringBuffer to manage a list of tasks.

Requirements:

- Add tasks to the list.

- Update a task description.

- Remove a task from the list.

Key focus: Use the append(), insert(), and delete() methods of StringBuffer.

Example Output :

To-Do List:

1. Buy groceries

2. Finish homework

3. Call the plumber

Updated List:

1. Buy groceries

2. Finish homework - Updated

3. Call the plumber

[View page 100 in its original layout](pages/100.jpg)

</details>

<details>
<summary>Page 101</summary>

**StringBuilder**

StringBuilder is a class used to create and modify strings. StringBuilder is mutable, meaning the content of the string can be changed without creating a new object. However, StringBuilder is not thread-safe which making it faster. All the methods inside StringBuilder are no synchronized.

**Key Features of StringBuilder**

**1. Mutable Strings:**

StringBuilder allows us to modify strings directly without creating new objects. This improves performance when you need to update strings frequently.

**2. Not Thread-Safe:**

Unlike StringBuffer, StringBuilder is not synchronized, which means it is not safe to use in multi-threaded programs.

**3. Performance Advantage:**

Because it does not have the overhead of synchronization, StringBuilder is faster than StringBuffer in single-threaded environments.

As we discussed in last session, StringBuilder and StringBuffer have almost the same methods because both are used to manipulate mutable strings. However, there is a key difference between the two:

**StringBuffer:**

- All its methods are synchronized, making it thread-safe.

- Suitable for use in multithreaded environments where multiple threads may access the same object.

- Synchronization makes it slightly slower than StringBuilder in single-threaded scenarios.

**StringBuilder:**

- Its methods are not synchronized, so it is not thread-safe.

- Suitable for single-threaded environments.

- Faster than StringBuffer in non-concurrent scenarios due to the lack of synchronization overhead.

**Note: Interviewers often ask about the differences between StringBuffer and StringBuilder. So be**

prepared.

[View page 101 in its original layout](pages/101.jpg)

</details>

<details>
<summary>Page 102 · includes visual material</summary>

**Industry Experience:**

Let’s go through some the real-time use case of the StringBuilder.

Building Dynamic SQL Queries: Creating dynamic SQL queries based on user input or conditions:

**\`**

Real-Time Web or App Responses: When dynamically constructing responses for APIs or web pages:

**Interview Experience:**

- Explain the difference between StringBuilder and StringBuffer?

- Why is StringBuilder preferred in scenarios where multiple string manipulations are required?

- In a multi-threaded environment, would you use StringBuilder? Why or why not?

- When would you use StringBuilder in a real-time project?

- What is the default capacity of StringBuilder when it is initialized?

- What happens when the length of the string exceeds the current capacity in StringBuilder?

- How can you change the capacity of a StringBuilder?

[View page 102 in its original layout](pages/102.jpg) · [Image 1](images/p102-0.png) · [Image 2](images/p102-1.png)

![Page 102 with original visuals](pages/102.jpg)

</details>

<details>
<summary>Page 103</summary>

**Class Work:**

- Create a Java program using StringBuilder to construct a dynamic SQL query based on various conditions. Depending on the conditions (e.g., user filters), append appropriate parts to the query string.

**Home Work:**

Write a program that generates an SQL query dynamically based on user input. The user can input filters such as:

- Department

- Salary range

- Joining date

Construct the query as follows:

- The base query should be SELECT \* FROM employees WHERE 1=1.

- Append filters based on user input (if filters are provided).

- Print the final query.

**Example:**

- User inputs department = "IT", salary = 50000, and joining date = "2020-01-01".

- The final query should look like this:

**SELECT \* FROM employees WHERE 1=1 AND department = 'IT' AND salary &gt; 50000 AND**

**joining\_date &gt;= '2020-01-01'**

[View page 103 in its original layout](pages/103.jpg)

</details>

<a id="src10"></a>

### PDF 104–115 · Encapsulation and construction

[Study chapter](#ch10) · [Study map](#start)

<details>
<summary>Page 104 · includes visual material</summary>

**Core Java Week - 5**

[View page 104 in its original layout](pages/104.jpg) · [Image 1](images/p104-0.jpeg)

![Page 104 with original visuals](pages/104.jpg)

</details>

<details>
<summary>Page 105</summary>

**Java OOPs Encapsulation**

Java OOPs (Object-Oriented Programming) is a way of writing programs using objects. It helps organize code better and makes it easier to reuse and maintain.

Java follows Object-Oriented Programming (OOP) principles, which help in structuring code in a modular, reusable, and maintainable way. It allows developers to model real-world entities in the form of objects.

Let’s discuss the four pillars of OOPs, with real world example.

**1. Encapsulation – Data Hiding &amp; Security**

Encapsulation means wrapping the data (variables) and code (methods) together into a single unit, called a class. The data inside the class is private, and only specific methods (getters/setters) can access it.

- Encapsulation means keeping the data (variables) inside a class hidden from other classes. This data can only be accessed using methods within the same class.

- Hidden means? - Make the data(variable) private so it would not be visible outside class.

- To achieve encapsulation, we declare class variables as private and provide public methods (getters and setters) to read and modify the values safely.

- We often use "encapsulation" and "data hiding" interchangeably because both involve restricting direct access to data.

Let’s understand “Encapsulation” with real world example.

**Think of a bank account:**

- You can deposit or withdraw money through an ATM or banking app or Gpay etc.

- But you cannot directly change the balance (you can’t just write INR 1,00,000 in your account!).

- The bank provides controlled access using secure methods (e.g., withdrawal limit, PIN authentication etc).

This is exactly what Encapsulation does in Java:

**data (balance) is hidden, and only specific operations (deposit, withdraw) are allowed.**

Funny Story: Imagine a boyfriend who is super protective about his phone. He never lets his girlfriend see what is inside, but he allows her to use it for calls, music, and maps.

- His phone (private data) is locked – no one can access it directly.

- She can only use public apps like the camera or music (controlled access).

- He has a PIN code for extra security, and only he knows it (private method).

**This is Encapsulation – hiding the sensitive details (phone contents) while allowing controlled**

**access (public apps).**

[View page 105 in its original layout](pages/105.jpg)

</details>

<details>
<summary>Page 106 · includes visual material</summary>

**Explanation:**

- The balance variable is private, so no one can modify it directly.

- Instead, we use getter (getBalance()) to access it securely.

- The deposit() and withdraw() methods control access, ensuring valid operations.

- This ensures data integrity and security, similar to how banks restrict direct account balance modifications.

[View page 106 in its original layout](pages/106.jpg) · [Image 1](images/p106-0.png) · [Image 2](images/p106-1.png)

![Page 106 with original visuals](pages/106.jpg)

</details>

<details>
<summary>Page 107 · includes visual material</summary>

Let’s take one more example.

The ATM lets you deposit and withdraw money, but it keeps important information like your balance and PIN private and secure. You can only access this information through specific actions (methods) provided by the ATM, ensuring that everything stays safe.

**Explanation:**

**Private Variables (Data)**

- balance: The current balance in the ATM account is a private variable. This means that it cannot be accessed directly from outside the class. Only methods inside the class can modify or access it. This ensures that the balance is protected and only modified via the ATM’s methods.

- pin: The PIN for the ATM is also private. This prevents unauthorized access. The user can't see or change the PIN directly. It is only checked inside the class during authentication.

[View page 107 in its original layout](pages/107.jpg) · [Image 1](images/p107-0.png) · [Image 2](images/p107-1.png)

![Page 107 with original visuals](pages/107.jpg)

</details>

<details>
<summary>Page 108</summary>

**Public Methods:**

- withdraw(double amount, String enteredPin) : This method allows the user to withdraw money from the ATM, but only if the following conditions are met:

- The entered PIN matches the stored PIN.

- The user has sufficient funds in their account (i.e., the amount requested is less than or equal to the available balance).

- deposit(double amount, String enteredPin) : This method allows the user to deposit money into their ATM account, but it also requires the correct PIN for authentication. After the PIN is verified, the deposit is added to the account balance.

**Encapsulation in Action:**

- The ATM encapsulates the balance and PIN to ensure that they cannot be accessed or modified directly by the user. This prevents accidental or malicious changes to the account.

- Controlled Access: The user can only interact with the ATM using the public methods (withdraw() and deposit()). They can't access or modify the balance or PIN directly, ensuring data security and integrity.

Summary: Encapsulation is a core concept in Object-Oriented Programming (OOP) that hides sensitive data and provides controlled access to it through public methods. It ensures that data is protected and only modified in a controlled manner.

**Industry Experience:**

- Banks use encapsulation in ATM software to protect customer data. Account balance and PIN are private, and users can only access them through controlled methods like withdraw() and deposit(), ensuring security

**Interview Experience:**

- What is encapsulation in Java, and why is it important?

Tip: Explain that encapsulation hides sensitive data and provides controlled access

**using getters and setters**

- How do you implement encapsulation in Java?

**Tip: Write a BankAccount class with private balance and PIN and provide public**

methods for deposit and withdrawal.

- Can you give a real-world example of encapsulation?

Tip: Use an ATM system where balance and PIN are private, and users access them only through withdraw() and deposit() methods.

[View page 108 in its original layout](pages/108.jpg)

</details>

<details>
<summary>Page 109</summary>

- How does encapsulation improve security and maintainability? Tip: It prevents unauthorized data modification, allows controlled updates, and makes code easier to maintain and scale.

**Class Work:**

- Build an ATM class where balance and PIN are private. Provide only deposit() and withdraw() methods for interaction.

**Home Work:**

- Create a BankAccount class with private balance and PIN. Add getter/setter methods for controlled access. Implement validations for security.

[View page 109 in its original layout](pages/109.jpg)

</details>

<details>
<summary>Page 110 · includes visual material</summary>

**Java Constructors**

A constructor in Java is a special method that is used to initialize objects. It is called automatically when an object of a class is created. The constructor's main purpose is to set initial values for the object's attributes.

**What are Constructors in Java?**

In Java, a Constructor is a block of codes similar to the method. It is called when an instance (Object) of the class is created. At the time of calling the constructor, memory for the object is allocated in the memory. It is a special type of method that is used to initialize the object. Every time an object is created using the new() keyword, at least one constructor is called.

Let's understand the constructor with an example.

**Explanation:**

1. Define the constructor

public Account()

{

super();

System.out.println("I'm Inside the constructor!");

}

[View page 110 in its original layout](pages/110.jpg) · [Image 1](images/p110-0.png)

![Page 110 with original visuals](pages/110.jpg)

</details>

<details>
<summary>Page 111 · includes visual material</summary>

- The constructor Account() has the same name as the class and no return type.

- super(); implicitly calls the parent class (Object) constructor.

- The constructor prints "I'm Inside the constructor!" when an object is created.

2. Constructor Invocation (How and When Constructor Code will be Executed)

- When new Account(); is executed, the constructor automatically runs.

- It initializes the object and executes the constructor body.

3. The constructor message is printed, confirming that it got executed.

Note: Even if you do not explicitly extend any class in Java, your class is still a subclass of Object. This is because every class in Java automatically inherits from the Object class by default. So, even if you don’t write extends Object, your class still has access to methods like toString(), equals(), and hashCode() from the Object class.

**How are Java Constructors Different from Methods?**

- A constructor must have the same name as the class, whereas a method can have any name.

- A constructor does not have a return type, while a method must have a return type (or void

if it returns nothing).

- A constructor is called only once when an object is created, whereas a method can be called

multiple times.

Now, let's define the syntax for invoking a constructor when creating an object or instance. Account account = new Account();

I'm Inside the constructor!

[View page 111 in its original layout](pages/111.jpg) · [Image 1](images/p111-0.png)

![Page 111 with original visuals](pages/111.jpg)

</details>

<details>
<summary>Page 112</summary>

- We are creating the new object for Account class

- When new Account(); is executed, the constructor Account() is called automatically.

- Code inside the constructor’s body will get executed.

Let's dive deeper and explore how a constructor works internally.

- If you don’t write a constructor, the compiler automatically provides a default constructor

with an implicit super() call.

- The first line of a constructor must call super() (superclass constructor) or this() (another

constructor in the same class).

- If you don’t explicitly write super(), the compiler automatically adds a no-argument super()

at the beginning.

- The superclass constructor must be called to ensure the proper creation of an object.

**Why Do We Need Constructors?**

Let’s take an example of Account class.

- In the Account class, an account should have details like account number, holder name, and

balance. When we create an account object, can it exist without any values? Answer is No.

- Constructors help us by automatically setting initial values when an object is created.

Without a constructor, the object would exist but values will not get initialize for the

variables/attributes.

- If we do not define a constructor, Java adds a default one to ensure the object is properly

created. This makes sure every account starts with some initial setup instead of empty

values.

- A default constructor is a constructor that takes no parameters and is either explicitly

defined by the developer or automatically provided by Java compiler if no constructor is

written by developer.

**When is a Java Constructor Called?**

- When object is created using the new keyword, a constructor is automatically called.

[View page 112 in its original layout](pages/112.jpg)

</details>

<details>
<summary>Page 113 · includes visual material</summary>

**Rules for Writing Constructors**

- A constructor must have the same name as the class.

- A constructor cannot be abstract, final, static, or synchronized.

- Access modifiers (public, private, protected, or default) can be used to control which classes

can call the constructor.

**Constructor Chaining**

**What is Constructor Chaining?**

- It is the process of calling one constructor from another.

- Used to reuse code and reduce redundancy.

- Can happen within the same class or between parent and child classes

**Types of Constructor Chaining**

**1. Within the Same Class (this can be done using this())**

- Calls another constructor in the same class.

- Must be the first statement in the constructor.

Let’s understand this with an example.

When creating a database connection, we might need default values or custom values. Instead of

writing duplicate code, we use constructor chaining (this()).

[View page 113 in its original layout](pages/113.jpg) · [Image 1](images/p113-0.png)

![Page 113 with original visuals](pages/113.jpg)

</details>

<details>
<summary>Page 114 · includes visual material</summary>

- The default constructor (Database()) calls another constructor using this().

- The parameterized constructor initializes values and calls connect().

- This helps avoid repeating code and makes object creation flexible.

**2. Between Parent &amp; Child Class (super())**

- Calls the parent class constructor from the child class.

- Ensures base class initialization before subclass logic.

- Must be the first statement in the child class constructor.

Let’s understand this with an example

A Manager is also an Employee, but with additional responsibilities. Instead of rewriting common

code, we use super() to call the Employee constructor from the Manager constructor.

- The Employee constructor initializes the name.

- The Manager constructor calls super(name), so the Employee constructor runs first.

- This avoids duplicate code and ensures the parent class is properly initialized.

[View page 114 in its original layout](pages/114.jpg) · [Image 1](images/p114-0.png)

![Page 114 with original visuals](pages/114.jpg)

</details>

<details>
<summary>Page 115</summary>

**Industry Experience:**

- In real-world applications, constructors are used to initialize objects with necessary

configurations.

- Example: In a banking application, an Account object can be initialized with default values or

user-specific details.

**Interview Experience:**

- What is a constructor in Java?

- Can a constructor be static?

- What is constructor chaining?

- Difference between constructor and method?

- Can a constructor be private?

- What happens if you don't define a constructor in a class?

- Can a constructor call another constructor in the same class?

- Can a constructor throw an exception?

- Can we call a constructor explicitly using an object?

- What is the order of execution in constructor chaining?

- What happens if a constructor in a subclass does not explicitly call super()?

- What is the role of constructors in the Singleton design pattern?

**Class Work:**

- Create a Company class with a constructor that initializes the company name. Create an

Employee class that inherits from Company and uses super() to initialize the company name

and also stores employee details.

**Home Work:**

- Create a Bank class with a constructor that initializes the bank name. Create a Customer class

that inherits from Bank and uses super() to pass the bank name while adding customer

details.

[View page 115 in its original layout](pages/115.jpg)

</details>

<a id="src11"></a>

### PDF 116–128 · Inheritance and abstraction

[Study chapter](#ch11) · [Study map](#start)

<details>
<summary>Page 116</summary>

**Inheritance**

Inheritance is a key concept in Object-Oriented Programming (OOP). Inheritance allows one class to use the properties (fields) and behaviors (methods) of another class.

In simple terms, inheritance helps us to create new classes based on existing ones, so we do not have to write the same code again. The new class can use the features of the existing class and also add its own new features.

**Why Do We Need Inheritance in Java?**

1. Code Reusability – Instead of writing the same code again, child classes can reuse the methods and fields of the parent class. We (developers) can reuse the code from one class in another class using inheritance. This helps avoid code duplication and makes the program more efficient and easier to maintain.

2. Method Overriding – It allows subclasses to provide a specific implementation of a method already defined in the parent class, enabling runtime polymorphism. This means, using inheritance, we can modify or extend the functionality of the parent class in the child class.

3. Abstraction – It helps hide unnecessary details and show only the essential functionality to the user.

**In short, inheritance makes code more reusable, maintainable, and flexible.**

**Terms used Inheritance**

- Super Class (Parent Class): The class whose properties and methods are inherited by another class.

- Sub Class (Child Class): The class that inherits from a parent class and can add its own fields and methods.

**How to Implement/Achieve Inheritance?**

The extends keyword is used for inheritance.

extends

- Account.java – This is the parent (super) class that have common fields and methods for all accounts.

- SavingAccount.java – This is the child (sub) class that inherits from Account.java using the extends keyword. This means SavingAccount can use the fields and methods of Account while also adding its own features(Functionalities) Account.java

SavingAccount.java

[View page 116 in its original layout](pages/116.jpg)

</details>

<details>
<summary>Page 117 · includes visual material</summary>

Here, extends is used to create an inheritance relationship between SavingAccount and Account.

**Understanding Inheritance with an Example**

Let us understand inheritance in Java with a real-world example of a bank account system. class Parent { //methods and fields }

class Child extends Parent

{

//methods and fields of Child Class

// Methods and fields of Parents class will be also available as well. This is due to inheritance.

}

[View page 117 in its original layout](pages/117.jpg) · [Image 1](images/p117-0.png) · [Image 2](images/p117-1.png)

![Page 117 with original visuals](pages/117.jpg)

</details>

<details>
<summary>Page 118 · includes visual material</summary>

**Explanation:**

- Account.java (Parent Class): This represents a general bank account. It has a balance variable and a method showBalance() to display the account balance.

- SavingAccount.java (Child Class): This is a specialized account that inherits from Account using the extends keyword. It adds an interestRate and a method calculateInterest() to compute interest on the balance.

- super(balance); is used to call the parent class constructor and initialize the balance.

- In the main method, we create a SavingAccount object, display the balance (inherited method), and calculate interest (child class method).

This example shows how inheritance helps reuse code (We are reusing the showBalance() method of parent class inside our class) and allows the child class to extend the functionality of the parent class.

Types of Inheritance: Below are the different types of inheritance which are supported by Java.

- Single Inheritance

- Multilevel Inheritance

- Hierarchical Inheritance

- Multiple Inheritance

- Hybrid Inheritance

1. Single Inheritance: In single inheritance, a subclass (Child) is derived from a single superclass (Parent). It inherits the properties and behaviours of its parent class, allowing code reuse. This is also known as simple inheritance. In the figure below, Account is the parent class, and SavingAccount is the child class, which inherits all the features of Account.

[View page 118 in its original layout](pages/118.jpg) · [Image 1](images/p118-0.png)

![Page 118 with original visuals](pages/118.jpg)

</details>

<details>
<summary>Page 119 · includes visual material</summary>

2. Multilevel Inheritance:  In Multilevel Inheritance, a child class inherits from a parent class, and that child class also acts as a parent class for another child class. In the below example, class Account serves as a parent class for class SavingAccount, which in turn serves as a parent class for class PremiumSavingAccount.

Code example of multi-level inheritance.

[View page 119 in its original layout](pages/119.jpg) · [Image 1](images/p119-0.png) · [Image 2](images/p119-1.png)

![Page 119 with original visuals](pages/119.jpg)

</details>

<details>
<summary>Page 120 · includes visual material</summary>

3. Hierarchical Inheritance: In Hierarchical Inheritance, a single parent class is inherited by multiple child classes.

**4. Multiple Inheritance (Through Interfaces): In Multiple Inheritance, a class can**

inherit features from multiple parent classes. However, Java does not support multiple inheritance with classes to avoid ambiguity. Instead, Java achieves multiple inheritance through interfaces.

**Why Java Does Not Support Multiple Inheritance?**

From the above picture (multiple inheritance), If two Account and SavingAccount classes have the same method and a child class (PremiumAccount) inherits from both, Java would not know which method to call.

For Example: If Account and SavingAccount both have showBalance() method, and PremiumAccount inherits both, calling showBalance() would be ambiguous.

The diamond problem occurs in multiple inheritance when a class inherits from two parent classes that have the same method, creating ambiguity. Java avoids this issue by disallowing multiple inheritance with classes but allows multiple inheritance through interfaces.

[View page 120 in its original layout](pages/120.jpg) · [Image 1](images/p120-0.png) · [Image 2](images/p120-1.png) · [Image 3](images/p120-2.png)

![Page 120 with original visuals](pages/120.jpg)

</details>

<details>
<summary>Page 121 · includes visual material</summary>

**Diamond Problem in Java 8 (Using Interfaces with showBalance())**

Java 8 introduced default methods in interfaces, which can lead to a similar issue.

Java requires the child class (PremiumAccount) to override the conflicting method and explicitly define which one to use.

- Java avoids the diamond problem by disallowing multiple inheritance with classes.

- Java allows multiple inheritance via interfaces, but it requires the child class to resolve conflicts explicitly.

- The diamond problem still exists in interfaces, but Java handles it by enforcing explicit method resolution.

[View page 121 in its original layout](pages/121.jpg) · [Image 1](images/p121-0.png)

![Page 121 with original visuals](pages/121.jpg)

</details>

<details>
<summary>Page 122</summary>

**If we are using inheritance, what can be done in a child class?**

**1. Use Inherited Fields Directly – The child class can access fields from the parent class.**

2. Add New Fields – The child class can declare its own fields that are not present in the parent class.

3. Use Inherited Methods Directly – The child class can call methods from the parent class without modification.

4. Override Methods – The child class can provide a new implementation for a method from

**the parent class.**

5. Hide Static Methods – A static method in the child class with the same signature as one in the parent class hides the parent method.

6. Add New Methods – The child class can define additional methods that are not in the parent class.

7. Call Parent Class Constructor – The child class constructor can invoke the superclass constructor, either implicitly or using super ().

**Advantages of Inheritance in Java**

1. Code Reusability – Inheritance helps reuse existing code, reducing duplication. The subclass inherits properties and methods from the superclass.

2. Abstraction – Enables the creation of abstract classes that define a common structure for related classes, improving maintainability and extensibility.

3. Class Hierarchy – Establishes a structured relationship between classes, making it easier to model real-world entities.

4. Polymorphism – Allows objects to take multiple forms. Subclasses can override superclass methods to modify behaviour as needed.

**Industry Experience:**

- Inheritance is widely used in enterprise applications for code reuse and maintainability.

**Example: Banking System**

- Account (Parent class)

- SavingAccount and CurrentAccount (Child classes inheriting common functionality like showBalance()).

[View page 122 in its original layout](pages/122.jpg)

</details>

<details>
<summary>Page 123</summary>

**Interview Experience:**

- What is inheritance, and why do we need it?

- How does method override work?

- Why is multiple inheritance not supported in Java?

- Difference between method overriding and method hiding.

- Can we override a private method? Why or why not?

- Can we override a static method in Java?

- Can a subclass access private members of the parent class? If not, how can it use them?

- What happens if a parent and child class have the same variable name? How can we access both?

- Implement Employee class and inherit it into Manager and Developer, overriding a

**calculateSalary() method.**

**Class Work:**

- Create a User parent class with name and email fields, and inherit it in AdminUser and

**CustomerUser.**

- Explore access modifiers and how they impact inheritance.

**Home Work:**

- E-commerce System:

- Create a Product parent class with fields like name and price.

- Inherit ElectronicsProduct and ClothingProduct, overriding a applyDiscount() method.

- Company Hierarchy:

- Employee → SoftwareEngineer → SeniorSoftwareEngineer (Multi-level Inheritance).

- Hierarchical Inheritance:

- Vehicle as a parent class, with Car and Bike as child classes implementing their own fuelType().

[View page 123 in its original layout](pages/123.jpg)

</details>

<details>
<summary>Page 124 · includes visual material</summary>

**Abstract**

**An abstract class is a special type of class that cannot be directly used to create objects. Instead, it**

acts as a blueprint for other classes. Some methods in an abstract class do not have a body (implementation), meaning the child class must define them.

A class that is declared with the abstract keyword is known as an abstract class in Java. We cannot create an object of Abstract class.

**Key Points:**

- Declared using the abstract keyword.

- Can have both abstract methods (without a body) and regular methods (with a body).

- Helps in code reusability and provides a structure for related classes.

**Declaring an Abstract Class**

Let us take an example of a Bank Account system where we define an abstract class Account and implement different types of accounts like SavingAccount and CurrentAccount.

**Defining the Abstract Class (Account)**

**Account (Abstract Class)**

- This is the parent class that defines the common behaviour of all accounts.

- It has a balance variable and a showBalance() method.

- It has an abstract method calculateInterest(), which must be implemented by subclasses.

- Cannot create an object of this class directly.

[View page 124 in its original layout](pages/124.jpg) · [Image 1](images/p124-0.png)

![Page 124 with original visuals](pages/124.jpg)

</details>

<details>
<summary>Page 125 · includes visual material</summary>

**Creating Subclasses (SavingAccount &amp; CurrentAccount)**

**SavingAccount (Child Class - Extends Account)**

- Inherits from Account and adds an interest rate.

- Implements the calculateInterest() method to add interest to the balance.

**CurrentAccount (Child Class - Extends Account)**

- Inherits from Account.

- Implements calculateInterest() but does not add interest, since current accounts usually don't have interest.

**Using the Abstract Class in main()**

[View page 125 in its original layout](pages/125.jpg) · [Image 1](images/p125-0.png) · [Image 2](images/p125-1.png)

![Page 125 with original visuals](pages/125.jpg)

</details>

<details>
<summary>Page 126</summary>

**Key Features of Abstract Classes**

- Abstract Methods: Can contain methods without a body, which must be implemented by subclasses.

- Concrete Methods: Can also include methods with a body, which subclasses inherit directly.

- Cannot Be Instantiated: Abstract classes cannot be used to create objects; they serve as blueprints for subclasses.

- Can Have Constructors: Abstract classes can define constructors, which are called when a subclass object is created to initialize common properties.

**Points to Remember**

- An abstract class must be declared using the abstract keyword.

- It can contain both abstract (without a body) and non-abstract (with a body) methods.

- Cannot be instantiated (you cannot create objects of an abstract class).

- It can have constructors and static methods.

- It can have final methods, preventing subclasses from modifying them.

**Abstraction**

Abstraction in Java is the concept of hiding implementation details and exposing only the required functionality to the user. This allows users to focus on what an object does rather than how it works, making the system simpler and more efficient. The unnecessary details or complexities are not displayed to the user.

**Here are a few real-world examples of abstraction:**

ATM Machine – When using an ATM, you can withdraw cash, check your balance, or transfer money by simply pressing buttons. You don’t need to know the internal workings of the banking system or how transactions are processed in the backend.

Car Driving – When you drive a car, you use the steering wheel, accelerator, and brakes without knowing the internal mechanics of the engine, fuel injection, or braking system. The complexity is hidden from the user.

Mobile Phone – A smartphone allows you to make calls, send messages, and browse the internet without knowing the underlying operating system's working or hardware interactions.

[View page 126 in its original layout](pages/126.jpg)

</details>

<details>
<summary>Page 127 · includes visual material</summary>

**Hiding Implementation (Using Abstraction)**

**Here is where abstraction works:**

- The user only knows about Bank (which defines loanInterestRate()).

- The actual logic is inside HDFC, but the user doesn't need to worry about it when using Bank.

- If you use HDFC directly, you do see the logic.

- But if you work with Bank (abstract class), you only care about what it does, not how it's implemented.

- Abstraction hides unnecessary complexity at the top level and exposes only essential details.

**When to Use Abstract Classes and Abstract Methods?**

Abstract classes and methods are used when we need to define a common structure for a group of related classes without providing full implementations for all methods. A superclass can serve as a general blueprint, ensuring consistency while allowing subclasses to define their own specific behaviour.

[View page 127 in its original layout](pages/127.jpg) · [Image 1](images/p127-0.png)

![Page 127 with original visuals](pages/127.jpg)

</details>

<details>
<summary>Page 128</summary>

**Industry Experience:**

- In large-scale applications, abstraction is used to design modular and maintainable systems.

- Example: In a banking system, different types of accounts (Savings, Current, Loan) implement common behaviors through abstract classes.

- Abstract classes help define core functionalities while allowing flexibility in implementation.

**Interview Experience:**

- What is abstraction in Java? How is it implemented?

- What is an abstract class? How is it different from an interface?

- Can an abstract class have a constructor? If yes, what is its purpose?

- Can we create an object of an abstract class? Why or why not?

- What happens if an abstract class has all concrete (non-abstract) methods?

- Can an abstract class be declared as final? Why or why not?

- Can an abstract class have a main() method? If yes, can it be executed?

- Can an abstract class implement an interface? If yes, what happens if the interface has unimplemented methods?

- What happens if an abstract class does not have any abstract methods?

- Can an abstract class be private or static? Why or why not?

- If a class extends an abstract class but does not implement its abstract methods, what will happen?

- Can an abstract class have a static method? Why or why not?

- Can an abstract method be final, static, or private? Why?

- What is the difference between 100% abstraction and partial abstraction in Java?

- If a method is marked as abstract, can it have a method body?

- Suppose you are designing a payment gateway system. How would you use abstraction to define different payment methods like CreditCardPayment, UPIPayment, and NetBankingPayment?

- If you need to enforce a method in multiple unrelated classes, would you use an abstract class or an interface? Why?

**Class Work:**

- Implement an abstract class Vehicle with an abstract method startEngine() and create subclasses like Car and Bike that provide their own implementations.

**Home Work:**

- Create an abstract class BankAccount with an abstract method calculateInterest().

- Implement SavingAccount and FixedDepositAccount classes that provide different interest calculation logic.

[View page 128 in its original layout](pages/128.jpg)

</details>

<a id="src12"></a>

### PDF 129–140 · Overloading and dynamic dispatch

[Study chapter](#ch12) · [Study map](#start)

<details>
<summary>Page 129 · includes visual material</summary>

**Polymorphism**

Polymorphism means “many forms” OR “many behaviour” In Java, it allows the same method to behave differently based on the object calling it. This is a key feature of Object-Oriented Programming, making code more flexible and reusable (You can reuse the super class code inside your class).

**Real-life example of Polymorphism in Java:**

A person can have multiple roles in different situations. For example, the same person can be a Student in college, a Boyfriend in a relationship, and an Employee at work. In each role, their behaviour changes based on the situation (Here situation is: College, Relationship, Work).

Similarly, in Java, polymorphism allows the same object or method to behave differently depending on the context. (Actual Object Type).

How Polymorphism Works Internally? → If you understand this, that means you understand the polymorphism perfectly.

[View page 129 in its original layout](pages/129.jpg) · [Image 1](images/p129-0.png)

![Page 129 with original visuals](pages/129.jpg)

</details>

<details>
<summary>Page 130</summary>

**1. Compile-time Check (Method Binding)**

- At compile time, the compiler checks whether the method (showRole()) exists in the Person class (the reference type).

- If the method does not exist in Person, a compilation error occurs.

**2. Runtime Execution (Dynamic Method Dispatch)**

- At runtime, Java determines the actual object (Student, Boyfriend ) and calls the overridden method of that object.

- This is known as dynamic method dispatch (method overriding in runtime polymorphism).

This is runtime polymorphism in Java, where the method behaviour is determined dynamically based on the actual object.

**Key Points about Polymorphism in Java (Need to Remember):**

Method Resolution at Compile Time – The compiler ensures the method exists in the reference type (Person). Method Execution at Runtime – The actual method called depends on the object (Student, Boyfriend).

Increases Flexibility – The same reference can point to different objects, allowing easy extensibility.

**Types of Java Polymorphism**

In Java, polymorphism is mainly divided into two types:

**1. Compile-time Polymorphism (Method Overloading)**

**2. Runtime Polymorphism (Method Overriding)**

**Compile-time Polymorphism (Method Overloading) / Static Polymorphism**

- Achieved by defining multiple methods with the same name but different parameters (Order of Param, Type of Param, Number of Param). Method overloading happens with in a class. This means having multiple versions of method with the same name.

void doRegistration(String aadhar)

void doRegistration(String mobile, int otp) → Number of param (2 prams, String and Int)

void doRegistration(String name, String email) → Type of param ( String, String)

void doRegistration(int otp, String mobile) → order of param(int, String)

- Method resolution happens at compile time.

- Improves code readability and reusability.

[View page 130 in its original layout](pages/130.jpg)

</details>

<details>
<summary>Page 131 · includes visual material</summary>

Let’s understand this with an example.

**Explanation: (Also read the comments in the code)**

- Method Overloading allows multiple methods with the same name but different parameters.

- Java determines which method to call at compile time based on the arguments passed.

- Overloading is done by:

- Changing the number of parameters (String mobile, int otp)

- Changing the type of parameters (String name, String email)

- Changing the order of parameters (int otp, String mobile)

[View page 131 in its original layout](pages/131.jpg) · [Image 1](images/p131-0.png)

![Page 131 with original visuals](pages/131.jpg)

</details>

<details>
<summary>Page 132 · includes visual material</summary>

**Runtime Polymorphism (Dynamic Method Dispatch/Binding)**

Runtime Polymorphism, also known as Dynamic Method Dispatch (Binding), is a process where the

**call to an overridden method is resolved at runtime based on the actual object. This is achieved**

through method overriding. Inheritance is must for the runtime polymorphism.

Let’s understand the “Runtime Polymorphism” using Payment System Example

**In below example, we implement Runtime Polymorphism (Dynamic Method Dispatch) using a**

Payment System. The Payment class (parent) has a method processPayment(), which is overridden by its child classes UPIPayment and CCPay.

**How Runtime Polymorphism Works Here?**

**Method Overriding:**

- The processPayment() method in the Payment (parent) class is overridden by UPIPayment and CCPay (child classes).

**Dynamic Method Dispatch/Binding (Runtime Resolution):**

[View page 132 in its original layout](pages/132.jpg) · [Image 1](images/p132-0.png)

![Page 132 with original visuals](pages/132.jpg)

</details>

<details>
<summary>Page 133</summary>

- The Payment class reference (payment) is used to point to different child class objects (UPIPayment and CCPay).

- At compile time, Java checks that processPayment() exists in Payment.

- At runtime, the method that gets executed is based on the actual object (UPIPayment or

**CCPay).**

**This real-world example of a Payment System demonstrates how Runtime Polymorphism makes the**

**code more flexible and scalable.**

**Features of Runtime Polymorphism:**

Method Resolution at Runtime – The actual method to be executed is determined at runtime. Method Overriding is Used – Child classes override the method from the parent class. Achieved Using Inheritance &amp; Upcasting – Parent class reference holds child class objects. Enhances Flexibility – Allows new payment methods (e.g., NetBanking, Wallets) to be added without modifying existing code.

**Advantages of Polymorphism:**

Code Reusability – Allows different classes to be treated as a common type, reducing duplicate code. Better Readability &amp; Maintenance – Less code to write and manage, making it easier to understand. Dynamic Method Selection – Calls the correct method at runtime based on the actual object. Flexibility – Enables writing generic code that works with multiple object types.

**Disadvantages of Polymorphism:**

Complexity – Understanding object behaviour can be tricky in large codebases. Performance Overhead – Runtime method selection may add extra processing time.

**Industry Experience:**

**Compile-Time Polymorphism (Method Overloading) – Payment Processing System**

**Example: Payment Gateway APIs**

A payment service provides multiple ways to process payments:

- processPayment(String cardNumber) → Pay using a credit card.

- processPayment(String upiId, double amount) → Pay using UPI.

- processPayment(String walletId, int otp, double amount) → Pay using a wallet.

Industry Use Case: Allows a single payment service to handle different payment methods efficiently without creating separate method names.

[View page 133 in its original layout](pages/133.jpg)

</details>

<details>
<summary>Page 134</summary>

**Runtime Polymorphism (Method Overriding) – Payment &amp; Logging System**

**Example 1: Payment Processing (UPI &amp; Credit Card Payment)**

A base class Payment has a method processPayment(), which is overridden by:

- UPIPayment.processPayment() → Handles UPI transactions.

- CCPay.processPayment() → Handles credit card transactions.

Industry Use Case: The actual method executed depends on the payment type selected at runtime, ensuring flexibility and easy future expansion.

**Example 2: Logging System (Console, File, Database Logging)**

A base class Logger has a method log(), overridden by:

- ConsoleLogger.log() → Logs messages to the console.

- FileLogger.log() → Writes logs to a file.

- DatabaseLogger.log() → Stores logs in a database.

Industry Use Case: Enables businesses to switch logging mechanisms dynamically based on requirements without modifying core logic.

**Interview Experience:**

1. What is polymorphism in Java?

2. What are the types of polymorphism in Java?

3. How is compile-time polymorphism achieved in Java?

4. How is runtime polymorphism achieved in Java?

5. What is the difference between method overloading and method overriding?

6. Can we overload a method by changing only the return type?

7. Can we overload a static method in Java?

8. Can we overload the main() method in Java?

9. What happens if two overloaded methods have the same number of parameters but different data types?

10. What is constructor overloading? Provide an example.

11. What are the rules for method overriding in Java?

12. Can a static method be overridden? Why or why not?

13. What is the role of the super keyword in method overriding?

14. What happens when a parent class reference points to a child class object?

15. What is covariant return type in method overriding?

[View page 134 in its original layout](pages/134.jpg)

</details>

<details>
<summary>Page 135</summary>

**Class Work:**

- Implement a payment system where users can pay using a credit card, UPI, or wallet by overloading the processPayment method.

- Create a Payment class with processPayment method, overridden by UPIPayment and CCPay, executing dynamically at runtime.

**Home Work:**

- Create a booking system where users can book a ticket using name, name + email, or name + phone number using method overloading.

- Design a Notification system where a parent class Notification has a send() method, overridden by EmailNotification and SMSNotification, executing based on the actual object at runtime.

[View page 135 in its original layout](pages/135.jpg)

</details>

<details>
<summary>Page 136 · includes visual material</summary>

**Method Overloading**

Method Overloading allows multiple methods to have the same name but differ in the number of

**parameters, the order of parameters, or the type of parameters.**

It is also known as Compile-time Polymorphism, Static Polymorphism, or Early Binding. When resolving overloaded methods, Java prioritizes the most specific (child) argument over the parent argument.

**Why Method Overloading Required?**

**Improves Code Readability &amp; Maintainability**

- Instead of using different method names for similar operations, we can use a single, meaningful method name with different parameters.

- This makes the code easier to understand, maintain, and debug.

**Eliminates the Need for Multiple Method Names**

- Without overloading, every method performing a similar task would need a different name.

- This leads to inconsistent naming and confusion for developers.

**Enhances Code Reusability**

- A single method name can be reused for different types and numbers of arguments.

- This avoids duplicate code, reducing redundancy and making updates easier.

**Achieves Compile-Time Polymorphism (Static Binding)**

- The correct method is determined at compile-time based on the arguments passed.

- This improves performance compared to runtime decisions.

Let’s understand method overloading with an example.

[View page 136 in its original layout](pages/136.jpg) · [Image 1](images/p136-0.png)

![Page 136 with original visuals](pages/136.jpg)

</details>

<details>
<summary>Page 137 · includes visual material</summary>

**Explanation**

- Same method name (processPayment) is used multiple times.

- Different parameter types, number, and order allow Java to differentiate between methods.

- Compile-time Polymorphism: Java decides which method to call during compilation based on the arguments passed.

**Different Ways of Method Overloading in Java**

- Changing the Number of Parameters.

- Changing Data Types of the Arguments.

- Changing the Order of the Parameters of Methods

Let’s understand it with code example.

**What Happens If No Exact Match is Found for Arguments?**

If a method with the exact parameters is not available, the compiler follows these steps to find the closest match:

Convert to a Bigger Type (Same Family)

- If the exact data type is missing, Java tries to convert the argument to a larger type within the same category (e.g., int → long).

Convert to a Different Family (Wider Type)

[View page 137 in its original layout](pages/137.jpg) · [Image 1](images/p137-0.png)

![Page 137 with original visuals](pages/137.jpg)

</details>

<details>
<summary>Page 138 · includes visual material</summary>

- If no match is found in the same family, Java looks for a method with a broader type (e.g., int → float).

Example: If a method expects long, but only int is given, Java will convert int to long. If no long method is found, it may try float.

**Method Overriding**

Method Overriding happens when a child class provides a new version (new functionality) of a method that already exists in the parent class.

- The method in the child class must have the same name and parameters as in the parent class.

- It allows the child class to change the behaviour of the inherited method.

Let’s understand it with an example.

**Explanation:**

- processPayment() is first defined in the Payment class.

- The UPIPayment class overrides it with its own version. That mean, UPIPayment class

changed the functionality of processPayment()

- When called using a Payment reference, the child class method runs due to runtime

polymorphism.

[View page 138 in its original layout](pages/138.jpg) · [Image 1](images/p138-0.png)

![Page 138 with original visuals](pages/138.jpg)

</details>

<details>
<summary>Page 139</summary>

**Rules for Method Overriding in Java**

**Same Method Signature**

- The method in the child class must have the same name, return type, and parameters as in the parent class.

**Inheritance is Required**

- Overriding happens only in an inheritance (i.e., between a parent and a child class).

**Access Modifier Should Not be More Restrictive**

- The overridden method cannot have a more restrictive access modifier than the parent method. public → public (Allowed) public → private (Not Allowed)

**Static Methods Cannot be Overridden**

- Static methods belong to the class, not instances, so they cannot be overridden.

- If a static method is redefined in a subclass, it's called method hiding, not overriding.

**Final Methods Cannot be Overridden**

- If a method is marked as final in the parent class, it cannot be overridden in the child class.

**Constructor Cannot Be Overridden**

- Constructors cannot be inherited, so they cannot be overridden.

**Child Class Method Can Have a Covariant Return Type**

- The overridden method can return a subclass of the return type of the parent method.

**Interview Experience:**

1. What is method overloading in Java?

2. How does Java support method overloading?

3. What are the different ways to overload a method?

4. Can method overloading be done by changing the return type only? Why or why not?

5. Is it possible to overload a main() method in Java?

6. Can we overload static methods in Java? Explain.

7. Can a method be overloaded based on different return types if the parameters remain the same?

8. How does Java resolve ambiguity in method overloading?

9. What happens if no exact match is found for overloaded methods?

[View page 139 in its original layout](pages/139.jpg)

</details>

<details>
<summary>Page 140</summary>

10. What is method overriding in Java?

11. What are the rules for method overriding?

12. Can a private method be overridden in Java? Why or why not?

13. Can a final method be overridden? Explain.

14. What happens when we override a method with a different return type?

15. Can static methods be overridden? Explain the concept of method hiding.

16. How does method overriding support runtime polymorphism?

17. What is the difference between method overloading and method overriding?

18. How does Java determine which overridden method to call at runtime?

19. What is the role of the @Override annotation in Java?

[View page 140 in its original layout](pages/140.jpg)

</details>

<a id="src13"></a>

### PDF 141–155 · Interfaces and functional contracts

[Study chapter](#ch13) · [Study map](#start)

<details>
<summary>Page 141 · includes visual material</summary>

**Core Java Week – 6**

(Interface, Types of Interfaces, Exception Handling, JDBC)

[View page 141 in its original layout](pages/141.jpg) · [Image 1](images/p141-0.png)

![Page 141 with original visuals](pages/141.jpg)

</details>

<details>
<summary>Page 142 · includes visual material</summary>

**Java Interface**

An interface in Java is like a blueprint that defines what a class should do but not how it should do it.

- It contains only abstract methods (before Java 8) and static constants.

- All variables in an interface are public, static, and final by default.

- Helps in achieving abstraction and multiple inheritance in Java.

- Promotes loose coupling (less dependency between classes).

Think of it as a contract → Any class that implements an interface must provide implementations for all its methods.

**Syntax of an Interface:**

**Let’s declare the interface and understand it in detail.**

**Explanation:**

- public interface KodewalaService → This is the interface. Classes will implement it.

- public static final String COMPANY = "KodewalaPay";

- A constant (final means value cannot change).

- static means it belongs to the interface itself, not individual objects.

- public makes it accessible from anywhere.

- public abstract void provideService();

- This is a method without a body.

- Any class that implements this interface must define how it works.

**Interface &lt;Name Of The Interface&gt; {**

**// declare constant fields**

**// declare methods that abstract( by default)**

}

[View page 142 in its original layout](pages/142.jpg) · [Image 1](images/p142-0.png)

![Page 142 with original visuals](pages/142.jpg)

</details>

<details>
<summary>Page 143 · includes visual material</summary>

**Point to Note:**

- Use the interface keyword to declare an interface.

- An interface provides 100% abstraction (only method declarations, no implementations).

- All methods in an interface are public and abstract by default.

- All fields are public, static, and final (constants).

- A class uses the implements keyword to follow the interface and must provide implementations for all its methods.

**Why Use Interfaces?**

- Ensures Consistency → All classes following an interface, must have the same methods.

- Supports Multiple Inheritance → A class can implement multiple interfaces, avoiding Java's single inheritance rule.

- Loose Coupling → Classes depend on the interface, not on specific implementations, making code flexible.

- Improves Code Organization → Helps separate what a class should do from how it does it.

- Reusable &amp; Scalable → New classes can easily implement the interface without modifying existing

**Class vs. Interface Relationship. Refer below diagram.**

- A class can extend another class (inherit features).

- A class can implement an interface (follow the rules).

- An interface can extend another interface (add more rules).

- An interface cannot implement a class (because interfaces only define behaviour, not implementation).

[View page 143 in its original layout](pages/143.jpg) · [Image 1](images/p143-0.jpeg)

![Page 143 with original visuals](pages/143.jpg)

</details>

<details>
<summary>Page 144 · includes visual material</summary>

**Difference Between Class and Interface**

**Let's explore the concept of interfaces and their implementation with a Banking System example.**

In a banking system, different types of accounts (e.g., SavingsAccount, CurrentAccount) share

**common functionalities like depositing money, withdrawing money, and checking balance.**

We can define these common behaviours in an interface and let each account type implement them in its own way.

**Interface: BankAccount**

[View page 144 in its original layout](pages/144.jpg) · [Image 1](images/p144-0.png) · [Image 2](images/p144-1.png)

![Page 144 with original visuals](pages/144.jpg)

</details>

<details>
<summary>Page 145 · includes visual material</summary>

**Implementation: Savings Account**

**Implementation: Current Account**

**Understanding Interfaces with a Banking System Example**

What is the BankAccount Interface?

An interface in Java acts as a contract that defines a set of methods that all implementing classes must follow. Instead of specifying how a method works, an interface only declares what methods should exist. In our banking system example, we use an interface named BankAccount to define basic banking operations that all bank accounts must implement.

[View page 145 in its original layout](pages/145.jpg) · [Image 1](images/p145-0.png) · [Image 2](images/p145-1.png)

![Page 145 with original visuals](pages/145.jpg)

</details>

<details>
<summary>Page 146</summary>

The BankAccount interface defines three essential methods:

- deposit(double amount): Adds money to the account.

- withdraw(double amount): Withdraws money from the account (with some rules, like minimum balance).

- checkBalance(): Returns the current balance of the account.

**The interface also defines a constant:**

- MIN\_BALANCE = 1000.00 → This means that savings accounts must maintain at least INR 1000 at all times.

**How Do Different Bank Accounts Use This Interface?**

Since every bank account must have common functionalities (deposit, withdraw, check balance), we define them once in the interface. Then, different types of bank accounts implement them in their own way.

**1. Savings Account:**

- Can store money for long-term.

- Allows depositing money anytime.

- Allows withdrawal only if the remaining balance is at least ₹1000.

**2. Current Account (for Businesses)**

- Allows both deposits and withdrawals without maintaining a minimum balance.

**Why did we use an Interface for a Banking System?**

- Code Reusability → We don’t need to write the same deposit(), withdraw(), and checkBalance() methods for every type of account. They are already defined in the BankAccount interface.

- Standardization → All accounts must follow the same structure, reducing errors.

- Scalability → We can add new types of accounts like FixedDepositAccount or LoanAccount easily by just implementing the BankAccount interface.

- Flexibility with Multiple Inheritance → A class can implement multiple interfaces, which means a bank account could follow rules from other financial entities as well (like a loan or credit system). This method keeps the code clean, reusable, and easy to manage, making it easier to expand and maintain the banking system over time.

**Multiple Inheritance in Java Using Interfaces**

In Java, multiple inheritance (inheriting from more than one class) is not allowed with classes to avoid conflicts and ambiguity. However, we can achieve multiple inheritance using interfaces.

In this approach, a class can implement multiple interfaces, allowing it to inherit behaviour from different sources without conflicts.

[View page 146 in its original layout](pages/146.jpg)

</details>

<details>
<summary>Page 147 · includes visual material</summary>

Let’s understand with an example.

**Explanation:**

- BankServices interface defines the deposit() method.

- LoanServices interface defines the applyLoan() method.

- Customer implements both, allowing a customer to deposit money and apply for a loan.

- The BankingSystem class tests this by creating a Customer object and calling both methods.

[View page 147 in its original layout](pages/147.jpg) · [Image 1](images/p147-0.jpeg) · [Image 2](images/p147-1.png)

![Page 147 with original visuals](pages/147.jpg)

</details>

<details>
<summary>Page 148</summary>

**New Features in Interfaces (JDK 8)**

In Java 8, two important features were added to interfaces:

**1. Default Methods**

- Interfaces can now have methods with a default implementation using the default keyword.

- This helps add new methods to interfaces without breaking existing implementations. This is done to achieve backward completability.

**2. Static Methods**

- Interfaces can now have static methods, which belong to the interface itself and cannot be overridden by implementing classes.

- These are useful for utility methods related to the interface and any common functionalities can be implemented. Implementing classes will be able to use the static method directly.

**New Features in Interfaces (JDK 9)**

In Java 9, private methods were introduced in interfaces to improve code reusability and maintainability.

**Private Methods in Interfaces**

- Interfaces can now have private methods to avoid code duplication inside default and static methods.

- These methods cannot be accessed by implementing classes.

**Why Private Methods in Interfaces?**

- Code Reusability – Avoids repeating the same logic in multiple default/static methods.

- Encapsulation – Keeps helper methods hidden from implementing classes.

- Improves Readability – Makes interfaces cleaner and more maintainable.

**Real-time Example: Online Payment System (Using Default, Static, and Private Methods in an**

**Interface)**

In an online payment system, different payment methods like Credit Card and UPI follow common rules but have their own implementations.

- Default Method (validateTransaction()) → Ensures transaction validation before payment.

- Static Method (checkServiceStatus()) → Checks if the payment service is active.

- Private Method (log()) → Handles internal logging (used inside default and static methods).

- Abstract Method (processPayment()) → Each payment method implements its own payment logic.

**This ensures code reusability, better organization, and maintainability in a real-world payment**

system.

[View page 148 in its original layout](pages/148.jpg)

</details>

<details>
<summary>Page 149 · includes visual material</summary>

**Points to remember about Interface**

- Interfaces cannot be instantiated, but we can create a reference of an interface pointing to an object of its implementing class.

- A class can implement multiple interfaces in Java.

- An interface can extend another interface (or multiple interfaces) using extends.

- A class implementing an interface must implement all its methods unless it's an abstract class.

- All methods in an interface are public and abstract by default (except default, static, and private methods in Java 8+).

- All fields in an interface are public, static, and final by default (constants).

[View page 149 in its original layout](pages/149.jpg) · [Image 1](images/p149-0.png)

![Page 149 with original visuals](pages/149.jpg)

</details>

<details>
<summary>Page 150</summary>

- Interfaces enable multiple inheritance in Java.

- Interfaces support loose coupling, making code flexible and maintainable.

- Instance variables cannot be declared inside interfaces (only constants allowed).

- Constructors are not allowed inside interfaces.

- The main() method is allowed inside an interface from Java 8, but it must be static.

- Static, final, and private methods are allowed from Java 8+, but instance methods (without default) are not.

**Interview Question:**

1. What is an interface in Java?

2. Can an interface have instance variables? Why or why not?

3. Can an interface have constructors? Why?

4. Can an interface be instantiated? If not, how can we use it?

5. What is the default access modifier for methods in an interface?

6. How do you implement an interface in Java?

7. Can a class implement multiple interfaces? Provide an example.

8. What happens if a class does not implement all methods of an interface?

9. Can an interface extend another interface? How?

10. Can an interface extend multiple interfaces?

11. What are default methods in an interface? Give an example.

12. Why were default methods introduced in Java 8?

13. What are static methods in an interface? How are they different from default methods?

14. What are private methods in an interface? Why are they useful?

15. Can an interface contain a main() method? If yes, how?

16. How does an interface achieve multiple inheritance in Java?

17. What happens if two interfaces have methods with the same name? How is ambiguity resolved?

18. Can an interface contain a method with a body (implementation)? When?

19. What is the difference between an abstract class and an interface?

20. When should we use an interface instead of an abstract class?

[View page 150 in its original layout](pages/150.jpg)

</details>

<details>
<summary>Page 151 · includes visual material</summary>

**Type of Interface**

In java there are 4 types of interfaces.

Normal Interface - A standard interface that can have multiple abstract methods, default methods, and static methods. Example: List, Map. This we have already discussed in previous session.

Nested Interface - An interface declared inside a class or another interface, usually for better encapsulation. Example: Map.Entry in Map. This is not used much in our day-to-day coding life.

Marker Interface - An empty interface without methods, used as a tag to provide special behaviour to implementing classes. Example: Serializable, Cloneable.

Functional Interface - An interface with exactly one abstract method, enabling lambda expressions and method references.  This is also called Single Abstract Method (SAM) Example: Runnable, Callable.

Here, we will be discussing only Functional Interface and Marker Interface.

1. Functional Interface - A functional interface in Java has only one abstract method but can have multiple default or static methods. Examples include Runnable, Callable. From Java 8, we can use lambda expressions and method references to create instances of functional interfaces.

Lambda Expression: (      () -&gt; System.out.println(...)      )

- Instead of creating a separate Runnable class, we use a lambda expression to define the run() method.

- The lambda () -&gt; System.out.println("New thread created") replaces the need for implementing the Runnable interface explicitly.

- This means that when the thread starts, it will execute the System.out.println("New thread created") statement.

**A Functional Interface is also called a Single Abstract Method (SAM) Interface. It has only one**

abstract method and allows a simpler way to write code. Java introduced functional interfaces to

**support modern programming techniques, like using lambda expressions.**

[View page 151 in its original layout](pages/151.jpg) · [Image 1](images/p151-0.png)

![Page 151 with original visuals](pages/151.jpg)

</details>

<details>
<summary>Page 152 · includes visual material</summary>

**@FunctionalInterface Annotation**

The @FunctionalInterface annotation ensures that an interface has only one abstract method. If more than one abstract method is present, the compiler gives an error:

**"Unexpected @FunctionalInterface annotation."**

However, using this annotation is optional - An interface is still a functional interface even without it. It simply helps catch mistakes at compile time.

Let’s define a Functional Interface with @FunctionalInterface Annotation

Defined using @FunctionalInterface to ensure only one abstract method.

Method processPayment(double amount) represents a payment operation returning true for success and false for failure.

**Defining the Functional Interface (PaymentProcessor)**

- The @FunctionalInterface annotation ensures that the interface has only one abstract method.

- The interface PaymentProcessor defines a single method, processPayment(double amount), which takes a payment amount and returns a boolean value (true for success, false for failure).

- This method represents a standard payment processing action, making it suitable for lambda expressions.

**Implementing Payment Processing in the Main Class (PaymentService)**

- The PaymentService class contains the main method, where we implement the payment processing logic.

- Instead of creating a separate class to implement PaymentProcessor, we use a lambda expression, making the code more concise and readable.

[View page 152 in its original layout](pages/152.jpg) · [Image 1](images/p152-0.png)

![Page 152 with original visuals](pages/152.jpg)

</details>

<details>
<summary>Page 153 · includes visual material</summary>

**Implementing the Functional Interface Using a Lambda Expression**

- We assign a lambda expression to PaymentProcessor, representing a credit card payment processor.

- The lambda takes a payment amount as input and prints a message indicating the payment is being processed.

**Calling the processPayment() Method**

- The lambda expression is executed by calling processPayment(250.75), passing the amount $250.75 as an argument.

**Functional Interfaces in Java Before Java 8**

Before Java 8, functional interfaces were implemented using anonymous inner classes or by creating separate implementing classes. Below is an example of how the Runnable interface was traditionally implemented before lambda expressions were introduced.

Anonymous Inner Class – Before Java 8, we had to create an anonymous inner class to implement Runnable. Overriding run() Method  - The run() method contains the logic to execute in a separate thread. Creating a Thread - A Thread object is created and started using thread.start(). More Code, Less Readability  - This approach is verbose and less readable, which was improved with lambda expressions in Java 8.

[View page 153 in its original layout](pages/153.jpg) · [Image 1](images/p153-0.png)

![Page 153 with original visuals](pages/153.jpg)

</details>

<details>
<summary>Page 154</summary>

**Built-In Functional Interfaces in Java**

Since Java 8, many existing interfaces have been converted into functional interfaces and are annotated with @FunctionalInterface. Some common examples include:

- Runnable - Contains a single method run(), used for executing threads.

- Comparable - Defines the compareTo() method for comparing objects.

- ActionListener - Has the actionPerformed() method to handle UI events.

- Callable - Contains the call() method, similar to Runnable, but can return a result.

Only One Abstract Method - A functional interface can have only one abstract method. If more than one abstract method is present, it becomes a non-functional interface.

@FunctionalInterface Annotation (Optional) - This annotation is not mandatory, but it helps the compiler enforce the functional interface rule.

Static and Default Methods Allowed - A functional interface can have any number of static and default methods without violating its definition.

Overriding Parent Methods - If an interface inherits methods from a parent class, it does not break the functional interface rule.

Built-in Functional Interfaces - Java 8 introduced many pre-defined functional interfaces in the java.util.function package to support lambda expressions and functional programming.

2. Marker Interface: A Marker Interface in Java is an interface that does not contain any methods or fields. It is used to indicate a specific behaviour or property to the Java runtime or compiler. Examples of marker interfaces include Serializable, Cloneable. These interfaces are empty but serve important purposes in Java.

**Why Do We Need Marker Interfaces in Java?**

- Marker interfaces are used to indicate a specific behaviour or capability to the JVM or compiler without defining any methods. They act as a tag to classify classes.

- They help the JVM recognize certain classes and apply special processing (e.g., Serializable for object serialization).

- They allow frameworks and APIs to check if a class has a certain property and take appropriate action.

- They were widely used before Java introduced annotations and are still relevant in many legacy systems.

[View page 154 in its original layout](pages/154.jpg)

</details>

<details>
<summary>Page 155 · includes visual material</summary>

**Explanation:**

- Serializable is a marker interface (it has no methods).

- When a class implements Serializable, it allows objects of that class to be converted into a byte stream and saved to a file.

**Interview Question:**

1. What is a functional interface in Java?

2. How many abstract methods can a functional interface have?

3. Is the @FunctionalInterface annotation mandatory?

4. Can a functional interface have static and default methods?

5. Name some built-in functional interfaces in Java 8.

6. How does lambda expression work with functional interfaces?

7. What happens if a functional interface has more than one abstract method?

8. Can a functional interface extend another interface?

9. How do method references work with functional interfaces?

10. What is the difference between Predicate, Function, Consumer, and Supplier?

11. What is a marker interface in Java?

12. Why do we need marker interfaces?

13. Can a marker interface have methods?

14. Name some examples of marker interfaces in Java.

15. How does the Serializable marker interface work?

16. Can we create a custom marker interface?

17. What is the difference between Cloneable and Serializable marker interfaces?

18. Are marker interfaces still useful after Java 8, considering annotations?

[View page 155 in its original layout](pages/155.jpg) · [Image 1](images/p155-0.png)

![Page 155 with original visuals](pages/155.jpg)

</details>

<a id="src14"></a>

### PDF 156–163 · Exceptions and recovery

[Study chapter](#ch14) · [Study map](#start)

<details>
<summary>Page 156 · includes visual material</summary>

**Exception Handling**

Exception handling helps developers manage exception that occur during program execution at

**runtime.**

**It uses followings:**

- try-catch block - to catch and handle the exception.

- finally block - to run code after try-catch, whether an exception occurs or not. This is mandatory executable block.

- throwing exceptions - to create and throw exception when needed.

- custom exceptions - to define your own exception. This is also called as User Defined Exception.

**What is Exception?**

An Exception is an unexpected situation that happens while a program is running. It stops the normal flow of code. This can happen due to following reason:

- Accessing an invalid index from an array. This throws Array Index Out Of Bound Exception.

- Dividing by zero. This will throw Arithmetic Exception.

- Trying to open a file that does not exist. This will throw File Not Found Exception

An Exception in Java is an error that happens when something goes wrong while running the program

Let us understand exceptions and how they affect program flow with a simple Array Index Out of

**Bound Exception example.**

[View page 156 in its original layout](pages/156.jpg) · [Image 1](images/p156-0.png)

![Page 156 with original visuals](pages/156.jpg)

</details>

<details>
<summary>Page 157 · includes visual material</summary>

Note: When an exception occurs and is not handled, the program stops immediately, and any code after the error will not execute.

**How do we handle the Exception?**

Exception handling in Java helps manage exceptions during program execution and keeps the application running smoothly. Common exceptions include:

- ClassNotFoundException

- IOException

- SQLException

- RemoteException

Handling these exception helps developers build strong and reliable applications.

**Let’s handle the ArrayIndexBoundException**

**Explanation:**

- try block - Contains the code that might cause an error. In above example, it will case ArrayIndexOutOfBoundsException.

- catch block - Catches the exception if an invalid array index is accessed and prints an error message.

- After handling the exception, the program continues executing smoothly without crashing.

Note: Exception handling helps detect and manage errors smoothly, allowing the program to continue running normally.

[View page 157 in its original layout](pages/157.jpg) · [Image 1](images/p157-0.png)

![Page 157 with original visuals](pages/157.jpg)

</details>

<details>
<summary>Page 158 · includes visual material</summary>

Note: The finally block always runs, whether an exception occurs or not, making it useful for cleanup tasks.

**Exception Class Hierarchy**

All exception and error types in Java inherit from the Throwable class. It has two branches:

- Exception - For errors that programs should handle, e.g., NullPointerException.

- Error - For critical errors related to the Java runtime, e.g., StackOverflowError.

Here is a simple representation of the exception hierarchy in Java:

**Main Causes of Exceptions in Java:**

**Exceptions in Java can occur due to various reasons, such as:**

- Invalid user input

- Network connection loss

- Physical limitations (like out-of-disk space or memory)

- Code errors

- Array index out of bounds

- Null reference access

- Type mismatch

- Attempting to open an unavailable file

- Database errors

- Arithmetic errors (like division by zero)

[View page 158 in its original layout](pages/158.jpg) · [Image 1](images/p158-0.jpeg)

![Page 158 with original visuals](pages/158.jpg)

</details>

<details>
<summary>Page 159 · includes visual material</summary>

**What is Error?**

**Errors in Java are irrecoverable issues, such as:**

- JVM running out of memory

- Memory leaks

- Stack overflow

- Library incompatibility

- Infinite recursion

These errors are usually beyond the developer’s control and should not be handled.

**Types of Java Exceptions**

Java provides several types of exceptions for its class libraries and also allows users to create custom exceptions.

**Exceptions in Java are divided into two parts:**

- Built-in Exceptions

1. Checked Exceptions

2. Unchecked Exceptions

- User-Defined Exceptions / Custom Exception

Built-in Exception - Build-in Exception are pre-defined exception classes provided by Java to handle common errors during program execution.

1. Checked Exception - These exceptions are known by the compiler. Checked exceptions are known as compile-time exceptions because they are checked by the compiler during compilation. Examples include:

[View page 159 in its original layout](pages/159.jpg) · [Image 1](images/p159-0.jpeg)

![Page 159 with original visuals](pages/159.jpg)

</details>

<details>
<summary>Page 160 · includes visual material</summary>

- ClassNotFoundException - Thrown when a class is not found at runtime due to an incorrect location or missing file.

- IOException - Thrown when an input/output operation fails.

- SQLException - Thrown when a database error occurs.

- FileNotFoundException - Thrown when trying to open a file that doesn’t exist.

2. Unchecked Exceptions: Unchecked exceptions are the opposite of checked exceptions. The compiler does not check these exceptions at compile time. Even if a program throws an unchecked exception and we don’t handle it, there will be no compilation error. Examples include:

- ArithmeticException - Thrown for illegal math operations (e.g., division by zero).

- ClassCastException - Thrown when trying to cast an object to an incompatible class.

- NullPointerException - Thrown when accessing methods or fields of a null object.

- ArrayIndexOutOfBoundsException - Thrown when accessing an array with an invalid index.

**User-Defined Exception / Custom Exception**

Java allows us to create our own exceptions by extending the Exception class. This is known as a custom exception or user-defined exception. Custom exceptions help handle errors based on user needs. In simple terms, a custom exception is created by defining your own exception class and throwing it using the throw keyword.

[View page 160 in its original layout](pages/160.jpg) · [Image 1](images/p160-0.png)

![Page 160 with original visuals](pages/160.jpg)

</details>

<details>
<summary>Page 161</summary>

**Rules for Creating Custom Exceptions in Java:**

- Extend Exception Class - Create a class that extends Exception or RuntimeException.

- Constructor with Message - Define a constructor to pass a custom error message to the parent class.

- Throw Custom Exception - Use the throw keyword to throw the custom exception.

- Handle Exception - Use try-catch to handle the custom exception.

**Why Use Custom Exceptions in Java?**

- To handle application-specific errors.

- To provide clear and descriptive error messages for easier debugging.

- To represent business logic errors in a meaningful way

**Try-Catch Block**

In Java, a try-catch block is used to handle exceptions. The try block contains code that may throw an exception, and the catch block handles the exception if it occurs.

**finally Block**

The finally block is used to run important code, whether an exception occurs or not.

Note: The finally block always executes after the try-catch block and is often used for tasks like closing database connections and closing files. try {

// Code that may throw an exception

}

catch (ExceptionType e)

{

// Code to handle the exception

}

try {

// Code that may throw an exception

} catch (ExceptionType e) {

// Code to handle the exception

} finally

{

// cleanup code

}

[View page 161 in its original layout](pages/161.jpg)

</details>

<details>
<summary>Page 162</summary>

**Handling Multiple Exception**

We can handle multiple type of exceptions in Java by using multiple catch blocks, each catching a different type of exception.

**How Programmer Handle an Exception?**

**Java uses five keywords for exception handling: try, catch, throw, throws, and finally.**

- try - Contains code that may cause an exception.

- catch - Handles the exception if it occurs.

- throw - Manually throws an exception.

- throws - Declares exceptions that a method can throw.

- finally - Runs code after try, whether an exception occurs or not.

**Advantages of Exception Handling**

- Ensures complete program execution.

- Separates program logic from error-handling code.

- Propagates errors effectively.

- Provides meaningful error messages.

- Identifies different types of errors. try {

// Code that may throw an exception

} catch (ArithmeticException e)

{

// Code to handle the exception

} catch(ArrayIndexOutOfBoundsException e)

{

//Code to handle the anothert exception

}catch(NumberFormatException e)

{

//Code to handle the anothert exception

}

[View page 162 in its original layout](pages/162.jpg)

</details>

<details>
<summary>Page 163</summary>

**Interview Question:**

1. What is an exception in Java?

2. How is an exception different from an error?

3. What is the difference between checked and unchecked exceptions?

4. Can we handle errors in Java?

5. What is the difference between throw and throws?

6. What is the purpose of the finally block?

7. Can a finally block be skipped?

8. When does the finally block not execute?

9. Is it mandatory to have a catch block after try?

10. Can we have multiple catch blocks for a single try?

11. What happens if an exception is not caught?

12. What is the base class for all exceptions?

13. Can we throw multiple exceptions in Java?

14. What is a custom exception? How do you create one?

15. What is the difference between final, finally, and finalize?

16. Can we have a try block without a catch block?

17. What happens if an exception is thrown in the finally block?

18. What is the use of the throws keyword in Java?

19. Can we rethrow an exception in Java?

20. How do you handle multiple exceptions in a single catch block?

[View page 163 in its original layout](pages/163.jpg)

</details>

<a id="src15"></a>

### PDF 164–171 · JDBC and transaction boundaries

[Study chapter](#ch15) · [Study map](#start)

<details>
<summary>Page 164 · includes visual material</summary>

**JDBC (Java Database Connectivity)**

JDBC (Java Database Connectivity) is a Java API that allows applications to communicate with databases. It enables Java programs to connect to a database, run queries, and manage data. With a standard interface, JDBC ensures that Java applications can work seamlessly with various relational databases such as MySQL, Oracle, PostgreSQL, and others.

Let’s understand the JDBC Architecture

**Explanation:**

1. Application: A Java application(Web, Applet etc) that connects and interacts with a database.

2. JDBC API: Allows Java programs to run SQL queries and get results. Key interfaces include Driver, ResultSet, RowSet, PreparedStatement, and Connection. Important classes include DriverManager, Types, Blob, and Clob.

3. DriverManager: Manages database connections using specific drivers to link applications with databases.

4. JDBC Drivers: These drivers facilitate communication between the application and the database.

[View page 164 in its original layout](pages/164.jpg) · [Image 1](images/p164-0.png)

![Page 164 with original visuals](pages/164.jpg)

</details>

<details>
<summary>Page 165</summary>

The JDBC architecture uses two models to access a database:

**1. Two-Tier Architecture:**

The application directly communicates with the database using JDBC.

**2. Three-Tier Architecture:**

The application interacts with a middle layer (like a server), which then communicates with the database.

**JDBC Components**

JDBC uses 4 main components to interact with a database:

1. JDBC API: Provides methods and interfaces for database communication. It includes:

- java.sql: Part of Java SE, it contains core interfaces and classes for connecting to databases, running queries, and handling results.

- javax.sql: Part of Java EE, it extends java.sql with features like connection pooling and data source management.

2. JDBC Driver Manager: Loads the appropriate database driver and manages database connections, ensuring the correct driver processes user requests.

3. JDBC Test Suite: Tests operations like insertion, deletion, and updating performed by JDBC drivers.

4. JDBC Drivers: These are client-side adapters that convert Java requests into a protocol the database understands. There are 4 types:

- Type-1: JDBC-ODBC Bridge Driver

- Type-2: Native-API Driver (partially Java)

- Type-3: Network Protocol Driver (fully Java)

- Type-4: Thin Driver (fully Java, deprecated since Java 8) – Modern applications commonly use Type-4 drivers. Client Application (Java) → JDBC Driver → Database (MySql, Oracle etc)

Client Application (Java) → Application Server → JDBC Driver → Database (MySql, Oracle etc)

[View page 165 in its original layout](pages/165.jpg)

</details>

<details>
<summary>Page 166</summary>

**JDBC Classes and Interfaces**

1. Driver Manager: Manages JDBC drivers and establishes connections.

2. Connection: Represents a session with a database.

3. Statement: Executes static SQL queries.

4. PreparedStatement: Precompiled SQL statement for dynamic queries with parameters.

5. CallableStatement: Executes stored procedures in the database.

6. ResultSet: Represents query results and allows navigation through rows.

7. SQLException: Handles SQL-related exceptions.

**Steps to Connect to a MySQL Database Using JDBC**

**Step 1: Load the JDBC Driver**

**Step 2: Establish a Connection**

**Step 3: Create a Statement**

**Step 4: Execute a Query**

**Step 5: Close the Connection**

**Class.forName(“com.mysql.cj.jdbc.Driver”**

Connection connection = DriverManager.getConnection(

“jdbc:mysql://localhost:3306/database\_name”,

“DB\_username”,

“DB\_password”);

Statement statement = connection.createStatement();

String query = "INSERT INTO students (id, name) VALUES (101, 'Kodewala')";

int rowsAffected = statement.executeUpdate(query);

System.out.println("Rows affected: " + rowsAffected);

statement.close();

connection.close();

[View page 166 in its original layout](pages/166.jpg)

</details>

<details>
<summary>Page 167 · includes visual material</summary>

Let’s create sample JDBC application and understand the flow end to end.

**Create a Simple JDBC Application**

**Prerequisite:**

1. Before connecting to MySQL, ensure that MySQL Server is installed on your system. You can download the installer from: https://dev.mysql.com/downloads/installer/

**2. Connect to mysql server from cmd.**

**3. Show the databases**

[View page 167 in its original layout](pages/167.jpg) · [Image 1](images/p167-0.png) · [Image 2](images/p167-1.png)

![Page 167 with original visuals](pages/167.jpg)

</details>

<details>
<summary>Page 168 · includes visual material</summary>

**4. Create a new database**

**5. Use the database**

**6. Create new table**

**7. Describe the newly created table**

Now we will be using “demo” database and “students” table to insert the records using Java JDBC application.

[View page 168 in its original layout](pages/168.jpg) · [Image 1](images/p168-0.png) · [Image 2](images/p168-1.png) · [Image 3](images/p168-2.png) · [Image 4](images/p168-3.png)

![Page 168 with original visuals](pages/168.jpg)

</details>

<details>
<summary>Page 169 · includes visual material</summary>

**Explanation**

1. Import Required Packages: Imports java.sql.\* to use JDBC classes.

2. Class and Main Method: Defines the class with the main() method as the starting point.

3. Database Connection Details: Defines url, username, and password to connect to the MySQL database.

4. SQL Query: Inserts a record into the students table with id, name, and address.

5. Load JDBC Driver: Loads the MySQL Type-4 Driver using Class.forName().

6. Establish Connection: Establishes a connection using DriverManager.getConnection().

7. Create Statement: Creates a Statement object to run the SQL query.

8. Execute Query: executeUpdate() inserts data and returns the number of rows affected.

9. Close Connection: Closes the Statement and Connection to release resources.

**10. Exception Handling:**

- Catches ClassNotFoundException if the driver is not found.

- Catches SQLException for database connection or query errors.

[View page 169 in its original layout](pages/169.jpg) · [Image 1](images/p169-0.png)

![Page 169 with original visuals](pages/169.jpg)

</details>

<details>
<summary>Page 170 · includes visual material</summary>

Note: Download mysql-connector driver from https://dev.mysql.com/downloads/connector/j/ and add an external jar.

Now run the program and check the data in mysql table(students)

**Interview Experience:**

1.   Explain the different types of JDBC drivers.

2.   What is the difference between Statement and PreparedStatement?

3.   What is a Connection in JDBC?

4.   What is the DriverManager class used for in JDBC?

5.   What is a ResultSet in JDBC?

6.   What is the difference between executeQuery() and executeUpdate()?

7.   What is the purpose of the execute() method in JDBC?

8.   What is autocommit in JDBC?

[View page 170 in its original layout](pages/170.jpg) · [Image 1](images/p170-0.png) · [Image 2](images/p170-1.png)

![Page 170 with original visuals](pages/170.jpg)

</details>

<details>
<summary>Page 171</summary>

9.   How do you handle SQL exceptions in JDBC?

10.   What is the difference between Connection.close() and Statement.close() in JDBC?

11.   Explain how to update records in a database using JDBC.

12.   What is the PreparedStatement used for in JDBC?

13.   What are batch processing and how does JDBC support it?

14.   What is the purpose of the CallableStatement interface in JDBC?

15.   Explain how to establish a database connection using JDBC.

16.   How do you retrieve the generated keys after executing an insert query in JDBC?

17.   What is the difference between executeUpdate() and execute()?

18.   What is ResultSetMetaData in JDBC?

19.   What is the Connection interface used for in JDBC

20.   What is a BatchUpdateException in JDBC, and how do you handle it?

21.   How can you handle transactions in JDBC? Explain with an example.

22.   What is connection pooling in JDBC, and why is it important?

23.   What are the differences between Statement, PreparedStatement, and CallableStatement in terms of performance and usage?

24.   How do you prevent SQL injection attacks when using JDBC?

25.   Explain the concept of "two-phase commit" in JDBC and its use cases.

26.   How does JDBC handle large data types such as BLOB and CLOB? Explain the methods to read and write them.

27.   What are the performance considerations when using JDBC for database operations, and how do you optimize query performance?

[View page 171 in its original layout](pages/171.jpg)

</details>

<a id="src16"></a>

### PDF 172–180 · Choosing a list, queue or deque

[Study chapter](#ch16) · [Study map](#start)

<details>
<summary>Page 172 · includes visual material</summary>

**Core Java Week – 7**

**(Collection Framework)**

[View page 172 in its original layout](pages/172.jpg) · [Image 1](images/p172-0.png)

![Page 172 with original visuals](pages/172.jpg)

</details>

<details>
<summary>Page 173 · includes visual material</summary>

**Collection Framework**

Any group of individual objects that are represented as a single unit is known as a Java Collection of Objects. In Java, a separate framework named the “Collection Framework” has been introduced in JDK 1.2 which holds all the Java Collection Classes and Interface in it.

The two main root interfaces in collection framework are:

- Collection interface (java.util.Collection)

- Map interface (java.util.Map)

What is a Framework?  A framework is a collection of classes and interfaces that provides a ready- made architecture. When implementing a new feature or class, defining a framework is not required. However, a good object-oriented design usually includes a framework with related classes, where all the classes perform similar tasks.

**Why Java Needed a Collection Framework?**

Before the Collection Framework (before JDK 1.2), Java used Arrays, Vectors, and Hashtables to group objects. However, these collections did not share a common interface, so each one had a different way of working. This made it hard for users to remember all the methods, syntax, and constructors for each collection.

Let’s understand this with an example of adding an element in a hashtable and a vector.

[View page 173 in its original layout](pages/173.jpg) · [Image 1](images/p173-0.png)

![Page 173 with original visuals](pages/173.jpg)

</details>

<details>
<summary>Page 174 · includes visual material</summary>

As we can see, none of these collections (Array, Vector, or Hashtable) shared a standard way to access elements, making it difficult for programmers to write code that work with all types of collections.

Another issue was that many methods in the Vector class were final, preventing developers from extending it to create similar collections. To solve these problems, Java introduced the Collection Framework in JDK 1.2, and legacy collections like Vector and Hashtable were updated to follow this framework.

**Advantages of the Collection Framework?**

Consistent API: The API provides a set of basic interfaces like Collection, Set, List, and Map. All classes that implement these interfaces (like ArrayList, LinkedList, Vector, etc.) share a common set of methods.

Reduces Programming Effort: Programmers don’t need to worry about designing the Collection.

Increases Program Speed and Quality: The Collection Framework offers high-performance implementations of data structures and algorithms, allowing programmers to use the best implementation for boosting the performance of their code.

**Hierarchy of the Collection Framework**

The “java.util” package includes all the classes and interfaces for the Collection Framework. It has an Iterable interface that provides an iterator to go through collections. The main Collection interface extends Iterable and acts as the root of the collection framework. All collections extend this interface, inheriting its iterator and methods. The hierarchy of the collection framework is shown in the figure below.

[View page 174 in its original layout](pages/174.jpg) · [Image 1](images/p174-0.jpeg)

![Page 174 with original visuals](pages/174.jpg)

</details>

<details>
<summary>Page 175</summary>

The Collection Framework has several interfaces, each designed to store a specific type of data. Here are the main interfaces in the framework.

**1. Iterable Interface**

This is the root interface of the entire Collection Framework. The Collection interface extends Iterable, so all other interfaces and classes in the framework also implement it. It’s main purpose is to provide an iterator(looping) for collections. It has only one abstract method, iterator(), which returns an iterator.

**2. Collection Interface**

This interface extends the Iterable interface and is implemented by all classes in the Collection Framework. It provides the basic methods which are common to all collections, such as adding, removing, and clearing elements. These methods are defined here to ensure consistency across all collection classes, regardless of how they work internally. In short, the “Collection” interface acts as the foundation for all collection classes.

Note: “Collection” is an interface (as discussed above), whereas “Collections” is a utility class, which we will cover later. This is a common point of confusion and is sometimes asked in interviews.

**3. List Interface**

The List interface is a child (sub class) of the Collection interface. It is used to store ordered collections of objects and allows duplicate elements. This interface is implemented by classes like ArrayList, LinkedList, Vector, and Stack. Since all these classes implement the List interface, we can create a List object using any of them.

Use Case:  In a classroom, you might store student names in the order they registered, and some students might have the same name (Duplicate).

The following classes implement the List interface:

ArrayList: ArrayList provides dynamic arrays in Java. Although it may be slower than traditional arrays, it is useful when frequent manipulation of array elements is needed. The size of an ArrayList automatically adjusts as elements are added or removed. You can randomly access elements in the list. However, ArrayList does not support primitive types (e.g., int, char). You must use their wrapper classes (e.g., Integer, Character) for such cases. Iterator iterator();

List &lt;T&gt; arrayList  = new ArrayList&lt;&gt; (); List &lt;T&gt; linkedList = new LinkedList&lt;&gt; ();

Where T is the type of the object. Like String, Person, Account

[View page 175 in its original layout](pages/175.jpg)

</details>

<details>
<summary>Page 176 · includes visual material</summary>

Let’s understand the ArrayList with the below code example:

**How does ArrayList works internally?**

The ArrayList in Java is a part of the java.util package and is backed by a dynamic array (i.e., an array that can grow as needed)

**Backed by Array:**

- Internally, ArrayList uses an array of Object[] to store elements.

**Default Capacity:**

- When you create an ArrayList with new ArrayList(), it initializes with default capacity of 10. - You can also set initial capacity using:  new ArrayList&lt;&gt;(20);

**Dynamic Resizing:**

- When the internal array is full and you add more elements, ArrayList grows automatically. - When you create an ArrayList with new ArrayList(), it initializes with default capacity of 10. - It creates a new array with increased capacity, usually 1.5 times the old size (newCapacity = oldCapacity + oldCapacity / 2), and copies the old elements to the new array.

**Index-Based Access:**

- Since it's an array under the hood, it allows fast access by index (constant time O(1)).

**Shifting on Insert/Remove:**

- When you insert or remove elements (not at the end), all elements after that index are shifted towards right, which can be costly (linear time O(n)).

[View page 176 in its original layout](pages/176.jpg) · [Image 1](images/p176-0.png)

![Page 176 with original visuals](pages/176.jpg)

</details>

<details>
<summary>Page 177 · includes visual material</summary>

Here is summary:

**ArrayList Time Complexity (with Explanation) → Very Important (Interview point of view)**

**When to Use ArrayList?**

**Use when:**

- You need fast random access.

- You mostly add/remove at the end.

- Insertion order is important.

- Duplicate allowed.

Avoid When: You frequently add/remove in the middle or beginning → prefer LinkedList.

[View page 177 in its original layout](pages/177.jpg) · [Image 1](images/p177-0.png) · [Image 2](images/p177-1.png)

![Page 177 with original visuals](pages/177.jpg)

</details>

<details>
<summary>Page 178 · includes visual material</summary>

LinkedList: A LinkedList is a data structure where elements are stored as a chain of nodes. Each node has two parts - one to store the data, and another to store the address of the next node. So,

**the elements are not stored in continuous memory like arrays.**

LinkedList is useful when we need to frequently add or remove elements.

Let’s understand the LinkedList with the below code example:

**How does LinkedList work internally?**

The LinkedList in Java is a part of the java.util package and is implemented as a doubly linked list.

**Node-Based Structure**

- Internally, it uses nodes instead of arrays.

- Each node contains:

1) data - the value (TV, Camera, Tablet).

2) next - address to the next node.

3) prev - address to the previous node (since it’s a doubly linked list)

**Dynamic Size**

- No fixed capacity.

- Grows or shrinks dynamically as elements are added or removed.

**No Index-Based Storage**

- Unlike ArrayList, it does not store elements in continuous memory.

- No direct access by index - access requires traversal from head/tail.

- Hence, getting an element at a specific index is O(n).

[View page 178 in its original layout](pages/178.jpg) · [Image 1](images/p178-0.png)

![Page 178 with original visuals](pages/178.jpg)

</details>

<details>
<summary>Page 179 · includes visual material</summary>

**Efficient Insertions/Deletions**

- Adding/removing from the start or end is fast - only address are updated (O(1)).

- Inserting/removing in the middle requires traversal but still avoids shifting.

**Access (Search) Time Slower Than ArrayList**

- Since there is no indexing, random access is slower (O(n)).

- Best used when frequent insertions/deletions are needed.

Here is summary:

**If both ArrayList and LinkedList take O(n) for insertion in the middle, why is LinkedList sometimes**

**preferred?**

**So, why prefer LinkedList?**

Frequent insertions/deletions at start/middle → LinkedList is better, because:

- It avoids shifting elements.

- It updates links, which is faster once position is found.

If you're doing lots of random access → ArrayList is better, because:

- It provides O(1) index access, while LinkedList needs traversal (O(n)).

[View page 179 in its original layout](pages/179.jpg) · [Image 1](images/p179-0.png) · [Image 2](images/p179-1.png)

![Page 179 with original visuals](pages/179.jpg)

</details>

<details>
<summary>Page 180</summary>

**In short:**

**LinkedList is better when:**

- Frequent insert/delete operations (especially at head/middle).

- You don't need random access often.

**ArrayList is better when:**

- You access elements often by index.

- You insert/remove mostly at the end.

Common Misunderstanding: LinkedList has O(1) time for random insertion.

**Reality:**

- LinkedList insertion is O(1) only after reaching the node.

- But to reach the node at a specific index, it must traverse the list, which takes O(n) time.

Let’s breakdown and understand it.

- Traverse to the index → O(n)

- Insert by changing pointers → O(1)

So overall:

- Random insertion in LinkedList = O(n) due to traversal

- Only insertion at head/tail is truly O(1)

Conclusion: The LinkedList is a type of list where elements are connected using links (nodes), not stored in continuous memory like arrays.

It is good for adding or removing elements from the beginning or end because it doesn’t need to shift data. But it is not the best choice if you need to access elements by index often, since it has to go through the list one by one. Overall, it is useful when you work with lots of insertions and deletions.

**4. Set Interface**

A Set is a collection that does not allow duplicate elements and is typically unordered. It is useful when you want to store only unique objects and avoid duplication.

The Set interface is implemented by several classes such as HashSet, LinkedHashSet, and TreeSet. Since all these classes implement the Set interface, you can create a Set instance using any of them depending on your requirements.

**Set&lt;T&gt; hashSet = new HashSet&lt;&gt; ();**

**Set&lt;T&gt; linkedHashSet = new LinkedHashSet&lt;&gt; ();**

**Set&lt;T&gt; treeSet = new TreeSet&lt;&gt; ();**

**Where T is the type of the object. Like Person, String, Employee, Account etc**

[View page 180 in its original layout](pages/180.jpg)

</details>

<a id="src17"></a>

### PDF 181–192 · Sets, maps and key equality

[Study chapter](#ch17) · [Study map](#start)

<details>
<summary>Page 181 · includes visual material</summary>

The following are the classes that implement the Set interface:

HashSet: The HashSet class provides an implementation of a hash table. It does not maintain the order of insertion, as elements are stored based on their hash codes (formula used to find the bucket location). HashSet also allows one null element.

Let’s understand HashSet with an example:

Run the program and observe the output and notice how duplicate entries like “Smartphone” are ignored, and the elements are printed in an unordered manner due to the nature of HashSet.

**Why Elements are unordered?**

HashSet uses an array of buckets (also called buckets array) to store its elements. Each element is placed in a specific bucket based on its hash code, and the position of each element in the array is determined by the formula:

Since elements are stored in these buckets based on their hash code, the order of insertion is not preserved, leading to an unordered collection.

Let’s understand the hashCode() and equals() methods. These are part of Object class.

hashCode(): It generates a unique integer for each object, which is used to determine the bucket in which the object is stored in a collection like HashSet. Objects with the same hash code are placed in

**the same bucket, but that doesn't mean they are equal. (In some cases JVM return same hashcode**

**for two different objects.)**

equals(): Once two objects have the same hash code and are in the same bucket, equals() is used to compare the objects to check if they are truly equal.

**index = hashCode(key) &amp; (capacity - 1)**

[View page 181 in its original layout](pages/181.jpg) · [Image 1](images/p181-0.png)

![Page 181 with original visuals](pages/181.jpg)

</details>

<details>
<summary>Page 182</summary>

**Important Rules:**

- If two objects are equal according to equals(), they must have the same hash code.

- If two objects have different hash codes, they are considered unequal.

**Why is this important for HashSet?**

- HashSet uses hashCode() to quickly narrow down the possible location of an object.

- If two objects have the same hash code, equals() is used to verify if they are duplicates (and thus should not be added).

**Internal Working of HashSet?**

**1. HashSet is backed by a HashMap**

- Internally, HashSet uses a HashMap to store its elements.

- When you add an element to a HashSet, it internally adds that element as a key in the HashMap with a constant dummy value (like PRESENT).

When you call: set.add("apple");

Internally, it does:

map.put("A", PRESENT); Note: go through the internal implementation of set.add() method.

**2. Hashing Mechanism**

When an element is added:

- Its hashCode() is computed.

- That hash code is processed (with some bitwise operations) to determine the bucket index.

- The element is stored in that bucket (in a Node object).

This formula (n - 1) &amp; hash is a bitwise AND operation used to calculate the index in the array (n is the capacity).

**3. Handling Collisions**

- If two different objects have the same hash code, they go into the same bucket.

- Then Java uses the equals() method to check if they are equal.

- If equals() returns true, it won’t be added (duplicate).

- If not equal, it gets added in a linked list or a balanced tree (since Java 8) inside that bucket.

**private transient HashMap&lt;E,Object&gt; map;**

**private static final Object PRESENT = new Object();**

**int hash = hash(key.hashCode());**

**int bucketIndex = (n - 1) &amp; hash;**

[View page 182 in its original layout](pages/182.jpg)

</details>

<details>
<summary>Page 183 · includes visual material</summary>

**4. Load Factor and Rehashing**

- Default capacity: 16

- Default load factor: 0.75

- When the number of elements &gt; capacity \* load factor, the capacity is doubled, and all elements are rehashed (i.e., redistributed into new buckets).

LinkedHashSet: A LinkedHashSet is quite similar to a HashSet, but the key difference is that it uses a doubly linked list to store the elements, which allows it to maintain the insertion order of the elements. The LinkedHashSet class is a Set implementation that maintains insertion order. It is built using a combination of HashSet (for uniqueness and hashing) and a doubly-linked list (to maintain the order).

Let’s understand it with an example.

**Observation:**

- Duplicate “Smartphone” is ignored.

- Order is preserved (unlike HashSet).

**Why Elements are Ordered?**

- LinkedHashSet uses a LinkedHashMap internally to store its elements.

- The key in this map is the element added to the set.

- The linked list in the LinkedHashMap ensures that the insertion order is preserved.

**Internal Working of LinkedHashSet**

**1. Backed by LinkedHashMap**

When you add an element to a LinkedHashSet, internally it does:

map.put(element, PRESENT); // PRESENT is a dummy constant

[View page 183 in its original layout](pages/183.jpg) · [Image 1](images/p183-0.png)

![Page 183 with original visuals](pages/183.jpg)

</details>

<details>
<summary>Page 184 · includes visual material</summary>

**2. Maintaining Order**

- LinkedHashMap maintains a doubly-linked list across all entries.

- So the order in which elements are added is maintained during iteration.

**3. Hashing Mechanism**

- Like HashSet, it calculates the hashCode() of the object.

- Applies the formula: (n - 1) &amp; hash to find the bucket index.

- If multiple elements hash to the same bucket, collision is handled using chaining (linked list or tree after Java 8).

**4. equals() and hashCode()**

- hashCode() determines the bucket.

- equals() is used to check for actual object equality (to avoid duplicates).

**Note:**

- If two objects are equal as per equals(), they must have the same hash code.

- LinkedHashSet uses both hashCode() and equals() to detect duplicates.

TreeSet: A TreeSet is a Set implementation that stores elements in sorted (ascending) order. It uses a TreeMap internally to store its elements and guarantees no duplicates and sorted order.

Unlike HashSet and LinkedHashSet, which rely on hashing, TreeSet is backed by a Red-Black Tree (a self-balancing binary search tree). This allows log(n) time complexity for insertion, removal, and lookup.

Let’s understand it with an example:

[View page 184 in its original layout](pages/184.jpg) · [Image 1](images/p184-0.png)

![Page 184 with original visuals](pages/184.jpg)

</details>

<details>
<summary>Page 185</summary>

- Duplicate “Smartphone” is ignored.

- Elements are automatically sorted in ascending order (unlike HashSet or LinkedHashSet).

- No null elements (throws NullPointerException if added).

**Why Elements Are Ordered?**

- TreeSet uses a TreeMap internally.

- The element is both the key and value in the internal TreeMap.

- TreeMap uses natural ordering (Comparable) or custom ordering (Comparator) to keep keys sorted.  Comparable and Comparator will be covered in next session.

- So, TreeSet elements follow the same sorting behavior.

**Internal Working of TreeSet:**

**1. Backed by TreeMap:**

When we add an element to a TreeSet, internally it does:

So, the element becomes the key in a TreeMap, and a dummy value is stored.

**2. Maintaining Sorted Order:**

- TreeMap maintains keys in ascending order by default.

- Sorting is based on the natural order (compareTo) or a provided Comparator.

**3. No Hashing Used:**

- Unlike HashSet/LinkedHashSet, it does not calculate hashCode().

- Instead, it uses compareTo() or compare() for positioning the elements in the tree.

**4. compareTo() vs equals():**

- TreeSet relies on compareTo() (or compare()) to check for duplicates.

- So two elements that return 0 from compareTo() are considered duplicates—even if equals() says otherwise.

**Note:**

- No duplicate elements are allowed.

- Null elements are not allowed (throws NullPointerException).

- Not thread-safe. Use Collections.synchronizedSortedSet() if thread safety is needed.

- All operations like add(), remove(), contains() take O(log n) time.

- Use TreeSet when sorted, unique elements are needed. map.put(“IPhone”, DUMMY\_OBJECT);

[View page 185 in its original layout](pages/185.jpg)

</details>

<details>
<summary>Page 186 · includes visual material</summary>

**How Can we iterate the collections (List and Set)?**

**1. For-each Loop**

- Introduced in Java 5.

- Simplest and most readable way to iterate over all elements of a collection.

- Internally uses an Iterator behind the scenes.

- Works well when you just want to read each element (not modify the collection).

**2. Using Iterator**

- Iterator is an interface in Java used to traverse collections.

- Offers more control than a for-each loop.

5. Map Interface: A Map is a data structure used to store key-value (K, V) pairs. It means you store a value, and you access it using a unique key.

- Duplicate keys are not allowed, because each key must point to only one value.

- Duplicate values are allowed, as different keys can point to the same value.

We use a map when we want to look up data based on a key, like finding a student's name by their ID.

[View page 186 in its original layout](pages/186.jpg) · [Image 1](images/p186-0.png) · [Image 2](images/p186-1.png)

![Page 186 with original visuals](pages/186.jpg)

</details>

<details>
<summary>Page 187 · includes visual material</summary>

The Map interface is implemented by classes like:

- HashMap (no order)

- LinkedHashMap (insertion order)

- TreeMap (sorted order)

We can create a Map like this:

HashMap: HashMap is a commonly used class that provides the basic implementation of the Map interface in Java. It stores data as key-value pairs, to get a value, you must know its key(Must Remember this)

- It uses a technique called hashing to make searching and indexing faster.

- Hashing means converting a large piece of data (like a String) into a smaller, fixed-size value called a hash code. This helps in quickly finding the right bucket to store or search data.

- Internally, even HashSet uses a HashMap to store its elements, the elements act as keys, and the values are dummy object.

Let’s understand the HashMap with State(K) and Capitals(V) example. Map&lt;Integer, String&gt; map = new HashMap&lt;&gt;();

[View page 187 in its original layout](pages/187.jpg) · [Image 1](images/p187-0.png)

![Page 187 with original visuals](pages/187.jpg)

</details>

<details>
<summary>Page 188</summary>

**How does HashMap Works Internally / Can you Explain how put() method works?**

**When you put Key and Values into Map:**

Here is what happens inside:

**1. hashCode() is Calculated**

- Hashmap calls hashCode() on the key "Apple".

- This gives a number (called hash code).

**2. Index (Bucket) is Found**

- The hash is converted into a bucket index using:

**3. Node Entry is Placed in the Bucket**

- If that bucket(Index) is empty → just add the new entry.

- If not → check if any key in that bucket matches the new key using equals().

**4. Collision Handling**

- If multiple keys lands to the same bucket (same index), it’s called a collision.

- If keys are same then it will overwrite the values.

- If Keys are not same but returned same hash code, then new node will be added to existing LinkedList.

- Internally Data Stored into Linked list (Java 7 and earlier).

- Internally Data Stored into Tree structure (Red-Black Tree) if the number of entries in a bucket is more than 8 (Java 8+). This is called “treeify”

**5. Retrieving Values (map.get(key))**

**HashMap again uses:**

- hashCode() to find the bucket.

- equals() to find the exact key if there are multiple Nodes/Entries due to collision. map.put("Apple", "iPhone11");

int hash = key.hashCode();

“Apple”.hashCode(); → Some int number assume 24543534

index = hash &amp; (n - 1)

where n is the capacity of the array (bucket array).

[View page 188 in its original layout](pages/188.jpg)

</details>

<details>
<summary>Page 189 · includes visual material</summary>

LinkedHashMap: It maintains insertion order of key-value pairs using a doubly-linked list.

TreeMap: Stores key-value pairs in sorted order of keys using a Red-Black tree.

Here is the Quick Summary : Interview point of view.

ConcurrentHashMap: It is thread-safe (only one thread can access at a time) version of HashMap from “java.util.concurrent”. It allows concurrent access by multiple threads without locking the entire map.

In Java 8+, it uses bucket-level locking (via a synchronized block on segments), not the entire map.

Allows high concurrency with minimal blocking, multiple threads can read and write safely.

Null Not allowed - throws NullPointerException.

It is ideal for multi-threaded environments where high performance and data consistency are required, like caching, counters, etc.

Collections: The Collections class is a utility class in Java that consists of static methods for operating on or returning collections such as List, Set, Map.

Please Note: It is different from the Collection interface. Collection is the root interface of Java collections hierarchy, while Collections is a helper/utility class.

[View page 189 in its original layout](pages/189.jpg) · [Image 1](images/p189-0.png)

![Page 189 with original visuals](pages/189.jpg)

</details>

<details>
<summary>Page 190 · includes visual material</summary>

**Commonly Used Methods from Collections class:**

Thread Safety Utilities: The Collections class provides methods to make collections thread-safe(only one thread can access the object/collection at a time):

- synchronizedList(List&lt;T&gt; list)

- synchronizedSet(Set&lt;T&gt; set)

- synchronizedMap(Map&lt;K, V&gt; map)

These methods return synchronized (thread-safe) versions of the specified collections.

**Refer the code example below.**

[View page 190 in its original layout](pages/190.jpg) · [Image 1](images/p190-0.png) · [Image 2](images/p190-1.png)

![Page 190 with original visuals](pages/190.jpg)

</details>

<details>
<summary>Page 191 · includes visual material</summary>

Immutable Collections: To create read-only collections:

- unmodifiableList(List&lt;? extends T&gt; list)

- unmodifiableSet(Set&lt;? extends T&gt; set)

- unmodifiableMap(Map&lt;? extends K, ? extends V&gt; map)

These methods return unmodifiable views of the specified collections, preventing any modifications.

**Interview questions**

1. What are the main interfaces in the Java Collection Framework? 2. What is the difference between Collection and Collections? 3. How does the Map interface differ from Collection? 4. What are the key differences between List, Set, and Map? 5. What is the hierarchy of the Collection Framework? 6. What is the difference between ArrayList and LinkedList? 7. When would you use Vector instead of ArrayList? 8. How does ListIterator differ from Iterator? 9. What is the difference between HashSet, LinkedHashSet, and TreeSet?

10. How does HashSet ensure uniqueness?

11. Can a Set contain null elements?

12. How is the ordering of elements maintained in LinkedHashSet and TreeSet?

13. What happens if we mutate an object used in a HashSet?

14. How does a HashMap work internally?

15. What is the difference between HashMap and Hashtable?

16. What are the differences between HashMap, LinkedHashMap, and TreeMap?

17. Can you store null keys and values in a HashMap?

18. What happens when the hashCode() method returns the same value for multiple keys?

[View page 191 in its original layout](pages/191.jpg) · [Image 1](images/p191-0.png)

![Page 191 with original visuals](pages/191.jpg)

</details>

<details>
<summary>Page 192</summary>

19. What is the load factor in HashMap?

20. What is rehashing in a HashMap?

21. What is the time complexity for adding and retrieving elements in ArrayList, HashSet, and HashMap?

22. How is the capacity and size of a HashMap different?

23. How does Java handle collisions in HashMap?

24. What is the difference between Iterator and Enumeration?

25. What is a fail-fast iterator?

26. What is the difference between fail-fast and fail-safe?

27. How can we avoid ConcurrentModificationException?

28. Can you modify a collection while iterating?

29. What is ConcurrentHashMap and how is it different from Collections.synchronizedMap()?

30. What is CopyOnWriteArrayList?

31. How does Java handle thread safety in collections?

32. When should we use concurrent collections?

33. What are some examples of fail-safe iterators?

34. How do you sort a List of custom objects?

35. What is the difference between Comparable and Comparator?

36. How does TreeMap or TreeSet maintain order?

37. Can you store heterogeneous types in a TreeSet?

38. What happens if compareTo() and equals() are not consistent?

39. How do you convert a List to a Set and vice versa?

40. How do you make a collection read-only?

41. How do you synchronize a collection manually?

42. Can we sort a Map by its values?

43. Why is it important to override hashCode() and equals() together?

44. What happens if we don't override equals() in a key class used in HashMap?

45. Can we use a mutable object as a key in a HashMap?

46. Why is it recommended to program to interfaces rather than implementations in Java collections?

[View page 192 in its original layout](pages/192.jpg)

</details>

<a id="src18"></a>

### PDF 193–206 · Stream pipelines and collectors

[Study chapter](#ch18) · [Study map](#start)

<details>
<summary>Page 193 · includes visual material</summary>

**Core Java Week – 8 &amp; 9**

[View page 193 in its original layout](pages/193.jpg) · [Image 1](images/p193-0.png)

![Page 193 with original visuals](pages/193.jpg)

</details>

<details>
<summary>Page 194 · includes visual material</summary>

**Stream API**

The Java Stream API is used to process collections (like List, Set) in a declarative, functional style. It allows you to filter, transform, and collect data without writing repetitive code like loops and conditions.

Introduced in Java 8, the Stream API helps you work with collections in a clean and concise way.

Note: The Stream API is not the same as Java's InputStream and OutputStream, which handle byte streams. The Stream API deals with objects, not bytes.

**Java Stream Definition**

**A Java Stream is a feature that can automatically loop through elements in a collection.**

**Unlike using a for-each loop or an Iterator, where you write the loop, a Stream handles the**

**looping internally.**

**Stream Processing**

In stream processing, you can attach operations to a stream. These operations are performed on each element in the stream, one by one.

The operations are connected in a chain, where:

- The first operation processes the element and passes it to the next.

- Each next operation can either modify the element or leave it unchanged.

- This continues until all operations have run.

This is how each element flows through a series of processing steps.

[View page 194 in its original layout](pages/194.jpg) · [Image 1](images/p194-0.png)

![Page 194 with original visuals](pages/194.jpg)

</details>

<details>
<summary>Page 195 · includes visual material</summary>

**How to Create a Stream?**

There are several ways to create a Stream in Java. One of the most common is by using a Java Collection, such as a List. For example, you can call the stream() method on a List to get a Stream.

- The list contains 3 elements: "Kodewala", "Academy", and "Bangalore".

- The stream allows you to process each item one by one, in a functional way.

- The forEach method applies the lambda (item -&gt; System.out.println(item)) to each item, printing them to the console.

**Features of stream**

- Not a data structure - Stream does not store data. It just processes it.

- Functional style - Uses lambdas to write logic.

- Lazily evaluated - Operations are not executed until a terminal operation is called.

- Can be parallel - supports parallel processing using .parallelStream().

- Chained operations - Allows multiple operations to be chained (like filter → map → collect).

[View page 195 in its original layout](pages/195.jpg) · [Image 1](images/p195-0.png) · [Image 2](images/p195-2.png) · [Image 3](images/p195-3.png) · [Image 4](images/p195-4.png) · [Image 5](images/p195-5.png) · [Image 6](images/p195-6.png)

![Page 195 with original visuals](pages/195.jpg)

</details>

<details>
<summary>Page 196</summary>

**Types of Streams:**

- Sequential Stream - Processes data in a single thread (default).

- Parallel Stream - Splits tasks across multiple threads for faster performance on large data sets.

**How Many Parallel Stream will use?**

- Number of Threads = Number of CPU Cores (Processors) – 1

- If your system has 8 cores, then parallel stream will typically use 7 threads.

**Code to Check It:**

This will show how many threads the parallel stream is using.

Stream Operations: Streams support two main types of operations:

**1. Intermediate Operations (Lazy - return another stream)**

- Intermediate operations are stream methods that return another Stream. They are

**used to build a processing pipeline.**

- But they don’t process data immediately - they just set up the steps. They are lazy,

**and only execute when a terminal operation is finally called.**

- Used to transform or filter data.

- Intermediate operations can be called multiple times(chaining) - but they don’t

**actually do anything until a terminal operation is called.**

- You can chain multiple intermediate operations together.

- Laziness allows streams to work with infinite or large data sources efficiently.

**System.out.println(ForkJoinPool.commonPool().getParallelism());**

[View page 196 in its original layout](pages/196.jpg)

</details>

<details>
<summary>Page 197 · includes visual material</summary>

**Common Intermediate Operations:**

**2. Terminal Operations (Eager - Trigger the pipeline)**

- These end the stream pipeline.

- They trigger the processing of the stream.

- Return a final result (non-stream).

- Terminal operation can be called only once per stream.

- Streams are consumed when a terminal operation is executed. After that, the stream is considered "closed", and you cannot reuse it.

**Code Example**

[View page 197 in its original layout](pages/197.jpg) · [Image 1](images/p197-0.png) · [Image 2](images/p197-1.png)

![Page 197 with original visuals](pages/197.jpg)

</details>

<details>
<summary>Page 198 · includes visual material</summary>

**Internal Working Flow of Stream**

**Lazy Evaluation - How It Saves Performance**

Only when a terminal operation is triggered does each element flow one-by-one through the entire pipeline. This avoids creating intermediate collections and improves performance.

**Intermediate Operations**

**filter()**

- The filter() method is used to keep only the elements that match a condition.

- It takes a Predicate (a function that returns true or false) and checks each element in the stream.

- If the condition returns true → the element stays in the stream.

- If it returns false → the element is removed.

[View page 198 in its original layout](pages/198.jpg) · [Image 1](images/p198-0.jpeg) · [Image 2](images/p198-1.png)

![Page 198 with original visuals](pages/198.jpg)

</details>

<details>
<summary>Page 199 · includes visual material</summary>

**map()**

The map() method is used to transform each element in a stream.

- It takes a lambda to define how each item should be changed.

- The result is a new stream with the transformed values.

**flatMap()**

flatMap() takes each element from a stream and turns it into zero or more elements - then "flattens" all those elements into a single stream.

- Use it when you have nested structures (like lists inside lists, or strings with words).

- It helps convert a stream of complex elements into a flat stream of simple elements.

- flatMap() flattens nested streams into a single stream of words

**distinct()**

The distinct() method removes duplicate elements from a stream, keeping only the unique ones.

- It returns a new stream with no duplicates.

- Useful when you want to filter out repeated values.

[View page 199 in its original layout](pages/199.jpg) · [Image 1](images/p199-0.png) · [Image 2](images/p199-1.png)

![Page 199 with original visuals](pages/199.jpg)

</details>

<details>
<summary>Page 200 · includes visual material</summary>

**limit()**

The limit() method is used to restrict the number of elements in a stream.

- It returns a new stream with only the first N elements.

- Useful when you want to take only a few items from a large collection.

**peak()**

The peek() method lets you look at each element in the stream without changing it.

- It is useful for debugging or logging.

- It is an intermediate operation, so it would not run unless followed by a terminal operation (like forEach(), collect(), etc.).

[View page 200 in its original layout](pages/200.jpg) · [Image 1](images/p200-0.png) · [Image 2](images/p200-1.png) · [Image 3](images/p200-2.png)

![Page 200 with original visuals](pages/200.jpg)

</details>

<details>
<summary>Page 201 · includes visual material</summary>

**sorted()**

The sorted() method is used to sort elements in a stream.

- By default, it sorts in natural order (e.g., A → Z, 1 → 9).

- You can also provide a custom comparator using a lambda for custom sorting.

- It is a non-terminal operation, so it must be followed by a terminal operation like forEach() or collect().

**Default (natural) sorting**

**Custom sorting (by string length)**

- sorted() doesn't change the original list — it returns a new sorted stream.

- It's lazy - won't run until a terminal operation is called.

- Use lambda for custom sorting rules.

**mapToInt(), mapToDouble(), mapToLong()**

Used to convert stream elements to primitive streams.

[View page 201 in its original layout](pages/201.jpg) · [Image 1](images/p201-0.png) · [Image 2](images/p201-1.png) · [Image 3](images/p201-2.png)

![Page 201 with original visuals](pages/201.jpg)

</details>

<details>
<summary>Page 202 · includes visual material</summary>

**skip(n)**

The skip(long n) method is an intermediate operation that returns a new stream with the

**first n elements discarded.**

- It skips the first n elements of the stream.

- If the stream contains fewer than n elements, the result is an empty stream.

- It is a lazy operation -  won’t execute until a terminal operation (like forEach, collect, etc.) is called.

- Often used with limit() for pagination or slicing data.

**Terminal Operations**

A terminal operation in a Stream starts the actual processing of data and produces a single result (like a value, collection etc.).

- Once you call a terminal operation, the stream is consumed and cannot be used again.

- Terminal operations don’t return another stream, so you can’t chain more operations afterward.

**One-line definition:**

**Example:**

A terminal operation in Java Streams triggers processing, returns a final result, and closes the stream so it can’t be reused.

[View page 202 in its original layout](pages/202.jpg) · [Image 1](images/p202-0.png) · [Image 2](images/p202-1.png)

![Page 202 with original visuals](pages/202.jpg)

</details>

<details>
<summary>Page 203 · includes visual material</summary>

1. forEach : Perform an action for each element. It iterates over each element in the stream and performs the given action. Does not return anything.

2. toArray() - Converts the stream elements into an array using the provided array generator function.

3. reduce() - Combine elements into a single value. Performs a reduction on the elements, using an identity value and an accumulator function.

List = [1, 2, 3, 4] Identity = 0

1. Start → accumulator = 0

2. Add 1 → accumulator = 0 + 1 = 1

3. Add 2 → accumulator = 1 + 2 = 3

4. Add 3 → accumulator = 3 + 3 = 6

5. Add 4 → accumulator = 6 + 4 = 10

**Final Result: 10**

4. collect() - Collects stream elements into a collection, map, or other container using a Collector.

[View page 203 in its original layout](pages/203.jpg) · [Image 1](images/p203-0.png) · [Image 2](images/p203-1.png) · [Image 3](images/p203-2.png) · [Image 4](images/p203-3.png)

![Page 203 with original visuals](pages/203.jpg)

</details>

<details>
<summary>Page 204 · includes visual material</summary>

5. min() - Returns the smallest element in the stream according to the provided comparator.

6. max() - Returns the largest element in the stream according to the provided comparator.

7. count() - Count number of elements. Returns the number of elements in the stream as a long.

**Lazy Operations in Java Streams**

In Streams, intermediate operations (like map(), filter(), sorted()) are lazy, meaning they don’t process data immediately. They just define a pipeline of transformations to be applied later, when a terminal operation is invoked.

a. No processing happens until a terminal operation is called. b. Multiple intermediate operations are fused into a single pass over the data for efficiency. c. This enables short-circuiting - stopping processing early if the result is determined (e.g findFirst(), anyMatch())

[View page 204 in its original layout](pages/204.jpg) · [Image 1](images/p204-0.png) · [Image 2](images/p204-1.png) · [Image 3](images/p204-2.png) · [Image 4](images/p204-3.png)

![Page 204 with original visuals](pages/204.jpg)

</details>

<details>
<summary>Page 205 · includes visual material</summary>

**Explanation**

- When .filter() and .map() are declared, nothing is executed yet.

- The moment .forEach() (a terminal operation) is called:

1. The stream starts reading data.

2. For each element:

- filter() is applied

- If the filter passes, map() is applied

- The result is passed to forEach()

**Interview Tip**

**Collectors Methods**

toList() - Collect elements into a List

toSet() - Collect elements into a Set

toCollection() - Collect elements into a specific collection

joining() - Concatenate strings Intermediate operations in streams are lazy - they don’t execute until a terminal operation triggers the pipeline. This improves efficiency by processing elements only as needed.

[View page 205 in its original layout](pages/205.jpg) · [Image 1](images/p205-0.png) · [Image 2](images/p205-1.png) · [Image 3](images/p205-2.png) · [Image 4](images/p205-3.png)

![Page 205 with original visuals](pages/205.jpg)

</details>

<details>
<summary>Page 206 · includes visual material</summary>

counting() - Count elements

groupingBy() - Group elements by classifier lambda

partitioningBy() - Partition by predicate lambda

**Interview Questions:**

1. Explain the difference between map() and flatMap() with examples.

2. What is lazy evaluation in Streams? Give an example.

3. How do parallel streams improve performance? What are the pitfalls?

4. What is a Spliterator? How is it related to streams?

5. What is the difference between findFirst() and findAny() in parallel streams?

6. Explain Stream.generate() and Stream.iterate() with examples.

7. How to handle checked exceptions inside stream operations?

8. Explain the difference between peek() and forEach().

9. How do you measure the performance of streams?

10. What is the behavior of sorted() in parallel streams?

11. How do you flatten a nested collection of lists into a single list using streams?

12. How do you chain multiple filters and maps in a stream efficiently?

13. What is short-circuiting in streams? Give examples.

[View page 206 in its original layout](pages/206.jpg) · [Image 1](images/p206-0.png) · [Image 2](images/p206-1.png) · [Image 3](images/p206-2.png)

![Page 206 with original visuals](pages/206.jpg)

</details>

<a id="src19"></a>

### PDF 207–209 · Ten Stream interview programs

[Study chapter](#ch19) · [Study map](#start)

<details>
<summary>Page 207 · includes visual material</summary>

**Interview Questions (Programs)**

**1. Find the second-highest number in a list using streams**

**2. Count the frequency of each character in a string**

**3. Find all duplicate elements in a list**

**4. Reverse each word in a sentence**

**5. Find the longest string in a list**

**6. Sort a list of strings by length**

[View page 207 in its original layout](pages/207.jpg) · [Image 1](images/p207-0.png) · [Image 2](images/p207-1.png) · [Image 3](images/p207-2.png) · [Image 4](images/p207-3.png) · [Image 5](images/p207-4.png) · [Image 6](images/p207-5.png)

![Page 207 with original visuals](pages/207.jpg)

</details>

<details>
<summary>Page 208 · includes visual material</summary>

**7. Merge two lists and remove duplicates**

**8. Find first non-repeated character in a string**

**9. Group strings by their length**

**10. Find the sum of squares of even numbers**

**Operation/Function Used**

stream() – Creates a stream from a collection

sorted() – Sorts stream elements

**sorted(Comparator.reverseOrder()) – Sorts in descending order**

skip(n) – Skips first n elements

findFirst() – Returns first element of the stream

orElse() – Returns value or default if empty

orElseThrow() – Throws exception if stream is empty ss

[View page 208 in its original layout](pages/208.jpg) · [Image 1](images/p208-0.png) · [Image 2](images/p208-1.png) · [Image 3](images/p208-2.png) · [Image 4](images/p208-3.png)

![Page 208 with original visuals](pages/208.jpg)

</details>

<details>
<summary>Page 209</summary>

chars() – Converts String to IntStream of Unicode values

mapToObj() – Converts primitive stream to object stream

collect() – Performs a mutable reduction into a collection or map

Collectors.groupingBy() – Groups elements by classifier function

Collectors.counting() – Counts elements in each group

filter() – Selects elements matching a predicate

Collections.frequency() – Counts occurrences in a collection

Collectors.toSet() – Collects elements into a Set

Collectors.joining() – Joins elements into a single string

map() – Transforms elements

StringBuilder.reverse() – Reverses characters in a StringBuilder

max() – Finds maximum element by comparator

Comparator.comparingInt() – Comparator based on integer property

forEach() – Performs action on each element

Stream.concat() – Concatenates two streams

distinct() – Removes duplicate elements

indexOf() – Finds first index of a character/string

lastIndexOf() – Finds last index of a character/string

Collectors.toList() – Collects elements into a List

mapToInt() – Converts to IntStream for numeric operations

sum() – Sums IntStream values

-------------------------------------------------------- END OF THE STREAMS -----------------------------------

[View page 209 in its original layout](pages/209.jpg)

</details>

<a id="src20"></a>

### PDF 210–217 · Maven and reproducible builds

[Study chapter](#ch20) · [Study map](#start)

<details>
<summary>Page 210 · includes visual material</summary>

**Maven**

**Maven is a build automation and project management tool for Java (and other JVM-based**

languages) that helps you:

1. Manage libraries - Automatically download and use external jars.

2. Build projects - Compile code, run tests, and create JAR/WAR files.

3. Organize code - Uses a standard folder structure.

It works using a pom.xml file where you list your dependencies and build settings. Maven then downloads what’s needed and builds your project.

**pom.xml (Project Object Model)**

- It’s the main configuration file for a Maven project.

- Written in XML format.

- Defines:

1. Project Information → name, version, packaging type (JAR/WAR).

2. Dependencies → libraries your project needs.

3. Build Settings → plugins, compiler settings.

4. Repositories → where Maven looks for dependencies.

- &lt;groupId&gt; → Unique ID for your project’s organization.

- &lt;artifactId&gt; → Name of your project.

- &lt;version&gt; → Project version.

- &lt;packaging&gt; → jar / war.

- &lt;dependencies&gt; → Libraries you need.

- &lt;plugins&gt; → Tools that add extra build features.

[View page 210 in its original layout](pages/210.jpg) · [Image 1](images/p210-0.png)

![Page 210 with original visuals](pages/210.jpg)

</details>

<details>
<summary>Page 211</summary>

**Maven Repositories**

- Repositories are places where Maven stores and retrieves JAR files.

**Types of Repositories:**

**1. Local Repository**

o Location: ~/.m2/repository on your machine. o Stores downloaded dependencies for reuse.

**2. Central Repository**

o Maven’s default global library store. o URL: https://repo.maven.apache.org/maven2 o Contains thousands of open-source Java libraries.

**3. Remote Repository**

o Any custom server where dependencies are hosted. o Used by companies to store internal libraries.

**Flow:**

1. You run mvn install.

2. Maven checks your local repo.

3. If not found → downloads from central repo (or remote repo) → saves to local repo.

**Interview Tip:**

Where does Maven download dependencies from?

**Maven Commands**

- mvn clean - Clean up previous builds (delete target/ folder)

- mvn compile - Compile the source code

- mvn test - Run the tests

- mvn package - Build the JAR/WAR file

- mvn install - Install the package into local Maven repository

- mvn deploy - Deploy the package to a remote repository

**Install and use Maven in your local machine**

- First checks local repo,

- Then remote/company repo,

- Then Maven Central.

[View page 211 in its original layout](pages/211.jpg)

</details>

<details>
<summary>Page 212 · includes visual material</summary>

1. Open your web browser and navigate to Maven's official website.

2. Click on the "Download" link on the Maven homepage.

3. For Windows, click on the Binary zip archive link. If you are using a different operating system, select the appropriate binary package for your system.

**4. Click on the apache-maven-3.9.9-bin.zip button. (for Window)**

5. Now check for the executable file in downloads in your system.

6. Now right-click on the file and click on extract here to extract the file.

[View page 212 in its original layout](pages/212.jpg) · [Image 1](images/p212-0.png) · [Image 2](images/p212-1.jpeg)

![Page 212 with original visuals](pages/212.jpg)

</details>

<details>
<summary>Page 213 · includes visual material</summary>

7. After extracting, you get the extracted folder.

8. Now copy the extracted folder.

9. Paste the copy folder in your windows drive in the Program files folder.

10. Permission Windows appears to paste the folder in program files then click on “Continue”.

11. Open the folder apache maven.

[View page 213 in its original layout](pages/213.jpg) · [Image 1](images/p213-0.jpeg) · [Image 2](images/p213-1.png) · [Image 3](images/p213-2.png)

![Page 213 with original visuals](pages/213.jpg)

</details>

<details>
<summary>Page 214 · includes visual material</summary>

12.  After opening the folder then copy the address of the folder in program files.

**Example: C:\Program Files\apache-maven-3.9.9**

13. Add MAVEN\_HOME System Variable

**14. Click on Start Menu and search “Edit the system environment variables” and open**

it.

15. After opening System, Variable New window appears, and click on “Environment

**Variables”**

16. Now click on New under user variable.

[View page 214 in its original layout](pages/214.jpg) · [Image 1](images/p214-0.png) · [Image 2](images/p214-1.jpeg)

![Page 214 with original visuals](pages/214.jpg)

</details>

<details>
<summary>Page 215 · includes visual material</summary>

17. Now you can write “MAVEN\_HOME” variable name and then paste the address we copy from program files in the variable value and then click on OK.

18. Now go to the “System variables” Path option and double click on Path or Click on the Edit button.

19. Now click on “New” Button.

[View page 215 in its original layout](pages/215.jpg) · [Image 1](images/p215-0.png) · [Image 2](images/p215-1.png) · [Image 3](images/p215-2.png)

![Page 215 with original visuals](pages/215.jpg)

</details>

<details>
<summary>Page 216 · includes visual material</summary>

20. Copy the path of bin dir from maven installation. Example : “C:\Program Files\apache-maven-3.9.9\bin”

21. Paste as shown below and click Ok OK OK etc.....

22. Maven installs done

23. Verify Maven Installation → Open new “cmd” / command prompt and type “mvn - version”

24. If you see above message means, maven installation is done.

**Develop Sample Java Application using Mavan**

1. Create Sample Standalone Project:(Single line command only)

Note: You should have internet connected to your compute.

2. Go to project Directory “helloworld”

3. Compile the code using below command. mvn archetype:generate -DgroupId=com.example -DartifactId=helloworld -DarchetypeArtifactId=maven- archetype-quickstart -DinteractiveMode=false

mvn compile

[View page 216 in its original layout](pages/216.jpg) · [Image 1](images/p216-0.png) · [Image 2](images/p216-1.png)

![Page 216 with original visuals](pages/216.jpg)

</details>

<details>
<summary>Page 217 · includes visual material</summary>

4. Run the code

If you see below message, then your program ran/executed successfully. mvn exec:java -Dexec.mainClass="com.example.App"

[View page 217 in its original layout](pages/217.jpg) · [Image 1](images/p217-0.png)

![Page 217 with original visuals](pages/217.jpg)

</details>

<a id="src21"></a>

### PDF 218–221 · JUnit and boundary tests

[Study chapter](#ch21) · [Study map](#start)

<details>
<summary>Page 218</summary>

**Junit Framework**

Before we start Junit, let’s understand about SDLC.

**What is SDLC?**

- The Software Development Life Cycle is the step-by-step process used to plan, develop, test, and deploy software.

- It ensures software is high quality, cost-effective, and delivered on time.

**Phases of SDLC**

**1. Requirement Analysis**

- Gather and document what the client needs.

- Example: "The calculator must support addition, subtraction, multiplication, division."

**2. Design**

- Create system architecture, database design, and user interface design.

- Example: Decide classes, methods, and data flow.

**3. Implementation (Coding)**

- Developers write code as per the design.

- Example: Write Calculator.java with methods like add(), divide().

**4. Testing (Where JUnit Fits)**

- Verify if the code works as expected.

- JUnit is used here for unit testing - testing small pieces of code (like a method or class) in isolation.

- Example: Test if add(2,3) returns 5.

**5. Deployment**

- Release the software to production.

- Example: Upload the app to a server or publish it to a store.

**6. Maintenance**

- Fix bugs, make updates, and add new features after deployment.

- Old JUnit tests can be rerun to ensure changes don’t break existing functionality (regression testing).

[View page 218 in its original layout](pages/218.jpg)

</details>

<details>
<summary>Page 219 · includes visual material</summary>

**Where JUnit Fits**

- Stage: Testing phase of SDLC

- Type of Testing: Unit Testing (lowest level of testing)

- Purpose:

1. Verify correctness of individual methods/classes.

2. Catch bugs early in development.

**JUnit**

- JUnit is a Java unit testing framework to test small parts of code (unit tests).

- JUnit 4 is annotation-based, easy to integrate with Maven/Gradle, and widely used.

**Junit-4 Annotations**

**Benefits of JUnit**

- Automated Testing

- No need to manually check outputs - tests run automatically and verify results.

- Early Bug Detection

- Catch issues during development before they reach production.

- Faster Development

- Run hundreds of tests in seconds, saving developer time.

[View page 219 in its original layout](pages/219.jpg) · [Image 1](images/p219-0.png)

![Page 219 with original visuals](pages/219.jpg)

</details>

<details>
<summary>Page 220 · includes visual material</summary>

- Improved Code Quality

- Ensures code works as expected for both new and existing features.

- Supports Regression Testing

- Old tests can be run after code changes to ensure nothing breaks.

- Readable &amp; Maintainable Tests

- Annotations (@Test, @Before, @After) make tests easy to understand.

- Integration with Tools

- Works with Maven, Gradle, Jenkins, GitHub Actions for CI/CD pipelines.

Let’s write Junit test cases for Calculator.java class

**1. Add JUnit 4 Dependency to pom.xml**

Save the file - Maven will download JUnit automatically

**2. Create the Class to Test**

In src/test/java:

1. Right-click → New → Package → Name it com.kodewala.

2. Inside the package, create CalculatorTest.java:

[View page 220 in its original layout](pages/220.jpg) · [Image 1](images/p220-0.png) · [Image 2](images/p220-1.png)

![Page 220 with original visuals](pages/220.jpg)

</details>

<details>
<summary>Page 221</summary>

**3. Run the Test in Eclipse**

- Right-click CalculatorTest.java → Run As → JUnit Test.

You will see:

- Green bar → All tests passed.

- Red bar → Some tests failed, with error details.

**Code Coverage**

- Code coverage is a metric that shows how much of your source code is executed when your automated tests run. It helps identify which parts of the code are tested and which are not.

- Ensures that tests cover critical parts of the application.

- Helps find untested or dead code.

- Improves software reliability and reduces bugs.

**Ideal Code Coverage Percentage?**

- 80% or higher is generally considered a good target for most projects.

- 100% coverage is often unrealistic and not always necessary; some code (e.g., error handling or logging) might be difficult or unnecessary to cover.

- Focus on meaningful tests rather than just coverage numbers.

**Interview Questions**

1. How would you handle testing a method that interacts with a database using JUnit?

2. Explain how you can test for exceptions in JUnit 4 with a real example.

3. What steps would you take if your code coverage report shows low coverage in critical modules?

4. Describe a situation where 100% code coverage was not achievable or practical, and how you managed testing in that case.

5. How do you organize your test classes and test methods in a large Java project using Maven and JUnit?

6. How can you run a specific JUnit test or group of tests using Maven commands?

7. What are some common challenges you have faced while writing unit tests and how did you overcome them?

8. How do you use assertions effectively in JUnit to make tests more reliable?

9. Can you explain the difference between @Before and @BeforeClass with real usage scenarios?

[View page 221 in its original layout](pages/221.jpg)

</details>

<a id="src22"></a>

### PDF 222–228 · Thread safety and locking

[Study chapter](#ch22) · [Study map](#start)

<details>
<summary>Page 222 · includes visual material</summary>

**Thread**

**What is a Thread?**

- A thread is a lightweight subprocess. It is a unit of execution within a process.

- In Java, every program has at least one thread: the main thread.

- Java supports multithreading which means executing multiple threads in parallel.

**Real-world analogy:**

**Who Create main thread?**

1. JVM starts your application by creating a thread named "main"

- This is the first thread of your program.

- It executes all code in the main() method.

2. Any additional threads must be explicitly created by you(developers) in the main() method or other methods it calls.

3. To verify that the main method is executed by the main thread, you can print the name of the currently executing thread inside the main method:

**Ways to Create a Thread**

There are 2 major ways:

1. Extending Thread class Think of a restaurant (process) with multiple waiters (threads), each taking orders from different tables.

[View page 222 in its original layout](pages/222.jpg) · [Image 1](images/p222-0.png) · [Image 2](images/p222-1.png)

![Page 222 with original visuals](pages/222.jpg)

</details>

<details>
<summary>Page 223 · includes visual material</summary>

2. Implementing Runnable interface

Note: There is another way - Using ExecutorService (from Java 5). We will discuss it later.

**Which one is better?**

- Runnable is better than Thread

- Because Java supports multiple inheritance via interfaces, not classes.

- Makes your class more flexible so that it can extend any other class as well.

- Prefer ExecutorService in real-world apps for thread pooling and lifecycle management. (Will discuss in detail)

**Thread Life Cycle**

- New → A thread is created but not yet started. i.e Thread t = new Thread();

- Runnable → The thread is ready to run and waiting for CPU time. i.e t.start();

- Running → picked by CPU and thread is actively executing its run() method.

- Blocked → Waiting to acquire a monitor lock (e.g., trying to enter a synchronized block but another thread holds the lock).

- Waiting/Time\_Waiting → Temporarily paused, waiting to be notified (via wait(), join(), or sleep()).

- Terminated → run() completes.

**Interview One Liner:**

No, a thread cannot go directly from WAITING to RUNNING. It must first move to the RUNNABLE state before it can be scheduled and actually run.

**Summary of transitions:**

**Can a thread move directly from the WAITING state to the RUNNING state?**

**WAITING -&gt; RUNNABLE -&gt; RUNNING**

[View page 223 in its original layout](pages/223.jpg) · [Image 1](images/p223-0.png)

![Page 223 with original visuals](pages/223.jpg)

</details>

<details>
<summary>Page 224</summary>

**WAITING Vs TIMED\_WAITING**

- WAITING: waits indefinitely for notification.

- TIMED\_WAITING: waits for a specified time (sleep(), wait(timeout), join(timeout)).

Both follow the same transition path through RUNNABLE before RUNNING.

**Interview One Liner:**

- A completed thread cannot be started again.

- If you try to start a thread that has already completed (i.e., its run() method has finished), the JVM throws a java.lang.IllegalThreadStateException.

- Once a thread completes execution, it is considered dead.

- Calling start() on a dead thread will throw java.lang.IllegalThreadStateException.

**Interview One Liner:**

- Calling the run() method directly does not start a new thread. Instead, it executes the run() method in the current thread just like a normal method call.

- The new thread is not created, and no concurrent execution happens.

**Synchronization**

**Synchronization is a mechanism to control access to shared resources(code) by multiple**

threads to avoid data inconsistency, race conditions, and unexpected behaviour.

**Why Synchronization is Needed?**

- When multiple threads access and modify the same shared resource (e.g., variable, object etc ) concurrently without proper control, it leads to race conditions.

- If two threads call increment() at the same time, both might read the same value and increment it, resulting in a wrong final count. Can a thread that has completed execution be started again? If not, what exception is thrown?

What happens if you call the run() method of a thread directly instead of calling start()?

[View page 224 in its original layout](pages/224.jpg)

</details>

<details>
<summary>Page 225 · includes visual material</summary>

**Synchronized Keyword**

- Java provides the synchronized keyword to ensure mutual exclusion, i.e - Only one thread can execute the critical piece of code at a time.

**Ways to Synchronize Code**

- Synchronized Method

- Synchronized Block

**Synchronization Internal Working (Monitor &amp; Lock)**

- Every object and class in Java has an intrinsic lock (monitor).

- When a thread enters a synchronized method/block, it must acquire the object's/class’s lock.

- If another thread holds the lock, the current thread goes into BLOCKED state until the lock is released.

- Once the lock is acquired, the thread enters the RUNNING state and executes the code.

[View page 225 in its original layout](pages/225.jpg) · [Image 1](images/p225-0.png) · [Image 2](images/p225-1.png) · [Image 3](images/p225-2.png)

![Page 225 with original visuals](pages/225.jpg)

</details>

<details>
<summary>Page 226 · includes visual material</summary>

**Best Practices:**

- Advanced Concurrency (Synchronization)

- advanced concurrency utilities in “java.util.concurrent” used for thread synchronization and coordination in Java

1. ReentrantLock: A lock with the same behaviour as the synchronized keyword, but with additional features like:

- Try locking without blocking - thread can attempt to acquire a lock, but would not wait if the lock is already held.

- Timeout while waiting for a lock - This allows a thread to wait for a specified time to acquire the lock and give up if it can’t. Use synchronized block over synchronized method when possible (better performance)

**boolean tryLock();**

Use case: When you do not want your thread to get stuck waiting for a lock.

**boolean tryLock(long timeout, TimeUnit unit)**

Use case: Use case: In scenarios where a thread can wait some time but not forever for a lock

[View page 226 in its original layout](pages/226.jpg) · [Image 1](images/p226-0.png)

![Page 226 with original visuals](pages/226.jpg)

</details>

<details>
<summary>Page 227 · includes visual material</summary>

**2. ReadWriteLock (and ReentrantReadWriteLock)**

Used when:

- Multiple threads can read the resource concurrently.

- Only one thread can write, and no readers are allowed during write.

Use Case: Shared Bank Account Details (Read-Heavy Scenario)

- You have a system where multiple users are frequently checking their account balance (read operations).

- Occasionally, a transaction (like a deposit or withdrawal) occurs (write operation).

Why ReadWriteLock is Ideal Here?

- Multiple threads can read the balance at the same time → High performance.

- Only one thread should update the balance at a time → Data consistency.

[View page 227 in its original layout](pages/227.jpg) · [Image 1](images/p227-0.png)

![Page 227 with original visuals](pages/227.jpg)

</details>

<details>
<summary>Page 228 · includes visual material</summary>

3. Semaphore: Controls access to a resource with limited permits, e.g. only N threads can access at a time.

**When to Use Dynamic Permits?**

**Semaphore in one line:**

- When to Use What:

**ReentrantLock**

→ Full control over locking, fairness, etc.

ReadWriteLock → Many readers, few writers (read-heavy)

**Semaphore**

→ concurrent access to a resource (DB connections, threads in pool) A Semaphore is a concurrency control tool that restricts access to a limited number of permits, allowing only a fixed number of threads to access a shared resource simultaneously. Semaphore slots = new Semaphore(initialCount, true); // true = fair (FIFO)

[View page 228 in its original layout](pages/228.jpg) · [Image 1](images/p228-0.png)

![Page 228 with original visuals](pages/228.jpg)

</details>

<a id="src23"></a>

### PDF 229–236 · Coordination, executors and futures

[Study chapter](#ch23) · [Study map](#start)

<details>
<summary>Page 229 · includes visual material</summary>

**Inter-Thread Communication**

It is the mechanism by which multiple threads communicate with each other by sharing resources and coordinating execution (often using wait(), notify(), and notifyAll())

**Interview One Liner:**

**?**

**Method used:**

wait() - Current thread to release the lock and go to waiting state.

notify() - Wakes up one waiting thread on the same object.

notifyAll() - Wakes up all waiting threads on the same object.

**Producer/Consumer with wait/notify**

**Problem Statement:**

- One thread produces data.

- Another thread consumes it.

- Consumer should wait if there's nothing to consume. wait(), notify(), and notifyAll() are defined in the Object class, not in the Thread class.

[View page 229 in its original layout](pages/229.jpg) · [Image 1](images/p229-0.png)

![Page 229 with original visuals](pages/229.jpg)

</details>

<details>
<summary>Page 230 · includes visual material</summary>

**Visual example** · Producer and Consumer extend Thread, receive the same Shared object and loop from 1 to 3. Each invokes produce or consume and catches InterruptedException. See the Mailbox lab for an adaptation.

[View page 230 in its original layout](pages/230.jpg) · [Image 1](images/p230-0.png) · [Image 2](images/p230-1.png)

![Page 230 with original visuals](pages/230.jpg)

</details>

<details>
<summary>Page 231 · includes visual material</summary>

- Shared is the common object shared by two threads: Producer and Consumer.

- Producer waits if data hasn't been consumed yet.

- Consumer waits if no new data has been produced yet.

**wait() vs sleep() Methods**

**Why should wait()/notify() be called inside a synchronized block?**

**join() Method**

wait() releases the lock and pauses the thread until notified or timed out.

sleep() holds the lock and pauses for a fixed time.

Because they require a lock on the object to avoid IllegalMonitorStateException.

join() tells the main thread (or any calling thread) to wait until the specified thread

**completes its execution.**

[View page 231 in its original layout](pages/231.jpg) · [Image 1](images/p231-0.png) · [Image 2](images/p231-1.png)

![Page 231 with original visuals](pages/231.jpg)

</details>

<details>
<summary>Page 232 · includes visual material</summary>

**Executor Framework**

The Executor Framework is a high-level API introduced in Java 5 (JDK 1.5) as part of the “java.util.concurrent” package to manage thread execution efficiently without manually handling Thread objects.

**Why Was It Introduced?**

Before Java 5, developers had to manage thread creation, execution, and lifecycle manually, which was error-prone and hard to scale.

The Executor Framework solved this by:

- Decoupling task submission from thread management

- Offering built-in thread pools.

**Core Interfaces &amp; Classes**

Executor →  Basic interface with execute(Runnable).

ExecutorService →  Extended interface with more control like submit(), shutdown().

Executors →  Utility class with static factory methods to create thread pools.

Callable&lt;V&gt; →  Like Runnable, but returns a result and can throw exceptions.

Future&lt;V&gt; →  Represents the result of an async computation.

**How to Use?**

[View page 232 in its original layout](pages/232.jpg) · [Image 1](images/p232-0.png)

![Page 232 with original visuals](pages/232.jpg)

</details>

<details>
<summary>Page 233 · includes visual material</summary>

**Executor Service using Callable and Future**

**Types of Thread Pools**

newFixedThreadPool(int n) → Creates a pool with fixed number of threads. Used for stable number of concurrent tasks.

newCachedThreadPool() → Creates pool with unbounded threads, reuses idle ones. Used for many short-lived tasks.

**newSingleThreadExecutor() → Creates a pool with only one thread. Used for sequential**

task execution.

newScheduledThreadPool(int n) → Executes tasks periodically or with delay. Used for timers, background jobs.

**Callable vs Runnable**

**Runnable**

**Callable**

Interface used to represent a task that executes without returning a result. It has a run() method and cannot throw checked exceptions.

Interface designed for tasks that return a result and can throw checked exceptions. It uses the call() method and works with Future

[View page 233 in its original layout](pages/233.jpg) · [Image 1](images/p233-0.png)

![Page 233 with original visuals](pages/233.jpg)

</details>

<details>
<summary>Page 234 · includes visual material</summary>

**What is a Future?**

A Future is an object that represents the result of an asynchronous task which may not be available yet but will be in the future.

- Used with ExecutorService.submit(Callable)

- It allows developers to:

- Check if the task is done

- Cancel the task

- Get the result when it's ready

**One-liner Interview:**

A Future in Java holds the future result of an async task and provides methods to

**retrieve, cancel, or check its status.**

[View page 234 in its original layout](pages/234.jpg) · [Image 1](images/p234-0.png)

![Page 234 with original visuals](pages/234.jpg)

</details>

<details>
<summary>Page 235</summary>

**Interview question &amp; Answers**

**1. You have a shared counter variable accessed by multiple threads. Sometimes the**

**final count is less than expected. What could be causing this? How would you fix it?**

Answer: This is caused by a race condition where multiple threads update the counter simultaneously without synchronization. To fix it, use synchronization (synchronized block), atomic classes like AtomicInteger, or locks to ensure only one thread updates the counter at a time.

**2.  Two threads each hold a lock the other thread needs. How would you detect this**

**deadlock? How can you design your code to avoid such deadlocks?**

Answer: Deadlocks can be detected using thread dumps or monitoring tools showing threads waiting forever. To prevent deadlocks, acquire locks in a consistent global order, avoid nested locks when possible, or use tryLock() with timeout to fail gracefully instead of waiting indefinitely.

**3. Explain how you would implement a producer-consumer system using threads in**

**Java. Which classes or methods would you use to ensure correct synchronization?**

Answer: Producers add items using put(), which waits if the queue is full. Consumers remove items using take(), which waits if the queue is empty. This ensures proper synchronization without explicit wait()/notify() calls.

**4. You want one thread to wait for another thread to complete a task before**

**proceeding. How would you implement this? Discuss the use of wait(), notify(), and**

**join().**

Answer: The simplest way is to use thread.join(), which blocks the calling thread until the other thread finishes. For more complex coordination, use wait() and notify() on a shared monitor object inside synchronized blocks to pause and resume threads based on conditions.

[View page 235 in its original layout](pages/235.jpg)

</details>

<details>
<summary>Page 236</summary>

**5. You have thousands of short-lived tasks that need to run concurrently. How would**

**you manage the threads efficiently? Why is creating a new thread for each task a**

**bad idea?**

Answer: Creating a new thread for every task is expensive due to overhead in creating and destroying threads. Instead, use ExecutorService with a thread pool (Executors.newFixedThreadPool()), which reuses a fixed number of threads to handle many tasks efficiently, reducing resource consumption.

6. You are debugging a multithreaded application. Sometimes the output is inconsistent or wrong. How do you approach identifying race conditions and fixing them?

Answer: Add synchronized blocks or use thread-safe classes to protect these shared variables. Use logging and thread analyzers to track how threads interact and interleave.

**7. What are the differences between using synchronized and ReentrantLock? When**

**would you prefer one over the other?**

Answer: synchronized is simpler and automatically releases locks, while ReentrantLock provides advanced features like timed waits, interruptible locking, and explicit lock release. Use ReentrantLock when you need more control, otherwise synchronized suffices.

**Intermediate-level Questions**

1. How do you create a thread in Java?

2. What is the difference between start() and run() methods?

3. What does the synchronized keyword do?

4. What is a race condition?

5. What is deadlock?

6. How can deadlocks be avoided?

7. What is the purpose of wait() and notify() methods?

8. What does Thread.sleep() do?

9. What is the difference between Runnable and Callable interfaces?

10. What is a thread pool?

11. What is the volatile keyword used for?

12. What does the join() method do?

13. What is ExecutorService?

14. What happens if you call start() twice on the same thread?

[View page 236 in its original layout](pages/236.jpg)

</details>

<a id="src24"></a>

### PDF 237–250 · Spring IoC, injection and bean lifetime

[Study chapter](#ch24) · [Study map](#start)

<details>
<summary>Page 237 · includes visual material</summary>

**Advance Java**

[View page 237 in its original layout](pages/237.jpg) · [Image 1](images/p237-0.png)

![Page 237 with original visuals](pages/237.jpg)

</details>

<details>
<summary>Page 238</summary>

**Spring Framework**

**Introduction to Spring**

Spring Framework is a lightweight, open-source framework for building Java applications, especially enterprise-level applications.

**Lightweight Means?**

- You can use only the modules you need, instead of loading everything.

- It does not require heavy or bulky application servers (like JEE containers) to run.

- Spring runs even in simple environments like Tomcat or Jetty server instead of full-blown servers like WebLogic or JBoss.

**Why Spring is Famous?**

**Spring Modules**

**1. Spring Core Framework**

**2. Spring Web &amp; REST Development**

**3. Spring Data**

Spring is famous because it made Java development simpler, faster, and more flexible by

**eliminating the complexity of traditional Java EE.**

Spring Core - Provides the base for dependency injection (DI) and inversion of control (IOC).

**Spring Beans - Handles bean creation, wiring, and lifecycle.**

Spring Context - Offers ApplicationContext and resource loading.

Spring Web - Supports REST APIs and HTTP handling.

Spring Web MVC - Framework for building full-featured web app using the MVC pattern.

Spring JDBC - Simplifies JDBC database operations and reduces boilerplate code.

Spring ORM - Integrates Hibernate, JPA, and other ORM tools for object-relational mapping.

Spring Data JPA - Provides ready-to-use CRUD repositories and custom query creation.

[View page 238 in its original layout](pages/238.jpg)

</details>

<details>
<summary>Page 239</summary>

**4. Spring Security**

**5. Spring Test**

**6. Modern Add-ons (Frequently Used in Microservices &amp; Cloud Apps)**

**7. Other Modules**

**Spring Core - Inversion of Control &amp; Dependency Injection (DI)**

**Spring – Inversion of Control (IoC)**

- IoC (Inversion of Control) is a design principle where the control of object (Bean)

**creation and dependency management is transferred from the program (developer)**

**to the framework or container (like Spring).**

- It is responsible for creating, initializing, and assembling objects (inject required objects into each other), so we do not need to create them manually.

- IoC Container is responsible for overall object (Bean) lifecycle management. Spring Security - Adds authentication, authorization, password hashing and OAuth2.

Spring Test - Enables integration and unit testing using mock environments.

Spring Boot - Simplifies Spring application setup with auto-configuration and embedded servers.

Spring Actuator - Provides production-ready monitoring and health check endpoints.

Spring Cloud - Supports distributed systems patterns (config server, service registry, load balancing).

Spring Batch - Helps build robust and scalable batch processing jobs.

Spring Scheduling - Enables scheduled tasks using @Scheduled.

[View page 239 in its original layout](pages/239.jpg)

</details>

<details>
<summary>Page 240 · includes visual material</summary>

**Spring IoC Container Types**

There are two types of IoC containers.

BeanFactory - The BeanFactory is the simplest form of the Spring IoC container. It is the foundation interface for the Spring IoC container and provides the fundamental features of the container, including the ability to manage beans.

**Key Features:**

- Lazy loading of beans: Beans are only created when requested.

- Lightweight: Suitable for resource-constrained environments(Small Apps)

ApplicationContext - The ApplicationContext is a more advanced and feature-rich container than BeanFactory. It extends the BeanFactory interface and adds additional functionalities and integration with other Spring modules.

**Key Features:**

- Eager loading of beans: Beans are preloaded on container startup.

- Suitable for enterprise applications: Offers a wide range of functionalities for complex applications.

- Supports multiple configurations: XML-based, annotation-based, and Java-based configurations.

[View page 240 in its original layout](pages/240.jpg) · [Image 1](images/p240-0.png)

![Page 240 with original visuals](pages/240.jpg)

</details>

<details>
<summary>Page 241 · includes visual material</summary>

**Spring IOC Architecture**

- The IoC container requires certain info from the application to create and manage beans.

- We need to provide POJO class and configuration (XML, JAVA and Annotation)

- IoC container will create and manage the bean. We will be able to access/use the bean.

**1. Creating Bean (Using XML Type)**

**XML Config(applicationContext.xml)**

**IoC Container**

POJO

[View page 241 in its original layout](pages/241.jpg) · [Image 1](images/p241-0.jpeg) · [Image 2](images/p241-1.png) · [Image 3](images/p241-2.png) · [Image 4](images/p241-3.png)

![Page 241 with original visuals](pages/241.jpg)

</details>

<details>
<summary>Page 242 · includes visual material</summary>

**2. Creating Bean (Using Java Type)**

**Java (SpringConfig.java)**

**IoC Container**

POJO

**3. Creating Bean (Using Annotation)**

**Java (AppConfig.java)**

**IoC Container**

POJO

[View page 242 in its original layout](pages/242.jpg) · [Image 1](images/p242-0.png) · [Image 2](images/p242-1.png) · [Image 3](images/p242-2.png) · [Image 4](images/p242-3.png) · [Image 5](images/p242-4.png) · [Image 6](images/p242-5.png)

![Page 242 with original visuals](pages/242.jpg)

</details>

<details>
<summary>Page 243</summary>

**When to Use Which Type of Bean Configuration**

**1. XML Configuration**

Use when:

- You are working on a legacy project that already uses XML.

- You want a clear separation between configuration and code.

- The team is more comfortable with XML-based config.

**2. Java-Based Configuration**

Use when:

- You want full control over bean creation.

- You prefer type-safe config.

- You need to configure third-party or complex beans programmatically.

**3. Annotation-Based Configuration**

Use when:

- You are building a modern Spring application.

- You prefer less boilerplate and quicker setup.

- You want to keep configuration close to the classes.

- Your project structure is modular, and you use component scanning.

**What is a Spring Bean?**

- A Spring Bean is an object managed by the Spring IoC container.

- In simple terms, it is a regular Java object whose lifecycle and dependencies are controlled by Spring.

- The class whose life cycle is managing by IOC then that class is called as Spring Bean

**How Does Spring Identify a Bean?**

A class becomes a spring bean when:

- It is scanned and registered using annotations like @Component, @Service,

**@Repository, etc.**

It is returned from a @Bean method inside a @Configuration class.

[View page 243 in its original layout](pages/243.jpg)

</details>

<details>
<summary>Page 244 · includes visual material</summary>

**Spring Bean Life Cycle**

- Bean Instantiation: Spring creates the bean instance using the bean definition.

- Dependency Injection: Spring injects dependencies into the bean through constructor or setter injection.

- Bean Initialization: Initialization methods like @PostConstruct or InitializingBean are called to perform custom setup.

- Bean Usage: The bean is used within the application, interacting with other beans.

- Bean Destruction: Cleanup methods like @PreDestroy or DisposableBean are invoked before the bean is destroyed.

**Interview line:**

In real-time, we prefer @PostConstruct for bean setup as it is clean, requires no interface, and works well with Spring’s DI.

We use afterPropertiesSet() when we need Spring lifecycle control, often in framework-level or reusable components.

[View page 244 in its original layout](pages/244.jpg) · [Image 1](images/p244-0.jpeg)

![Page 244 with original visuals](pages/244.jpg)

</details>

<details>
<summary>Page 245 · includes visual material</summary>

**Code Example:**

**Spring Bean scopes**

Bean scope defines the lifecycle and visibility of a bean within the container. It tells Spring how many instances of a particular bean should be created and how long they should be available. Choosing the right scope allows for efficient resource management, better performance, and optimized memory usage.

singleton (default): A single shared instance per Spring container.

prototype: A new bean instance is created every time it's requested.

request: One bean instance per HTTP request (Web apps only).

session: One bean instance per user session (Web apps only).

application: Shared across all requests and sessions within a web app context.

[View page 245 in its original layout](pages/245.jpg) · [Image 1](images/p245-0.png)

![Page 245 with original visuals](pages/245.jpg)

</details>

<details>
<summary>Page 246 · includes visual material</summary>

**Dependency Injection (DI)**

The process of injecting dependent object into target object is called Dependency Injection (DI).

We can achieve dependency injection in 3 ways.

**Setter Injection (SI)**

- Injects the dependency by calling the setter method of the target class.

- Flexible, allows partial injection.

- Used when dependencies are optional.

**Constructor Injection (CI)**

- Injects the dependency via the constructor of the target class.

- Immutable, ensures dependencies are not null.

- Used when dependencies are mandatory.

**Field Injection**

- Dependencies are injected directly into fields using annotations like @Autowired.

- No need for constructor or setter methods.

[View page 246 in its original layout](pages/246.jpg) · [Image 1](images/p246-0.png) · [Image 2](images/p246-1.png)

![Page 246 with original visuals](pages/246.jpg)

</details>

<details>
<summary>Page 247</summary>

**When to Use Constructor vs Setter Injection**

**Constructor Injection**

- Use when: Dependencies are mandatory

- Advantages: Ensures immutability, simplifies unit testing, enforces required fields.

- Best for: Services, configuration classes

**Setter Injection**

- Use when: Dependencies are optional or configurable

- Advantages: More flexible, allows reconfiguration.

- Best for: Beans with optional properties.

**Field Injection**

- Use when: Quick development or legacy code

- Advantages: Least boilerplate.

- Disadvantages: Hard to test, violates encapsulation.

- Not recommended for: Clean architecture or unit-testable designs.

**Spring @Qualifier Annotation?**

**What are Spring Profiles?**

- It resolves the ambiguity when multiple beans of the same type are available for autowiring.

- To avoid this, we use @Qualifier("beanName") to specify the exact bean to inject.

**Spring Profiles allow you to segregate parts of your application configuration and**

activate different beans for different environments (like dev, test, prod).

[View page 247 in its original layout](pages/247.jpg)

</details>

<details>
<summary>Page 248</summary>

**Why Use Spring Profiles?**

In real-world projects, the environment determines:

- Which DB to connect to (H2 for dev, Oracle for prod)

- Whether to enable caching or not

**Profiles let you activate only the relevant configuration or beans for that environment.**

**Interview questions and answers**

Scenario: You are building a payment module. You need to perform some setup before a bean is ready and cleanup after it is destroyed.

Question: How will you manage initialization and destruction of a Spring bean? What are the options? Answer: Think of @PostConstruct, @PreDestroy, InitializingBean, DisposableBean and custom init-method/destroy-method.

Scenario: In your Spring Boot application, the UserService should have only one instance, but a ReportGenerator should be newly created for each request. Question: How would you configure these two beans with different scopes in Spring?

Answer: Use @Scope("singleton"), @Scope("prototype")

Scenario: A new developer used @Autowired on a private field, but the application is failing

**with a NullPointerException at runtime.**

Question: What could be the cause? How would you debug and resolve it? Should field injection be used at all? Answer: Check if component scanning is enabled, and if the class is managed by Spring. Also discuss constructor injection as a better practice.

Scenario: You are refactoring a legacy Spring app where some beans are defined using @Component and others using @Bean.

[View page 248 in its original layout](pages/248.jpg)

</details>

<details>
<summary>Page 249</summary>

Question: When should you use @Component over @Bean? Can you give a scenario where one is preferred over the other? Answer: Use @Component for classes you own. Use @Bean when integrating third-party classes or need custom creation logic.

Scenario: You have two implementations of an interface INotificationService: EmailService

**and SMSService.**

Question: How would you ensure Spring injects the correct implementation into different components? What would happen if you didn’t use @Qualifier?

Answer: Use @Component("emailService"), @Component("smsService"), and @Qualifier("emailService"). Without qualifier, Spring throws NoUniqueBeanDefinitionException.

Scenario: Your application is low on resources, and the initialization time is critical. Question: Would you use BeanFactory or ApplicationContext? Why? Can you explain their differences with respect to lazy loading and features?

Answer: BeanFactory is the core container, supports lazy loading. ApplicationContext is more feature-rich.

Scenario: Your service class uses a property for an API key which was hardcoded. You want to externalize it for better maintainability.

Question: How can you inject a value from application.properties into a Spring bean? What precautions should you take for production secrets? Answer: Use @Value("${api.key}"). Use application.properties or application.yml. Use external config server or encrypted vaults in prod.

[View page 249 in its original layout](pages/249.jpg)

</details>

<details>
<summary>Page 250</summary>

Scenario: You added a new field to a service and annotated it with @Autowired, but Spring throws a NoSuchBeanDefinitionException. Question: What are the possible reasons for this error? How would you go about fixing it? Answer: Check if the bean is registered, if component scan path includes it, or if you missed annotating with @Component, @Service, etc.

Scenario: Your app should use different data sources in dev and prod environments. Question: How will you implement this using Spring Profiles? How do you activate the correct profile in different environments? Answer: Use @Profile("dev") and @Profile("prod"). Activate using application.properties, command line, or environment variables.

[View page 250 in its original layout](pages/250.jpg)

</details>

<a id="src25"></a>

### PDF 251–260 · Spring Data JPA and persistence

[Study chapter](#ch25) · [Study map](#start)

<details>
<summary>Page 251</summary>

**Spring Data**

- Spring Data is a part of the Spring ecosystem that simplifies data access and persistence.

- Spring data providing built-in methods to perform curd operation in Database.

**Advantage of Spring Data**

**Core Components**

Features of Spring Data:

**1. Entity**

**2. Repository**

**3. JpaRepository**

**4. Query Derivation**

**5. Paging and Sorting**

- Simplify DAO(Data Access) layer implementation.

- Eliminate writing repetitive JDBC/JPA code.

- Unify access patterns across different types of databases.

- Provide extensible repository support with paging, sorting, query derivation (from method name)

- Enable integration with relational (JPA) and NoSQL (MongoDB, Redis, etc.) stores.

**Interface to perform CRUD operations.**

Allows you to write method names like findByNameAndAge(...) and Spring will generate the query behind the scenes.

Enable pagination across all datastore implementations.

Classes: Page, Pageable, Sort

**The domain object mapped to a database table.**

**Predefined interface with ready-made methods.**

[View page 251 in its original layout](pages/251.jpg)

</details>

<details>
<summary>Page 252 · includes visual material</summary>

**6. Auditing Support**

**7. @Query Annotation**

**Basic Flow**

- Define a JPA Entity

- Create a Repository interface

- Use the repository in your service/controller

**1. Entity**

@Entity

- This annotation tells JPA that this class is an entity, i.e. it should be mapped to a database table.

- By default, the table name will be the same as the class name (Payment), unless specified with @Table(name = "table\_name").

**@Id**

- Marks the id field as the primary key of the entity Common annotations and logic for auto-filling fields like:

@CreatedDate, @LastModifiedDate, etc.

For custom queries native SQL.

[View page 252 in its original layout](pages/252.jpg) · [Image 1](images/p252-0.png)

![Page 252 with original visuals](pages/252.jpg)

</details>

<details>
<summary>Page 253 · includes visual material</summary>

**@GeneratedValue(strategy = GenerationType.IDENTITY)**

- IDENTITY - value of the primary key id will be auto-generated by the database.

- AUTO - JPA to automatically choose the best generation strategy based on the database

- SEQUENCE - Uses a database sequence.

- TABLE - Uses a separate table (e.g., id\_generator) to track ID values.

**Interview One Liner:**

**2. Repository**

- StudentRepository: This is a DAO layer interface (Data Access Object)

- JpaRepository&lt;Users, Long&gt;: We are extending JpaRepository, a Spring Data interface that provides CRUD operations, pagination, and sorting.

In repository, you might use @Query as well.

**If you are building production-grade applications, always prefer:**

- SEQUENCE (if your DB supports it) → it is faster and more tunable using allocationSize.

- Avoid TABLE unless absolutely necessary.

- Avoid AUTO in large-scale systems because its behavior varies by DB.

[View page 253 in its original layout](pages/253.jpg) · [Image 1](images/p253-0.png) · [Image 2](images/p253-1.png)

![Page 253 with original visuals](pages/253.jpg)

</details>

<details>
<summary>Page 254</summary>

**Interview discussion:**

Use Spring Data JPA Method Names When:

- Your query is simple and follows naming conventions.

auto-generates

Use @Query When:

- You want to join multiple tables/entities.

- You want to fetch only selected fields

- Filters don’t fit Spring’s method naming rules.

- You want full control using real SQL

**What is @Transactional?**

- Defines a transactional boundary.

- Begins a transaction at method start, commits on success, rolls back on exception.

- Applies to public methods only.

- Used at method or class level

- Method-level overrides class-level settings.

**Best Practice: Use @Transactional in the Service Layer**

**Why Service Layer?**

- Business operations (like register, placeOrder, etc.) often involve multiple DB calls.

- Managing transactions here ensures atomicity (either all succeed or all fail).

- Keeps Repository methods reusable and simple. When should you use @Query if Spring Data JPA already provides derived query

**methods (like findByCourse)?**

List&lt;Student&gt; findByCourse(String course);

SELECT \* FROM student WHERE course = ?

[View page 254 in its original layout](pages/254.jpg)

</details>

<details>
<summary>Page 255 · includes visual material</summary>

**Confused about JPA, Hibernate, and Spring Data JPA?**

**1. JPA (Java Persistence API)**

- Think of JPA like a rulebook.

- It tells us how to map your Java objects to database tables and how to perform operations like saving, updating, or deleting records.

**Example:**

- We decide that your “Users” Java class will be stored in a table called “users” with columns for id and name.

- JPA defines how we describe this mapping and what operations you can do.

**2. Hibernate**

- Hibernate is like the worker who actually builds the house using the rule book. (Provided by JPA)

- It implements the rules from JPA and talks directly to the database to save, fetch, or update your data.

**Example:**

- You tell Hibernate, “Save this User object.” Hibernate translates that into a database command and runs it.

**3. Spring Data JPA**

- Spring Data JPA is a part of the Spring Framework that provides a higher-level, easier-to-use API for working with JPA.

[View page 255 in its original layout](pages/255.jpg) · [Image 1](images/p255-0.png)

![Page 255 with original visuals](pages/255.jpg)

</details>

<details>
<summary>Page 256 · includes visual material</summary>

**Popular JPA annotations**

- @Entity: Marks a Java class as a JPA entity, which can be persisted to a database.

- @Table: Specifies the name of the database table to map the entity to.

- @Id: Specifies the primary key field of the entity.

- @GeneratedValue: Specifies how the primary key value should be generated(Auto, Sequence, Identity etc.)

- @Column: Specifies the mapping of the entity field to a database column.

- @JoinColumn: Specifies the mapping of a foreign key column between two entities.

- @OneToOne: Defines a one-to-one relationship between two entities.

cascade = CascadeType.ALL :   If you perform any operation (like save, delete, update) on the parent entity, the same operation will automatically apply to the child entity.

[View page 256 in its original layout](pages/256.jpg) · [Image 1](images/p256-0.png) · [Image 2](images/p256-1.png)

![Page 256 with original visuals](pages/256.jpg)

</details>

<details>
<summary>Page 257 · includes visual material</summary>

- @OneToMany: Defines a one-to-many relationship between two entities.

- @ManyToOne: Defines a many-to-one relationship between two entities.

- @ManyToMany: Defines a many-to-many relationship between two entities.

- @NamedQuery: Defines a named query for an entity.

- @NamedQueries: Defines a set of named queries for an entity.

- @Transient: Specifies that an entity field should not be persisted to the database.

- @Version: Used to mark a field as the version number for an entity. It is primarily used for optimistic locking to avoid lost updates in concurrent transactions.

[View page 257 in its original layout](pages/257.jpg) · [Image 1](images/p257-0.png) · [Image 2](images/p257-1.png) · [Image 3](images/p257-2.png)

![Page 257 with original visuals](pages/257.jpg)

</details>

<details>
<summary>Page 258</summary>

**How It Works**

- Read an entity (version = 1).

- Modify it and try to update.

- JPA checks:

- If version in DB == version in memory → update and increment version.

- If not → throws OptimisticLockException (someone else modified it).

**Optimistic Locking ?**

- checks for conflicts only at the time of commit/update, rather than locking data while reading.

- If no rows are affected → it means someone else updated it, and OptimisticLockException is thrown.

**Interview Questions**

1. What is JdbcTemplate used for? Answer: To execute SQL queries, updates, and extract data from ResultSets in a simplified manner.

2. What is Spring Data JPA? Answer:  An abstraction over JPA to reduce boilerplate code for database operations using repositories.

3. What is the purpose of CrudRepository? Answer: Provides basic CRUD operations like save, findById, deleteById, etc.

4. What is the difference between JpaRepository and CrudRepository? Answer: JpaRepository extends CrudRepository and adds JPA-specific methods like batch operations etc.

5. How does Spring Data handle exceptions? Answer: Converts SQLException and JPA exceptions to Spring’s DataAccessException hierarchy. UPDATE account SET balance = 1000, version = 2 WHERE id = 201 AND version = 1;

[View page 258 in its original layout](pages/258.jpg)

</details>

<details>
<summary>Page 259</summary>

6. What is @Query in Spring Data JPA? Answer: Used to define custom JPQL or native SQL queries in repository interfaces.

7. What is the role of RowMapper in Spring JDBC? Answer: Converts each row of a ResultSet into a Java object.

8. What is a derived query method? Answer: A method name like findByUsername() where the query is derived from the method name.

9. What is @EnableJpaRepositories used for? Answer: Enables scanning of repository interfaces in Spring Data JPA.

10. What is the difference between findAll() and findById()? Answer: findAll() returns all records; findById() returns a specific record wrapped in Optional.

11. What is NamedParameterJdbcTemplate? Answer: A JdbcTemplate variant that allows using named parameters in queries.

12. How do you handle pagination in Spring Data? Answer: Use Pageable and Page&lt;T&gt; return types in repository methods.

13. What is optimistic locking in Spring Data JPA? Answer: A concurrency control mechanism using @Version field to prevent lost updates.

14. What is the purpose of @Repository annotation? Answer: Marks a class as a Spring-managed DAO component and enables exception translation.

15. How do you perform a batch insert using Spring JDBC? Answer: Use JdbcTemplate.batchUpdate() or named parameter template with batch operations.

16. How do you define a custom repository method in Spring Data JPA? Answer: Create a separate interface and implementation, then extend it in your main repository.

17. What is queryForObject() vs query() in JdbcTemplate? Answer: queryForObject() returns a single row; query() returns multiple rows.

[View page 259 in its original layout](pages/259.jpg)

</details>

<details>
<summary>Page 260</summary>

18. What is @Transactional(readOnly = true)? Answer: Marks a transaction as read-only, which can help optimize performance.

19. What is @GeneratedValue in JPA? Answer: Specifies strategy for generating primary key values (AUTO, IDENTITY, SEQUENCE, etc.)

20. Can we use native SQL in Spring Data JPA? Answer: Yes, using @Query(value = "...", nativeQuery = true).

21. What is Pageable in Spring Data? Answer: Interface for pagination information like page number, size, sort, etc.

22. What is the purpose of @Table annotation in JPA? Answer: Specifies the table name to map the entity.

[View page 260 in its original layout](pages/260.jpg)

</details>

<a id="src26"></a>

### PDF 261–273 · Spring MVC and HTTP responses

[Study chapter](#ch26) · [Study map](#start)

<details>
<summary>Page 261</summary>

**Spring Web MVC**

- Spring MVC (Model-View-Controller) is a web framework built on top of the Spring Framework for building web applications.

- It separates the application logic (Controller), business logic (Model), and user interface (View) to promote a clean and maintainable structure.

**Spring MVC Architecture**

**Model:**

- Holds the application data and business logic.

- A User class or Service that fetches user details from the database.

**View:**

- Defines how the data is presented to the user.

- JSP and HTML page that shows user details.

**Controller:**

- Handles user requests, interacts with the model, and decides which view to return.

- A method mapped to a URL like /getUser that calls a service and returns a page.

**DispatcherServlet(Front controller)**

**Spring MVC Request Flow**

1. User sends a request to the DispatcherServlet.

2. DispatcherServlet consults HandlerMapping to find the correct controller.

3. The controller processes the request and returns a ModelAndView object.

4. DispatcherServlet consults ViewResolver to resolve the view.

5. The view is rendered and sent back to the user. The central dispatcher that routes requests to the appropriate controllers and views. It is the front controller in Spring MVC architecture.

**Client --&gt; DispatcherServlet --&gt; HandlerMapping --&gt; Controller --&gt; ViewResolver --&gt; View --&gt; Client**

[View page 261 in its original layout](pages/261.jpg)

</details>

<details>
<summary>Page 262 · includes visual material</summary>

**Spring MVC Processing Sequence (Internals)**

1. DispatcherServlet receives the request.

2. DispatcherServlet dispatches the task of selecting an appropriate controller to HandlerMapping. HandlerMapping selects the controller which is mapped to the incoming request URL and returns

**the (selected Handler) and Controller to DispatcherServlet.**

3. DispatcherServlet dispatches the task of executing of business logic

**of Controller to HandlerAdapter.**

4. HandlerAdapter calls the business logic process of Controller.

5. Controller executes the business logic, sets the processing result in Model and returns the logical name of view to HandlerAdapter.

6. DispatcherServlet dispatches the task of resolving the View corresponding to the View name to ViewResolver. ViewResolver returns the View mapped to View name.

7. DispatcherServlet dispatches the rendering process to returned View.

8. View renders Model data and returns the response

[View page 262 in its original layout](pages/262.jpg) · [Image 1](images/p262-0.jpeg)

![Page 262 with original visuals](pages/262.jpg)

</details>

<details>
<summary>Page 263 · includes visual material</summary>

**DispatcherServlet &amp; Configuration**

How can you configure DispatcherServlet?

1. XML-based: Define DispatcherServlet in web.xml

2. Java-based: Use @Configuration, @EnableWebMvc, and extend WebMvcConfigurer

Please Note: In case of Spring boot, @EnableAutoConfiguration takes care of it.

**DispatcherServlet Lifecycle?**

- Loaded by web.xml or SpringBootServletInitializer

- Initialized during application startup. i.e – load on startup.

- Delegates requests to controllers.

[View page 263 in its original layout](pages/263.jpg) · [Image 1](images/p263-0.png) · [Image 2](images/p263-1.png)

![Page 263 with original visuals](pages/263.jpg)

</details>

<details>
<summary>Page 264 · includes visual material</summary>

**Controller Layer – Basic annotation**

- @Controller: Marks a class as a Spring MVC Controller.

- @RestController: Combines @Controller and @ResponseBody.

- Automatically applies @ResponseBody to all methods, so you don’t have to write it again and again.

- @RestController = @Controller + @ResponseBody

- Used to build RESTful web services

- Best choice when building REST APIs that return JSON/XML/text.

**Interview One-Liner:**

- @RequestMapping:

- Used to map web requests to a controller method.

- It can handle any HTTP method (GET, POST, PUT, DELETE, etc.) using the method attribute. @RestController is suitable annotation that combines @Controller and @ResponseBody, making it ideal for REST APIs, while @Controller is typically used for web pages or when you need fine control over response handling.

[View page 264 in its original layout](pages/264.jpg) · [Image 1](images/p264-0.png) · [Image 2](images/p264-1.png)

![Page 264 with original visuals](pages/264.jpg)

</details>

<details>
<summary>Page 265 · includes visual material</summary>

- @GetMapping - Shortcut for @RequestMapping(method = RequestMethod.GET)

- @PostMapping - Shortcut for @RequestMapping(method = RequestMethod.POST)

**Request Handling**

@RequestParam - Binds a query parameter (from the URL) to a method parameter.

URL: GET /greet?name=Kodewala                                   Response: Hello, Kodewala

- Common for GET requests and form submissions and filtering etc.

[View page 265 in its original layout](pages/265.jpg) · [Image 1](images/p265-0.png) · [Image 2](images/p265-1.png) · [Image 3](images/p265-2.png)

![Page 265 with original visuals](pages/265.jpg)

</details>

<details>
<summary>Page 266 · includes visual material</summary>

- @PathVariable - Binds a placeholder variable in the URL path to a method parameter.

**URL: GET /user/101                                       Response:  User ID: 101**

**One-liner for Interview:**

- @RequestBody - Bind Request Body Content (JSON, XML, etc.)

- Binds the HTTP request body to a Java object. Used mainly for POST and PUT.

**Request Json:**

**Response Handling**

1. String - Return View Name (page name)

- Use when: You are returning a view (like JSP) - not JSON or plain data. Use @PathVariable when the value is part of the URL path identifying the resource (like an ID), and use @RequestParam for optional or extra information sent as query parameters

{

"name": "Kodewala",

"age": 40

}

[View page 266 in its original layout](pages/266.jpg) · [Image 1](images/p266-0.png) · [Image 2](images/p266-1.png) · [Image 3](images/p266-2.png)

![Page 266 with original visuals](pages/266.jpg)

</details>

<details>
<summary>Page 267 · includes visual material</summary>

- Spring uses ViewResolver to map "home" to a JSP

2. ModelAndView - Return View(page) + Data(what you want to display)

- Use when: You want to return both the view name and the model data in a single object.

- Combines view name and data: returns userView.jsp with name = "Suresh" in the model.

**3. ResponseEntity - For REST APIs**

- Use when: You are building REST APIs and want full control over:

- Response body

- HTTP status

- Headers

[View page 267 in its original layout](pages/267.jpg) · [Image 1](images/p267-0.png) · [Image 2](images/p267-1.png)

![Page 267 with original visuals](pages/267.jpg)

</details>

<details>
<summary>Page 268 · includes visual material</summary>

**Exception Handling in Spring MVC**

**1. Local Exception Handling in Spring MVC (Per Controller)**

- Local Exception Handling means handling exceptions within a specific controller, instead of globally.

- How?  → Using @ExceptionHandler annotation

- This handler method will be triggered only for exceptions thrown inside this controller.

**When to use local exception handling?**

- When only one controller needs custom logic for an exception.

- When different controllers need different error messages or handling.

- For fine-grained control over controller-level errors

**2. Global Exception Handling in Spring MVC**

- Global Exception Handling means handling exceptions from all controllers in one centralized place, so you don’t have to repeat error handling logic in each controller.

- How? → Using @ControllerAdvice + @ExceptionHandler

**Let’s handle NullPointerException globally.**

[View page 268 in its original layout](pages/268.jpg) · [Image 1](images/p268-0.png)

![Page 268 with original visuals](pages/268.jpg)

</details>

<details>
<summary>Page 269 · includes visual material</summary>

HTTP Methods

GET: is used to retrieve data from the server. Example use cases: fetching user details, listing all products etc.

POST is used to create new data on the server. Example use cases: registering a new user, submitting a contact form etc.

PUT is used to fully update an existing resource. Example use cases: updating a user profile completely, replacing product details etc.

PATCH is used to partially update a resource. Example use cases: changing only the user's email, updating just the order status etc.

DELETE is used to remove data from the server. Example use cases: deleting a user account, canceling an order, removing a product from the catalog.

HEAD is used to fetch only the headers, not the response body. Example use cases: checking if a file exists, verifying file availability without downloading.

OPTIONS is used to find out which HTTP methods are supported by an endpoint. Example use cases: CORS preflight requests etc.

[View page 269 in its original layout](pages/269.jpg) · [Image 1](images/p269-0.png) · [Image 2](images/p269-1.png)

![Page 269 with original visuals](pages/269.jpg)

</details>

<details>
<summary>Page 270</summary>

**HTTP Status Codes**

**2xx - Success**

- 200 OK - Standard successful response.

- 201 Created - When a new resource is created.

- 204 No Content - Successful response but no content (like after DELETE).

**3xx - Redirection**

- 301 Moved Permanently - For permanent URL redirects.

- 302 Found - Temporary redirect (common in web apps).

- 304 Not Modified - Used in caching to save bandwidth.

**4xx – Client Errors (Very common in APIs)**

- 400 Bad Request - Invalid request data or syntax.

- 401 Unauthorized - Missing or invalid authentication.

- 403 Forbidden - Authenticated but access denied.

- 404 Not Found - Resource doesn’t exist.

**5xx – Server Errors (Common server-side failures)**

- 500 Internal Server Error - Generic server error.

- 502 Bad Gateway - Upstream server error.

- 503 Service Unavailable - Server overloaded or down.

- 504 Gateway Timeout - Timeout waiting for upstream.

**Interview question and Answer**

**1. What is the role of DispatcherServlet in Spring MVC?**

Answer: It acts as the front controller to intercept requests and delegate them to appropriate handlers.

**2. How do you map a controller method to a URL using annotations?**

Answer: Use @RequestMapping or its shortcuts like @GetMapping with the URL path.

[View page 270 in its original layout](pages/270.jpg)

</details>

<details>
<summary>Page 271</summary>

**3. What is the difference between @Controller and @RestController?**

Answer: @RestController combines @Controller and @ResponseBody, returning data directly instead of views.

**4. How do you handle HTTP GET and POST requests using Spring MVC annotations?**

Answer: Use @GetMapping for GET and @PostMapping for POST methods on controller methods.

**5. Explain the use of @RequestMapping and its common attributes.**

Answer: Maps URLs to methods; attributes include method, params, headers etc.

**6. What is the difference between @RequestParam and @PathVariable?**

Answer: @RequestParam extracts query parameters; @PathVariable extracts values from the URL path.

**7. How do you bind form data to a Java object in Spring MVC?**

Answer: Use @ModelAttribute on a method parameter representing the form object.

**8. What is the purpose of the @ModelAttribute annotation?**

Answer: Binds request parameters to a model object and makes it available to the view.

**9. How do you return JSON response from a Spring MVC controller?**

Answer: Use @ResponseBody or @RestController with Java objects, which are auto- converted by Jackson.

**10. Explain how Spring MVC supports content negotiation.**

Answer: It uses the Accept header and configured converters to return the response in requested formats like JSON or XML.

**11. What is the use of @ResponseBody?**

Answer: Indicates that the method return value should be bound to the web response body.

**12. How do you handle exceptions locally within a controller?**

Answer: Use @ExceptionHandler annotated methods inside the controller.

[View page 271 in its original layout](pages/271.jpg)

</details>

<details>
<summary>Page 272</summary>

**13. What is the purpose of @ExceptionHandler annotation?**

Answer: Specifies a method to handle exceptions thrown by controller methods.

**14. How can you define global exception handling in Spring MVC?**

Answer: Use @ControllerAdvice to handle exceptions across all controllers.

**15. How do you configure ViewResolvers in Spring MVC?**

Answer: Define bean like InternalResourceViewResolver to map logical view names to actual views.

**16. How do you pass data from a controller to a view?**

Answer: Use Model, ModelMap, or ModelAndView to add attributes accessible in the view.

**17. How do you enable CORS for a Spring MVC controller?**

Answer: Use the @CrossOrigin annotation at class or method level.

**18. What is the use of @InitBinder annotation?**

Answer: Initializes WebDataBinder for customizing request parameter binding.

**19. How do you upload files in Spring MVC using annotations?**

Answer: Accept MultipartFile parameters in controller methods with multipart resolver configured.

**20. How can you validate form input in Spring MVC?**

Answer: Use @Valid on form objects and check BindingResult for validation errors.

**21. How do you handle multipart file uploads configuration in Spring MVC?**

Answer: Configure MultipartResolver bean and set max upload size limits.

**22. What are the differences between @GetMapping, @PostMapping, and**

**@RequestMapping?**

Answer: @GetMapping and @PostMapping are shortcuts for @RequestMapping with method GET or POST.

[View page 272 in its original layout](pages/272.jpg)

</details>

<details>
<summary>Page 273</summary>

**23. How do you use @RequestHeader to access HTTP headers?**

Answer: Annotate method parameters with @RequestHeader and specify header name.

**24. How can you access raw HttpServletRequest or HttpServletResponse objects in**

**Spring MVC?**

Answer: Declare them as method parameters in controller methods.

[View page 273 in its original layout](pages/273.jpg)

</details>

<a id="src27"></a>

### PDF 274–285 · Spring Security and access decisions

[Study chapter](#ch27) · [Study map](#start)

<details>
<summary>Page 274 · includes visual material</summary>

**Spring Supporting Modules**

Security: Protects applications from unauthorized access and threats. Implemented for User login and role-based access control.

AOP (Aspect-Oriented Programming): Separates cross-cutting concerns like logging or transaction management from business logic.

Validation: Ensures that input data meets required rules before processing. i.e. Checking that a user’s email is properly formatted during registration.

Cache: Stores frequently accessed data temporarily in memory to improve performance. i.e. Caching product details to reduce database load.

**Spring Security**

- Security is very important part of every enterprise web application.

- Security will protect our application and application’s data.

- We can use Spring Security concept to secure our application.

- Before we implement spring security, we need to know about following concepts.

**Authentication vs. Authorization:**

- Authentication verifies a user’s identity. It validates user name and password.

- Authorization determines the access levels and permissions of an authenticated user. Once logged in, what can he access?

[View page 274 in its original layout](pages/274.jpg) · [Image 1](images/p274-0.jpeg)

![Page 274 with original visuals](pages/274.jpg)

</details>

<details>
<summary>Page 275 · includes visual material</summary>

Before we move forward, lets understand the filters. Spring Security uses filters heavily to control security aspects of requests.

**What is a Filter?**

- A Filter is a component in Java web applications that can intercept requests and

**responses.**

- It allows you to process, modify, or block HTTP requests and responses before they reach the servlet (DispatcherServlet).

- Filters are part of the Servlet API (javax.servlet.Filter).

**Why Filters are important in Spring Security?**

- Spring Security is built around the concept of a filter chain - a series of filters that process every HTTP request to secure your application.

- Each filter has a specific responsibility related to security.

**Spring Security request Flow in Spring MVC**

Client   -&gt;  Filter1  -&gt;  Filter2 -&gt; ... -&gt;  Servlet  -&gt; ... -&gt; Filter2 -&gt; Filter1 -&gt; Client

**Request → Security Filters → DispatcherServlet → Controller**

[View page 275 in its original layout](pages/275.jpg) · [Image 1](images/p275-0.png)

![Page 275 with original visuals](pages/275.jpg)

</details>

<details>
<summary>Page 276 · includes visual material</summary>

**Types of authentications in Spring Security?**

Session-Based Authentication (Default)

JWT-Based Authentication

OAuth 2.0 Authentication (Third-party Login)

**Session-Based Authentication (Default)**

- In Spring Security, session-based authentication is the default mechanism.

- Once a user logs in successfully via the login form, Spring creates an HTTP session and stores the authentication object in the SecurityContext.

- This session is then used to authorize subsequent requests without requiring re- login, until logout or session expiry occurs.

**1. User enters credentials on login form (/login)**

- login.jsp returned by controller method:

- User fills username/password and submits form (/login).

**2. Servlet Container (Tomcat) receives request**

- The container (e.g., Tomcat) receives the HTTP request.

- It initiates the Servlet Filter Chain configured in web.xml (or via Java config).

[View page 276 in its original layout](pages/276.jpg) · [Image 1](images/p276-0.png) · [Image 2](images/p276-1.png) · [Image 3](images/p276-2.png)

![Page 276 with original visuals](pages/276.jpg)

</details>

<details>
<summary>Page 277 · includes visual material</summary>

**UsernamePasswordAuthenticationFilter intercepts login request**

- Extract username and password from HTTP POST /login.

- Behind the scenes: Spring Security auto-registers this filter in the filter chain.

- The filter creates an UsernamePasswordAuthenticationToken with submitted credentials.

**3. AuthenticationManager receives the authentication token**

- The filter calls:

- AuthenticationManager: Central interface for authentication process.

**4. AuthenticationProvider handles authentication logic**

- Typically, DaoAuthenticationProvider is called.

- It uses your UserDetailsService and PasswordEncoder to authenticate.

- This is wired automatically by Spring Security due to our InMemoryUserDetailsManager,s

**Authentication authentication = authenticationManager.authenticate(token);**

[View page 277 in its original layout](pages/277.jpg) · [Image 1](images/p277-0.png) · [Image 2](images/p277-1.png)

![Page 277 with original visuals](pages/277.jpg)

</details>

<details>
<summary>Page 278 · includes visual material</summary>

**5. UserDetailsService loads user information**

- User service loads user info by username.

- This returns a UserDetails object containing username, password, and roles.

**6. PasswordEncoder verifies submitted password against stored one**

- {noop} means no encoding (plain text comparison).

- Real apps should use encoders like BCryptPasswordEncoder.

**7. AuthenticationProvider returns Authentication token if valid**

- On successful authentication, it returns the token.

- On failure, throws exception caught by filter.

**8. AuthenticationManager returns authentication result to filter**

- The filter receives the authenticated token or an exception.

- If success, filter continues processing.

- If failure, redirects to login page with error.

**9. SecurityContextPersistenceFilter stores Authentication in**

**SecurityContext**

- Authentication stored in SecurityContextHolder:

- This context is kept in HTTP session for subsequent requests.

**SecurityContextHolder.getContext().setAuthentication(authenticatedToken);**

[View page 278 in its original layout](pages/278.jpg) · [Image 1](images/p278-0.png)

![Page 278 with original visuals](pages/278.jpg)

</details>

<details>
<summary>Page 279 · includes visual material</summary>

Interview Question - What happens on subsequent requests?

**10. Request proceeds to DispatcherServlet**

- With user authenticated, request reaches your controller.

**Spring Security Process Flow(Session-Based Authentication - Default)**

- The session keeps SecurityContext (usually in HttpSession).

- SecurityContextPersistenceFilter loads it for each request.

- So user stays authenticated without re-logging in.

- Authorization is checked on every request.

[View page 279 in its original layout](pages/279.jpg) · [Image 1](images/p279-0.jpeg)

![Page 279 with original visuals](pages/279.jpg)

</details>

<details>
<summary>Page 280 · includes visual material</summary>

**JWT (JSON Web Token) Authentication**

- JWT is a stateless authentication mechanism where, upon successful login, a token is generated and sent to the client.

- The client stores this token (usually in localStorage or sessionStorage) and includes it in the Authorization header (Bearer &lt;token&gt;) of every request.

- The server validates the token without using any session, enabling scalability and decoupled services like in REST APIs or microservices.

**Spring Security Process Flow(JWT Auth)**

1. User sends /login request with username &amp; password.

2. JwtAuthenticationFilter intercepts, extracts credentials, calls

**AuthenticationManager.**

**3. AuthenticationManager → DaoAuthenticationProvider calls UserDetailsService to**

load user and check password.

4. If valid, a JWT token is generated and returned to client.

5. Client stores JWT (e.g. in localStorage) and sends it in Authorization: Bearer &lt;token&gt; header in future requests.

6. JwtAuthorizationFilter intercepts every request, validates JWT, sets user in SecurityContext.

7. Spring uses this context to allow/deny access based on roles.

[View page 280 in its original layout](pages/280.jpg) · [Image 1](images/p280-0.png)

![Page 280 with original visuals](pages/280.jpg)

</details>

<details>
<summary>Page 281 · includes visual material</summary>

**OAuth 2.0 Authentication (Third-party Login)**

- OAuth (Open Authorization) is a token-based authorization framework.

- It allows a third-party application to access a user’s resources (like profile, photos, or files) without exposing the user’s credentials (like password).

- It’s commonly used for Login with Google, GitHub, Facebook, etc.

**OAuth2 Token Exchange Flow (Spring Security)**

**1. User Clicks Login**

Redirected to Identity Provider (e.g. Google).

**2. User Authenticates &amp; Consents**

Identity Provider redirects back with an authorization code.

**3. Spring Exchanges Code for Token**

Sends code to token endpoint, receives access token (and optionally ID token).

**4. User Info Retrieved**

Spring uses access token to fetch user details from the user info endpoint.

**5. Authentication Object Created**

User info is wrapped into a DefaultOAuth2User, stored in SecurityContext.

**6. Access Granted**

User is redirected to the protected resource (e.g., /home) as an authenticated user.

[View page 281 in its original layout](pages/281.jpg) · [Image 1](images/p281-0.jpeg)

![Page 281 with original visuals](pages/281.jpg)

</details>

<details>
<summary>Page 282</summary>

**When to use Session-based, JWT, and OAuth2 authentication mechanisms:**

**Session-Based Authentication                                       JWT (JSON Web Token)**

OAuth 2.0

Interview Question: In an e-commerce application like Amazon, which authentication mechanisms would you use for the web app, mobile app, and internal microservices and why?

**Spring Security Annotations**

@EnableWebSecurity - Enable web security configuration.

@EnableMethodSecurity - Enable method-level security.

@PreAuthorize - Secures methods by allowing access based on roles. Fine-grained access control before method execution.

@PostAuthorize - Secures methods by allowing access based on roles. Fine-grained access control after method execution.

@Secured - Spring-specific, simple role-based access. (little flexible)

@RolesAllowed - JSR-250(Java Specification Request) standard, simple role-based access.

- Traditional web apps (Spring MVC, JSP etc.)

- Small to medium-scale apps

- App want to store session on the server

- REST APIs

- Mobile apps where client and server are

**on different domains**

- You want a stateless backend (microservices)

- Tokens shared between multiple services

- Third-party login (Google, Facebook login)

- Delegated access (allow app to access user’s Dropbox files)

- Authorization for APIs across different domains or organizations

- Use session-based authentication for secure, server-managed login.

- For mobile apps and microservices, use JWT for stateless, scalable, token-based authentication.

[View page 282 in its original layout](pages/282.jpg)

</details>

<details>
<summary>Page 283 · includes visual material</summary>

@Secured - Simple role check before method execution

@RolesAllowed - Simple role check before method execution

@PreAuthorize - Rich pre-execution check with method parameter access

@PostAuthorize - Authorization based on method return value

**Interview Question and answer**

1. How does Spring Security work under the hood?

Answer: You need to clearly explain that how Spring Security uses a filter chain (SecurityFilterChain) to intercept requests and how AuthenticationManager, AuthenticationProvider, and SecurityContextHolder collaborate internally.

[View page 283 in its original layout](pages/283.jpg) · [Image 1](images/p283-0.png) · [Image 2](images/p283-1.png) · [Image 3](images/p283-2.png) · [Image 4](images/p283-3.png)

![Page 283 with original visuals](pages/283.jpg)

</details>

<details>
<summary>Page 284</summary>

2. Explain the flow of JWT authentication in a Spring application.

Answer: Explain token generation on login, token validation on each request, and setting the authenticated user in SecurityContext.

3. Difference between session-based and JWT-based authentication? Which one is better for microservices?

Answer: JWT is stateless and ideal for distributed microservices, while session-based requires central session storage.

4. What is the difference between @Secured, @PreAuthorize, and @RolesAllowed? When to use each?

Answer: Expected to mention that @PreAuthorize supports SpEL and is preferred for fine-grained access control, while @Secured and @RolesAllowed are role-based.

5. How is OAuth2 login integrated with Spring Security?

Answer: Explain knowledge of configuring Google/GitHub login and handling OAuth2 user details after login.

6. What is CSRF and how does Spring Security protect against it? When should you disable it?

Answer: Explaining CSRF token mechanism and when to disable it (e.g., for stateless APIs) is a must-know.

7. What is the role of SecurityContext and SecurityContextHolder?

Answer: Explain how Spring stores the authenticated user's details per request.

8. How would you implement custom authentication logic in Spring Security?

[View page 284 in its original layout](pages/284.jpg)

</details>

<details>
<summary>Page 285</summary>

Answer: Good answers include implementing a custom AuthenticationProvider or UserDetailsService for DB or external service validation.

[View page 285 in its original layout](pages/285.jpg)

</details>

<a id="src28"></a>

### PDF 286–294 · AOP, validation and caching

[Study chapter](#ch28) · [Study map](#start)

<details>
<summary>Page 286 · includes visual material</summary>

**Spring Supporting Modules**

AOP (Aspect-Oriented Programming): Separates cross-cutting concerns like logging or transaction management from business logic.

Validation: Ensures that input data meets required rules before processing. i.e. Checking that a user’s email is properly formatted during registration.

**AOP (Aspect-Oriented Programming)**

- AOP (Aspect-Oriented Programming) is a programming paradigm that allows you to modularize cross-cutting concerns like logging, security, transactions etc which are scattered across multiple classes.

- In Spring, AOP allows you to define aspects (common functionalities) separately and then apply them declaratively (like annotation) to different parts of your application (like method execution).

[View page 286 in its original layout](pages/286.jpg) · [Image 1](images/p286-0.png)

![Page 286 with original visuals](pages/286.jpg)

</details>

<details>
<summary>Page 287 · includes visual material</summary>

**Advantages of AOP in Spring**

**Separation of Concerns**

- AOP cleanly separates cross-cutting concerns (logging, security, transactions, audit, caching etc) from business logic.

- Your service code focuses only on core functionality, making it cleaner and more maintainable.

**Less Code Duplication**

- No need to write repetitive code (logging, security checks) in every class/method.

- Write once in an aspect, and apply it wherever needed.

**Better Modularity**

- Each aspect is a modular unit that encapsulates a specific concern, improving code structure and modularity.

**Let’s understand with an example.**

Without AOP:

With AOP:

- Cleaner, modular, testable, and maintainable codebase.

- Our business method (deleteUser) is clean and focused only on business rules, not polluted with logging, auth, or exception handling.

- Logging, validation, security, or auditing can be uniformly applied across methods or even across modules without developers manually adding code everywhere.

[View page 287 in its original layout](pages/287.jpg) · [Image 1](images/p287-0.png) · [Image 2](images/p287-1.png)

![Page 287 with original visuals](pages/287.jpg)

</details>

<details>
<summary>Page 288 · includes visual material</summary>

**Developing and Using Your Own Aspect**

**1. Add Maven Dependencies**

**2. Create the Aspect Class**

**3.  Enable AOP inside you SpringConfig or xml**

OR     @EnableAspectJAutoProxy

**AOP Common Annotation**

@Aspect - Marks a class as an Aspect (cross-cutting logic). @Before - Executes before the matched method is invoked. @After - Executes after the matched method finishes. @AfterReturning - Executes only after the matched method returns successfully. @Around - Executes before and after the matched method; can control whether the method executes at all. @Pointcut - Used to define reusable expressions that match method executions (called join points). Instead of repeating the same execution(...) logic in multiple places, you define it once using @Pointcut and reuse it.

[View page 288 in its original layout](pages/288.jpg) · [Image 1](images/p288-0.png) · [Image 2](images/p288-1.png) · [Image 3](images/p288-2.png)

![Page 288 with original visuals](pages/288.jpg)

</details>

<details>
<summary>Page 289 · includes visual material</summary>

**Spring Validation**

- Used to validate Java objects (like form beans) to ensure data integrity and correctness before processing.

- Commonly used in Spring MVC for validating user input.

**How Do we Implement it?**

1. Add required Dependencies.

2. Annotate bean class with proper required validation.

3. Add @Valid annotation to validate user input.

**Common annotations**

**@Valid**

- Tells Spring to validate the input object based on annotations like @NotNull, @Size etc.

- Placed before the @ModelAttribute or request body.

**@Validator**

- A Spring interface to write custom validation logic (if annotations are not enough).

[View page 289 in its original layout](pages/289.jpg) · [Image 1](images/p289-0.jpeg) · [Image 2](images/p289-1.jpeg)

![Page 289 with original visuals](pages/289.jpg)

</details>

<details>
<summary>Page 290 · includes visual material</summary>

**What is BindingResult?**

- Holds the result of validation (errors, if any).

- Must come immediately after the @Valid parameter

**What is @Validated ?**

**Caching**

- It is a high-speed (Fast Access) data storage layer that stores a subset of data.

- In case requests for the data are served faster than accessing the data’s primary storage location (such as a database, API, Filesystem etc.)

**Use Case:**

- Product details in an e-commerce site. Product info doesn’t change often, but users request it frequently.

- Weather API or currency exchange rates. Data changes slowly but is requested often.

- User Session or Authentication Data. Fast lookup, avoids hitting the database for each request.

- Country codes, language mappings. Rarely changes but is accessed frequently.

**One Liner: When do you use cache?**

Data changes slowly but is requested often.

[View page 290 in its original layout](pages/290.jpg) · [Image 1](images/p290-0.png)

![Page 290 with original visuals](pages/290.jpg)

</details>

<details>
<summary>Page 291 · includes visual material</summary>

**Why is Caching Needed**

**1. Performance Optimization**

- Reduced Latency: Frequently accessed data is served from memory (RAM), significantly reducing retrieval time.

- Faster Response Times: Improves user experience in web/mobile apps and APIs.

- Load Reduction: Relieves backend systems (like databases or APIs) from repeated processing.

**2. Scalability**

- Helps systems handle increased load without proportionally increasing backend resources.

**3. Cost Efficiency**

- Reduces database compute and read costs, especially in cloud environments.

**Types of Caches**

1. Client-side - Stored in browser or local app memory (Web browser cache)

2. Server-side - App-level caching on the backend (In-memory (Redis etc))

3. CDN Cache - Stores static content at edge locations closer to users (Cloudflare)

4. Database Cache - Caches frequent DB queries or results (Redis)

**Common Caching Strategies**

**1. Cache-aside (Lazy Loading)**

- Data is loaded into cache only on demand.

- If data is not found in cache (cache miss), load from DB and populate cache.

- Good for read-heavy applications.

[View page 291 in its original layout](pages/291.jpg) · [Image 1](images/p291-0.png)

![Page 291 with original visuals](pages/291.jpg)

</details>

<details>
<summary>Page 292</summary>

**2. Write-through**

- Data is written to cache and backing store simultaneously.

- Ensures consistency, but slower writes.

**3. Write-behind (Write-back)**

- Data is written to cache first, and backing store is updated asynchronously.

- Fast writes, but risk of data loss if cache fails before write-back.

**4. Read-through**

- Application interacts only with the cache.

- Cache automatically fetches and stores data on miss.

**General Terms**

1. Cache Hit &amp; Miss: Data found in cache → fast response.

2. Miss: Data not found → fetched from source → slower, but then cached.

3. TTL (Time to Live): Data expires after a fixed time.

**4. LRU (Least Recently Used)**

**5. LFU (Least Frequently Used)**

**When Not to Cache**

- Highly dynamic data that changes frequently.

- Sensitive data where consistency is critical.

- When memory is constrained and performance gain is minimal.

**Best Practices**

- Choose the right caching layer (app, DB, CDN) for your use case.

- Use TTLs to manage stale data.

- Monitor hit/miss ratios and adjust strategy.

**Spring Cache**

- Spring Cache is a caching abstraction provided by Spring to improve performance by

reducing the number of calls to expensive methods (e.g., database access).

[View page 292 in its original layout](pages/292.jpg)

</details>

<details>
<summary>Page 293 · includes visual material</summary>

**Annotations**

- @EnableCaching: Enables Spring's annotation-driven cache management capability.

- @Cacheable: Marks a method to cache its result.

- @CachePut: Updates the cache without interfering with method execution.

- @CacheEvict: Removes one or more entries from the cache.

- @Caching: Allows grouping of multiple cache annotations.

- @CacheConfig: Shares common cache-related settings at the class level.

[View page 293 in its original layout](pages/293.jpg) · [Image 1](images/p293-0.png) · [Image 2](images/p293-1.png) · [Image 3](images/p293-2.png) · [Image 4](images/p293-3.png) · [Image 5](images/p293-4.png)

![Page 293 with original visuals](pages/293.jpg)

</details>

<details>
<summary>Page 294</summary>

**How Caching Works**

When a method annotated with @Cacheable is called:

- Spring checks if the result is already in the cache.

- If yes, it returns the cached value.

- If no, the method is executed and the result is stored in the cache.

[View page 294 in its original layout](pages/294.jpg)

</details>

<a id="src29"></a>

### PDF 295–304 · Spring Boot configuration and test scope

[Study chapter](#ch29) · [Study map](#start)

<details>
<summary>Page 295</summary>

**Spring Boot**

Spring Boot is an extension of the Spring framework that simplifies the setup, configuration, and deployment of Spring applications.

**Advantage of Using Boot?**

- Auto-configuration: It automatically configures your application based on the libraries in your class path. This reduces boilerplate(repetitive) configuration code.

- Standalone Applications: Spring Boot applications can run as standalone Java applications with embedded servers like Tomcat etc. and no need to deploy to external servers.

- Rapid Development: With minimal setup and configuration, developers can quickly start building applications.

- Production Ready: Comes with built-in tools for monitoring, metrics, and health

**checks (via Spring Boot Actuator).**

- Opinionated Defaults: Provides sensible defaults for project setup, freeing developers from making low-level decisions initially.

- Dependency Management: Uses spring-boot-starter dependencies to bundle common libraries, making dependency management much easier.

**In short:**

- Spring gives you a powerful but flexible platform for Java enterprise apps.

- Spring Boot builds on that to make it faster and easier to get started and to go to production.

- In Spring Boot, the word “Boot” means “to start up” or “to get going quickly.”

- So, Spring Boot = a fast, easy way to get a Spring-based app up and running.

[View page 295 in its original layout](pages/295.jpg)

</details>

<details>
<summary>Page 296 · includes visual material</summary>

**Spring Framework                vs                Spring Boot**

**Interview One Liner:**

- Spring Boot uses Tomcat as the default embedded server, but we can easily change it to something else like Jetty etc.

- We just need to exclude the tomcat dependency and add jetty.

- What it is: A powerful, flexible Java framework for building web applications.

- Requires manual setup: You need to configure things like web servers, dependencies, XML files, etc.

- More control: Great for complex apps where you want full customization.

- Steeper learning curve: Beginners may find it hard to set up.

Example: You have to configure your own database connection, Tomcat server, and write lots of boilerplate code.

- What it is: Built on top of Spring Framework that makes it easier and faster to create Spring apps.

- Auto-configuration: Comes with

**opinionated defaults and auto setups**

(e.g. for databases, security, etc.).

- Embedded server: Runs apps directly

**with no external server setup.**

- Production-ready: Includes health checks, metrics etc

- Beginner-friendly: Great for getting started quickly.

Example: Just add the right starter dependency (spring-boot-starter-web), and you are ready to create a REST API without any XML config or server setup.

**What is the default embedded server in Spring Boot, and how can you change it?**

[View page 296 in its original layout](pages/296.jpg) · [Image 1](images/p296-0.png)

![Page 296 with original visuals](pages/296.jpg)

</details>

<details>
<summary>Page 297</summary>

**Convention over configuration**

- Spring Boot Framework comes with sensible defaults and expects developers to follow certain naming and structural conventions.

- Allowing them to skip a lot of configurations unless they want to override the defaults.

**Examples:**

- Just add the right starter dependency and Spring Boot does the rest.

- Component Scanning - If you put your main class in the root package, Spring Boot will automatically scan the sub packages.

- Data Source Configuration: If you include a DB dependency (e.g. H2, MySQL), Spring Boot will, Auto-create a Data Source.

**Starters in Spring Boot?**

- Spring Boot starters are special Maven or Gradle dependencies(jars) that include a group of libraries commonly used for specific purposes

- We do not have to add each one manually.

**Advantage**

- Avoids version conflicts

- Speeds up development

- Promotes best practices

**Types of Starters in Spring Boot**

**1. Web and API Development**

- spring-boot-starter-web → Traditional Spring MVC

**2. Database Access**

- spring-boot-starter-data-jpa → For JPA/Hibernate Starters = Pre-configured dependency

[View page 297 in its original layout](pages/297.jpg)

</details>

<details>
<summary>Page 298 · includes visual material</summary>

- spring-boot-starter-jdbc → For basic JDBC

- spring-boot-starter-data-mongodb → MongoDB support

**3. Security**

- spring-boot-starter-security → Adds login, authentication etc

**4. Templating / View Engines**

- spring-boot-starter-thymeleaf → Thymeleaf

**5. Testing**

- spring-boot-starter-test → JUnit, Mockito etc.

- @SpringBootApplication is a meta-annotation in Spring Boot that marks the main class of a Spring Boot application and enables auto-configuration, component

**scanning, and Spring Boot settings.**

- It combines three key annotations

- @SpringBootConfiguration : Marks the class as a source of bean definitions (a variant of @Configuration).

- @EnableAutoConfiguration : Enables Spring Boot's auto-configuration based on classpath and environment.

- @ComponentScan: Scans the package of the main class and sub-packages for Spring components.

**What is @SpringBootApplication?**

[View page 298 in its original layout](pages/298.jpg) · [Image 1](images/p298-0.png)

![Page 298 with original visuals](pages/298.jpg)

</details>

<details>
<summary>Page 299 · includes visual material</summary>

**How Can we exclude the scanning?**

**Why Would You Exclude a Package?**

- Avoid loading test/mock classes in production.

- Prevent auto-registration of legacy or unwanted components.

- Improve startup time and memory usage.

**Best Practices**

- Place the main class in the root package.

- Let Spring Boot handle as much as possible via convention over configuration.

- Use application.properties(key=value) or application.yml(nested) for further configuration

- Spring Initializr : It is spring boot project generator

- A web-based project scaffolding tool for Spring Boot.

- Generates ready-to-import Maven or Gradle projects.

- Hosted at: https://start.spring.io

**Benefits of Using Spring Initializr?**

- Fast project setup

- No manual dependency management

- Ensures proper project structure

- Reduces configuration overhead

**Spring Initializr**

[View page 299 in its original layout](pages/299.jpg) · [Image 1](images/p299-0.png)

![Page 299 with original visuals](pages/299.jpg)

</details>

<details>
<summary>Page 300 · includes visual material</summary>

- Spring Boot uses “application.properties” or “application.yml” files to externalize configuration.

- application.properties or application.yml is the default configuration file.

- Located in src/main/resources/

**Using Profiles**

- Spring Boot supports profiles to define environment-specific settings (e.g., dev, test, prod).

- Use naming like: “application-dev.properties” and “application-prod.properties”

**Activating a Profile**

Option 1: In application.properties:

**Properties and Profiles in Spring**

[View page 300 in its original layout](pages/300.jpg) · [Image 1](images/p300-0.png) · [Image 2](images/p300-1.png) · [Image 3](images/p300-2.png)

![Page 300 with original visuals](pages/300.jpg)

</details>

<details>
<summary>Page 301 · includes visual material</summary>

Option 2: As command-line argument:

Option 3: As environment variable:

We can see in the log activated profile.

**Best Practice**

- Keep shared/default settings in application.properties.

- Use profile-specific files to override only what’s different per environment (e.g., DB URLs, logging levels, server ports, etc.).

- Spring Boot Actuator provides production-ready endpoints to monitor and manage your application i.e. health checks, metrics and environment etc.

**Features:**

- Health checks (/actuator/health)

- Metrics (/actuator/metrics)

- Application info (/actuator/info)

- Environment details (/actuator/env)

- Integration with Prometheus, Grafana, Spring Boot Admin

Dependency: spring-boot-starter-actuator

**Configuration:**

**java -jar app.jar --spring.profiles.active=prod**

SPRING\_PROFILES\_ACTIVE=dev

**Spring Boot Actuator**

[View page 301 in its original layout](pages/301.jpg) · [Image 1](images/p301-0.png) · [Image 2](images/p301-1.png)

![Page 301 with original visuals](pages/301.jpg)

</details>

<details>
<summary>Page 302</summary>

- Specialized test annotations for Spring Boot testing:

@SpringBootTest   →  Full integration test

@WebMvcTest       →  Test Spring MVC (Controller layer) only

@DataJpaTest →  Test JPA repositories with H2, in isolation

@MockBean →  Spring Boot test mock injection

**Spring Boot Interview Questions and Answers**

**1. What is Spring Boot?**

Answer: Spring Boot is a framework built on top of Spring that simplifies setup and development by providing auto-configuration, starter dependencies, and embedded servers.

**2. What are the key features of Spring Boot?**

Answer: Auto-configuration, starter dependencies, embedded servers, opinionated defaults, actuator endpoints, and easy deployment.

**3. What is a starter dependency?**

Answer: A convenient dependency that aggregates commonly used libraries for a feature, e.g. spring-boot-starter-web includes Spring MVC, Tomcat, Jackson, etc.

**4. What is auto-configuration in Spring Boot?**

Answer: It automatically configures Spring application based on the dependencies on the classpath.

**5. What is @SpringBootApplication?**

Answer: A meta-annotation that combines @Configuration, @EnableAutoConfiguration, and @ComponentScan.

**6. How does Spring Boot differ from the Spring Framework?**

Answer: Spring Boot reduces boilerplate and configuration by auto-configuring based on dependencies, while Spring Framework requires manual config.

**Testing**

[View page 302 in its original layout](pages/302.jpg)

</details>

<details>
<summary>Page 303</summary>

**7. How to run a Spring Boot application?**

Answer: Using SpringApplication.run(Application.class, args) or by running the generated jar file.

**8. What is the default embedded server in Spring Boot?**

Answer: Tomcat (can be switched to Jetty etc).

**9. How to externalize configuration in Spring Boot?**

Answer: Using application.properties or application.yml files, environment variables or command-line arguments.

**10. What are Spring profiles?**

Answer: Mechanism to segregate parts of your application configuration and beans based on the environment (dev, test, prod).

**11. What is Spring Boot Actuator?**

Answer: A module to provide monitoring and management endpoints such as health, metrics, environment info.

12. How do you secure actuator endpoints?

Answer: By integrating Spring Security and configuring access rules or by setting management security properties.

**13. What is the difference between @Component, @Service, @Repository, and**

**@Controller?**

Answer: They are stereotypes indicating the role of the bean but function similarly. @Repository handles persistence exceptions, @Controller handles web requests.

**14. How to create a RESTful service in Spring Boot?**

Answer: Use @RestController and map HTTP requests using @GetMapping, @PostMapping, etc.

**15. What is the purpose of application.properties?**

Answer: To configure application settings such as server port, datasource, logging, and custom properties.

**16. How can you run code on Spring Boot application startup?**

Answer: Implement CommandLineRunner or ApplicationRunner interfaces.

**17. What is the use of @EnableAutoConfiguration?**

Answer: Enables auto-configuration; usually included in @SpringBootApplication.

[View page 303 in its original layout](pages/303.jpg)

</details>

<details>
<summary>Page 304</summary>

**18. How to connect Spring Boot with a database?**

Answer: Configure datasource properties in application.properties and use Spring Data JPA or JDBC.

**19. What is Spring Data JPA?**

Answer: A module to simplify database access by implementing repositories based on JPA.

**20. How to handle exceptions globally in Spring Boot?**

Answer: Use @ControllerAdvice and @ExceptionHandler.

**21. What is a Spring Boot starter parent?**

Answer: A parent POM that manages dependency versions and plugin configuration.

**22. How does Spring Boot implement dependency injection?**

Answer: Through constructor, setter, or field injection using annotations like @Autowired.

**23. How to test a Spring Boot application?**

Answer: Use annotations like @SpringBootTest, @WebMvcTest, @DataJpaTest and tools like JUnit and Mockito.

**24. What is the difference between @RestController and @Controller?**

Answer: @RestController is a convenience annotation that combines @Controller and @ResponseBody, automatically serializing return values to JSON/XML.

[View page 304 in its original layout](pages/304.jpg)

</details>

<a id="src30"></a>

### PDF 305–314 · Service boundaries and migration

[Study chapter](#ch30) · [Study map](#start)

<details>
<summary>Page 305 · includes visual material</summary>

**Microservices**

Software applications can be developed using two primary architectural approaches:

- Monolithic Architecture

- Microservices Architecture

**What is Monolithic Architecture?**

Monolithic Architecture is a traditional software development approach where all the components and functionalities of an application are built, packaged, and deployed as a single unit.

In Monolithic architecture, the entire application typically consists of:

1. Presentation Layer - Manages the user interface and user interaction.

2. Business Logic Layer - Contains the core processing logic, rules, and computations.

3. Data Access Layer - Handles data persistence and interactions with the database.

[View page 305 in its original layout](pages/305.jpg) · [Image 1](images/p305-0.jpeg)

![Page 305 with original visuals](pages/305.jpg)

</details>

<details>
<summary>Page 306</summary>

**Drawbacks of Monolithic Architecture?**

- Single Point of Failure A failure in one module can bring down the entire application.

- Technology Lock-In The entire application is usually tied to a single technology stack, making it harder to adopt new tools or frameworks.

- Tight Coupling Components are closely interlinked, so changes in one part can affect others and increase regression risks.

- Complex Deployment Even small changes require the entire application to be rebuilt and redeployed.

- Difficult Maintenance As the codebase grows, understanding, testing, and maintaining the system becomes increasingly hard.

- Server Load Concentration All components run together, consuming more resources and potentially overloading the server.

- Limited Scalability The application must be scaled as a whole, even if only one module needs more resources.

**Note:**

To overcome the limitations of Monolithic, we adopt a Microservices based Architecture approach.

[View page 306 in its original layout](pages/306.jpg)

</details>

<details>
<summary>Page 307 · includes visual material</summary>

**Introduction to Microservices**

- Microservices is not a technology

- It is not a programming language

- It is not a framework

- It is not an API

- Microservices is an architectural design pattern

- Microservice is an architecture style that structures an application as a

**collection of small, independent, and loosely coupled services.**

- Microservice design pattern can be implemented using any technology stack, allowing teams to build, deploy, and scale each service independently.

**Advantages of Microservices Architecture**

- Loosely Coupled Each service is independent, making it easier to develop, test, and deploy without affecting others.

- Reduced Server Load Services can be distributed across multiple servers, balancing the load and improving performance.

- Easier Maintenance Small, focused codebases make it simpler to identify and fix bugs or add new features.

[View page 307 in its original layout](pages/307.jpg) · [Image 1](images/p307-0.jpeg)

![Page 307 with original visuals](pages/307.jpg)

</details>

<details>
<summary>Page 308 · includes visual material</summary>

- No Single Point of Failure If one service fails, it does not crash the entire system, other services can continue to run.

- Technology Independent Different services can use different programming languages or databases best suited to their needs.

- Faster Delivery and Deployment Teams can work on individual services in parallel, enabling quicker releases and updates.

**Challenges with Microservices Architecture**

- Bounded Context Bounded context means identifying how many micro services we need to develop for one application and deciding which functionality we need to add in which micro service.

- Repeated Configurations Common configurations (e.g. data sources, Kafka, Redis etc.) often need to be duplicated across multiple services, leading to redundancy.

- Limited Visibility Since services are distributed, developers may not get exposure to or control over the entire application's functionality, reducing holistic understanding.

**Microservices Architecture**

- There is no fixed architecture for micro services development.

- The architecture can be customized based on the specific needs and requirements of the project.

- In Microservices Architecture, we commonly use several supporting components to manage service communication, configuration, discovery, security, and monitoring.

[View page 308 in its original layout](pages/308.jpg) · [Image 1](images/p308-0.png)

![Page 308 with original visuals](pages/308.jpg)

</details>

<details>
<summary>Page 309 · includes visual material</summary>

**Note: All components are optional and can be used based on project demand and they are**

not mandatory in every microservices setup.

**1. API Gateway**

- Acts as the entry point for all backend services.

- Handles routing, filtering, security and rate-limiting.

- Example: Spring Cloud Gateway, Netflix Zuul

**2. Service Registry (Service Discovery)**

- Keeps track of all service instances with their names, URLs, and status.

- Helps services discover each other without hardcoding URLs.

- Example: Eureka Server, Consul, Zookeeper

**3. Admin Server**

- Used to monitor and manage all services in one place.

- Displays Actuator endpoints like health, metrics, environment etc.

- Example: Spring Boot Admin Server

**4. Zipkin Server (Distributed Tracing)**

- Tracks request flow across multiple services.

- Helps identify slow services or bottlenecks.

- Example: Zipkin, Jaeger

[View page 309 in its original layout](pages/309.jpg) · [Image 1](images/p309-0.png)

![Page 309 with original visuals](pages/309.jpg)

</details>

<details>
<summary>Page 310</summary>

**5. Config Server**

- Externalizes all application config (YML/Properties).

- Supports centralized and environment-based config.

- Example: Spring Cloud Config Server

**6. Feign Client**

- Simplifies inter-service REST communication.

- Reduces boilerplate code for calling other services.

- Example: Spring Cloud OpenFeign

**7. Kafka Server (Message Broker)**

- Used for asynchronous communication between services.

- Based on Publish-Subscribe model.

- Example: Apache Kafka, RabbitMQ

**8. Redis Server (Cache)**

- Stores frequently used data in key-value format.

- Helps reduce database calls and improve speed.

- Example: Redis

**9. Circuit Breaker**

- Stops calling a service that’s repeatedly failing.

- Helps build fault-tolerant microservices.

- Example: Resilience4j, Hystrix

[View page 310 in its original layout](pages/310.jpg)

</details>

<details>
<summary>Page 311</summary>

**10. Load Balancer**

- Distributes traffic across multiple service instances.

- Improves availability and scalability.

- Example: Spring Cloud LoadBalancer, Netflix Ribbon, Nginx

**11. API Documentation**

- Auto-generates and visualizes API documentation.

- Allows testing APIs from the browser.

- Example: Swagger UI, Springdoc OpenAPI

**12. Security Server**

- Provides authentication and authorization for APIs.

- Supports login, roles, OAuth2, tokens, etc.

- Example: Spring Security, Keycloak, Okta

**13. Prometheus (Monitoring)**

- Collects metrics from services (CPU, memory, request counts).

- Helps in health monitoring and alerting.

- Example: Prometheus

**14. Grafana (Dashboard)**

- Displays visual dashboards and charts from Prometheus metrics.

- Used for real-time performance tracking.

- Example: Grafana

**15. ELK Stack (Logging)**

- Centralizes and visualizes logs from all services.

- Useful for debugging and tracking issues.

- Example: Elasticsearch + Logstash + Kibana

[View page 311 in its original layout](pages/311.jpg)

</details>

<details>
<summary>Page 312 · includes visual material</summary>

**When to Use Monolithic vs. Microservices Architecture**

**1. Application Size**

- Monolithic is ideal for small, simple apps or prototypes due to a single codebase and minimal setup.

- Microservices suit large, complex systems with scalable and modular design.

**2. Team Competency**

- Monolithic requires general development skills.

- Microservices need expertise in cloud architecture, APIs, containers, and distributed systems, challenging for teams lacking this experience.

**3. Infrastructure**

- Monolithic apps work on a single server.

- Microservices thrive in cloud environments, offering better scalability, fault tolerance, and high availability but require a robust setup and tooling.

**How to transition (Migrate) from a monolithic to a microservices architecture**

**1. Assess the Monolith**

- Understand the current system structure, modules, and dependencies.

- Identify pain points, performance bottlenecks, and tightly coupled components.

[View page 312 in its original layout](pages/312.jpg) · [Image 1](images/p312-0.jpeg)

![Page 312 with original visuals](pages/312.jpg)

</details>

<details>
<summary>Page 313</summary>

**2. Define Business Capabilities**

- Decompose the application based on business domains or bounded contexts (Domain-Driven Design).

- Each service should map to a single business capability (e.g. user management, billing, inventory, order, payment).

**3. Establish Microservices Infrastructure**

- Set up infrastructure for:

**o API Gateway**

**o Service Discovery (e.g. Eureka)**

o Configuration Management (e.g. Spring Cloud Config)

o Monitoring &amp; Logging (e.g. ELK stack, Prometheus, Grafana)

**o CI/CD pipelines**

o Containerization (Docker, Kubernetes)

**4. Strangle the Monolith (Strangler Fig Pattern)**

- Incrementally extract functionality one module at a time into microservices.

- Replace monolith functionality gradually while keeping the rest intact.

- Route specific requests to new microservices using API Gateway.

**5. Build Communication Between Services**

- Use REST APIs or Message Queues (e.g. RabbitMQ, Kafka) for communication.

- Design robust APIs, handle failure gracefully with circuit breakers (e.g., Resilience4j, Hystrix).

**6. Migrate Data Carefully**

- Prefer database per service.

- Use patterns like Event Sourcing or Change Data Capture to sync data.

- Avoid direct sharing of databases between services.

**7. Refactor Authentication and Authorization**

- Move to centralized auth (e.g., OAuth2, Keycloak).

- Implement token-based security for APIs (e.g., JWT).

[View page 313 in its original layout](pages/313.jpg)

</details>

<details>
<summary>Page 314</summary>

**8. Test Extensively**

- Do integration tests, and end-to-end testing.

- Validate service communication, failover, and data consistency.

**9. Monitor and Optimize**

- Continuously monitor service performance.

- Track logs, metrics, and failures to fine-tune deployments and architecture.

**10. Decommission the Monolith**

- Once all services are migrated and stable, retire the monolithic codebase.

[View page 314 in its original layout](pages/314.jpg)

</details>

<a id="src31"></a>

### PDF 315–325 · Kafka partitions, offsets and delivery

[Study chapter](#ch31) · [Study map](#start)

<details>
<summary>Page 315</summary>

**Apache Kafka**

**The problem:**

- You need a way to send data to a central place quickly.

- Since machines often break down, you also need a system that makes copies of your data, so these common failures don’t lead to downtime or lost information.

That is where Apache Kafka comes in as a powerful solution. It is a reliable messaging system, originally built by LinkedIn, that works on a publish-subscribe model - letting systems send and receive data efficiently and durably.

**Why use Kafka?**

- Apache Kafka allows multiple producers and consumers to work at the same time. This is different from many traditional queue systems, where once a message is read by one client, it is no longer available to others.

- Disk-Based retention:

- Consumers do not always have to process messages right away.

- Messages are saved to disk and stay there for a while, so they can be accessed later.

- There is no risk of losing data.

- Fast: Kafka is a good solution for applications that require a high throughput (large number of operation), low latency (less processing time) messaging solution. Kafka can write up to 2 million requests per second.

- Scalable: We can add more capacity while the system is still running, without causing any downtime.

- High Performance: Excellent performance under high load.

[View page 315 in its original layout](pages/315.jpg)

</details>

<details>
<summary>Page 316 · includes visual material</summary>

Why is Kafka fast?  - Very Important Question from Interview point of view

- Zero Copy: Basically, Kafka calls the OS kernal directly rather than at the application layer to move data fast.

Normal Copy                                                            Zero Copy

- Batch data in chunks: Kafka is all about batching the data into chunks. This minimises cross machine latency with all the buffering/copying that accompanies this.

- Avoids Random Disk Access: Kafka is designed to access the disk in sequential manner. This enables it to get similar speeds from a physical disk compared with memory.

- Can scale Horizontally: The ability to have thousands of partitions for a single topic spread among thousands of machines means Kafka can handle huge loads.

**Compared to other message queue systems**

[View page 316 in its original layout](pages/316.jpg) · [Image 1](images/p316-0.png) · [Image 2](images/p316-1.jpeg) · [Image 3](images/p316-2.jpeg)

![Page 316 with original visuals](pages/316.jpg)

</details>

<details>
<summary>Page 317 · includes visual material</summary>

**Kafka Use Cases**

- Activity tracking: The original use case for Kafka, designed at LinkedIn, is that of user activity tracking.

- Messaging: where applications need to send notifications to users. Those can produce messages without needing to be concerned about formatting. Then another application can read all the messages and handle them consistently.

- Metrics and logging

- Commit log: Database changes can be published to Kafka and applications can easily monitor this stream to receive live updates as they happen.

- Stream processing: Kafka is extremely good for streaming and processing huge datasets.

**Kafka architecture**

**Broker**

Kafka is a message broker. A broker is an intermediary that brings together two parties that don't necessarily know each other for a mutually beneficial exchange.

**Log**

Is a file that Kafka appends incoming records to. A log is an append-only, totally ordered sequence of records ordered by time

Configuration setting log.dir, specifies where Kafka stores log data on disk.

[View page 317 in its original layout](pages/317.jpg) · [Image 1](images/p317-0.png) · [Image 2](images/p317-1.jpeg)

![Page 317 with original visuals](pages/317.jpg)

</details>

<details>
<summary>Page 318 · includes visual material</summary>

**Topics**

Topics are logs (group of messages) that are separated by topic name. Think, topics as labelled logs. The closest analogies for a topic are a database table or a folder in a filesystem.

**Topic examples are:**

- orders

- payments

- delivery

- payments

To help manage the load of messages coming into a topic. Kafka use partitions

Topics are broken down into a number of partitions. (Default is 10)

Partitions are the way that Kafka provides redundancy and scalability. Each partition can be hosted on a different server, which means that a single topic can be scaled horizontally across multiple servers.

**Partitions**

- Help increasing throughput

- Allows topic messages to be spread across several machines so that the capacity of a given topic isn't limited to the available disk space one server.

[View page 318 in its original layout](pages/318.jpg) · [Image 1](images/p318-0.png) · [Image 2](images/p318-1.png)

![Page 318 with original visuals](pages/318.jpg)

</details>

<details>
<summary>Page 319</summary>

**Partitions group data by key**

- When a message is sent to kafka, we can specify a key option for that message.

- If the key (key will be discussed in the next section) is not null. Kafka uses the following formula to calculate which partition the message will be sent to.

- Records with the same key will always be sent to the same partition and in order. This is famous Interview Question.

**Important characteristics of Kafka**

- Kafka stores and retrieves message from topic. Doesn't keep any state of producers or consumers.

- Messages are written into Kafka in batches. A batch is just a collection of messages, all of which are being produced to the same topic and partition.

**Producers and Consumers**

**Producers**

Producers create new messages. In other publish/subscribe systems, these may be called publishers or writers. A message will be produced to a specific topic.

- The producer does not care what partition a specific message is written to and will balance messages over all partitions of a topic evenly. → Interview Question

- In some case, the producer will direct messages to specific partitions using message key. Messages with a specified message key will be ensured to come in the right order in a partition. Producer -&gt; message(key, value) -&gt; Kafka

// Kafka choose a partition by using the formula

target\_partition = hashCode(key) % number of partitions

[View page 319 in its original layout](pages/319.jpg)

</details>

<details>
<summary>Page 320 · includes visual material</summary>

**Consumer**

Consumers read messages. In other publish/subscribe systems, these may be called subscribers or readers.

- The consumer subscribes to one or more topics and reads the messages in the order in which they were produced.

- The consumer keeps track of which message it has already consumed by keeping track of the offset of messages.

The offset is a simple integer number that is used by Kafka to maintain the current position of a consumer.

[View page 320 in its original layout](pages/320.jpg) · [Image 1](images/p320-0.jpeg) · [Image 2](images/p320-1.png)

![Page 320 with original visuals](pages/320.jpg)

</details>

<details>
<summary>Page 321 · includes visual material</summary>

**Consumer group**

- Consumers groups used to read and process data in parallel.

Question - How consumers can read data in parallel without duplicate reads?

Kafka provide a simple solution for this problem.

- A partition can only be consumed by one consumer at a time.

- But a consumer can consumer multiple partitions parallelly.

**4 Consumers and 4 Partitions                                                     1 Consumer and 4 Partitions**

**2 Consumer and 4 Partitions**

**4 Consumer and 4 Partitions**

[View page 321 in its original layout](pages/321.jpg) · [Image 1](images/p321-0.png) · [Image 2](images/p321-1.jpeg) · [Image 3](images/p321-2.jpeg) · [Image 4](images/p321-3.jpeg) · [Image 5](images/p321-4.jpeg)

![Page 321 with original visuals](pages/321.jpg)

</details>

<details>
<summary>Page 322 · includes visual material</summary>

Question: How can we read messages in parallel from the same partition?

**Flow of sending a message**

- Create a ProducerRecord, which must include the topic we want to send the record to and a value. Optionally, we can also specify a key and/or a partition.

- Then Serialized the key and value objects to ByteArrays so they can be sent over the network

- Data is sent to a partitioner. The partition check if ProducerRecord has a specifed partition option. If yes, it doesn't do anything an reply the partition we specify. If not, the partitioner will choose a partition for us.

- Once a partition is selected, the producer then add the record to a batch of records that will also be sent to the same topic and partition.

- When broker receives the messages, it sends back a response.

- If the messages were successfully writtent to Kafka, return a RecordMetatData object contains &lt;topic, partition, offset&gt;

- If the number of consumers in a group exceeds the number of partitions in a topic.

- Then there will be some idle consumer and get no messages at all

- You can create a new consumer group for each application that needs all the messages from one or more topics

[View page 322 in its original layout](pages/322.jpg) · [Image 1](images/p322-0.jpeg) · [Image 2](images/p322-1.jpeg)

![Page 322 with original visuals](pages/322.jpg)

</details>

<details>
<summary>Page 323 · includes visual material</summary>

- If failed, the broker will return an error. The producer may retry sending the message a few more times before giving up and returning an error.

**Interview Question &amp; Answers**

**1. Explain the ISR (In-Sync Replica) mechanism in Kafka. Why is it important for durability?**

Hint: ISR tracks replicas that have fully caught up with the leader. Data is only acknowledged when written to all ISR members.

**2. How does Kafka handle message ordering and what configurations impact this?**

Hint: Ordering is guaranteed per partition. Use a consistent partitioning key. Partition count and key strategy affect order.

**3. Describe how Kafka achieves high throughput and low latency.**

Hint: Kafka uses sequential disk writes, batching, zero-copy.

[View page 323 in its original layout](pages/323.jpg) · [Image 1](images/p323-0.png)

![Page 323 with original visuals](pages/323.jpg)

</details>

<details>
<summary>Page 324</summary>

**4. What are Kafka exactly-once semantics (EOS)? How do you implement them?**

Hint: EOS ensures no duplicates or message loss. Use transactions with idempotent producers and configured brokers.

**5. Describe the role of the \_\_consumer\_offsets topic.**

Hint: Stores committed offsets for consumer groups. Enables fault-tolerant and recoverable consumption.

**6. How do Kafka partitions affect consumer scalability and performance?**

Hint: More partitions = more parallelism. But too many can impact broker memory and leadership overhead.

**7. What happens when a Kafka broker goes down? How is data availability maintained?**

Hint: Partitions on that broker are re-elected on ISR replicas. Availability depends on replication factor and ISR.

**8. Explain the difference between Kafka producers with acks=0, acks=1, and acks=all.**

Hint: Controls when a write is acknowledged. 0 = no wait, 1 = leader only, all = all ISR replicas.

**9. What is the role of Zookeeper in Kafka?**

Hint: Zookeeper manages cluster metadata and controller election.

**10. How do Kafka Connect and Kafka Streams differ? When would you use each?**

Hint: Connect = ETL integration tool, Streams = library for stream processing in your app.

**11. Describe how you would design a Kafka topic schema strategy to support**

**backward/forward compatibility.**

[View page 324 in its original layout](pages/324.jpg)

</details>

<details>
<summary>Page 325</summary>

Hint: Use Avro/Protobuf with Schema Registry. Maintain schema evolution rules (add optional fields, don’t remove required ones).

**12. How would you monitor and tune Kafka for performance (producers, brokers,**

**consumers)?**

Hint: Use JMX metrics, Prometheus/Grafana, and monitor lag, throughput, GC, disk I/O. Tune batch size, linger.ms, fetch size, etc.

**13. What are the implications of using a high number of partitions in a Kafka topic?**

Hint: Helps parallelism but increases metadata overhead, leader election time, and Zookeeper load.

**14. Explain the rebalancing process in Kafka consumer groups. How can it be optimized?**

Hint: Rebalancing happens when group membership or topic partitions change. Use cooperative rebalancing to reduce impact.

**15. What strategies do you use to avoid message duplication or data loss in Kafka**

**pipelines?**

Hint: Use idempotent producers, transactions, acknowledgments (acks=all), and proper offset management.

[View page 325 in its original layout](pages/325.jpg)

</details>

<a id="src32"></a>

### PDF 326–334 · Distributed data, CQRS and sagas

[Study chapter](#ch32) · [Study map](#start)

<details>
<summary>Page 326</summary>

**Introduction**

The purpose of this guide is to help you with architectural patterns followed while designing Microservices architecture.

**Abstract**

This document aims to provide basic know-how of the ‘Microservices Design Patterns.’ We aim to provide a reference document for design patterns to be used when any application is designed using Microservices architecture.

We aim to publish this whitepaper as a ready reference to ten highly used design patterns related to Microservices in a detailed fashion.

**Introduction to Microservices**

Microservices are self-contained and independent deployment modules. In Microservices, the application is divided into independent modules based on business domains. Microservices are designed based on Domain Driven Design (DDD), which says the application should be modeled around independent modules with bounded context for the specific business do- main. As we now have independent modules, we have faster rollout and quicker release cycles. All the modules can be worked on in parallel, and any changes will only affect that specific module. Therefore, Continuous Integration (CI) &amp; Continu- ous Delivery (CD) are key advantages of using Microservices architecture.

As Monolithic applications pose their own set of challenges, here are four main concepts that describe the importance of Microservices architecture over Monolithic architecture. Some of the key points about Microservices are:

1. Loosely coupled components designed around business domains

2. Application can be distributed across different clouds and data centers

3. Change management is easy in Microservices In short, the Microservices architectural style is an approach to developing a single application as a suite of small services, each running in its own process and communicating with lightweight mechanisms, often an HTTP resource API. These services are built around business capabilities and are independently deployable by fully automated deployment machinery.

**– Martin Fowler**

**Microservices Design Patterns and Principles**

[View page 326 in its original layout](pages/326.jpg)

</details>

<details>
<summary>Page 327 · includes visual material</summary>

**Microservices Design Patterns and Principles**

As we now know, Microservices are independent components that encapsulate business domains. If applications are archi- tected using Microservices design principles and patterns, then the application is highly scalable. So, let's list down the princi- ples in which the Microservices architecture has been built.

1. Scalability

2. Flexibility

3. Independent and autonomous

4. Decentralized governance

5. Resiliency

6. Failure isolation

7. Continuous delivery through the DevOps

While adhering to the principles mentioned above, there are some standard sets of problems &amp; complex scenarios that archi- tects and developers need to address. In addressing such common problems, statements bring proven solutions to the table, which become patterns. Here are a few high-level patterns that are used around Microservices.

[View page 327 in its original layout](pages/327.jpg) · [Image 1](images/p327-0.png)

![Page 327 with original visuals](pages/327.jpg)

</details>

<details>
<summary>Page 328 · includes visual material</summary>

Picture Reference: https://microservices.io/patterns/microservices.html

We will cover the most used and discussed design patterns in detail, along with use cases. Here is the list of design patterns that will be covered:

1. Database per Microservices

2. CQRS

3. Event Sourcing

4. Saga

5. BFF

6. API Gateway

7. Strangler

8. Circuit Breaker

9. Externalized Configuration

10. Consumer-Driven Contract Tracing

[View page 328 in its original layout](pages/328.jpg) · [Image 1](images/p328-0.png)

![Page 328 with original visuals](pages/328.jpg)

</details>

<details>
<summary>Page 329 · includes visual material</summary>

**Database per Microservices**

Microservices are generally independent and loosely bound components. So, to achieve this independent nature, every Microservice must have its own database so that it can be developed and deployed independently.

Let’s take the example of an e-commerce application. We will have product, ordering and SKU Microservices that each service interacts (store and retrieve) with data from their own databases. Any changes to one database don’t impact other Microservices.

Other Microservices can’t directly access each independent database. Each component’s persistent data can only be ac- cessed via APIs. So, Database per Microservices provides many benefits, especially to evolve rapidly and support massive scaling as they make each Microservice independent.

**Database changes can be made independently without impacting other**

**Microservices:**

- Each database can scale independently

- Microservices domain data is encapsulated within the service

- If one of the database servers is down, this will not affect other services

Also \*Polyglot data persistence gives the ability to select the best-optimized storage needs per Microservices. So, we can use this as an example - an e-commerce application with Microservices, as mentioned earlier. Here are the optimized choices:

- The product Microservices use a NoSQL document database for storing catalog-related data, which is storing JSON objects to accommodate high volumes of read operations

- The shopping cart Microservices use a distributed cache that supports its simple, key-value datastore

- The ordering Microservices use a relational database to accommodate the rich relational structure of its underlying data

[View page 329 in its original layout](pages/329.jpg) · [Image 1](images/p329-0.png)

![Page 329 with original visuals](pages/329.jpg)

</details>

<details>
<summary>Page 330 · includes visual material</summary>

Because of the ability to scale and high availability, NoSQL databases are getting highly popular and are widely used in enter- prise applications nowadays. Also, their support for unstructured data gives flexibility to developments on Microservices components.

**CQRS Design Pattern**

CQRS stands for Command and Query Responsibility Segregation. It is one of the most widely used patterns for querying the database in Microservices architecture. CQRS is very handy when we need to eliminate complex queries involving inefficient joins. This pattern promotes the complete separation of read and write concerns in the database.

Traditionally, in Monolithic or SOA architecture, we have a single database for the entire application, and these databases will respond to both read and write requests. As the application becomes more complex over time, reading and writing to the database become non-performant. Sometimes, it has been observed that some applications follow an active-passive database model. However, even then, only one database copy is active at a time, so performance issues still persist.

For instance, in the case of database reads, if an application requires a query that needs to join more than ten tables, it can lead to locking the database due to the latency of query computation. Similarly, when writing to the database, we may need to perform complex validations and process lengthy business logic for some CRUD operations, which can also cause the locking of database operations.

So, reads and writes to the database are different operations for which separate strategies can be defined. To achieve this, CQRS offers to use “separation of concerns” principles and separate reads and writes into two databases. By this principle, we can use different databases for reading and writing database types, like using NoSQL for reading and using a relational database for CRUD operations.

So, another factor that is considered here is the nature of the application. If the use cases of your application mostly need to read the data in comparison to writing, then your application is a read-intensive application. So accordingly, you should focus

[View page 330 in its original layout](pages/330.jpg) · [Image 1](images/p330-0.png)

![Page 330 with original visuals](pages/330.jpg)

</details>

<details>
<summary>Page 331</summary>

and choose your read and write databases. So here, CQRS separates reads and writes into different databases, where commands perform the creation or updating of data, and queries perform read data.

Commands are actions with some defined operations like “add the item to bucket” or “check my balance.” So, commands can be published via message brokers, which help applications process them in an async manner. Queries never modify the database. Queries always return the JSON data with DTO objects. In this way, we can isolate the Commands and Queries.

**How to Sync Databases with CQRS?**

When we segregate read and write concerns in two different databases, the primary consideration is to sync these two data- bases properly. So, both databases should always be synced.

This can be achieved using Event Driven Architecture. As per Event Driven Architecture, when an update command is issued to the write database, it will publish an update event using message broker systems, and this will be consumed by the read database, which will pull the latest changes from the write database to keep the read database in sync.

But this option creates a consistency issue because the data would not be reflected immediately since async communication is implemented with message brokers. This will operate the principle of “eventual consistency.”  Eventual consistency is a property of distributed computing systems such that the value for a specific data item will, given enough time without up- dates, be consistent across all nodes. The read database eventually synchronizes with the write database, which will take some time to sync.

So, if we return to our read and write databases in the CQRS pattern when you start on the design, you can initially create a read database from the replicas of the write database. Also, as we have separate read and write databases, it means that both are scalable independently.

**Event Sourcing**

With CQRS, as reads and writes are separated, we need to keep both the database in sync as well, which is achieved using Event-Driven Architecture. But any failure in this sync or any loss of event can make data inconsistent in one of the databases, so to overcome this scenario, Event Sourcing is used. In Event Sourcing, apart from publishing the events on message broker systems, we store the events in the write database, and this event is stored in a single source of truth. In case of failure, events can be replayed, which will help keep data consistent.

Let's understand Event Sourcing with an example. Suppose there is a user’s table and a user updates their details. Usually, the updated details will override the existing values. This is generally how most applications work, i.e., they always store the entity’s current state.

But with the Event Sourcing pattern, it is changing. Instead of storing just the latest state, we store all operations in the database. The Event Sourcing pattern suggests saving all events into the database with a sequential order of data events. This events database is called an event store.

So, the event store is considered as a single source of truth for the data. After that, these event stores are converted to a read database using the materialized views. This conversion operation can also be handled by publish/subscribe patterns with events published through message broker systems. Moreover, this event list gives us the ability to replay events at a given timestamp. This allows us to build the latest status of data in case of any failure.

Let’s take the use case of a shopping cart for our e-commerce application, where we applied CQRS and Event Sourcing. As you can see in the image below, for the shopping cart, every user’s actions are recorded in the event store with appended events. All these events are combined and summarized on the read database with denormalized tables into materialized view database.

[View page 331 in its original layout](pages/331.jpg)

</details>

<details>
<summary>Page 332 · includes visual material</summary>

By applying these patterns, we can query the latest status of the shopping cart using materialized views, which are used to create a read database. Instead of storing actual data, it stores sequential events that denote user actions, allowing us to know the history of actions the user has taken with timestamps. This enables us to retrieve the status of shopping cart data at any point in time. We can use event store write databases with Azure Cosmos DB, Cassandra, Event Store databases, etc.

**SAGA**

Usually, Microservices are designed around business domains, so the application is divided into multiple Microservices. However, there is a challenge, as now, any transaction will also be distributed across the services. To handle this distributed transaction scenario Saga pattern is used.

The Saga design pattern is used for managing data consistency in the case of distributed transactions. The Saga pattern tends to create a set of transactions that update each Microservice sequentially and publish an event to trigger the following transaction for the next Microservices. If the transaction fails at any step or service, then the Saga patterns trigger to rollback event, which basically does reverse operations in each of the Microservices.

A saga is a sequence of local transactions. Each local transaction updates the database and publishes a message or event to trigger the next local transaction in the saga. If a local transaction fails because it violates a business rule, then the saga executes a series of compensating transactions that undo the changes that were made by the preceding local transactions.

There are two options for how SAGA is implemented:

- Choreography - Each local transaction publishes domain events that trigger local transactions in other services

- Orchestration - An orchestrator (object) tells the participants what local transactions to execute

[View page 332 in its original layout](pages/332.jpg) · [Image 1](images/p332-0.png)

![Page 332 with original visuals](pages/332.jpg)

</details>

<details>
<summary>Page 333 · includes visual material</summary>

**Choreography-based saga**

Here is the e-commerce service using events to implement choreography-based SAGA.

Choreography enables the implementation of the saga pattern by applying publish-subscribe principles. With choreography, each Microservice executes its own local transactions and publishes events to a message broker system that triggers local transactions in other Microservices.

In the above diagram, the order service receives a post request for an order at step 1 and updates the local database. Then, it publishes the ‘order created’ event on the order event channel. At the same time, the customer service is a subscriber to the order event channel and will receive an event notification. On receiving notification, customer service triggers its own local tasks, like checking if the customer has appropriate credits or not and then reserving credits for the order for which the notification was received. Once done, it will either emit a ‘credit reserved’ or ‘credit limit exceeded' event in the customer event channel, which is subscribed by the order service. This is how the entire distributed transaction works.

For fewer services, this flow works well. Still, suppose the number of services are more. In that case, it becomes complex, and apart from its own local tasks, each service has the additional responsibility of emitting &amp; consuming events as well, which makes things furthermore complex, and that’s where the Orchestration-based saga will solve the issue.

**Orchestration Based Saga**

[View page 333 in its original layout](pages/333.jpg) · [Image 1](images/p333-0.png) · [Image 2](images/p333-1.png)

![Page 333 with original visuals](pages/333.jpg)

</details>

<details>
<summary>Page 334</summary>

The Orchestrator-based saga also operates on events, but the responsibility for emitting events and ensuring the atomicity of transactions shifts from the services themselves to the orchestrator. Orchestrator commands services to execute local transactions. The orchestrator acts as an agent who tells services to execute local transactions and maintains the status of the complete transaction.

In the above diagram, the order service receives a post request for placing an order at step 1. Order service will initiate a transaction here and create a saga orchestrator. This orchestrator will ask the order service to create an order in the pending state. Now the orchestrator will send a “Reserve credit” command to customer service. Customer service will reserve credit and send the status of its local transaction channel, which the orchestrator consumes. Now, if the orchestrator receives a positive status from customer service, it will ask the order service to update the order status from “pending” to “In-Progress.” But, if the credit is not reserved, then the entire transaction will be rolled-back from the order and customer service. As the orchestrator now takes care of emitting events, this type of implementation is suitable for complex workflows involving many services. New services might also be added in the future. Since the orchestrator controls every transaction, there is less chance of getting into cyclical dependency.

Use the Saga pattern when you need to:

- Ensure data consistency in a distributed system without tight coupling

- Roll back or compensate if one of the operations in the sequence fails

**BFF (Backend for Frontend)**

As and when an application is designed in Microservices architecture, there may be cases where data to be displayed in the frontend, be it web or mobile, might be coming from multiple services. In such cases, it becomes the responsibility of the frontend team to transform and aggregate responses from multiple Microservices. However, there are a few challenges with this approach:

- The frontend team needs to take care of a lot of transformations and aggregations

- Also, the browser or mobile app interface will use more resources for rendering the page

BFF patterns solve these challenges by introducing an intermediate layer between frontend and backend services. The BFF layer acts as a proxy that will call all backend services, aggregate and transform the response as per the needs of the frontend, and expose ready-to-consume responses that best fit the frontend. Therefore, there will be very minimal logic on the frontend. Hence, a BFF helps to streamline the data formatting process and takes up the responsibility of providing a well-focused response for the frontend to consume.

[View page 334 in its original layout](pages/334.jpg)

</details>

<a id="src33"></a>

### PDF 335–340 · Gateway, BFF and resilient releases

[Study chapter](#ch33) · [Study map](#start)

<details>
<summary>Page 335 · includes visual material</summary>

**Here is an example showing BFF:**

Ideally, the front-end team will be responsible for managing the BFF in most cases. A single BFF is focused on a single UI and that UI only. As a result, it will help us keep our frontends simple and see a unified view of data through its backend.

Usage of BFF again depends on the needs and architectural requirements. If the application you are designing or migrating to Microservices is simple, where each service has its own UI, then BFF is not needed. However, if the application has a complex functionality that involves multiple third-party integrations and front-end screens need to show processed data from multi- ple services, BFF is the best fit. Also, if the client’s requirement is around optimal rendering of the frontend and backend, and you have complex Microservices, a BFF is suitable to use.

Furthermore, there can be multiple BFFs in the application depending on the needs and requirements of the application. In a scenario where the same backend code serves both web and mobile, where each shows data differently, there can be one BFF layer for the web and one BFF layer for mobile.

To conclude, implementing these patterns should be done judiciously, and code duplication should be avoided.

[View page 335 in its original layout](pages/335.jpg) · [Image 1](images/p335-0.png) · [Image 2](images/p335-1.png)

![Page 335 with original visuals](pages/335.jpg)

</details>

<details>
<summary>Page 336 · includes visual material</summary>

**API Gateway**

If we need to build a large, complex Microservices-based application with multiple clients, we can use the API gateway pattern. This pattern applies to distributed systems and acts as a reverse proxy or gateway routing for requests coming in from clients. API gateway acts as communication between the client and underlying services and serves as a single-entry point to the system while abstracting the underlying architecture. It also provides cross-cutting concerns like authentication, SSL termination, and caching.

So, as you can see, the API gateway provides a single entry point to multiple services. There are some things that we need to make sure of while using this pattern.

If there is only one node acting as an API gateway, there is a chance it will become a single point of failure. This situation needs to be handled, as if more complex logic is added to the API Gateway, it will become an anti-pattern. As the usage of this pattern grows,  it is advised to deploy multiple API Gateways for multiple services based on the use case and the number of services.

In summary, we need to be cautious about using a single API Gateway, as it should be decided based on the business context of the client applications. Ideally, it is not advised to have one API gateway for all the internal Microservices.

**Strangler Pattern**

The Strangler Pattern is a methodology used in Microservices architecture to gradually migrate a Monolithic application to a Microservices-based architecture. This pattern is useful when the application is too large and complex to migrate simultane- ously.

The Strangler Pattern involves designing a new set of Microservices that gradually take over the functionality of the Mono- lithic application. Initially, all requests for specific functionality are divided between the traditional Monolith and the new Microservice to cater to the same functionality. Over time, as the Microservices mature, they start to handle more of the traffic, and the Monolithic application handles less. Slowly, the entire complex Monolith will be replaced by more agile and scalable Microservices.

[View page 336 in its original layout](pages/336.jpg) · [Image 1](images/p336-0.png)

![Page 336 with original visuals](pages/336.jpg)

</details>

<details>
<summary>Page 337 · includes visual material</summary>

**The Strangler Pattern follows these basic steps:**

- Identify the functionality of the Monolithic application around the business domain that can be converted to a Microservice

- Create a new set of Microservices from scratch to handle the identified functionality

- Then, we must configure partial traffic to the new Microservices using an API gateway or any proxy server

- Over a period, gradually increase the traffic to the Microservices while decreasing the traffic to the Monolithic application

- Keep monitoring the performance of the new Microservices and adjust the traffic accordingly

- Eventually, route entire traffic to Microservices and bring down the entire Monolithic service

**Circuit Breaker**

The Circuit Breaker Pattern is a technique used in Microservices architecture to improve the resilience and reliability of dis- tributed systems. The basic idea behind the circuit breaker is very simple. You wrap a function call in a circuit breaker object, which monitors it for failures. Once the failures reach a certain threshold, the circuit breaker trips and all further calls to the circuit breaker return an error, with any further calls skipped. The Circuit Breaker can also be configured to handle failures in different ways, such as returning a default value or a cached response.

[View page 337 in its original layout](pages/337.jpg) · [Image 1](images/p337-0.png)

![Page 337 with original visuals](pages/337.jpg)

</details>

<details>
<summary>Page 338 · includes visual material</summary>

**Here are the basic steps involved in the Circuit Breaker Pattern:**

- Identify the Microservices that need to communicate with each other

- Add a Circuit Breaker between the Microservices

- Add configurations to monitor the status of the Microservices and detect failures

- If a Microservice fails to respond, the Circuit Breaker can prevent further requests to the Microservice and handle the fail- ure in an appropriate way

- In some cases, the default response is also configured, which will help to handle failures gracefully.

**Externalized Configuration**

In Microservices architectures, systems are divided into multiple Microservices, each one running in its own container. Each process can be deployed and independently scaled, which means there may be many instances of the same microservice running at a specific time.

Let’s say we want to modify the configurations for a microservice that has been replicated almost a hundred times. If the configuration for this microservice is packaged with the service itself, we need to do deployment again for each in- stance running. This can lead to an inconsistent state as there are high chances that a few instances still need to upgrade to a new build and are still running on old configurations. Therefore, it is advised that services share the external configuration.

[View page 338 in its original layout](pages/338.jpg) · [Image 1](images/p338-0.png)

![Page 338 with original visuals](pages/338.jpg)

</details>

<details>
<summary>Page 339 · includes visual material</summary>

It works by keeping the configurations in an external store, such as a database, file system, or environment variables. When the Microservice is deployed and started, it loads the configuration from the external source. At runtime, if configuration changes occur, those are generally reloaded by Microservices without any new deployments.

**Consumer-Driven Contract Tracing**

This pattern can be referred to as the test-driven development pattern for the development of Microservices. The pattern suggests taking a design-first approach where negotiation on the expected response between provider and consumer de- cides the best possible outcome. The developers of a consumer service write “contracts” specifying the responses they ex- pect from the requests made to a service provider. It is “consumer-driven” because the consumer’s developers drive the writing of the contract and lead the negotiations with the provider’s developers.

The contract is typically a JSON or XML file that the developers and their services (consumer and provider) can access. One of the main benefits of consumer-driven contract testing is that it allows collaboration from the start between service providers and consumers. It also helps service developers to understand the requirements and expectations of consumers in a proac- tive manner.

Another benefit of CDCT is that it helps to prevent integration issues between services. By defining the contract up front, both the consumer and provider can ensure they are on the same page, saving many testing cycles as well.

**Here are the steps to implement CDCT:**

1. Define the contract: The consumer of a service should define the contract that the service provider must follow. This should include the expected input and output of the service, as well as any other requirements that the consumer has.

2. Implement the contract: The service provider should implement the contract and ensure that their service meets the re- quirements.

3. Run tests: The service provider should then run test cases to ensure the service meets the requirements. This can include both unit tests and integration tests.

4. Publish the contract: Once the service provider has implemented the contract and passed their tests, they should publish the contract to the consumer.

[View page 339 in its original layout](pages/339.jpg) · [Image 1](images/p339-0.png)

![Page 339 with original visuals](pages/339.jpg)

</details>

<details>
<summary>Page 340 · includes visual material</summary>

5. Verify compatibility: Consumers can then verify that they got what was agreed upon.

**Conclusion**

With the increase in the usage of Microservices-based architecture, complexities arise in managing scalability or handling distributed services' transactions. However, a set of defined patterns, which have been tested repeatedly, give solutions to problems that are very common for Microservice-based architectures. Knowing each pattern provides good insight into how Microservices architecture handles performance, scalability, agility, and maintainability. We hope that the few patterns de- scribed above provide good insight for you.

[View page 340 in its original layout](pages/340.jpg) · [Image 1](images/p340-0.png)

![Page 340 with original visuals](pages/340.jpg)

</details>

