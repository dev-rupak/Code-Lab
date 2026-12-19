package Chapters.Hashing;

import java.util.HashMap;

public class LargestSubarrayWith0Sum {
    public static void main(String[] args) {
        int arr[] = { 15, -2, 2, -8, 1, 7, 10, 23 };

        HashMap<Integer, Integer> hs = new HashMap<>();

        int sum = 0, length = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (hs.containsKey(sum)) {
                length = Math.max(length, i - hs.get(sum));
            } else {
                hs.put(sum, i);
            }
        }

        System.out.println(length);
    }
}
