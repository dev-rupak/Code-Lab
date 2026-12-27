package DSA.Arrays;

/*
Problem: LC 18 - 4Sum

Question: Given an array nums of n integers, return an array of all the unique quadruplets [nums[a], nums[b], nums[c], nums[d]] such that 0 <= a, b, c, d < n, a, b, c, and d are distinct, and nums[a] + nums[b] + nums[c] + nums[d] == target. You may return the answer in any order.

Problem Link: https://leetcode.com/problems/4sum/description/

Pattern / Tag: Two Pointers - Arrays (Sorting + Nested Anchors + Duplicate Skipping)

Solving Logic:
- Core idea: Sort the array and fix two anchors (i and j) to reduce 4Sum to 2Sum on the remaining suffix using left and right pointers. Skip duplicate values at i, j, left, and right so each quadruplet is unique.
- Edge cases: null or arrays with fewer than 4 elements return an empty list; casting target - arr[i] - arr[j] and arr[left] + arr[right] to long prevents int overflow on extreme target/value bounds (unlike 3Sum, you cannot break early on arr[i] > target because negative values or a negative target can still sum to target).
- Time Complexity: O(n^3)
- Space Complexity: O(1) (excluding output list and sorting stack/buffer)
*/

import java.util.ArrayList;
import java.util.Arrays;

public class FourSum {
    public static void main(String[] args) {
        int[] nums = new int[] { 1, 0, -1, 0, -2, 2 };
        int target = 0;

        ArrayList<ArrayList<Integer>> list = fourSum(nums, target);

        System.out.println(list);
    }

    private static ArrayList<ArrayList<Integer>> fourSum(int[] arr, int target) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        if (arr == null || arr.length < 4) {
            return list;
        }

        Arrays.sort(arr);

        for (int i = 0; i < arr.length - 3; i++) {

            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < arr.length - 2; j++) {
                if (j > i + 1 && arr[j] == arr[j - 1]) {
                    continue;
                }

                int left = j + 1, right = arr.length - 1;
                long required = (long) target - arr[i] - arr[j];

                while (left < right) {
                    long sum = (long) arr[left] + arr[right];

                    if (sum == required) {
                        ArrayList<Integer> quadruplet = new ArrayList<>();
                        quadruplet.add(arr[i]);
                        quadruplet.add(arr[j]);
                        quadruplet.add(arr[left]);
                        quadruplet.add(arr[right]);
                        list.add(quadruplet);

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
        }

        return list;
    }
}
