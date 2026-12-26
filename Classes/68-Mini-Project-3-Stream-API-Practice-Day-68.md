<a id="lesson-68"></a>

## 68 - Mini Project 3 - Stream API Practice - Day 68

[← Previous](67-Mini-Project-3-Code-Review-Day-67.md) · [Class index](README.md)

**📖 What is the Java Stream API?**

A stream processes a sequence of values through a series of steps. The source can be a list.

Use `filter` to keep matching items, `map` to change each item and a terminal operation such as `collect` to get the result.

**💡 Example** — Start with Mumbai, Delhi and Mysuru. Keep names starting with M, then change them to uppercase. The result is MUMBAI and MYSURU.

# ☕ Mini Project 3 day 68


**Java 8 Stream API • Collections • Lambda expressions • Interview preparation**

**Class challenge** — Given six city names, print the ones starting with `M`.

Then convert the names to lowercase and repeat the search.

Finally, find names longer than seven characters.

Each change tests a different part of a stream pipeline.

> **Source note** — These notes follow the available English auto-captions in lecture order. I could read the six inputs, enhanced loop and part of the stream expression in the Eclipse preview. Later frames did not load reliably. The complete programs below are tested reconstructions. The debugging lab, diagrams, technical clarifications and interview answers are added study material. Classroom conversations are paraphrased.

## 1. 🛍️ Project feedback and the next milestone

Sir opened by asking how the mini project went. A student said the experience was good.

Sir then asked how many `main` methods students had used and how often they thought about `main` while connecting classes.

His point was that the first few lessons revolved around running one class. In a larger project, most of the work happens when **one object asks another object to perform a specific task**.

- Practise writing five or six collaborating classes. Trace the calls between them.
- Keep the existing shopping project and revisit its flow once a week.
- Sir expected the next extension in roughly two weeks. The plan was to get products, customer details and order relationships from a database.
- With persistent storage, a returning customer could use the account created during an earlier run.
- If you missed the project, get help from a classmate who completed it and prepare your own working version. Later lessons build on it.
- A student who had nearly finished asked to present after the demo session. Sir suggested sending a screenshot.

**Interview definition — Entry point.** In a conventional Java 8 application, the Java launcher invokes `public static void main(String[] args)` to begin execution. The method can create objects and call other methods. Each participating class can expose useful behaviour without defining its own entry point.

**Added project example**

| Class | What it does |
|---|---|
| Driver | Creates the objects and starts the menu |
| CustomerService | Registers or locates a customer |
| ProductRepository | Gets product records |
| CartService | Checks quantity and updates the cart |
| OrderService | Validates the order and coordinates checkout |
| OrderRepository | Saves and gets orders |

**Think through the change.** Close the console and start it again. A fresh `ArrayList` starts empty. A database-backed repository can read previously saved rows.

The rule for selecting a city or validating a quantity can stay the same even when the storage mechanism changes.

## 2. 🏙️ Revisiting collection iteration

Sir asked how to visit the elements of a list. The discussion included a loop and an iterator. The editor showed a list containing **BLR, CH, Hyderabad, Mumbai, Ahmedabad and Mysore**, in that order.

He split the program into two jobs.

| Job | Question | Code in this example |
|---|---|---|
| Storage | Where are the inputs kept? | `new ArrayList<String>()` and `list.add(...)` |
| Processing | Which items satisfy the requirement? | `city.startsWith("M")` |

**Business logic** means the rules a program follows to do its job. For example, a shop may limit a discount to ₹300.

**Sir’s coding tip** — Use a short comment to explain the purpose of each section. When revisiting a program, first locate the input and then the rule applied to it.

### Three ways to express the task

```java
// Enhanced for loop
for (String city : list) {
    if (city.startsWith("M")) {
        System.out.println(city);
    }
}

// Iterator version added for revision
Iterator<String> iterator = list.iterator();
while (iterator.hasNext()) {
    String city = iterator.next();
    if (city.startsWith("M")) System.out.println(city);
}

// Stream version that builds a reusable result
List<String> result = list.stream()
    .filter(city -> city.startsWith("M"))
    .collect(Collectors.toList());
```

