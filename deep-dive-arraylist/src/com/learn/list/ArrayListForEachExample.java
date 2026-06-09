package com.learn.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListForEachExample {

    public static void main(String[] args) {
        List<String> countryNames = new ArrayList<>();
        countryNames.add("India");
        countryNames.add("Canada");
        countryNames.add("USA");
        countryNames.add("Germany");
        countryNames.add("India");

        //basic approach
        for(String country: countryNames) {
            System.out.println(country);
        }
    }
}
