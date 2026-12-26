<a id="lesson-18"></a>

## 18 - Arrays and For Loops - Day 19

[← Previous](17-Control-Flow-If-Else-If-and-Else-Day-18.md) · [Class index](README.md) · [Next →](19-While-Do-While-and-Scanner-Day-20.md)

**📖 What are arrays and for loops?**

An **array** holds a fixed number of values of one type. A **for loop** repeats a block of code.

An array of length 3 has indexes 0, 1 and 2. Use `i < a.length` as the loop condition when starting at zero.

**💡 Example** — For `int[] a = {5, 8, 2};`, adding each value gives 5, then 13, then 15.

# ☕ 18 - Arrays and for loops... day 19

**Kodewala Java | Day 19**

**Class challenge** — Given ten customers, print the names of only those whose account balance is below ₹2,000.

How many customers should the program inspect?

How many names should it print?

Those two numbers are different.

[Array basics](#lesson-18-basics) · [Indexing and memory](#lesson-18-indexes) · [Strings](#lesson-18-strings) · [Object arrays](#lesson-18-objects) · [For loop](#lesson-18-loop) · [City filter](#lesson-18-cities) · [SBI exercise](#lesson-18-bank) · [Practice](#lesson-18-practice)

> **Source and scope** — The notes follow the uploaded Day 19 captions in chronological order. Classroom explanations, questions and code reviews are paraphrased. The Java examples reconstruct the spoken demonstrations. Exact on-screen code was unavailable. Names, masked phone numbers and some array entries are illustrative. **Extra** and **Correction** sections distinguish additional explanations from the class discussion.

**Run the examples** — Save each program separately with the filename shown.

With Java 21, run `java ProductIds.java` from that directory or use **Run As → Java Application** in Eclipse.

The first class in each example contains `main`.

Watch the selected array and the index in the Variables view while stepping.

<a id="lesson-18-basics"></a>

## 🍎 1. Why group values together?

Sir began with a container or bucket. Then he asked everyone to step away from programming and consider a bag holding a laptop and charger. Why carry a bag? You can pick up everything together and move it. To explain grouping by type, he switched to a kitchen with separate fruit baskets and joked about everyone having several varieties of fruit.

If someone needs 10 apples, they can go straight to the apple basket.

If they need to move 100 apples, they can carry the basket.

The two useful operations are **work with the whole group** and **select one item from that group**.

In a banking application, management might ask for the customers who have not maintained a required balance. A developer could gather references to those customers in one array and pass that array to a reporting method.

Sir introduced arrays before loops so the class would have something meaningful to iterate over.

Collections would come later.

### Interview definitions

| Term | Meaning | Example |
|---|---|---|
| Array | A fixed-length Java object whose components have one declared type and are accessed by integer indexes | `int[] productIds` |
| Component type | The declared type of each array slot | `int` in `int[]`, `Customer` in `Customer[]` |
| Element | The value stored at one particular index | 23 at index 2 |
| Index | The zero-based position used to access an element | `productIds[2]` |
| Length | The number of slots allocated in this array | `productIds.length` |
| Reference | A value through which code can access an object or array | `productIds` holds the array reference |
| Traversal | Visiting elements in a chosen order | Reading indexes 0 through 4 |
| Filtering | Selecting elements that satisfy a condition | Customers with balance below ₹2,000 |

**What can an array store?** Sir listed integers, booleans, strings and application types such as Employee, Account, Delivery, Invoice, Notification and User. A primitive array contains primitive values.

An object array contains references to compatible objects or `null`.

**Extra precision** — “Same type” means each value must be assignable to the component type. An `Employee[]` can hold a suitable subclass of Employee. A primitive `int[]` cannot hold a String such as `"100"`.

<a id="lesson-18-indexes"></a>

## 🟦 2. Create a one-dimensional integer array

Sir created five slots for product IDs. He asked what the square brackets mean and connected them to `String[] args` in the main method.

| Step | Java | What happens |
|---|---|---|
| Declaration | `int[] productIds;` | Declares a variable that can refer to an int array |
| Allocation | `productIds = new int[5];` | Creates the array and initializes all five slots to zero |
| Assignment | `productIds[0] = 100;` | Replaces the first default value with 100 |
| Read | `int selected = productIds[2];` | Copies the value from index 2 into a local variable |
| Update | `productIds[2] = 42;` | Overwrites one element without changing length |

**Declaration**, **allocation** and **assignment** are different operations. Declaring a local reference gives it a name and type. Evaluating `new int[5]` creates the object. Writing an indexed value fills one slot. You can combine the first two operations in a single statement.

### First program — Product IDs

The spoken captions vary on a couple of digits. The values below follow the later debugger walkthrough, which identifies 100 at index 0, 23 at index 2 and 90 at index 3.

#### Program 1 · `ProductIds.java`

```java
class ProductIds {
    public static void main(String[] args) {
        int[] productIds = new int[5];
        productIds[0] = 100;
        productIds[1] = 77;
        productIds[2] = 23;
        productIds[3] = 90;
        productIds[4] = 12;

        System.out.println(productIds[0]);
        System.out.println(productIds[2]);
        System.out.println(productIds.length);
    }
}
```

**Output**

```text
100
23
5
```

**Walkthrough** — The first statement creates five slots. The next five statements write the IDs in order. `productIds[0]` gives the first element, `productIds[2]` gives the third and `productIds.length` gives the number of slots. Notice that index 2 is the third position.

### Watch the array change in the debugger

| Last completed statement | [0] | [1] | [2] | [3] | [4] |
|---|---:|---:|---:|---:|---:|
| `new int[5]` | 0 | 0 | 0 | 0 | 0 |
| `productIds[0] = 100` | **100** | 0 | 0 | 0 | 0 |
| `productIds[1] = 77` | 100 | **77** | 0 | 0 | 0 |
| `productIds[2] = 23` | 100 | 77 | **23** | 0 | 0 |
| `productIds[3] = 90` | 100 | 77 | 23 | **90** | 0 |
| `productIds[4] = 12` | 100 | 77 | 23 | 90 | **12** |

**Class question — What is stored at the zeroth index?** The answer depends on when you pause.

Immediately after allocation, the value is 0.

After the first assignment, it is 100.

The index itself remains zero.

### Conceptual memory diagram

```mermaid
flowchart TD
    R["main · productIds reference"] --> A["Heap · int array of length 5"]
    A --> B["Index 0 · 100"]
    A --> C["Index 1 · 77"]
    A --> D["Index 2 · 23"]
    A --> E["Index 3 · 90"]
    A --> F["Index 4 · 12"]
    style D fill:#dcfce7,color:#14532d
    style A fill:#dbeafe,color:#1e3a8a
```

Sir drew adjacent slots to explain direct access.

The diagram shows logical positions.

An index is an integer position, not a physical address available to Java code.

The JVM manages the physical layout.

## 🧠 3. Fixed length, runtime allocation and default values

**Fixed length** means that after an array object is created, its slot count cannot change. Individual values remain writable. A variable can also be reassigned to a different array.

**Correction — When is the size decided?** The lesson stressed that you cannot enlarge an existing array.

Java permits the size expression to be evaluated at runtime.

The compiler checks the code and types.

The JVM evaluates the requested length when the allocation executes.

### Extra demonstration — Runtime length and a replacement array

#### Program 2 · `RuntimeLength.java`

```java
class RuntimeLength {
    public static void main(String[] args) {
        int requested = args.length + 3;
        int[] ids = new int[requested];
        ids[0] = 42;
        int[] original = ids;
        ids = java.util.Arrays.copyOf(ids, ids.length + 2);
        ids[0] = 99;
        System.out.println("Original length = " + original.length);
        System.out.println("New length = " + ids.length);
        System.out.println("Original first = " + original[0]);
        System.out.println("New first = " + ids[0]);
    }
}
```

**Output**

```text
Original length = 3
New length = 5
Original first = 42
New first = 99
```

**Walkthrough** — Run without command-line arguments. `args.length` is 0, so the first array has length 3. `original` initially refers to the same array. `copyOf` creates another array of length 5, copies the values and fills the remaining positions with zeros.

Reassigning `ids` leaves `original` pointing at the first array.

Passing two arguments would instead start with length 5.

### Default values after allocation

| Component type | Default value | Meaning |
|---|---|---|
| `byte`, `short`, `int`, `long` | 0 | Numeric zero |
| `float`, `double` | 0.0 | Floating-point zero |
| `boolean` | `false` | Boolean false |
| `char` | `'\u0000'` | Null character with numeric value 0 |
| `String`, `User`, `Customer` and other reference types | `null` | No referenced object yet |

**Student checkpoint** — If you create a five-element integer array and assign nothing, what prints at index 4? Zero. What if you create a five-element String array? Null. Sir stepped past allocation and the first write to let students see the difference.

#### Program 3 · `ArrayDefaults.java`

```java
class ArrayDefaults {
    public static void main(String[] args) {
        int[] ids = new int[2];
        boolean[] active = new boolean[2];
        char[] grades = new char[2];
        String[] names = new String[2];
        System.out.println(ids[0]);
        System.out.println(active[0]);
        System.out.println((int) grades[0]);
        System.out.println(names[0]);
        names[0] = "";
        System.out.println(names[0].length());
    }
}
```

**Output**

```text
0
false
0
null
0
```

**Walkthrough** — Casting the character to int displays its numeric value instead of an invisible character. At first `names[0]` contains no object. After assignment it refers to a real empty String with length zero. Calling `length()` before assigning the string would throw a NullPointerException.

**Local-variable trap** — An uninitialized local variable such as `int[] ids;` cannot be read yet. The default values in the table belong to array elements after allocation. They do not initialize an unassigned local variable.

**Can you remove an array element?** You can overwrite it, clear a reference with `null` or copy selected values to a shorter array.

Overwriting one slot leaves the remaining indexes and length unchanged.

In a product array, be careful about using zero as a missing value if zero is also a valid ID.

## 🔎 4. Why indexed access is O(1)

**Time complexity** describes how the work required by an operation grows with input size. **Random access** means the code can use a valid index to read the requested position directly.

It does not mean that the index is chosen randomly.

Sir asked for `productIds[2]`. Once index 2 is known, Java can get 23 directly. A different question, “Where is the value 23?”, can need a search.

| Operation on an array of n elements | Typical cost | Reason |
|---|---|---|
| Read or update a known valid index | O(1) | One indexed operation |
| Read `array.length` | O(1) | Length belongs to the array |
| Find a value in an unsorted array | O(n) worst case | The match could be last or missing |
| Visit every element | O(n) | One visit per slot |
| Copy n elements into another array | O(n) | Every copied element must be handled |

### Extra — Index bounds and an empty array

**ArrayIndexOutOfBoundsException** is the runtime exception thrown when code tries to access an array using an index below zero or greater than or equal to its length.

#### Program 4 · `SafeRead.java`

```java
class SafeRead {
    public static void main(String[] args) {
        int[] ids = {100, 77, 23, 90, 12};
        read(ids, -1);
        read(ids, 0);
        read(ids, 4);
        read(ids, 5);
        read(new int[0], 0);
    }
    static void read(int[] ids, int index) {
        if (index >= 0 && index < ids.length) {
            System.out.println(ids[index]);
        } else {
            System.out.println("Invalid index " + index);
        }
    }
}
```

**Output**

```text
Invalid index -1
100
12
Invalid index 5
Invalid index 0
```

**Walkthrough** — The helper assumes a non-null array. Both lower and upper bounds must pass. A five-slot array accepts 0 through 4. A zero-length array is a valid object with no valid index. A negative length in `new int[-1]` would instead cause a `NegativeArraySizeException`.

<a id="lesson-18-strings"></a>

## 🏙️ 5. String array — Store cities

After asking the class to try the integer example for five minutes, Sir moved to three cities. The indexing rules stay the same. The component type changes from `int` to `String`.

#### Program 5 · `CityStorage.java`

```java
class CityStorage {
    public static void main(String[] args) {
        String[] cities = new String[3];
        System.out.println(cities[0]);
        cities[0] = "Bangalore";
        cities[1] = "Chennai";
        cities[2] = "Mumbai";
        System.out.println(java.util.Arrays.toString(cities));
        System.out.println(cities.length);
        System.out.println(cities[0].length());
    }
}
```

**Output**

```text
null
[Bangalore, Chennai, Mumbai]
3
9
```

**Walkthrough** — `cities[0]` starts as null. The assignments store references to three strings. `Arrays.toString` formats the array contents for inspection. `cities.length` counts three elements and `cities[0].length()` counts nine UTF-16 code units in Bangalore.

### Three differences students often mix up

| Expression | Meaning | Result above |
|---|---|---|
| `cities.length` | Array length field | 3 |
| `cities[0]` | String reference stored at index 0 | Bangalore |
| `cities[0].length()` | String method call | 9 |

**Why does printing the entire array look strange?** Printing a String array directly typically displays its type and identity information.

It does not enumerate the city names.

Use `Arrays.toString(cities)` for a quick view or a loop when each element needs custom processing.

### Extra — One dimension and two dimensions

Sir briefly showed a second pair of brackets. A **one-dimensional array** uses one index. A **two-dimensional array** in Java is an array whose elements are themselves array references.

Its rows can have different lengths.

#### Program 6 · `CityRows.java`

```java
class CityRows {
    public static void main(String[] args) {
        String[][] groups = {
            {"Bangalore", "Mysore"},
            {"Chennai"}
        };
        System.out.println(groups.length);
        System.out.println(groups[0].length);
        System.out.println(groups[1].length);
        System.out.println(groups[0][1]);
    }
}
```

**Output**

```text
2
2
1
Mysore
```

**Walkthrough** — The first index selects a row. Row 0 has two strings, and row 1 has one. The second index in `groups[0][1]` selects Mysore. Reading `groups[1][1]` would fail because the second row only has index 0.

<a id="lesson-18-objects"></a>

## 👤 6. User objects inside an array

Sir moved from built-in types to a custom class with a name, a mobile number and a constructor.

He created five users, made a five-slot array and assigned each user to an index.

The names below are sample records.

| Term | Definition |
|---|---|
| Class | A type declaration that describes fields, constructors and behaviour |
| Object | An instance of a class with its own state |
| Field | A variable declared in a class to hold state |
| Constructor | A special declaration invoked during object creation to initialize an instance |
| Object array | An array whose elements are references to compatible objects or null |
| Dereference | Following a reference to read a field or call a method, such as `users[0].name` |

**Key distinction** — `new User[5]` creates one array with five null slots. Calling `new User(...)` creates one User. You need both operations before reading a user’s name from a slot.

#### Program 7 · `UserStorage.java`

```java
class UserStorage {
    public static void main(String[] args) {
        User user1 = new User("Shubham", "XX01");
        User user2 = new User("Sanjay", "XX02");
        User user3 = new User("Neha", "XX03");
        User user4 = new User("Amish", "XX04");
        User user5 = new User("Ramesh", "XX05");

        User[] users = new User[5];
        System.out.println(users[0]);
        users[0] = user1;
        users[1] = user2;
        users[2] = user3;
        users[3] = user4;
        users[4] = user5;
        System.out.println(users[0].name);
        System.out.println(users[2].mobile);
        System.out.println(users[0] == user1);
    }
}
class User {
    String name;
    String mobile;
    User(String name, String mobile) {
        this.name = name;
        this.mobile = mobile;
    }
}
```

**Output**

```text
null
Shubham
XX03
true
```

**Walkthrough** — The constructor parameters temporarily receive the input. `this.name` and `this.mobile` are fields belonging to the new object. The array starts empty of user references even though five User objects already exist. Each assignment copies a reference into its slot. `users[0] == user1` is true because both refer to the same object.

### Memory diagram — Two paths to one User

```mermaid
flowchart LR
    R["users"] --> A["User array · five slots"]
    A -->|index 0| U["User · Shubham · XX01"]
    A -->|index 1| V["User · Sanjay · XX02"]
    A -->|index 2| W["User · Neha · XX03"]
    A -->|index 3| X["User · Amish · XX04"]
    A -->|index 4| Y["User · Ramesh · XX05"]
    B["user1"] --> U
    style U fill:#dcfce7,color:#14532d
    style A fill:#dbeafe,color:#1e3a8a
```

**Extra question — How many objects did the key allocations create?** Five explicit User instances plus the User array give six objects in that count.

The String values are separate from that count.

Storing a reference in an array does not clone its target.

### Extra demonstration — Can a change through the array affect the original object?

#### Program 8 · `ReferenceDemo.java`

```java
class ReferenceDemo {
    public static void main(String[] args) {
        Account first = new Account();
        first.balance = 2500;
        Account[] accounts = new Account[2];
        accounts[0] = first;
        accounts[0].balance -= 600;
        System.out.println(first.balance);
        System.out.println(accounts[1] == null);
        accounts[0] = null;
        System.out.println(first.balance);
        System.out.println(accounts.length);
    }
}
class Account {
    int balance;
    Account() {
    }
}
```

**Output**

```text
1900
true
1900
2
```

**Walkthrough** — Both references initially lead to the same Account.

Subtracting 600 through the array changes the object visible through `first`.

Clearing slot 0 removes that path only.

The variable `first` still reaches the object.

The array keeps its original length.

### Sir’s debugging advice and mini-assignment

He noticed that several students were reading the code without regularly debugging it. He encouraged daily line-by-line practice over the next month. In Eclipse, try the following sequence.

1. Put a breakpoint at `User[] users = new User[5]`. Start **Debug As → Java Application**.
2. Before the line runs, expand `user1` and inspect its fields. Notice that the user exists independently of the array.
3. Press **F6** and expand `users`. All five entries should now be null.
4. Step over the first assignment. Expand index 0 and compare the object with `user1`.
5. Continue one line at a time. The highlighted line normally marks the next statement, so inspect values after stepping over an assignment.
6. Repeat the exercise with a custom Account, Invoice or another e-commerce class. Store at least two objects, then inspect each field.

<a id="lesson-18-loop"></a>

## 🔁 7. Why do we need loops?

Sir asked how you would check whether a number exceeds a threshold and then do the same for 100 or 1,000 numbers.

He first mentioned 21, then used 100.

The threshold and input can vary while the comparison stays the same.

**Loop** — A control-flow structure that repeatedly executes a block of statements.

An **iteration** is one execution of the body. A **loop variable** keeps track of progress. A **termination condition** describes when the repetition should stop.

A loop separates the work that stays the same from the input that changes. In the city example, the work is testing a prefix. The changing input is `cities[i]`. In the bank example, the work is checking a balance. The changing input is `customers[i]`.

### The three loop forms discussed

| Loop | How repetition is controlled | Useful situation |
|---|---|---|
| `for` | Initialization, condition and update usually appear together | Visit a known range of indexes |
| `while` | Tests a boolean condition before each pass | Read until no more lines are available |
| `do-while` | Tests the condition after the body | Show a menu at least once |

A student supplied `do-while` when Sir asked for the third loop. The rest of Day 19 focuses on the basic indexed `for` loop.

## 🟨 8. Inside a for loop

**Definition** — A basic `for` loop performs initialization once, evaluates a continuation condition before each pass, runs the body when the test succeeds and then performs the update before the next test.

| Part of `for (int i = 0; i < 10; i++)` | Job | Frequency in this example |
|---|---|---:|
| `int i = 0` | Create the counter and set its starting value | 1 |
| `i < 10` | Decide whether another iteration may run | 11 |
| Body | Print the current value | 10 |
| `i++` | Increase the counter after the body | 10 |

**For** is a Java keyword written in lowercase as `for`.

The name `i` is a local variable chosen by the programmer.

Sir pointed out that `index`, `j` or another valid identifier can be used. A descriptive name is helpful when several counters appear together.

#### Program 9 · `CountingDemo.java`

```java
class CountingDemo {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Loop finished");
    }
}
```

**Output**

```text
0 1 2 3 4 5 6 7 8 9 
Loop finished
```

**Walkthrough** — Although the header is written in the order initialization, condition, update, the body runs before each update.

The first print therefore uses 0.

The final number printed is 9.

After that the counter becomes 10, the test fails and Java moves past the loop.

### Execution flow

```mermaid
flowchart TD
    A["Initialize i = 0 once"] --> B{"Is i less than 10?"}
    B -->|Yes| C["Print current i"]
    C --> D["Increment i"]
    D --> B
    B -->|No| E["Run the next statement after the loop"]
    style A fill:#dbeafe,color:#1e3a8a
    style B fill:#fef3c7,color:#713f12
    style C fill:#dcfce7,color:#14532d
    style E fill:#f3e8ff,color:#581c87
```

### Full dry run — Every condition check

| Check | Value at test | `i < 10` | Printed | Value after update |
|---:|---:|---|---:|---:|
| 1 | 0 | True | 0 | 1 |
| 2 | 1 | True | 1 | 2 |
| 3 | 2 | True | 2 | 3 |
| 4 | 3 | True | 3 | 4 |
| 5 | 4 | True | 4 | 5 |
| 6 | 5 | True | 5 | 6 |
| 7 | 6 | True | 6 | 7 |
| 8 | 7 | True | 7 | 8 |
| 9 | 8 | True | 8 | 9 |
| 10 | 9 | True | 9 | 10 |
| 11 | 10 | False | — | — |

**Why eleven checks for ten prints?** Every successful check allows another pass.

One final failed check ends the loop normally.

The usual `n + 1` count assumes no early exit such as `break`, `return` or an exception.

### Extra — Why couldn’t Sir print i after the loop?

**Scope** is the region of source code in which a declared name is available.

When `i` is declared in the header, its scope ends with the loop.

You can inspect its final value outside the loop by declaring it in the surrounding method block.

#### Program 10 · `CounterScope.java`

```java
class CounterScope {
    public static void main(String[] args) {
        int i;
        int executions = 0;
        for (i = 0; i < 10; i++) {
            executions++;
        }
        System.out.println("Final i = " + i);
        System.out.println("Body executions = " + executions);
    }
}
```

**Output**

```text
Final i = 10
Body executions = 10
```

**Walkthrough** — The initializer sets the existing local variable to zero.

Each successful pass increments `executions` inside the body and then increments `i` in the header.

After the failed test, both variables remain in scope.

The loop did not print 10 as an element.

### Which loop bounds are correct?

| Header | Values visited | Use |
|---|---|---|
| `for (int i = 0; i < 10; i++)` | 0 through 9 | Ten zero-based positions |
| `for (int i = 1; i <= 10; i++)` | 1 through 10 | Human-readable numbering |
| `for (int i = 0; i < a.length; i++)` | 0 through length − 1 | Every valid index |
| `for (int i = a.length - 1; i >= 0; i--)` | Last index back to 0 | Reverse traversal |
| `for (int i = 0; i <= a.length; i++)` | Includes an invalid index | Fails on `a[a.length]` if reached |

**Off-by-one error** — A boundary mistake that executes one iteration too many or too few. Starting at 1 can skip the first element. Using `<= length` can try to read beyond the final element. Forgetting the update can leave the loop repeating the same index.

### Extra — Apply a changing input to the same business rule

#### Program 11 · `ThresholdDemo.java`

```java
class ThresholdDemo {
    public static void main(String[] args) {
        int[] numbers = {21, 100, 101, 250, 80};
        int threshold = 100;
        for (int index = 0; index < numbers.length; index++) {
            int current = numbers[index];
            if (current > threshold) {
                System.out.println(current);
            }
        }
    }
}
```

**Output**

```text
101
250
```

**Walkthrough** — The loop visits five positions.

The comparison is evaluated five times, but only two values pass. A value of exactly 100 fails because the rule says greater than.

To repeat the exercise with 21, change only the threshold.

### Student question — When should we choose for?

One student suggested array iteration.

Another said to use it when the iteration count is known.

Sir emphasized that knowing the input size gives a natural upper bound. A full pass through a seven-element array processes seven slots. A full pass through 10,000 records processes 10,000.

**Correction** — This is a design guideline. A basic `for` loop can stop early or use a condition whose final count is unknown. A `while` loop can iterate a fixed number of times.

An indexed `for` makes the starting position, bound and update visible together.

<a id="lesson-18-cities"></a>

## 🏙️ 9. Find cities beginning with S

Sir first discussed looking for Surat, then broadened the requirement to any city beginning with S.

Students suggested Shimla and Srinagar.

The list grew during the demonstration.

Using `cities.length` allows the same loop to handle the new size.

**String comparison** checks text against a rule. **Equality** asks whether all characters match. A **prefix test** asks only whether the beginning matches the supplied text.

| Expression | What it asks | For `"Srinagar"` |
|---|---|---|
| `city.equals("Surat")` | Is the whole name Surat? | false |
| `city.startsWith("S")` | Is the first letter uppercase S? | true |
| `city.startsWith("Sri")` | Are the first three letters Sri? | true |
| `city.startsWith("s")` | Is the first letter lowercase s? | false |

### Reconstructed seven-city example

#### Program 12 · `CityFilter.java`

```java
class CityFilter {
    public static void main(String[] args) {
        String[] cities = {
                "Bangalore", "Chennai", "Srinagar", "Mumbai",
                "Surat", "Shimla", "Delhi"
        };
        for (int index = 0; index < cities.length; index++) {
            String currentCity = cities[index];
            if (currentCity.startsWith("S")) {
                System.out.println(currentCity);
            }
        }
    }
}
```

**Output**

```text
Srinagar
Surat
Shimla
```

**Walkthrough** — The initializer creates seven entries. `index` starts at zero.

The loop checks its bound before reading the slot. `currentCity` refers to one String for that pass.

The `if` decides whether to print it.

The update happens after both a match and a non-match.

### Debug every city in order

| Index | Current value | Starts with S? | Output so far |
|---:|---|---|---|
| 0 | Bangalore | False | Empty |
| 1 | Chennai | False | Empty |
| 2 | Srinagar | True | Srinagar |
| 3 | Mumbai | False | Srinagar |
| 4 | Surat | True | Srinagar, Surat |
| 5 | Shimla | True | Srinagar, Surat, Shimla |
| 6 | Delhi | False | Srinagar, Surat, Shimla |
| 7 | No read | Loop condition fails | Same three names |

**Why does a false result for Bangalore allow Chennai to be checked?** The `if` controls only the print.

The closing brace returns control to the loop update.

The outer loop ends when the index reaches seven.

**Two questions, two counts** — The loop boundary is checked eight times, the prefix test runs seven times and the print runs three times.

If you include Surat twice in the input, the simple filter will print it twice.

It preserves order and duplicates.

### Extra — Handle a partially filled array safely

#### Program 13 · `SafeCityFilter.java`

```java
class SafeCityFilter {
    public static void main(String[] args) {
        String[] cities = {"Surat", null, "", "shimla", "Srinagar"};
        int matches = 0;
        for (int i = 0; i < cities.length; i++) {
            String city = cities[i];
            if (city != null && city.startsWith("S")) {
                System.out.println(city);
                matches++;
            }
        }
        System.out.println("Matches = " + matches);
    }
}
```

**Output**

```text
Surat
Srinagar
Matches = 2
```

**Walkthrough** — The first test prevents a call on null.

Java short-circuits `&&` when the left operand is false.

An empty String is a real object and fails the prefix check cleanly.

Lowercase shimla fails because the comparison is case-sensitive.

The counter changes only when a name is printed.

**Extra interview note** — `==` between two String references tests whether they refer to the same object. `equals` compares text. Use `"Surat".equals(city)` when you need an exact match that also handles a null city. A prefix test needs its own null guard.

<a id="lesson-18-bank"></a>

## 🏦 10. SBI classroom assignment — Customers below ₹2,000

Sir gave the class **ten minutes**.

Create customer records with a name, account balance and mobile number.

Store the objects in a **Customer array**.

Traverse the array and print the names of customers whose balance is **strictly less than ₹2,000**.

He suggested ten sample customers with three or four matching records.

He briefly mentioned an ArrayList and immediately clarified that this exercise should use an array. He asked students to follow Java naming conventions and separate the model from the driver.

### Design before coding

| Role | Responsibility | Information needed |
|---|---|---|
| `Customer` | Represent one customer | Name, balance and mobile number |
| Constructor | Initialize one object | One argument for each field |
| `Customer[]` | Hold the records together | Ten customer references |
| Driver | Create sample data and start processing | The array and threshold |
| Processing method | Visit records, check the rule and print names | A customer array and minimum balance |

**Storage phase** means creating the records and saving their references. **Processing phase** means visiting those records and applying the business rule.

Sir pointed out this distinction during a student’s screen share.

### Full ten-customer solution

This worked example uses whole rupees and masked mobile values.

The named processing helper is an extra way to make the two phases visible.

For a single-file run, keep the two top-level classes together.

In Eclipse you can also move Customer to `Customer.java` in the same package.

#### Program 14 · `BankDriver.java`

```java
class BankDriver {
    public static void main(String[] args) {
        Customer[] customers = new Customer[10];
        customers[0] = new Customer("Afnan", 1500, "XX01");
        customers[1] = new Customer("Neha", 2000, "XX02");
        customers[2] = new Customer("Rahul", 3500, "XX03");
        customers[3] = new Customer("Sanjay", 950, "XX04");
        customers[4] = new Customer("Priya", 1999, "XX05");
        customers[5] = new Customer("Aman", 2001, "XX06");
        customers[6] = new Customer("Kiran", 4800, "XX07");
        customers[7] = new Customer("Sara", 0, "XX08");
        customers[8] = new Customer("Ravi", 2700, "XX09");
        customers[9] = new Customer("Meera", 8000, "XX10");

        printLowBalance(customers, 2000);
    }
    static void printLowBalance(Customer[] customers, int minimum) {
        for (int i = 0; i < customers.length; i++) {
            Customer customer = customers[i];
            if (customer.balance < minimum) {
                System.out.println(customer.name);
            }
        }
    }
}
class Customer {
    String name;
    int balance;
    String mobile;

    Customer(String name, int balance, String mobile) {
        this.name = name;
        this.balance = balance;
        this.mobile = mobile;
    }
}
```

**Output**

```text
Afnan
Sanjay
Priya
Sara
```

**Walkthrough** — The program creates one array and ten Customer objects.

The driver fills indexes 0 through 9 before calling the helper.

Each call to the constructor assigns its parameters to that object’s fields.

The helper takes a copy of the array reference, visits the same records and prints only the names requested.

### Read the code line by line

1. `new Customer[10]` creates ten reference positions. They all start null.
2. Each assignment evaluates `new Customer(...)`. Inside the constructor, `this.name` identifies the field, while `name` identifies the parameter. The same applies to balance and mobile.
3. The reference returned by object creation is stored at the chosen index. The mobile number is text because it is an identifier and may contain formatting or leading zeros.
4. `printLowBalance(customers, 2000)` passes the data and rule to a separate method. The numeric threshold is supplied once.
5. `i < customers.length` ensures that `customers[i]` is reached only for a valid index.
6. `Customer customer = customers[i]` copies a reference. This statement creates no new Customer object.
7. `customer.balance < minimum` reads the current customer’s balance. When the test succeeds, `customer.name` supplies the text for the print.
8. After either outcome, `i++` selects the next slot. After index 9, the next test fails. Control returns to the driver.

### Execution diagram

```mermaid
flowchart TD
    A["Create and populate Customer array"] --> B["Start i at 0"]
    B --> C{"i less than array length?"}
    C -->|Yes| D["Read customers at index i"]
    D --> E{"Balance below 2000?"}
    E -->|Yes| F["Print customer name"]
    E -->|No| G["Increment i"]
    F --> G
    G --> C
    C -->|No| H["Return to driver"]
    style A fill:#dbeafe,color:#1e3a8a
    style E fill:#fef3c7,color:#713f12
    style F fill:#dcfce7,color:#14532d
```

### Complete dry run

| i | Name | Balance | Below ₹2,000? | Printed | Total matches so far |
|---:|---|---:|---|---|---:|
| 0 | Afnan | ₹1,500 | Yes | Afnan | 1 |
| 1 | Neha | ₹2,000 | No | — | 1 |
| 2 | Rahul | ₹3,500 | No | — | 1 |
| 3 | Sanjay | ₹950 | Yes | Sanjay | 2 |
| 4 | Priya | ₹1,999 | Yes | Priya | 3 |
| 5 | Aman | ₹2,001 | No | — | 3 |
| 6 | Kiran | ₹4,800 | No | — | 3 |
| 7 | Sara | ₹0 | Yes | Sara | 4 |
| 8 | Ravi | ₹2,700 | No | — | 4 |
| 9 | Meera | ₹8,000 | No | — | 4 |

The final column is a manual trace. The program itself only prints names. **Ten records inspected, four names printed, eleven loop-condition checks.** Changing `<` to `<=` adds Neha. A balance of zero qualifies because zero is below the threshold.

### Extra — What if the array contains unused slots?

The class solution fills all ten slots.

If one is unused, accessing its balance can throw a NullPointerException.

The next example uses a smaller array with one missing record and returns the number of matches to the caller.

#### Program 15 · `BalanceCount.java`

```java
class BalanceCount {
    public static void main(String[] args) {
        BalanceRecord[] records = new BalanceRecord[4];
        records[0] = new BalanceRecord(1999);
        records[2] = new BalanceRecord(2000);
        records[3] = new BalanceRecord(2001);
        int total = countBelow(records, 2000);
        System.out.println("Below minimum = " + total);
        System.out.println("Empty array = " + countBelow(new BalanceRecord[0], 2000));
    }
    static int countBelow(BalanceRecord[] records, int limit) {
        int count = 0;
        for (int i = 0; i < records.length; i++) {
            BalanceRecord record = records[i];
            if (record != null && record.balance < limit) {
                count++;
            }
        }
        return count;
    }
}
class BalanceRecord {
    int balance;
    BalanceRecord(int balance) {
        this.balance = balance;
    }
}
```

**Output**

```text
Below minimum = 1
Empty array = 0
```

**Walkthrough** — Index 1 is null and safely skipped. ₹1,999 qualifies, while ₹2,000 and ₹2,001 do not.

The return statement is after the loop so every slot can contribute. A zero-length array starts with a failed loop test.

Its count stays zero.

## 🗣️ 11. Code review and the real-world connection

During screen sharing Sir reviewed student solutions in groups, including students joining online.

He asked them to scroll to the model, constructor, driver and processing logic.

One student had already completed the filtering method when Sir asked about the next step.

| What Sir checked | How to review your own program |
|---|---|
| Customer fields and constructor | Are all three arguments assigned to the intended fields? |
| A separate model and driver | Can you point to the data class without searching through all of main? |
| Storage before processing | Can you identify the line where the last object is stored and the loop starts? |
| Correct condition | Does a balance of exactly ₹2,000 stay out of the output? |
| Meaningful names | Prefer `Customer`, `customers` and `printLowBalance` over unexplained abbreviations. |
| Compilation | Resolve the first compiler error and rebuild before trying to interpret output. |

Sir teased one student about posting advanced concepts on LinkedIn while struggling with basic compiler errors.

He encouraged students to fix the fundamentals, ask nearby classmates for help and practise.

During online screen sharing, two similar names briefly caused confusion about whose program was being shown.

The useful lesson is to be able to explain your own logic from storage through output.

### Why the banking example matters

Sir connected the filter to messages about **monthly average balance (MAB)**.

The action inside a matching branch could be queuing a notification instead of printing the name. A real application would also need appropriate data and rules for deciding when that alert applies.

**Correction** — The exercise compares a single stored balance with an illustrative threshold.

Calculating a monthly average would need a defined time period and the relevant balance history.

The example does not describe a current SBI policy or send any messages.

### How expensive is the customer filter?

The loop reads all n entries to find every matching customer.

Each visit performs a fixed amount of work for the numeric comparison.

That gives **O(n) time** and **O(1) extra working space** for the scan, excluding the input records and output.

If you save all k matches into a new result array, that result needs O(k) space.

| Number of input records | Checks of the balance with all slots filled | Loop bound checks | Names printed |
|---:|---:|---:|---|
| 0 | 0 | 1 | 0 |
| 10 | 10 | 11 | 4 in the example |
| 10,000 | 10,000 | 10,001 | Depends on balances |
| 1,000,000 | 1,000,000 | 1,000,001 | Depends on balances |

<a id="lesson-18-practice"></a>

## 🛠️ 12. Extra worked practice — Invoice array

Sir’s earlier assignment was to create a custom type, such as an invoice, and store several instances. This solution also applies the loop and condition from the second half of class.

**Requirement** — Print the IDs of unpaid invoices and calculate the unpaid total. Keep the sum outside the loop so it survives between iterations.

#### Program 16 · `InvoiceDriver.java`

```java
class InvoiceDriver {
    public static void main(String[] args) {
        Invoice[] invoices = {
            new Invoice("INV01", 500, false),
            new Invoice("INV02", 800, true),
            new Invoice("INV03", 1200, false)
        };
        int outstanding = 0;
        for (int i = 0; i < invoices.length; i++) {
            Invoice invoice = invoices[i];
            if (!invoice.paid) {
                System.out.println(invoice.id);
                outstanding += invoice.amount;
            }
        }
        System.out.println("Outstanding = " + outstanding);
    }
}
class Invoice {
    String id;
    int amount;
    boolean paid;
    Invoice(String id, int amount, boolean paid) {
        this.id = id;
        this.amount = amount;
        this.paid = paid;
    }
}
```

**Output**

```text
INV01
INV03
Outstanding = 1700
```

**Walkthrough** — The boolean field records payment status. `!invoice.paid` is true only for an unpaid invoice.

The sum increases from 0 to 500, stays at 500 when the second invoice is skipped, then becomes 1,700.

Printing after the loop produces one final total.

### Extra practice — How would you return the matching elements?

Printing is useful for a console demonstration.

If another method needs a result array of exactly the right size, first count the matches, allocate that many slots and then fill them.

This example uses the same balance threshold with integer amounts so you can focus on the indexes.

#### Program 17 · `CollectBalances.java`

```java
class CollectBalances {
    public static void main(String[] args) {
        int[] balances = {1500, 2000, 3500, 950, 1999, 2001};
        int[] selected = below(balances, 2000);
        System.out.println(java.util.Arrays.toString(selected));
        System.out.println(java.util.Arrays.toString(below(balances, 0)));
    }
    static int[] below(int[] balances, int limit) {
        int count = 0;
        for (int i = 0; i < balances.length; i++) {
            if (balances[i] < limit) count++;
        }
        int[] result = new int[count];
        int write = 0;
        for (int i = 0; i < balances.length; i++) {
            if (balances[i] < limit) {
                result[write] = balances[i];
                write++;
            }
        }
        return result;
    }
}
```

**Output**

```text
[1500, 950, 1999]
[]
```

**Walkthrough** — The first pass counts three qualifying values.

The second pass reads indexes 0, 3 and 4 and writes them at result indexes 0, 1 and 2. `i` advances for every input value, while `write` advances only for a match.

Two full passes still take O(n) time.

With limit zero, the result is an empty array.

## 🧪 13. Debugging checklist

| Symptom | Likely cause | What to inspect |
|---|---|---|
| Last iteration throws an index exception | Used `<= length` | Compare the failing index with the array length |
| First customer never appears | Counter started at 1 | Step through the initializer |
| Accessing a name throws a null-pointer exception | An object was never assigned to a slot | Inspect `customers[i]` before reading fields |
| Only one record gets processed | Return or exit placed inside the loop | Check which method or block ends early |
| Every customer is printed | Print is outside the condition or there is a stray semicolon | Inspect the braces and the line after `if` |
| Match count is always 0 or 1 | Counter reset in each iteration | Declare and initialize the counter before the loop |
| The wrong names are selected | Used equality instead of a prefix comparison | Compare `equals` and `startsWith` with actual input |
| The loop never advances | Update is missing or counter is reset | Watch the index after each pass |

## 🎓 14. Interview revision

| Question | Short answer |
|---|---|
| Is an array an object in Java? | Yes, even when its component type is primitive. |
| Can I choose its size at runtime? | Yes. The chosen length stays fixed for that array object. |
| How do I find the last valid index? | For a nonempty array it is `length - 1`. An empty array has no valid index. |
| Does `new User[5]` invoke five User constructors? | No. It creates one array containing five null references. |
| Do two references mean two objects? | No. Both references can lead to the same object. |
| How is an empty array different from a null array reference? | An empty array has length 0. Reading length through a null reference throws an exception. |
| Why is indexed read constant time? | The known index selects a slot directly without a scan. |
| Which part of a normal for loop runs only once? | The initializer. |
| How many successful iterations occur for `i = 0; i < 10; i++`? | Ten, followed by a failed eleventh condition check. |
| Does a false if inside a loop end the loop? | No. It skips that branch. The loop still follows its own update and condition. |
| Why separate storage and processing? | It lets you change how records are supplied without rewriting the filtering rule. |
| How do you test a strict threshold? | Try a value just below it, exactly on it and just above it. |

### Independent practice

- [ ] Predict the five product-ID slots before each assignment and confirm the values with **F6**.
- [ ] Print all five IDs in reverse. Check what your loop does with a zero-length array.
- [ ] Store five users. Change one user’s name through an array slot and inspect the original reference.
- [ ] Extend the city filter to accept uppercase S and lowercase s. Test a null slot and an empty string.
- [ ] Modify the bank program to count customers below, at and above ₹2,000 separately. For the ten supplied records the counts should be **4, 1 and 5**.
- [ ] Return only the matching Customer references using the two-pass approach. Check that changing the returned array’s slots does not change the original array’s slots. Then investigate what happens when you change a shared object’s field.

**Final recall** — The array decides what is stored, the loop decides which slots are visited and the condition decides which actions run.

In the banking program, ten records, eleven loop tests and four printed names are all correct at the same time.

**Next lesson** — Day 20 · Java While and do while and Scanner Class covers interactive input, repetition and early exits.

---

[← Previous](17-Control-Flow-If-Else-If-and-Else-Day-18.md) · [Class index](README.md) · [Next →](19-While-Do-While-and-Scanner-Day-20.md)
