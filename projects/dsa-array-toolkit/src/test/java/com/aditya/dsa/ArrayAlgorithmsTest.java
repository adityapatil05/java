package com.aditya.dsa;

public final class ArrayAlgorithmsTest {
    private ArrayAlgorithmsTest() {
    }

    public static void main(String[] args) {
        findsValueInSortedArray();
        returnsMinusOneWhenValueIsMissing();
        handlesEmptyAndSingleValueArrays();
        System.out.println("All binary search tests passed.");
    }

    private static void findsValueInSortedArray() {
        assertEquals(3, ArrayAlgorithms.binarySearch(new int[] {2, 4, 6, 8, 10}, 8),
                "found value");
    }

    private static void returnsMinusOneWhenValueIsMissing() {
        assertEquals(-1, ArrayAlgorithms.binarySearch(new int[] {2, 4, 6, 8, 10}, 7),
                "missing value");
    }

    private static void handlesEmptyAndSingleValueArrays() {
        assertEquals(-1, ArrayAlgorithms.binarySearch(new int[0], 1), "empty array");
        assertEquals(0, ArrayAlgorithms.binarySearch(new int[] {5}, 5), "single value found");
        assertEquals(-1, ArrayAlgorithms.binarySearch(new int[] {5}, 3), "single value missing");
    }

    private static void assertEquals(int expected, int actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but was " + actual);
        }
    }
}
