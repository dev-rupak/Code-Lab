package DSA.Arrays;
/*
You are given an integer array nums.
Return the third distinct maximum number in this array. If the third maximum does not exist, return the maximum number.

problem link - https://leetcode.com/problems/third-maximum-number/description/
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
