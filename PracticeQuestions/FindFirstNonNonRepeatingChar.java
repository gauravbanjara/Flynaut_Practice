package PracticeQuestions;

import java.util.LinkedHashMap;
import java.util.Map;

public class FindFirstNonNonRepeatingChar  {
    public static void findFirstNonRepeatingChar(String str){
       char[] arr = str.toCharArray();
       for (int i = 0; i < arr.length; i++) {
            int count = 0;
            for (int j = 0; j < arr.length; j++) {
                if(arr[i] == arr[j] && i != j){
                    count++;
                    break;
                }
            }
            if (count == 0)
                System.out.println("Non repeating char : " + arr[i]);
            break;
        }
//        for (int i = 0; i < arr.length; i++) {
//            int count = 0;
//            for (int j = 0; j < arr.length; j++) {
//                if (arr[i] == arr[j] && i!=j) {
//                    count++;
//                    break;
//                }
//            }
//            if (count == 0){
//                 System.out.println("Non repeating char : " + arr[i]);
//                break;
//            }
//        }
    }
    public static void main(String[] args) {
        String str = "jadhavjjgaurav";
        findFirstNonRepeatingChar(str);

        Map<Character, Integer> freqMap = new LinkedHashMap<>();
        for (char ch : str.toCharArray()) {
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("First non-repeating character: " + entry.getKey());
                return;
            }
        }
        System.out.println("No non-repeating character found.");
    }
}
