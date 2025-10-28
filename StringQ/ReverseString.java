package StringQ;

public class ReverseString {
    public static void main(String[] args) {
        String str = "gaurav banjara";
        StringBuilder result = new StringBuilder();
        for (int i = str.length()-1; i >= 0 ; i--) {
            result.append(str.charAt(i));
        }
        System.out.print(result);
    }
}
