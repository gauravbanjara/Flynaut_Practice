package Streams;

import java.util.Arrays;
import java.util.List;

public class ProductAndSum {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(8, 6, 5, 2, 3, 4);
        int product = numbers.stream()
                .reduce(1,(a,b)-> a * b);
//                .reduce(0,(a,b)-> a + b);
        System.out.println(product);
    }
}
