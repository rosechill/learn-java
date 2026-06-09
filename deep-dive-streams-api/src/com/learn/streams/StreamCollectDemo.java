package com.learn.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamCollectDemo {

    public static void main(String[] args) {
        List<String> departmentList = new ArrayList<>();
        departmentList.add("Supply");
        departmentList.add("HR");
        departmentList.add("Sales");
        departmentList.add("Marketing");

        List<String> newDepartmentList = departmentList.stream()
                .filter(word -> word.startsWith("S"))
                .collect(Collectors.toList());

        newDepartmentList.forEach(System.out::println);

        Long totalCount = departmentList.stream()
                .filter(word -> word.startsWith("S"))
                .collect(Collectors.counting());
        System.out.println(totalCount);


        Set<String> newDepartmentList2 = departmentList.stream()
                .filter(word -> word.startsWith("S"))
                .collect(Collectors.toSet());
        newDepartmentList2.forEach(System.out::println);
    }
}
