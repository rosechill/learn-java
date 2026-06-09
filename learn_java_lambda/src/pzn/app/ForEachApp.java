package pzn.app;

import java.util.List;
import java.util.function.Consumer;

public class ForEachApp {
    public static void main(String[] args) {

        List<String> list = List.of("Eko", "Kurniawan", "khanedi");

        // for loop
        for (var value: list) {
            System.out.println(value);
        };

        System.out.println("\n");

        //foreach anonymous class
        list.forEach(new Consumer<String>() {
            @Override
            public void accept(String value) {
                System.out.println(value);
            }
        });

        System.out.println("\n");

        //lambda
        list.forEach(value -> System.out.println(value));

        System.out.println("\n");

        //lambda method reference
        list.forEach(System.out::println);
    }
}
