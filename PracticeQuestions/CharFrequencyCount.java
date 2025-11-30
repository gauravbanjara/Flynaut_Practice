package PracticeQuestions;

import java.util.HashMap;
import java.util.Map;

public class CharFrequencyCount {
    public static void main(String[] args) {
        String s = "banjaragaurav";

        Map<Character, Integer> count = new HashMap<>();
        for (char ch : s.toCharArray()) {
            count.put(ch, count.getOrDefault(ch, 0) + 1);
        }
        int max = 0;
        char ch = ' ';
       for(Map.Entry<Character, Integer> entry : count.entrySet()){
           if (entry.getValue() > max){
               max = entry.getValue();
               ch = entry.getKey();
           }
       }
        System.out.println(ch +" : "+ max);
    }
}
