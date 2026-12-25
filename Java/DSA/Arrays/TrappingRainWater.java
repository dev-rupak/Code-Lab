package DSA.Arrays;

/*
Problem: LC 42 - Trapping Rain Water

Question: Given n non-negative integers representing an elevation map where the width of each bar is 1, compute how much water it can trap after raining.

Problem Link: https://leetcode.com/problems/trapping-rain-water/description/

Pattern / Tag: Two Pointers - Arrays (Boundary Min Tracking)

Solving Logic:
- Core idea: Water sitting on top of any bar is limited by the shorter of the tallest wall on its left and the tallest wall on its right. Instead of building left-max and right-max arrays, squeeze left and right inward and always process whichever side is shorter—because that side already guarantees a taller wall on the opposite end.
- Edge cases: null or empty arrays or arrays with fewer than 3 bars or flat/monotone bars return 0; very tall elevation maps can accumulate large totals, so switch trappedWater to long if constraints exceed int range.
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

public class TrappingRainWater {
    public static void main(String[] args) {
        int heights[] = { 4, 2, 0, 6, 3, 2, 5 };
        System.out.println("trapped water = " + trappedWater(heights));
    }

    private static int trappedWater(int[] arr) {
        if (arr == null || arr.length < 3) {
            return 0;
        }

        int left = 0, leftMax = 0;
        int right = arr.length - 1, rightMax = 0;

        int trappedWater = 0;

        while (left < right) {
            if (arr[left] < arr[right]) {
                if (leftMax < arr[left]) {
                    leftMax = arr[left];
                } else {
                    trappedWater += leftMax - arr[left];
                }
                left++;
            } else {
                if (rightMax < arr[right]) {
                    rightMax = arr[right];
                } else {
                    trappedWater += rightMax - arr[right];
                }
                right--;
            }
        }

        return trappedWater;
    }
}
