package com.learn.newapi;

import java.time.Instant;
import java.time.LocalDateTime;

public class Testing {

    public static void main(String[] args) {
        LocalDateTime localDateTime = LocalDateTime.now();
        Instant instantTime = Instant.now();
        System.out.println(localDateTime);
        System.out.println(instantTime);
    }

}