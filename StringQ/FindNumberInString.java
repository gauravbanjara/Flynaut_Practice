package StringQ;

public class FindNumberInString {
    public static void main(String[] args) {
        String str = "gaurav3banjara123";

        for (char ch : str.toCharArray()){
            if (!(ch >= 'a' && ch <= 'z')){
                System.out.println(ch);
            }
        }
    }
}
