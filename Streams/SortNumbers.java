package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortNumbers {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(6, 5, 2, 3, 4, 2, 4, 6, 8, 7, 5);
        List<Integer> list = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(list);
    }

}
