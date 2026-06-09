package com.learn.generic;

import java.util.ArrayList;
import java.util.List;

public class LowerBondWildCardDemo {

    public static void main(String[] args) {
        addNumbers(new ArrayList<>());
    }

    public static void addNumbers(List<? super Integer> list) {
        for (int i = 0; i < 10; i++) {
            list.add(i);
        }
//        list.add(3.14);
        System.out.println(list);
    }
}
