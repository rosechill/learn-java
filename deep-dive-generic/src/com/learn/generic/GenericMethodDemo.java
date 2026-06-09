package com.learn.generic;

public class GenericMethodDemo {

    public static void main(String[] args) {
        String[] stringArray = {"Hello", "World"};
        printArray(stringArray);

        Integer[] IntegerArray = {1, 2, 3, 4, 5};
        printArray(IntegerArray);
    }

    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.println(element);
        }
    }
}
