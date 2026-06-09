package pzn.classes;

import java.util.Calendar;
import java.util.Date;

public class DateApp {
    public static void main(String[] args) {
        Date date = new Date();

        System.out.println(date);

        Calendar calender = Calendar.getInstance();
        calender.set(Calendar.YEAR, 2000);
        calender.set(Calendar.MONTH, Calendar.JANUARY);
        calender.set(Calendar.HOUR_OF_DAY, 10);

        Date result = calender.getTime();
        System.out.println(result);
    }
}
