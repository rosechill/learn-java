package com.learn.map;

import java.util.*;

public class HashMapIterationDemo {

    public static void main(String[] args) {
        var countryMap = new HashMap<String, String>();
        countryMap.put("India", "New Delhi");
        countryMap.put("USA", "Washington, DC");
        countryMap.put("France", "Paris");
        approach1(countryMap);
        System.out.println("---");
        approach2(countryMap);
        System.out.println("---");
        approach3(countryMap);

        wordsLength();
    }

    public static void approach1(HashMap<String, String> countryMap) {
        Set<String> keys = countryMap.keySet();
        Iterator<String> iterator = keys.iterator();
        while (iterator.hasNext()) {
            String key = iterator.next();
            String capital = countryMap.get(key);
            System.out.println(key + ": " + capital);
        }

//        for (String key : keys) {
//            String capital = countryMap.get(key);
//            System.out.println(key + ": " + capital);
//        }
    }

    public static void approach2(HashMap<String, String> countryMap) {
        Set<Map.Entry<String, String>> entries = countryMap.entrySet();
        Iterator<Map.Entry<String, String>> iterator = entries.iterator();

//        while (iterator.hasNext()) {
//            Map.Entry<String, String> entry = iterator.next();
//            String key = entry.getKey();
//            String capital = entry.getValue();
//            System.out.println(key + ": " + capital);
//        }

        for (Map.Entry<String, String> entry : entries) {
            String key = entry.getKey();
            String capital = entry.getValue();
            System.out.println(key + ": " + capital);
        }
    }

    public static void approach3(HashMap<String, String> countryMap) {
        Collection<String> values = countryMap.values();
        for (String entry : values) {
            System.out.println(entry);
        }
    }

    public static Map<String, Integer> wordsLength() {

        List<String> words = List.of("apple", "banana", "orange", "grape", "kiwi");
        var countryMap = new HashMap<String, Integer>();

        for (String word: words) {
            countryMap.put(word, word.length());
        }

        System.out.println(countryMap);
        return countryMap;
    }
}
