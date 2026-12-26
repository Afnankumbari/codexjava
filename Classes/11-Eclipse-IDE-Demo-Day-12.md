<a id="lesson-11"></a>

## 11 - Eclipse IDE Demo - Day 12

[← Previous](10-Access-Modifiers-Day-11.md) · [Class index](README.md) · [Next →](12-Constructor-Basics-Day-13.md)

**📖 What is Eclipse?**

Eclipse is an integrated development environment (IDE). It helps you write, run and debug code.

A **workspace** holds projects and settings. A **project** groups related files. A **package** groups related Java types.

**💡 Example** — Create a project, add a package, create a class with `main`, then run it as a Java application. Read the output in Console.

# ☕ DAY 12 — Java Eclipse IDE Demo

## 🟢 KODEWALA — Java Backend Development


📚 **Subject:** Core Java

🎯 **Objective:** Learn how to create Java projects, packages and classes in Eclipse, execute programs, debug code, use shortcuts and configure command-line arguments.

> 📝 Based on your Day 12 lecture transcript. The Eclipse demonstrations and programs are reconstructed from Sir's spoken instructions. Exact video frames were unavailable for verification.

---

# 📚 1. Introduction to IDE

Until the previous class, Sir taught Java using:

- Notepad++
- Command Prompt
- `javac` command
- `java` command

From today onwards, Sir introduced **Eclipse IDE**.

### 🧑‍🏫 Sir's Advice

Even after learning Eclipse, you should be able to write, compile and execute a Java program manually using Notepad and CMD.

Do not become completely dependent on an IDE.

---

# 💻 2. What is an IDE?

### IDE — Integrated Development Environment

### 📖 Interview Definition

An **IDE** brings tools for writing, compiling, running and debugging programs into one application.

It combines multiple development tools into a single application.

### 🎨 Features of an IDE

```mermaid
flowchart TD
    A["💻 Eclipse IDE"] --> B["Code Editor"]
    A --> C["Automatic Compilation"]
    A --> D["Debugging"]
    A --> E["Code Suggestions"]
    A --> F["Code Formatting"]
    A --> G["Project Management"]
    A --> H["Error Detection"]
    A --> I["Automatic Imports"]

    style A fill:#CE93D8,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#A5D6A7,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#80CBC4,color:#000
    style F fill:#FFCC80,color:#000
    style G fill:#90CAF9,color:#000
    style H fill:#EF9A9A,color:#000
    style I fill:#A5D6A7,color:#000
```

### Popular Java IDEs

- Eclipse
- IntelliJ IDEA
- Apache NetBeans
- VS Code with Java extensions

### 🙋 Student Doubt — Eclipse vs IntelliJ

**Student:** Sir, is there any difference between Eclipse and IntelliJ?

**Sir:** Both are suitable for Java development. You can use either depending on your requirements.

Sir humorously compared them to a brother and sister.

---

# 🏢 3. Why Do Companies Use IDEs?

Sir explained this from a business perspective.

Companies employ developers to build software efficiently and generate revenue.

Suppose two developers receive the same task.

| Developer | Development Time |
|---|---|
| Developer A | 5 days |
| Developer B | 2 days |

Assuming equal quality, the second developer completes the work more efficiently.

An IDE helps developers save time through:

- Automatic compilation.
- Code completion.
- Faster debugging.
- Automatic formatting.
- Import management.
- Immediate error detection.

### 📝 Notepad++ vs Eclipse

| Feature | Notepad++ | Eclipse |
|---|---|---|
| Write Java code | ✅ | ✅ |
| Automatic Java build | ❌ | ✅ |
| Integrated Java debugger | ❌ | ✅ |
| Java-specific suggestions | Limited | ✅ |
| Automatic Java imports | ❌ | ✅ |
| Java project management | Limited | ✅ |
| Immediate Java error detection | Limited | ✅ |
| Development productivity | Manual workflow | Higher automation |

---

# 📂 4. Understanding Eclipse Workspace

### 📖 Definition

A **workspace** is a location used by Eclipse to manage projects, workspace settings and development metadata.

Projects are normally created inside the workspace, although they can also be stored elsewhere.

### Example Workspace

```text
D:\JavaWorkspace
```

