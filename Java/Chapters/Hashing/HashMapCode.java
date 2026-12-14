package Chapters.Hashing;

import java.util.LinkedList;

public class HashMapCode {
    static class HashMap<K, V> {
        private class Node {
            K key;
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int pair;
        private int buckets;
        private LinkedList<Node> arr[];

        @SuppressWarnings("unchecked")
        public HashMap() {
            this.pair = 0;
            this.buckets = 4;
            this.arr = new LinkedList[buckets];

            for (int i = 0; i < buckets; i++) {
                this.arr[i] = new LinkedList<>();
            }
        }

        public void put(K key, V value) {
            int bi = hashFuction(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                Node node = arr[bi].get(di);
                node.value = value;
            } else {
                arr[bi].add(new Node(key, value));
                this.pair++;
            }

            double lamda = pair / (double) buckets;

            if (lamda > 1.0) {
                rehash();
            }

        }

        public int size() {
            return this.pair;
        }

        public boolean containsKey(K key) {
            int bi = hashFuction(key);
            return searchInLL(key, bi) != -1;
        }

        public V get(K key) {
            int bi = hashFuction(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                Node node = arr[bi].get(di);
                return node.value;
            } else {
                return null;
            }
        }

        public V remove(K key) {
            int bi = hashFuction(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                Node node = arr[bi].remove(di);
                this.pair--;
                return node.value;
            } else {
                return null;
            }
        }

        @SuppressWarnings("unchecked")
        private void rehash() {
            LinkedList<Node> oldarr[] = arr;
            this.buckets = 2 * buckets;
            this.pair = 0;
            arr = new LinkedList[buckets];

            for (int i = 0; i < buckets; i++) {
                this.arr[i] = new LinkedList<>();
            }

            for (LinkedList<Node> ll : oldarr) {
                while (!ll.isEmpty()) {
                    Node node = ll.removeFirst();
                    put(node.key, node.value);
                }
            }
        }

        private int searchInLL(K key, int bi) {
            LinkedList<Node> ll = arr[bi];
            for (int i = 0; i < ll.size(); i++) {
                if (ll.get(i).key == key) {
                    return i;
                }
            }
            return -1;
        }

        private int hashFuction(K key) {
            int hc = key.hashCode();
            return Math.abs(hc) % buckets;
        }

    }

    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 5);
        hm.put("UK", 5);

        System.out.println(hm.size());
    }
}
