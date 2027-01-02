# Methods in Java

Methods are one of the most important concepts in Java. They help us organize our code, avoid repetition, and make programs easier to read and maintain.

---

# What is a Method?

A **method** is a block of code that performs a specific task.

Instead of writing the same code multiple times, we can write it once inside a method and call it whenever we need it.

For example:

* Calculate the sum of two numbers
* Print a welcome message
* Find the maximum number
* Check whether a number is even or odd

---

# Why Do We Need Methods?

Without methods, we might repeat the same code many times.

### Without Methods

```java
public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Java");
        System.out.println("Welcome to Java");
        System.out.println("Welcome to Java");

    }
}
```

---

### With Methods

```java
public class Main {

    static void welcome() {
        System.out.println("Welcome to Java");
    }

    public static void main(String[] args) {

        welcome();
        welcome();
        welcome();

    }
}
```

The code becomes:

* Easier to read
* Easier to maintain
* Reusable

---

# Syntax of a Method

```java
accessModifier static returnType methodName(parameters) {

    // Method Body

}
```

Example

```java
public static void greet() {
    System.out.println("Hello Java");
}
```

---

# Parts of a Method

```java
public static int add(int a, int b) {
    return a + b;
}
```

| Part             | Description     |
| ---------------- | --------------- |
| `public`         | Access Modifier |
| `static`         | Static Keyword  |
| `int`            | Return Type     |
| `add`            | Method Name     |
| `(int a, int b)` | Parameters      |
| `return`         | Returns a value |

---

# Creating Your First Method

```java
public class Main {

    static void sayHello() {
        System.out.println("Hello Students");
    }

    public static void main(String[] args) {

        sayHello();

    }
}
```

Output

```
Hello Students
```

---

# Calling a Method

A method does not execute automatically.

We must call it.

```java
sayHello();
```

Calling it multiple times

```java
sayHello();
sayHello();
sayHello();
```

Output

```
Hello Students
Hello Students
Hello Students
```

---

# Methods with Parameters

Sometimes a method needs some information.

This information is called a **parameter**.

Example

```java
public class Main {

    static void greet(String name) {
        System.out.println("Hello " + name);
    }

    public static void main(String[] args) {

        greet("Suraj");
        greet("Rahul");
        greet("Aman");

    }
}
```

Output

```
Hello Suraj
Hello Rahul
Hello Aman
```

---

# Multiple Parameters

```java
public class Main {

    static void student(String name, int age) {

        System.out.println(name);
        System.out.println(age);

    }

    public static void main(String[] args) {

        student("Suraj", 22);

    }
}
```

Output

```
Suraj
22
```

---

# Arguments vs Parameters

Students often confuse these two terms.

### Parameter

A parameter is a variable declared in the method definition.

```java
static void greet(String name)
```

`name` is the parameter.

---

### Argument

An argument is the actual value passed to the method.

```java
greet("Suraj");
```

`"Suraj"` is the argument.

---

# Return Type

A method can return a value.

If a method returns a value, we use the `return` keyword.

Example

```java
public class Main {

    static int add(int a, int b) {

        return a + b;

    }

    public static void main(String[] args) {

        int result = add(10, 20);

        System.out.println(result);

    }
}
```

Output

```
30
```

---

# Returning Different Data Types

### Returning a String

```java
static String getName() {
    return "Suraj";
}
```

---

### Returning a Double

```java
static double getPI() {
    return 3.14;
}
```

---

### Returning a Boolean

```java
static boolean isAdult(int age) {
    return age >= 18;
}
```

---

# The `void` Keyword

Some methods don't return anything.

For such methods, we use `void`.

Example

```java
static void welcome() {
    System.out.println("Welcome");
}
```

Since nothing is returned, we don't use the `return` statement.

---

# Difference Between `void` and `return`

### `void`

```java
static void printName() {
    System.out.println("Suraj");
}
```

Used only for performing a task.

---

### Returning a Value

```java
static String getName() {
    return "Suraj";
}
```

Returns data back to the caller.

---

# Method Overloading

Java allows multiple methods with the same name if their parameter lists are different.

This is called **Method Overloading**.

Example

```java
public class Main {

    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        System.out.println(add(5, 10));

        System.out.println(add(5, 10, 15));

    }
}
```

Output

```
15
30
```

---

# Another Example of Overloading

```java
static void greet() {
    System.out.println("Hello");
}

static void greet(String name) {
    System.out.println("Hello " + name);
}
```

Calls

```java
greet();

greet("Suraj");
```

Output

```
Hello
Hello Suraj
```

---

# Variable Scope

The scope of a variable is the region where it can be accessed.

---

## Local Variable

Declared inside a method.

```java
public class Main {

    static void test() {

        int number = 10;

        System.out.println(number);

    }

    public static void main(String[] args) {

        test();

    }
}
```

The variable `number` exists only inside `test()`.

---

## Scope Example

```java
public class Main {

    static void demo() {

        int age = 20;

    }

    public static void main(String[] args) {

        System.out.println(age);

    }
}
```

This gives an error because `age` belongs only to the `demo()` method.

---

## Block Scope

Variables declared inside a block `{}` exist only inside that block.

```java
public class Main {

    public static void main(String[] args) {

        if (true) {

            int x = 100;

            System.out.println(x);

        }

        // System.out.println(x); // Error

    }
}
```

---

# Best Practices

* Use meaningful method names.
* Keep methods short and focused on one task.
* Reuse methods instead of duplicating code.
* Choose the correct return type.
* Pass only the required parameters.
* Follow Java naming conventions (camelCase).

---

# Summary

* A **method** is a reusable block of code that performs a specific task.
* Methods improve code readability, reusability, and maintainability.
* A method can have **parameters** to receive input.
* A method can **return** a value using the `return` keyword.
* Use **`void`** when no value needs to be returned.
* **Method overloading** allows multiple methods with the same name but different parameters.
* **Variable scope** determines where a variable can be accessed.

---

# Practice Questions

1. Create a method to print your name.
2. Create a method that prints the square of a number.
3. Create a method that returns the sum of two integers.
4. Create a method that returns the largest of two numbers.
5. Create a method that checks whether a number is even or odd.
6. Create overloaded `multiply()` methods for two and three integers.
7. Create a method that returns the area of a rectangle.
8. Write a program to demonstrate local variable scope.
9. Create a method that takes a student's name and marks as parameters and prints a formatted result.
10. Build a simple calculator using separate methods for addition, subtraction, multiplication, and division.
