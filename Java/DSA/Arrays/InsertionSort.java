package DSA.Arrays;

/*
Problem: Sort an Array (Insertion Sort)

Question: Given an integer array arr[], sort the array in ascending order using the insertion sort algorithm.

Problem Link: https://www.geeksforgeeks.org/dsa/insertion-sort/

Pattern / Tag: Sorting - Arrays (Shifting / Sorted Prefix Insertion)

Solving Logic:
- Core idea: Treat the left side of the array as a sorted hand of cards. Pick the next element (curr), shift any larger elements on the left one spot to the right to make room, and drop curr into its right slot.
- Edge cases: null or single-element arrays return immediately; already-sorted arrays barely shift anything (near O(n) in practice), and duplicate values preserve relative order.
- Time Complexity: O(n^2)
- Space Complexity: O(1)
*/

import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = { 64, 25, 12, 22, 11 };
        if (arr == null || arr.length <= 1) {
            return;
        }

        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i];
            int prev = i - 1;
            while (prev >= 0 && curr < arr[prev]) {
                arr[prev + 1] = arr[prev];
                prev--;
            }
            arr[prev + 1] = curr;
        }
        System.out.println(Arrays.toString(arr));
    }
}
