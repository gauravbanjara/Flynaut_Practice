package Interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class SecondLargestNumber {
    public static void main(String[] args) {
        int [] arr = {25, 3, 98, 45, 63, 87, 35};

        Optional<Integer> second = Arrays.stream(arr)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        System.out.println("using streams : "+second.get());

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;


        for (int num : arr){
            if (num > largest){
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        System.out.println("Normal loop : "+secondLargest);
    }
}
