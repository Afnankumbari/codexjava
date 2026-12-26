<a id="lesson-59"></a>

## 59 - General Guidance - Day 60

[← Previous](58-TreeSet-Comparable-and-Sorting-Day-59.md) · [Class index](README.md) · [Next →](60-HashMap-Day-61.md)

**📖 What is troubleshooting?**

Troubleshooting means finding the cause of a problem and checking that a fix works.

A **symptom** is what the user sees. A **root cause** is the reason it happened. A **log** records events that can help you trace the problem.

**💡 Example** — If checkout fails, ask what appeared on screen, when it happened and which order was affected. Use those details to find the right log entries.

# ☕ General Guidance day 60


**A customer cannot place an order. What would you do first?**

Students suggested checking logs, taking a thread dump and checking database connections. Sir paused them. Before selecting a tool, find out whether the customer sees an error, waits unusually long or gets no confirmation. Each answer changes your investigation.

This is the central interview skill of Day 60. Listen to the exact question, identify the requirement and explain how you would check your answer.

> 📌 This is a guidance session. The notes follow the available auto-captions in order. Playback buffered and small previews showed a shared chat and document without enough detail to verify all written questions. Discussions are paraphrased. The five runnable labs and practice sheet are added study material. All program outputs were captured on OpenJDK 21. Hiring stories and estimates represent the instructor’s account, without independent verification.

**How to use this README** — Read the classroom discussion once.

On the weekend open `Mock-Interview.md` in the ZIP, hide the answers and try the exercises independently.

Run each example from the extracted folder with a command such as `java src/ProductIndex.java`.

The `expected` folder contains the corresponding output.

## 🟦 1. Opening discussion • Why a familiar question feels new in an interview

Sir opened with a breakfast joke about sacrificing something to achieve a goal. A student reframed it as doing something to reach the goal. The practical message was to put in repeatable effort.

Sir described a recent interview he associated with Honeywell.

The candidate had studied sets but struggled when the question involved an object containing another object and a requirement to keep results unique and sorted.

The exact written prompt was unavailable.

Later in the class, Sir returned to products and IDs.

**Before answering, ask three questions**

1. Which field identifies a duplicate? Is it product ID, the entire product or a nested attribute?
2. Which field controls the order? Should two different IDs with the same name both appear?
3. If an ID repeats with updated details, should we keep the first record, replace it or report an error?

### Five-line Set revision card

- **Set** is a collection that excludes duplicate elements according to its membership rule.
- **HashSet** uses hashing and equality for membership. It gives no iteration-order guarantee.
- **LinkedHashSet** preserves first-insertion order under ordinary adds.
- **TreeSet** maintains sorted order. A comparison result of zero identifies an existing member.
- Natural-order TreeSet needs mutually comparable elements and rejects null. A supplied Comparator can define another ordering and explicitly support null.

### 🧪 Lab 1 · Solve the nested product question

**Added assumptions** — The nested ID defines uniqueness. Keep the first record for each ID and display products in ascending ID order.

```java
import java.util.*;
class ProductIndex {
    record Details(int id, String name) {}
    record Product(Details details) {}
    public static void main(String[] args) {
        var products = List.of(
            new Product(new Details(30, "Keyboard")),
            new Product(new Details(10, "Mouse")),
            new Product(new Details(30, "Keyboard Pro")),
            new Product(new Details(20, "Mouse")));
        Map<Integer, Product> byId = new TreeMap<>();
        for (Product p : products)
            byId.putIfAbsent(p.details().id(), p);
        byId.forEach((id, p) -> System.out.println(id + " " + p.details().name()));
        Set<Integer> ids = new TreeSet<>();
        for (Product p : products) ids.add(p.details().id());
        System.out.println(ids);
    }
}
```

**Output**

```text
10 Mouse
20 Mouse
30 Keyboard
[10, 20, 30]
```

| Input | Decision | Sorted IDs after insertion |
|---|---|---|
| 30, Keyboard | First record for 30 | 30 |
| 10, Mouse | New ID | 10, 30 |
| 30, Keyboard Pro | Existing ID, keep original | 10, 30 |
| 20, Mouse | Same name but different ID | 10, 20, 30 |

**Walkthrough** — `details()` gives the nested object. `id()` extracts its integer key. `putIfAbsent` retains the first non-null product.

The TreeMap sorts keys and retains full records.

The final TreeSet shows the simpler solution when the interviewer wants only distinct IDs.

