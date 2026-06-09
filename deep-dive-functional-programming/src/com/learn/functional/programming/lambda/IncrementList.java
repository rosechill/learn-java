package com.learn.functional.programming.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.function.UnaryOperator;

public class IncrementList {
    public static List<Integer> incrementList(List<Integer> numbers, int incrementValue) {

        // Define a lambda expression using the UnaryOperator functional interface
        UnaryOperator<Integer> incrementList = (number) -> number + incrementValue;

        // Apply the lambda expression to each integer in the list
        return numbers.stream().map(incrementList).toList();
    }

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println(incrementList(nums, 3));
    }
}
