package PracticeQuestions;

public class Fibbonacchi {
    public static void main(String[] args) {
        int n = 10;
        int a = 0, b = 1, temp = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println(temp);
            temp = a+b;
            a = b;
            b = temp;
        }
    }
}