package Streams;

import java.util.Arrays;
import java.util.List;
public class SquareOfNumbers {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(6, 5, 2, 3, 4);

        List<Integer> square = numbers.stream()
                .map(n -> n * n)
                .toList();
        System.out.println(square);
    }
}
