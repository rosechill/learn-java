package com.learn.functional.programming.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class PredicateDemo {

    public static void main(String[] args) {
        Predicate<Integer> isEven = (num) -> num % 2 == 0;
        System.out.println(isEven.test(16));
        System.out.println(isEven.test(11));

        Predicate<Integer> isGreaterThan50 = (num) -> num > 50;
        System.out.println(isGreaterThan50.test(50));
        System.out.println(isGreaterThan50.test(51));

        System.out.println(isEven.and(isGreaterThan50).test(500));
        System.out.println(isEven.or(isGreaterThan50).test(40));

        System.out.println(isEven.negate().test(63)); // true

        Predicate<Integer> isOdd = Predicate.not(isEven);
        System.out.println(isOdd.test(4));

        Predicate<String> checkEqulity = Predicate.isEqual("Eazy Bytes");
        System.out.println(checkEqulity.test("Bagas"));

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evenList = list
                .stream()
                .filter(isEven)
                .collect(Collectors.toList());
        System.out.println(evenList);
    }

}
