package com.learn.object.demo;

public record PersonRecord(String name, String occupation) {

    public static String country = "usa";

    public PersonRecord {
        if (name == null || occupation == null) {
            throw new IllegalArgumentException();
        }
    }
}
