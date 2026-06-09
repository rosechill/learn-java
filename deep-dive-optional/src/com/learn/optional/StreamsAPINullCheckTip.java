package com.learn.optional;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class StreamsAPINullCheckTip {

    public static void main(String[] args) {
        List<String> countryNames = Arrays.asList("USA", "India", null, "Canada", null, "UK", null, null, "Germany");
        List<String> capitalNames = countryNames.stream()
                .filter(Objects::nonNull)
                .map(String::toUpperCase).toList();
        System.out.println(capitalNames);
    }

}
