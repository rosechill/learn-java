package pgn.collection;

import java.util.Collections;
import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapApp {
    public static void main(String[] args) {

        NavigableMap<String, String> map = new TreeMap<>();

        map.put("eko", "eko");
        map.put("dodo", "dodo");
        map.put("aya", "aya");

        for (var key : map.keySet()){
            System.out.println(key);
        }

//        System.out.println(map.lowerKey("eko"));

        NavigableMap<String,String> mapDesc = map.descendingMap();
        for (var key : mapDesc.keySet()){
            System.out.println(key);
        }

        NavigableMap<String, String> empty = Collections.emptyNavigableMap();
        NavigableMap<String, String> imutable = Collections.unmodifiableNavigableMap(mapDesc);

//        imutable.put("lala", "lala");
    }
}
