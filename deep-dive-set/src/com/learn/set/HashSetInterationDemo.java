package com.learn.set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetInterationDemo {

    public static void main(String[] args) {
        Set<String> superpowers = new HashSet<>();

        // superheroes
        superpowers.add("Invisibility");
        superpowers.add("Teleportation");
        superpowers.add("Mind Reading");
        superpowers.add("Super Strength");
        superpowers.add("Time Travel");

        //vilain
        superpowers.add("Laser Vision");
        superpowers.add("Weather Manipulation");
        superpowers.add("Telekinesis");
        superpowers.add("Shape-Shifting");
        superpowers.add("Chaos Induction");
//
//        for (String superpower : superpowers) {
//            System.out.println(superpower.toUpperCase());
//        }
//
//        Iterator<String> iterator = superpowers.iterator();
//
//        while (iterator.hasNext()) {
//            String superPower = iterator.next();
//            System.out.println(superPower.toLowerCase());
//        }

        removeVowelWords();
    }

    public static Set<String> removeVowelWords() {
        Set<String> fruits = new HashSet<>();
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("orange");
        fruits.add("lynx");
        fruits.add("grape");

        Iterator<String> iterator = fruits.iterator();
        Character[] vowels = {'a', 'i', 'i', 'e', 'o'};

        while (iterator.hasNext()) {
            String fruitsIterator = iterator.next();
            for (Character vowel : vowels) {
                if (fruitsIterator.contains(vowel.toString())) {
                    iterator.remove();
                    break;
                }
            }
        }

        System.out.println(fruits);
        return fruits;
    }
}
