package DSA.Arrays;

/*
Given an array of integers arr[], reverse the array in place.

Problem Link - https://www.geeksforgeeks.org/dsa/program-to-reverse-an-array/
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
