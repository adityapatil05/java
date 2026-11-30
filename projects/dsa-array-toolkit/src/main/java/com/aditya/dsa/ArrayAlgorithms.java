package com.aditya.dsa;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public final class ArrayAlgorithms {
    private ArrayAlgorithms() {
    }

    public static int[] mergeSort(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] sorted = values.clone();
        mergeSort(sorted, new int[sorted.length], 0, sorted.length);
        return sorted;
    }

    private static void mergeSort(int[] values, int[] buffer, int start, int end) {
        if (end - start < 2) {
            return;
        }

        int middle = start + (end - start) / 2;
        mergeSort(values, buffer, start, middle);
        mergeSort(values, buffer, middle, end);

        int left = start;
        int right = middle;
        int next = start;
        while (left < middle && right < end) {
            buffer[next++] = values[left] <= values[right]
                    ? values[left++]
                    : values[right++];
        }
        while (left < middle) {
            buffer[next++] = values[left++];
        }
        while (right < end) {
            buffer[next++] = values[right++];
        }
        System.arraycopy(buffer, start, values, start, end - start);
    }

    public static int binarySearch(int[] sortedValues, int target) {
        Objects.requireNonNull(sortedValues, "sortedValues");
        int low = 0;
        int high = sortedValues.length - 1;

        while (low <= high) {
            int middle = low + (high - low) / 2;
            if (sortedValues[middle] == target) {
                return middle;
            }
            if (sortedValues[middle] < target) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return -1;
    }

    public static Optional<int[]> twoSumIndices(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> earlierIndices = new HashMap<>();

        for (int index = 0; index < values.length; index++) {
            long complement = (long) target - values[index];
            if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE) {
                Integer match = earlierIndices.get((int) complement);
                if (match != null) {
                    return Optional.of(new int[] {match, index});
                }
            }
            earlierIndices.putIfAbsent(values[index], index);
        }
        return Optional.empty();
    }

    public static int[] rotateRight(int[] values, int distance) {
        Objects.requireNonNull(values, "values");
        int[] rotated = new int[values.length];
        if (values.length == 0) {
            return rotated;
        }

        int shift = Math.floorMod(distance, values.length);
        System.arraycopy(values, 0, rotated, shift, values.length - shift);
        System.arraycopy(values, values.length - shift, rotated, 0, shift);
        return rotated;
    }
}
