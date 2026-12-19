package Chapters.Hashing;

import java.util.HashMap;
import java.util.HashSet;

public class ItinaryTickets {
    public static void main(String[] args) {
        HashMap<String, String> tickets = new HashMap<>();

        tickets.put("Chennai", "Bengaluru");
        tickets.put("Mumbai", "Delhi");
        tickets.put("Goa", "Chennai");
        tickets.put("Delhi", "Goa");

        HashSet<String> set = new HashSet<>();

        for (String key : tickets.keySet()) {
            set.add(tickets.get(key));
        }
        String start = "";
        for (String key : tickets.keySet()) {
            if (!set.contains(key)) {
                start = key;
                break;
            }
        }

        System.out.print(start);

        while (tickets.containsKey(start)) {
            System.out.print("->" + tickets.get(start));
            start = tickets.get(start);
        }
    }

}
