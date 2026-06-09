package com.learn.newapi;

import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

public class ZonedDateTimeDemo {

    public static void main(String[] args) {
        ZoneId zone = ZoneId.of("Asia/Jakarta");
        ZoneId destZone = ZoneId.of("America/Chicago");

        ZonedDateTime jakartaDateTime = ZonedDateTime.now(zone);
        ZonedDateTime chicagoDateTime = jakartaDateTime.withZoneSameInstant(destZone);
        System.out.println(jakartaDateTime);
        System.out.println(chicagoDateTime);

        ZoneOffset offset = ZoneOffset.ofHours(2);
        ZoneOffset destOffset = ZoneOffset.ofHours(-8);

        ZonedDateTime utc2DateTime = ZonedDateTime.now(offset);
        ZonedDateTime utcDestDateTime = jakartaDateTime.withZoneSameInstant(destOffset);
        System.out.println(utc2DateTime);
        System.out.println(utcDestDateTime);
    }

}