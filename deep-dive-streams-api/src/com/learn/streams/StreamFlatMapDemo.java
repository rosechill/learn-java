package com.learn.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamFlatMapDemo {

    public static void main(String[] args) {
        String[] arrayOfWords = {"Eazy", "Bytes"};

        Stream<String> streamOfWords = Arrays.stream(arrayOfWords);

        Stream<String[]> streamsOfLetters = streamOfWords.map(word -> word.split(""));
        streamsOfLetters.flatMap(Arrays::stream).forEach(System.out::println);

        List<Person> persons = Arrays.asList(new Person("Alice", Arrays.asList("123", "456")),
                new Person("Bob", Arrays.asList("789", "110", "220")));

        List<List<String>> mapResult = persons.stream().map(Person::getPhoneNumbers).collect(Collectors.toList());
        System.out.println(mapResult);

        List<String> flatMapResult = persons.stream().flatMap(person -> person.getPhoneNumbers().stream()).collect(Collectors.toList());
        System.out.println(flatMapResult);
    }

}
