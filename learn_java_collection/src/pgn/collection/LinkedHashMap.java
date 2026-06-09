package pgn.collection;

import java.util.Map;
import java.util.Set;

public class LinkedHashMap {
    public static void main(String[] args) {

        Map<String, String> map = new java.util.LinkedHashMap<>();

        map.put("first", "Eko");
        map.put("second", "Kur");
        map.put("third", "Khan");
        map.put("fourth", "Bagas");
        map.put("fifth", "Adyt");

        System.out.println(map);

        Set<String> keys = map.keySet();
        for (var key : keys) {
            System.out.println(key);
        }

    }
}
