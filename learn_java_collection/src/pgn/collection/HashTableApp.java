package pgn.collection;

import java.util.Hashtable;
import java.util.Map;

public class HashTableApp {
    public static void main(String[] args) {

        Map<String, String> map = new Hashtable<>();

        map.put("Eko", "eko");
        map.put("asaa", "asaa");
        map.put("faafa", "fafa");

        for (var key : map.keySet()){
            System.out.println(key);
        }
    }
}
