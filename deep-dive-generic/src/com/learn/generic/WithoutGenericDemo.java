package com.learn.generic;

import java.util.ArrayList;
import java.util.List;

public class WithoutGenericDemo {

    public static void main(String[] args) {
        ArrayList list = new ArrayList();
        list.add("Hello");
        list.add(1);
        list.add(true);
        System.out.println(list);

        String greeting = (String) list.get(0);
        int number = (Integer) list.get(1);
        boolean flag = (Boolean) list.get(2);

        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Hello");
//        list1.add(1);
//        list1.add(true);
        System.out.println(list);

        String greeting1 = list1.get(0);
//        int number = (Integer) list1.get(1);
//        boolean flag = (Boolean) list1.get(2);
    }

    public static List createMixedList() {

        // Create a list to store mixed types of objects
        ArrayList list = new ArrayList();
        list.add("Hello");
        list.add(123);
        list.add(3.14);
        list.add(true);
        return list;

    }
}
