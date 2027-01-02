# Strings in Java

A **String** is a sequence of characters used to store text.

Examples:

* `"Hello"`
* `"Java"`
* `"Suraj Jha"`
* `"123 ABC"`

Strings are one of the most commonly used data types in Java.

---

# What is a String?

A String stores textual data.

```java
String name = "Suraj";
```

Here,

* `String` → Data type
* `name` → Variable name
* `"Suraj"` → String value

---

# Creating Strings

There are two common ways to create a String.

## Method 1: Using String Literal (Recommended)

```java
String city = "Delhi";
```

This is the most common way.

---

## Method 2: Using the `new` Keyword

```java
String city = new String("Delhi");
```

This creates a new String object.

Although both methods work, using **string literals** is generally preferred because it is more memory efficient.

---

# Printing a String

```java
String language = "Java";

System.out.println(language);
```

Output

```text
Java
```

---

# Taking String Input

### Single Word

```java
Scanner sc = new Scanner(System.in);

String name = sc.next();
```

Input

```text
Suraj
```

---

### Complete Line

```java
Scanner sc = new Scanner(System.in);

String fullName = sc.nextLine();
```

Input

```text
Suraj Jha
```

---

# Common String Methods

Java provides many built-in methods to work with Strings.

---

## `length()`

Returns the number of characters.

```java
String name = "Suraj";

System.out.println(name.length());
```

Output

```text
5
```

---

## `charAt()`

Returns the character at a specific index.

```java
String name = "Java";

System.out.println(name.charAt(0));
System.out.println(name.charAt(2));
```

Output

```text
J
v
```

---

## `toUpperCase()`

Converts all characters to uppercase.

```java
String language = "java";

System.out.println(language.toUpperCase());
```

Output

```text
JAVA
```

---

## `toLowerCase()`

Converts all characters to lowercase.

```java
String language = "JAVA";

System.out.println(language.toLowerCase());
```

Output

```text
java
```

---

## `contains()`

Checks whether a String contains another String.

```java
String sentence = "I love Java";

System.out.println(sentence.contains("Java"));
```

Output

```text
true
```

---

## `startsWith()`

Checks whether a String starts with a given text.

```java
String language = "Java Programming";

System.out.println(language.startsWith("Java"));
```

Output

```text
true
```

---

## `endsWith()`

Checks whether a String ends with a given text.

```java
String file = "notes.pdf";

System.out.println(file.endsWith(".pdf"));
```

Output

```text
true
```

---

## `substring()`

Extracts part of a String.

```java
String text = "Programming";

System.out.println(text.substring(0, 7));
```

Output

```text
Program
```

---

## `replace()`

Replaces one character or word with another.

```java
String text = "I love Java";

System.out.println(text.replace("Java", "Python"));
```

Output

```text
I love Python
```

---

## `trim()`

Removes extra spaces from the beginning and end.

```java
String text = "   Hello Java   ";

System.out.println(text.trim());
```

Output

```text
Hello Java
```

---

# String Comparison

There are two ways to compare Strings.

## Using `==`

```java
String a = "Java";
String b = "Java";

System.out.println(a == b);
```

Output

```text
true
```

However, `==` compares **references**, not the actual text.

---

## Using `equals()` (Recommended)

```java
String a = "Java";
String b = "Java";

System.out.println(a.equals(b));
```

Output

```text
true
```

This compares the actual content of the Strings.

---

## Example

```java
String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);
System.out.println(a.equals(b));
```

Output

```text
false
true
```

### Why?

* `==` checks whether both variables refer to the **same object**.
* `equals()` checks whether both Strings contain the **same text**.

**For beginners, always use `equals()` to compare Strings.**

---

# String Immutability

Strings in Java are **immutable**.

This means that once a String is created, its value **cannot be changed**.

Example

```java
String language = "Java";

language.concat(" Programming");

System.out.println(language);
```

Output

```text
Java
```

Even though `concat()` was called, the original String remains unchanged.

To store the updated value:

```java
language = language.concat(" Programming");

System.out.println(language);
```

Output

```text
Java Programming
```

---

# StringBuilder

`StringBuilder` is used when we need to modify Strings multiple times.

Unlike `String`, **StringBuilder is mutable**, meaning it can change without creating new objects.

---

# Creating a StringBuilder

```java
StringBuilder sb = new StringBuilder("Java");
```

---

# `append()`

Adds text to the end.

```java
StringBuilder sb = new StringBuilder("Java");

sb.append(" Programming");

System.out.println(sb);
```

Output

```text
Java Programming
```

---

# `insert()`

Inserts text at a specific position.

```java
StringBuilder sb = new StringBuilder("Java");

sb.insert(4, " Core");

System.out.println(sb);
```

Output

```text
Java Core
```

---

# `delete()`

Removes characters.

```java
StringBuilder sb = new StringBuilder("Java Programming");

sb.delete(4, 16);

System.out.println(sb);
```

Output

```text
Java
```

---

# `reverse()`

Reverses the String.

```java
StringBuilder sb = new StringBuilder("Java");

sb.reverse();

System.out.println(sb);
```

Output

```text
avaJ
```

---

# String vs StringBuilder

| String                            | StringBuilder                   |
| --------------------------------- | ------------------------------- |
| Immutable                         | Mutable                         |
| Creates new objects when modified | Modifies the same object        |
| Best for fixed text               | Best for frequent modifications |

---

# Important Points

* Strings store textual data.
* String indices start from **0**.
* Strings are **immutable**.
* Use `equals()` instead of `==` for comparing text.
* Use `StringBuilder` when making many changes to a String.

---

# Summary

* A **String** is used to store text.
* Strings can be created using literals or the `new` keyword.
* Common methods include `length()`, `charAt()`, `substring()`, `replace()`, `trim()`, `toUpperCase()`, and `toLowerCase()`.
* Use **`equals()`** to compare Strings.
* Strings are immutable.
* `StringBuilder` provides an efficient way to modify Strings.

---

# Practice Questions

1. Take a user's name as input and print its length.
2. Print the first and last character of a String.
3. Convert a String to uppercase and lowercase.
4. Check whether a sentence contains the word `"Java"`.
5. Compare two Strings using `equals()`.
6. Replace all spaces in a String with underscores (`_`).
7. Reverse a String using `StringBuilder`.
8. Count the number of vowels in a String.
9. Check whether a String starts with `"https"` and ends with `".com"`.
10. Build a simple username generator by joining a first name and last name using `StringBuilder`.
