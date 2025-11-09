package Streams;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseEachWordWithStream {
    public static void main(String[] args) {
        String str = "my name is gaurav banjara";

        String result = Arrays.stream(str.split(" "))
                .map(string -> new StringBuilder(string).reverse().toString())
                .collect(Collectors.joining(" "));

        System.out.println(result);

    }
}
