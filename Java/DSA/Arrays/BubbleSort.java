package DSA.Arrays;

/*
Problem: Sort an Array (Bubble Sort)

Question: Given an integer array arr[], sort the array in ascending order using the bubble sort algorithm.

Problem Link: https://www.geeksforgeeks.org/dsa/bubble-sort/

Pattern / Tag: Sorting - Arrays (Adjacent Swaps / Pairwise Comparison)

Solving Logic:
- Core idea: Compare neighboring pairs from left to right and swap them whenever the left element is bigger than the right one. Each full pass "bubbles" the next largest element into its final spot at the end, shrinking the unsorted range by one.
- Edge cases: Empty or null arrays should be guarded before indexing (e.g., if (arr == null || arr.length <= 1) return;); already-sorted or duplicate-heavy arrays stay valid, and adding a swapped flag lets you stop early on sorted inputs.
- Time Complexity: O(n^2)
- Space Complexity: O(1)
*/

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = { 64, 25, 12, 22, 11 };
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length - 1;
        for (int i = 0; i <= n - 1; i++) {
            for (int j = 0; j <= n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
