# User Input in Java

In almost every Java program, we need to accept input from the user. For example:

* Enter your name
* Enter your age
* Enter two numbers and calculate their sum

Java provides several ways to take input, but the most common and beginner-friendly approach is using the **`Scanner`** class.

---

# What is Scanner?

`Scanner` is a predefined Java class that allows us to read input from different sources like:

* Keyboard (System.in)
* Files
* Strings

For beginners, we'll use it to read input from the keyboard.

---

# Import Scanner

Before using `Scanner`, we need to import it.

```java
import java.util.Scanner;
```

---

# Create a Scanner Object

```java
Scanner sc = new Scanner(System.in);
```

### Explanation

* `Scanner` → Class name
* `sc` → Object name (can be anything)
* `new` → Creates a new object
* `System.in` → Standard input stream (keyboard)

---

# Complete Example

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");

        String name = sc.nextLine();

        System.out.println("Hello " + name);
    }
}
```

### Output

```
Enter your name: Suraj
Hello Suraj
```

---

# Reading Different Data Types

## Integer

```java
Scanner sc = new Scanner(System.in);

System.out.print("Enter your age: ");

int age = sc.nextInt();

System.out.println(age);
```

---

## Double

```java
double price = sc.nextDouble();
```

---

## Float

```java
float percentage = sc.nextFloat();
```

---

## Long

```java
long population = sc.nextLong();
```

---

## Boolean

```java
boolean isJavaFun = sc.nextBoolean();
```

Input:

```
true
```

or

```
false
```

---

## Character

Scanner doesn't have a `nextChar()` method.

Instead:

```java
char grade = sc.next().charAt(0);
```

### Explanation

```java
sc.next()
```

reads a word.

```java
charAt(0)
```

returns the first character.

Example:

```
Input:
A

Output:
A
```

---

# Reading a Single Word

```java
String city = sc.next();
```

Input

```
NewDelhi
```

Output

```
NewDelhi
```

---

# Reading an Entire Line

```java
String address = sc.nextLine();
```

Input

```
New Delhi India
```

Output

```
New Delhi India
```

Notice that spaces are also included.

---

# Difference Between `next()` and `nextLine()`

Suppose the input is:

```
Suraj Kumar
```

### Using `next()`

```java
String name = sc.next();
```

Output

```
Suraj
```

Only the first word is read.

---

### Using `nextLine()`

```java
String name = sc.nextLine();
```

Output

```
Suraj Kumar
```

The complete line is read.

---

# Taking Multiple Inputs

```java
Scanner sc = new Scanner(System.in);

System.out.print("Enter Name: ");
String name = sc.nextLine();

System.out.print("Enter Age: ");
int age = sc.nextInt();

System.out.print("Enter Height: ");
double height = sc.nextDouble();

System.out.println(name);
System.out.println(age);
System.out.println(height);
```

---

# Input Buffer Problem

A very common beginner mistake:

```java
Scanner sc = new Scanner(System.in);

int age = sc.nextInt();

String name = sc.nextLine();
```

Input

```
20
Suraj
```

Output

```
name = ""
```

The program skips the name.

---

## Why does this happen?

Methods like `nextInt()`, `nextDouble()`, and `next()` read only the value and leave the **newline character (`\n`)** in the input buffer.

When `nextLine()` is called immediately afterward, it reads that leftover newline instead of waiting for new input.

---

## Solution

Consume the leftover newline before calling `nextLine()`.

```java
Scanner sc = new Scanner(System.in);

int age = sc.nextInt();
sc.nextLine(); // Clears the newline

String name = sc.nextLine();

System.out.println(age);
System.out.println(name);
```

Now the program works correctly.

---

# Closing the Scanner

When you're done using the scanner, you can close it.

```java
sc.close();
```

For small beginner programs, it's okay if you forget this, but it's a good habit to close resources when you're finished.

---

# Quick Reference

| Method             | Reads       |
| ------------------ | ----------- |
| `next()`           | Single word |
| `nextLine()`       | Entire line |
| `nextInt()`        | Integer     |
| `nextDouble()`     | Double      |
| `nextFloat()`      | Float       |
| `nextLong()`       | Long        |
| `nextBoolean()`    | Boolean     |
| `next().charAt(0)` | Character   |

---

# Practice Questions

1. Take a user's name and print a welcome message.
2. Take two integers and print their sum.
3. Take a student's name and marks, then display both.
4. Take the length and width of a rectangle and calculate its area.
5. Take a character as input and print it.
6. Take a user's full address using `nextLine()` and display it.
7. Ask the user for their name, age, and city, then print a formatted profile.
8. Demonstrate the difference between `next()` and `nextLine()` by taking a full name as input.
