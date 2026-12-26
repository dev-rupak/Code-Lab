package DSA.Arrays;

/*
Problem: LC 75 - Sort Colors

Question: Given an array nums with n objects colored red, white, or blue, sort them in-place so that objects of the same color are adjacent, with the colors in the order red (0), white (1), and blue (2). You must solve this problem without using the library's sort function.

Problem Link: https://leetcode.com/problems/sort-colors/description/

Pattern / Tag: Two Pointers & Hash Map - Arrays (Dutch National Flag Partitioning vs. Frequency Counting)

Solving Logic:
- Core idea: Provide both the in-place Three-Pointer / Dutch National Flag partition (sortColors2P) and the HashMap frequency-counting reconstruction (sortColorsHM). In the pointer approach, left bounds 0s, right bounds 2s, and idx scans; swapping with right does not advance idx because the incoming value must still be inspected.
- Edge cases: null or empty arrays return immediately; single-element, already-sorted, or all-same-color arrays remain valid; if inputs ever contain values outside {0, 1, 2}, the HashMap writer would still only emit 0, 1, and 2.
- Time Complexity: O(n) for both approaches
- Space Complexity: O(1) for Dutch National Flag, O(k) / O(1) for fixed 3-color HashMap
*/

import java.util.Arrays;
import java.util.HashMap;

public class SortColors {
    public static void main(String[] args) {
        int[] nums = new int[] { 2, 0, 2, 1, 1, 0 };
        sortColors2P(nums);
        sortColorsHM(nums);
        System.out.println(Arrays.toString(nums));
    }

    private static void sortColors2P(int[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }

        int left = 0, idx = 0, right = arr.length - 1;

        while (idx <= right) {
            if (arr[idx] == 0) {
                arr[idx] = arr[left];
                arr[left] = 0;
                left++;
                idx++;
            } else if (arr[idx] == 2) {
                arr[idx] = arr[right];
                arr[right] = 2;
                right--;
            } else {
                idx++;
            }
        }
    }

    private static void sortColorsHM(int[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        int i = 0;
        int j = 0;
        while (i < 3 && j < arr.length) {
            int count = map.getOrDefault(i, 0);
            if (count > 0) {
                arr[j++] = i;
                map.put(i, count - 1);
            } else {
                i++;
            }
        }
    }
}