Read the three blocks as alternatives. Each loop prints matching strings individually. The last block collects the matches into a list. Printing that list displays `[Mumbai, Mysore]`.

**External iteration** means your code controls the traversal using a loop or iterator. **Internal iteration** means you supply operations such as a test or transformation and the stream implementation manages traversal.

## 3. 🌊 What is the Java Stream API?

**Interview answer** — Introduced in Java 8, the Stream API provides a way to process a sequence of elements from a source through a pipeline of operations.

Intermediate operations describe transformations or selections. A terminal operation evaluates the pipeline to produce a result or perform an action.

Sir repeatedly separated **the container** from **the processing**.

The collection keeps the six names.

Calling `stream()` gives you a way to process them.

The original list remains available afterwards.

| Feature | Collection | Stream |
|---|---|---|
| Purpose | Hold elements | Describe and perform processing |
| Example type | `List<String>` | `Stream<String>` |
| Reuse | Can be traversed repeatedly | Use a fresh stream for each new traversal |
| Adding items | A mutable list supports `add` | No operation to append into the source list |
| Evaluation | Stored items are already present | Intermediate work is usually deferred |
| Example | Customer records | Select customers matching a condition |

### Why is stream() a default method?

Sir asked students to imagine upgrading an application built before Java 8.

If a new abstract method were added to an interface, existing concrete implementations could need source changes when recompiled. A **default method** supplies an implementation in the interface that implementing classes can inherit.

```java
Stream<String> source = list.stream();
```

- `list` is the source. Its declared element type is `String`.
- `stream()` is inherited through the collection interfaces and returns a sequential stream.
- `Stream<String>` describes the kind of element flowing through the pipeline.
- This call does not copy all six strings into a second list.

**Student doubt — Is Stream a separate class or just a method?** The discussion distinguished the stream concept from the method that produces it. In Java, `java.util.stream.Stream<T>` is an interface. Lowercase `stream()` is a method that returns a stream object.

### Important correction for Map

Sir discussed lists, sets and maps together. A Java `Map` has a separate interface hierarchy. To process one, choose which view supplies the elements.

```java
Map<Integer, String> cities = new LinkedHashMap<>();
cities.put(1, "Mumbai");
cities.put(2, "Mysore");

Stream<Integer> ids = cities.keySet().stream();
Stream<String> names = cities.values().stream();
Stream<Map.Entry<Integer, String>> pairs = cities.entrySet().stream();
```

Use `pairs` when the result must preserve the connection between ID and name. Calling `cities.stream()` directly on this map would fail to compile.

## 4. 🔡 map() and the lowercase requirement

Sir changed the requirement because the original inputs mixed abbreviations in capitals and names in mixed case. The first task now became converting each name to lowercase.

**Definition** — `map` is an intermediate operation that applies a function to each element it processes and emits one corresponding result. The output type may differ from the input type.

```java
Stream<String> lower = source.map(city -> city.toLowerCase(Locale.ROOT));
```

**Read the lambda aloud** — Take one city and return its lowercase form.

The part before `->` names the input.

The expression after it calculates the output. `Locale.ROOT` is an added precaution for predictable case conversion across different machine settings.

**Classroom analogy** — Sir asked how to transform 10 into 100. Squaring is one possible rule. Apply the same rule to every number and the values change while the element count stays the same.

```java
List<Integer> squares = Arrays.asList(2, 5, 10).stream()
    .map(n -> n * n)
    .collect(Collectors.toList());
// [4, 25, 100]
```

**Can the type change?** Yes. `list.stream().map(String::length)` produces a `Stream<Integer>`. Collecting all six lengths gives `[3, 2, 9, 6, 9, 6]`.

