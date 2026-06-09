package pgn.collection;

import java.util.Collections;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

public class NavigableSetApp {

    public static void main(String[] args) {

        NavigableSet<String> names = new TreeSet<>();

        names.addAll(Set.of("Eko", "Kurniawan", "Khannedy", "Programmer", "Zaman", "Now"));

        NavigableSet<String> nameReverse = names.descendingSet();
        NavigableSet<String> kurniawan = names.headSet("Kurniawan", true);
        for (var name : kurniawan) {
            System.out.println(name);
        }

        NavigableSet<String> imutable = Collections.unmodifiableNavigableSet(names);
//        imutable.add("ups");
    }
}
