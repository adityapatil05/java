package com.aditya.dsa;

import java.util.Arrays;

public final class ArrayAlgorithmsDemo {
    private ArrayAlgorithmsDemo() {
    }

    public static void main(String[] args) {
        int[] sortedValues = {2, 4, 6, 8, 10, 12};
        int target = 8;
        int index = ArrayAlgorithms.binarySearch(sortedValues, target);

        System.out.println("Array: " + Arrays.toString(sortedValues));
        if (index >= 0) {
            System.out.println(target + " found at index " + index + ".");
        } else {
            System.out.println(target + " was not found.");
        }
    }
}
