# Arrays in Java

An **array** is a data structure used to store **multiple values of the same data type** in a single variable.

Instead of creating many variables, we can store all related values inside one array.

For example, instead of writing:

```java
int marks1 = 85;
int marks2 = 90;
int marks3 = 78;
int marks4 = 95;
int marks5 = 88;
```

We can simply write:

```java
int[] marks = {85, 90, 78, 95, 88};
```

---

# Why Do We Need Arrays?

Arrays help us:

* Store multiple values together
* Reduce the number of variables
* Easily process large amounts of data
* Iterate using loops

---

# Creating an Array

## Method 1: Declare and Initialize Together

```java
int[] numbers = {10, 20, 30, 40, 50};
```

---

## Method 2: Declare First, Initialize Later

```java
int[] numbers = new int[5];
```

This creates an array of size **5**.

Default values:

```text
[0, 0, 0, 0, 0]
```

---

# Accessing Array Elements

Each element has an **index**.

Indexing starts from **0**.

```text
Index :   0   1   2   3   4
Value :  10  20  30  40  50
```

Example:

```java
int[] numbers = {10, 20, 30, 40, 50};

System.out.println(numbers[0]);
System.out.println(numbers[2]);
System.out.println(numbers[4]);
```

Output

```text
10
30
50
```

---

# Updating an Element

```java
int[] numbers = {10, 20, 30};

numbers[1] = 100;

System.out.println(numbers[1]);
```

Output

```text
100
```

---

# Array Length

Use the `length` property to get the size of an array.

```java
int[] numbers = {10, 20, 30, 40};

System.out.println(numbers.length);
```

Output

```text
4
```

---

# Traversing an Array

Use a `for` loop.

```java
int[] numbers = {10, 20, 30, 40, 50};

for (int i = 0; i < numbers.length; i++) {

    System.out.println(numbers[i]);

}
```

Output

```text
10
20
30
40
50
```

---

# Taking Array Input

```java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];

        for (int i = 0; i < marks.length; i++) {

            System.out.print("Enter Marks: ");
            marks[i] = sc.nextInt();

        }

        System.out.println("\nMarks");

        for (int i = 0; i < marks.length; i++) {

            System.out.println(marks[i]);

        }

    }
}
```

---

# Enhanced For Loop (For-Each Loop)

Java provides a simpler way to traverse arrays.

Syntax

```java
for (dataType variable : array) {

}
```

Example

```java
int[] numbers = {10, 20, 30, 40};

for (int num : numbers) {

    System.out.println(num);

}
```

Output

```text
10
20
30
40
```

---

# Difference Between `for` Loop and Enhanced `for` Loop

### Traditional `for` Loop

```java
for (int i = 0; i < numbers.length; i++) {

    System.out.println(numbers[i]);

}
```

Use when:

* You need the index.
* You want to modify elements.

---

### Enhanced `for` Loop

```java
for (int num : numbers) {

    System.out.println(num);

}
```

Use when:

* You only need to read values.
* You don't need the index.

---

# Two-Dimensional Arrays (2D Arrays)

A **2D array** stores data in the form of rows and columns.

Example:

```text
1   2   3
4   5   6
7   8   9
```

---

# Creating a 2D Array

```java
int[][] matrix = {

    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}

};
```

---

# Accessing Elements

```java
System.out.println(matrix[0][0]);
System.out.println(matrix[1][2]);
System.out.println(matrix[2][1]);
```

Output

```text
1
6
8
```

---

# Traversing a 2D Array

```java
for (int i = 0; i < matrix.length; i++) {

    for (int j = 0; j < matrix[i].length; j++) {

        System.out.print(matrix[i][j] + " ");

    }

    System.out.println();

}
```

Output

```text
1 2 3
4 5 6
7 8 9
```

---

# Taking Input in a 2D Array

```java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matrix = new int[2][3];

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                matrix[i][j] = sc.nextInt();

            }

        }

        System.out.println("Matrix:");

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                System.out.print(matrix[i][j] + " ");

            }

            System.out.println();

        }

    }
}
```

---

# Common Array Operations

## Find the Sum of All Elements

```java
int[] numbers = {10, 20, 30, 40};

int sum = 0;

for (int num : numbers) {

    sum += num;

}

System.out.println(sum);
```

Output

```text
100
```

---

## Find the Maximum Element

```java
int[] numbers = {10, 50, 20, 80, 40};

int max = numbers[0];

for (int num : numbers) {

    if (num > max) {

        max = num;

    }

}

System.out.println(max);
```

Output

```text
80
```

---

## Find the Minimum Element

```java
int[] numbers = {10, 50, 20, 80, 5};

int min = numbers[0];

for (int num : numbers) {

    if (num < min) {

        min = num;

    }

}

System.out.println(min);
```

Output

```text
5
```

---

## Calculate the Average

```java
int[] numbers = {10, 20, 30, 40};

int sum = 0;

for (int num : numbers) {

    sum += num;

}

double average = (double) sum / numbers.length;

System.out.println(average);
```

Output

```text
25.0
```

---

# Important Points

* Arrays store elements of the **same data type**.
* Array indices always start from **0**.
* The size of an array cannot be changed after creation.
* Accessing an invalid index throws an `ArrayIndexOutOfBoundsException`.
* Use `array.length` to get the number of elements.

---

# Summary

* An **array** stores multiple values of the same type.
* Arrays use **zero-based indexing**.
* Use a `for` loop when you need the index.
* Use an **enhanced for loop** for simple traversal.
* A **2D array** stores data in rows and columns.
* Common operations include finding the sum, maximum, minimum, and average of array elements.

---

# Practice Questions

### 1D Arrays

1. Take 5 integers as input and print them.
2. Find the sum of all elements.
3. Find the largest element.
4. Find the smallest element.
5. Calculate the average of all elements.
6. Count the number of even and odd numbers.
7. Search for a given element in the array.
8. Reverse an array and print it.

### 2D Arrays

9. Take a 3 × 3 matrix as input and print it.
10. Find the sum of all elements in a matrix.
11. Print the diagonal elements of a square matrix.
12. Find the largest element in a 2D array.

These exercises are enough to build a strong foundation before students move on to more advanced data structures like `ArrayList` and the Java Collections Framework.
