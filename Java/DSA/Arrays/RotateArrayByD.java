package DSA.Arrays;

/*
Given an array of arr[] of size n, the task is to rotate the array elements to the left by d positions.

Problem Link = https://www.geeksforgeeks.org/dsa/array-rotation/#naive-approach-rotate-one-by-one-on-d-time-and-o1-space
*/

import java.util.Arrays;

public class RotateArrayByD {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3 };
        int d = 4;

        rotateArrayByD(arr, d);

        System.out.println(Arrays.toString(arr));

    }

    private static void rotateArrayByD(int arr[], int d) {
        if (arr == null) {
            return;
        }

        d %= arr.length;

        reverseArray(arr, 0, d - 1);
        reverseArray(arr, d, arr.length - 1);
        reverseArray(arr, 0, arr.length - 1);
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
