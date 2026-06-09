package com.learn.enumeration;

import java.util.EnumSet;

public class EnumSetDemo {

    public static void main(String[] args) {
        EnumSet<Day> allDays = EnumSet.allOf(Day.class);

        for (Day day : allDays) {
            System.out.println(day);
        }

        System.out.println("==========");

        EnumSet<Day> someDays = EnumSet.of(Day.MONDAY, Day.TUESDAY, Day.WEDNESDAY);
        for (Day day : someDays) {
            System.out.println(day);
        }

        System.out.println("==========");

        EnumSet<Grades> passGrades = EnumSet.range(Grades.A, Grades.C);
        for (Grades grade : passGrades) {
            System.out.println(grade);
        }

        System.out.println("==========");
        EnumSet<Grades> failGrades = EnumSet.complementOf(passGrades);
        for (Grades grade : failGrades) {
            System.out.println(grade);
        }
    }
}
