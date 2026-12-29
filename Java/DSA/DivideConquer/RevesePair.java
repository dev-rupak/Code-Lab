
/*
Problem: LC 493 - Reverse Pairs

Question: Given an integer array nums, return the number of reverse pairs in the array. A reverse pair is a pair (i, j) where 0 <= i < j < nums.length and nums[i] > 2 * nums[j].

Problem Link: https://leetcode.com/problems/reverse-pairs/description/

Pattern / Tag: Divide and Conquer - Arrays (Modified Merge Sort / Two-Pointer Cross Counting)

Solving Logic:
- Core idea: Split the array like merge sort and sum reverse pairs from the left half, right half, and cross-split pairs. Because both halves are already sorted before merging, countPairs() advances j monotonically across [mid + 1..end] for each i in [start..mid] so every j before it satisfies arr[i] > 2 * arr[j], then merges the sorted halves.
- Edge cases: null or single-element arrays return 0; copying nums with Arrays.copyOf keeps the original array intact; casting to long and multiplying by 2L avoids int overflow on values near Integer.MAX_VALUE / Integer.MIN_VALUE; counting before merge() is mandatory because the condition compares 2 * arr[j], not arr[j] directly.
- Time Complexity: O(n log n)
- Space Complexity: O(n)
*/

import java.util.Arrays;

public class RevesePair {
    public static void main(String[] args) {
        int[] nums = new int[] { 2, 4, 3, 5, 1 };
        System.out.println(reversePair(nums));
    }

    private static long reversePair(int[] nums) {
        if (nums == null || nums.length < 2) {
            return 0;
        }

        int[] arr = Arrays.copyOf(nums, nums.length);

        return reversePair(arr, 0, arr.length - 1);
    }

    private static long reversePair(int[] arr, int start, int end) {
        if (start >= end) {
            return 0;
        }

        int mid = start + (end - start) / 2;

        long leftcount = reversePair(arr, start, mid);
        long rightcount = reversePair(arr, mid + 1, end);

        long paircount = countPairs(arr, start, mid, end);

        merge(arr, start, mid, end);

        return leftcount + rightcount + paircount;
    }

    private static long countPairs(int[] arr, int start, int mid, int end) {
        long count = 0;
        int j = mid + 1;

        for (int i = start; i <= mid; i++) {
            while (j <= end && (long) arr[i] > 2L * arr[j]) {
                j++;
            }

            count += (j - (mid + 1));
        }

        return count;
    }

    private static void merge(int[] arr, int start, int mid, int end) {
        int temp[] = new int[end - start + 1];
        int i = start, j = mid + 1, k = 0;

        while (i <= mid && j <= end) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        while (j <= end) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        for (int idx = 0; idx < temp.length; idx++) {
            arr[start + idx] = temp[idx];
        }
    }
}
