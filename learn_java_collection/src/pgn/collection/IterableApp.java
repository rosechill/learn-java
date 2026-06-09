package pgn.collection;

import java.util.List;

public class IterableApp {
    public static void main(String[] args) {

        Iterable<String> names = List.of("bagas", "adytia", "budianto");

        for (var name: names){
            System.out.println(name);
        }
    }
}
