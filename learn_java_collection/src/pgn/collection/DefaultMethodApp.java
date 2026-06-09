package pgn.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class DefaultMethodApp {
    public static void main(String[] args) {

        Map<String, String> map = new HashMap<>();
        map.put("a", "a");
        map.put("b", "b");
        map.put("c", "c");

        map.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String s, String s2) {
                System.out.println(s + ":" + s2);
            }
        });
    }
}
