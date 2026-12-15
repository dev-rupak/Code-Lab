package Chapters.Hashing;

import java.util.LinkedHashMap;

public class LinkedHashMapCC {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
        lhm.put("India", 150);
        lhm.put("China", 130);
        lhm.put("US", 100);
        lhm.put("UK", 70);

        System.out.println(lhm);
    }
}
