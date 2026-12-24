package DSA.Arrays;

/*
Problem: LC 704 - Binary Search

Question: Given an array of integers nums which is sorted in ascending order, and an integer target, write a function to search target in nums. If target exists, then return its index. Otherwise, return -1. You must write an algorithm with O(log n) runtime complexity.

Problem Link: https://leetcode.com/problems/binary-search/description/

Pattern / Tag: Binary Search - Arrays (Sorted Search Space)

Solving Logic:
- Core idea: Repeatedly cut the search range in half by comparing target with the middle element; shift end left if target is smaller, or start right if target is larger.
- Edge cases: null or empty array returns -1; single-element arrays and targets sitting at the last remaining index (start == end) must be checked, so use while (start <= end).
- Time Complexity: O(log n)
- Space Complexity: O(1)
*/

public class BinarySearchInArray {
    public static void main(String[] args) {
        int[] nums = new int[] { -1, 0, 3, 5, 9, 12 };
        int target = 9;

        System.out.println(search(nums, target));
    }

    public static int search(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return -1;
        }

        int start = 0, end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }
}