### 🧑‍🏫 Sir's Explanation

When you open Eclipse, it asks you to select a workspace.

Select a suitable folder where you want to maintain your Java practice projects.

### Steps

1. Open Eclipse.
2. Select **Browse**.
3. Create a folder named `JavaWorkspace`.
4. Select the folder.
5. Click **Launch**.

---

# 🌳 5. Eclipse Project Hierarchy

Sir explained the relationship between workspace, project, package and class.

```mermaid
flowchart TD
    A["📁 Workspace"] --> B["📦 Java Project"]
    B --> C["📁 src"]
    C --> D["📂 Package"]
    D --> E["☕ Java Class"]
    E --> F["Variables"]
    E --> G["Methods"]

    style A fill:#FFCC80,color:#000
    style B fill:#90CAF9,color:#000
    style C fill:#FFE082,color:#000
    style D fill:#CE93D8,color:#000
    style E fill:#A5D6A7,color:#000
    style F fill:#80CBC4,color:#000
    style G fill:#80CBC4,color:#000
```

### Important Terminologies

| Component | Meaning |
|---|---|
| Workspace | Manages multiple projects |
| Project | Logical container for application files and settings |
| `src` | Source folder containing Java source files |
| Package | Groups related Java types |
| Class | Defines variables and methods |
| Method | Performs a specific task |
| `bin` | Common output folder for compiled class files |
| JRE System Library | Java runtime libraries configured for the project |

---

# 🚀 6. How to Create a Java Project in Eclipse

Sir demonstrated project creation through a student's screen.

### Step 1 — Create Project

Navigate to:

**File → New → Java Project**

If Java Project is unavailable:

**File → New → Other → Java → Java Project**

### Step 2 — Enter Project Name

```text
Sample
```

### Step 3 — Select Java Version

Sir demonstrated selecting **Java 1.8 (Java 8)**.

You can select an appropriate installed Java version for your project.

### Step 4 — Finish

- Click **Next**.
- Keep the required settings.
- Click **Finish**.
- Open the Java perspective when prompted.

### 💡 Recommended Project Structure

```mermaid
flowchart TD
    A["📁 JavaWorkspace"] --> B["☕ Sample"]
    B --> C["📚 JRE System Library"]
    B --> D["📁 src"]
    B --> E["📁 bin"]
    D --> F["com.amazon.sample"]
    F --> G["HelloWorld.java"]
    E --> H["Compiled Class Files"]

    style A fill:#FFCC80,color:#000
    style B fill:#90CAF9,color:#000
    style D fill:#FFE082,color:#000
    style F fill:#CE93D8,color:#000
    style G fill:#A5D6A7,color:#000
```

---

# 📦 7. Creating a Package and Java Class

Sir asked a student about his dream company.

The student answered **Amazon**.

Sir then explained the reverse-domain naming convention again.

| Company Website | Package Prefix |
|---|---|
| amazon.com | `com.amazon` |
| google.com | `com.google` |
| kodewala.com | `com.kodewala` |
| tcs.com | `com.tcs` |

### Steps to Create a Class

1. Right-click on `src`.
2. Select **New → Class**.
3. Enter the package name.

```java
com.amazon.sample
```

4. Enter the class name.

```java
HelloWorld
```

5. Click **Finish**.

Eclipse automatically adds the `.java` extension.

### Generated Class

```java
package com.amazon.sample;

public class HelloWorld
{

}
```

---

# 💻 8. First Java Program Using Eclipse

### 📄 HelloWorld.java

```java
package com.amazon.sample;

public class HelloWorld
{
    public static void main(String[] args)
    {
        System.out.println("Hello World from Eclipse");
    }
}
```

### How to Execute

Right-click on the Java class.

**Run As → Java Application**

### 🟢 Output

```text
Hello World from Eclipse
```

The output appears in the **Console** view.

---

## ⚙️ What Happens Internally?

Previously, we manually executed:

```cmd
javac HelloWorld.java
```

Eclipse manages compilation automatically when automatic building is enabled.

