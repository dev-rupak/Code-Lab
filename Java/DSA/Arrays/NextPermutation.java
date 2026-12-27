package DSA.Arrays;

/*
Problem: LC 31 - Next Permutation

Question: A permutation of an array of integers is an arrangement of its members into a sequence or linear order. Given an array of integers nums, rearrange nums into the lexicographically next greater permutation of numbers. If such an arrangement is not possible, rearrange it as the lowest possible order (i.e., sorted in ascending order). The replacement must be in place and use only constant extra memory.

Problem Link: https://leetcode.com/problems/next-permutation/description/

Pattern / Tag: Two Pointers - Arrays (Lexicographical Suffix Reversal)

Solving Logic:
- Core idea: Scan from right to left to find the first dip (pivot where arr[i - 1] < arr[i]). If no pivot exists, the array is at its highest permutation, so reverse the whole array. Otherwise, swap arr[pivot] with the rightmost element strictly larger than it, then reverse the suffix after pivot to get the smallest possible next ordering.
- Edge cases: null or arrays with length < 2 return immediately; strictly descending arrays (e.g., {3, 2, 1}) wrap around to ascending order; duplicate values work cleanly because the pivot scan uses strict `<` and the swap scan uses strict `>`.
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

import java.util.Arrays;

public class NextPermutation {
    public static void main(String[] args) {
        int[] nums = new int[] { 3, 2, 1 };
        nextPermutation(nums);
        System.out.println(Arrays.toString(nums));
    }

    private static void nextPermutation(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        int pivot = -1;

        for (int i = arr.length - 1; i > 0; i--) {
            if (arr[i - 1] < arr[i]) {
                pivot = i - 1;
                break;
            }
        }

        if (pivot == -1) {
            reverse(arr, 0, arr.length - 1);
            return;
        }

        for (int i = arr.length - 1; i > pivot; i--) {
            if (arr[i] > arr[pivot]) {
                int swap = arr[i];
                arr[i] = arr[pivot];
                arr[pivot] = swap;
                break;
            }
        }

        reverse(arr, pivot + 1, arr.length - 1);
    }

    private static void reverse(int[] arr, int start, int end) {
        for (int left = start, right = end; left < right; left++, right--) {
            int swap = arr[left];
            arr[left] = arr[right];
            arr[right] = swap;
        }
    }
}
