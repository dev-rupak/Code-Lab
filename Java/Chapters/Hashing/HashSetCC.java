package Chapters.Hashing;

import java.util.HashSet;

public class HashSetCC {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();

        hs.add(1);
        hs.add(2);
        hs.add(3);
        hs.add(4);
        hs.add(1);
        hs.add(2);

        hs.remove(2);
        hs.clear();

        System.out.println(hs.isEmpty());
    }
}
