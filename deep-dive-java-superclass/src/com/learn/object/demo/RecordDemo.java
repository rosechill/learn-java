package com.learn.object.demo;

import java.lang.reflect.RecordComponent;

public class RecordDemo {

    public static void main(String[] args) {
        PersonRecord personRecord = new PersonRecord("John", "Doctor");
        System.out.println(personRecord.name());
        System.out.println(personRecord.occupation());

        Class personClass = personRecord.getClass();
        System.out.println(personClass);
        System.out.println(personClass.getRecordComponents());
        RecordComponent[] recordComponents = personClass.getRecordComponents();

        for (RecordComponent r: recordComponents) {
            System.out.println(r.toString());
        }
    }
}
