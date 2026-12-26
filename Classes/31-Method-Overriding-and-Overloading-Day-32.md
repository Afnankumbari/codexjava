<a id="lesson-31"></a>

## 31 - Method Overriding and Overloading - Day 32

[← Previous](30-Abstraction-Day-31.md) · [Class index](README.md) · [Next →](32-Polymorphism-Day-33.md)

**📖 What are overloading and overriding?**

**Overloading** means using one method name with different parameter lists. **Overriding** means a child supplies its own version of an inherited instance method.

The compiler chooses an overload. At runtime, the actual object decides which override runs.

**💡 Example** — The methods `print(int)` and `print(String)` are overloads. A child that replaces its parent's `print(int)` overrides it.

# ☕ Method overriding and overloading day 32


**Predict the output.** A student wrote `OTT ot = new Hotstar()` and called `ot.playDrama()`. Why did Java print the parent’s message? The answer depends on one keyword. See Program 3.

> **Coverage.** These notes follow the auto-generated captions from the opening discussion to the final questions. I checked the screen previews, but full playback buffered and the editor text was too small to verify. Programs are runnable reconstructions of the spoken examples, with extra tests labelled separately. Exact screen-only lines may be missing. Conversations are paraphrased. Outputs were generated on Java 21.

[Overriding](#lesson-31-override) · [Static and private methods](#lesson-31-static) · [Overloading](#lesson-31-overload) · [String examples](#lesson-31-string) · [Final doubts](#lesson-31-doubts) · [Revision](#lesson-31-revision)

<a id="lesson-31-override"></a>
## 1. 🏦 From inheritance to overriding

Sir noticed low attendance, waited briefly and invited doubts about abstraction. He then returned to the bank hierarchy from inheritance.

**Inheritance** allows a subclass to acquire eligible members of its superclass. **Method overriding** lets a subclass provide a specialized implementation of an inherited instance operation while preserving a compatible method contract.

The bank already knows how to open an account. A savings account may need different checks.

The caller still supplies a name and an opening amount.

That stable operation is the contract.

The checks inside the method are the implementation.

```mermaid
classDiagram
    Account <|-- SavingAccount
    Account <|-- JanDhanAccount
    class Account {
        int minimumBalance
        openAccount(String name, int amount)
    }
    class SavingAccount {
        int minimumBalance
        openAccount(String name, int amount)
    }
    class JanDhanAccount {
        int minimumBalance
        openAccount(String name, int amount)
    }
```

Sir first floated ₹1,000 versus zero, then used ₹10,000 for a regular account, ₹2,000 for savings and zero for Jan Dhan. These are illustrative classroom values.

### Program 1 · Same operation, different requirements

```java
class AccountDemo {
    public static void main(String[] args) {
        Account[] accounts = {new Account(), new SavingAccount(), new JanDhanAccount()};
        for (Account a : accounts) a.openAccount("Afnan", 2000);
        Account ref = new SavingAccount();
        System.out.println(ref.minimumBalance);
        System.out.println(((SavingAccount) ref).minimumBalance);
    }
}
class Account {
    int minimumBalance = 10000;
    public void openAccount(String name, int amount) {
        System.out.println("Regular " + name + " " + (amount >= minimumBalance));
    }
}
class SavingAccount extends Account {
    int minimumBalance = 2000;
    @Override public void openAccount(String customer, int initialBalance) {
        System.out.println("Savings " + customer + " " + (initialBalance >= minimumBalance));
    }
}
class JanDhanAccount extends Account {
    int minimumBalance = 0;
    @Override public void openAccount(String name, int amount) {
        System.out.println("Jan Dhan " + name + " " + (amount >= minimumBalance));
    }
}
```

**Output**

```text
Regular Afnan false
Savings Afnan true
Jan Dhan Afnan true
10000
2000
```

**Execution walkthrough**

1. The array stores three references of type `Account`. Each points to a different kind of object.
2. The loop uses the same method name and argument types on every pass.
3. Java selects the instance implementation using the actual object. Each body compares the amount with the field declared in that class.
4. The last two prints read fields on the **same object**. Changing the reference expression’s type changes which field Java selects.

| Actual object | Calculation | Result |
|---|---|---|
| Account | 2,000 ≥ 10,000 | false |
| SavingAccount | 2,000 ≥ 2,000 | true |
| JanDhanAccount | 2,000 ≥ 0 | true |

**Important correction from the closing discussion.** Variables cannot be overridden.

Declaring the same field name in a subclass **hides** the inherited field.

Assigning a new value to an inherited field without redeclaring it simply updates that field.

```mermaid
flowchart TD
    R["Account ref"] --> O["One SavingAccount object"]
    O --> A["Account.minimumBalance = 10000"]
    O --> S["SavingAccount.minimumBalance = 2000"]
    R -.-> M["openAccount selects SavingAccount body"]
    style S fill:#dcfce7,color:#14532d
    style A fill:#dbeafe,color:#172554
```

**Extra design tip.** The duplicate fields expose the interview trap.

In program code, keep one private balance requirement initialized through a constructor, or provide a method that returns the required minimum.

If only the number varies, one shared comparison is enough.

## 2. 📋 Sir’s overriding checklist

A **parameter** is a variable in the declaration.

An **argument** is the value or expression passed during a call.

For these non-generic examples, the **method signature** is the method name and ordered parameter types.

| Check | Parent | Child | Result |
|---|---|---|---|
| Method spelling and case | `openAccount` | `openAcount` | Different name |
| Parameter count | `(String, int)` | `(String)` | Different signature |
| Parameter order | `(String, int)` | `(int, String)` | Different signature |
| Parameter type | `(String, int)` | `(String, String)` | Different signature |
| Parameter names | `String name, int amount` | `String x, int y` | Valid match |
| Return type | `void` | `int` | Incompatible |
| Access | `public` | `protected` | Too restrictive |

Sir described a parent implementation with 100 lines and a child implementation with 200. The number of lines is irrelevant. The child can implement different logic while keeping the call compatible.

### Access can stay the same or become wider

| Parent method | Permitted access in override |
|---|---|
| Public | Public |
| Protected | Protected or public |
| Package-private, inherited within the package | Package-private, protected or public |
| Private | No override |

**Student — Can I override across packages?** Yes, if the superclass is accessible and the method is eligible.

Public and protected methods can be overridden across packages. A package-private method in an unrelated package is not inherited by the direct subclass there.

**Extra rule Sir deferred to exception handling.** An overriding method may omit checked exceptions or declare compatible narrower ones.

If the parent declares `IOException`, the child can declare `FileNotFoundException`.

It cannot expand that to `Exception`.

Unchecked exceptions do not have that restriction.

### What does `@Override` actually do?

Sir showed Eclipse suggesting the inherited method, then changed its parameters. A student spotted the mismatch between two parent parameters and one child parameter.

- `@Override` is an optional annotation introduced in Java 5. It asks the compiler to check the programmer’s intent.
- If the declaration matches, overriding works even without the annotation.
- If a parameter disappears, the annotation exposes a compile-time mistake. Removing it may allow a new overload to compile.
- Removing the annotation cannot repair an incompatible return type or reduced access on an otherwise matching declaration.

**Student — Which exception is thrown?** No runtime exception occurs.

The compiler rejects the source before execution.

Eclipse may report that a method must override or implement a supertype method.

Compare the entire declaration because the diagnostic may not identify the exact parameter you changed.

**Student — Does `_name` have to match `name`?** No. Sir joked that naming someone Sachin does not make them Sachin Tendulkar. A parameter’s local name can change. Use the new name consistently in the body.

### Program 2 · Covariant return type

**Covariance** allows an overriding method to return a more specific reference type. A student proposed `Object` and `String`. Sir confirmed the example and left the deeper treatment for later.

```java
class ResultDemo {
    public static void main(String[] args) {
        Service parent = new SavingsService();
        Object result = parent.status();
        String text = new SavingsService().status();
        System.out.println(result);
        System.out.println(text.length());
    }
}
class Service {
    protected Object status() { return "Pending"; }
}
class SavingsService extends Service {
    @Override public String status() { return "Open"; }
}
```

**Output**

```text
Open
4
```

- The parent promises an `Object`. A `String` satisfies that promise. The access also widens from protected to public.
- Through `parent` the compiler sees an `Object` result. At runtime the child returns the string `"Open"`.
- Through `SavingsService` the compiler sees `String` directly. Its length is four.
- `String` itself is final, so it has no subclass. Changing `String` to `int` fails. Changing `int` to `long` also fails because primitive return types must match exactly.

**Student — Can RecurringAccount extend SavingAccount even though SavingAccount is already a child?** Yes, provided the class is extendable and construction is valid.

That is multilevel inheritance.

Separately, check whether a recurring account really is a savings account in your model.

**Sir’s practice advice.** Revisit the inheritance exercises, keep code available on GitHub and spend five minutes compiling one rule change at a time. A final class cannot be extended. A final instance method can be inherited but cannot be overridden.

<a id="lesson-31-static"></a>
## 3. 📺 The student’s OTT and Hotstar question

### Program 3 · Static hiding versus instance overriding

```java
class StreamDemo {
    public static void main(String[] args) {
        OTT ot = new Hotstar();
        ot.playDrama();
        ot.playMovie();
        Hotstar.playDrama();
    }
}
class OTT {
    static void playDrama() { System.out.println("OTT drama"); }
    void playMovie() { System.out.println("OTT movie"); }
}
class Hotstar extends OTT {
    static void playDrama() { System.out.println("Hotstar drama"); }
    @Override void playMovie() { System.out.println("Hotstar movie"); }
}
```

**Output**

```text
OTT drama
Hotstar movie
Hotstar drama
```

The student’s example involved `playDrama`. The added `playMovie` call makes the distinction visible.

| Expression | Deciding factor | Selected method |
|---|---|---|
| `ot.playDrama()` | Declared reference type is OTT | OTT static method |
| `ot.playMovie()` | Actual object is Hotstar | Hotstar instance method |
| `Hotstar.playDrama()` | Explicit class qualifier | Hotstar static method |

**Method hiding** occurs here when a subclass declares a static method with the same signature as an accessible static superclass method.

Prefer `OTT.playDrama()` in normal code.

The object-style call was kept to reproduce the doubt.

**Correction to the final explanation.** Both matching methods must be static for this hiding example. Mixing an inherited static method with a same-signature instance method is a compile-time error. Try Lab 3.

### Program 4 · Same name as a private method

```java
class PrivateDemo {
    public static void main(String[] args) {
        Child c = new Child();
        c.run();
        c.check();
    }
}
class Parent {
    private void check() { System.out.println("Parent check"); }
    void run() { check(); }
}
class Child extends Parent {
    public void check() { System.out.println("Child check"); }
}
```

**Output**

```text
Parent check
Child check
```

**Student — Can a child make a private parent method public?** The child can declare an independent method with the same name.

The parent’s `run()` still calls its own private method.

The direct call finds the child’s public method.

Adding `@Override` to the child declaration fails here.

Sir paused when a student reported broken audio, checked with the others and offered to repeat the rules.

He distinguished writing an override from tracing runtime calls, which he planned to revisit in polymorphism.

<a id="lesson-31-overload"></a>
## 4. 🔑 Method overloading and the login example

**Interview definition.** Method overloading means a type offers multiple methods with the same name and distinct parameter lists.

The compiler selects the applicable version using the available declarations and compile-time argument types.

**Why overload?** Sir asked whether every customer should be forced to use a mobile number and OTP. A caller may instead have email and password or a provider sign-in option.

The operation stays recognizable while the inputs vary.

### Program 5 · Three versions of doLogin

```java
class LoginDemo {
    public static void main(String[] args) {
        Login login = new Login();
        login.doLogin("Gmail");
        login.doLogin("student@example.com", "demo");
        login.doLogin("9000000000", 123456);
        login.doLogin("9000000000", "123456");
    }
}
class Login {
    void doLogin(String provider) {
        System.out.println("Provider route");
    }
    void doLogin(String email, String password) {
        System.out.println("Email route");
    }
    void doLogin(String mobile, int otp) {
        System.out.println("Mobile route");
    }
}
```

**Output**

```text
Provider route
Email route
Mobile route
Email route
```

This example only prints which method Java selects. A provider name alone cannot authenticate anyone. The integer OTP is a teaching device for distinguishing types. Real codes can have leading zeros.

| Call | Compiler sees | Choice |
|---|---|---|
| One provider name | `String` | Provider |
| Email and password | `String, String` | Email |
| Mobile and unquoted digits | `String, int` | Mobile |
| Mobile and quoted digits | `String, String` | Email |

**Student — How does Java know which one to call if the names are identical?** Count the arguments, then inspect their types and order.

In the last call the second argument is a string.

Java does not inspect its digits or infer that it represents an OTP.

**Student — Can I also declare `doLogin(String mobile, String password)`?** That duplicates the existing two-string signature.

Parameter names do not distinguish methods.

Use descriptive method names or separate request types when different operations have identical input types.

**Student — Must the functionality change?** The compiler checks declarations.

The design goal is to keep one meaningful operation and offer useful input choices.

Separate implementations may delegate to shared work.

### Program 6 · Private and static overloads with different return types

```java
class ChoiceDemo {
    public static void main(String[] args) {
        display("Afnan", 3);
        System.out.println(display(3, "Afnan"));
    }
    private static void display(String name, int count) {
        System.out.println(name + " has " + count + " orders");
    }
    public static String display(int count, String name) {
        return count + " orders for " + name;
    }
}
```

**Output**

```text
Afnan has 3 orders
3 orders for Afnan
```

The first call passes text then a number and prints inside the method.

The second reverses the types and returns text to `println`.

The parameter order establishes the overload.

Different return types and access levels are permitted because the signatures already differ.

**Student — If I make a method private, how can a client use it?** An outside client cannot directly call that private overload.

Code inside the class can still call it.

Sir suggested a public login method delegating to several private helpers.

**Remember.** Changing just one of count, type or the order of distinct types is enough. Swapping two `String` parameter names leaves the same signature. There is no standard `@Overload` annotation.

<a id="lesson-31-string"></a>
## 5. 🧵 Overloading in the Java library

Sir opened the String class to show constructor choices, byte data with a charset, and two versions of `join`.

### Program 7 · Constructors and String.join

```java
class StringDemo {
    public static void main(String[] args) {
        String first = new String(new char[]{'J', 'a', 'v', 'a'});
        byte[] bytes = {74, 97, 118, 97};
        String second = new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
        System.out.println(first.equals(second));
        System.out.println(String.join("-", "Core", "Java", "32"));
        java.util.List<String> words = java.util.List.of("Core", "Java", "32");
        System.out.println(String.join("/", words));
    }
}
```

**Output**

```text
true
Core-Java-32
Core/Java/32
```

1. The first constructor takes a character array. The second decodes bytes using UTF-8. Both produce the text Java.
2. `equals` compares the contents, which match.
3. The first `join` receives a delimiter and individual elements through `CharSequence...`. **Varargs** lets the caller supply a variable number of arguments.
4. The second `join` receives a delimiter and an `Iterable`. A list is already available, so the caller can pass it directly.

**Interview point.** Constructors can be overloaded. They are never inherited, so they cannot be overridden.

<a id="lesson-31-doubts"></a>
## 6. 💬 Closing doubts and a Java rule worth checking

**Can static methods be overloaded?** Yes. Program 6 shows it. Static method selection and instance overriding follow different rules.

**If the parent takes two parameters and the child takes three, what happens?** With `@Override` and no matching declaration, compilation fails.

Without it, the new method can compile.

If the original is inherited and both share a name, the child has an overload set.

**Can overloading involve inheritance?** Sir emphasized the common same-class example. The precise Java rule also allows a declared method and an inherited method to overload each other. See [Java Language Specification §8.4.9](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.9).

### Program 8 · Extra proof using both mechanisms

```java
class DispatchDemo {
    public static void main(String[] args) {
        ChildLogin child = new ChildLogin();
        BaseLogin base = child;
        Object value = "Gmail";
        child.login("Gmail");
        child.login(value);
        base.login("Gmail");
        child.login("user", 123);
    }
}
class BaseLogin {
    void login(Object input) { System.out.println("Parent Object"); }
    void login(String user, int code) { System.out.println("Inherited pair"); }
}
class ChildLogin extends BaseLogin {
    @Override void login(Object input) { System.out.println("Child Object"); }
    void login(String input) { System.out.println("Child String"); }
}
```

**Output**

```text
Child String
Child Object
Child Object
Inherited pair
```

| Call | Compile-time selection | Runtime body |
|---|---|---|
| `child.login("Gmail")` | String is more specific than Object | Child String |
| `child.login(value)` | The variable is declared Object | Child Object |
| `base.login("Gmail")` | BaseLogin offers only Object for one argument | Child Object |
| `child.login("user", 123)` | The inherited two-argument overload | Parent pair |

**Why does the third call surprise people?** The two references point to one object.

Only the child reference exposes the one-string overload.

After the compiler selects `login(Object)`, runtime dispatch looks for an override of that signature.

It does not start overload resolution again.

```mermaid
flowchart TD
    A["Read reference type and argument types"] --> B{"Unique best applicable overload?"}
    B -->|No| E["Compile-time error"]
    B -->|Yes| C{"Static method?"}
    C -->|Yes| S["Use selected class method"]
    C -->|No| D["Ordinary virtual call uses actual object"]
    D --> F["Run matching override or inherited body"]
    style E fill:#fee2e2,color:#7f1d1d
    style F fill:#dcfce7,color:#14532d
```

**Extra interview trap.** With overloads for `Object` and `String`, a literal `null` selects `String` because it is more specific.

With only `String` and `Integer`, neither is more specific than the other.

Passing plain `null` is ambiguous.

<a id="lesson-31-revision"></a>
## 7. 🎯 Interview revision

| Question | Overriding | Overloading |
|---|---|---|
| Purpose | Specialize existing behaviour | Offer different inputs |
| Method name | Same | Same |
| Parameter list | Matching types in the same order | Distinct type sequence or count |
| Return type | Same or compatible covariant reference | Can differ once signatures differ |
| Access | Same or wider | Can vary independently |
| Inheritance | Needs a supertype relationship | Optional |
| Selection | Runtime dispatch for ordinary instance calls | Compile-time signature choice |
| Static methods | Hiding only | Allowed |
| Private methods | Cannot be overridden | Can be overloaded |
| Final methods | Cannot be overridden | Can be overloaded |

**A short answer to say aloud**

Overloading lets callers choose among different parameter lists for one method name.

For example, login can accept an email and password or a mobile number and numeric code.

Overriding lets a subclass specialize an existing instance operation.

For example, a savings account can apply its own opening rules.

Java selects the signature at compile time and then uses the actual receiver for ordinary virtual dispatch.

## 8. 🧪 Five-minute practice and compiler lab

Sir asked everyone to try the declarations, compile them and keep practicing.

Use the ZIP’s `src` folder for the working examples.

In Eclipse, import only that folder into a Java project.

Run the class containing `main`.

In a JDK 21 terminal inside `src`, try the following.

```sh
javac *.java
java AccountDemo
java StreamDemo
java LoginDemo
java DispatchDemo
```

Compare with the files under `expected`.

The four extra files in `compiler-lab` deliberately fail.

Compile them separately with `javac Lab1.java` and repeat for each number.

Compare your prediction with `diagnostics.txt`.

| Lab | Problem | Repair |
|---|---|---|
| 1 | Reversed parameter types with `@Override` | Restore the parent’s order. |
| 2 | Public parent method becomes protected | Keep the override public. |
| 3 | Instance method conflicts with inherited static method | Use two instance methods for overriding or two static methods for hiding. |
| 4 | Two login declarations differ only in parameter names and return type | Choose a genuinely distinct parameter list or a different name. |

**Final self-test**

- Remove `@Override` from a correctly matching method in Program 1. The output stays the same.
- Change both drama methods in Program 3 to instance methods and call the last one through a new Hotstar object. The first call now selects Hotstar.
- Replace the quoted code in Program 5 with an integer. The last call now selects the mobile route.
- Change `Object value` to `String value` in Program 8. The second call now prints Child String.

[Java 21 • Overriding and hiding](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.8) · [Method invocation](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12) · [String API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)

---

[← Previous](30-Abstraction-Day-31.md) · [Class index](README.md) · [Next →](32-Polymorphism-Day-33.md)
