
/*
Problem: Sort an Array (Quick Sort)

Question: Given an integer array arr[], sort the array in ascending order using the quick sort algorithm.

Problem Link: https://leetcode.com/problems/sort-an-array/description/

Pattern / Tag: Divide and Conquer - Arrays (Randomized Partitioning / In-Place Pivot Placement)

Solving Logic:
- Core idea: Pick a pivot element, partition the subarray so elements less than or equal to the pivot sit on its left and greater elements sit on its right, then recursively sort both sides. Swapping a random index to end before partitioning avoids the O(n^2) worst-case recursion tree on already-sorted or adversarial inputs.
- Edge cases: null or single-element arrays return immediately; operator precedence in Math.random() * (end - start + 1) must be parenthesized before casting to int so randomIdx stays inside [start, end]; duplicate-heavy or reverse-sorted arrays stay fast on average with randomized pivoting, though worst-case recursion depth remains O(n) in rare cases.
- Time Complexity: O(n log n) average, O(n^2) worst case
- Space Complexity: O(log n) average call stack, O(n) worst case
*/

import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int arr[] = { 6, 3, 9, 5, 2, 8 };
        quickSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void quickSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }

        int pidx = partition(arr, start, end);

        quickSort(arr, start, pidx - 1);
        quickSort(arr, pidx + 1, end);
    }

    private static int partition(int[] arr, int start, int end) {
        int randomIdx = start + (int) (Math.random() * (end - start + 1));

        int swap = arr[randomIdx];
        arr[randomIdx] = arr[end];
        arr[end] = swap;

        int pivot = arr[end];
        int i = start - 1;

        for (int j = start; j < end; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        i++;
        int temp = arr[i];
        arr[i] = pivot;
        arr[end] = temp;

        return i;
    }
}