```mermaid
flowchart TD
    A["Write Java Code"] --> B["Save File"]
    B --> C["Eclipse Java Compiler"]
    C --> D{"Compilation Successful?"}
    D -->|No| E["Display Compilation Errors"]
    E --> A
    D -->|Yes| F["Generate .class File"]
    F --> G["Run As Java Application"]
    G --> H["JVM Executes Bytecode"]
    H --> I["Console Output"]

    style A fill:#90CAF9,color:#000
    style C fill:#CE93D8,color:#000
    style D fill:#FFE082,color:#000
    style E fill:#EF9A9A,color:#000
    style F fill:#80CBC4,color:#000
    style I fill:#A5D6A7,color:#000
```

💡 Eclipse's Java editor checks code while you type. With **Project → Build Automatically** enabled, Eclipse performs incremental builds when source changes are saved.

---

# 🖥️ 9. Understanding the Eclipse Interface

### Important Eclipse Views

| View | Purpose |
|---|---|
| 📂 Package Explorer | Displays projects, packages and classes |
| 📝 Editor | Used to write and modify source code |
| 🖥️ Console | Displays program output |
| 🔴 Problems | Displays errors and warnings |
| 🐞 Debug | Displays debugging sessions and method frames |
| 🟢 Variables | Displays variable values during debugging |
| 🔵 Breakpoints | Displays configured breakpoints |
| 📋 Outline | Displays fields and methods of a class |

---

## What is a Perspective?

### 📖 Definition

A **perspective** is a predefined arrangement of views, editors and tools designed for a particular development activity.

| Perspective | Purpose |
|---|---|
| Java Perspective | Writing and managing Java programs |
| Debug Perspective | Debugging and inspecting execution |

### 🙋 What If Package Explorer Disappears?

Sir explained that closing a view does not delete your project or source code.

To restore it:

**Window → Show View → Package Explorer**

If unavailable:

**Window → Show View → Other → Search Package Explorer**

Similarly, you can restore Console, Variables and other views.

---

# 🔴 10. Understanding Red and Yellow Symbols

Sir intentionally introduced mistakes in the program to show Eclipse error detection.

## 🔴 Red — Compilation Error

```java
int amount = 200
```

The semicolon is missing.

### Error

```text
Syntax error, insert ";" to complete statement
```

Eclipse usually shows a red underline or error marker.

### Correction

```java
int amount = 200;
```

---

## 🟡 Yellow — Warning

```java
int amount = 200;
```

If we declare and initialize the variable but never use it, Eclipse may display:

```text
The value of the local variable amount is not used
```

### Solution

```java
int amount = 200;

System.out.println(amount);
```

Alternatively, remove the unnecessary variable.

---

## 📊 Error vs Warning

| Feature | 🔴 Error | 🟡 Warning |
|---|---|---|
| Meaning | Compilation problem | Potential issue |
| Successful normal compilation | ❌ | ✅ |
| Usually prevents normal execution | Yes | No |
| Example | Missing semicolon | Unused variable |
| Action | Fix the error | Review and resolve appropriately |

### 🟢 Other Important Symbols

| Symbol | Meaning |
|---|---|
| 🔴 Red marker | Error |
| 🟡 Yellow marker | Warning |
| 🔵 Blue dot in editor margin | Breakpoint |
| `*` near filename | Unsaved changes |
| Highlighted execution line | Current suspended debug location |

💡 Exact marker colours depend on your Eclipse theme and preferences.

---

# ⚡ 11. Eclipse Auto Suggestions — Content Assist

Sir demonstrated how Eclipse increases coding speed through automatic suggestions.

### Shortcut

**`Ctrl + Space`**

This feature is called **Content Assist**.

### Example 1 — Main Method

Type:

```java
main
```

Press `Ctrl + Space` and select the main method template.

### Generated Code

```java
public static void main(String[] args)
{

}
```

### Example 2 — Print Statement

Type:

```java
syso
```

Press `Ctrl + Space` and select the `sysout` template.

### Generated Code

```java
System.out.println();
```

### Example 3 — Variable Suggestions

```java
int amount = 200;

System.out.println(am);
```

Place the cursor after `am` and press `Ctrl + Space`.

Eclipse can suggest:

```java
amount
```

### Example 4 — Method Suggestions

```java
HelloWorld.
```

Press `Ctrl + Space`.

Eclipse displays available accessible static members.

---

# 💻 12. Sir's Program — Variables and Method Calling

