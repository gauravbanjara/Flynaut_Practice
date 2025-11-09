package IJP;

public class FirstNonRepeatingChar {
    public static void firstNonRepeatingCharWithoutCF(String str) {
        char[] arr = str.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j] && i != j) {
                    count++;
                    break; // no need to continue if a duplicate is found
                }
            }
            if (count == 0) {
                System.out.println("First non-repeating char: " + arr[i]);
                return;
            }
        }
        System.out.println("No non-repeating character found.");
    }

    public static void main(String[] args) {
        String str = "fffjjooyfcdf";
        firstNonRepeatingCharWithoutCF(str);
    }
}
