<a id="lesson-20"></a>

## 20 - Git Introduction and Basic Commands - Day 21

[← Previous](19-While-Do-While-and-Scanner-Day-20.md) · [Class index](README.md) · [Next →](21-Switch-Statement-Day-22.md)

**📖 What are Git and GitHub?**

Git records changes to files. GitHub hosts Git repositories online so people can work together.

A **repository** holds project history. A **commit** records a snapshot of changes you selected.

**💡 Example** — Use `git status` to check changes, `git add User.java` to select the file and `git commit -m "Validate user name"` to save the change locally.

# ☕ 20 - Kodewala  Git introduction and basic commands day 21

**Kodewala Java | Day 21** · Git and GitHub with Vivek Sir

**You saved `Student.java` in Eclipse. You can run it. Your teammate still sees yesterday’s code. Which step is missing?** By the end of this lesson, you’ll be able to check where the change lives, choose what goes into a commit, share the right branch and explain how a reviewer can approve it.

[Versions](#lesson-20-versions) · [Git and GitHub](#lesson-20-git) · [Student example](#lesson-20-student) · [Setup](#lesson-20-setup) · [Branches](#lesson-20-branches) · [Hands-on lab](#lesson-20-lab) · [Sharing](#lesson-20-sharing) · [Review](#lesson-20-review) · [Conflicts](#lesson-20-conflicts) · [Interview revision](#lesson-20-revision)

> **Source and scope** — These notes follow the uploaded Day 21 captions. They cover the spoken examples, repeated questions and class discussion. The recording has audio and screen-sharing interruptions. The code and diagrams reconstruct the discussion. Exact editor contents and the handout mentioned at the end were unavailable. **Extra** sections supply runnable practice. **Corrections** explain details that were simplified in class.

**How to use this README** — First follow the explanations.

Then run the numbered lab steps in one Git Bash window, starting inside a fresh empty folder.

The lab uses Java 21 and a local practice remote.

No GitHub account is needed for that part.

The separate GitHub section explains what changes when you use a hosted repository.

<a id="lesson-20-versions"></a>

## 🟦 1. What is a version?

At the start, the instructor was reminded to start recording.

After a brief display and HDMI discussion, Vivek Sir was asked to begin with a simpler question.

Before explaining *version control*, show what one *version* of a Java file looks like. A student asked for a larger editor font, and the class started with a small Java program.

**Version** — A particular state of a file or project at a point in its development. If a method returned a fixed value yesterday and accepts an argument today, those are two different states.

**Version control** — The practice of recording changes over time so people can compare states, trace decisions, recover earlier work and combine contributions.

**Version control system (VCS)** — Software that manages those recorded states and their relationships.

Git is a **distributed VCS**. A normal full clone has its own repository and history.

You can make local commits without an internet connection.

### Java example 1 — A method with a fixed return value

Sir introduced a simple class, a `main` method, an object and a method returning a fixed string. He used October 4th as the example value.

**V1 · DemoGitHub.java**

```java
class DemoGitHub {
    public static void main(String[] args) {
        DemoGitHub demo = new DemoGitHub();
        System.out.println(demo.m1());
    }

    String m1() {
        return "October 4th";
    }
}
```

Run `java DemoGitHub.java`. The output is

```text
October 4th
```

1. The JVM starts this example through `main`.
2. `new DemoGitHub()` creates an object. `demo` holds the reference.
3. `demo.m1()` calls an instance method with no arguments.
4. The method returns the same literal for every call. The caller prints it.

### Java example 2 — Aman changes the requirement

A second developer wants the caller to decide what text to return. Save this as the **next revision of the same file**. Keep one definition of `DemoGitHub` in the project at a time.

**V2 · DemoGitHub.java**

```java
class DemoGitHub {
    public static void main(String[] args) {
        DemoGitHub demo = new DemoGitHub();
        System.out.println(demo.m1("October 5th"));
        System.out.println(demo.m1("Batch starts today"));
    }

    String m1(String message) {
        return message;
    }
}
```

**Output**

```text
October 5th
Batch starts today
```

| Item | V1 | V2 |
|---|---|---|
| Method signature | `m1()` | `m1(String)` |
| Argument supplied | None | A String chosen by the caller |
| Return type | String | String |
| Behaviour | One fixed answer | Returns the supplied value |
| Impact on existing code | Old calls work | Calls using `m1()` must change unless the old overload is retained |

**Dry run** — The first call assigns `"October 5th"` to `message` for that invocation. Returning sends the value back to `println`. The second invocation receives a fresh parameter containing `"Batch starts today"`. It does not reuse the first value.

**What does Git record?** Saving V2 over V1 changes your working file. For Git to retain both as separate committed snapshots, commit V1 before replacing it, then commit V2. Calling a state “V1” in a classroom does not automatically create a Git tag or commit.

### Why copying folders becomes difficult

Imagine `Academy-final`, `Academy-final-new` and `Academy-final-latest` on three laptops.

One developer fixes a bug in an older copy while another adds a feature to a newer copy. A filename cannot tell you whether the newer folder contains the bug fix.

Git links each commit to its parent history so you can compare changes against their shared starting point.

## 👥 2. Three developers and one Kodewala Academy application

Vivek Sir used Jatin, Saurabh, Aman and Abhinav in different examples.

The important question was how several people can change the same application without manually copying every file between laptops.

| Example responsibility | Possible Java operation | What can go wrong during collaboration? |
|---|---|---|
| Count students in the August batch | `countStudents("August")` | Another developer changes the batch representation |
| Read the age of a student | `student.getAge()` | A constructor change leaves an old call invalid |
| Extend a student profile | Add experience or college details | Two branches edit the same constructor |
| Show a profile to a user | `viewProfile(student)` | The method now depends on fields absent in an older version |

**Student doubt — Do all developers have to write in the same class?** No.

One project may contain many classes and packages.

Two developers can edit different classes or separate parts of a single file.

Git can often combine independent changes.

Overlapping edits may need a person to decide the correct result.

**Merge conflict** — A situation in which Git cannot automatically reconcile competing changes.

Editing the same file alone does not guarantee a conflict.

Two edits can even merge cleanly at the text level and still break the Java build.

That is why teams test merged code.

<a id="lesson-20-git"></a>

## 🗂️ 3. Git, GitHub, local, remote and production

**Git** is the version control software. **GitHub** hosts Git repositories and supplies collaboration features including pull requests, review comments and access controls.

You can use Git on a laptop without GitHub.

You can also use Git with other hosting services.

| Term | Interview-ready definition | Classroom connection |
|---|---|---|
| Repository or repo | A store of Git objects, history and references | The Academy project’s recorded versions |
| Working tree | Files currently checked out for editing | The source opened in Eclipse |
| Local repository | Git data maintained on your machine, commonly inside `.git` | The history you can inspect offline |
| Remote | A named connection to another repository | Often the project on GitHub |
| `origin` | A conventional remote name created by a normal clone | A short name for a stored repository URL or path |
| Commit | A recorded snapshot with metadata and usually one or more parent links | A particular saved revision of the Academy project |
| Commit ID | An identifier Git uses to name a commit object | The abbreviated ID visible in `git log --oneline` |
| Default branch | The branch normally selected for a new clone | Often `main`, sometimes `master` or another name |
| Production | The environment serving real users | The Academy application students actually open |
| Deployment | Putting a built or prepared version into a running environment | Making the approved profile feature available |

### The diagram Sir returned to after the audio interruption

```mermaid
flowchart TD
    W["Working tree · Eclipse files"] -->|git add| S["Staging area · selected content"]
    S -->|git commit| L["Local repository · recorded snapshot"]
    L -->|git push| R["Remote branch · shared repository"]
    R -->|Review and merge| M["Main branch"]
    M -->|Build, test and deploy| P["Running application"]
    style W fill:#dbeafe,color:#1e3a8a
    style S fill:#fef3c7,color:#713f12
    style L fill:#dcfce7,color:#14532d
    style R fill:#f3e8ff,color:#581c87
```

**Correction — Is main the live server?** A branch identifies a line of development. A server runs an application. A team can automate deployment from main or deploy a particular release separately. A successful push alone proves neither that the change was merged nor that users can see it.

**Student analogy — Is GitHub like Google Drive?** The analogy helps with location. A photo on your phone and a copy stored online are different copies.

With Git there are more decisions.

You choose content, record snapshots, select a branch and share commits.

The remote has the revisions you actually sent.

**What if my laptop is lost?** A fresh clone can restore pushed history you can still access. A file saved only in Eclipse, an uncommitted staged edit or a local commit you never pushed may be missing.

Keep separate backups for important untracked files and data.

<a id="lesson-20-student"></a>

## 🎓 4. Academy profile demonstration

Sir described four Academy features.

Students could view a profile, edit a résumé, watch a class recording and attend a mock interview.

He focused on the profile because it gives a concrete reason for a Java class to change over time.

The profile might include **age**, **years of experience**, **college** and **percentage or CGPA**.

For the first revision he reduced the model to age alone. A student reminded him to update the constructor too.

| Java term | Meaning |
|---|---|
| Field | A variable belonging to a class or its instances |
| Constructor | Code used to initialize a newly created object |
| All-arguments constructor | A constructor receiving values for all the relevant instance fields |
| Getter | A method that returns the current value of a field |
| Setter | A method that updates a field and can validate the new value |
| Caller | The code that invokes a method or constructor |

### Java example 3 — V1, age only

Save as `ProfileDemo.java` and run `java ProfileDemo.java`. The two classes share a file here so you can run them immediately. Sir discussed keeping the driver and model in separate source files.

```java
class ProfileDemo {
    public static void main(String[] args) {
        Student student = new Student(26);
        System.out.println("Age = " + student.getAge());
        student.setAge(27);
        System.out.println("Updated age = " + student.getAge());
    }
}

class Student {
    private int age;

    Student(int age) {
        this.age = age;
    }

    int getAge() {
        return age;
    }

    void setAge(int age) {
        this.age = age;
    }
}
```

**Output**

```text
Age = 26
Updated age = 27
```

**Walkthrough** — The class example starts with a student aged 26.

The second print is an added setter demonstration.

The parameter `age` supplies the value. `this.age` is the field of the receiving object.

Both calls to `getAge()` read the same object, with a change between them.

```mermaid
flowchart LR
    A["main · student reference"] --> B["Student object in heap"]
    C["Constructor receives 26"] --> B
    D["setAge receives 27"] --> B
    B --> E["getAge returns current field"]
    style B fill:#dcfce7,color:#14532d
```

**Two kinds of change** — Calling `setAge(27)` changes memory in the running JVM.

Editing `Student.java` to add a field changes source code on disk.

Git tracks selected file content.

It does not automatically preserve the values in your running Java objects.

### Java example 4 — Extra follow-up revision with an expanded profile

Replace the preceding example in `ProfileDemo.java`. This revision illustrates what a reviewer would check when additional profile details are introduced.

```java
class ProfileDemo {
    public static void main(String[] args) {
        Student student = new Student(26, 2, "Example College", 8.4);
        System.out.println(viewProfile(student));
    }

    static String viewProfile(Student student) {
        return student.getCollege() + " | Age " + student.getAge()
            + " | Experience " + student.getExperience()
            + " | CGPA " + student.getCgpa();
    }
}

class Student {
    private final int age;
    private final int experience;
    private final String college;
    private final double cgpa;

    Student(int age, int experience, String college, double cgpa) {
        this.age = age;
        this.experience = experience;
        this.college = college;
        this.cgpa = cgpa;
    }

    int getAge() { return age; }
    int getExperience() { return experience; }
    String getCollege() { return college; }
    double getCgpa() { return cgpa; }
}
```

**Output**

```text
Example College | Age 26 | Experience 2 | CGPA 8.4
```

**Code review walkthrough**

1. The driver supplies four arguments in constructor order. Reversing age and experience would still compile because both are integers. A test must check the values.
2. The constructor assigns one field at a time. This extension uses `final` fields, so it deliberately drops the setter from V1.
3. `viewProfile` receives the Student reference. It reads four values through getters and returns display text.
4. Old uses of `new Student(26)` and `setAge` now need updates. Search callers and compile the project before approving the change.
5. A useful commit message would be `Show college, experience and CGPA in student profile`. The reader can understand the goal before opening the diff.

<a id="lesson-20-setup"></a>

## 🖥️ 5. GitHub account, repository visibility and Eclipse

Sir asked students to open GitHub, register if needed and create a repository with a recognizable name.

An example was `demo-github` with a description explaining that it was for learning Git. A student seeing the registration page for the first time asked how to proceed.

### Public or private?

| Setting | Who can read the repository? | Good use in this context |
|---|---|---|
| Public | Anyone can view the published content | Your own shareable practice project with a clear README |
| Private | People and teams granted access under the repository’s rules | Private coursework or a restricted team project |

**Student question — Why would a recruiter open my GitHub?** Sir connected it to the GitHub link on a résumé. A reviewer can inspect a project’s design, read your code and see what changed over time.

He used his profile and repository list to explain visibility. A private project is invisible to a recruiter who has no access.

**Extra clarification** — Public visibility does not automatically grant permission to push changes.

An open-source licence governs reuse.

Choose visibility deliberately.

Keep class recordings, private course materials, passwords, keys and personal records out of public practice repositories.

### Eclipse setup and terminology

Sir demonstrated the settings paths **Window → Preferences** on Windows and **Eclipse → Settings** on macOS.

Search for **Git** or **Team → Git**.

Menu wording varies by Eclipse release.

Apply the settings and check the repository associated with the project.

Students had time to try setup.

Some were learning Git for the first time.

The session paused several times for sound, network and screen-sharing problems.

Sir repeated the local-versus-remote explanation before moving on.

**Student doubt — Are these commands or Java code?** `git status` and `git add` are commands for a terminal.

They do not go into the Java editor.

Eclipse Git integration can perform similar actions graphically.

| Tool | Main purpose |
|---|---|
| Eclipse or IntelliJ | Edit, run and debug your Java project |
| Eclipse Git integration | Inspect and manage repositories from inside Eclipse |
| Git command-line program | Interpret commands beginning with `git` |
| Git Bash, PowerShell or terminal | Run commands in a chosen working directory |
| GitHub website | View hosted code, compare branches and review contributions |

### Why spend class time on Git?

Vivek Sir discussed applications that evolve over many years.

Teams change a product’s interface, backend, storage and deployment while continuing to serve users.

He used chat history, likes and comments surviving a sign-in as familiar examples of application behaviour.

**Correction** — A database or another application store normally preserves user data.

Git records project files such as the code that reads and writes that data.

These are different kinds of persistence.

Sir encouraged students to understand how parts of a system fit together. A backend developer may work with frontend engineers, AI features or deployment tools.

Git can track Java, Python, React, Go, configuration and documentation in the same project.

<a id="lesson-20-branches"></a>

## 🌿 6. Branches explained with the Channels example

**Branch** — A movable reference to a commit.

Creating a branch at an existing commit initially gives that commit another name.

New commits on the selected branch move its reference forward.

Git can share existing history between branches.

**HEAD** usually points to the local branch currently checked out. **Checkout** changes the active branch and updates working files to match it when safe. **Merge** integrates development histories.

Sir asked the class to imagine a messaging app before a Channels feature.

Treat this as a hypothetical design exercise.

Saurabh works on viewing channels, Aman on adding a channel and Abhinav on another part.

Existing users continue using the released version while developers build and test the feature.

```mermaid
gitGraph
    commit id: "Existing app"
    branch channels
    checkout channels
    commit id: "View channels"
    commit id: "Add channels"
    checkout main
    commit id: "Existing app fix"
    merge channels id: "Reviewed feature"
```

The diagram shows one shared feature branch. A larger team could use separate developer branches and integrate them into `channels` first.

Either approach needs coordination.

The graph describes commits.

Production rollout is a separate step.

| Name | Where it lives | What it represents |
|---|---|---|
| `main` | Local | A local line of development |
| `feature/profile` | Local | Your work on a change |
| `main` on the remote | Other repository | The branch shared by that repository |
| `origin/main` | Local | Your last known view of the remote main branch |
| Upstream branch | A configured relationship | The branch used by default for operations such as pulling |

**Student question — Is a branch created manually?** You can create one yourself with `git checkout -b feature/profile`.

The modern equivalent is `git switch -c feature/profile`.

Choose one command.

Running both for the same new name would try to create it twice.

**Who can change what?** Sir discussed project permissions in a large company.

Someone assigned to one client project need not have access to every repository. A branch name is not a privacy control.

If you push a branch to a shared repository, people with read access can usually inspect it.
<a id="lesson-20-lab"></a>

## 🧪 7. Hands-on lab — From an Eclipse folder to a first commit

**Extra guided practice** — This lab turns the terminal demonstration into a reproducible exercise.

It uses one Java file, as in the assignment Sir described.

Use **Git Bash** on Windows or a compatible Bash shell.

Begin in a fresh empty practice directory outside other Git projects.

Run the numbered Bash blocks in order in the same window.

The file creation commands write only the named practice files.

### Step 1 — Check the tools and current folder

```bash
git --version
java -version
pwd
mkdir academy
cd academy
```

`pwd` prints your working directory. `cd` means **change directory**. Sir emphasized moving into the folder containing the code before initializing it. If your Eclipse workspace holds ten unrelated projects, select the intended project folder.

**Windows doubt — Git is not recognized.** Install Git from [Git for Windows](https://git-scm.com/download/win) if it is missing. Reopen the terminal after installation. In Windows Command Prompt, `where git` helps locate the executable. In Git Bash use `command -v git`. If the command works in Git Bash only, check whether the other terminal can find the Git executable through PATH. Avoid replacing the whole PATH variable.

**PATH** is a list of directories the shell searches for programs. Eclipse’s built-in Git integration can work even when a separate terminal cannot locate the Git command.

### Step 2 — Initialize the repository and configure the author

Sir first tried a Git command in an ordinary directory. Git reported that it was not a repository. Initialization gives the folder its own local repository.

```bash
git init -b main
git config user.name "Practice Student"
git config user.email "student@example.com"
git config --get user.name
git config --get user.email
git status
git branch
git branch --show-current
```

**Read the results**

- `git init` initializes repository metadata under `.git`. The added `-b main` makes the starting name predictable across machines.
- The two configuration lines set the author identity for this repository only. Use an appropriate identity for your own projects. The example email is a placeholder.
- Sir showed `git config --global user.name "Your Name"` and `git config --global user.email "your-email"`. The global setting applies to your user account across repositories unless overridden. The lab keeps your global settings unchanged.
- **Configuration is not authentication.** Name and email label commits. Access to a hosted repository needs separate authentication and permission.
- `git status` reports a new repository with no commits yet.

**Why did `git branch` show nothing even after checkout?** Before the first commit, Git can know which branch name HEAD intends to use while the branch has no commit to point at.

This is called an **unborn branch**. `git branch --show-current` can print `main` while the ordinary list is empty.

The first commit creates the branch reference.

### Step 3 — Write a small Java file

The lab keeps this source file at the repository root. In Eclipse, the equivalent file may be under `src` and a package directory. Use the paths reported by `git status`.

```bash
cat > Academy.java <<'JAVA'
class Academy {
    public static void main(String[] args) {
        System.out.println("Kodewala Academy");
    }
}
JAVA
java Academy.java
git status --short
```

**Expected result**

```text
Kodewala Academy
?? Academy.java
```

The Java runtime can already run the file. The two question marks mean Git sees an **untracked file**. At this point nobody can get that source by cloning your remote.

### Step 4 — See what git add selects

Sir demonstrated `git add .` and saw more files than expected.

His project included Java class files, Eclipse settings and operating-system metadata.

We’ll make a disposable text file to reproduce the selection problem without committing it.

```bash
echo "Temporary practice output" > scratch.txt
git add .
git status --short
git diff --cached --name-only
```

**Expected short status** — The first column records staged changes. The second records unstaged changes.

```text
A  Academy.java
A  scratch.txt
```

**Staging area or index** — The proposed content of the next ordinary commit. `git add` copies the chosen file content into that proposal.

From the repository root, `git add .` stages changes under the current directory, including matching changes and deletions.

Ignored untracked files are normally skipped.

Sir used a cricket selection analogy.

Think of 50 available players, 18 shortlisted and 11 who play.

It helps explain choosing a subset. **Correction** — Git has no automatic second selection from 18 to 11.

If 18 changed files are staged, an ordinary commit records the staged snapshot.

Select the intended squad before committing.

### Step 5 — Keep the file on disk but leave it out of the first commit

```bash
git rm --cached -- scratch.txt
cat > .gitignore <<'EOF'
*.class
bin/
target/
.DS_Store
scratch.txt
EOF
git add .gitignore Academy.java
git status --short
git diff --cached --name-only
```

The last command should list only `.gitignore` and `Academy.java`. The Java source is your one application file. The ignore file records the practice project’s exclusion rules.

| File or folder | Purpose | Typical decision |
|---|---|---|
| `DemoGitHub.java` and `Student.java` | Source files written by developers | Track them |
| `*.class` | Compiled Java bytecode | Usually generated by the build |
| `bin/` and `target/` | Common generated output directories | Ignore when used for generated files |
| `.DS_Store` | macOS folder metadata | Usually ignore |
| `.project`, `.classpath`, `.settings/` | Eclipse project settings | Follow team policy. Some shared settings are useful. |
| `.gitignore` | Patterns for intentionally untracked files | Usually track it |

**Important distinction** — `git rm --cached` removes a path from the index and leaves its working file.

Plain `git rm` also removes the working file.

After a first commit exists, `git restore --staged -- file.java` is the usual way to undo staging while keeping edits.

Ignore rules alone do not remove a file Git already tracks.

### Step 6 — Commit locally

```bash
git commit -m "Add Academy greeting and ignore generated files"
git branch
git status --short
git log --oneline -1
```

**What changes internally?** Git records a snapshot from the index, attaches author information and a message, and advances the current branch. The initial commit has no parent. `-m` supplies the message. The branch list now displays `* main`. A blank short status means Git sees no reportable changes in this working tree. You still have no remote configured.

**Good message** — `Show student age on profile` explains one change. A message such as `final changes done` gives the next reader very little information.

### Step 7 — Prove the difference between saved and staged

The following example deliberately edits a file **after** staging it. This is a common reason a teammate receives an older revision.

```bash
git checkout -b feature/profile
echo "// Profile includes age" >> Academy.java
git add Academy.java
echo "// Profile includes college" >> Academy.java
git status --short
git diff --cached
git diff
```

The status line is `MM Academy.java`. Compare the two diffs.

| Location | Contents beyond the original program |
|---|---|
| Last commit, HEAD | No added comment |
| Index | Age comment |
| Working tree | Age comment and college comment |
| `git diff --cached` | Shows the age line relative to HEAD |
| `git diff` | Shows the college line relative to the index |

**Predict the next commit** — If you committed immediately, it would contain only the age comment. The lab includes both by staging again.

```bash
git add Academy.java
git diff --cached --stat
git commit -m "Document age and college profile fields"
git branch
git log --oneline --decorate -2
```

The feature branch now points to a second commit.

Local main still points to the first.

The asterisk marks the checked-out branch.

The comments are deliberately simple so you can see the Git behaviour without changing program output.

<a id="lesson-20-sharing"></a>

## 🔄 8. Push, clone, fetch and pull

| Command | Direction or effect | Does it change the current working files? |
|---|---|---|
| `git add` | Working content → index | Normally no |
| `git commit` | Index → local history | Normally no |
| `git push` | Local commits → remote branch | Normally no |
| `git clone` | Existing repository → new local copy | Creates a working directory by default |
| `git fetch` | Remote updates → local knowledge of remote branches | Leaves the current working tree alone |
| `git pull` | Fetch and integrate into the current branch | Can change files or need conflict resolution |
| `git merge` | Integrate a selected development history into the current branch | Can change files |

**Student question — Can I modify a project without pushing?** Yes.

Your local edits and commits can remain on your machine.

Sharing them through a remote needs an appropriate push and permission. A push sends committed history for the selected branch.

It does not send arbitrary uncommitted edits.

### Step 8 — Create a practice remote on the same computer

**Extra lab setup** — A remote can be another repository on disk.

The following bare repository stores Git history without a normal editable checkout.

This lets you practise collaboration without signing in or publishing anything.

It is on the same device and offers no protection against losing that device.

```bash
git init --bare -b main ../academy-remote.git
git remote add origin ../academy-remote.git
git remote -v
git push -u origin main
git push -u origin feature/profile
git branch -vv
```

1. `../` refers to the parent folder. The practice remote sits beside the project.
2. `git remote add` saves a connection under the name `origin`. It sends no commits.
3. The first push explicitly names `main` even though the feature branch is currently checked out.
4. The second publishes `feature/profile` separately. The feature has not merged into main.
5. `-u` sets an upstream relationship for each branch. `git branch -vv` shows tracking details.

**The missing-upstream message from class** — A newly created local branch may have no default destination.

Check `git remote -v` and `git branch --show-current`.

For this feature, `git push -u origin feature/profile` specifies where it should go.

Setting an upstream does not create permission to write to someone else’s repository.

### Step 9 — Clone as a teammate

Sir demonstrated copying a repository’s HTTPS URL and cloning a project called Kudos. We will use the practice path instead of a private URL.

```bash
cd ..
git clone academy-remote.git teammate
cd teammate
git config user.name "Practice Reviewer"
git config user.email "reviewer@example.com"
git branch -a
git status
java Academy.java
```

**Clone** creates a local repository based on an existing one.

This normal clone checks out the remote’s default branch, main.

The other shared branch is visible as `remotes/origin/feature/profile`.

You can inspect its committed file with `git show origin/feature/profile:Academy.java`.

**Why not run init after clone?** Clone already set up the repository and origin. Use init for a folder that needs its own new history. Use clone to start from an existing repository.

### Step 10 — Integrate a reviewed change and bring it back

This laboratory shortcut simulates an approved change using Git alone. A hosted team may need a pull request before updating main.

```bash
git merge --ff-only origin/feature/profile
java Academy.java
git push origin main
cd ../academy
git switch main
git fetch origin
git log --oneline main..origin/main
git pull --ff-only origin main
git status
```

**Fast-forward** means the receiving branch can advance directly to a descendant commit.

No separate merge commit is necessary.

The option `--ff-only` stops when histories have diverged, giving you a chance to inspect.

### Dry run — Where is the feature commit?

Let **A** mean the initial greeting and **B** mean the profile comments. The letters stand in for the commit IDs Git prints on your computer.

| Moment | Original local main | Original feature | Remote main | Teammate main |
|---|---|---|---|---|
| First commit | A | — | — | — |
| Feature commit | A | B | — | — |
| Both branches pushed | A | B | A | — |
| Teammate clones | A | B | A | A |
| Teammate merges locally | A | B | A | B |
| Teammate pushes main | A | B | B | B |
| Original developer fetches | A | B | B | B |
| Original developer pulls | B | B | B | B |

**Why fetch before pull in this exercise?** Fetch gives you a chance to inspect incoming work.

Here `main..origin/main` shows B before integration.

Pull also fetches, so you can omit the separate fetch when you need no preview.

<a id="lesson-20-review"></a>

## 🐙 9. The equivalent GitHub workflow

**Separate reference for a hosted project** — The completed lab already has an origin. Use the following paths for a different real project. Do not repeat `remote add origin` inside the completed lab.

### Starting point A — An existing Eclipse project and a new empty GitHub repository

1. In GitHub, create a repository such as `demo-github` with the intended visibility. For this route, leave the hosted repository empty so there is only one starting history.
2. In the project’s root folder, initialize Git if necessary. Stage the intended files, inspect the diff and make your first commit.
3. Copy the HTTPS URL of the repository you control. Substitute your actual URL for the example owner and repository below.
4. Check your branch name. These commands assume it is `main` and you have decided to share the commit.

```shell
git remote -v
git remote add origin https://github.com/OWNER/REPOSITORY.git
git push -u origin main
```

### Starting point B — The team already has a repository

```shell
git clone https://github.com/OWNER/REPOSITORY.git
cd REPOSITORY
git switch -c feature/student-age
```

Edit and save the file. Use the path shown by `git status`. This example assumes the student class is under `src/details`.

```shell
git status
git add src/details/Student.java
git diff --cached
git commit -m "Expose student age in profile"
git push -u origin feature/student-age
```

**If the repository already contains a README or another commit**, cloning first and copying your intended project files into that checkout is often the simplest beginner workflow.

Do not overwrite existing files without checking them.

### Student doubt — Can anyone change an open-source project?

Sir showed Kubernetes as an example of a large public project and briefly described orchestration as managing deployed applications.

The class question was what happens if someone submits faulty code.

Read access, permission to push and authority to merge are different capabilities.

**Fork** means a hosted copy associated with another repository. A contributor without direct write access can typically fork a public project, push to a branch on their own fork and propose changes to the original project.

**Pull request (PR)** means a proposal to integrate one branch into another.

It normally includes a description, differences, discussion and review status. A PR is a hosting-platform workflow.

The terminal command `git pull` updates a local branch.

| PR field | Meaning | Class example |
|---|---|---|
| Base | Destination receiving the change | `main` or a shared Channels branch |
| Compare or head | Source containing the work | `feature/student-age` |
| Reviewer | Person checking correctness and maintainability | Teammate or project lead |
| Checks | Automated build, tests or other validations | Compile Java and test the profile |

### Example review cycle

```mermaid
flowchart TD
    A["Push feature branch"] --> B["Open PR against intended base"]
    B --> C{"Tests and review pass?"}
    C -->|Changes requested| D["Fix code and commit on same branch"]
    D --> E["Push updates"]
    E --> C
    C -->|Approved| F["Merge under repository rules"]
    F --> G["Release or deployment process"]
    style C fill:#fef3c7,color:#713f12
    style F fill:#dcfce7,color:#14532d
```

Sir used Salman’s Academy change and the Channels example to discuss project owners, review comments, testing, bugs, performance and scalability. A team may combine several small PRs into a feature branch before asking for a final review against main.

He also discussed the user impact of a broken social-media feature and why services care about reliability.

**Extra review example** — The updated student constructor accepts four fields. A reviewer finds another class still calling `new Student(26)`.

The author updates that caller, reruns the tests and pushes the fix to the same source branch.

The open PR reflects that new commit.

Review requirements depend on the repository’s settings.

<a id="lesson-20-conflicts"></a>

## 🧩 10. Extra lab — Reproduce and resolve a conflict

Sir introduced the situation where two developers edit the same method.

These last steps turn it into a controlled exercise.

Continue in the **original academy folder on main** after Step 10.

This example creates local practice branches and touches only a new file named `profile.txt`.

### Step 11 — Two competing changes

```bash
git switch -c practice/base
echo "Profile shows age" > profile.txt
git add profile.txt
git commit -m "Define initial profile fields"
git switch -c practice/college
echo "Profile shows age and college" > profile.txt
git add profile.txt
git commit -m "Include college"
git switch practice/base
echo "Profile shows age and experience" > profile.txt
git add profile.txt
git commit -m "Include experience"
```

Both branches now have the original age line as their common starting point. The next command is **expected to report a conflict**. Run it separately and stay in the same folder.

```bash
git merge practice/college
```

### Step 12 — Inspect before editing

```bash
git status --short
cat profile.txt
```

Expected status is `UU profile.txt`, showing that both sides modified the path. The standard conflict markers look like this.

```text
<<<<<<< HEAD
Profile shows age and experience
=======
Profile shows age and college
>>>>>>> practice/college
```

- The upper section is the current branch, `practice/base`.
- The lower section comes from `practice/college`.
- Git cannot decide which fields the product needs. A developer must confirm the requirement.
- Here both additions belong in the profile. Keep age, experience and college on one line and remove the marker lines.

### Step 13 — Record the agreed result

```bash
echo "Profile shows age, experience and college" > profile.txt
git add profile.txt
git diff --cached
git commit -m "Combine college and experience in profile"
git status --short
git log --oneline --graph --decorate -6
git switch main
```

**What did staging do here?** It recorded the resolved content in the index.

The merge commit then connected the two histories.

The clean short status should print no changes.

Switching back to main removes the practice-only file from the current checkout because it belongs to the other branch.

Its committed version is still available on `practice/base`.

**Extra distinction** — A rejected push because a teammate updated the remote is a different event from a merge conflict.

Fetch the latest state, compare histories and integrate the relevant changes.

You may find that Git combines them automatically.

## 🧰 11. Common problems from the session

| Symptom | Likely reason | What to check first |
|---|---|---|
| Git command is unrecognized | Git is unavailable in that terminal | Reopen the shell and check `git --version` and PATH |
| “Not a git repository” | Wrong directory or new folder | Check `pwd` and the project root before initializing |
| Checkout succeeded but branch list is blank | No first commit yet | `git status` and `git branch --show-current` |
| Unexpected Eclipse files are staged | Broad `git add .` | `git diff --cached --name-only` and the project’s ignore rules |
| A file appears in staged and unstaged sections | You edited it after staging | Compare `git diff` with `git diff --cached` |
| Commit asks who you are | Author identity missing | Check `user.name` and `user.email` |
| “Nothing to commit, working tree clean” | No reportable local file changes | Check the project directory, branch and recent commits |
| Clean working tree but GitHub looks old | Local commits may be ahead, or you are viewing a different branch | `git status -sb`, `git branch -vv` and the website branch selector |
| No upstream branch | New local branch has no tracking destination | Verify origin and branch before a first `push -u` |
| Origin already exists | A remote with that name is configured | Inspect `git remote -v` before making any change |
| File is public but pushing fails | Read visibility does not grant write permission | Check owner, account and collaboration permissions |
| One developer’s changes are missing | Work may be on another branch or still local | Compare the branch name and latest commit ID on both sides |

**Class detail** — During the final staging-area recap, Sir was in the Kudos repository and saw a clean working tree.

It is easy to show a file in one folder while the terminal points at another.

Run `git rev-parse --show-toplevel` to see the repository root.

### Eclipse or command prompt?

A student asked whether writing code in Eclipse meant opening a new command prompt every time.

Sir confirmed a graphical workflow is possible and recommended learning terminal commands because teams use Windows, macOS and Linux.

You can keep one terminal open in the project folder.

Git subcommands carry across platforms, while shell syntax and paths may differ.

| Action in a graphical Git tool | Command-line equivalent |
|---|---|
| Inspect changed files | `git status` |
| Compare unstaged changes | `git diff` |
| Stage the selected file | `git add path/to/file` |
| Review staged changes | `git diff --cached` |
| Commit with a message | `git commit -m "Describe the change"` |
| Inspect history | `git log --oneline --graph --decorate` |
| Share a tracked branch | `git push` |

Sir closed by saying he would pass a document to the instructor for circulation, invited questions and mentioned continuing in a later session.

Several concepts were repeated because some students were using Git for the first time.

<a id="lesson-20-revision"></a>

## 🎯 12. Interview questions and revision

| Interview question | Short answer |
|---|---|
| What is version control? | A system for recording, comparing and integrating changes over time. |
| Why is Git called distributed? | A normal full clone has its own repository and can record local history independently. |
| What does initialization create? | Local repository metadata. It creates neither a hosted project nor a first commit. |
| How does staging differ from committing? | Staging prepares selected content. Committing records that proposed snapshot in local history. |
| If I edit after staging, which version is committed? | The staged version unless I stage again or explicitly select different content. |
| Can I commit offline? | Yes. A network connection is needed to communicate with an online remote. |
| Does push merge my feature into main? | Pushing a feature branch updates that remote branch. Integrating it into main is a separate operation. |
| How is cloning different from downloading a ZIP? | A normal clone includes Git history and remote configuration. A source ZIP typically contains one exported state. |
| What is a remote-tracking branch? | A local reference representing Git’s last known state of a remote branch, such as `origin/main`. |
| When does fetch help? | When you want to inspect incoming changes before integrating them. |
| What does a clean working tree prove? | Git sees no pending reportable file changes. Your commits can still be ahead of the remote. |
| What is a pull request? | A proposal to review and integrate changes from one branch into another. |
| What is a merge conflict? | Git needs a human decision to reconcile competing changes. |
| What do you lose if the laptop fails before you push? | Work existing only on that machine may be lost unless separately backed up. |

### Class assignment — Share a single Java file

Sir used the example of submitting one Java file for Suresh Sir to review. Practise this in your own repository with a shareable example.

- [ ] Create a project and save a working Java class such as `DemoGitHub.java`.
- [ ] Run it before recording the first version. Check the output.
- [ ] Check the project root. Decide whether you need init or clone.
- [ ] Stage the intended source file. Inspect the staged file list for unexpected files.
- [ ] Commit with a message that explains the behaviour.
- [ ] In a practice branch, change the method to accept an argument. Update the caller.
- [ ] Run it again and inspect the difference between the revisions.
- [ ] If sharing through GitHub, check the repository visibility and push the correct branch. Verify its latest commit and source file from the intended reviewer’s perspective.

### Extra self-test — Predict before running

1. You save a file, stage it, edit it again and commit. Does the teammate get both edits after you push?
2. You make three local commits and see a clean working tree. How many of those commits are guaranteed to be on GitHub?
3. You fetch a teammate’s update while on main. Why might Eclipse still show the previous code?
4. Two developers edit different methods successfully. Can the final program still fail?

<details>
<summary><strong>Reveal answers</strong></summary>

1. Only the staged content goes into the ordinary commit. Stage the latest edit before committing if both belong together.
2. Zero are guaranteed by a clean status alone. Check the remote branch and compare histories.
3. Fetch updated your knowledge of the remote branch. Your checked-out branch still needs integration.
4. Yes. A caller and a method signature can become incompatible even when the textual merge succeeds. Compile and test.

</details>

**Final recall** — When a teammate cannot see your work, check the chain in order. Is the edit saved? Was the intended content staged? Is it in a commit? Did you push that commit to the right remote branch? Is the teammate inspecting that branch or an older checkout? Each question points to a specific command above.

**Previous class** — Day 20 · Java While and do while and Scanner Class

---

[← Previous](19-While-Do-While-and-Scanner-Day-20.md) · [Class index](README.md) · [Next →](21-Switch-Statement-Day-22.md)
