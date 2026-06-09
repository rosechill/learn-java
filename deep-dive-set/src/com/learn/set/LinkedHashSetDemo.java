package com.learn.set;

import java.util.LinkedHashSet;
import java.util.SequencedSet;

public class LinkedHashSetDemo {

    public static void main(String[] args) {
        var visitedCountries = new LinkedHashSet<String>();
        visitedCountries.add("India");
        visitedCountries.add("USA");
        visitedCountries.add("Dubai");
        visitedCountries.add("Singapore");
        visitedCountries.add("France");

        System.out.println(visitedCountries);

        for (String countryName : visitedCountries) {
            System.out.println(countryName);
        }

        SequencedSet<String> reversedVisitedCountry = visitedCountries.reversed();
        System.out.println(reversedVisitedCountry);
    }
}