## 5. 🎯 filter() and the case-sensitive trap

**Definition** — `filter` is an intermediate operation that evaluates a predicate for each element it processes. An element passes through when the predicate returns `true`.

After converting the names to lowercase, the prefix must be lowercase too. `"mumbai".startsWith("M")` is false.

```java
List<String> answer = list.stream()
    .map(city -> city.toLowerCase(Locale.ROOT))
    .filter(city -> city.startsWith("m"))
    .collect(Collectors.toList());
```

### Dry run using the classroom inputs

| Input | After map | Starts with m? | Length | Original length > 7? |
|---|---|---|---:|---|
| BLR | blr | No | 3 | No |
| CH | ch | No | 2 | No |
| Hyderabad | hyderabad | No | 9 | Yes |
| Mumbai | mumbai | Yes | 6 | No |
| Ahmedabad | ahmedabad | No | 9 | Yes |
| Mysore | mysore | Yes | 6 | No |

**Result** — `[mumbai, mysore]`. The final column answers a separate exercise using the original list.

### Sir’s filter examples

Sir mentioned a coffee filter and then described a training institute screening applicants using marks or pass-out year.

Suppose 100 candidates attend and 20 score above 90%.

The condition selects 20.

If everyone qualifies, all 100 remain. A score of exactly 90 fails the strict `> 90` test.

| Question | map | filter |
|---|---|---|
| What do I supply? | Function that produces a value | Predicate that returns a boolean |
| What happens to a passing input? | Produces its mapped value | Retains the original element |
| Full traversal of n inputs | n results | Between 0 and n results |
| Typical requirement | Convert names to lowercase | Find names longer than seven characters |

**Sir’s shortcut** — When a question says *find all items satisfying a condition*, consider `filter` first. If you need just the first match, follow it with `findFirst()`.

**Interview trap** — `map(city -> city.startsWith("M"))` produces six booleans. `filter(city -> city.startsWith("M"))` produces the two matching names.

## 6. 🧩 Chaining, collecting and printing

Sir first assigned the stages to separate variables. He then combined them so students could see how one operation supplies the next.

```mermaid
flowchart TD
    A[ArrayList with six cities] --> B[Create sequential stream]
    B --> C[Map each name to lowercase]
    C --> D{Starts with m?}
    D -- Yes --> E[Collect matching name]
    D -- No --> F[Skip this name]
    E --> G[Result list after traversal]
    style C fill:#bbf7d0,color:#172554
    style D fill:#bbf7d0,color:#172554
    style E fill:#fed7aa,color:#172554
    style G fill:#bfdbfe,color:#172554
```

**Intermediate operation** — Builds another stream stage, allowing the pipeline to continue. Examples include `map`, `filter` and `sorted`.

**Terminal operation** — Consumes the pipeline to compute a result or perform an action. A pipeline can have zero or more intermediate stages and one terminal operation for evaluation.

| Expression | Result | Suitable use |
|---|---|---|
| `collect(Collectors.toList())` | List | Keep the results |
| `collect(Collectors.toSet())` | Set | Keep distinct values without relying on order |
| `count()` | long | Count matches |
| `forEach(System.out::println)` | void | Perform an action for each element |
| `findFirst()` | Optional | Handle a first match or an empty result |

**Student doubt — Can I print the transformed stream variable directly?** Sir explained that printing the stream object usually gives an implementation description.

It does not display the transformed city names.

Use a terminal operation.

```java
list.stream().map(String::toLowerCase).forEach(System.out::println);
```

**Added version note** — The class also mentioned `toList()`.

For Java 8 use `collect(Collectors.toList())`.

The shorter `Stream.toList()` arrived in Java 16 and returns an unmodifiable list.

For a specifically mutable ArrayList use `collect(Collectors.toCollection(ArrayList::new))`.

**Student doubt — Can we break a stream?** A loop’s `break` cannot jump out of a stream lambda. A short-circuiting operation such as `findFirst` or `anyMatch` can finish as soon as the answer is known.

