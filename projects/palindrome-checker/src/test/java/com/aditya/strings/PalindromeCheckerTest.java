package com.aditya.strings;

public final class PalindromeCheckerTest {
    private PalindromeCheckerTest() {
    }

    public static void main(String[] args) {
        assertTrue(PalindromeChecker.isPalindrome("level"), "palindrome");
        assertTrue(PalindromeChecker.isPalindrome("a"), "single character");
        assertTrue(PalindromeChecker.isPalindrome(""), "empty string");
        assertTrue(!PalindromeChecker.isPalindrome("hello"), "non-palindrome");
        assertTrue(!PalindromeChecker.isPalindrome("Level"), "case-sensitive input");
        System.out.println("All palindrome checker tests passed.");
    }

    private static void assertTrue(boolean condition, String label) {
        if (!condition) {
            throw new AssertionError(label);
        }
    }
}
