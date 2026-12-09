package DSA.Arrays;

/*
Given a binary array arr[] consisting of only 0s and 1s, find the length of the longest contiguous sequence of either 1s or 0s in the array.

Problem Link - https://www.geeksforgeeks.org/dsa/maximum-consecutive-ones-or-zeros-in-a-binary-array/#using-bit-manipulation-on-time-and-o1-space
*/

public class MaximumConsecutiveBit {
    public static void main(String[] args) {
        int arr[] = { 0, 0, 0, 0 };

        System.out.println(findMaxConsecutiveOnes(arr));
    }

    private static int findMaxConsecutiveOnes(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int max = 0, count = 0;

        for (int curr : arr) {
            if (curr == 1) {
                count++;
            } else {
                max = Math.max(max, count);
                count = 0;
            }
        }

        return max = Math.max(max, count);
    }

    private static int findMaxConsBit(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int max = 0, count = 0, prev = arr[0];

        for (int curr : arr) {
            if (prev == curr) {
                count++;
            } else {
                max = Math.max(max, count);
                count = 1;
            }
            prev = curr;
        }

        return max = Math.max(max, count);
    }

}
