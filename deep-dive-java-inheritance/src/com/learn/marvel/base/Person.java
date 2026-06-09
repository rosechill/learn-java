package com.learn.marvel.base;

public class Person {
    protected String name;
    protected int age;

    private void calculateAge(int year) {
        System.out.println("Age method");
    }

    public void eat(String food) {
        System.out.println("Person is eating the food: " + food);
    }

    public void walk() {
        System.out.println("Person is Walking");
    }

    public void sleep() {
        System.out.println("Person is Sleeping");
    }
}
