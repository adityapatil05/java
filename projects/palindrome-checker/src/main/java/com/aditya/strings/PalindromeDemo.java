package com.aditya.strings;

public final class PalindromeDemo {
    private PalindromeDemo() {
    }

    public static void main(String[] args) {
        String word = "level";
        System.out.println(word + " is a palindrome: "
                + PalindromeChecker.isPalindrome(word));
    }
}
