package IJP;

import java.util.*;

public class SquarOfNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(2,4,6,1,3,9);

        List<String> names = Arrays.asList("gaurav", "banjara", "mahi", "jadhav", "mukesh", "banjara");
        System.out.println(names);

        numbers.stream()
                .map(n-> n * n)
                .forEach(System.out::println);

        Optional<Integer> SecondHighest = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        System.out.println(SecondHighest.get());

    }
}
