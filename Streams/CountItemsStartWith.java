package Streams;

import java.util.Arrays;
import java.util.List;

public class CountItemsStartWith {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("gaurav","mahi", "gauri", "rahul", "mukesh");
        long count = names.stream()
                .filter(name -> name.startsWith("m"))
                .count();
        System.out.println(count);
    }
}
