package com.learn.datetime;

import java.util.TimeZone;

public class TimeZoneIdsList {

    public static void main(String[] args) {
        String[] timeZoneIds = TimeZone.getAvailableIDs();

        for (String timezoneId : timeZoneIds) {
            System.out.println(timezoneId);
        }
    }

}
