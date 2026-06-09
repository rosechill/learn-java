package pgn.collection;

import java.util.Deque;
import java.util.LinkedList;

public class DequeApp {
    public static void main(String[] args) {

        Deque<String> rename = new LinkedList<>();

        rename.offerFirst("Bagas");
        rename.offerFirst("Adytia");
        rename.offerFirst("Cudianto");

        for (var value : rename) {
            System.out.println(value);
        }

    }
}