To run another query afterwards, call `list.stream()` again.

## 7. 💻 Complete Driver.java

The city spellings and enhanced loop follow the visible Eclipse example. Imports, collector completion and later exercises were reconstructed from the discussion.

```java
import java.util.*;
import java.util.stream.*;

public class Driver {
    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        list.add("BLR");
        list.add("CH");
        list.add("Hyderabad");
        list.add("Mumbai");
        list.add("Ahmedabad");
        list.add("Mysore");

        for (String city : list) {
            if (city.startsWith("M")) {
                System.out.println(city);
            }
        }

        List<String> result = list.stream()
            .filter(city -> city.startsWith("M"))
            .collect(Collectors.toList());
        System.out.println(result);

        Stream<String> source = list.stream();
        Stream<String> lower = source.map(city -> city.toLowerCase(Locale.ROOT));
        Stream<String> matches = lower.filter(city -> city.startsWith("m"));
        List<String> answer = matches.collect(Collectors.toList());
        System.out.println(answer);

        List<String> longNames = list.stream()
            .filter(city -> city.length() > 7)
            .collect(Collectors.toList());
        System.out.println(longNames);
        System.out.println(list);
    }
}
```

### Actual console output

```text
Mumbai
Mysore
[Mumbai, Mysore]
[mumbai, mysore]
[Hyderabad, Ahmedabad]
[BLR, CH, Hyderabad, Mumbai, Ahmedabad, Mysore]
```

### Walk through the execution

1. The imports make collection and stream types available.
2. `new ArrayList<String>()` creates a mutable list. The six `add` calls establish encounter order.
3. The enhanced loop reads each original string and prints the two uppercase-M matches on separate lines.
4. `result` stores those same two matches as a list, so the third output line includes brackets.
5. `source` starts another traversal. `lower` and `matches` describe linked stages in that same pipeline.
6. `collect` evaluates the stages and returns the lowercase names.
7. `longNames` starts from the original list again. Its predicate checks the length of each original name.
8. The final print verifies that the source still contains its original values.

### Last classroom exercise — more than seven characters

Sir asked which operation should come to mind first.

The requested names already exist, so the job is selection.

The lambda parameter may be called `w`, `word` or `city`. A descriptive name makes the condition easier to read.

| Test input | Length | `> 7` | `>= 7` |
|---|---:|---|---|
| Mysore | 6 | Fail | Fail |
| Chennai | 7 | Fail | Pass |
| Hyderabad | 9 | Pass | Pass |

**Why add Chennai to a test?** Neither operator changes the result for the original six cities. A seven-character input exposes the difference. This is a useful boundary test in interviews.

## 8. 🧠 Does every stage create another collection?

A student asked whether making multiple stream objects would consume a lot of memory. Sir introduced **lazy evaluation** and said the optimization details would come later.

**Added explanation** — Lazy evaluation means intermediate operations describe work that can be deferred until a terminal operation needs a result. A sequential pipeline of stateless operations can process one element through several stages before requesting the next one.

```mermaid
flowchart TD
    A[Source list in memory] --> B[BLR]
    A --> C[Mumbai]
    A --> D[Mysore]
    B --> E[blr fails the test]
    C --> F[mumbai passes]
    F --> G[findFirst returns mumbai]
    D -.-> H[No processing needed after match]
    style E fill:#fee2e2,color:#222
    style G fill:#bbf7d0,color:#222
```

The diagram uses the three-element lab below.

The original list holds all three strings.

The pipeline holds the processing steps.

It does not need a complete lowercase list followed by a complete filtered list.

### PipelineLab.java — added experiment

Predict the first output line before you run it. Then check whether `Mysore` reaches `map`.

