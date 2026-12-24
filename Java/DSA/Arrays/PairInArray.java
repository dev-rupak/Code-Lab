package DSA.Arrays;

/*
Problem: All Pairs in an Array

Question: Given an integer array arr[], print all unique ordered pairs (arr[i], arr[j]) such that 0 <= i < j < arr.length, grouping pairs that share the same first element on each line.

Problem Link: https://www.geeksforgeeks.org/dsa/print-all-pairs-in-an-array/

Pattern / Tag: Two Pointers - Arrays (Nested Pair Generation)

Solving Logic:
- Core idea: Use two pointers (left and right) to simulate nested loops without writing two for-loops. Anchor left at an element, sweep right from left + 1 to the end to print every pair, then advance left and reset right to left + 1.
- Edge cases: Empty or single-element arrays should be guarded before indexing (while (left < arr.length - 1) is safer than != if length is 0 or 1); pairs are ordered by index, not value duplicates.
- Time Complexity: O(n^2)
- Space Complexity: O(1)
*/

public class PairInArray {
    public static void main(String[] args) {
        int arr[] = { 2, 4, 6, 8, 10 };
        if (arr == null || arr.length < 2) {
            return;
        }

        int left = 0;
        int right = left + 1;
        while (left < arr.length - 1) {
            System.out.print("(" + arr[left] + ", " + arr[right] + ") ");
            if (right == arr.length - 1) {
                System.out.println();
                left++;
                right = left + 1;
            } else {
                right++;
            }
        }
    }
}
