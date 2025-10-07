package Streams;

import java.util.Arrays;
import java.util.List;

public class FindAvgOfEle {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(8, 6, 5, 2, 3, 4);
        Double average = numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                        .orElse(0.0);
        System.out.println(average);
    }
}
