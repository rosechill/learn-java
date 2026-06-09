package com.learn.newapi;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;

public class GetPlusMinusMethods {

    public static void main(String[] args) {
        LocalDate localDate = LocalDate.of(2015, 3, 18);
        int year = localDate.getYear();
        Month month = localDate.getMonth();
        int day = localDate.getDayOfMonth();
        DayOfWeek dayOfWeek = localDate.getDayOfWeek();
        System.out.println();

        LocalDateTime localDateTime = LocalDateTime.now();
        int hour = localDateTime.getHour();

        LocalDate ld1 = localDate.plusDays(6);
        LocalDate ld2 = localDate.plusMonths(6);
        LocalDate ld3 = localDate.plusYears(6);


        LocalDate ld4 = localDate.minusDays(6);
        LocalDate ld5 = localDate.minusMonths(6);
        LocalDate ld6 = localDate.minusYears(6);

        System.out.println(ld1);
        System.out.println(ld2);
        System.out.println(ld3);
        System.out.println(ld4);
        System.out.println(ld5);
        System.out.println(ld6);
    }

}
