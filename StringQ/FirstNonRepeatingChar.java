package StringQ;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        String str = "aabbkjliwugsmutccnn";
        char[] arr = str.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j] && i!=j) {
                    count++;
                    break;
                }
            }
            if (count == 0){
                System.out.println("Non repeating char : " + arr[i]);
                break;
            }
        }
    }
}
