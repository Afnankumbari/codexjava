<a id="lesson-19"></a>

## 19 - While, Do While and Scanner - Day 20

[← Previous](18-Arrays-and-For-Loops-Day-19.md) · [Class index](README.md) · [Next →](20-Git-Introduction-and-Basic-Commands-Day-21.md)

**📖 How do while, do-while and Scanner work?**

A `while` loop checks its condition first. A `do-while` loop runs the body once before checking.

A `Scanner` reads input. `nextInt()` reads a whole number. `nextLine()` reads the rest of the current line.

**💡 Example** — A menu should appear at least once. Use `do-while` and repeat until the user chooses Exit.

# ☕ 19 - Java While and do while and Scanner Class day 20

**Kodewala Java | Day 20**

**Today’s problem** — A customer enters a product name, mistypes the price and then supplies a delivery address.

How can Java ask for just the price again, keep the name and read the entire address?

By the end, you’ll also know when a loop should skip one item, stop searching or leave the method altogether.

[Input and Scanner](#lesson-19-input) · [The missing address](#lesson-19-address) · [Memory and cleanup](#lesson-19-memory) · [Validation](#lesson-19-validation) · [Loops](#lesson-19-loops) · [Guessing game](#lesson-19-game) · [Loop control](#lesson-19-control) · [Revision and practice](#lesson-19-revision)

> **Source and scope** — These notes follow the Day 20 captions in lecture order. The programs reconstruct the examples described aloud. Exact editor contents and screen-only details could not be verified. Sample inputs and names show the logic. Sections labelled **Extra** or **Correction** add explanation beyond the class.

**Run the examples** — Each Java block below is a separate program.

Save it using the class name, for example `ProductDemo.java`.

Run `java ProductDemo.java` with Java 21, or open the class in Eclipse and choose **Run As → Java Application**.

In the console, enter each input on its own line unless the example says otherwise.

<a id="lesson-19-input"></a>

## 🟦 1. From a user to a Java program

Sir opened with **draw.io**.

During an interview, a diagram can show where data comes from, which component reads it and what happens when a value is wrong.

He briefly checked that online students could hear him, then drew the user and the application.

**User** — A person or another system that interacts with an application to get something done. The person placing an order is only one of the users in a company.

| User | Example from class | What the application receives |
|---|---|---|
| External customer | Someone using a shopping or food-delivery app at home | Product, order and address |
| Internal employee | A marketing employee using an internal tool | A file or a report request |
| Support agent | A call-centre employee who puts a caller on hold to look up details | Customer or order identifier |
| Operator | Someone processing scanned documents | A document for OCR |

**OCR (Optical Character Recognition)** converts text visible in an image or scanned page into machine-readable text. An operator can give a processing program the name of a file as input.

### Command-line arguments

**Definition** — Command-line arguments are the strings supplied to a program when it is launched. Java passes them to the conventional `main(String[] args)` entry point in a zero-based array.

```java
class LaunchDemo {
    public static void main(String[] args) {
        System.out.println("Number of arguments = " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println(i + " -> " + args[i]);
        }
    }
}
```

Run `java LaunchDemo.java "iPhone 18" 75000 "BTM Layout"`.

```text
Number of arguments = 3
0 -> iPhone 18
1 -> 75000
2 -> BTM Layout
```

- The quotes keep each multiword value together. `args.length` counts three arguments.
- The loop visits indexes 0, 1 and 2. Even `args[1]` is a **String**. Convert it before doing arithmetic.
- In Sir’s five-input example, getting one field wrong meant launching the command again. A program can also combine launch arguments with interactive prompts to recover missing values.

**Interactive input** means the running program can receive a value, respond to it and request another value.

Sir compared it to a form that asks you to correct an email field when you enter your age there.

```mermaid
flowchart TD
    A["Launch command"] --> B["String array args"]
    B --> C["Application"]
    D["Keyboard or redirected input"] --> E["System.in"]
    E --> F["Scanner reads a value"]
    F --> G{"Valid input?"}
    G -->|Yes| C
    G -->|No| H["Explain the error and discard bad input"]
    H --> F
    style G fill:#fef3c7,color:#713f12
    style C fill:#dcfce7,color:#14532d
```

## 🟩 2. Scanner and System.in

**Scanner** — A class in `java.util` that splits input into tokens and can interpret them as values such as an `int`, `double` or `boolean`. It can also read a line of text.

| Term | Interview-ready definition |
|---|---|
| Package | A namespace that groups related Java types. `Scanner` belongs to `java.util`. |
| Import | A declaration that lets you refer to a type by its short name. Types in `java.lang`, such as `System` and `String`, are available automatically. |
| Input stream | A source from which a program reads a sequence of bytes. |
| `System.in` | Java’s standard input stream. It usually receives keyboard input from the console and can be redirected. |
| Constructor overloading | Providing multiple constructors with different parameter lists in one class. Scanner can be constructed from a stream, file or string. |
| Token | One unit of input separated by a delimiter. By default, Scanner uses whitespace as the delimiter. |
| Blocking read | A read that waits until the required input arrives or the source ends. |

### First console program

```java
import java.util.Scanner;

class NameDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter product name");
        String name = sc.nextLine();
        System.out.println("Product = " + name);
        sc.close();
    }
}
```

**Input** — `iPhone 18`

```text
Enter product name
Product = iPhone 18
```

**Walkthrough**

1. `import java.util.Scanner;` makes the short class name available.
2. `new Scanner(System.in)` creates a reader around the existing standard input stream. `sc` holds a reference to it.
3. `println` tells the user what to enter. Scanner itself does not display a prompt.
4. `nextLine()` waits for a complete line. Sir pointed out the active red stop button in Eclipse. The program can be running normally while waiting for input.
5. The returned string keeps the space in `iPhone 18`. The following line prints it.
6. This standalone program closes the scanner after the last read. See section 4 before doing that in a larger application.

**Eclipse tips from class** — Press **Ctrl + Shift + T** and search for `*Scan*` when you only remember part of a class name. Use **Ctrl + Space** for completion and select `java.util.Scanner`. Inspect the constructor list to see the available input sources.

### Which method should I call?

| Method | Return type | What it reads or checks |
|---|---|---|
| `next()` | `String` | One token. Given `BTM Layout`, it returns `BTM`. |
| `nextLine()` | `String` | The remainder of the line, excluding its line separator. It may return an empty string. |
| `nextInt()` | `int` | The next token as a whole number within the int range. |
| `nextFloat()` / `nextDouble()` | `float` / `double` | A numeric token such as `49.5` under a matching locale. |
| `nextBoolean()` | `boolean` | A token matching true or false, ignoring case. |
| `nextBigInteger()` | `BigInteger` | An integer that can exceed the range of primitive integer types. |
| `hasNextInt()` | `boolean` | Whether the next token can be read as an int. Leaves it available. |
| `hasNextLine()` | `boolean` | Whether another line is available. May wait for input. |

**Correction — Does `next()` read one character?** It reads one token.

Typing `Java Backend` gives `Java`.

For the first character of that token, use `sc.next().charAt(0)`.

The entire token is consumed even though you keep only `'J'`.

<a id="lesson-19-address"></a>

## 🟧 3. Product name, price and the missing address

Sir built this example in stages. First he read a product name, then added an integer price. Both printed correctly. The surprise came when he added a delivery address after the price.

### Reproduce the problem

```java
import java.util.Scanner;

class MissingAddress {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String name = sc.nextLine();
            int price = sc.nextInt();
            String address = sc.nextLine();
            System.out.println(name + " | " + price + " | [" + address + "]");
        }
    }
}
```

**Enter these three lines**

```text
iPhone 18
75000
BTM Layout Bengaluru
```

**Actual output**

```text
iPhone 18 | 75000 | []
```

The brackets expose the empty string. When entering data interactively, the program can finish before you even get to type the address.

| Step | Call | Returned value | Where the next read starts |
|---|---|---|---|
| 1 | `sc.nextLine()` | `"iPhone 18"` | Start of the price line |
| 2 | `sc.nextInt()` | `75000` | Just after the last digit, before the line ending |
| 3 | `sc.nextLine()` | `""` | Start of the address line |
| 4 | Another `sc.nextLine()` | `"BTM Layout Bengaluru"` | After the address line |

### Fix the input sequence

```java
import java.util.Scanner;

class ProductDemo {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String name = sc.nextLine();
            int price = sc.nextInt();
            sc.nextLine();  // Finish the price line
            String address = sc.nextLine();
            System.out.println(name + " | " + price + " | [" + address + "]");
        }
    }
}
```

**Output with the same input**

```text
iPhone 18 | 75000 | [BTM Layout Bengaluru]
```

**Student doubt — Does this happen only with integers?** The same effect can follow `nextDouble()`, `nextBoolean()` or `next()`.

Token reads and line reads stop in different places. A newline is commonly written as `\n`.

Scanner also recognises other line separators.

**Extra boundary case** — If the user types `75000 BTM Layout` on one line, the extra `nextLine()` will discard the address too.

Use the fix above when each field has its own line.

For a line-based form, another option is to read every field with `nextLine()` and parse the numeric line separately.

<a id="lesson-19-memory"></a>

## 🟪 4. Closing resources and garbage collection

Sir used two analogies. Close a door after using it. A person cleaning a room keeps the remote and throws away torn paper. These explain two different jobs in Java.

| Concept | Meaning |
|---|---|
| Resource | Something the program uses that may need explicit release, such as a file or network connection. |
| Reference | A value through which Java code can access an object. |
| Heap | The JVM memory area where objects and arrays are allocated in the Java execution model. |
| Garbage collection | Automatic reclamation of memory occupied by objects that are no longer reachable through live references. |
| Try-with-resources | A Java construct that calls `close()` when its block exits, including when an exception interrupts execution. |

**Conceptual view while reading the product**

```mermaid
flowchart LR
    subgraph M["main method · local variables"]
        S["sc"]
        N["name"]
        P["price = 75000"]
    end
    subgraph H["Objects"]
        O["Scanner"]
        T["String · iPhone 18"]
    end
    S --> O
    N --> T
    O -->|reads from| I["System.in"]
    style O fill:#dbeafe,color:#1e3a8a
    style I fill:#fef3c7,color:#713f12
```

**Student question — If Java has a garbage collector, why close the scanner manually?**

Garbage collection deals with memory.

Your program may need to release a file handle immediately.

Sir asked the class to imagine a busy shopping application opening a resource for each of thousands of orders.

Leaving those resources open can exhaust the available handles or connections.

**Corrections to remember for interviews**

- `sc.close()` closes the scanner and its closeable source. The scanner object can remain reachable after closing.
- `sc = null` removes one reference. Other references may still exist. Explicitly assigning `null` is usually unnecessary and cannot guarantee immediate collection.
- A scanner wrapping `System.in` closes standard input when closed. Share one scanner across methods. Let the code that owns the input decide when all reading is finished.
- A helper receiving a scanner from its caller should usually leave it open for the caller. The standalone programs here finish all reads before closing.

<a id="lesson-19-validation"></a>

## 🛡️ 5. Validate the price before reading it

**Input validation** checks whether supplied data meets the required format and business rules. **InputMismatchException** is the runtime exception Scanner can throw when a token cannot be interpreted as the requested type or is outside its range.

Sir first tried a valid price and then a price written in words. He introduced `hasNextInt()` before moving to loops.

```java
import java.util.Scanner;

class PriceCheck {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextInt()) {
                int price = sc.nextInt();
                System.out.println("Price = " + price);
            } else {
                System.out.println("Enter the price as a whole number.");
            }
        }
    }
}
```

| Input for a fresh run | What happens |
|---|---|
| `100000` | `Price = 100000` |
| `one lakh` or `1lakh` | The first token fails the check. The program prints the instruction. |
| `1 lakh` | The first token is `1`, so the program reads 1 and leaves `lakh`. |
| `-25` | Valid integer syntax. Add a business rule if prices must be positive. |
| `2147483648` | Too large for an `int`. The check returns false. |

**Why two calls?** `hasNextInt()` inspects the token. `nextInt()` consumes it.

Rechecking an invalid token inside a loop without consuming it repeats the same failure.

The complete practice program at the end solves this by reading one whole line per attempt.

**Student question — Can Scanner read from a file?** Yes. Sir showed overloaded constructors. A scanner created with `new Scanner("orders.txt")` reads the literal text `orders.txt`. To open a file, supply a file or path object.

### Extra worked example — Read the available lines of a file

Create `orders.txt` in the working directory with two lines, `Bangalore` and `Mumbai`.

```java
import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

class ReadOrders {
    public static void main(String[] args) throws IOException {
        try (Scanner file = new Scanner(Path.of("orders.txt"))) {
            while (file.hasNextLine()) {
                System.out.println(file.nextLine());
            }
        }
    }
}
```

**Output**

```text
Bangalore
Mumbai
```

`Path.of` identifies the file. Opening it may fail, so the example declares `throws IOException`. The loop checks for a line before reading it. After the second line, it reaches **EOF** (end of file), exits and closes the file. A normal file scan finishes at EOF. Monitoring future additions to a growing file needs additional logic.

<a id="lesson-19-loops"></a>

## 🔁 6. From yesterday’s for loop to today’s while loop

**Loop** — A control-flow structure that repeats a block of statements.

An **iteration** is one pass through the body.

The **condition** is the boolean expression that decides whether execution should continue.

Sir asked when the class would prefer `for`.

If you have 2,000 customers, one full traversal visits 2,000 records. A list of one lakh orders gives a known upper bound even when a search finishes early.

### Requirement 1 — Count every Bangalore order

Imagine a manager asks how many of 10,000 orders came from Bangalore. This smaller array makes the same logic easy to trace.

```java
class CountOrders {
    public static void main(String[] args) {
        String[] cities = {"Mumbai", "Bangalore", "Delhi", "Bangalore"};
        int count = 0;
        for (int i = 0; i < cities.length; i++) {
            if ("Bangalore".equals(cities[i])) {
                count++;
            }
        }
        System.out.println("Bangalore orders = " + count);
    }
}
```

**Output** — `Bangalore orders = 2`

| Index | City | Count after this iteration |
|---|---|---:|
| 0 | Mumbai | 0 |
| 1 | Bangalore | 1 |
| 2 | Delhi | 1 |
| 3 | Bangalore | 2 |

The counter starts at zero. `equals` compares the text. Each match increases the counter once. Printing after the loop gives the final total. A `break` at index 1 would miss the second match.

### Requirement 2 — Continue until something changes

**While loop** — An entry-controlled loop that evaluates its condition before each iteration. If the condition starts false, the body runs zero times.

Sir compared it to waiting for a friend. You can describe when the wait ends even though you don’t know whether it will take a minute or an hour. Likewise, a reader may receive 100 lines or 5,000.

```java
class CounterDemo {
    public static void main(String[] args) {
        int number = 0;
        int max = 10;
        while (number < max) {
            System.out.print(number + " ");
            number++;
        }
    }
}
```

**Output**

```text
0 1 2 3 4 5 6 7 8 9
```

1. Initialize `number` once before entering the loop. `max` is the exclusive upper limit.
2. Check `number < max`. At zero the condition is true, so Java prints 0.
3. `number++` increases the value by one. As a standalone update here, it has the same effect as `number = number + 1`.
4. After printing 9, the update makes the value 10. The eleventh check fails. There were ten executions of the body.

**Infinite loop** — A loop that never reaches a terminating condition or exit. Removing `number++` here keeps testing `0 < 10` forever. When debugging, watch the variable that is supposed to change.

<a id="lesson-19-game"></a>

## 🎯 7. Guess the lucky number

Sir joked about reading minds and asked for a lucky number.

Someone suggested 7.

He chose **13** and told the user to guess between 0 and 100. A correct first attempt ends the game immediately.

Other players may keep trying all day.

**Class reconstruction** — This version assumes integer input. The suggested range is a player instruction. The program checks equality only.

```java
import java.util.Scanner;

class LuckyNumber {
    public static void main(String[] args) {
        final int luckyNumber = 13;
        int guess = 0;
        try (Scanner sc = new Scanner(System.in)) {
            while (guess != luckyNumber) {
                System.out.println("Enter a number from 0 to 100");
                guess = sc.nextInt();
                if (guess == luckyNumber) {
                    System.out.println("You won!");
                } else {
                    System.out.println("Try again");
                }
            }
        }
    }
}
```

**Input** — Enter 7, 30 and 13 on separate lines.

```text
Enter a number from 0 to 100
Try again
Enter a number from 0 to 100
Try again
Enter a number from 0 to 100
You won!
```

### Execution flow

```mermaid
flowchart TD
    A["Set target to 13 and guess to 0"] --> B{"guess != 13?"}
    B -->|Yes| C["Read another guess"]
    C --> D{"guess == 13?"}
    D -->|No| E["Print Try again"]
    D -->|Yes| F["Print You won!"]
    E --> B
    F --> B
    B -->|No| G["Close scanner and finish"]
    style E fill:#ffedd5,color:#9a3412
    style F fill:#dcfce7,color:#14532d
```

| Check | Guess before test | Enter body? | New input | Message |
|---|---:|---|---:|---|
| 1 | 0 | Yes | 7 | Try again |
| 2 | 7 | Yes | 30 | Try again |
| 3 | 30 | Yes | 13 | You won! |
| 4 | 13 | No | — | Program ends |

**Why does the game stop?** `final` keeps the target fixed. `!=` asks whether the previous guess differs from the target. `nextInt()` replaces the old guess.

The `if` chooses a message.

Printing the winning message alone cannot stop the loop.

The next condition check does that.

**Extra interview twist** — If the target were 0, the initial guess would already match and the game would never prompt. A `do-while` loop avoids inventing a starting guess when the user must try at least once.

## 🟨 8. Do-while and the ATM menu

**Do-while loop** — An exit-controlled loop that runs the body once before its first condition check.

It repeats while the condition remains true.

The semicolon after `while (condition);` is part of the syntax.

### Sir’s comparison with input 5

```java
class LoopComparison {
    public static void main(String[] args) {
        int input = 5;
        while (input > 10) {
            System.out.println("while " + input);
            input--;
        }
        do {
            System.out.println("do-while " + input);
            input--;
        } while (input > 10);
    }
}
```

**Output** — `do-while 5`

The first test is `5 > 10`, so the first body is skipped.

The second body prints 5 and decreases it to 4.

Then `4 > 10` fails.

The decrement is included to let this example end if you try a larger initial value.

### Extra program based on Sir’s ATM example

An ATM must show the menu before the customer can choose whether to exit. This classroom simulation prints a sample balance.

```java
import java.util.Scanner;

class MenuDemo {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int choice;
            do {
                System.out.println("1. Balance   2. Exit");
                choice = sc.nextInt();
                if (choice == 1) {
                    System.out.println("Balance = 2500");
                } else if (choice != 2) {
                    System.out.println("Invalid choice");
                }
            } while (choice != 2);
            System.out.println("Goodbye");
        }
    }
}
```

**Input** — 1, then 2.

```text
1. Balance   2. Exit
Balance = 2500
1. Balance   2. Exit
Goodbye
```

`choice` is declared outside the body so the condition can access it. Selecting 1 prints the balance and repeats. Selecting 2 makes the condition false. Any other integer shows the error and repeats.

| Feature | Basic `for` | `while` | `do-while` |
|---|---|---|---|
| First check | Before body | Before body | After body |
| Minimum body executions | 0 | 0 | 1 |
| Usual update | Header | Inside body | Inside body |
| Natural use | Visit every array index | Read while data exists | Ask before deciding to repeat |

**Correction** — A known size is a useful guide for choosing a loop.

Java also permits a `for` loop with an unknown iteration count and a `while` loop with a fixed bound.

Choose the version that makes the stopping rule easiest to check.

<a id="lesson-19-control"></a>

## 🚦 9. Performance and break

Sir asked what matters once two programs produce the same output. His point was to look at **how much work each program does**. He returned to Bangalore with a different question.

**Requirement** — Does Bangalore appear anywhere in the list? Duplicates are allowed. One match settles this question.

**Break** — An unlabelled `break` immediately exits the nearest enclosing loop or `switch` and transfers control to the statement following it.

```java
class FindCity {
    public static void main(String[] args) {
        String[] cities = {"Mumbai", "Delhi", "Bangalore", "Bangalore", "Pune"};
        boolean found = false;
        int checks = 0;

        for (int index = 0; index < cities.length; index++) {
            String currentCity = cities[index];
            checks++;
            if ("Bangalore".equals(currentCity)) {
                found = true;
                break;
            }
        }
        System.out.println("Found = " + found);
        System.out.println("Checks = " + checks);
    }
}
```

**Output**

```text
Found = true
Checks = 3
```

| Index | Read | Result | Next action |
|---|---|---|---|
| 0 | Mumbai | False | Increment index |
| 1 | Delhi | False | Increment index |
| 2 | Bangalore | True | Set `found` and exit loop |
| 3 and 4 | Skipped | Already answered | Print result after loop |

- `found` starts false so a missing city or empty array gives the right answer.
- `checks` is added to show the number of comparisons. `currentCity` holds the element at the current index.
- `"Bangalore".equals(currentCity)` compares text safely even when the array element is `null`.
- The lines after the loop still run. This is the key difference from returning from `main`.

**Classroom exchange** — A student suggested `while`.

Sir asked why changing the loop keyword would make the search faster.

The array already has a known length.

It is the **early exit** that saves comparisons. A `while` loop with the same exit rule can do the same amount of work.

**Newspaper analogy** — You have ten shops to try.

Shop 3 has the newspaper.

You can go home because you have what you need.

If the question were how many shops sell it, you would still have to check the other seven.

### Complexity and exact savings

**Time complexity** describes how the amount of work grows with input size. **Auxiliary space** is the extra working memory used beyond the input.

Here `n` is the number of entries, treating each city comparison as a bounded operation.

| Search case | Comparisons | Time |
|---|---:|---|
| First element matches | 1 | O(1) |
| First match is the 300th entry in 100,000 | 300 | 99,700 comparisons saved |
| Last element matches or target is absent | n | O(n) |
| Count every occurrence | n | O(n) |

Both count and search use **O(1) auxiliary space**. Early exit can save substantial work without changing the worst-case bound.

## ⏭️ 10. Continue and the positive-number exercise

**Continue** — An unlabelled `continue` skips the remaining statements in the current iteration of the nearest loop.

In a basic `for` loop it moves to the update expression.

In `while` and `do-while` it moves to the condition check.

Sir imagined a large array and a long block of processing logic. When the current number is irrelevant, skip it before doing the expensive work.

**Requirement** — Multiply every positive number by 10 and print the result.

```java
class PositiveNumbers {
    public static void main(String[] args) {
        int[] numbers = {10, -25, 0, 4, -2, 7};
        for (int index = 0; index < numbers.length; index++) {
            int currentNumber = numbers[index];
            if (currentNumber <= 0) {
                continue;
            }
            System.out.println(currentNumber * 10);
        }
    }
}
```

**Output**

```text
100
40
70
```

| Index | Value | Is `value <= 0` true? | Action |
|---|---:|---|---|
| 0 | 10 | No | Print 100 |
| 1 | −25 | Yes | Skip multiplication and update index |
| 2 | 0 | Yes | Skip zero |
| 3 | 4 | No | Print 40 |
| 4 | −2 | Yes | Skip negative value |
| 5 | 7 | No | Print 70 |

**Correction** — Sir traced `currentNumber < 0` with 10 and −25. That check skips negatives but processes zero. The requirement says **positive**, so the program above uses `<= 0`. If the requirement changes to **non-negative**, use `< 0`.

**Debug it in Eclipse** — Put a breakpoint on the `if` and press **F6**.

At −25, step over `continue`.

Watch control move to `index++` and then back to the loop condition.

All six numbers are inspected, but only three are multiplied.

The array itself stays unchanged.

**Common bug** — In a `while` loop, placing a counter update below `continue` can leave the loop stuck on the same element. Make sure every path advances the index or reads a new value.

## ↩️ 11. Return and the boundary of a method

**Return** — Ends the current method call and sends control back to its caller. A value-returning method supplies a compatible result. A `void` method may use `return;` to exit early.

Sir introduced `return` after comparing `break` and `continue`. This extra program shows where execution resumes.

```java
class CityLookup {
    static int findFirst(String[] cities, String target) {
        for (int i = 0; i < cities.length; i++) {
            if (target.equals(cities[i])) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String[] cities = {"Pune", "Bangalore", "Delhi", "Bangalore"};
        System.out.println(findFirst(cities, "Bangalore"));
        System.out.println(findFirst(cities, "Chennai"));
        System.out.println("Caller finished");
    }
}
```

**Output**

```text
1
-1
Caller finished
```

The first call returns index 1 immediately.

The second checks all four elements before returning −1, a value outside the valid index range.

The caller continues after both calls.

Putting `return -1` inside the loop after the first failed comparison would incorrectly report Bangalore as missing.

| Statement | What ends? | What can still run? |
|---|---|---|
| `continue` | Rest of this iteration | Later iterations and code after the loop |
| `break` | Nearest loop in these examples | Code after that loop in the same method |
| `return` | Entire current method call | Code in the caller after the call |

**Nested loops** — A plain `break` inside an inner loop exits that inner loop only. A `return` from inside it exits the method containing both loops.

## 📣 12. Closing discussion and instructor advice

- **Discipline** — Sir noticed empty benches and spoke to students staying in nearby PGs after travelling a long way for training. He encouraged roughly 150 days of regular attendance and serious practice over six months. Treat that as encouragement, not a placement guarantee.
- **Git and GitHub** — The class had been keeping code locally. Sir asked what happens if the laptop fails. He planned a session on saving work to a remote repository and wanted students to use it daily. He also mentioned Bitbucket. **Extra clarification** — A commit records a local snapshot. Pushing sends commits to the remote repository.
- **Class announcements at the time of recording** — The office would close for Gandhi Jayanti. Sir mentioned a possible extra GitHub session after the holiday and an online test the next day. A student asked about timing. Sir said the link would be sent in the first half of the day and remain available for at least 12 hours.
- **Test advice** — Attempt the test independently. Sir said the score was not a race with classmates and asked everyone to practise the day’s examples before the test.

<a id="lesson-19-revision"></a>

## 🧑‍💻 13. End-to-end practice — A complete product form

**Extra worked solution** — Sir suggested practising interactive input in a shopping or food-order application.

This version joins the day’s concepts.

It keeps the product name, rejects invalid prices, allows retries and reads a multiword address.

**Practice rules** — One field per line. The name and address must contain text. The price must be a positive whole number in the Java `int` range. If the input ends early, cancel the order.

```java
import java.util.Scanner;

class OrderForm {
    static String readText(Scanner sc, String label) {
        while (true) {
            System.out.println(label);
            if (!sc.hasNextLine()) {
                return null;
            }
            String value = sc.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("This field is required.");
                continue;
            }
            return value;
        }
    }

    static int readPrice(Scanner sc) {
        while (true) {
            String line = readText(sc, "Enter price");
            if (line == null) {
                return -1;
            }
            try {
                int price = Integer.parseInt(line);
                if (price > 0) {
                    return price;
                }
            } catch (NumberFormatException ex) {
                // Invalid or out-of-range integers use the retry message below.
            }
            System.out.println("Enter a positive whole number.");
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String name = readText(sc, "Enter product");
            if (name == null) {
                System.out.println("Order cancelled");
                return;
            }
            int price = readPrice(sc);
            if (price == -1) {
                System.out.println("Order cancelled");
                return;
            }
            String address = readText(sc, "Enter address");
            if (address == null) {
                System.out.println("Order cancelled");
                return;
            }
            System.out.println(name + " | Rs " + price + " | " + address);
        }
    }
}
```

**Sample input**

```text
iPhone 18
1 lakh
-25
75000
BTM Layout Bengaluru
```

**Output**

```text
Enter product
Enter price
Enter a positive whole number.
Enter price
Enter a positive whole number.
Enter price
Enter address
iPhone 18 | Rs 75000 | BTM Layout Bengaluru
```

### Trace the method calls

1. `main` creates one scanner. `readText` prints the label, checks for another line and trims outer spaces. Blank lines trigger `continue`. A valid name returns to `main` and stays there during price retries.
2. `readPrice` asks `readText` for the **whole line**. `Integer.parseInt("1 lakh")` throws `NumberFormatException` because the entire string cannot be converted to an integer. The `catch` block lets the program display the retry message.
3. `-25` parses correctly but fails `price > 0`. This separates a **format error** from a **business-rule failure**.
4. `75000` passes both checks. `return price` immediately exits the retry loop and the method.
5. `readText` reads the complete address. There is no leftover price-line separator because every field used `nextLine()`.
6. If input ends early, the helpers return `null` or −1. The caller cancels the order. Try-with-resources still closes the scanner on an early return.

**Why include a second validation technique?** The class’s `hasNextInt()` is useful when the next token is the intended unit.

This form treats an entire line as one field.

That is why `1 lakh` is rejected here rather than being read as 1.

## 🎓 14. Interview revision and independent practice

Try answering each question before reading the right column.

| Question | Short answer |
|---|---|
| Is Scanner the same thing as `System.in`? | `System.in` supplies bytes. Scanner reads and interprets the input. |
| Why can the program appear to pause? | A read or availability check can block while waiting for input. |
| Does `hasNextInt()` advance past a bad token? | No. Consume the invalid token or line before retrying. |
| Why can `nextLine()` return an empty string? | The current position may already be at the line ending. |
| Does assigning `null` release a file? | No. Close the resource explicitly or use try-with-resources. |
| How many times does a false initial condition run the body? | Zero for `while`. Once for `do-while` if control reaches its body. |
| Why avoid `break` when counting all matches? | Unvisited elements may contain more matches. |
| Does `continue` skip the update of a basic `for` loop? | No. Control moves to the update and then the condition check. |
| Does `return` in a helper end the whole program? | It ends that invocation. Its caller can continue. |
| Does early exit make every linear search O(1)? | No. A missing target can still need all n comparisons. |

### Practice checklist

- [ ] Reproduce the missing address, step through it and explain the scanner position before fixing it.
- [ ] Change the guessing game to `do-while` and set the target to 0. Confirm that the player still gets one prompt.
- [ ] Test the city search with an empty array, a missing city, duplicates and a match at the final index.
- [ ] Replace `continue` with `break` in the positive-number program. Predict why only 100 prints.
- [ ] Extend the product form with a positive quantity. Keep the previous fields when the quantity is wrong.

**Final recall** — Before writing a loop, identify what changes, what makes it stop and whether the task needs one result or every result.

Those three answers guide the loop and the placement of `continue`, `break` and `return`.

---

[← Previous](18-Arrays-and-For-Loops-Day-19.md) · [Class index](README.md) · [Next →](20-Git-Introduction-and-Basic-Commands-Day-21.md)
