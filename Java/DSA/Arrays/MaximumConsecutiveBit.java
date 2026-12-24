package DSA.Arrays;

/*
Problem: Maximum Consecutive Ones or Zeros in a Binary Array

Question: Given a binary array arr[] consisting of only 0s and 1s, find the length of the longest contiguous sequence of either 1s or 0s in the array.

Problem Link: https://www.geeksforgeeks.org/dsa/maximum-consecutive-ones-or-zeros-in-a-binary-array/#using-bit-manipulation-on-time-and-o1-space

Pattern / Tag: Array Traversal - Arrays (Sliding Streak Counter)

Solving Logic:
- Core idea: Remember the previous value (prev) and how long the current matching streak is (count). If the current bit matches prev, grow the streak; when it flips, save the best streak seen so far in max and start a new streak of 1.
- Edge cases: null or empty array returns -1; if every element is the same (like {0, 0, 0, 0}), the final Math.max after the loop still catches the full length.
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

public class MaximumConsecutiveBit {
    public static void main(String[] args) {
        int arr[] = { 0, 0, 0, 0 };

        System.out.println(findMaxConsBit(arr));
    }

    private static int findMaxConsBit(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int max = 0, count = 0, prev = arr[0];

        for (int curr : arr) {
            if (prev == curr) {
                count++;
            } else {
                max = Math.max(max, count);
                count = 1;
            }
            prev = curr;
        }

        return max = Math.max(max, count);
    }

}
