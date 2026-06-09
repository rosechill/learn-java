package com.learn.list;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class SortingDemo {

    public static void main(String[] args) {
        var countryNames = new LinkedList<String>();
        countryNames.add("India");
        countryNames.add("Canada");
        countryNames.add("USA");
        countryNames.add("Germany");
        countryNames.add("India");

        for (String countryName : countryNames) {
            System.out.println(countryName.toUpperCase());
        }

        System.out.println("--------------------");

        Iterator<String> iterator = countryNames.iterator();

        while (iterator.hasNext()) {
            String countryName = iterator.next();
            System.out.println(countryName.toLowerCase());
        }

        System.out.println("--------------------");

        ListIterator<String> listIterator = countryNames.listIterator();

        while (listIterator.hasNext()) {
            String countryName = listIterator.next();
            System.out.println(countryName);
        }

    }
}
