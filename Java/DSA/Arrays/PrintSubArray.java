package DSA.Arrays;

/*
Problem: Print All Subarrays of an Array

Question: Given an integer array arr[], print all possible contiguous subarrays of arr[] grouped by their starting index.

Problem Link: https://www.geeksforgeeks.org/dsa/generating-subarrays-using-recursion/

Pattern / Tag: Subarrays - Arrays (Nested Loop Enumeration)

Solving Logic:
- Core idea: Pick a starting index i, then pick every valid ending index j from i to the end of the array, and print the slice from i to j using k. Because subarrays must be contiguous, every (i, j) pair defines one subarray.
- Edge cases: Empty or null arrays should be guarded before indexing (e.g., if (arr == null || arr.length == 0) return;); single-element subarrays are naturally included when i == j; large arrays produce O(n^3) output volume.
- Time Complexity: O(n^3)
- Space Complexity: O(1)
*/

public class PrintSubArray {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 6, 8, 10 };
        if (arr == null || arr.length == 0) {
            return;
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                System.out.print("(");
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k]);
                }
                System.out.print(")");
            }
            System.out.println();
        }
    }
}
