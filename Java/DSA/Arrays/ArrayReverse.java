package DSA.Arrays;

/*
Problem: Reverse an Array in Place

Question: Given an array of integers arr[], reverse the array in place.

Problem Link: https://www.geeksforgeeks.org/dsa/program-to-reverse-an-array/

Pattern / Tag: Two Pointers - Arrays (In-Place Reversal)

Solving Logic:
- Core idea: Walk from index 0 up to the middle of the array and swap each front element with its mirror partner from the back (arr.length - 1 - i) using addition and subtraction so no extra array is needed.
- Edge cases: Returns right away if arr is null; empty or 1-element arrays need 0 swaps; adding two very large ints can overflow int.
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

import java.util.Arrays;

public class ArrayReverse {
    public static void main(String[] args) {
        int arr[] = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 };

        reverseArray(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void reverseArray(int[] arr) {
        if (arr == null) {
            return;
        }

        for (int i = 0; i < arr.length / 2; i++) {
            arr[i] = arr[i] + arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = arr[i] - arr[arr.length - 1 - i];
            arr[i] = arr[i] - arr[arr.length - 1 - i];
        }
    }
}
