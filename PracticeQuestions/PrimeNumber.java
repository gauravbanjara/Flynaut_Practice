package PracticeQuestions;

import java.util.Scanner;

public class PrimeNumber {
    static String checkPrime(int n){
        if (n < 2)
           return "Not prime!";
        for (int i = 2; i <= n/i; i++) {
            if (n % i == 0)
               return "Not Prime !";
        }
        return "prime number";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        System.out.println(checkPrime(n));
    }
}
