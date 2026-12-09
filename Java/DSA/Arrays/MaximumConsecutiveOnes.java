package DSA.Arrays;

/*
Given a binary array nums, return the maximum number of consecutive 1's in the array.

Problem Link - https://leetcode.com/problems/max-consecutive-ones/description/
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
