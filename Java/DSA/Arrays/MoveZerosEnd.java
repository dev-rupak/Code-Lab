package DSA.Arrays;

/*
Problem: LC 283 - Move Zeroes

Question: Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements. Note that you must do this in-place without making a copy of the array.

Problem Link: https://leetcode.com/problems/move-zeroes/description/

Pattern / Tag: Two Pointers - Arrays (In-Place Partitioning)

Solving Logic:
- Core idea: Keep a write pointer (count) pointing to the next spot where a non-zero number belongs. As i scans left to right, whenever you see a non-zero number, swap it with arr[count] and move count forward by 1—zeros automatically get pushed to the back while keeping non-zero order.
- Edge cases: Returns early if the array is null or empty; all-zero or all-non-zero arrays still work (swapping an index with itself when i == count does no harm).
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

import java.util.Arrays;

public class MoveZerosEnd {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 0, 4, 3, 0, 5, 0 };

        moveZerosEnd(arr);

        System.out.println(Arrays.toString(arr));
    }

    private static void moveZerosEnd(int[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }

        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[count];
                arr[count] = temp;

                count++;
            }
        }
    }
}
