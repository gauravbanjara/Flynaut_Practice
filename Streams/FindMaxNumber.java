package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class FindMaxNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(6, 5, 2, 3, 4);
        Integer max = numbers.stream()
                .reduce(0,(a,b)-> Integer.max(a,b));
        System.out.println(max);

        Optional<Integer> Max = numbers.stream()
                .max(Comparator.naturalOrder());
        System.out.println(Max.get());

    }
}
