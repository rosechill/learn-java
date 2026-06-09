package com.learn.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {

    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<Integer>();
        List<Character> characters = new ArrayList<Character>();
        var doubleNums = new ArrayList<Double>();
        List<String> countryNames = new ArrayList<String>();

        countryNames.add("India");
        countryNames.add("Canada");
        countryNames.add("USA");
        countryNames.add("Germany");
        countryNames.add("India");
        System.out.println(countryNames.size());
        System.out.println(countryNames);

        countryNames.add(1, "France");
        countryNames.set(4, "Spain");
        countryNames.remove(5);
        String firstElement = countryNames.getFirst();
        String lastElement = countryNames.getLast();
        System.out.println(countryNames);
    }
}
