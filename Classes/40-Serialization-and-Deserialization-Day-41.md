<a id="lesson-40"></a>

## 40 - Serialization and Deserialization - Day 41

[← Previous](39-Interface-Types-and-Lambda-Introduction-Day-40.md) · [Class index](README.md) · [Next →](41-Cloning-Day-42.md)

**📖 What are serialization and deserialization?**

**Serialization** saves an object's state as bytes. **Deserialization** reads those bytes to rebuild an object.

With standard Java serialization, `transient` fields are skipped by default. A `serialVersionUID` helps Java check class compatibility.

**💡 Example** — Save a student's name and mark a temporary session value as transient. When read back, that value normally has its default value.

# ☕ Java Backend Developer Class Notes — Day 41: Serialization, Deserialization, `transient`, `serialVersionUID` & Cross-JVM Live Demo

> **📺 Lecture Source:** Serialization and Deserialization day 41
> **🎯 Phase 1 — Complete Chat Notes** *(Chronological coverage, zero timestamps, no invented lecture details.)*

---

## 🧭 1. Opening Banter, Timing Joke & Marker Interface Recap

### 😄 Casual Classroom Opening
* 👋 **Timing Confusion Joke:** A student asked: *"Sir, will tomorrow's class timing be the same or different?"*
  * The instructor made him read the WhatsApp announcement out loud—twice: *"Your session will start at 10:00 a.m. **today**."*
  * Instructor smiled: *"It says **today** only, right? Got your answer now!"*

### 🔄 Quick Recap: Marker Interface & Cloning (`Cloneable`)
* **Functional Interface & Lambda Recap:** Already covered; will be used heavily once **Stream API** starts.
* **Marker Interface Purpose:** Used to grant **JVM permission** to perform **critical activities** (`Cloneable`, `Serializable`) so other developers cannot blindly copy or leak your class's objects.
* **🧬 Cloning (`Object.clone()`):**
  * Creating an exact **Xerox / photocopy** of an existing object (`acc1.clone()`) **without calling the constructor again**.
  * *Mentioned for later:* **Shallow Cloning** vs. **Deep Cloning**.
  * **Default Behavior:** Java **blocks cloning by default** for security (`CloneNotSupportedException`).
  * **Granting Permission:** The owner of `Account` adds `implements Cloneable` → internally checked via **`instanceof`** → JVM allows `acc1.clone()` to succeed!

### 🙋 Student Doubt #1: If We Can Encrypt Data, Why Do We Need Serialization?
* **Student (from Odisha):** *"Sir, you said people can misuse data—can't we just **encrypt** the data? Then what is the need for serialization?"*
* **Instructor:** **Encryption** and **Serialization** solve completely different problems:
  * **Serialization** is the **transport/storage mechanism** that converts a Java object into a **byte stream** so it can leave the JVM (e.g., sending `"hello"` from here to Odisha, writing to a database, **Hibernate / Spring Data JPA**, or **Apache Kafka**).
  * **Encryption** is a **security layer applied on top of data** to hide its readable content. Even if you encrypt `"hello"`, you **still** need serialization to transmit or store the object!

---

## 📦 2. What Is Serialization & Deserialization?

### 📖 Professional Interview Definitions
> * **Serialization** turns the state of an object into bytes that you can save or send. For standard Java object serialization, a class normally implements `java.io.Serializable`.
> * **Deserialization** reads the saved bytes and rebuilds an object with the saved data.

### 🐟 Instructor's Real-World Analogy: Fish & Water
* An **Object** lives inside the **JVM Heap** just like a **fish lives in water**.
* Take a fish out of water → **it dies**.
* Take an object out of the JVM Heap → **it is no longer an object**—and you obviously cannot physically carry your laptop's Heap memory to your friend in Delhi or the US!
* **How WhatsApp / Distributed Systems Work:**
  1. On your device (Source JVM), your chat message `"Hi"` is a Java **Object** on the Heap.
  2. **Serialization** converts that object into a **byte stream** (a sequence of bytes, not human-readable).
  3. The byte stream travels over the **network** to your friend in the US.
  4. On your friend's device (Destination JVM), **Deserialization** converts the byte stream back into a Java **Object** on their Heap—and they see `"Hi"`!

