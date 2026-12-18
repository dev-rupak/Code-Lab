package Chapters.Hashing;

import java.util.HashSet;
import java.util.Iterator;

public class IterationHashSet {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();

        hs.add(1);
        hs.add(2);
        hs.add(3);
        hs.add(4);
        hs.add(1);
        hs.add(2);

        Iterator<Integer> it = hs.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        for (Integer its : hs) {
            System.out.println(its);
        }
    }
}
