package DSA.Arrays;

/*
Problem: LC 53 - Maximum Subarray

Question: Given an integer array nums, find the contiguous subarray (containing at least one number) which has the largest sum and return its sum.

Problem Link: https://leetcode.com/problems/maximum-subarray/description/

Pattern / Tag: Prefix Sum - Arrays (Subarray Range Sum)

Solving Logic:
- Core idea: Build a prefix array where prefix[i] holds the sum from index 0 to i. Then any subarray sum from i to j can be calculated in O(1) time as prefix[j] - prefix[i - 1] (or just prefix[j] when i == 0), letting you check every subarray and track the maximum sum.
- Edge cases: Empty or null arrays should be guarded before indexing prefix[0]; all-negative arrays still work because maxSum starts at Integer.MIN_VALUE; very large sums can overflow int, so consider long if constraints exceed int range.
- Time Complexity: O(n^2)
- Space Complexity: O(n)
*/

public class PrefixSubarraySum {
    public static void main(String[] args) {
        int arr[] = { 1, -2, 6, -1, 3 };
        if (arr == null || arr.length == 0) {
            return;
        }

        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefix[i] = arr[i] + prefix[i - 1];
        }

        int currSum = Integer.MIN_VALUE;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                currSum = i == 0 ? prefix[j] : prefix[j] - prefix[i - 1];
                maxSum = Math.max(maxSum, currSum);
            }
        }

        System.out.println("Max Subarray Sum = " + maxSum);
    }
}
