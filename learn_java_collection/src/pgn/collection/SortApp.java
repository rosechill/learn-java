package pgn.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortApp {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();

        list.addAll(List.of("asd", "efg", "ghjk", "aaaaa"));

        Collections.sort(list);

        for (var value : list) {
            System.out.println(value);
        }
    }
}