Each structure takes O(n log u) time for n inputs and u distinct IDs when u is at least two, and O(u) storage.

**Follow-up** — If uniqueness is by ID and display order is by name, deduplicate by ID first.

Sort the retained values by name, breaking ties by ID. A name-only TreeSet can discard one of the two Mouse products.

If the interviewer specifically needs a TreeSet of products, define a comparison by ID and ensure the product equality rule agrees with that choice.

## 🟨 2. How interviewers use basic questions

A student felt most questions involved HashMap, ArrayList and LinkedList and wondered whether HashSet and TreeSet would appear.

Sir pointed to the recent product question.

His advice was to prepare every topic covered in class and expect several questions from collections.

- Sir reviewed a shared question list and mentioned Java 8 features, collections and SOLID. He cautioned that AI-expanded wording can make a simple question look complicated.
- In his experience, the first few Core Java answers can influence the direction of an interview. He compared this to checking basic movement before selecting a volleyball player.
- He described interviews that move quickly into distributed systems, security or CDN questions after a weak opening. He also joked about polished complaint emails and blaming a slow connection.
- Treat these as anecdotes. Interview duration, difficulty and “HR will get back to you” do not establish the outcome. Note what you missed, follow up professionally and keep preparing.

**Added Java 8 answer to rehearse** — “Java 8 introduced lambda expressions, method references, the Stream API, default methods in interfaces and the modern date/time API. I used a lambda to define a filter and a method reference to transform the matching values.”

### 🧪 Lab 2 · Back up a Java 8 answer with a small program

```java
import java.util.*;
import java.util.stream.Collectors;
class JavaEight {
    public static void main(String[] args) {
        List<String> topics = Arrays.asList(" Set ", "Map", "Set", "List");
        List<String> result = topics.stream()
            .map(String::trim)
            .filter(s -> s.length() == 3)
            .distinct()
            .sorted()
            .collect(Collectors.toList());
        System.out.println(result);
        System.out.println(topics.size());
    }
}
```

**Output**

```text
[Map, Set]
4
```

`map` removes outer spaces from each topic. `filter` retains Set, Map and Set. `distinct` removes the repeated Set. `sorted` puts Map first. The terminal `collect` builds a result list. The source list still contains four entries. Be prepared to explain which stage changed the number of elements.

## 📝 3. Sir’s weekend revision method

Sir’s argument was that many learners watch the same lessons.

The difference becomes visible when someone asks them to produce an answer later without assistance.

He encouraged students to revisit difficult concepts several times.

His interview counts and job timelines were motivational estimates, not a guaranteed schedule.

### The 500-page book story

An exam candidate said she could revise a large book in an hour. Sir joked about the online reaction and then explained that this was a late revision after many readings. Her first reading took days.

| Pass | What to do | What to leave for next time |
|---|---|---|
| First | Study the explanation and run the code | Pencil marks beside important points |
| Second | Revisit the marked parts and repeat the difficult example | Highlight what still needs work |
| Third | Reconstruct the main idea from the highlights | Mark the most important cues in red |
| Later | Recall the explanation from the red marks | Reopen the full chapter only where recall fails |

**Daily rule** — End each class with four or five lines. Keep the complete README for reference. Put the definition, the use case, the internal mechanism, a trap and one test on your revision card.

**Weekend rule** — Revisit Monday through Friday.

Sir suggested aiming for about five minutes to recall a familiar topic, then writing a program.

He specifically recommended a weekend attempt without ChatGPT so you can distinguish what you remember from what a tool corrected.

Keep this habit for the next month or two.

**Added practice routine** — Pick a topic, close the notes, speak for one minute, write a small program and predict its output. Run it. Record the first incorrect prediction and explain the correction. Repeat the missed part the next day.

## 🎤 4. Can I pass if I answer only 60–70%?

A student asked whether that percentage was enough.

Sir said he had advanced candidates who answered roughly half when their reasoning and core understanding were convincing.

There is no universal passing percentage.

He used polymorphism to show the difference between remembering a definition and explaining a benefit.

**Polymorphism** is the ability to use a common type to work with different implementations. With an overridden instance method, Java chooses the implementation at runtime based on the actual object.

**Open/Closed Principle** means designing software so that a new behaviour can often be added by extending it while leaving existing tested behaviour intact.

**Sir’s question** — A system supports net banking, UPI and cards.

How would you add a wallet?

In a second version he asked how to add UPI to a system already supporting cards and net banking.

The design idea is the same in both cases.

### 🧪 Lab 3 · Add a new payment option through an interface

