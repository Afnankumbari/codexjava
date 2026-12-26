<a id="lesson-24"></a>

## 24 - Basic String Concepts - Day 25

[← Previous](23-String-Objects-and-Concatenation-Day-24.md) · [Class index](README.md) · [Next →](25-Final-Keyword-Day-26.md)

**📖 What is the string pool?**

The string pool lets Java reuse one string object for equal string literals.

A new string created with `new String("Java")` can have the same text as a literal but a different identity.

**💡 Example** — For `String a = "Java"; String b = new String("Java");`, `a.equals(b)` is true and `a == b` is false.

# ☕ basic String concepts day 25

**Kodewala | Core Java**

**Why does `"Kodewala" + " Academy"` share an object with `"Kodewala Academy"`, while `first + second` can produce a different object with exactly the same text?** The answer depends on what the compiler can establish before the program runs. Programs 7–10 show the difference and how to prove it.

> **Reading guide** — The notes follow the full auto-generated YouTube transcript. The instructor's advice and student exchanges are paraphrased. The Eclipse project was visible, but the complete source for each demonstration was unavailable. The Java programs reconstruct the discussion with consistent spellings, spaces and variable names. 🔎 marks technical clarifications or additional exercises.

| Class sequence | What to revise |
|---|---|
| [1. Practice and career advice](#1-practice-and-career-advice) | Daily targets, feedback and the app-design exercise |
| [2. String fundamentals](#2-string-fundamentals) | Definitions, case sensitivity and references |
| [3. Counting objects](#3-counting-objects) | The Hello World debate and the discarded result |
| [4. Content and identity](#4-content-and-identity) | Bangalore literals and six guest sessions |
| [5. Compile-time concatenation](#5-compile-time-concatenation) | Literal expressions and the hash-code question |
| [6. Runtime concatenation](#6-runtime-concatenation) | Variable operands, constants and bytecode proof |
| [7. String interning](#7-string-interning) | Existing and missing pool entries, plus student doubts |
| [8. Revision and practice](#8-revision-and-practice) | Wall chart, oral answers and output challenges |

**How to practise** — In Eclipse, create a class with the name shown in each block.

Paste the block into its own file and choose **Run As → Java Application**.

Predict the output first.

For each String variable, draw an arrow to the object you think it refers to.

Use a new arrow each time you reassign it.

## 1. Practice and career advice

### 📝 Sir's opening conversation

The instructor began by asking whether everyone had understood the previous class and whether they were coding every day.

One student reported averaging around ten classes a day.

Sir said he would be happy with **more than five Java classes every day for the next 150 days**, provided the practice continued consistently.

| Sir's suggestion | How to apply it |
|---|---|
| Write around five times as much code as the classroom demonstration | If sir shows two classes, aim for ten variations. |
| Build a larger personal collection of examples | He used roughly 40–50 examples from him and around 200 from students as an illustration. |
| Practise beyond the first successful run | Change an input, predict what changes and explain the reason. |
| Prepare for the work after selection | Practise debugging and explaining decisions so you can work independently once hired. |

He joked that losing a job after the first salary could feel like a relationship ending almost as soon as it began.

His point was that getting selected and being able to do the work are two separate goals.

### 🌱 Stories and habits the instructor emphasized

- **Starting from scratch.** Sir described a former UPSC aspirant who wrote a first Hello World program at the academy, sat in front and repeatedly asked for explanations. Classmates teased the student for bringing a pencil, eraser and sharpener. According to sir, the student later joined a product company after roughly eight or nine months and became one of the higher earners in that batch.
- **Keep asking for feedback.** That student continued requesting short monthly calls after joining. Sir contrasted this with people who stopped seeking feedback until they ran into difficulty. He encouraged students to ask what they should improve while the problem was still small.
- **Keep your manager informed.** He described two teammates, one who volunteered progress and another who avoided the manager. Regular updates help a manager understand what is moving and where help is needed.
- **Make time for practice.** He said the library was open even on weekends, mentioned checking attendance remotely and compared coding practice in uncomfortable weather to Kohli practising at Chinnaswamy Stadium. He also recalled an early group of four students, three of whom practised through the day. He said one eventually received ten offers.
- **Stay connected.** Sir discussed the batch's offer announcements, joked about reactions in the group and encouraged people to stay in touch after joining a company. He used salary, joining-bonus and job-switch examples to encourage students who felt behind their peers. These were his anecdotes and aspirations. Individual hiring and salary outcomes vary.

🔎 **Example of a useful progress update**

> I reproduced the String comparison bug. The two names contain equal text, but the code uses `==`. I changed the check to `equals` and tested mixed case. I still need to confirm whether the product should accept both spellings.

### 🧠 Sir's paper-and-pencil system design exercise

When coding assignments start feeling repetitive, set aside a couple of hours.

Choose an app you actually use, such as Netflix, Instagram, Uber or Ola.

Pick one action and draw how the request might travel through the system.

Then identify the Java code you could write for one part.

**Domain knowledge** means understanding the rules and vocabulary of the business problem.

For a ride app, that includes the difference between requesting, accepting, cancelling and completing a ride.

For a video service, it includes guest access, profiles and viewing history.

🔎 **Worked example of the exercise** — A simplified guest session for a streaming app. This is a teaching design, independent of any company's actual architecture.

```mermaid
flowchart TD
    A["Viewer selects guest mode"] --> B["App sends a request"]
    B --> C["Java backend checks the session"]
    C --> D{"Active session found?"}
    D -->|Yes| E["Reuse session"]
    D -->|No| F["Create session with a unique ID"]
    F --> G[("Session store")]
    G --> H["Return guest profile"]
    E --> H
    H --> I["App displays Guest"]
    style C fill:#dbeafe,color:#172554
    style D fill:#fef3c7,color:#78350f
    style H fill:#dcfce7,color:#14532d
```

**Questions to ask on paper**

1. What did the customer do, and what should appear on the screen?
2. What data must the backend receive? What should it look up?
3. Which value can be shared by everyone? Which value must identify one session?
4. What should happen if the same viewer refreshes the page?

The third question leads directly to today's distinction between **content and identity**.

### 💬 Career gaps, interviews and communication

Sir invited students to discuss progress when he was available on weekends.

He warned against letting a friend's opinion about hiring stop daily practice.

He contrasted an older graduate still worrying about a gap after many interviews with examples of graduates from earlier batches who had found positions.

He also described a Bengaluru BTech student who began after the seventh semester, paused for final exams and was selected in her first interview process.

He asked the class what they had been doing in 2011 to show the difference in graduation years.

After a little banter about passing time at work, he returned to interview confidence.

Students worried about English could start by naming the technical terms, writing working code and explaining the output in short sentences.

🔎 **Practical takeaway** — Eligibility rules vary by employer. Prepare an honest explanation of your timeline and one recent project you can demonstrate. For this topic, practise saying “Both references point to different String objects. Their contents match, so `equals` returns true.”

## 2. String fundamentals

### 🎯 Definitions you can say in an interview

| Term | Interview-ready answer |
|---|---|
| **String** | A String is an immutable object in Java that represents a sequence of UTF-16 code units. The `String` class belongs to `java.lang`. |
| **String literal** | A String literal is text written directly in double quotes in source code. Java interns String literals so equal literals share a canonical instance. |
| **String Constant Pool (SCP)** | The String pool is the JVM's mechanism for sharing one canonical String instance for each interned text value. |
| **Canonical instance** | The single representative returned by interning equal Strings. Other equal objects may still exist. |
| **Object identity** | Identity tells us whether two references point to the same object. For reference operands, `==` checks identity. |
| **Content equality** | Two Strings are equal when they contain the same sequence of characters in the same order. `String.equals` performs this case-sensitive comparison. |
| **Immutability** | After construction, a String's characters cannot be changed in place. A variable can still be reassigned to another String. |
| **Concatenation** | Concatenation joins text in order. Java supports String concatenation with `+` and with methods such as `concat`. |

**Memory vocabulary** — Sir used “SCP” for the shared literal and “heap” for an ordinary separately created String. In modern HotSpot, the interned String objects also live on the heap. The diagrams distinguish **pooled** and **separate** instances. Labels such as S1 and S2 represent identities, not numeric memory addresses.

### 🧪 Program 1 · Academy or academy?

The instructor asked for a show of hands, then asked students to justify their prediction. The important difference was the first letter.

```java
class CaseCheck {
    public static void main(String[] args) {
        String s1 = "Academy";
        String s2 = "academy";
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));
        System.out.println(s1.equalsIgnoreCase(s2));
        System.out.println(s1.charAt(0));
        System.out.println(s2.charAt(0));
    }
}
```

**Output**

```text
false
false
true
A
a
```

| Expression | Explanation |
|---|---|
| `s1 == s2` | The values differ, so the two literals cannot share one immutable object. |
| `s1.equals(s2)` | The first pair of characters already differs. |
| `equalsIgnoreCase` | This additional check ignores the case difference. |
| `charAt(0)` | Reading index zero isolates the exact character that explains the mismatch. |

**Interview tip** — Explain which comparison was performed. Saying “Java is case-sensitive” explains why the contents differ. If the question uses `==`, complete the answer by explaining identity.

### 🧪 Program 2 · Add a constructor call

```java
class LiteralAndNew {
    public static void main(String[] args) {
        String s1 = "Academy";
        String s2 = "Academy";
        String s3 = new String("Academy");
        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));
    }
}
```

**Output**

```text
true
false
true
```

1. The first declaration refers to the pooled Academy instance.
2. The second declaration reuses that same instance.
3. The constructor receives the literal and creates a distinct String. `s3` holds the newly created object's reference.
4. Three variables now refer to two distinct Strings with one text value.

## 3. Counting objects

### 🙋 Why did students get two, three and four?

The instructor changed the example while students were counting.

Some counted the starting line alone.

Others counted the constructor and the joined result but left out the suffix.

Sir asked them to justify each object and suggested writing the argument as a separate variable before passing it into a method.

**Counting convention for the next examples** — Count the distinct String instances involved in the indicated expressions, assuming no earlier matching literals for a fresh-count exercise.

Ignore the Java launcher, class metadata, print infrastructure and internal arrays. A literal may already exist in a real JVM.

An unused result may be optimized away.

These are conceptual counts for reasoning about the source.

### 🧪 Program 3 · The Hello World question

```java
class DiscardedJoin {
    public static void main(String[] args) {
        String s3 = new String("Hello");
        s3.concat(" World");
        System.out.println(s3);
    }
}
```

**Output**

```text
Hello
```

**Class exchange** — A student initially predicted Hello World, then corrected the answer to Hello.

Sir asked for the reason.

The original object stays unchanged because String is immutable.

The program never assigned the returned reference to `s3`.

| Step | String being counted | Where it comes from | Running total |
|---|---|---|---|
| 1 | `"Hello"` | Literal used as the constructor argument | 1 |
| 2 | A distinct Hello | `new String(...)` | 2 |
| 3 | `" World"` | Literal passed to `concat`, including a leading space | 3 |
| 4 | Hello World | Returned result of this nonempty join | 4 |

**How can four Strings be involved when I only see one variable?** A variable name is unnecessary for an argument or a returned value.

The last result is discarded.

Counting objects involved in an operation and counting objects still accessible through local variables are different questions.

### 🧪 Program 4 · Make the hidden arguments visible

```java
class NamedJoin {
    public static void main(String[] args) {
        String original = "Hello";
        String s3 = new String(original);
        String suffix = " World";
        String s4 = s3.concat(suffix);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s3 == original);
        System.out.println(s3.equals(original));
    }
}
```

**Output**

```text
Hello
Hello World
false
true
```

```mermaid
flowchart TD
    A["original"] --> P["S1 · Hello · pooled"]
    B["s3"] --> Q["S2 · Hello · constructed"]
    C["suffix"] --> R["S3 · leading space + World · pooled"]
    Q -->|receiver| J["concat"]
    R -->|argument| J
    J -->|returns| T["S4 · Hello World"]
    D["s4"] --> T
    style P fill:#dcfce7,color:#14532d
    style R fill:#dcfce7,color:#14532d
    style Q fill:#dbeafe,color:#172554
    style T fill:#fef3c7,color:#78350f
```

**Student doubt** — If `concat` produces a regular heap result, why are we discussing the pool?

**Sir's explanation** — Follow the two inputs first.

The receiver is `s3`.

The second input is a literal, even when it appears inside the parentheses.

The joined value is a third text value produced at runtime.

Writing `suffix` separately makes its role clear.

🔎 **Try changing just one line.** Replace `String s3 = new String(original);` with `String s3 = original;`. The separate Hello instance disappears from the diagram. The identity comparison becomes true and three distinct Strings are involved. Replace the suffix with `""` and `concat` returns the receiver itself.

**Practice tip from sir** — When an answer from a person or an AI conflicts with your prediction, ask what assumptions it used. Write the smallest runnable example and explain the evidence.

## 4. Content and identity

### Why offer a constructor if literal reuse is efficient?

Sir used repeated city names to show when the text alone matters. If three people live in Bangalore, the application can reuse the same immutable city name.

### 🧪 Program 5 · Three city variables

```java
class CityNames {
    public static void main(String[] args) {
        String city1 = "Bangalore";
        String city2 = "Bangalore";
        String city3 = "Bangalore";
        System.out.println(city1 == city2);
        System.out.println(city2 == city3);
        System.out.println(city3);
    }
}
```

**Output**

```text
true
true
Bangalore
```

All three references point to one pooled String. Creating another city variable does not create a new city value.

### 🧪 Program 6 · Six guests with one display name

Sir proposed a hypothetical Netflix-style guest mode. Imagine six people opening the app without entering usernames. Every screen shows Guest. How can the system distinguish those visits?

```java
class GuestIdentity {
    public static void main(String[] args) {
        String[] guests = new String[6];
        for (int i = 0; i < guests.length; i++) {
            guests[i] = new String("Guest");
        }
        System.out.println(guests.length);
        System.out.println(guests[0] == guests[1]);
        System.out.println(guests[0].equals(guests[1]));
    }
}
```

**Output**

```text
6
false
true
```

The array holds six separately constructed Strings.

The loop also uses one shared Guest literal as the constructor argument.

The array length tells us how many slots were allocated.

We know all slots are filled because the loop writes every index.

🔎 **Backend design clarification** — This is a useful demonstration of object identity. In an actual service, use a session record with its own ID. Two sessions can share one display name. A string reference cannot reliably identify a user across servers, restarts or separate requests. Program 14 implements the distinction.

| Requirement | Preferred approach |
|---|---|
| Fixed text such as a city or label | Use a literal |
| Compare text received from a form | Use `equals` with suitable null handling |
| Show independent String identities | Use `new String(existing)` deliberately |
| Convert a character array into a String | Use `new String(chars)` |
| Track distinct active sessions | Store session IDs and define when a session expires |

## 5. Compile-time concatenation

The next question split the room again.

Students suggested several counts for a line containing multiple literals and plus signs.

Sir explained that the compiler could combine the pieces before the JVM ran the method.

He highlighted this as a likely interview question.

**Compile time** is when the compiler translates source code into class files. **Runtime** is when the program executes. **Constant folding** means evaluating a constant expression during compilation so the compiled code can use the result directly.

### 🧪 Program 7 · Three pieces, one combined constant

```java
class FoldedName {
    public static void main(String[] args) {
        String s1 = "Kode" + "wala" + " Academy";
        String s2 = "Kodewala Academy";
        System.out.println(s1);
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));
    }
}
```

**Output**

```text
Kodewala Academy
true
true
```

**Dry run**

1. Every operand in the first expression is a literal. The complete expression is a compile-time constant.
2. The compiler computes the text `Kodewala Academy`.
3. At runtime, the compiled method loads the combined constant. It has no need to join those three fragments.
4. The second declaration denotes the same interned text, so the references match.

**Interview answer** — “There is one distinct String value referenced by these two declarations. The first expression is a constant expression, so the combined result is interned. The compiler does not have to construct separate runtime String objects for the individual pieces.”

### 🙋 Can we prove that with hashCode?

A student proposed comparing the joined value with a complete literal, possibly using hash codes.

Sir pointed out that the final result could have the same hash regardless of how many intermediate objects were involved.

### 🧪 Program 8 · Why a matching hash is weak evidence

🔎 **Additional experiment**

```java
class HashEvidence {
    public static void main(String[] args) {
        String a = "Academy";
        String b = new String(a);
        System.out.println(a.hashCode() == b.hashCode());
        System.out.println(a == b);
        System.out.println("FB".hashCode());
        System.out.println("Ea".hashCode());
        System.out.println("FB".equals("Ea"));
    }
}
```

**Output**

```text
true
false
2236
2236
false
```

A **hash code** is an integer used by hash-based data structures to narrow a search.

Equal Strings have equal hashes. A **collision** occurs when unequal values have the same hash.

Here FB and Ea both produce 2236.

| Evidence | What it establishes | What remains unknown |
|---|---|---|
| `a.equals(b)` | Whether String contents match | Whether one instance is shared |
| `a == b` | Whether the references currently identify one object | How the compiler produced the result |
| Equal hash codes | The computed integers match | Equality, identity and allocation count |
| `javap -c` | Which bytecode instructions the compiler emitted | Exact physical allocations after JVM optimization |

## 6. Runtime concatenation

### 🧪 Program 9 · The s2, s3, s4 and s5 comparison

```java
class RuntimeName {
    public static void main(String[] args) {
        String s2 = "Kodewala";
        String s3 = " Academy";
        String s4 = s2 + s3;
        String s5 = "Kodewala Academy";
        System.out.println(s4);
        System.out.println(s5 == s4);
        System.out.println(s5.equals(s4));
    }
}
```

**Output**

```text
Kodewala Academy
false
true
```

| Statement | What the variable refers to | Label |
|---|---|---|
| `String s2 = "Kodewala";` | Pooled first part | A |
| `String s3 = " Academy";` | Pooled second part | B |
| `String s4 = s2 + s3;` | Newly computed concatenation result | C |
| `String s5 = "Kodewala Academy";` | Pooled full name | D |

**Before adding s5**, the example involves three distinct String objects. **With s5**, it involves four. C and D contain identical text.

Comparing them with `==` gives false.

Comparing with `equals` gives true.

**Student question** — Does the plus sign behave like the `new` keyword?

Sir explained that the result in this example has a separate identity.

The distinction is that `+` has several meanings.

It can add numbers, concatenate constant text or concatenate at runtime.

Determine which operation Java is performing before predicting the result.

**Why can't the compiler just combine these variables?** Sir pointed out that an ordinary variable may be reassigned.

The precise language rule is that ordinary variables like `s2` and `s3` do not qualify as constant variables, even when the programmer happens never to reassign them.

### 🧪 Program 10 · Prove the difference using bytecode

🔎 **Additional lab answering sir's challenge**

```java
class JoinProof {
    static String fixed() {
        return "Kode" + "wala" + " Academy";
    }

    static String dynamic(String a, String b) {
        return a + b;
    }

    public static void main(String[] args) {
        String a = fixed();
        String b = dynamic("Kodewala", " Academy");
        System.out.println(a);
        System.out.println(b);
        System.out.println(a == b);
        System.out.println(a.equals(b));
    }
}
```

**Output**

```text
Kodewala Academy
Kodewala Academy
false
true
```

**Repeat this on a JDK 21 installation** — Save the class as `JoinProof.java`. Open a terminal in that folder.

```sh
javac JoinProof.java
javap -c -p JoinProof
```

**Relevant instructions from the tested build** — Constant-pool indexes and method descriptors are shortened here to make the operations readable.

```plain
fixed()
  ldc            String Kodewala Academy
  areturn

dynamic(String, String)
  aload_0
  aload_1
  invokedynamic  makeConcatWithConstants
  areturn
```

- **`ldc`** loads the combined String constant. There is no runtime join instruction in `fixed()`.
- **`aload_0` and `aload_1`** load the two method arguments.
- **`invokedynamic`** invokes a runtime concatenation operation in this build.
- **`areturn`** returns the resulting reference to the caller.

🔎 **Version clarification** — Sir explained runtime `+` using a StringBuilder-style model. Older compiler targets can emit explicit builder calls. Modern Java compilers can use `invokedynamic` instead. The Eclipse project visible in the recording listed JavaSE-1.8, so its instructions may look different from the JDK 21 example.

**Two meanings of “pool”** — The class-file constant pool stores information used by bytecode, including references to constants and methods. The String intern pool provides canonical String objects during execution. Seeing an index such as `#7` in `javap` does not mean seven String objects exist.

### 🧪 Program 11 · Are literals the only values the compiler can combine?

🔎 **Interview extension** — A **constant variable** is a final variable of primitive type or String initialized with a constant expression. A method or constructor call in the initializer usually rules that out.

```java
class ConstantVariables {
    public static void main(String[] args) {
        String full = "Kodewala Academy";
        String ordinary = "Kodewala";
        final String constant = "Kodewala";
        final String constructed = new String("Kodewala");

        System.out.println((ordinary + " Academy") == full);
        System.out.println((constant + " Academy") == full);
        System.out.println((constructed + " Academy") == full);
        System.out.println("Kodewala".concat(" Academy") == full);
    }
}
```

**Output**

```text
false
true
false
false
```

| Left operand or call | Reason |
|---|---|
| `ordinary` | It is an ordinary variable, so this is runtime concatenation. |
| `constant` | It is a constant variable, so the whole expression qualifies for folding. |
| `constructed` | The variable is final, but its constructor initializer is evaluated at runtime. |
| `concat(...)` | A method call is outside Java's constant-expression rules. The nonempty join gives a separate result here. |

**Remember** — A variable can be effectively final because you never change it. That alone does not make it a compile-time constant.

```mermaid
flowchart TD
    A["Read the expression"] --> B{"String operation?"}
    B -->|No| C["Check numeric addition"]
    B -->|Yes| D{"Which form?"}
    D -->|Plus| E{"Constant expression?"}
    E -->|Yes| F["Interned combined constant"]
    E -->|No| G["New runtime String result"]
    D -->|concat| H{"Empty suffix?"}
    H -->|Yes| I["Reuse receiver"]
    H -->|No| J["Return joined text"]
    style F fill:#dcfce7,color:#14532d
    style G fill:#dbeafe,color:#172554
    style I fill:#fef3c7,color:#78350f
```

## 7. String interning

### 🎯 What is intern() and why do we need it?

**Interview answer** — “`String.intern()` returns the canonical reference for a String's contents. If an equal String is already in the pool, Java returns that instance. Otherwise, the current String is added to the pool and its reference is returned.”

Sir introduced this after demonstrating that the runtime full name and the full literal were different objects. A student might assume every String creation automatically puts a duplicate in the pool.

The runtime join shows why this assumption fails.

Its two input literals can be pooled while the combined result has a separate identity.

### 🧪 Program 12 · When the full literal already exists

```java
class InternExisting {
    public static void main(String[] args) {
        String s2 = "Kodewala";
        String s3 = " Academy";
        String s4 = s2 + s3;
        String s5 = "Kodewala Academy";

        System.out.println(s5 == s4);
        s4.intern();
        System.out.println(s5 == s4);
        String s6 = s4.intern();
        System.out.println(s5 == s6);
        System.out.println(s4 == s6);
        s4 = s4.intern();
        System.out.println(s5 == s4);
    }
}
```

**Output**

```text
false
false
true
false
true
```

**Line-by-line dry run**

| Action | `s4` | `s5` | `s6` | What the check tells us |
|---|---|---|---|---|
| Build both values | C | D | — | Runtime and literal references differ |
| Ignore `s4.intern()` | C | D | — | The return value was discarded |
| Save `s6 = s4.intern()` | C | D | D | The saved result shares the literal's identity |
| Compare `s4 == s6` | C | D | D | The original runtime reference still differs |
| Assign `s4 = s4.intern()` | D | D | D | All three now share D |

```mermaid
flowchart TD
    subgraph A["After saving the return value in s6"]
      X["s4"] --> C["C · runtime full name"]
      Y["s5"] --> D["D · pooled full name"]
      Z["s6"] --> D
    end
    subgraph B["After assigning the return value to s4"]
      X2["s4"] --> P["D · pooled full name"]
      Y2["s5"] --> P
      Z2["s6"] --> P
    end
    style C fill:#dbeafe,color:#172554
    style D fill:#dcfce7,color:#14532d
    style P fill:#dcfce7,color:#14532d
```

🔎 **The key correction** — Sir described the reference as starting to point to the pool. That happens to `s4` when the program assigns the returned reference back to it. Calling `s4.intern();` alone leaves `s4` unchanged. No physical copying or moving of the original object is required. If nothing else needs C after reassignment, it may become eligible for garbage collection.

### 🧪 Program 13 · What if the full text was never written as a literal?

🔎 **Extra experiment** — Build equal values from separate arrays. This avoids placing the complete test word directly in the source as a String literal.

```java
class InternGenerated {
    public static void main(String[] args) {
        char[] letters = {'K', 'W', '2', '5', '_', 'Q', '7'};
        String first = new String(letters);
        String second = new String(letters.clone());
        String p = first.intern();
        String q = second.intern();
        System.out.println(first == second);
        System.out.println(first.equals(second));
        System.out.println(p == q);
        System.out.println(p.equals(first));
    }
}
```

**Output**

```text
false
true
true
true
```

The two constructor calls give separate objects.

If the pool lacks this text, the first call registers `first` as the representative.

If another part of the JVM already interned equal text, that instance wins.

Either way, `p == q` is guaranteed.

This is why the experiment compares the two returned references instead of relying on the pool being empty.

### 🙋 Student's final question about equals

**Student** — Does `intern()` call `String.equals()` internally to compare `s4` and `s5`?

**Sir's response** — He avoided guessing the JVM's internal call sequence and asked students to focus on the observable rule. Equal text obtains the same pooled representative.

🔎 **How to answer in an interview** — For non-null Strings `a` and `b`, `a.intern() == b.intern()` gives the same boolean result as `a.equals(b)`. This describes the required behaviour. It does not need the JVM to call the Java method `equals` for each pool lookup.

**When is interning useful?** It can help when many retained Strings repeat the same values and the program keeps the canonical references.

It introduces lookup work.

For a normal business comparison, use `equals` directly.

Interning both operands merely to compare them adds work and can make the intent harder to read.

## 8. Revision and practice

### 📌 Sir's closing advice and wall chart

Sir paused for practice after the plus-operator example, then asked students to try interning themselves.

He acknowledged that studying object creation in depth could make Strings feel harder than a short definition suggests.

His closing suggestion was to write down five or six rules, put them on the wall and practise them daily.

| Rule | Example | Remember |
|---|---|---|
| 1. Equal literals share identity | `String a = "Java"; String b = "Java";` | `a == b` is true. |
| 2. Each executed constructor creates a distinct instance | `String c = new String(a);` | `a == c` is false, while `a.equals(c)` is true. |
| 3. Constant expressions are interned | `"Ja" + "va"` | The combined result shares the Java literal. |
| 4. Ordinary variable concatenation runs at runtime | `String x = "Ja"; String y = x + "va";` | `y.equals(a)` is true and `y == a` is false. |
| 5. Keep a method's returned text | `String z = a.concat(" SE");` | `a` still contains Java. `z` contains Java SE. |
| 6. Keep the result of interning | `String p = y.intern();` | `p == a` is true. `y` still holds the earlier reference. |

### 🧪 Program 14 · Turn the six-guest example into a backend exercise

🔎 **Additional application** — Each session has its own ID. All six sessions display the same label. A refresh with an existing ID should leave the count unchanged. Closing a session should reduce it by one.

```java
import java.util.HashMap;
import java.util.Map;

class GuestSessions {
    public static void main(String[] args) {
        Map<Integer, String> active = new HashMap<>();
        for (int id = 1; id <= 6; id++) {
            active.put(id, "Guest");
        }
        System.out.println(active.size());
        System.out.println(active.get(1) == active.get(2));
        active.put(2, "Guest");
        System.out.println(active.size());
        active.remove(2);
        System.out.println(active.size());
        System.out.println(active.containsKey(2));
    }
}
```

**Output**

```text
6
true
6
5
false
```

A **Map** associates each key with one value. Here the integer is a classroom session identifier and the String is a display label.

| Operation | Active count | Explanation |
|---|---|---|
| Insert IDs 1 through 6 | 6 | Each key identifies a separate entry. |
| Compare labels for 1 and 2 | 6 | Both entries reuse the same pooled literal. |
| Refresh ID 2 | 6 | Putting an existing key replaces its value. |
| Remove ID 2 | 5 | The session is gone. Other guests keep their labels. |

**Explain this to an interviewer** — “I count active session IDs because several sessions can have the same display name. I can safely share the immutable Guest label. Refreshing a session updates the existing entry.”

### 🧪 Program 15 · Predict all six lines before revealing the output

```java
class Day25Challenge {
    public static void main(String[] args) {
        String a = "Java";
        String b = "Ja" + "va";
        String part = "Ja";
        String c = part + "va";
        String d = new String(a);
        String e = d.intern();
        c.concat(" SE");
        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(c.equals(d));
        System.out.println(d == e);
        System.out.println(a == e);
        System.out.println(c);
    }
}
```

<details>
<summary><strong>✅ Reveal the output and reasoning</strong></summary>

**Output**

```text
true
false
true
false
true
Java
```

1. `a` and `b` share the same interned constant.
2. `part` is an ordinary variable. The result in `c` has separate identity.
3. `c` and `d` both contain Java.
4. `d` is the separate constructor result. `e` is the canonical instance.
5. `a` already referred to that canonical instance.
6. The result of `concat` was discarded. `c` still contains Java.

</details>

### 🎤 Short interview answers

**What is the difference between a literal and new String?**

A literal refers to an interned String. A constructor call creates a separate String object. If the constructor argument is a literal, the code also uses the pooled argument, which may already exist.

**How many objects does `"A" + "B" + "C"` create?**

The compiler folds the expression into the single interned result ABC. One distinct result is involved. The number of newly allocated objects depends on what was already available.

**What does `==` prove when applied to two String references?**

It proves whether the two references identify the same object or are both null.

It cannot reveal all intermediate allocations. I use `equals` for text and `Objects.equals` when either argument may be null.

**Why can I change a String variable if Strings are immutable?**

A variable can store a different reference. The original object's content remains fixed. Any other variable referring to that original object continues to see its original text.

**Why does `s.intern();` sometimes seem to do nothing?**

The method returns a canonical reference. The caller discards it in that statement. To reuse it through the same variable, assign `s = s.intern();`.

**How would you verify compiler optimization?**

I would isolate the expression in a small method, compile it, and inspect the bytecode with `javap -c`. A loaded combined constant and a runtime join have different instructions. A matching hash cannot establish that difference.

### ✍️ Five variations for today's practice

- [ ] Change one letter in Program 1 and explain all five outputs.
- [ ] Remove `new` in Program 4. Redraw the arrows and recount the Strings.
- [ ] In Program 9, declare both inputs `final` with literal initializers. Predict how the identity check changes.
- [ ] In Program 12, remove the final assignment. Explain which variables still share the pooled object.
- [ ] In Program 14, add two guests with the same display name and different IDs. Refresh one and close the other.

**Final check** — For every line, ask “What is the input? Is it a constant expression? Which object does the result refer to? Where did I save the returned reference?” If you can answer those four questions, you can explain most of today's output problems without memorizing the answers.

### 📚 Sources and further reading

- [Java Language Specification `15.18.1 · String concatenation](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.18.1)
- [Java Language Specification `15.29 · Constant expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.29)
- [Java 21 String API · intern](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html#intern())
- [OpenJDK JEP 280 · Indify String Concatenation](https://openjdk.org/jeps/280)

---

[← Previous](23-String-Objects-and-Concatenation-Day-24.md) · [Class index](README.md) · [Next →](25-Final-Keyword-Day-26.md)
