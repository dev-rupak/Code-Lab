
/*
Problem: Sort an Array (Merge Sort)

Question: Given an integer array arr[], sort the array in ascending order using the merge sort algorithm.

Problem Link: https://leetcode.com/problems/sort-an-array/description/

Pattern / Tag: Divide and Conquer - Arrays (Recursive Split & Sorted Merge)

Solving Logic:
- Core idea: Recursively split the array at mid into two halves until each slice has at most one element, then merge the sorted halves in linear time using a temporary buffer. Using arr[i] <= arr[j] keeps equal elements in their original relative order.
- Edge cases: null or single-element arrays return immediately; start + (end - start) / 2 avoids integer overflow on large index ranges; already-sorted or duplicate-heavy arrays still run the full split-and-merge recursion.
- Time Complexity: O(n log n)
- Space Complexity: O(n)
*/

import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int arr[] = { 6, 3, 9, 5, 2, 8 };
        mergeSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void mergeSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        mergeSort(arr, 0, arr.length - 1);
    }

    private static void mergeSort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;

        mergeSort(arr, start, mid);
        mergeSort(arr, mid + 1, end);

        merge(arr, start, mid, end);
    }

    private static void merge(int[] arr, int start, int mid, int end) {
        int temp[] = new int[end - start + 1];
        int i = start, j = mid + 1, k = 0;

        while (i <= mid && j <= end) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        while (j <= end) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        for (int idx = 0; idx < temp.length; idx++) {
            arr[start + idx] = temp[idx];
        }
    }
}
