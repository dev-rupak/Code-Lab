package DSA.Arrays;

/*
Problem: LC 88 - Merge Sorted Array

Question: You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, and two integers m and n, representing the number of elements in nums1 and nums2 respectively. Merge nums1 and nums2 into a single array sorted in non-decreasing order. The final sorted array should not be returned by the function, but instead be stored inside the array nums1. To accommodate this, nums1 has a length of m + n, where the first m elements denote the elements that should be merged, and the last n elements are set to 0 and should be ignored. nums2 has a length of n.

Problem Link: https://leetcode.com/problems/merge-sorted-array/description/

Pattern / Tag: Two Pointers - Arrays (Reverse Merge / In-Place Fill)

Solving Logic:
- Core idea: Fill nums1 from the back (idx = m + n - 1) using two pointers at the end of the active regions (i = m - 1 and j = n - 1). Writing from right to left avoids overwriting unmerged elements in nums1 without needing an auxiliary array.
- Edge cases: null arrays or invalid m/n bounds should be guarded before indexing (e.g., n == 0 leaves nums1 unchanged; m == 0 copies the remaining elements of nums2); leftover elements in nums1 are already in place, so only remaining nums2 elements need to be copied.
- Time Complexity: O(m + n)
- Space Complexity: O(1)
*/

import java.util.Arrays;

public class MergeSortedArray {
    public static void main(String[] args) {
        int[] nums1 = new int[] { 1, 2, 3, 0, 0, 0 };
        int m = 3;
        int[] nums2 = new int[] { 2, 5, 6 };
        int n = 3;

        merge(nums1, m, nums2, n);

        System.out.println(Arrays.toString(nums1));
    }

    private static void merge(int[] arr1, int m, int[] arr2, int n) {
        if (arr1 == null || arr2 == null || m < 0 || n < 0 || arr1.length < m + n || arr2.length < n) {
            return;
        }

        int i = m - 1;
        int j = n - 1;
        int idx = m + n - 1;

        while (i >= 0 && j >= 0) {
            if (arr1[i] > arr2[j]) {
                arr1[idx] = arr1[i];
                i--;
            } else {
                arr1[idx] = arr2[j];
                j--;
            }
            idx--;
        }

        while (j >= 0) {
            arr1[idx] = arr2[j];
            j--;
            idx--;
        }
    }
}
