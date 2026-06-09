package pgn.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class EntryMapApp {
    public static void main(String[] args) {

        Map<String, String> map = new HashMap<>();

        map.put("eko", "eko value");
        map.put("ada", "ada value");
        map.put("becw", "becw value");

        System.out.println(map);
        System.out.println("\n");

        Set<Map.Entry<String, String>> entries = map.entrySet();

        for (var entry : entries) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
