package DSA.Arrays;

/*
Problem: LC 169 - Majority Element

Question: Given an array nums of size n, return the majority element. The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.

Problem Link: https://leetcode.com/problems/majority-element/description/

Pattern / Tag: Hash Map & Voting Algorithm - Arrays (Frequency Counting vs. Boyer-Moore Majority Vote)

Solving Logic:
- Core idea: Provide both the HashMap frequency-counting approach (O(n) time, O(n) space) and the Boyer-Moore Voting approach (O(n) time, O(1) space), which cancels out distinct elements so the true majority survives.
- Edge cases: null or empty arrays return 0; assumes a valid majority element exists—if a problem ever allows no majority element, run a second pass to verify the candidate's count exceeds arr.length / 2.
- Time Complexity: O(n) for both approaches
- Space Complexity: O(n) for HashMap, O(1) for Boyer-Moore
*/

import java.util.HashMap;

public class MajorityElement {
    public static void main(String[] args) {
        int[] nums = new int[] { 2, 2, 1, 1, 1, 2, 2 };

        System.out.println("Majority Element (HashMap) = " + majorityElementHashMap(nums));
        System.out.println("Majority Element (Boyer-Moore) = " + majorityElementBoyerMoore(nums));
    }

    private static int majorityElementHashMap(int[] arr) {
        if (arr == null || arr.length <= 0) {
            return 0;
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int majorityElement = 0;
        for (int key : map.keySet()) {
            if (map.get(key) > (arr.length / 2)) {
                majorityElement = key;
            }
        }

        return majorityElement;
    }

    private static int majorityElementBoyerMoore(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int candidate = 0;
        int count = 0;

        for (int num : arr) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }

        return candidate;
    }
}
