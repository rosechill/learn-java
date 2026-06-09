package com.learn.datetime;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class CalenderDemo {

    public static void main(String[] args) {
        Calendar currentDate = Calendar.getInstance();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(2100, Calendar.JANUARY, 1);
        System.out.println(currentDate);
        Date currentDateObj = currentDate.getTime();
        System.out.println(currentDateObj);

        Date currentDateObj1 = gregorianCalendar.getTime();
        System.out.println(currentDateObj1);

        int year = gregorianCalendar.get(Calendar.YEAR);
        int month = gregorianCalendar.get(Calendar.MONTH);
        int date = gregorianCalendar.get(Calendar.DATE);
        int hours = gregorianCalendar.get(Calendar.HOUR);
        int minutes = gregorianCalendar.get(Calendar.MINUTE);
        int seconds = gregorianCalendar.get(Calendar.SECOND);
        int milliSeconds = gregorianCalendar.get(Calendar.MILLISECOND);

        System.out.printf("Current Date and Time: %04d-%02d-%02d %02d:%02d:%02d:%04d%n",
                year, month, date, hours, minutes, seconds, milliSeconds);

        gregorianCalendar.set(Calendar.YEAR, 2101);
        gregorianCalendar.set(Calendar.MONTH, Calendar.FEBRUARY);

        Date currentDateObj2 = gregorianCalendar.getTime();
        System.out.println(currentDateObj2);

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");
        String formattedDate = dateFormat.format(gregorianCalendar.getTime());
        System.out.println(formattedDate);

        gregorianCalendar.add(Calendar.HOUR, 2);
        formattedDate = dateFormat.format(gregorianCalendar.getTime());
        System.out.println(formattedDate);

        gregorianCalendar.add(Calendar.MONTH, -3);
        formattedDate = dateFormat.format(gregorianCalendar.getTime());
        System.out.println(formattedDate);

        boolean isLeapYear = gregorianCalendar.isLeapYear(2026);
        System.out.println(isLeapYear);
    }

}
