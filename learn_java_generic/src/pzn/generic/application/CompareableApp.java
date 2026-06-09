package pzn.generic.application;

import pzn.generic.Person;

import java.util.Arrays;

public class CompareableApp {
    public static void main(String[] args) {

        Person[] people = {
                new Person("Eko", "Indoensia"),
                new Person("Budi", "Indoensia"),
                new Person("Joko", "Indoensia"),
        };

        Arrays.sort(people);

        System.out.println(Arrays.toString(people));
    }
}
