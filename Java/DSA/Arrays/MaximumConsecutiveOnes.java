package DSA.Arrays;

/*
Problem: LC 485 - Max Consecutive Ones

Question: Given a binary array nums, return the maximum number of consecutive 1's in the array.

Problem Link: https://leetcode.com/problems/max-consecutive-ones/description/

Pattern / Tag: Array Traversal - Arrays (Streak Counter)

Solving Logic:
- Core idea: Walk through the array with a counter for the current streak of 1s. Each time you see a 1, add 1 to the streak; whenever you hit a 0, save the best streak so far in max and reset the streak to 0.
- Edge cases: null or empty array returns -1; all-0s array returns 0; a streak of 1s at the very end is still checked by the final Math.max(max, count).
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

public class MaximumConsecutiveOnes {
    public static void main(String[] args) {
        int arr[] = { 0, 0, 0, 0 };

        System.out.println(findMaxConsecutiveOnes(arr));
    }

    private static int findMaxConsecutiveOnes(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int max = 0, count = 0;

        for (int curr : arr) {
            if (curr == 1) {
                count++;
            } else {
                max = Math.max(max, count);
                count = 0;
            }
        }

        return max = Math.max(max, count);
    }
}
