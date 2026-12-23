### **What is Git?**

**Git is a version control system used to track changes in your code and manage different versions of a project.**

For example, when you write code today and modify it tomorrow, Git keeps track of those changes so you can:

- See what changes you made.
- Go back to an older version of your code.
- Save different versions of your project.
- Work with other developers.

### **What is GitHub?**

**GitHub is an online platform where you can store, manage, and share your Git repositories.**

It allows you to:

- Store your code online.
- Share projects with others.
- Collaborate with developers.
- Showcase your projects to employers.

### **Simple difference**

| Git                               | GitHub                         |
| --------------------------------- | ------------------------------ |
| A tool installed on your computer | An online platform             |
| Tracks code changes               | Stores Git repositories online |
| Works locally                     | Works over the internet        |
| Helps manage versions             | Helps share and collaborate    |

**Real-life example:**

Imagine you're building a Django project.

- **Git** tracks changes you make to your Django code.
- **GitHub** stores your project online so you can access it from anywhere and share it with others.

> **Git = Tracks and manages code changes.**\
> **GitHub = Stores and shares your code online.**

The main difference between **Branching** and **Merging** in Git is:

| Feature         | Branching                                                      | Merging                                    |
| --------------- | -------------------------------------------------------------- | ------------------------------------------ |
| **Meaning**     | Creating a separate line of development                        | Combining changes from different branches  |
| **Purpose**     | Work on features independently without affecting the main code | Bring changes from one branch into another |
| **Git Command** | `git branch <branch-name>`                                     | `git merge <branch-name>`                  |
| **When used**   | Before starting new feature development                        | After completing work on a branch          |
| **Example**     | Create a `login` branch                                        | Merge `login` branch into `main`           |

### **Simple Example**

Imagine you have a project:

```
main
```

### **1. Branching**

You create a new branch to work on a login feature:

```
git branch login
```

Now you have two branches:

```
main
  |
  |------ login
```

You can work on the `login` branch without affecting the `main` branch.

### **2. Merging**

After completing the login feature, you want to add those changes to `main`.

First, switch to `main`:

```
git checkout main
```

Then merge the `login` branch:

```
git merge login
```

Now the changes from `login` are combined into `main`.

### **Remember this**

> **Branching = Create a separate path for development.**\
> **Merging = Combine changes from separate paths.**

Branching separates the work; merging brings the work together.

How to do that ? 
Got it! You want to understand **branch merging practically**, starting from creating branches, writing different programs, committing them and finally merging both branches.

Let's do one complete practical example.

# **Practical Git Branch Merging**

**Scenario:** We will create two branches and write two different Java programs.

**Starting point**

main

Original branch

first

**Program 1:** Addition.java

second

**Program 2:** Subtraction.java

**Final result:** Both programs available in `main`.

## **Step 1. Create your first branch**

Initially, you are in the `main` branch.

```
git branch first
```

Switch to it:

```
git checkout first
```

## **Step 2. Write your first program**

Create a Java file named `Addition.java`.

```
public class Addition {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println(a + b);
    }
}
```

Save the file.

## **Step 3. Add and commit your first program**

```
git add .
git commit -m "Added addition program"
```

Push your first branch:

```
git push -u origin first
```

Your first branch now contains `Addition.java`.

## **Step 4. Create your second branch**

Switch back to `main`:

```
git checkout main
```

Create another branch:

```
git branch second
```

Switch to the second branch:

```
git checkout second
```

## **Step 5. Write your second program**

Create another Java file named `Subtraction.java`.

```
public class Subtraction {
    public static void main(String[] args) {
        int a = 30;
        int b = 10;

        System.out.println(a - b);
    }
}
```

Save the file.

## **Step 6. Add and commit your second program**

```
git add .
git commit -m "Added subtraction program"
```

Push your second branch:

```
git push -u origin second
```

Now you have two separate branches containing different programs.

## **Step 7. Merge both branches into main**

First, switch to the destination branch:

```
git checkout main
```

Merge the first branch:

```
git merge first
```

Now merge the second branch:

```
git merge second
```

## **Step 8. Push the merged changes to GitHub**

```
git push origin main
```

## **Step 9. Verify the final result**

```
git branch
git log --oneline --graph --all
git status
```

Your `main` branch should now contain both programs:

**Java**

Addition.java

Subtraction.java

Both programs merged into main

**The main concept to remember:**

- `first` → Created Addition program.
- `second` → Created Subtraction program.
- `main` → Received both programs through merging.

This is a practical example of merging two branches in Git.
