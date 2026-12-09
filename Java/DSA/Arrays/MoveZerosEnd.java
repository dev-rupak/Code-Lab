package DSA.Arrays;

/*
Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
Note that you must do this in-place without making a copy of the array.

Problem Link = https://leetcode.com/problems/move-zeroes/description/
*/

import java.util.Arrays;

public class MoveZerosEnd {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 0, 4, 3, 0, 5, 0 };

        moveZerosEnd(arr);

        System.out.println(Arrays.toString(arr));
    }

    private static void moveZerosEnd(int[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }

        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[count];
                arr[count] = temp;

                count++;
            }
        }
    }
}
