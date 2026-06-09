package com.learn.method.reference;

import java.util.List;

public class ClassMethodRefrence {

    public static void main(String[] args) {
        var list = List.of("Suppy", "HR", "Sales", "Marketing");
        list.forEach(System.out::println);
    }

}
