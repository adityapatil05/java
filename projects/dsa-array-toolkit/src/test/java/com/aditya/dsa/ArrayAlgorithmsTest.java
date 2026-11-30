package com.aditya.dsa;

import java.util.Arrays;

public final class ArrayAlgorithmsTest {
    private ArrayAlgorithmsTest() {
    }

    public static void main(String[] args) {
        mergeSortHandlesDuplicatesAndDoesNotMutateInput();
        mergeSortHandlesEmptyAndSingleValueArrays();
        binarySearchFindsAndMissesValues();
        twoSumUsesDistinctIndicesAndHandlesMissingPairs();
        rotateRightHandlesLargeAndNegativeDistances();
        System.out.println("All ArrayAlgorithms tests passed.");
    }

    private static void mergeSortHandlesDuplicatesAndDoesNotMutateInput() {
        int[] input = {4, -2, 4, 0, 9, -2};
        int[] original = input.clone();
        assertArrayEquals(new int[] {-2, -2, 0, 4, 4, 9},
                ArrayAlgorithms.mergeSort(input), "merge sort");
        assertArrayEquals(original, input, "merge sort input remains unchanged");
    }

    private static void mergeSortHandlesEmptyAndSingleValueArrays() {
        assertArrayEquals(new int[0], ArrayAlgorithms.mergeSort(new int[0]), "empty sort");
        assertArrayEquals(new int[] {7}, ArrayAlgorithms.mergeSort(new int[] {7}), "single sort");
    }

    private static void binarySearchFindsAndMissesValues() {
        int[] sorted = {-8, -1, 0, 4, 7, 11};
        assertEquals(3, ArrayAlgorithms.binarySearch(sorted, 4), "binary search hit");
        assertEquals(-1, ArrayAlgorithms.binarySearch(sorted, 5), "binary search miss");
        assertEquals(-1, ArrayAlgorithms.binarySearch(new int[0], 5), "empty binary search");
    }

    private static void twoSumUsesDistinctIndicesAndHandlesMissingPairs() {
        int[] values = {3, 3, -2, 8};
        int[] indices = ArrayAlgorithms.twoSumIndices(values, 6)
                .orElseThrow(() -> new AssertionError("expected a matching pair"));
        assertArrayEquals(new int[] {0, 1}, indices, "two-sum duplicate values");
        assertTrue(!ArrayAlgorithms.twoSumIndices(new int[] {4}, 8).isPresent(),
                "two-sum requires two values");
        assertTrue(!ArrayAlgorithms.twoSumIndices(values, 100).isPresent(), "two-sum miss");
    }

    private static void rotateRightHandlesLargeAndNegativeDistances() {
        int[] values = {1, 2, 3, 4};
        assertArrayEquals(new int[] {3, 4, 1, 2},
                ArrayAlgorithms.rotateRight(values, 6), "rotation larger than length");
        assertArrayEquals(new int[] {2, 3, 4, 1},
                ArrayAlgorithms.rotateRight(values, -1), "negative rotation");
        assertArrayEquals(new int[0],
                ArrayAlgorithms.rotateRight(new int[0], 10), "empty rotation");
    }

    private static void assertArrayEquals(int[] expected, int[] actual, String label) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(label + ": expected " + Arrays.toString(expected)
                    + " but was " + Arrays.toString(actual));
        }
    }

    private static void assertEquals(int expected, int actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but was " + actual);
        }
    }

    private static void assertTrue(boolean condition, String label) {
        if (!condition) {
            throw new AssertionError(label);
        }
    }
}
