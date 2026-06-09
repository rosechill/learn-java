package com.learn.functional.programming.lambda;

import java.time.LocalDate;
import java.util.function.Supplier;

public class SupplierDemo {

    public static void main(String[] args) {
        Supplier<Integer> getCurrentMonth = () -> LocalDate.now().getMonthValue();
        System.out.println(getCurrentMonth.get());

        Supplier<Integer> getCurrentDay = () -> LocalDate.now().getDayOfMonth();
        System.out.println(getCurrentDay.get());

        Supplier<String> getCurrentDayName = () -> LocalDate.now().getDayOfWeek().name();
        System.out.println(getCurrentDayName.get());

    }

}
