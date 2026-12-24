package DSA.Arrays;

/*
Problem: LC 414 - Third Maximum Number

Question: You are given an integer array nums. Return the third distinct maximum number in this array. If the third maximum does not exist, return the maximum number.

Problem Link: https://leetcode.com/problems/third-maximum-number/description/

Pattern / Tag: Arrays - Order Statistics (Top-K Distinct Tracking)

Solving Logic:
- Core idea: Keep three podium slots (first, second, third) for the top 3 unique numbers as you scan left to right. If you see a new biggest number, push the old ones down one spot; ignore repeats.
- Edge cases: Duplicate numbers are skipped so they don't take two podium spots; if there are fewer than 3 unique numbers, return first; using Long.MIN_VALUE avoids clashing with normal int values (even Integer.MIN_VALUE).
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

public class ThirdMaximumNumber {
    public static void main(String[] args) {
        int nums[] = { 2, 2, 3, 1 };
        System.out.println(findThirdMax(nums));
    }

    public static int findThirdMax(int nums[]) {

        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for (int curr : nums) {
            if (curr == first || curr == second || curr == third) {
                continue;
            }
            if (curr > first) {
                third = second;
                second = first;
                first = curr;
            } else if (curr > second) {
                third = second;
                second = curr;
            } else if (curr > third) {
                third = curr;
            }
        }

        return third == Long.MIN_VALUE ? (int) first : (int) third;
    }
}
