package DSA.Arrays;

/*
Problem: LC 15 - 3Sum

Question: Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0. Notice that the solution set must not contain duplicate triplets.

Problem Link: https://leetcode.com/problems/3sum/description/

Pattern / Tag: Two Pointers - Arrays (Sorting + Duplicate Skipping)

Solving Logic:
- Core idea: Sort the array first, then fix one element arr[i] as the anchor and use two pointers (left and right) on the remaining slice to find pairs summing to -arr[i]. Skip duplicate values for i, left, and right so every triplet in the result is unique.
- Edge cases: null or arrays with fewer than 3 elements return an empty list; breaking early when arr[i] > 0 is safe because a sorted array cannot sum to 0 from three positive numbers; all-zero arrays (e.g., {0, 0, 0, 0}) produce a single [0, 0, 0] triplet after duplicate skipping.
- Time Complexity: O(n^2)
- Space Complexity: O(1) (excluding output list and sorting stack/buffer)
*/

import java.util.ArrayList;
import java.util.Arrays;

public class ThreeSum {
    public static void main(String[] args) {
        int[] nums = new int[] { -1, 0, 1, 2, -1, -4 };

        ArrayList<ArrayList<Integer>> list = threeSum(nums);

        System.out.println(list);
    }

    private static ArrayList<ArrayList<Integer>> threeSum(int[] arr) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        if (arr == null || arr.length < 3) {
            return list;
        }

        Arrays.sort(arr);

        for (int i = 0; i < arr.length - 2; i++) {
            if (arr[i] > 0)
                break;

            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }

            int left = i + 1, right = arr.length - 1;
            int required = -arr[i];

            while (left < right) {
                int sum = arr[left] + arr[right];

                if (sum == required) {
                    ArrayList<Integer> triplet = new ArrayList<>();
                    triplet.add(arr[i]);
                    triplet.add(arr[left]);
                    triplet.add(arr[right]);
                    list.add(triplet);

                    left++;
                    right--;

                    while (left < right && arr[left] == arr[left - 1]) {
                        left++;
                    }
                    while (left < right && arr[right] == arr[right + 1]) {
                        right--;
                    }
                } else if (sum < required) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return list;
    }
}
