package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOccurenceOfEachEle {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("mango", "banana", "berry", "apple", "pineapple", "apple", "banana", "apple");
        Map<String, Long> occurence = words.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(occurence);

    }
}
