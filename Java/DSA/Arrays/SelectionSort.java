package DSA.Arrays;

/*
Problem: Sort an Array (Selection Sort)

Question: Given an integer array arr[], sort the array in ascending order using the selection sort algorithm.

Problem Link: https://www.geeksforgeeks.org/dsa/selection-sort/

Pattern / Tag: Sorting - Arrays (Minimum Selection / In-Place Swapping)

Solving Logic:
- Core idea: Divide the array into a sorted front and an unsorted back. In each pass starting at i, scan the unsorted tail to find the index of the smallest value (small), then swap it with arr[i] so the sorted prefix grows by one.
- Edge cases: null or single-element arrays return immediately; already-sorted arrays still perform the full scan (no early exit); duplicate values can change relative order (not stable), and swapping when small == i is a harmless no-op.
- Time Complexity: O(n^2)
- Space Complexity: O(1)
*/

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = { 64, 25, 12, 22, 11 };
        if (arr == null || arr.length <= 1) {
            return;
        }

        for (int i = 0; i <= arr.length - 2; i++) {
            int small = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[small] > arr[j]) {
                    small = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[small];
            arr[small] = temp;
        }

        System.out.println(Arrays.toString(arr));
    }
}