```java
import java.util.*;
import java.util.stream.*;

public class PipelineLab {
    static List<String> longerThanSeven(List<String> cities) {
        return cities.stream().filter(c -> c.length() > 7)
                     .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> cities = Arrays.asList("BLR", "Mumbai", "Mysore");
        Stream<String> pipeline = cities.stream()
            .map(c -> {
                System.out.println("map " + c);
                return c.toLowerCase(Locale.ROOT);
            })
            .filter(c -> {
                System.out.println("filter " + c);
                return c.startsWith("m");
            });
        System.out.println("Pipeline built");
        System.out.println(pipeline.findFirst().orElse("No match"));
        try {
            pipeline.count();
        } catch (IllegalStateException ex) {
            System.out.println("Stream already consumed");
        }
        System.out.println(cities.stream().filter(c -> c.startsWith("M")).count());
        assert longerThanSeven(Arrays.asList("Chennai", "Hyderabad", "Ahmedabad"))
                .equals(Arrays.asList("Hyderabad", "Ahmedabad"));
        assert longerThanSeven(Collections.emptyList()).isEmpty();
        assert cities.stream().map(String::length).collect(Collectors.toList())
                .equals(Arrays.asList(3, 6, 6));
        assert cities.stream().filter(c -> c.length() > 0).count() == 3;
        assert cities.stream().filter(c -> c.startsWith("Z")).count() == 0;
    }
}
```

### Actual console output with assertions enabled

```text
Pipeline built
map BLR
filter blr
map Mumbai
filter mumbai
mumbai
Stream already consumed
2
```

**Why this order?**

1. The program builds the pipeline. No names have passed through either lambda when `Pipeline built` appears.
2. `findFirst` requests a matching value. BLR becomes blr and fails.
3. Mumbai becomes mumbai and passes. The sequential search now has its answer.
4. Mysore remains in the source list. The first traversal never needs it.
5. Calling `count` on the consumed pipeline triggers `IllegalStateException` in this run. The catch block prints a readable explanation.
6. A fresh stream counts both original uppercase-M names.
7. Five assertions test the seven-character boundary and longer names, empty input, mapping to lengths, all matches and zero matches. Successful assertions print nothing.

**Debugging note** — The print statements inside lambdas are for observing this experiment.

Keep essential business actions out of intermediate stages because a stream implementation can skip work that cannot affect the result.

### Are streams always faster?

Sir emphasized that streams can simplify processing and introduced optimization as a later topic. For an interview, explain the actual cost.

| Task | Work for n names | Additional space |
|---|---|---|
| Loop checking one prefix character and printing | O(n) excluding output cost | O(1) |
| Filter the same prefix and collect k matches | O(n) | O(k) for the result plus pipeline overhead |
| Lowercase every name | Depends on the total characters processed | New strings may be allocated |
| Find first matching name | May stop early, worst case visits n names | No full result list needed |
| Sort arbitrary comparable items | Typically O(n log n) comparisons | May buffer the input |

Streams do not guarantee a speedup. A simple loop may be quicker.

The benefit here is that the code expresses the rule clearly and can avoid unnecessary intermediate collections.

Measure representative inputs before making a performance claim.

**One more distinction** — A terminal operation consumes the pipeline.

Closing a resource is a separate concern. A stream backed by an open file may need try-with-resources. A normal collection stream needs no such cleanup.

## 9. 🙋 Closing questions and Sir’s advice

**Will Comparable and Comparator come back?** Sir connected them to sorting and said the topic would make more sense in that context. `Comparable` defines a type’s natural order. `Comparator` supplies an ordering rule separately.

```java
List<String> ordered = list.stream()
    .sorted(Comparator.comparingInt(String::length))
    .collect(Collectors.toList());
// [CH, BLR, Mumbai, Mysore, Hyderabad, Ahmedabad]
```

This added example keeps equal-length names in their original order because the list supplies an ordered stream and the sort is stable.

**Is converting a collection to a stream the same as serialization?** Sir explained that these are separate processes.