### 💡 Instructor's Encouragement
> *"Only about **20%** of Core Java learners even realize Serialization exists, yet every distributed system—databases, Hibernate/JPA, Kafka—runs on Serialization! Don't give up in 2 minutes saying 'I don't understand'; stay with me until the full demo concludes!"*

---

## 🔄 3. End-to-End Serialization & Deserialization Flow Diagram

```mermaid
flowchart LR
    subgraph SourceJVM["💻 Source JVM (Sender Machine)"]
        Obj1["📦 Message Object on Heap<br/>messageId = 'MSG1'<br/>message = 'Hello'<br/>transient userId = 'U101'"]
        FOS["📝 FileOutputStream<br/>('message.ser')"]
        OOS["⚙️ ObjectOutputStream<br/>writeObject(message)"]
    end

    subgraph Wire["🌐 File System / Network / Kafka"]
        Bytes["🔢 message.ser<br/>(Binary Byte Stream)<br/>• messageId & message saved<br/>• transient userId SKIPPED<br/>• serialVersionUID = 1L"]
    end

    subgraph TargetJVM["💻 Destination JVM (Receiver Machine)"]
        FIS["📂 FileInputStream<br/>('message.ser')"]
        OIS["⚙️ ObjectInputStream<br/>readObject()"]
        Obj2["📦 Reconstructed Message Object<br/>messageId = 'MSG1'<br/>message = 'Hello'<br/>userId = null (Skipped!)"]
    end

    Obj1 -->|"Check: instanceof Serializable"| OOS
    OOS --> FOS
    FOS --> Bytes
    Bytes --> FIS
    FIS --> OIS
    OIS -->|"Check: serialVersionUID match<br/>+ Downcast (Message)"| Obj2

    style SourceJVM fill:#dae8fc,stroke:#6c8ebf,color:#000
    style Wire fill:#fff2cc,stroke:#d6b656,color:#000
    style TargetJVM fill:#d5e8d4,stroke:#82b366,color:#000
```

---

## 💻 4. Verifiable Java Implementation (Project 1: Serialization & Project 2: Deserialization)

> **📦 Package (Must match identically on Source & Destination):** `com.whatsapp.message`

### 1️⃣ The Serializable Model Class: `Message.java`
```java
package com.whatsapp.message;

import java.io.Serializable;

public class Message implements Serializable {

    // Unique version ID verified by JVM during Deserialization
    private static final long serialVersionUID = 1L;

    private String messageId;
    private String message;

    // Sensitive field: marked 'transient' -> SKIPPED during serialization!
    private transient String userId;

    public Message(String messageId, String message, String userId) {
        this.messageId = messageId;
        this.message = message;
        this.userId = userId;
    }

    public String getMessageId() { return messageId; }
    public void setMessageId(String messageId) { this.messageId = messageId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}
```
* **Line-by-Line Key Points:**
  * `implements Serializable`: Grants JVM permission to serialize `Message` objects. Without it, serialization throws **`java.io.NotSerializableException`**.
  * `private static final long serialVersionUID = 1L;`: Locks the class version ID so source and destination agree on the class structure.
  * `private transient String userId;`: Tells the JVM **not** to write `userId` into the byte stream.

---

### 2️⃣ Serialization Service: `MessageSerialization.java`
```java
package com.whatsapp.message;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class MessageSerialization {

    public void serializeMessage(Message message) throws IOException {
        // Step 1: Open connection to target file (.ser or .txt)
        FileOutputStream fos = new FileOutputStream("message.ser");

        // Step 2: Wrap with ObjectOutputStream to convert Object -> Byte Stream
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        // Step 3: Write the Message object into the file as bytes
        oos.writeObject(message);

        // Step 4: Always close the connections!
        oos.close();
        fos.close();

        System.out.println("Serialization completed successfully!");
    }
}
```
* **📞 Phone Call Analogy for Streams:** Just like calling a friend—first you **connect** (`new FileOutputStream`), then you **talk/write** (`writeObject`), and finally you **disconnect/close** (`close()`).
* **File Extension Note:** `.ser` stands for serialized file, though `.txt` or any extension works—the contents are a **binary byte stream**, not plain human-readable text.

---

