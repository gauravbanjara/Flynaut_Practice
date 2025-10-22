package Streams;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentCharInString {
    public static void main(String[] args) {
        String str = "gaurav";
        Map<Character, Long> result = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        List<Map.Entry<Character, Long>> list = result.entrySet()
                .stream()
                .filter(c -> c.getValue() > 1)
                .toList();

        System.out.println(list);
        System.out.println(result);
    }
}
