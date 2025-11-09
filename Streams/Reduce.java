package Streams;

import java.util.Arrays;
import java.util.List;


public class Reduce {
    public static void main(String[] args) {
        List<Integer> number = Arrays.asList(1, 2, 3, 6, 5, 8, 9, 7);
        int sum = number.stream()
                .reduce(0,(a,b) -> a + b);
        System.out.println(sum);

    }
}
