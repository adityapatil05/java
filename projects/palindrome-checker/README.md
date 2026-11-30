# Java Palindrome Checker

A small Java project that checks whether a string reads the same from left to right and right to left.

## How It Works

The program compares the first and last characters, then moves inward one character at a time. It stops at the first mismatch or when the two pointers meet.

This takes **O(n)** time and **O(1)** extra space. The check is case-sensitive and compares spaces and punctuation as characters.

## Requirements

- Java 11 or later

## Run the Demo

From this directory:

```bash
mkdir -p out
javac -d out src/main/java/com/aditya/strings/PalindromeChecker.java src/main/java/com/aditya/strings/PalindromeDemo.java
java -cp out com.aditya.strings.PalindromeDemo
```

## Run the Tests

The tests use only the JDK; no external test framework is required:

```bash
javac -cp out -d out src/test/java/com/aditya/strings/PalindromeCheckerTest.java
java -cp out com.aditya.strings.PalindromeCheckerTest
```

The tests cover a palindrome, a non-palindrome, an empty string, a single character, and case-sensitive input.