This classroom-style simulation prints messages only. It processes no real transactions.

```java
class PaymentDemo {
    interface Payment {
        String pay(int amount);
    }
    static class Upi implements Payment {
        public String pay(int amount) { return "UPI " + amount; }
    }
    static class Card implements Payment {
        public String pay(int amount) { return "Card " + amount; }
    }
    static class NetBanking implements Payment {
        public String pay(int amount) { return "Net banking " + amount; }
    }
    static class Wallet implements Payment {
        public String pay(int amount) { return "Wallet " + amount; }
    }
    static void checkout(Payment method, int amount) {
        System.out.println(method.pay(amount));
    }
    public static void main(String[] args) {
        checkout(new Upi(), 500);
        checkout(new Card(), 500);
        checkout(new NetBanking(), 500);
        checkout(new Wallet(), 500);
    }
}
```

**Output**

```text
UPI 500
Card 500
Net banking 500
Wallet 500
```

```mermaid
flowchart TD
    A["Checkout calls pay"] --> P["Payment interface"]
    P --> U["UPI"]
    P --> C["Card"]
    P --> N["Net banking"]
    P --> W["New wallet"]
    style P fill:#bfdbfe,color:#111
    style W fill:#bbf7d0,color:#111
```

1. The interface declares the operation expected by checkout.
2. Each implementation supplies its own behaviour. The checkout parameter can hold any implementation.
3. On the last call, `method` refers to a Wallet. The JVM dispatches `pay` to Wallet.
4. The existing implementations and checkout method stay unchanged. The caller or registration configuration still needs to make the new choice available.

**Interview answer** — “I would make checkout depend on a payment interface. A new wallet implements the same operation. I can test and register it independently while keeping the existing payment implementations intact.”

## 🏃 5. Kho-Kho, listening and the first sentence

Sir asked for the difference between ArrayList and LinkedList. A student started with “ordered”. Both preserve sequence order. Sir compared this to a Kho-Kho chaser committing to the wrong direction with the first step.

| Interviewer asks | Start with |
|---|---|
| How do these lists differ? | ArrayList stores references in an array. LinkedList uses doubly linked nodes. |
| What do they have in common? | Both implement List, preserve order and accept duplicates. |
| What is the complexity? | Specify the operation and where it happens. |
| Have you worked with threads? | Answer honestly about your experience, then give one relevant example if useful. |
| Will this compile? | Give your prediction first, then identify the deciding line. |

**Precise comparison** — ArrayList reads a known index in O(1).

LinkedList may traverse O(n) nodes.

Inserting in the middle by index can cost O(n) for either.

One shifts entries, the other locates a node. A positioned LinkedList iterator can perform a local insertion in O(1).

**Sir’s warning about live AI assistance** — He described a candidate who went blank on the unique-product question while trying to process a broad generated answer.

He joked that a tool could help someone get from BTM to ITPL, but the candidate still had to explain the solution.

Practise giving your own answer and responding to follow-up questions.

## 🔎 6. Scenario questions • Identify the underlying topic

A student recalled an admin interview where code ran on one machine but failed on another.

Sir asked the class to list plausible differences.

The interviewer may want a diagnostic approach even when there is no single answer yet.

### Same program, different result

**Opening answer** — “I would ask for the exact failure and confirm both machines are running the same build with the same inputs. Then I would compare their environments and test one difference at a time.”

| Check | Evidence to compare |
|---|---|
| Compiler and JVM | `javac -version`, `java -version` and the build’s target Java release |
| Runtime dependencies | JAR versions, classpath and startup command |
| Configuration | Active profile, required variables and working directory |
| Files and permissions | Path, filename case, file existence and access by the running account |
| Resources | Memory limits, heap settings, available disk and actual error messages |

Sir illustrated the resource mismatch with a smaller computer trying to start a workload configured for far more memory. A memory limit is one hypothesis.

Confirm it against the failure. A separate question about connecting an IP address to a dedicated server came from a networking interview.

Sir pointed out that preparation should match the role.

### One million objects • How will you read them efficiently?

Sir accepted ArrayList as a direction. Strengthen the answer by stating the access pattern.

- **Known position** — ArrayList provides direct indexed reads.
- **Known business ID** — A HashMap keyed by ID supports expected constant-time lookup.
- **Occasional database result** — Query the needed rows or page through them. Establish whether loading all objects is necessary.

### Why is the application slow?

Sir compared this to diagnosing a slow phone.

