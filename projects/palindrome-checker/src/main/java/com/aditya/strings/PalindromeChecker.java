package com.aditya.strings;

import java.util.Objects;

public final class PalindromeChecker {
    private PalindromeChecker() {
    }

    public static boolean isPalindrome(String text) {
        Objects.requireNonNull(text, "text");
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
