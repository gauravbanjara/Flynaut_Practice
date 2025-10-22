package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupListOfWordsByTheirLength {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("mango", "banana", "berry", "apple", "pineapple", "grep");
        Map<Integer, List<String>> output = words.stream()
                .collect(Collectors.groupingBy(String::length));

        System.out.println(output);

    }

}