Consider what consumes resources.

His Java example fetched 10,000 records to find one.

Filtering at the database can reduce transferred data, object creation and unnecessary Java work.

| Suspected cause | Evidence to examine |
|---|---|
| Excess objects or memory pressure | Allocation rates, heap usage and garbage collection pauses |
| Repeated work | CPU profile and repeated calls within one request |
| Database delay | Query duration, execution plan and lock waits |
| Network or dependency | Time spent waiting for downstream responses |
| Busy workers | Queue length, thread states and connection wait time |

**Sir’s IIT analogy** — Students sometimes recognise a familiar topic only after reading the exam solution.

He joked about Kota coaching and how simple a problem looks that evening.

Practise recognising the pattern before reaching for a memorised answer.

## 🧱 7. What makes code maintainable?

Sir described students comparing outputs at their PG. Both programs can print the same result today. The harder test is whether another developer can understand and safely change them two years later.

| Quality | Meaning in an interview | Example |
|---|---|---|
| Correctness | Meets the stated requirements | Handles zero and boundary inputs |
| Readability | Another developer can follow the intent | `transferFunds` communicates more than `something` |
| Maintainability | A change has a predictable, limited impact | Pricing rules have focused tests |
| Loose coupling | Components depend on narrow contracts | Checkout takes a Payment interface |
| Scalability | Handles increasing workload within agreed limits | Avoid loading unrelated records |
| Security | Protects data and operations against unauthorised use | Check permission before a transfer |

### Sir’s changing-rate example

Sir imagined a sudden evening announcement changing a rate from 18% to 8%.

He also mentioned 14% as another possibility.

Across 20 products and five environments, that can mean 100 deployment combinations.

Dev, QA, system integration testing, user acceptance testing and production may share a codebase.

They need not be 100 separate repositories.

### 🧪 Lab 4 · Put a changeable rate outside the calculation

These percentages are fictional practice inputs. The method calculates only the added amount.

```java
import java.math.*;
class ConfiguredRate {
    static BigDecimal extra(BigDecimal base, BigDecimal rate) {
        return base.multiply(rate).movePointLeft(2)
                   .setScale(2, RoundingMode.HALF_UP);
    }
    public static void main(String[] args) {
        String configured = System.getProperty("demo.rate", "18");
        BigDecimal rate = new BigDecimal(configured);
        System.out.println(extra(new BigDecimal("1000"), rate));
    }
}
```

**Output**

```text
180.00
```

The demo reads a JVM property with an illustrative fallback.

Multiplication followed by moving the decimal point two places converts the percentage.

Run `java -Ddemo.rate=8 src/ConfiguredRate.java` to get `80.00` without changing the method.

**Added production detail** — Validate settings, record who changed them, account for effective dates and cached values, and test rollback.

Sir’s database example illustrates centralising a change. A real release still needs validation.

Sir also suggested mentioning asynchronous messaging such as Kafka when some work can happen later.

For example, an order confirmation email can be queued after the order is saved.

Explain how retries and duplicate events will be handled.

Introduce a queue only when the requirement supports it.

## 🚨 8. Main case study • Customer unable to place an order

Students proposed logs, thread dumps, checking the product and identifying the API.

Sir wanted a clearer problem statement first.

He compared premature advice to confidently directing someone toward JP Nagar when you do not know the route.

**P1 incident** usually means a high-priority incident requiring urgent coordination.

The exact classification depends on the organisation. **Intermittent** means the symptom appears and disappears. **Latency** is the time a request takes. **Throughput** is the amount of work completed per unit of time.

### Questions to ask aloud

1. Does checkout fail outright, take too long or finish without confirmation?
2. Can customers still sign up and search for products?
3. Does this affect one customer, a region or everyone?
4. Does it happen continuously or during a particular interval? Which time zone?
5. What do affected requests share? Compare one item with a cart containing twenty products with many attributes.
6. When did it begin? What do the same time windows on previous days show?

```mermaid
flowchart TD
    A["Order complaint"] --> B{"What is the symptom?"}
    B -->|Error| C["Capture failing step and error"]
    B -->|Delay| D["Compare request durations"]
    B -->|Missing confirmation| E["Check order state before retry"]
    C --> F["Identify affected users and time window"]
    D --> F
    E --> F
    F --> G{"Repeats at noon?"}
    G -->|Yes| H["Check jobs and deployment history"]
    G -->|No| I["Compare affected and healthy requests"]
    style F fill:#bfdbfe,color:#111
    style H fill:#fde68a,color:#111
```

