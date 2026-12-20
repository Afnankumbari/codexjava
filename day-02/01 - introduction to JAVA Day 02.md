# 01 - introduction to JAVA Day 02

**Kodewala · Java Backend Development**

By the end of this lesson, you should be able to write a Java program, compile it from the command prompt and explain why the screen still shows the old message if you edit the source without recompiling.

> **Source** — The Day 02 YouTube captions and the accompanying practice file. The program reconstructs the classroom demo. The exact screen text and video URL were unavailable. Sections marked 💡 add explanations for revision.

[First program](#program) · [Run it](#run) · [Fix errors](#errors) · [Interview practice](#review)

## 🧑‍🏫 1. How to practise during the course

The instructor opened with introductions from students coming from different degrees, jobs and career breaks. The discussion moved to building a daily routine.

- **Practise the same day.** The instructor suggested five hours of daily practice. Start by reproducing the class example from memory.
- **Ask specific questions.** Share the line number, the error and what you expected. Enable line numbers in Notepad++.
- **Try before asking AI.** The instructor compared relying on generated answers to storing every phone number in your contacts. You can find a number quickly without ever learning it.
- **Prepare for interviews gradually.** Explain your work aloud, keep your LinkedIn profile current and write down questions you struggled with after each interview.
- **Organise your work.** Keep a folder for each class day. Use draw.io to sketch a process before explaining it to someone else.

💡 **Career note.** Describe employment dates, career gaps and projects accurately. Treat the salary and interview estimates discussed in class as personal observations. They do not predict individual results.

## 🛠️ 2. Check your Java setup

The instructor used Java 21 and demonstrated the workflow on Windows. Open **Command Prompt** and run these commands.

```bat
java -version
javac -version
```

| Command | What it checks |
| --- | --- |
| `java -version` | The Java launcher is available and reports its runtime version. |
| `javac -version` | The Java compiler is available and reports its version. |

If only the first command works, check that you installed a **JDK** and that its `bin` folder is on your PATH. Open a fresh command prompt after changing PATH.

## 🗣️ 3. Why do we need a programming language?

**A programming language** is a formal language for expressing instructions a computer can execute after translation or interpretation.

The instructor used the word **water**. A person might understand that you want a drink, that rain is falling or that a pipe is leaking. Context helps a person guess your meaning. In a program, you must specify the action.

| You want to do this | Java instruction |
| --- | --- |
| Display the word Water | `System.out.println("Water");` |
| Display the result of an addition | `System.out.println(2 + 3);` |

**Syntax** means the rules for writing a valid statement. The instructor compared it to grammar. A compiler can catch a missing semicolon, but it cannot tell whether you meant to add two numbers or multiply them.

## 🌍 4. Why Java?

| Classroom example | Concept to remember |
| --- | --- |
| A bank represents an account in its software. | **Object-oriented programming** groups related data and behaviour. A bank account can have a balance and a deposit method. Primitive values such as `int` are exceptions to the idea that everything is an object. |
| A developer writes code on Windows and runs it on Linux. | **Platform independence** comes from compiling to bytecode. Each target needs a compatible JVM and the required libraries. |
| Cleaning a desk makes space for new work. | **Garbage collection** can reclaim heap space occupied by unreachable objects. |
| Renovating an old building can be easier than rebuilding it. | Companies can extend existing Java systems gradually. Rewriting working software has costs and risks. |

💡 **Technical clarifications**

- **Free to use** depends on the distribution and licence. OpenJDK is open source.
- **Memory** requirements depend on your program and tools. A small Hello World program does not require 8 GB of RAM.
- **Garbage collection** has no guaranteed cleanup time. Mark-and-sweep is one approach among several.
- **String immutability** means a String object's contents cannot change after creation. It does not keep a password secret.

### 💡 How a reference affects garbage collection

```java
Object account = new Object();
account = null;
```

```mermaid
flowchart TB
    subgraph Before["After creating the object"]
        A["Local variable account"] --> B["Object on the heap"]
    end
    subgraph After["After assigning null"]
        C["Local variable account"] --> D["null"]
        E["Original object"] --> F["Eligible for collection if unreachable"]
    end
    Before --> After
    style B fill:#dcfce7,stroke:#15803d,color:#14532d
    style F fill:#fef3c7,stroke:#d97706,color:#78350f
```

If another reachable reference still points to the object, the object remains reachable. Assigning `null` changes one variable.

<a id="program"></a>

## 💻 5. First program · HelloWorld.java

Create a folder called `Day02`. Open Notepad++, type the program and save it as **HelloWorld.java**. Check that the filename does not end in `.txt`.

```java
public class HelloWorld
{
    public static void main(String[] args)
    {
        System.out.println("Welcome to Kodewala");
    }
}
```

**Expected output**

```text
Welcome to Kodewala
```

### Why the class name matters

The instructor asked which class you would open to investigate a payment bug. A name like **PaymentProcessor** gives you a useful clue. A name like **A** tells you very little.

| Class name | Verdict | Reason |
| --- | --- | --- |
| `HelloWorld` | ✅ Recommended | Each word starts with a capital letter. This is called PascalCase. |
| `helloWorld` | 🟡 Legal | It breaks the usual class naming convention. |
| `Hello World` | ❌ Invalid | A space splits the name into separate tokens. |
| `2Payments` | ❌ Invalid | An identifier cannot start with a digit. |

### 💡 Line-by-line explanation

The instructor saved a deeper discussion of the keywords for later classes. Here is a quick guide for your first run.

| Line | Code | Meaning |
| --- | --- | --- |
| 1 | `public class HelloWorld` | Declares a public class. With javac, save it in a file named `HelloWorld.java`. |
| 2 | `{` | Opens the class body. |
| 3 | `public static void main(String[] args)` | Declares the entry point used in this example. The launcher can call it without creating a HelloWorld object. It returns no value and accepts command-line arguments. |
| 4 | `{` | Opens the method body. |
| 5 | `System.out.println("Welcome to Kodewala");` | Writes the message to standard output and ends the line. The quotation marks delimit the text. |
| 6 | `}` | Closes the method. |
| 7 | `}` | Closes the class. |

<a id="run"></a>

## ▶️ 6. Compile and run

Open the **Day02** folder in Windows File Explorer. Type `cmd` in its address bar and press Enter. Run the commands in order.

```bat
javac HelloWorld.java
java HelloWorld
```

```mermaid
flowchart TD
    A["HelloWorld.java"] --> B["javac checks the source"]
    B --> C{"Compilation successful?"}
    C -->|No| D["Read the first error and edit the source"]
    D --> A
    C -->|Yes| E["HelloWorld.class contains bytecode"]
    E --> F["java HelloWorld starts the JVM"]
    F --> G["main calls println"]
    G --> H["Welcome to Kodewala"]
    style A fill:#dbeafe,stroke:#2563eb,color:#1e3a8a
    style D fill:#fee2e2,stroke:#dc2626,color:#7f1d1d
    style H fill:#dcfce7,stroke:#16a34a,color:#14532d
```

### Dry run

1. **Compile.** The compiler checks syntax and types. A successful compile normally prints nothing and creates `HelloWorld.class`.
2. **Launch.** In this two-command workflow, `java HelloWorld` uses the class name, without a file extension.
3. **Execute.** The JVM runs `main`. The program has one print statement and needs no keyboard input.
4. **Finish.** The message appears once. Execution reaches the closing brace of `main` and this program ends.

### 💡 Experiment · Why is the old message still showing?

Change the message to `Welcome, Afnan!` and save the file. Predict the output before doing each step.

| Step | Expected result |
| --- | --- |
| Run `java HelloWorld` immediately | The previous class file still prints **Welcome to Kodewala**. |
| Run `javac HelloWorld.java` | The compiler builds a new class file if the source is valid. |
| Run `java HelloWorld` again | The new class file prints **Welcome, Afnan!** |

<a id="errors"></a>

## 🧰 7. Student doubts and troubleshooting

**Can a class name contain spaces?**  
No. Write `HelloWorld` as one identifier. Spaces are fine inside the message you print.

**What changes if I remove public from the class?**  
The instructor compared public access to a parking area open to everyone. In Java, a top-level class without an access modifier has **package access**. Other classes in the same package can still use it. The access modifier on the class is separate from the one on `main`.

**What should I practise before the next class?**  
The instructor asked students to verify their setup and reproduce the first program. Focus on saving, compiling and running it independently.

| 💡 Symptom | First thing to check |
| --- | --- |
| `file not found: HelloWorld.java` | Run `dir` and check the current folder and full filename. |
| `';' expected` | Check the end of the print statement. |
| `Could not find or load main class HelloWorld` | Check that compilation succeeded and try `java -cp . HelloWorld` from the folder containing the class file. |
| The class name must match the filename | Match the spelling and capitalisation of `HelloWorld.java` to the public class. |

<a id="review"></a>

## 🎯 8. Interview practice

Try answering aloud before opening each answer.

<details>
<summary><strong>What is the difference between source code and bytecode?</strong></summary>

Source code is the Java text a developer writes in a `.java` file. Bytecode is the instruction format the compiler produces for the JVM, usually stored in a `.class` file.

</details>

<details>
<summary><strong>If Java is platform independent, why do we need different JVMs?</strong></summary>

The bytecode follows a common format. Each JVM implementation handles the details of its operating system and processor so compatible bytecode can run on different machines.

</details>

<details>
<summary><strong>Does successful compilation guarantee correct output?</strong></summary>

No. For example, both `2 + 3` and `2 * 3` compile. Only the first expression produces 5. You still need to test the result against the requirement.

</details>

### 📝 Practice before Day 03

- [ ] Recreate HelloWorld without copying the example.
- [ ] Create `Greeting.java` with a matching public class and print two lines.
- [ ] Remove a semicolon, read the first compiler error and repair it.
- [ ] Explain why editing a source file alone leaves the previous class file unchanged.

**Quick revision** — Write the source in `.java`, compile with `javac`, then launch the compiled class with `java`.
