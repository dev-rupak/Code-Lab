
/*
Problem: Count Inversions in an Array

Question: Given an array of integers nums, find the number of inversions in the array. Two elements nums[i] and nums[j] form an inversion if nums[i] > nums[j] and i < j.

Problem Link: https://www.geeksforgeeks.org/problems/inversion-of-array-1587115620/1

Pattern / Tag: Divide and Conquer - Arrays (Modified Merge Sort / Cross-Split Counting)

Solving Logic:
- Core idea: Run merge sort on a copy of the array and count inversions across three buckets: left half, right half, and cross-split merges. Because both halves are sorted during merge(), whenever arr[i] > arr[j], every remaining element from i to mid is also greater than arr[j], adding (mid - i + 1) inversions in O(1).
- Edge cases: null or single-element arrays return 0; copying nums with Arrays.copyOf preserves the caller's original array order; using long avoids int overflow because inversion counts can reach n * (n - 1) / 2.
- Time Complexity: O(n log n)
- Space Complexity: O(n)
*/

import java.util.Arrays;

public class CountInversions {
    public static void main(String[] args) {
        int nums[] = { 8, 4, 2, 1, 5, 3, 7, 6 };
        System.out.println(countInversions(nums));
    }

    private static long countInversions(int[] nums) {
        if (nums == null || nums.length < 2) {
            return 0;
        }

        int[] arr = Arrays.copyOf(nums, nums.length);

        return countInversions(arr, 0, arr.length - 1);
    }

    private static long countInversions(int[] arr, int start, int end) {
        if (start >= end) {
            return 0;
        }

        int mid = start + (end - start) / 2;

        long leftcount = countInversions(arr, start, mid);
        long rightcount = countInversions(arr, mid + 1, end);

        long count = count(arr, start, mid, end);

        return leftcount + rightcount + count;
    }

    private static long count(int[] arr, int start, int mid, int end) {
        int temp[] = new int[end - start + 1];
        int i = start, j = mid + 1, k = 0;

        long count = 0;

        while (i <= mid && j <= end) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                count += mid - i + 1;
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

        return count;
    }
}
