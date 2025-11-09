package Streams;

public class SumOfDegitsUsingStream {
    public static void main(String[] args) {
        int n = 123654;
        int sum = 0;
        while (n > 0){
            sum = sum + n%10;
            n = n/10;
        }

      // using streams
//        int sum = String.valueOf(n)
//                .chars()
//                .map(Character::getNumericValue)
//                .sum();

        System.out.println("Sum of the digits : "+sum);
    }
}
