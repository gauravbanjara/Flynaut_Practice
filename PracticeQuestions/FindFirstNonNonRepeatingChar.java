package PracticeQuestions;

import java.util.LinkedHashMap;
import java.util.Map;

public class FindFirstNonNonRepeatingChar  {
    public static void findFirstNonRepeatingChar(String str){
        for (int i = 0; i < str.length()-1; i++) {
             int count = 0;
            for (int j = i+1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)){
                    count++;
                }
            }
            if (count == 0){
                System.out.println(str.charAt(i));
                break;
            }else
                System.out.println("No non-repeating character found.");

        }
    }
    public static void main(String[] args) {
        String str = "aabbccnn";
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
