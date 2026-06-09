package com.learn.functional.programming.lambda;

import java.util.ArrayList;
import java.util.List;

public class Exercise {
    public static void main(String[] args) {
        transformStringList();
    }

    // Method to apply string transformation
    public static List<String> transformStringList() {
        List<String> words = List.of("hello", "world", "java", "lambda");
        List<String> result = new ArrayList<>();

        // Write your logic below
        for (var word : words) {
            StringTransformer stringTransformer = (w) -> w.toUpperCase();
            result.add(stringTransformer.transform(word));
        }
        System.out.println(result);
        return result;
    }
}
