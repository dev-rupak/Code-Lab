package DSA.Arrays;

/*
Problem: LC 152 - Maximum Product Subarray

Question: Given an integer array nums, find a contiguous non-empty subarray within the array that has the largest product, and return the product. The test cases are generated so that the answer will fit in a 32-bit integer.

Problem Link: https://leetcode.com/problems/maximum-product-subarray/description/

Pattern / Tag: Dynamic Programming - Arrays (Min/Max State Tracking)

Solving Logic:
- Core idea: Unlike addition, multiplying by a negative number flips the sign, so the minimum product ending at index i - 1 can become the maximum product at index i. Track both currMax and currMin at each step, choosing among starting fresh (num), extending currMax * num, or extending currMin * num.
- Edge cases: null or empty arrays return 0; zeros naturally reset the running products without breaking subsequent subarrays; using long internally avoids intermediate overflow before casting back to int, though extreme products outside long range would still require BigInteger.
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

public class MaxSubarrayProduct {
    public static void main(String[] args) {
        int[] nums = new int[] { -2, 3, -4 };

        System.out.println("Maximum Subarray Product = " + maxSubarrayProduct(nums)); // Outputs 24
    }

    private static int maxSubarrayProduct(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        long currMin = arr[0];
        long currMax = arr[0];
        long maxPrd = arr[0];

        for (int i = 1; i < arr.length; i++) {
            long num = arr[i];

            long min = currMin * num;
            long max = currMax * num;

            currMax = Math.max(num, Math.max(min, max));
            currMin = Math.min(num, Math.min(min, max));

            maxPrd = Math.max(maxPrd, currMax);
        }

        return (int) maxPrd;
    }
}
