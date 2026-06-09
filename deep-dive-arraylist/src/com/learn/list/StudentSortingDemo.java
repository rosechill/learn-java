package com.learn.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class StudentSortingDemo {

    public static void main(String[] args) {
        var students = new ArrayList<Student>();
        students.add(new Student("John", 170, 92));
        students.add(new Student("Smith", 168, 92));
        students.add(new Student("Will", 170, 99));
        students.add(new Student("Madan", 114, 98));

        System.out.println(students);
        Collections.sort(students);
        System.out.println(students);
    }
}
