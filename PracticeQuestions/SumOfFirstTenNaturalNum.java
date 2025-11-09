package PracticeQuestions;

import java.util.stream.IntStream;

public class SumOfFirstTenNaturalNum {
    public static void main(String[] args) {

        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum = sum + i;
        }

        int n = 10;


        int sum1 = IntStream.rangeClosed(1, 10).sum();

        System.out.println(sum);
        System.out.println("the sum of first "+n+" natural number is : "+sum1);
    }
}
