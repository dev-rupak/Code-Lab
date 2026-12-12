package Chapters.Hashing;

import java.util.HashMap;

public class HashMapCC {
    public static void main(String[] args) {
        // create
        HashMap<String, Integer> hm = new HashMap<>();

        // Insert - O(1)
        hm.put("India", 150);
        hm.put("China", 120);
        hm.put("US", 100);

        System.out.println(hm);

        // Get - O(1)
        int population = hm.get("India");
        System.out.println(population);

        System.out.println(hm.get("Japan"));

        // ContainsKey - O(1)
        System.out.println(hm.containsKey("Japan"));
        System.out.println(hm.containsKey("India"));

        // Remove - O(1)
        // System.out.println(hm.remove("India"));
        // System.out.println(hm);

        // Size
        System.out.println(hm.size());

        // Is Empty
        System.out.println(hm.isEmpty());

        // Clear
        hm.clear();
        System.out.println(hm.isEmpty());
    }
}
