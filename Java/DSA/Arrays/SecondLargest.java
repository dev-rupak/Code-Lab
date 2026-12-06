package DSA.Arrays;
/*
Given an array of positive integers arr[] of size n, the task is to find second largest distinct element in the array.
Note: If the second largest element does not exist, return -1.

problem link - https://www.geeksforgeeks.org/dsa/find-second-largest-element-array/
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
