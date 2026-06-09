package com.learn.map;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

    public static void main(String[] args) {
//        Map<String, String> countryMap = new HashMap<>();
        var countryMap = new HashMap<String, String>();
        countryMap.put("India", "New Delhi");
        countryMap.put("USA", "Washington, DC");
        countryMap.put("France", "Paris");
        countryMap.put(null, null);
        countryMap.remove(null);
        System.out.println(countryMap);
        System.out.println(countryMap.size());
        System.out.println(countryMap.get("India"));
    }
}
