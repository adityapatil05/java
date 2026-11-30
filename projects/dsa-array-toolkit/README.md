# Java DSA Array Toolkit

A small, dependency-free Java project demonstrating common array algorithms with a runnable example and focused tests.

## Algorithms

| Algorithm | Complexity | Behavior |
| --- | --- | --- |
| Merge sort | O(n log n) time, O(n) space | Returns a sorted copy; leaves the input unchanged |
| Binary search | O(log n) time, O(1) space | Searches a sorted array and returns an index or `-1` |
| Two-sum | O(n) time, O(n) space | Returns two distinct matching indices, if they exist |
| Right rotation | O(n) time, O(n) space | Returns a rotated copy; negative distances rotate left |

## Requirements

- Java 11 or later

## Run

From this directory:

```bash
mkdir -p out
javac -d out src/main/java/com/aditya/dsa/ArrayAlgorithms.java src/main/java/com/aditya/dsa/ArrayAlgorithmsDemo.java
java -cp out com.aditya.dsa.ArrayAlgorithmsDemo
```

## Test

The test runner uses only the JDK, so no external test framework is needed:

```bash
javac -cp out -d out src/test/java/com/aditya/dsa/ArrayAlgorithmsTest.java
java -cp out com.aditya.dsa.ArrayAlgorithmsTest
```

## Project Layout

```text
src/
├── main/java/com/aditya/dsa/
│   ├── ArrayAlgorithms.java
│   └── ArrayAlgorithmsDemo.java
└── test/java/com/aditya/dsa/
    └── ArrayAlgorithmsTest.java
```
