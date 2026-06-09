package com.learn.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortingDemo {

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(7);
        numbers.add(47);
        numbers.add(43);
        numbers.add(42);
        numbers.add(44);
        numbers.add(1);
        numbers.add(7);
        numbers.add(3);
        numbers.add(4);
        numbers.add(6);

        System.out.println(numbers);
        Collections.sort(numbers);
        System.out.println(numbers);

        Collections.sort(numbers, Comparator.reverseOrder());
        System.out.println(numbers);

        var countires = new ArrayList<String>();
        countires.add("India");
        countires.add("USA");
        countires.add("Japan");
        countires.add("France");
        countires.add("Canade");

        System.out.println(countires);
        Collections.sort(countires);

        countires.sort(Comparator.naturalOrder());
        System.out.println(countires);
        Collections.sort(countires, Comparator.reverseOrder());
        System.out.println(countires);

        System.out.println("----------------------------------");
        var countires1 = new ArrayList<String>();
        countires1.add("India");
        countires1.add("USA");
        countires1.add("Japan");
        countires1.add("France");
        countires1.add("Canade");
//        countires1.sort(new LastCharComparator());
        Collections.sort(countires1, new LastCharComparator());
        System.out.println(countires1);



    }
}
