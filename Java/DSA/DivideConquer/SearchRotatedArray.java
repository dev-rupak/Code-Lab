
/*
Problem: LC 33 - Search in Rotated Sorted Array

Question: There is an integer array nums sorted in ascending order (with distinct values). Prior to being passed to your function, nums is possibly left rotated at an unknown index k (1 <= k < nums.length) such that the resulting array is [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]. Given the array nums after the possible rotation and an integer target, return the index of target if it is in nums, or -1 if it is not in nums. You must write an algorithm with O(log n) runtime complexity.

Problem Link: https://leetcode.com/problems/search-in-rotated-sorted-array/description/

Pattern / Tag: Binary Search - Arrays (Sorted Half Identification / Recursive Divide & Conquer)

Solving Logic:
- Core idea: At every midpoint, at least one half (either [si..mid] or [mid..ei]) is guaranteed to be sorted. Check which half is sorted, see if target lies inside its inclusive range, and recurse into that half; otherwise discard it and search the other half.
- Edge cases: null or empty arrays (and si > ei) return -1; single-element arrays work via the arr[mid] == target check; mid = si + (ei - si) / 2 avoids int overflow; note that this assumes distinct values—duplicate-heavy rotated arrays can lose the sorted-half guarantee when arr[si] == arr[mid] == arr[ei].
- Time Complexity: O(log n)
- Space Complexity: O(log n) (recursion call stack)
*/

public class SearchRotatedArray {
    public static void main(String[] args) {
        int arr[] = { 4, 5, 6, 7, 0, 1, 2 };
        int target = 0;

        System.out.println(search(arr, 0, arr.length - 1, target));
    }

    private static int search(int[] arr, int si, int ei, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        if (si > ei) {
            return -1;
        }

        int mid = si + (ei - si) / 2;

        if (arr[mid] == target) {
            return mid;
        } else if (arr[si] <= arr[mid]) {
            if (arr[si] <= target && arr[mid] >= target) {
                return search(arr, si, mid - 1, target);
            } else {
                return search(arr, mid + 1, ei, target);
            }
        } else {
            if (arr[mid] <= target && arr[ei] >= target) {
                return search(arr, mid + 1, ei, target);
            } else {
                return search(arr, si, mid - 1, target);
            }
        }
    }
}
