package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDistinctEle {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(6, 7, 2, 3, 8,6,8,9,6,4,2,7);
        // 1st approach
//        Set<Integer> unique = numbers.stream()
//                .collect(Collectors.toSet());
        List<Integer> unique = numbers.stream()
                .distinct()
                .toList();
        System.out.println(unique);
    }
}