Sir then modified the HelloWorld program by adding a variable and a separate method.

### 📄 HelloWorld.java

```java
package com.amazon.sample;

public class HelloWorld
{
    public static void main(String[] args)
    {
        System.out.println("Hello World from Eclipse");

        int amount = 200;

        System.out.println("Amount is " + amount);

        HelloWorld.doSomething();
    }

    public static void doSomething()
    {
        System.out.println("HelloWorld.doSomething()");
    }
}
```

### 🟢 Expected Output

```text
Hello World from Eclipse
Amount is 200
HelloWorld.doSomething()
```

### 🔍 Explanation

| Statement | Purpose |
|---|---|
| `package com.amazon.sample;` | Declares package |
| `public class HelloWorld` | Declares class |
| `main()` | Entry point |
| `int amount = 200;` | Local variable |
| `println()` | Displays information |
| `HelloWorld.doSomething()` | Calls static method |
| `doSomething()` | Executes separate functionality |

### System Trace Template

Sir also demonstrated a system trace template.

Type:

```java
syst
```

Press `Ctrl + Space` and select the appropriate trace template if available.

It can generate a statement containing the class and method name.

```java
System.out.println("HelloWorld.doSomething()");
```

This helps track execution flow.

---

# 🐞 13. What is Debugging?

🔥 **Most important practical concept of today's lecture.**

### 📖 Interview Definition

**Debugging** means finding and fixing mistakes in a program. You can run one line at a time and check the values of variables.

### Why Do We Need Debugging?

- Understand execution flow.
- Track variable values.
- Identify incorrect calculations.
- Find logical errors.
- Inspect objects.
- Understand method calls.
- Investigate runtime exceptions.

### 🧑‍🏫 Sir's Industry Example

Suppose a backend application receives a request through a website or Postman.

A developer can:

1. Place a breakpoint inside the relevant method.
2. Send the request.
3. Observe where execution stops.
4. Inspect incoming data.
5. Check variable values and objects.
6. Identify the problem.
7. Fix the business logic.

This is an essential skill for Java backend developers.

---

# 🔵 14. What is a Breakpoint?

### 📖 Definition

A **breakpoint** tells the debugger where to pause. While the program is paused, you can check variable values and see which method called the current method.

### How to Add a Breakpoint

#### Method 1

Double-click the left margin next to the line number.

#### Method 2

Right-click the editor margin and select **Toggle Breakpoint**.

#### Method 3

Use the shortcut:

**`Ctrl + Shift + B`**

A breakpoint marker appears in the editor margin.

---

# 🚀 15. How to Debug a Java Program in Eclipse

Consider today's program.

```java
public class HelloWorld
{
    public static void main(String[] args)
    {
        System.out.println("Hello World from Eclipse");

        int amount = 200;

        System.out.println("Amount is " + amount);

        HelloWorld.doSomething();
    }

    public static void doSomething()
    {
        System.out.println("Inside doSomething");
    }
}
```

### Step 1 — Add First Breakpoint

Place a breakpoint on:

```java
System.out.println("Hello World from Eclipse");
```

### Step 2 — Add Second Breakpoint

Place another breakpoint inside `doSomething()`.

```java
System.out.println("Inside doSomething");
```

### Step 3 — Start Debug Mode

Right-click the class.

**Debug As → Java Application**

### Step 4 — Switch Perspective

When Eclipse asks whether you want to switch to the Debug perspective, select **Switch**.

### Step 5 — Observe Execution

The debugger suspends execution at the first breakpoint.

You can now inspect the program and control its execution manually.

---

# 🎨 16. Complete Debugging Execution Flow

```mermaid
flowchart TD
    A["🐞 Debug As Java Application"] --> B["JVM Starts"]
    B --> C["main Method"]
    C --> D["🔵 Breakpoint 1"]
    D --> E["Execution Suspended"]
    E --> F["Press F6"]
    F --> G["Print Hello World"]
    G --> H["Execute amount = 200"]
    H --> I["Inspect Variables View"]
    I --> J["Print Amount"]
    J --> K["Call doSomething"]
    K --> L["🔵 Breakpoint 2"]
    L --> M["Execute Method"]
    M --> N["Return to main"]
    N --> O["Program Terminates"]

    style A fill:#CE93D8,color:#000
    style D fill:#90CAF9,color:#000
    style E fill:#FFE082,color:#000
    style I fill:#A5D6A7,color:#000
    style L fill:#90CAF9,color:#000
    style O fill:#80CBC4,color:#000
```

