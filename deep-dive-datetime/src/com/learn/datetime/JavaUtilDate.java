package com.learn.datetime;

import java.util.Date;

public class JavaUtilDate {

    public static void main(String[] args) {
        Date currentDate = new Date(); // curent date and time value
        currentDate.setYear(200);
        System.out.println(currentDate);

        long timeInMs = currentDate.getTime();
        System.out.println(timeInMs);

        Date futureDate = new Date(200, 8, 26, 15, 38,1);
        System.out.println(futureDate);
        long timeinMs1 = futureDate.getTime();
        Date date = new Date(timeinMs1+ 86400000);
        System.out.println(date);

        boolean isAfter = futureDate.after(date);
        System.out.println(isAfter);
    }

}
