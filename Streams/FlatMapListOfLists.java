package Streams;

import java.util.Arrays;
import java.util.List;

public class FlatMapListOfLists {
    public static void main(String[] args) {
        List<List<Integer>> number = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(8, 6, 4),
                Arrays.asList(2, 6, 7)
        );

        List<Integer> list = number.stream()
                .flatMap(List::stream)
                .toList();
        System.out.println(list);
    }
}
