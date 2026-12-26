package DSA.Arrays;

/*
Problem: LC 229 - Majority Element II

Question: Given an integer array of size n, find all elements that appear more than ⌊n / 3⌋ times.

Problem Link: https://leetcode.com/problems/majority-element-ii/description/

Pattern / Tag: Hash Map & Voting Algorithm - Arrays (Frequency Counting vs. Extended Boyer-Moore Majority Vote)

Solving Logic:
- Core idea: At most two elements can appear strictly more than ⌊n / 3⌋ times. Provide both the HashMap frequency-counting approach (O(n) time, O(n) space) and Extended Boyer-Moore Voting (O(n) time, O(1) space), which tracks two candidates, cancels triples of three distinct values, and verifies both candidates in a second pass.
- Edge cases: null or empty arrays return an empty list; because Boyer-Moore candidates are only potential winners (e.g., short arrays like {1, 2} where both exceed ⌊2/3⌋ = 0, or arrays with no > n/3 elements), the second verification pass is mandatory; check candidate1 != candidate2 if ever generalizing beyond exact counts.
- Time Complexity: O(n) for both approaches
- Space Complexity: O(n) for HashMap, O(1) for Boyer-Moore (excluding output list)
*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MajorityElement2 {
    public static void main(String[] args) {
        int[] nums = new int[] { 1, 2 };

        System.out.println("Majority Element (HashMap) = " + majorityElement2HM(nums));
        System.out.println("Majority Element (Boyer-Moore) = " + majorityElement2BM(nums));
    }

    private static List<Integer> majorityElement2HM(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        if (arr == null || arr.length <= 0) {
            return list;
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int key : map.keySet()) {
            if (map.get(key) > (arr.length / 3)) {
                list.add(key);
            }
        }

        return list;
    }

    private static List<Integer> majorityElement2BM(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return list;
        }

        int candidate1 = 0, candidate2 = 0;
        int count1 = 0, count2 = 0;

        for (int num : arr) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = num;
                count1++;
            } else if (count2 == 0) {
                candidate2 = num;
                count2++;
            } else {
                count1--;
                count2--;
            }
        }

        count1 = count2 = 0;
        for (int num : arr) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            }
        }

        if (count1 > arr.length / 3) {
            list.add(candidate1);
        }
        if (count2 > arr.length / 3) {
            list.add(candidate2);
        }

        return list;
    }
}
