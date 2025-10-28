package StringQ;

public class ReverseWordInString {
    public static void main(String[] args) {
        String str = "i love my india";
        String [] arr = str.split(" ");

        int start = 0;
        int end = arr.length-1;

        while (start < end){
            String temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
        String s = String.join(" ",arr);
        System.out.println(s);
    }
}
