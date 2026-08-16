<div align="center">

# 🔄 Swap Two Numbers

### Simple Number Swapping in Java

<p>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Console-Application-222222?style=for-the-badge" alt="Console Application">
</p>

</div>

---

## 📌 About

**Swap Two Numbers** is a simple Java console program that reads two numbers and swaps their values.

The project demonstrates how a temporary variable can be used to exchange the values of two variables.

---

## ⚙️ How It Works

The program asks the user to enter two numbers:

```text
Enter first number: 10
Enter second number: 20
```

The values are then swapped:

```text
The first number: 20
The second number: 10
```

---

## 🧠 Logic

The swap is performed using a temporary variable:

```java
template = firstNum;

firstNum = secondNum;

secondNum = template;
```

The process can be visualized as:

```text
Before:

firstNum  →  10
secondNum →  20

        ↓

template  →  10

        ↓

firstNum  →  20
secondNum →  10
```

---

## 🛠️ Concepts

* ☕ Java
* `Scanner`
* Variables
* Integer values
* Temporary variables
* Assignment operator
* `while` loop
* Console input/output

---

## 📂 Project Structure

```text
Swap-Two-Numbers-Java
│
├── src/
│   └── Main.java
│
├── .gitignore
└── ControlFlowP2.iml
```

---

## ▶️ Run

Compile:

```bash
javac src/Main.java
```

Run:

```bash
java -cp src Main
```

---

<div align="center">

### 🔄 Two values. One swap.

</div>
