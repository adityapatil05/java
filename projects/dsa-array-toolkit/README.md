# Java Binary Search Practice

A small beginner-friendly Java project that searches for a value in a sorted array.

## How It Works

1. Check the middle value of the current search range.
2. If it matches the target, return its index.
3. If the target is larger, continue in the right half; otherwise, continue in the left half.
4. If the range becomes empty, return `-1`.

Because each comparison removes half of the remaining values, the search takes **O(log n)** time and uses **O(1)** extra space. The input array must already be sorted in ascending order.

## Requirements

- Java 11 or later

## Run the Demo

From this directory:

```bash
mkdir -p out
javac -d out src/main/java/com/aditya/dsa/ArrayAlgorithms.java src/main/java/com/aditya/dsa/ArrayAlgorithmsDemo.java
java -cp out com.aditya.dsa.ArrayAlgorithmsDemo
```

## Run the Tests

The tests use only the JDK; no external test framework is required:

```bash
javac -cp out -d out src/test/java/com/aditya/dsa/ArrayAlgorithmsTest.java
java -cp out com.aditya.dsa.ArrayAlgorithmsTest
```

The tests cover a found value, a missing value, and empty or single-value arrays.
