package com.learn.functional.programming.lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringLengthTransformer {
    public static List<Integer> transformStringLengths(List<String> strings) {
        Function<String, Integer> countString = (input) -> input.length();
        List<Integer> result = new ArrayList<>();
        for (var string : strings) {
            result.add(countString.apply(string));
        }
        return result;
    }

    public static List<Integer> transformStringLengths2(List<String> strings) {
        Function<String, Integer> countString = String::length;
        return strings.stream().map(countString).collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> words = List.of("hello", "world", "java", "lambda");

        System.out.println(transformStringLengths(words));
        System.out.println(transformStringLengths2(words));
    }
}
