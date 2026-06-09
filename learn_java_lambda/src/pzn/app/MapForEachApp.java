package pzn.app;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class MapForEachApp {
    public static void main(String[] args) {

        Map<String, String> map = new HashMap<>();
        map.put("first_name", "eko");
        map.put("middle_name", "Kkurniawan");
        map.put("last_name", "khannedy");

        //for loop
        for (var entry : map.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }

        //foreach anonymous class
        map.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String s, String s2) {
                System.out.println(s + ":" + s2);
            }
        });

        //lambda method reference
        map.forEach((key, value) -> {
            System.out.println(key + ":" + value);
            System.out.println("aw");
        });
    }
}
