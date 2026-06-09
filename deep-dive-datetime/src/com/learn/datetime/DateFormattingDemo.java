package com.learn.datetime;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateFormattingDemo {

    public static void main(String[] args) throws ParseException {
        Date currentDate = new Date();
        System.out.println(currentDate); //Sun May 31 21:39:14 WIB 2026
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");
        String formattedDate = dateFormat.format(currentDate); //2026-05-31 21:41:12
        System.out.println(formattedDate);

        SimpleDateFormat dateFormat1 = new SimpleDateFormat("MM/dd/yyyy");
        String formattedDate1 = dateFormat1.format(currentDate); //05/31/2026
        System.out.println(formattedDate1);

        String dateString = "2100-09-26 14:30:00";
        SimpleDateFormat dateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date parsedDate = dateFormat2.parse(dateString);
        System.out.println(parsedDate);

    }

}
