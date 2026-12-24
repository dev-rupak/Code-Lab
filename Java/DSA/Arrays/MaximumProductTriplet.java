package DSA.Arrays;

/*
Problem: LC 628 - Maximum Product of Three Numbers

Question: You are given an integer array nums. Find three numbers whose product is maximum and return the maximum product.

Problem Link: https://leetcode.com/problems/maximum-product-of-three-numbers/description/

Pattern / Tag: Greedy - Arrays (Order Statistics / Extremes Tracking)

Solving Logic:
- Core idea: To get the biggest product of three numbers, only two candidates matter: multiply the 3 largest numbers together, or multiply the 2 smallest (most negative) numbers with the largest number—because two negatives make a positive. Track those 5 values in one pass.
- Edge cases: null or arrays with fewer than 3 elements return 0; duplicate extreme values shift cleanly through the cascading if/else-if checks.
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

public class MaximumProductTriplet {
    public static void main(String[] args) {
        int arr[] = { 1, -4, 3, -6, 7, 0 };

        System.out.println(maxProductTriplet(arr));
    }

    private static int maxProductTriplet(int[] arr) {
        if (arr == null || arr.length < 3) {
            return 0;
        }

        int max1, max2, max3, min1, min2;
        max1 = max2 = max3 = Integer.MIN_VALUE;
        min1 = min2 = Integer.MAX_VALUE;

        for (int curr : arr) {

            if (curr > max1) {
                max3 = max2;
                max2 = max1;
                max1 = curr;
            } else if (curr > max2) {
                max3 = max2;
                max2 = curr;
            } else if (curr > max3) {
                max3 = curr;
            }

            if (curr < min1) {
                min2 = min1;
                min1 = curr;
            } else if (curr < min2) {
                min2 = curr;
            }
        }

        return Math.max(max3 * max2 * max1, min2 * min1 * max1);
    }
}
