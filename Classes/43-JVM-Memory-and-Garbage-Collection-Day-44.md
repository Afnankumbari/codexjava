<a id="lesson-43"></a>

## 43 - JVM Memory and Garbage Collection - Day 44

[← Previous](42-Interview-Practice-Day-43.md) · [Class index](README.md) · [Next →](44-Exception-Handling-1-Fundamentals-Day-45.md)

**📖 What is garbage collection?**

Garbage collection (GC) lets the JVM reuse memory occupied by objects that the program can no longer reach.

A **memory leak** can happen when a program keeps references to objects it no longer needs. The JVM cannot free them while they are still reachable.

**💡 Example** — A static list keeps every request forever. Even after the requests finish, the list still holds them. Remove old entries when they are no longer needed.

# ☕ Java Backend Developer Class Notes — Day 44: JVM Memory Management, Memory Leaks, `OutOfMemoryError`, VM Arguments (`-Xms`/`-Xmx`), Garbage Collection & Heap/Thread Dumps

> **📺 Lecture Source:** JVM Memory and Garbage Collection day 44
> **🎯 Phase 1 — Complete Chat Notes** *(Chronological coverage, zero timestamps, no invented lecture details.)*

---

## 🧭 1. Opening Discussion: "What Is the Biggest Challenge You Have Faced in Your Application?"

* 🎤 **Classic Open-Ended Interview Question:** The instructor opened with a real-world behavioral/technical interview question asked to every software engineer:
  > **"What is the biggest challenge you have faced in your application?"**
* 💡 **Why Interviewers Ask This:** Nobody writes perfect code—applications slow down or crash in production. Interviewers want to hear how you diagnosed and solved real performance/memory bottlenecks.
* 🙋 **Student's Real-World Project Story:**
  * A student shared that in his project, the frontend collected huge **vector data** (running notes for an AI assistant) and streamed it through his backend server, which slowed the server down severely.
  * **His Solution:** Used **Pre-Signed URLs** so the frontend uploaded the humongous data directly to **AWS S3** (bypassing the backend server). The instructor appreciated this system design approach (*"Nice!"*).
* 🎯 **Today's Focus:** One of the biggest real-world challenges every Java backend developer must understand is **JVM Memory Management, Memory Leaks, `OutOfMemoryError`, and Garbage Collection**.

---

## 🧠 2. JVM Memory Areas, `OutOfMemoryError` & Memory Leaks

### 📦 What Is "Memory" in a Java Application?
When a Java application runs inside the **JVM**, the JVM manages several distinct **Runtime Memory Areas** (not just the Heap!):
1. **🏛️ Metaspace** — Stores class metadata, bytecode, and static data.
2. **🗄️ Heap** — Stores all Java **Objects** (`new ...`).
3. **📚 Stack** — Stores method call frames and local variables.
4. **🔢 PC (Program Counter) Register** — Tracks the current instruction being executed by each thread *(plus Native Method Stack)*.

### 🏫 Instructor's Classroom Capacity Analogy (`OutOfMemoryError`)
* Suppose our classroom has a **seating capacity of 100 learners** (think of each learner as a **Java Object**).
* If **120 learners** try to sit at the same time → **capacity problem!**
* Similarly, your computer doesn't have infinite RAM (e.g., 8 GB / 16 GB RAM), and the JVM Heap has a **fixed size** (say, **512 MB** or **1 GB**).
* When your application keeps creating objects and Heap usage exceeds its limit (e.g., approaches 80–100% capacity with no room left for new objects), the JVM crashes with **`java.lang.OutOfMemoryError`**!

### 📖 Professional Interview Definitions
> * **`OutOfMemoryError`** means the JVM cannot get memory it needs. A full heap is one possible cause.
> * A **memory leak** happens when your program keeps references to objects it no longer needs. Those references can prevent Java from freeing the memory.

### 😄 Instructor's Humor: What Is Actually Unlimited in Life?
> *"In this world, **everything is limited**—Heap memory is limited, our age is limited, money is limited, love is limited! Only **two things** are unlimited: **Learning**, and the **₹249 Unlimited Thali** board you see on the highway!"*