---

# 🧪 17. Debugging Dry Run

Sir demonstrated how pressing F6 changes the execution position.

| Step | Current Statement | Result After Execution |
|---|---|---|
| 1 | First breakpoint | Execution paused |
| 2 | First `println()` | Hello World displayed |
| 3 | `int amount = 200;` | amount becomes 200 |
| 4 | Print amount | Amount is 200 |
| 5 | `doSomething()` | Method invoked |
| 6 | Second breakpoint | Execution paused inside method |
| 7 | Method print statement | Inside doSomething |
| 8 | Method completes | Returns to main |
| 9 | Main completes | Program terminates |

### ⭐ Important Understanding

The highlighted line usually represents the statement **about to execute**.

For example, if execution is currently suspended at:

```java
int amount = 200;
```

The assignment has not yet been executed.

After pressing F6 and moving to the next line, you can inspect the assigned value.

---

# 🧠 18. Understanding the Variables View

Sir demonstrated how to check the value of `amount` during debugging.

```java
int amount = 200;
```

After running the statement, the Variables view displays information similar to:

| Name | Type | Value |
|---|---|---|
| args | String[] | Length 0 |
| amount | int | 200 |

### Memory Representation

```mermaid
flowchart LR
    subgraph STACK["🔵 JVM Stack"]
        A["main Method Frame"]
        B["amount = 200"]
        C["args Reference"]
        A --> B
        A --> C
    end

    subgraph HEAP["🟢 Heap Memory"]
        D["String Array"]
    end

    C --> D

    E["Eclipse Variables View"] -.-> B
    E -.-> C

    style STACK fill:#BBDEFB,color:#000
    style HEAP fill:#C8E6C9,color:#000
    style B fill:#FFE082,color:#000
    style E fill:#CE93D8,color:#000
```

### How to Open Variables View

**Window → Show View → Variables**

If unavailable, select **Other** and search for Variables.

### 💡 Why Might Variable Values Not Appear?

- The program was started using Run As.
- No breakpoint was reached.
- The program has already terminated.
- The variable is outside its scope.
- The assignment has not executed yet.
- A different stack frame is selected.

---

# 🔥 19. Most Important Debugging Shortcuts

| Shortcut | Name | Function |
|---|---|---|
| `F5` | Step Into | Enter the called method |
| `F6` | Step Over | Run the current statement without normally entering called methods |
| `F7` | Step Return | Complete the current method and return to its caller |
| `F8` | Resume | Continue until another breakpoint or termination |
| `Ctrl + Shift + B` | Toggle Breakpoint | Add or remove a breakpoint |
| `F11` | Debug | Launch in debug mode |
| `Ctrl + F2` | Terminate | Stop execution |

