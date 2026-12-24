package DSA.Arrays;

/*
Problem: Reverse an Array in Groups of Given Size

Question: Given an array arr[] and an integer k, find the array after reversing every subarray of consecutive k elements in place. If the last subarray has fewer than k elements, reverse it as it is. Modify the array in place, do not return anything.

Problem Link: https://www.geeksforgeeks.org/dsa/reverse-an-array-in-groups-of-given-size/

Pattern / Tag: Two Pointers - Arrays (Fixed Window Block Reversal)

Solving Logic:
- Core idea: Walk through the array and count elements in the current chunk. As soon as the chunk hits size k—or you reach the end of the array with a smaller leftover chunk—flip that slice in place using two pointers (start and end) and reset the counter to 0.
- Edge cases: Returns right away if the array is null or k <= 1; leftover elements at the end (fewer than k) still get reversed on the last index.
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

import java.util.Arrays;

public class ReverseArrayGroups {
    public static void main(String[] args) {
        int arr[] = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int k = 3;

        reverseArrayInGroup(arr, k);
        System.out.println(Arrays.toString(arr));
    }

    private static void reverseArrayInGroup(int[] arr, int k) {
        if (arr == null || k <= 1) {
            return;
        }
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            count++;
            if (count == k) {
                reverseArray(arr, i - count + 1, i);
                count = 0;
            } else if (count < k && i == arr.length - 1) {
                reverseArray(arr, i - count + 1, i);
                count = 0;
            }
        }
    }

    private static void reverseArray(int[] arr, int start, int end) {
        if (arr == null) {
            return;
        }

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
