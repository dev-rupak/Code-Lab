package DSA.Arrays;

/*
Problem: LC 53 - Maximum Subarray

Question: Given an integer array nums, find the contiguous subarray (containing at least one number) which has the largest sum and return its sum.

Problem Link: https://leetcode.com/problems/maximum-subarray/description/

Pattern / Tag: Dynamic Programming - Arrays (Kadane's Algorithm / Local vs Global Optimum)

Solving Logic:
- Core idea: At each element, decide whether to extend the running subarray (currSum + arr[i]) or start fresh from arr[i]—whichever is larger. Keep maxSum updated with the best total seen so far so you don't need a prefix array or nested loops.
- Edge cases: null or empty arrays return Integer.MIN_VALUE; all-negative arrays still work because currSum and maxSum start at arr[0] instead of 0; very large sums can overflow int, so switch to long if constraints exceed int range.
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

public class KadensAlgo {
    public static void main(String[] args) {
        int arr[] = { 1, -2, 6, -1, 3 };

        System.out.println("Max SubArray = " + maxSubarray(arr));
    }

    private static int maxSubarray(int[] arr) {
        if (arr == null || arr.length == 0) {
            return Integer.MIN_VALUE;
        }
        int currSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currSum = Math.max(currSum + arr[i], arr[i]);
            maxSum = Math.max(maxSum, currSum);
        }

        return maxSum;
    }
}
