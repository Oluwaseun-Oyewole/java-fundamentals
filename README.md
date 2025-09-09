# Java Basics

## Java Development Kit (JDK)

- **JDK** (Java Development Kit) contains developer tools, **JRE** (Java Runtime Environment), and **JVM** (Java Virtual Machine).
- **JVM**:
  - Executes Java bytecode (not Java code directly).
  - Platform-dependent (requires JRE to run).
  - Resides inside the JRE.
- **Java is platform-independent** (runs on any machine with JVM).

## Class and Typing

- A **class** is a collection of related code.
- Java is a **strongly typed language**.

---

## Data Types in Java

### Primitive Data Types

| Data Type            | Size    | Range/Example         |
| -------------------- | ------- | --------------------- |
| `int`                | 4 bytes | `-2^31` to `2^31-1`   |
| `long`               | 8 bytes | `-2^63` to `2^63-1`   |
| `short`              | 2 bytes | `-32,768` to `32,767` |
| `byte`               | 1 byte  | `-128` to `127`       |
| `float`              | 4 bytes | Fractional numbers    |
| `double`             | 8 bytes | Higher precision      |
| `char`               | 2 bytes | Unicode characters    |
| `boolean`            | 1 bit   | `true`/`false`        |
| `String (reference)` | varies  | `"str"`               |

### Non-Primitive Data Types

- Strings, Arrays, Classes, etc.

| Primitive               | Reference                    |
| ----------------------- | ---------------------------- |
| store data              | stores an address            |
| can only hold one value | can hold more than one value |
| uses less memory        | uses more memory             |
| fast                    | slower                       |

## note: reference data types has built-in functions for manipulations

## Variables

- **Instance Variables**: Declared inside a class (object-specific).
- **Local Variables**: Declared inside a method (method-scoped).

---

## Type Conversion & Casting

- **Casting**: Explicit conversion (e.g., `(int) 3.14`).
- Implicit conversion: Automatically handled by Java (e.g., `int` to `long`).

---

## Memory Management

- **Stack**: LIFO structure (per-method stack).
- **Heap**: Stores objects and runtime data.
- **Strings**: Immutable (use `StringBuilder` or `StringBuffer` for mutability).

---

## Keywords

### `static`

- Makes a variable/method a **class member** (not object-specific).
- **Static Block**: Initializes static variables.
  ```java
  static {
      // Initialization code
  }
  ```

<!-- The standard input is a data stream going into a program and supported by the operating system.-->
<!-- ideally you will read data with System.in, process data, output data (System.out) -->
<!-- a token is a piece of text surrounded by whitespace -->
<!-- So we can say that the next() method locates and returns the next token, while the nextLine() reads all data till the end of the current line. -->
