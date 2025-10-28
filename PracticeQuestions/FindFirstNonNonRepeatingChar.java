package PracticeQuestions;

import java.util.LinkedHashMap;
import java.util.Map;

public class FindFirstNonNonRepeatingChar  {

    public static void findFirstNonRepeatingChar(String str){

    }

    public static void main(String[] args) {
        String str = "gauravgokulbanjara";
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

        findFirstNonRepeatingChar(str);
    }


}


//public class FindFirstNonNonRepeatingChar {
//    public static void main(String[] args) {
//        String str = "gauravgokulbanjara";
//        char [] arr = str.toCharArray();
//        for (int i = 0; i < arr.length-1; i++) {
//             int count = 0;
//            for (int j = i+1; j < str.length(); j++) {
//                if (arr[i] == arr[j]){
//                    count++;
//                }
//            }
//            if (count == 0){
//                System.out.println(arr[i]);
//                 break;
//            }
//        }
//    }
//}
