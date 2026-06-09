package pgn.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsApp {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        list.addAll(List.of("bagas", "asd", "cert", "zaman", "oww"));

        System.out.println(list);

        Collections.sort(list);
        System.out.println(list);;

        Collections.shuffle(list);
        System.out.println(list);

    }
}
