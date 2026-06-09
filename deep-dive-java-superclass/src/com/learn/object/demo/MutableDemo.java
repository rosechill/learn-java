package com.learn.object.demo;

public class MutableDemo {

    public static void main(String[] args) {
        MutablePerson mutablePerson = new MutablePerson("John", "Software Engineer");
        System.out.println(mutablePerson.getName());
        System.out.println(mutablePerson.getOccupation());

        mutablePerson.setName("john rename");
        System.out.println(mutablePerson.getName());
    }
}
