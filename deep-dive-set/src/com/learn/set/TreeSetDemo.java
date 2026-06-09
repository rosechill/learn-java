package com.learn.set;

import java.util.TreeSet;

public class TreeSetDemo {

    public static void main(String[] args) {
        TreeSet<String> treeSet = new TreeSet<>();
        treeSet.add("India");
        treeSet.add("USA");
        treeSet.add("Germany");
        treeSet.add("France");
        treeSet.add("Paris");

        System.out.println(treeSet);
        treeSet.remove("Germany");
        System.out.println("after removal : " + treeSet);
        System.out.println("size : " + treeSet.size());
        System.out.println("Is india present in treeset : " + treeSet.contains("India"));
        System.out.println("First element in treeset : " + treeSet.getFirst());
        System.out.println("Last element in treeset : " + treeSet.getLast());
        System.out.println("reversed in treeset : " + treeSet.reversed());

    }
}
