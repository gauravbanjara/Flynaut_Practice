package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class FindSecondHighestEle {
    public static void main(String[] args) {
        List<Integer> number = Arrays.asList(8, 4,  52, 67, 9,78, 96, 41, 12,3,5);
        Optional<Integer> first = number.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        System.out.println(first.get());
    }
}