---

## ⚙️ 3. Configuring Heap Size via VM Arguments (`-Xms`, `-Xmx`) & `JAVA_OPTS`

### 🙋 Student Doubt #1: Upgrading RAM (16 GB → 32 GB) & "Where Is the Proof?"
* **Student:** *"Sir, if I upgrade my laptop RAM from 16 GB to 32 GB, will that solve the memory problem? And where is the proof that we can actually change Heap size?"*
* **Instructor:**
  1. **Upgrading physical RAM alone does NOT automatically fix your app's Heap limit!** As a developer, you must explicitly configure the JVM's **Heap size** using **VM Arguments**.
  2. **🏡 Plot vs. House Analogy:** Suppose you own a **30 × 20 plot** (your computer's **RAM**, e.g., 16 GB). Can you build a **50 × 50 house** (JVM **Heap**) on it? **No!** Heap size is directly related to—and must always be a **subset of**—your RAM (e.g., 5–6 GB on a 16 GB machine, leaving room for the OS and other apps).

### 🆚 Program Arguments vs. VM Arguments (in Eclipse & Production)
In Eclipse: **Right-click → Run As → Run Configurations → Arguments tab**:
1. **Program Arguments:** Inputs passed to your Java program's `main(String[] args)` (e.g., strings, numbers).
2. **VM Arguments (Virtual Machine Arguments):** Configuration flags passed directly to the **JVM itself**!

```mermaid
flowchart LR
    PA["📥 Program Arguments<br/>(Strings / Inputs)"] -->|"passed to main(String[] args)"| App["☕ Your Java Application"]
    VMA["⚙️ VM Arguments / JAVA_OPTS<br/>(-Xms, -Xmx, GC type, Dump flags)"] -->|"configures"| JVM["🖥️ JVM<br/>(Heap, Metaspace, Stack, GC)"]
    JVM -->|"runs"| App

    style PA fill:#fff2cc,stroke:#d6b656,color:#000
    style VMA fill:#dae8fc,stroke:#6c8ebf,color:#000
    style JVM fill:#e1d5e7,stroke:#9673a6,color:#000
    style App fill:#d5e8d4,stroke:#82b366,color:#000
```

### 💻 Essential JVM Memory & GC Flags Covered
```bash
# Set Minimum (Initial) Heap Size = 1024 MB (1 GB) and Maximum Heap Size = 2048 MB (2 GB)
-Xms1024m -Xmx2048m

# Or using Gigabytes:
-Xms1g -Xmx2g

# Selecting Garbage Collector (Examples mentioned: Serial GC, Parallel GC, G1 GC)
-XX:+UseG1GC
```
* **Live Proof on Screen Share:** The instructor had students test setting an excessively large `-Xms` (e.g., 100 GB) in Eclipse's VM Arguments—the JVM immediately threw **`Invalid initial heap size`** / **`Could not create the Java Virtual Machine`**, proving that the JVM actively reads and enforces VM arguments!
* **In Production (No Eclipse!):** When deploying a `.jar` file to production servers, you pass these exact same flags using the **`JAVA_OPTS`** environment variable (or directly on the `java` command line).
* **Metro App vs. Amazon Example:** A lightweight **Metro timings tracker** needs minimal Heap, while **Amazon Order Placement** (1,000+ objects created per order × thousands of concurrent users) needs massive, carefully tuned Heap settings.
* 💡 **Day-1 Corporate Tip:** *"On Day 1 at a company, you'll receive a setup doc with dozens of `JAVA_OPTS` flags. Never ping your teammate asking 'What is VM argument?' or 'What is `JAVA_OPTS`?'"*

---

## 🧹 4. Garbage Collector (GC), Active References & Nullification

### 📖 Professional Interview Definition
> The **garbage collector (GC)** is part of the JVM. It finds objects the program can no longer reach and can reuse their memory. You cannot choose the exact time this happens.

### 💻 Verifiable Java Example: Local Scope vs. Long-Lived (Global/Instance) Scope & Nullification
The instructor took the `Employee` + `Address` cloning code and deliberately moved `address`, `emp1`, and `clonedEmp` **outside the method** into **instance/class-level variables** inside a non-static `doSomething()` method:

```java
public class MemoryDemo {

    // Moved OUTSIDE the method so objects stay actively referenced even after doSomething()!
    Address address;
    Employee emp1;
    Employee clonedEmp;

    public void doSomething() throws CloneNotSupportedException {
        address = new Address("16th Main", "27th Cross", "Bangalore");
        emp1 = new Employee("Afnan", "EMP123", address);
        clonedEmp = (Employee) emp1.clone();

        System.out.println("Using objects: " + emp1.address.city);

        // Imagine 500 or 10,000 more lines of code below where these 3 objects are NEVER used again!
        // ❌ If NOT nullified: Active references remain -> GC CANNOT reclaim them -> Memory Leak!

        // ✅ Cutting the active references once work is done:
        address = null;    // Eligible for Garbage Collection!
        emp1 = null;       // Eligible for Garbage Collection!
        clonedEmp = null;  // Eligible for Garbage Collection!
    }
}
```
* **Why Did the Instructor Move the Variables Outside the Method?**
  * If variables are **local** inside a method, they are automatically destroyed when the method finishes executing.
  * Moving them outside (instance/global scope) simulates a **long-lived object/cache** where references stay alive as long as the application runs—creating a **Memory Leak** if not cleared!
* **Crucial GC Timing Rule:** Setting `clonedEmp = null;` makes the object **eligible for GC**, **NOT immediately deleted**! GC is a heavy process and runs only when the JVM decides memory pressure demands it.

### 🧠 Memory Diagram: Active Reference vs. Orphan Object (GC Eligibility)
```mermaid
flowchart LR
    subgraph Refs["📌 References (Instance / Global)"]
        R1["emp1 (Active Ref)"]
        R2["clonedEmp = null (Cut!)"]
    end

    subgraph Heap["🗄️ Heap Memory (Limited Capacity — e.g., 1 GB)"]
        O1["👤 Employee Object #1<br/>🔒 Actively Referenced<br/>(GC CANNOT remove!)"]
        O2["👤 Employee Object #2<br/>🗑️ Orphan / Unreferenced<br/>(Eligible for GC!)"]
    end

    GC["🧹 Garbage Collector (GC)<br/>Reclaims space for new objects"]

    R1 -->|"Active Link"| O1
    R2 -.->|"❌ Link Cut (= null)"| O2
    GC -->|"Removes when JVM demands"| O2

    style Refs fill:#e1d5e7,stroke:#9673a6,color:#000
    style O1 fill:#fff2cc,stroke:#d6b656,color:#000
    style O2 fill:#f8cecc,stroke:#b85450,color:#000
    style GC fill:#d5e8d4,stroke:#82b366,color:#000
```

---

## 🚨 5. Handling Production `OutOfMemoryError`: Workarounds vs. Permanent Fix (Dumps!)

### 🚑 Step 1: Immediate Production Workarounds (Buy Time!)
When an e-commerce app like Amazon crashes with `OutOfMemoryError` in production:
1. **Restart the Application:** Immediately clears the Heap and starts fresh (buys time—e.g., 7–10 days before leaked objects accumulate again).
2. **Increase Heap Size (`-Xmx`):** If server RAM permits, temporarily bump `-Xmx` to delay the crash while engineers hunt the root cause.
* ⚠️ **Reality Check:** *"These are **workarounds**, not permanent fixes! In a codebase with **10,000–1,00,000 classes**, finding which exact class is leaking memory can take weeks or months—you can't just guess which object to nullify!"*

### 🏥 Step 2: Capturing Dumps on `OutOfMemoryError` (The MRI / X-Ray Analogy!)
* **🏥 Medical Analogy:** Think of a **Heap Dump / Thread Dump** as an **MRI / X-Ray / CT Scan** of your application:
  * If you had severe stomach pain **last night at 2 AM**, going for a scan **next day at 11:30 AM** when you feel fine won't capture what happened during the attack!
  * Similarly, capturing a dump manually the next morning after a restart is useless—you must instruct the JVM via **VM Arguments (`JAVA_OPTS`)** to **automatically capture the dump at the exact millisecond `OutOfMemoryError` occurs**!
  ```bash
  -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/path/to/dumps/
  ```
* **Root Cause Example:** Engineer logs in the next morning, inspects the dump, and discovers: *"Aha! Every night at 11:30 PM, a heavy batch report loads 1 full year of data into memory at once, exhausting the Heap!"* → Team redesigns that report!

### ✈️ Instructor's Pilot Simulator Analogy (Replicating OOM Locally!)
* **Student:** *"Sir, we are only listening—how do we get real-time experience with OOM? Nobody wants their program to crash!"*
* **Instructor:**
  > *"No pilot wants a plane to crash—yet they intentionally crash planes inside a **flight simulator** during training so they know how to survive! And if your app never faces any problems, it just means you have **zero live customers**!"*
* **5-Minute Local OOM Experiment:**
  1. Set VM arguments: `-Xms100m -Xmx100m -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=./`
  2. Write a loop that continuously creates objects and stores them in a list/array without nullifying them.
  3. Run it → observe `java.lang.OutOfMemoryError: Java heap space` and watch the `.hprof` dump file appear on your disk!

### 🔄 Production OOM Incident Response Flowchart
```mermaid
flowchart TD
    Crash["💥 Production Crash:<br/>java.lang.OutOfMemoryError"] --> Auto["📸 JVM Auto-Captures Heap Dump<br/>(-XX:+HeapDumpOnOutOfMemoryError)"]
    Crash --> Temp["🚑 Immediate Workaround:<br/>Restart App / Increase -Xmx<br/>(Restore Service Quickly!)"]
    Auto --> Analyze["🔬 Developer Manually Analyzes Dump<br/>(Like a Doctor reading an MRI)"]
    Analyze --> Root["🎯 Identify Leaking Class / Heavy Report"]
    Root --> Fix["✅ Permanent Fix:<br/>Fix Code / Clear References / Redesign Job"]

    style Crash fill:#f8cecc,stroke:#b85450,color:#000
    style Auto fill:#dae8fc,stroke:#6c8ebf,color:#000
    style Temp fill:#fff2cc,stroke:#d6b656,color:#000
    style Fix fill:#d5e8d4,stroke:#82b366,color:#000
```

---

## 🙋 6. Student Doubts & Classroom Announcements

* **Doubt #2:** *"Does Java support multitasking?"*
  * **Answer:** Yes—will be covered thoroughly when we start **Multithreading, Concurrency & Synchronization**.
* **Doubt #3:** *"Is `OutOfMemoryError` an Error or an Exception?"*
  * **Answer:** It is an **`Error`** (`java.lang.OutOfMemoryError`)—you cannot reliably recover from it programmatically with a `try-catch`.
* **Doubt #4:** *"Can we write a Cron job to automatically fix OOM based on the dump?"*
  * **Answer:** **No!** Just like a computer can't automatically treat a patient from an MRI scan without a doctor, an engineer must **manually analyze** the dump and redesign the leaking code.
* **Doubt #5:** *"How can we check available/used Heap memory programmatically in Java?"*
  * **Answer:** Use the **`java.lang.Runtime`** class!
    ```java
    Runtime rt = Runtime.getRuntime();
    System.out.println("Max Memory (MB):   " + rt.maxMemory() / (1024 * 1024));
    System.out.println("Total Memory (MB): " + rt.totalMemory() / (1024 * 1024));
    System.out.println("Free Memory (MB):  " + rt.freeMemory() / (1024 * 1024));
    ```
* 🎤 **Interview Code-Review Tip:** If an interviewer pastes a loop creating objects into a long-lived list/field and asks *"What is the problem with this code?"*, don't just check syntax—think from a **memory perspective** and call out potential **Memory Leaks / OOM**!

### 🪔 Off-Topic Announcements & Diwali Banter
* 💰 **Fee Reminder:** Anyone with pending fees was asked to settle them by today.
* 🎆 **Diwali & Chhath Vacation:** Full-week break next week (**Monday to Friday**) since both Diwali and Chhath fall nearby—students were urged to **recharge and revise all concepts** instead of forgetting everything.
* 📚 **Library Rules:** Open **365 days** from **8:00 AM to 8:00/8:30 PM**. Use equipment responsibly (CCTV monitored) and **never argue with the volunteer closing at 8:30 PM** (otherwise it will have to close at 6:00 PM with office staff).
* 📝 **Holiday Homework:** Instructor promised to share **case studies / practice tests** during the break.
* 😄 **Eco-Friendly Diwali Banter:** At the end, a student urged everyone: *"Please don't burst crackers, keep the environment clean—revise Java instead!"* The class laughed, exchanged playful banter (*"It's my opinion, not mandatory!"*), and wrapped up with cheerful **"Happy Diwali sir!"** wishes.

---

## 🛠️ 7. Technical Corrections & Additional Explanations

> 💡 **[Additional Explanation — Beyond Lecture]:** Four crucial technical precisions to make your interview answers rock-solid:

1. **Heap Dump vs. Thread Dump (CRITICAL DISTINCTION!):**
   * *What happened in lecture:* The instructor used **"Thread Dump"** and **"Heap Dump"** somewhat interchangeably when discussing OOM snapshots.
   * *Exact Distinction:*
     * **🗄️ Heap Dump (`.hprof` file):** A snapshot of **all objects currently in Heap memory** (and who references them). Captured via `-XX:+HeapDumpOnOutOfMemoryError` and analyzed with **Eclipse MAT** or **VisualVM**. **This is the #1 tool for diagnosing Memory Leaks & `OutOfMemoryError`!**
     * **🧵 Thread Dump (text file):** A snapshot of **all active threads and their stack traces** (RUNNABLE, BLOCKED, WAITING). Captured via `jstack <pid>` and used to diagnose **deadlocks, slow/stuck requests, and 100% CPU spikes**.
2. **Correct Unit Suffixes for `-Xms` / `-Xmx`:**
   * Always use **`m`/`M`** (megabytes) or **`g`/`G`** (gigabytes) — e.g., `-Xms1024m -Xmx2048m` or `-Xms1g -Xmx2g`. Writing `MB` (`-Xms1024MB`) causes a JVM startup error!
3. **When Should You Actually Set `obj = null`?**
   * For **short-lived local variables** inside a method, you do **NOT** need `obj = null`—the JVM automatically reclaims them once the method returns (or even earlier via JIT escape/liveness analysis).
   * Manual clearing (`list.clear()`, `map.remove(key)`, `threadLocal.remove()`, `try-with-resources` for DB/file streams, or `field = null`) is genuinely critical for **long-lived scopes** (static collections, caches, session maps, `ThreadLocal`, and unclosed resources)—which are the #1 real causes of Java memory leaks!
4. **Java Garbage Collector Types (Quick Preview):**
   * **Serial GC (`-XX:+UseSerialGC`):** Single-threaded; best for tiny apps/containers.
   * **Parallel GC (`-XX:+UseParallelGC`):** Multi-threaded; maximizes throughput (default in Java 8).
   * **G1 GC (`-XX:+UseG1GC`):** Region-based, low-pause; **default from Java 9 through Java 21+**.
   * **ZGC / Shenandoah (`-XX:+UseZGC`):** Ultra-low latency (sub-millisecond pauses) for massive Heaps (tens/hundreds of GBs).

---

## 📊 8. Comparison Tables

### ⚖️ Program Arguments vs. VM Arguments (`JAVA_OPTS`)
| Feature | Program Arguments | VM Arguments (`JAVA_OPTS`) |
| :--- | :--- | :--- |
| **Target Receiver** | Your application's `main(String[] args)` | The **JVM itself** |
| **Examples** | `"dev"`, `"100"`, `"file.csv"` | `-Xms1g`, `-Xmx2g`, `-XX:+UseG1GC`, `-XX:+HeapDumpOnOutOfMemoryError` |
| **Purpose** | Business/runtime input data | Tune memory, GC algorithm, and diagnostics |

### ⚖️ Heap Dump vs. Thread Dump
| Feature | Heap Dump | Thread Dump |
| :--- | :--- | :--- |
| **What It Captures** | Snapshot of **all Heap objects & references** | Snapshot of **all active threads & stack traces** |
| **Best Used To Debug** | **Memory Leaks**, `OutOfMemoryError` | **Deadlocks**, hung requests, high CPU usage |
| **How to Capture** | `-XX:+HeapDumpOnOutOfMemoryError` / `jmap` | `jstack <pid>` / `kill -3 <pid>` |
| **Analysis Tools** | Eclipse MAT, VisualVM, JProfiler | FastThread, VisualVM, IntelliJ |

### ⚖️ Temporary OOM Workaround vs. Permanent Fix
| Aspect | Temporary Workaround | Permanent Fix |
| :--- | :--- | :--- |
| **Action** | Restart JVM / Increase `-Xmx` | Capture Heap Dump → Find leaking class → Fix code |
| **Time Taken** | Minutes | Days / Weeks |
| **Solves Root Cause?** | ❌ No (only delays the next crash) | ✅ Yes |

---

## 🌍 9. Real-World Java Backend Project Examples

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **Spring Boot / Kubernetes Production Deployment:** Every production microservice container runs with explicit `JAVA_OPTS` (e.g., `-Xms2g -Xmx2g -XX:+UseG1GC -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/var/dumps`) so an OOM crash automatically leaves behind forensic evidence before Kubernetes restarts the pod.
2. **Classic Spring Boot Memory Leaks to Avoid:**
   * Storing unbounded data in a **`static HashMap`** (acts as an infinite cache that never evicts entries!).
   * Forgetting to call **`ThreadLocal.remove()`** in a Servlet Filter/Interceptor (Tomcat reuses worker threads, so stale user/tenant objects stay pinned forever!).
   * Loading 1 million DB rows with `repository.findAll()` instead of using **Spring Data JPA Pagination (`Pageable`)**.

---

## 🎤 10. Java Backend Interview Questions & Professional Answers

**Q1. If Java has an automatic Garbage Collector, how can a Memory Leak still happen?**
> **Professional Answer:** The Garbage Collector only reclaims objects that are **unreachable (no active references)**. A memory leak happens when the application unintentionally holds onto active references to objects it no longer needs (for example, inside a `static` collection, an unbounded cache, an unclosed resource, or a `ThreadLocal`). Because the objects are still reachable, GC cannot free them, eventually causing `OutOfMemoryError`.

**Q2. What is the difference between `-Xms` and `-Xmx`?**
> **Professional Answer:** `-Xms` sets the **initial (minimum) Heap size** allocated when the JVM starts, while `-Xmx` sets the **maximum Heap size** the JVM is allowed to grow to. In production backend services, teams often set `-Xms` equal to `-Xmx` to avoid runtime heap resizing pauses.

**Q3. Your Spring Boot service crashed in production at 2 AM with `OutOfMemoryError`. Walk me through your step-by-step troubleshooting approach.**
> **Professional Answer:**
> 1. **Restore Service Immediately:** Restart the instance (or let Kubernetes auto-restart) and, if needed, temporarily tune `-Xmx` to stabilize traffic.
> 2. **Collect Evidence:** Ensure `-XX:+HeapDumpOnOutOfMemoryError` is configured in `JAVA_OPTS` so the `.hprof` Heap Dump is captured at the exact moment of failure.
> 3. **Analyze Root Cause:** Load the `.hprof` file into **Eclipse MAT / VisualVM**, inspect the **Dominator Tree / Leak Suspects** to identify which class or collection is retaining gigabytes of objects.
> 4. **Apply Permanent Fix:** Fix the leak (e.g., add pagination, evict cache entries, close streams, or clear `ThreadLocal`), load-test it, and deploy.

**Q4. Can we force the Garbage Collector to run immediately by calling `System.gc()` or setting `obj = null`?**
> **Professional Answer:** No. Setting `obj = null` only makes the object *eligible* for garbage collection (if no other references point to it), and `System.gc()` is merely a **suggestion** to the JVM—the JVM is free to ignore it and schedules GC based on its own heuristics and memory pressure.

**Q5. What is the difference between a Heap Dump and a Thread Dump?**
> **Professional Answer:** A **Heap Dump** captures a snapshot of all live objects and their references in Heap memory—used to diagnose **memory leaks and `OutOfMemoryError`**. A **Thread Dump** captures the stack traces and execution states of all running threads—used to diagnose **deadlocks, thread contention, and slow/stuck requests**.

---

## 🏋️ 11. Practice Problems (Without Solutions)

1. **JVM Memory Monitor:** Write a Java program using `Runtime.getRuntime()` to print `maxMemory()`, `totalMemory()`, and `freeMemory()` in MB. Run the program twice with different Eclipse VM arguments (`-Xms128m -Xmx256m` vs. `-Xms512m -Xmx1024m`) and verify the printed numbers change accordingly.
2. **Local `OutOfMemoryError` Flight Simulator:** Set VM arguments to `-Xms50m -Xmx50m -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=./`. Write a `List<byte[]>` loop that allocates `1 MB` arrays (`new byte[1024 * 1024]`) until the JVM crashes with `OutOfMemoryError: Java heap space`. Locate the generated `.hprof` file in your project folder!
3. **GC Eligibility Trace:** Write a class holding 3 instance fields (`a`, `b`, `c`) pointing to objects, reassign `a = b`, and set `b = null; c = null;`. Draw the Stack/Heap diagram on paper and determine **which** objects are now eligible for GC and which still have active references.
4. **GC Flag Exploration:** Run your memory program with `-XX:+UseG1GC` vs `-XX:+UseParallelGC` and `-Xlog:gc` (Java 9+) or `-XX:+PrintGCDetails` (Java 8) to observe real GC logs in the console.

---

## ⚡ 12. Quick Revision Cheat Sheet

* 🧠 **JVM Memory Areas:** **Metaspace** + **Heap** (objects) + **Stack** (frames/locals) + **PC Register**.
* 💥 **`OutOfMemoryError`:** Fatal JVM **Error** when Heap is full and GC cannot free enough space for a new object.
* 🕳️ **Memory Leak:** Unused objects still holding **active references** on Heap → GC cannot clean them → eventually causes OOM.
* ⚙️ **VM Arguments (`JAVA_OPTS`):**
  * `-Xms1024m` (initial/min Heap) | `-Xmx2048m` (max Heap) — always a subset of physical RAM!
  * `-XX:+UseG1GC` (Garbage Collector selection: Serial, Parallel, G1, ZGC).
  * `-XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=...` (auto-captures dump at exact OOM moment!).
* 🧹 **Garbage Collector (GC):** Removes **orphan/unreferenced** objects (`obj = null` makes long-lived objects *eligible*, not instantly deleted).
* 🏥 **Dump Analogy (MRI/X-Ray):** **Heap Dump** = objects in memory (OOM/leaks); **Thread Dump** = thread states/stacks (deadlocks/slowness).
* 🚑 **Production OOM Strategy:** Restart / bump `-Xmx` (temporary workaround) → Analyze Heap Dump (permanent code fix).
* 📊 **Check Memory in Code:** `Runtime.getRuntime().totalMemory()`, `.freeMemory()`, `.maxMemory()`.

---

[← Previous](42-Interview-Practice-Day-43.md) · [Class index](README.md) · [Next →](44-Exception-Handling-1-Fundamentals-Day-45.md)
