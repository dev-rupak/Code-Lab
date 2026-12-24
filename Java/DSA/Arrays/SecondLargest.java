package DSA.Arrays;

/*
Problem: Second Largest Element in an Array

Question: Given an array of positive integers arr[] of size n, the task is to find second largest distinct element in the array. Note: If the second largest element does not exist, return -1.

Problem Link: https://www.geeksforgeeks.org/dsa/find-second-largest-element-array/

Pattern / Tag: Arrays - Order Statistics (Top-2 Distinct Tracking)

Solving Logic:
- Core idea: Walk through the array once while keeping track of the biggest number (largest) and the runner-up (secondLargest). Whenever you find a new biggest number, move the old biggest down into secondLargest; if a number is smaller than largest and beats secondLargest, update secondLargest.
- Edge cases: Empty, null, or 1-element arrays return -1; if all numbers are the same, there is no second distinct value so return -1; a boolean flag (hasSecond) prevents mix-ups even if Integer.MIN_VALUE appears in the array.
- Time Complexity: O(n)
- Space Complexity: O(1)
*/

public class SecondLargest {
    public static void main(String[] args) {
        int arr[] = { 12, 35, 1, 10, 34, 1 };
        System.out.println(findSecondLargest(arr));

    }

    public static int findSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        boolean hasSecond = false;

        for (int curr : arr) {
            if (curr > largest) {
                if (largest != Integer.MIN_VALUE) {
                    secondLargest = largest;
                    hasSecond = true;
                }
                largest = curr;
            } else if (curr < largest && curr >= secondLargest) {
                secondLargest = curr;
                hasSecond = true;
            }
        }

        return hasSecond ? secondLargest : -1;
    }

}
