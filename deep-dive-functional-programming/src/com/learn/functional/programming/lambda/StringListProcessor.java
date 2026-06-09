package com.learn.functional.programming.lambda;

import java.util.List;
import java.util.function.Consumer;

public class StringListProcessor {
    public static void convertAndPrint(List<String> inputString) {
        Consumer<String> appendInputAddSlashN = input -> System.out.println(input.toUpperCase() + "\\n");
        inputString.forEach(appendInputAddSlashN);
    }

    public static void main(String[] args) {
        List<String> strings = List.of("apple", "banana", "carrot");
        convertAndPrint(strings);
    }
}
