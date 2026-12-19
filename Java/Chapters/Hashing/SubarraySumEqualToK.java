package Chapters.Hashing;

import java.util.HashMap;

public class SubarraySumEqualToK {
    public static void main(String[] args) {
        int arr[] = { 10, 2, -2, -20, 10 };
        int K = -10;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int sum = 0, ans = 0;

        for (int num : arr) {
            sum += num;
            if (map.containsKey(sum - K)) {
                ans += map.get(sum - K);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println(ans);
    }
}
