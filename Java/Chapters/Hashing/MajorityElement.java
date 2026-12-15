package Chapters.Hashing;

import java.util.HashMap;

public class MajorityElement {
    public static void main(String[] args) {
        int arr[] = { 1, 3, 2, 5, 1, 3, 1, 5, 1 };

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int major : map.keySet()) {
            if (map.get(major) > arr.length / 3) {
                System.out.println(major);
            }
        }
    }
}
