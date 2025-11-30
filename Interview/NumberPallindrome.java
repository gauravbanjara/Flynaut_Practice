package Interview;

public class NumberPallindrome {
    public static void main(String[] args) {
        int n = 121;
        int num = n;
        int rev = 0;

        while(num != 0){
            int a = num % 10;
            rev = rev * 10 + a;
            num = num / 10;
        }
        if (n == rev)
            System.out.println("numbers are palindrome");
    }
}
