package com.learn.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamFilterOperationDemo {

    public static void main(String[] args) {
        List<String> departmentList = new ArrayList<>();
        departmentList.add("Supply");
        departmentList.add("HR");
        departmentList.add("Sales");
        departmentList.add("Marketing");

        departmentList.stream()
                .map(w -> w.toUpperCase())
                .filter(w -> w.startsWith("S"))
                .forEach(System.out::println);

        System.out.println("================");
        System.out.println(departmentList);
        Stream<String> result = departmentList.stream()
                .map(w -> w.toUpperCase())
                .filter(w -> w.startsWith("S"));

        result.forEach(w-> System.out.println(w));
    }
}