These are standard Eclipse debugging shortcuts. Bindings can vary depending on configuration and operating system. [help.eclipse.org](https://help.eclipse.org/latest/topic/org.eclipse.jdt.doc.user/tasks/task-stepping.htm?utm_source=chatgpt.com)

## Difference Between F5, F6, F7 and F8

Consider:

```java
int a = 10;

int b = 20;

int result = add(a, b);

System.out.println(result);
```

Suppose execution is currently suspended at:

```java
int result = add(a, b);
```

| Key | What Happens? |
|---|---|
| F5 | Enters the `add()` method |
| F6 | Normally completes `add()` and moves to the next statement |
| F7 | Completes the currently selected method |
| F8 | Continues execution until another breakpoint or termination |

### ⚠️ Why Did F6 Enter Sir's Method?

Sir placed another breakpoint inside `doSomething()`.

Even while performing Step Over, Eclipse can suspend at an active breakpoint encountered inside the called method. [help.eclipse.org](https://help.eclipse.org/latest/topic/org.eclipse.jdt.doc.user/tasks/task-stepping.htm?utm_source=chatgpt.com)

---

# 🟢 20. Run Mode vs Debug Mode

| Feature | Run Mode | Debug Mode |
|---|---|---|
| Executes program | ✅ | ✅ |
| Stops at breakpoints | ❌ | ✅ |
| Inspect runtime variables interactively | ❌ | ✅ |
| Step-by-step execution | ❌ | ✅ |
| Inspect call stack interactively | ❌ | ✅ |
| Shortcut | `Ctrl + F11` | `F11` |
| Main purpose | Normal execution | Investigating program behaviour |

### Easy Way to Remember

- **Run** → See what the program produces.
- **Debug** → Understand how the program produces it.

---

# 🎨 21. Automatic Code Formatting

Sir demonstrated how Eclipse formats poorly arranged Java code.

### Before Formatting

```java
public class Demo{
public static void main(String[]args){
int amount=200;
System.out.println(amount);
}
}
```

### Shortcut

**`Ctrl + Shift + F`**

### After Formatting

```java
public class Demo {

    public static void main(String[] args) {
        int amount = 200;
        System.out.println(amount);
    }
}
```

### Advantages

- Improves readability.
- Maintains consistent indentation.
- Saves development time.
- Simplifies code reviews.

Sir explained that manually adjusting spacing in a class containing thousands of lines would waste considerable time.

---

# 📥 22. Organize Imports — Ctrl + Shift + O

Sir demonstrated how Eclipse automatically adds required imports and removes unused imports.

### Example

```java
import java.util.Scanner;

public class Demo
{
    public static void main(String[] args)
    {
        System.out.println("Hello");
    }
}
```

Eclipse displays an unused import warning.

### Shortcut

**`Ctrl + Shift + O`**

### Result

```java
public class Demo
{
    public static void main(String[] args)
    {
        System.out.println("Hello");
    }
}
```

The unused Scanner import is removed.

---

## Automatically Adding Required Imports

Suppose we write:

```java
Scanner sc = new Scanner(System.in);
```

Without importing Scanner, Eclipse may show:

```text
Scanner cannot be resolved to a type
```

Press:

**`Ctrl + Shift + O`**

Eclipse can add:

```java
import java.util.Scanner;
```

If multiple matching classes exist, Eclipse may ask you to select the appropriate one.

---

# ⚙️ 23. How to Change Java Version in Eclipse

A student asked how to change the Java version after creating a project.

Sir demonstrated project properties.

### Method 1 — Java Build Path

1. Right-click on the project.
2. Select **Properties**.
3. Select **Java Build Path**.
4. Open **Libraries**.
5. Select **JRE System Library**.
6. Click **Edit**.
7. Select the required installed runtime or execution environment.
8. Click **Apply and Close**.

### Method 2 — Java Compiler

**Project → Properties → Java Compiler**

Select the required compiler compliance level if project-specific configuration is enabled.

### Difference

| Setting | Purpose |
|---|---|
| Java Build Path | Controls libraries available to the project |
| Java Compiler | Controls language and compilation settings |
| Installed JREs | Manages configured Java installations |
| Run Configuration | Controls the runtime used to launch the application |

💡 Keep the compiler settings and runtime compatible to avoid version-related issues.

---

# ⌨️ 24. How to Pass Command Line Arguments in Eclipse

Sir demonstrated how to supply command-line arguments without using CMD.

### Program

```java
package com.amazon.sample;

public class HelloWorld
{
    public static void main(String[] args)
    {
        String name = args[0];

        System.out.println("Welcome " + name);
    }
}
```

### ❌ Running Without Arguments

```text
java.lang.ArrayIndexOutOfBoundsException:
Index 0 out of bounds for length 0
```

### Why?

The program expects `args[0]`, but no arguments have been supplied.

---

## ✅ Steps to Supply Arguments

1. Right-click the Java class.
2. Select **Run As**.
3. Select **Run Configurations**.
4. Expand **Java Application**.
5. Select `HelloWorld`.
6. Open the **Arguments** tab.
7. Under **Program arguments**, enter:

```text
Afnan
```

8. Click **Apply**.
9. Click **Run**.

### Output

```text
Welcome Afnan
```

### Passing Multiple Arguments

```text
Afnan 22 Bangalore
```

| Index | Value |
|---|---|
| `args[0]` | Afnan |
| `args[1]` | 22 |
| `args[2]` | Bangalore |

### Passing Arguments with Spaces

```text
"Afnan Kumbari" 22 "BTM Layout Bangalore"
```

---

## Program Arguments vs VM Arguments

| Program Arguments | VM Arguments |
|---|---|
| Inputs for Java application | Configuration for JVM |
| Received through `String[] args` | Used by JVM |
| Example `Afnan 22` | Example `-Xmx512m` |

---

# 🌑 25. Changing Eclipse Theme and Font Size

Sir briefly discussed changing the Eclipse appearance and font size.

### Change Theme

**Window → Preferences → General → Appearance**

Select a suitable theme, such as Dark or Light.

### Change Font Size

**Window → Preferences → General → Appearance → Colors and Fonts**

Search for **Text Font** or the Java editor font.

### Quick Font Zoom

- `Ctrl + +` → Increase font size.
- `Ctrl + -` → Decrease font size.

These shortcuts may vary with your keyboard layout and Eclipse version.

---

# 🔥 26. Complete Eclipse Shortcut Cheat Sheet

## 🟢 Coding Shortcuts

| Shortcut | Purpose |
|---|---|
| `Ctrl + Space` | Code suggestions |
| `main` + `Ctrl + Space` | Generate main method |
| `syso` + `Ctrl + Space` | Generate print statement |
| `Ctrl + Shift + F` | Format code |
| `Ctrl + Shift + O` | Organize imports |
| `Ctrl + S` | Save file |
| `Ctrl + Shift + S` | Save all |
| `Ctrl + Z` | Undo |
| `Ctrl + Y` | Redo |

## 🔵 Editing Shortcuts

| Shortcut | Purpose |
|---|---|
| `Ctrl + /` | Toggle line comment |
| `Ctrl + D` | Delete current line |
| `Alt + ↑` | Move line upwards |
| `Alt + ↓` | Move line downwards |
| `Ctrl + Alt + ↓` | Duplicate selected lines |
| `Alt + Shift + R` | Rename using refactoring |
| `Ctrl + 1` | Quick Fix |
| `Ctrl + M` | Maximize or restore active view |

## 🟣 Navigation Shortcuts

| Shortcut | Purpose |
|---|---|
| `Ctrl + Shift + T` | Open Java type |
| `Ctrl + Shift + R` | Open resource |
| `Ctrl + L` | Go to line number |
| `Ctrl + F` | Find and replace |
| `F3` | Open declaration |
| `Alt + ←` | Navigate back |
| `Alt + →` | Navigate forward |
| `Ctrl + O` | Quick Outline |

## 🔴 Execution and Debugging Shortcuts

| Shortcut | Purpose |
|---|---|
| `Ctrl + F11` | Run |
| `F11` | Debug |
| `F5` | Step Into |
| `F6` | Step Over |
| `F7` | Step Return |
| `F8` | Resume |
| `Ctrl + Shift + B` | Toggle Breakpoint |
| `Ctrl + F2` | Terminate |

💡 Some additional shortcuts above are included for your daily Java practice.

---

# 💻 27. Practical Debugging Exercise for You

Use your previous day's Fund Transfer example to practise Eclipse debugging.

```java
package com.kodewala.payment;

public class FundTransfer {

    public static int debit(int balance, int amount) {

        int remainingBalance = balance - amount;

        return remainingBalance;
    }

    public static void main(String[] args) {

        int balance = 5000;

        int amount = 1200;

        int result = debit(balance, amount);

        System.out.println("Remaining Balance: " + result);
    }
}
```

### Expected Output

```text
Remaining Balance: 3800
```

### Your Debugging Task

Place breakpoints on:

```java
int balance = 5000;
```

```java
int result = debit(balance, amount);
```

```java
int remainingBalance = balance - amount;
```

### Observe These Values

| Stage | Variable | Value |
|---|---|---:|
| After balance assignment | balance | 5000 |
| After amount assignment | amount | 1200 |
| Inside debit method | balance | 5000 |
| Inside debit method | amount | 1200 |
| After subtraction | remainingBalance | 3800 |
| After returning to main | result | 3800 |

### Method Execution Diagram

```mermaid
sequenceDiagram
    participant M as main()
    participant D as debit()
    participant C as Console

    M->>M: Set balance to 5000
    M->>M: Set amount to 1200
    M->>D: debit(5000, 1200)
    activate D
    D->>D: Calculate 5000 - 1200
    D-->>M: Return 3800
    deactivate D
    M->>C: Print remaining balance
```

Practise using F5, F6, F7 and F8 until you understand exactly how execution moves between methods.

---

# 🎯 28. Important Interview Questions

| No. | Question | Answer |
|---:|---|---|
| 1 | What is an IDE? | Integrated Development Environment. |
| 2 | What is Eclipse? | An IDE used for software development. |
| 3 | What is a workspace? | An environment for managing projects and settings. |
| 4 | What is debugging? | Identifying and fixing problems by inspecting execution. |
| 5 | What is a breakpoint? | A marker that suspends execution during debugging. |
| 6 | What is a perspective? | A predefined arrangement of Eclipse views and editors. |
| 7 | What is Package Explorer? | A view displaying projects and source structure. |
| 8 | What is the Console? | A view displaying application output. |
| 9 | What does a red marker show? | An error. |
| 10 | What does a yellow marker show? | A warning. |
| 11 | What is Content Help? | Eclipse's code suggestion and completion feature. |
| 12 | What is Step Into? | Enters the called method. |
| 13 | What is Step Over? | Runs the current statement without normally entering called methods. |
| 14 | What is Step Return? | Completes the current method and returns to its caller. |
| 15 | What is Resume? | Continues execution until suspension or termination. |
| 16 | Where are runtime variable values displayed? | Variables view. |
| 17 | Can Eclipse automatically compile Java programs? | Yes, with automatic building enabled. |
| 18 | How do we pass command-line arguments? | Run Configurations → Arguments → Program arguments. |

---

# 📝 29. Today's Practice Assignment

Complete these tasks independently in Eclipse.

- [ ] Create a new workspace.
- [ ] Create a Java project named `JavaPractice`.
- [ ] Create a package named `com.kodewala.basics`.
- [ ] Create a HelloWorld class.
- [ ] Generate the main method using Content Assist.
- [ ] Print your name using the `sysout` template.
- [ ] Declare an unused variable and observe the warning.
- [ ] Remove a semicolon and observe the error.
- [ ] Create and call a static method.
- [ ] Add two breakpoints.
- [ ] Inspect variables during debugging.
- [ ] Practise F5, F6, F7 and F8.
- [ ] Format code using `Ctrl + Shift + F`.
- [ ] Organize imports using `Ctrl + Shift + O`.
- [ ] Supply command-line arguments through Run Configurations.

---

# ⚡ 30. One-Minute Revision Cheat Sheet

| Concept | Remember |
|---|---|
| IDE | Integrated Development Environment |
| Workspace | Contains and manages projects |
| `src` | Source files |
| `bin` | Compiled class files |
| Package Explorer | Project structure |
| Console | Program output |
| Red | Error |
| Yellow | Warning |
| Blue dot | Breakpoint |
| `Ctrl + Space` | Suggestions |
| `Ctrl + Shift + F` | Formatting |
| `Ctrl + Shift + O` | Organize imports |
| `Ctrl + F11` | Run |
| `F11` | Debug |
| `F5` | Enter method |
| `F6` | Execute current statement |
| `F7` | Return from method |
| `F8` | Resume execution |

---

# 🏆 Sir's Final Advice

- Learn how to use Eclipse efficiently.
- Continue practising Java through CMD occasionally.
- Understand the execution flow using debugging.
- Learn to inspect variables and objects.
- Avoid blindly depending on AI-generated code.
- Rewatch the Eclipse demonstration if you are unfamiliar with the IDE.
- Practise shortcuts daily until they become natural.

Sir mentioned that this was only the **first basic introduction to Eclipse**. Advanced debugging and additional features will be covered gradually.

> ⭐ **Most important takeaway:** As a Java backend developer, you should be able to explain how your program executes, inspect variable values, trace method calls and identify exactly where a problem occurs.

**✅ DAY 12 — COMPLETED**

---

[← Previous](10-Access-Modifiers-Day-11.md) · [Class index](README.md) · [Next →](12-Constructor-Basics-Day-13.md)