### 3️⃣ Source Driver (Serializing the Object): `Driver.java`
```java
package com.whatsapp.message;

import java.io.IOException;

public class Driver {
    public static void main(String[] args) throws IOException {
        Message message = new Message("MSG1", "Hello from Source JVM!", "USER_999");

        MessageSerialization serializer = new MessageSerialization();
        serializer.serializeMessage(message);
    }
}
```
### 🖥️ Outputs During Live Experiments
* **❌ Attempt 1 (WITHOUT `implements Serializable`):**
  ```text
  Exception in thread "main" java.io.NotSerializableException: com.whatsapp.message.Message
  ```
* **✅ Attempt 2 (WITH `implements Serializable`):**
  ```text
  Serialization completed successfully!
  ```
  *(Refreshing the Eclipse project reveals **`message.ser`** containing non-human-readable binary byte stream data.)*

---

### 4️⃣ Destination Driver (Deserializing on Another Project / Machine): `Driver.java`
```java
package com.whatsapp.message;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Driver {
    public static void main(String[] args) throws IOException, ClassNotFoundException {

        // Step 1: Open input stream to the serialized byte stream file
        FileInputStream fis = new FileInputStream("message.ser");

        // Step 2: Wrap with ObjectInputStream to convert Byte Stream -> Object
        ObjectInputStream ois = new ObjectInputStream(fis);

        // Step 3: Read object & DOWNCAST generic Object -> Message!
        Message m = (Message) ois.readObject();

        // Step 4: Close connections
        ois.close();
        fis.close();

        // Step 5: Verify reconstructed data
        System.out.println("Message ID: " + m.getMessageId());
        System.out.println("Message Text: " + m.getMessage());
        System.out.println("User ID (transient): " + m.getUserId()); // prints null!
    }
}
```

### 🖥️ Verified Console Output
```text
Message ID: MSG1
Message Text: Hello from Source JVM!
User ID (transient): null
```

