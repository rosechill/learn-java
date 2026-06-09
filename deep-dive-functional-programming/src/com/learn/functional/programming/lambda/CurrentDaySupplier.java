package com.learn.functional.programming.lambda;

import java.time.LocalDate;
import java.util.function.Supplier;

public class CurrentDaySupplier {

    public static String getCurrentDayNameSupplier() {
        Supplier<String> getCurrentDay = () -> LocalDate.now().getDayOfWeek().name();
        String something = getCurrentDay.get();
        System.out.println("Current day " + getCurrentDay.get());
        return something;
    }

    public static void main(String[] args) {
        getCurrentDayNameSupplier();
    }
}
