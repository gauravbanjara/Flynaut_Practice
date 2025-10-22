package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionByOddAndEven {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(6, 5, 2, 3, 4, 8, 9, 4, 7);
        Map<Boolean, List<Integer>> collect = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("Even : "+collect.get(true));
        System.out.println("Odd : "+collect.get(false));

    }
}

