package com.learn.newapi;

import java.time.ZoneId;
import java.util.Set;

public class ZoneIDListDemo {

    public static void main(String[] args) {
        Set<String> zoneIds = ZoneId.getAvailableZoneIds();

        zoneIds.forEach(System.out::println);
    }

}