### Sir’s investigation, step by step

| Observation | Next decision |
|---|---|
| Support says nothing works | Check registration and search. Narrow the symptom to order placement. |
| An order works at 2 pm | Inspect the reported interval. A healthy request later does not disprove an earlier incident. |
| Orders slowed from noon to 12:05 | Compare yesterday and the previous 10–15 days. |
| Similar spikes appear daily | Check recurring jobs, backups, traffic patterns and recent changes. |
| November 30 was healthy and December 1 was slow | Review deployment history at that boundary. |
| A new report reads order data at noon | Inspect database load, SQL duration, memory usage and traces during the overlap. |
| In Sir’s hypothetical test, moving the report to 4 pm moves the spike | The report becomes a stronger suspect. Validate the cause before closing the issue. |
| Customers still need relief | Temporarily move the report to a verified quieter period. Sir suggested midnight. |
| The report team investigates | Optimise the query or processing, retest and compare the same window again. |

**Added operational guidance** — During a serious incident, coordinate response and mitigation while collecting evidence.

Reproduce expensive jobs in a controlled environment.

Avoid deliberately causing another customer impact.

Moving the job changes when pressure occurs. A permanent fix should reduce or isolate the work.

### 🧪 Lab 5 · Read a small monitoring sample

The numbers below are invented. They represent the class timeline, not production measurements.

```java
import java.util.*;
class OrderLatency {
    record Sample(String day, int noonMs, int afternoonMs) {}
    public static void main(String[] args) {
        var samples = List.of(new Sample("Nov 30", 180, 170),
                              new Sample("Dec 01", 1800, 190),
                              new Sample("Dec 02", 2100, 185),
                              new Sample("Dec 03", 1950, 180));
        for (Sample s : samples) {
            double ratio = (double) s.noonMs() / s.afternoonMs();
            if (ratio >= 3)
                System.out.printf(Locale.ROOT, "%s noon %.1fx%n", s.day(), ratio);
        }
    }
}
```

**Output**

```text
Dec 01 noon 9.5x
Dec 02 noon 11.4x
Dec 03 noon 10.8x
```

The record pairs two measurements from the same day.

Casting before division preserves fractions.

The illustrative three-times rule flags a repeated noon slowdown beginning December 1.

It cannot identify a specific SQL query.

That needs additional evidence.

**Example update to a manager** — “Checkout latency rises for about five minutes at noon. Registration and search appear healthy. The pattern began on December 1, when a new order report was introduced. We are checking whether that job competes with checkout for database resources. We’ll compare the next run with the baseline after mitigation.”

**Tools mentioned in class**

- A **thread dump** captures thread states and stacks. Use it when evidence points to blocked or waiting workers.
- A **heap dump** captures heap objects and references. It can help investigate retained memory.
- **Connection pooling** reuses a limited set of connections. Check wait times and usage before changing pool size.
- A **workaround** reduces immediate impact. A **root-cause fix** addresses the mechanism that produced the problem.

Sir encouraged students to write down keywords from scenario discussions and bring real interview questions to class. He joked that he could hardly visit every PG to listen to interviews himself.

## 🌱 9. Closing discussion • Does placement depend on luck?

A student asked about two strong candidates competing for one seat.

Sir described two finalists.

One received an offer.

The other was rejected and, according to Sir, received a ₹32 LPA offer elsewhere a week later.

His point was that a rejection can look different once more opportunities appear.

The salary is an anecdote, not a benchmark.

He joked about waking up in a PG and finding an offer, or unexpectedly meeting a founder and receiving funding.

He also recognised that an employer might suddenly need a replacement if another candidate withdrew.

Those circumstances are outside your control.

Preparation, applications and review of mistakes are actions you can repeat.

The group closed with a comment about healthy competition and a brief exchange about fate. The available captions end during a placement-related remark, so no further outcome can be confirmed.

## ✅ Five lines to keep for revision

1. Listen for the exact request. A difference, a benefit and a definition need different openings.
2. Clarify the identity field, sort order and access pattern before choosing a collection.
3. Explain polymorphism with a new payment option and identify the code that stays unchanged.
4. For incidents, establish the symptom, scope and timeline before choosing a diagnostic tool.
5. Every weekend, practise one answer and one program without hints, then correct the first mistake.

---

[← Previous](58-TreeSet-Comparable-and-Sorting-Day-59.md) · [Class index](README.md) · [Next →](60-HashMap-Day-61.md)
