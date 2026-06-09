package com.learn.set;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {

    public static void main(String[] args) {
        Set<String> visitedCountries = new HashSet<>();
        visitedCountries.add("India");
        visitedCountries.add("USA");
        visitedCountries.add("Dubai");
        visitedCountries.add("Singapore");
        visitedCountries.add("France");
        visitedCountries.add("India");
        System.out.println(visitedCountries);
        System.out.println(visitedCountries.size());

        boolean isDubai = visitedCountries.contains("India");
        System.out.println(isDubai);

        boolean isRemoved = visitedCountries.remove("Singapore");
        System.out.println(isRemoved);
        System.out.println(visitedCountries);

    }

}