### 🔍 Dry Run & Why Downcasting Is Needed Here
1. **No `new Message(...)` anywhere in Deserialization!** The object is reconstructed directly from `message.ser` into the destination JVM's Heap.
2. **`ObjectInputStream.readObject()` returns `Object`:** Because Java's `readObject()` is generic (it could deserialize a `Message`, `User`, or `Employee`), you **must downcast** `(Message) ois.readObject()`—another daily real-world example of **Downcasting**!
3. **Live Troubleshooting Moments Shown in Class:**
   * **`FileNotFoundException`:** Occurred first when `message.ser` was in Project 1's folder instead of Project 2's root (fixed by providing the file path or copying `message.ser` into Project 2's root).
   * **`ClassNotFoundException`:** Occurred when the package name in Project 2 didn't match `com.whatsapp.message`! **Rule:** The exact package + class name must match between source and destination.

---

## 🔑 5. Two Interview-Critical Concepts: `transient` & `serialVersionUID`

### 1️⃣ The `transient` Keyword
* **Purpose:** Used on sensitive fields (like `userId`, `password`, `cvv`, `otp`) that you want to **skip during serialization**.
* **Behavior:** The JVM ignores `transient` fields when writing the byte stream. During deserialization, those fields receive their **default data-type values** (`null` for `String`/objects, `0` for `int`, `false` for `boolean`).

### 2️⃣ `serialVersionUID` & `InvalidClassException`
* **What Is It?** A `private static final long` version number verified by the JVM during **deserialization** to confirm that the class definition used to serialize the object matches the class definition on the receiving machine.
* **What Happens If You DON'T Hardcode It?**
  * The JVM automatically computes a random/hash-based `serialVersionUID` from the class structure.
  * If **anything** in `Message.java` changes later (even adding a field or method), the JVM generates a **different ID**.
  * During deserialization, the stream's UID and the local class's UID **mismatch**, crashing with **`java.io.InvalidClassException`**!
* **Best Practice:** Always explicitly declare `private static final long serialVersionUID = 1L;` (any `long` value is fine, as long as **source and destination match**).

### 🧠 Internal Verification Flow During Deserialization
```mermaid
flowchart TD
    Read["📂 ois.readObject() reads message.ser"]
    Pkg{"1. Does exact package & class<br/>(com.whatsapp.message.Message) exist?"}
    UID{"2. Does stream serialVersionUID<br/>== local serialVersionUID?"}
    OK["✅ Object reconstructed on Heap!<br/>• Normal fields restored<br/>• transient fields = default (null/0)"]
    Err1["❌ java.lang.ClassNotFoundException"]
    Err2["❌ java.io.InvalidClassException"]

    Read --> Pkg
    Pkg -->|No| Err1
    Pkg -->|Yes| UID
    UID -->|No| Err2
    UID -->|Yes| OK

    style Read fill:#dae8fc,stroke:#6c8ebf,color:#000
    style OK fill:#d5e8d4,stroke:#82b366,color:#000
    style Err1 fill:#f8cecc,stroke:#b85450,color:#000
    style Err2 fill:#f8cecc,stroke:#b85450,color:#000
```

---

## 🌐 6. Live Cross-Machine Network Experiment (Source Laptop → WhatsApp → Student's Laptop!)

* To prove that an object serialized in **one JVM** can come alive in a **completely different JVM**, the instructor ran a live experiment:
  1. *(Classroom chaos moment: Wi-Fi slowed down during screen share, so the instructor pleaded: "Guys, please disconnect your internet for 2 minutes, seriously!")*
  2. The instructor sent **`Message.java`** and **`message.ser`** over WhatsApp to a student sharing their Eclipse screen.
  3. The student created a fresh project, created package `com.whatsapp.message`, pasted `Message.java` into the package and `message.ser` into the project root, wrote `Driver.java` using `FileInputStream` + `ObjectInputStream`, and ran it.
  4. **Result:** The instructor's exact message printed on the student's laptop—proving end-to-end **JVM-to-JVM object transfer**!
* 💡 **Instructor's Career Tip:** *"This is why Core Java is more critical than Spring or Spring Boot!"*

---

## 🙋 7. Student Doubts & Bonus `@FunctionalInterface` + `Object` Method Experiment

* **Doubt #2:** *"What is a byte stream?"*
  * **Answer:** Simply a stream (sequence) of raw bytes—not human-readable, designed for machines/networks/files.
* **Doubt #3:** *"Are compile-time error and exception the same? Why did `NotSerializableException` happen with no compile error? Are `FileOutputStream`/`ObjectOutputStream` predefined?"*
  * **Answer:** Compile-time errors and exceptions are different—exceptions occur at **runtime** when unexpected state/flow occurs (full Exception Handling is our very next topic!). Yes, `FileOutputStream` and `ObjectOutputStream` are predefined classes in `java.io`.
* **Doubt #4:** *"Can we use a relative path instead of an absolute file path?"*
  * **Answer:** Yes! Placing `message.ser` in the project root lets you pass just `"message.ser"`.
* **Doubt #5 (Student misunderstood WhatsApp example):** *"Sir, in WhatsApp it's not coming..."*
  * **Instructor** *(gently reminding to listen patiently)*: *"We don't control WhatsApp's servers—we control our own Java system, and I'm about to send the `.ser` file over WhatsApp to a student's laptop to demonstrate!"*
* **Doubt #6:** *"Can `serialVersionUID` be any number?"*
  * **Answer:** Yes, any `long` value—as long as both source and destination have the exact same value.
* **Doubt #7 (End-of-Class Bonus — `@FunctionalInterface` with `Object.hashCode()`!):**
  * A student asked why adding `public abstract int hashCode();` to `@FunctionalInterface IAccount` (which already had `openAccount()`) still compiled!
  * **Live Proof:**
    ```java
    @FunctionalInterface
    public interface IAccount {
        void openAccount();           // The 1 real abstract method
        public abstract int hashCode(); // ✅ ALLOWED! Because it's a public method of java.lang.Object!
        // public abstract int hashCode1(); // ❌ COMPILE ERROR! Not an Object class method!
    }
    ```
  * **Why?** Every concrete class implementing `IAccount` already inherits `hashCode()`, `equals()`, and `toString()` from `java.lang.Object`, so declaring `Object`'s `public` methods inside a Functional Interface does **not** count toward the Single Abstract Method limit!

---

## 🛠️ 8. Technical Corrections & Additional Explanations

> 💡 **[Additional Explanation — Beyond Lecture]:** Three technical precisions to sharpen your Java Backend interview answers:

1. **Is `NotSerializableException` a `RuntimeException`?**
   * *In lecture:* While briefly distinguishing compile-time errors from exceptions, the instructor casually referred to `NotSerializableException` as a runtime exception (meaning "occurs at runtime").
   * *Correction:* Technically, `java.io.NotSerializableException` extends `ObjectStreamException` → **`IOException`**—so it is a **Checked Exception** (caught/declared via `throws IOException` on `oos.writeObject(...)`), *not* an unchecked `RuntimeException`! (It simply *triggers* at runtime when `writeObject()` inspects the object.)
2. **What About `static` Fields During Serialization?**
   * Just like `transient` fields, **`static` fields are NEVER serialized!** Why? Because serialization saves the **state of an individual object**, whereas `static` variables belong to the **class**, not the object.
3. **Use `try-with-resources` in Production (Java 7+):**
   * Instead of calling `oos.close(); fos.close();` manually (which can leak file handles if `writeObject()` throws an exception), always use **try-with-resources**:
     ```java
     try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("message.ser"))) {
         oos.writeObject(message);
     }
     ```
4. **Modern Production Alternative to Java Native Serialization:**
   * In modern Spring Boot microservices & Kafka, developers rarely use Java's built-in binary `ObjectOutputStream` for cross-service communication because it is **Java-only** and has known **deserialization security vulnerabilities**. Instead, they use **JSON (Jackson)**, **Protocol Buffers (Protobuf)**, or **Apache Avro**—all of which implement the exact same *concept* of Serialization & Deserialization!

---

## 📊 9. Comparison Tables

### ⚖️ Serialization vs. Deserialization
| Aspect | Serialization | Deserialization |
| :--- | :--- | :--- |
| **Direction** | Java Object (Heap) → **Byte Stream** | **Byte Stream** → Java Object (Heap) |
| **Streams Used** | `FileOutputStream` + `ObjectOutputStream` | `FileInputStream` + `ObjectInputStream` |
| **Key Method** | `oos.writeObject(obj)` | `(TargetType) ois.readObject()` |
| **Common Exceptions** | `NotSerializableException`, `IOException` | `ClassNotFoundException`, `InvalidClassException` |
| **Constructor Called?** | Already constructed before writing | **No** (reconstructed directly from bytes) |

### ⚖️ Normal Field vs. `transient` Field vs. `static` Field (During Serialization)
| Field Type | Serialized to Byte Stream? | Value After Deserialization |
| :--- | :--- | :--- |
| **Normal Instance Field** | ✅ Yes | Original saved value restored |
| **`transient` Field** | ❌ No (Skipped) | Default type value (`null`, `0`, `false`) |
| **`static` Field** | ❌ No (Belongs to class) | Current class-level static value in destination JVM |
| **`final transient` (compile-time constant)** | ✅ Yes *(inlined by compiler)* | Original constant value |

---

## 🌍 10. Real-World Java Backend Project Examples

> 💡 **[Additional Explanation — Beyond Lecture]:**

1. **Apache Kafka Producers & Consumers:** When a Spring Boot microservice publishes an `OrderCreatedEvent` to Kafka, Kafka's `Serializer` converts the Java object into bytes, and the consuming service's `Deserializer` reconstructs the event object.
2. **Redis Distributed Caching (`Spring Data Redis`):** Caching `UserSession` or `ProductDTO` objects in Redis needs serializing them into bytes (or JSON) and deserializing them on cache hits.
3. **Hibernate / JPA Entities & HTTP Session Replication:** In clustered web servers (Tomcat/JBoss), HTTP session objects must implement `Serializable` so sessions can be persisted to disk or replicated across server nodes without logging users out.

---

## 🎤 11. Java Backend Interview Questions & Professional Answers

**Q1. What is Serialization and Deserialization in Java, and why is it needed?**
> **Professional Answer:** **Serialization** converts a Java object's state into a byte stream so it can be persisted to disk, cached, stored in a database, or transmitted across a network to another JVM. **Deserialization** reconstructs the object from that byte stream back onto the Heap. It is essential because a live Java object only exists inside its originating JVM's Heap memory.

**Q2. What is `NotSerializableException` and when does it occur?**
> **Professional Answer:** `NotSerializableException` (a subclass of `IOException`) is thrown by `ObjectOutputStream.writeObject()` when you attempt to serialize an object whose class (or any non-transient reference field inside it) does not implement the `java.io.Serializable` marker interface.

**Q3. What is the `transient` keyword in Java?**
> **Professional Answer:** The `transient` modifier marks an instance field to be **excluded from serialization** (commonly used for sensitive data like passwords, tokens, or derived fields). When the object is deserialized, `transient` fields are initialized to their default values (`null`, `0`, `false`).

**Q4. What is `serialVersionUID`, and what happens if it mismatches during deserialization?**
> **Professional Answer:** `serialVersionUID` is a `private static final long` version identifier used by the JVM during deserialization to verify that the sender and receiver have compatible versions of the serialized class. If the stream's `serialVersionUID` does not match the local class's `serialVersionUID`, the JVM throws **`java.io.InvalidClassException`**. Hardcoding it prevents accidental breakage when minor class changes occur.

**Q5. Are `static` fields serialized in Java?**
> **Professional Answer:** No. Serialization captures an **object's state**, whereas `static` fields belong to the **class**, not any specific object instance.

**Q6. Can a `@FunctionalInterface` declare `Object` class methods like `hashCode()` or `equals()` as abstract methods?**
> **Professional Answer:** Yes. Under JLS §9.8, abstract methods that match the signature of a `public` method in `java.lang.Object` (`hashCode()`, `equals(Object)`, `toString()`) do **not** count toward the Single Abstract Method limit, because every implementing class inherits them automatically from `Object`.

---

## 🏋️ 12. Practice Problems (Without Solutions)

1. **Complete Serialization & Deserialization Lab:** Create a `UserAccount` class (`implements Serializable`, `serialVersionUID = 1L`) with `username`, `email`, and `transient String password`. Serialize it to `user.ser`, then in a second program deserialize `user.ser` and verify that `username` and `email` are restored while `password` is `null`.
2. **Triggering All 3 Key Exceptions:** Intentionally trigger and observe:
   * `NotSerializableException` (remove `implements Serializable`).
   * `InvalidClassException` (serialize with `serialVersionUID = 1L`, then change it to `2L` before deserializing).
   * `ClassNotFoundException` (move `UserAccount` to a different package before deserializing).
3. **`static` vs. `transient` Verification:** Add `static String bankName = "SBI";` to `UserAccount`. Serialize it, change `UserAccount.bankName = "HDFC";` before deserializing in another run, and observe what `bankName` prints after deserialization.
4. **Functional Interface + `Object` Methods Test:** Create `@FunctionalInterface interface IMessageFormatter { String format(String msg); }` and add `boolean equals(Object obj);` and `int hashCode();`. Verify it compiles and works with a Lambda Expression—then add `int hashCode1();` and observe the compiler error.

---

## ⚡ 13. Quick Revision Cheat Sheet

* 🐟 **Why Serialization?** Objects die outside the JVM Heap (like fish out of water) → convert to **byte stream** to save to file/DB/Kafka or send across JVMs.
* 🔑 **Serialization Flow:** `implements Serializable` → `FileOutputStream("message.ser")` → `ObjectOutputStream` → `oos.writeObject(obj)` → `close()`.
* 🔄 **Deserialization Flow:** `FileInputStream("message.ser")` → `ObjectInputStream` → `(Message) ois.readObject()` (Downcast!) → `close()`.
* 🚫 **`NotSerializableException`:** Thrown when class doesn't implement `Serializable` (no permission granted by class owner).
* 🙈 **`transient` Keyword:** Skips sensitive fields (e.g., `userId`, `password`) during serialization → becomes **`null` / `0` / `false`** after deserialization. (`static` fields are also never serialized!)
* 🆔 **`serialVersionUID`:** `private static final long serialVersionUID = 1L;` → must match between source & destination; mismatch throws **`InvalidClassException`**.
* 📦 **Package Rule:** Exact same package & class name must exist at destination. Otherwise **`ClassNotFoundException`**.
* 🔐 **Encryption ≠ Serialization:** Serialization = transport/storage format (object ↔ bytes); Encryption = security layer on top of data.
* ⚡ **Bonus `@FunctionalInterface` Rule:** Declaring `Object`'s `public` methods (`hashCode()`, `equals()`, `toString()`) does **NOT** violate the Single Abstract Method rule!

---

[← Previous](39-Interface-Types-and-Lambda-Introduction-Day-40.md) · [Class index](README.md) · [Next →](41-Cloning-Day-42.md)
