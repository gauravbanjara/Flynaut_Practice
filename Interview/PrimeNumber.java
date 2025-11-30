package Interview;

public class PrimeNumber {
    public static void main(String[] args) {
        int n = 9;
        if (n < 2) {
            System.out.println("not prime");
            return;
        }

        for (int i = 2; i <= n/i; i++) {
            if (n % i == 0) {
                System.out.println("not prime");
               return;
            }else
                System.out.println("prime number");
        }
    }
}
