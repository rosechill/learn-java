package pgn.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CollectionApp {
    public static void main(String[] args) {
        Collection<String> collection = new ArrayList<>();

        collection.add("bagas");
        collection.add("adytia");
        collection.addAll(List.of("eko", "ekooow", "ekooffg", "delete1", "delete2", "delete3"));

        for (var value: collection) {
            System.out.println(value);
        }

        System.out.println("remove");
        collection.remove("delete");
        collection.removeAll(List.of("delete1", "delete2", "delete3"));
        for (var value: collection) {
            System.out.println(value);
        }

        System.out.println(collection.contains("bagas"));

        System.out.println(collection.containsAll(List.of("bagas", "adytia")));

        System.out.println(collection.size());
    }
}