Serialization writes an object’s state into a representation such as bytes. A collection stream lets you process elements. `list.stream()` produces no serialized file.

**What about parallel processing?** The lesson used sequential streams.

Sir mentioned parallel processing for later.

Parallel streams can split work between tasks.

Splitting, coordination and combining results also cost time.

Avoid assuming that parallel execution helps a six-element list.

**How should I follow the next classes?** Sir expected the topic to take several days.

He encouraged students to understand the basic flow first.

He described how concentrating on one advanced doubt for an hour could cause someone to miss the entire explanation.

Write the doubt down, follow the example and revisit the question when its prerequisite is covered.

He also stressed interview preparation, discussed the order of upcoming topics including JDBC, and briefly chatted about plans, realistic goals and travel.

Some replies were unclear.

The class then returned to the previous project’s search assignment.

## 10. 🔍 Homework — product autocomplete

Sir asked students to explain how an online store might suggest a longer product name as someone types **iPhone**.

He wanted the domain idea, names of relevant data structures and search technologies.

Writing a Spring Boot application was outside this assignment.

### Suggested answer for class

A store can prepare a searchable index from its catalogue.

When the customer types a prefix, the system gets possible matches, ranks them and returns a short list.

When products change, the index must be refreshed.

| Structure or technology | Role |
|---|---|
| Trie or prefix tree | Stores common prefixes together so a search can follow the typed characters |
| Inverted index | Associates search terms with matching product IDs |
| Elasticsearch or Apache Solr | Search platforms that provide indexing and query capabilities |

**Example** — With iPhone, iPhone Pro and iPad in a practice catalogue, `ip` can match all three after case normalization.

Extending the prefix to `iph` leaves the first two.

The system could rank them by relevance or popularity.

This is an illustrative design.

The recording does not establish any retailer’s internal implementation.

**Connection to today's class** — A small catalogue can use `filter(name -> name.startsWith(prefix))`.

Repeating that scan for every keystroke becomes expensive as the catalogue grows.

An index changes how candidates are located.

## 11. 🎤 Interview revision

| Question | Answer you can say aloud |
|---|---|
| What is a pipeline? | A source followed by zero or more intermediate stages and a terminal operation that evaluates the query. |
| What does a predicate do? | It accepts an input and returns true or false. Filter uses that answer to retain or discard the element. |
| How is map different from filter? | Map calculates one output per processed input. Filter keeps only inputs that meet a condition. |
| Can map change the element type? | Yes. Mapping a string to its length changes a stream of strings into a stream of integers. |
| Why does printing a stream look strange? | Printing the object displays its description. A terminal operation is needed to get or display the elements. |
| Can I reuse a stream? | No. I create a fresh stream from the source for another traversal. |
| Does filter change my list? | Filter selects elements for the downstream pipeline. It does not remove entries from the source list. |
| Why use a default method? | It lets an interface supply common behaviour that existing implementations can inherit. |

### Run the companion ZIP

Extract the ZIP. From the folder containing both source files, run these commands with a JDK installed.

```sh
javac Driver.java PipelineLab.java
java Driver
java -ea PipelineLab
```

In Eclipse, create a Java project, copy both files into the source folder and run each as a Java Application.

For `PipelineLab`, add `-ea` under **Run Configurations → Arguments → VM arguments** to enable assertions.

Both programs ran on OpenJDK 21. The ZIP includes the captured output files. The examples use Java 8-style collectors. Execution on an actual Java 8 installation was not verified.

### ✅ Try these before the next class

- [ ] Return the original spellings of all names beginning with M, ignoring case.
- [ ] Change the length filter to include names of exactly seven characters and test Chennai.
- [ ] Predict which names reach the filter when the lab uses `collect` instead of `findFirst`.
- [ ] Explain why the six original values still print at the end of Driver.
- [ ] Describe a product suggestion system without writing Java code.

---

[← Previous](67-Mini-Project-3-Code-Review-Day-67.md) · [Class index](README.md)
