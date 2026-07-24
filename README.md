# Array Statistics with Command-Line Arguments

A Java program that computes **minimum**, **maximum**, **average**, and **median** from a list of integers.  
It supports two input modes:

- **Command‑line arguments** – pass numbers directly when launching the program.
- **Interactive (Scanner)** – if no arguments are provided, the program prompts the user to enter numbers separated by spaces.

All statistics are calculated after **sorting the array manually** using the **Bubble Sort** algorithm (no `Arrays.sort()` is used, to reinforce algorithmic thinking).

---

## Features

- **Manual Bubble Sort** – implements sorting from scratch.
- **Dual input modes** – command‑line arguments *or* console input.
- **Handles invalid input** – non‑numeric tokens are replaced with `0` (and a warning is printed).
- **Accurate statistics** – average and median are computed as `double` values.
- **Even‑length median** – correctly averages the two middle numbers.

---

## Prerequisites

- **Java Development Kit (JDK)** – version 8 or later.
- Any text editor or IDE (IntelliJ, Eclipse, VS Code, etc.).

---

## Compilation & Execution

### 1. Compile the program
```bash
javac ArrayStats.java