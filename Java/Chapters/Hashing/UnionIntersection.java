package Chapters.Hashing;

import java.util.HashSet;

public class UnionIntersection {
    public static void main(String[] args) {
        int arr1[] = { 7, 3, 9 };
        int arr2[] = { 6, 3, 9, 2, 9, 4 };

        HashSet<Integer> set = new HashSet<>();
        for (int i : arr1) {
            set.add(i);
        }
        for (int i : arr2) {
            set.add(i);
        }
        System.out.println("Union = " + set.size() + set);

        set.clear();
        for (int i : arr1) {
            set.add(i);
        }
        int count = 0;
        for (int i : arr2) {
            if (set.contains(i)) {
                set.remove(i);
                count++;
            }
        }

        System.out.println("Intersection = " + count);
    }
}
