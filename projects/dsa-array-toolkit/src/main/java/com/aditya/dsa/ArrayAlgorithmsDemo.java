package com.aditya.dsa;

import java.util.Arrays;

public final class ArrayAlgorithmsDemo {
    private ArrayAlgorithmsDemo() {
    }

    public static void main(String[] args) {
        int[] values = {8, 3, 5, 3, -1, 12};
        int[] sorted = ArrayAlgorithms.mergeSort(values);

        System.out.println("Original: " + Arrays.toString(values));
        System.out.println("Merge sort: " + Arrays.toString(sorted));
        System.out.println("Index of 5: " + ArrayAlgorithms.binarySearch(sorted, 5));
        System.out.println("Two-sum indices for 7: "
                + ArrayAlgorithms.twoSumIndices(values, 7)
                        .map(Arrays::toString)
                        .orElse("not found"));
        System.out.println("Rotate right by 2: "
                + Arrays.toString(ArrayAlgorithms.rotateRight(values, 2)));
    }
}
