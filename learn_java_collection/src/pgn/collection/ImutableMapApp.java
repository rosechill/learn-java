package pgn.collection;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImutableMapApp {
    public static void main(String[] args) {

        Map<String, String> empty = Collections.emptyMap();
        Map<String, String> singleton = Collections.singletonMap("name", "eko");

        Map<String, String> mutable = new HashMap<>();
        mutable.put("name", "Eko");
        Map<String, String> imutable = Collections.unmodifiableMap(mutable);

        Map<String, String> map = Map.of(
                "first", "Eko",
                "second", "Kurniawan",
                "third", "khannedy"
        );

//        imutable.put("a", "A");

        System.out.println(imutable);

    }
}
