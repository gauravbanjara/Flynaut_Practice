package Streams;

import java.util.Arrays;
import java.util.List;

public class FindMinNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(6, 5, 2, 3, 4);
        Integer min = numbers.stream()
                .reduce(Integer.MAX_VALUE, (a, b) -> Integer.min(a, b));
        System.out.println(min);
    }
}
