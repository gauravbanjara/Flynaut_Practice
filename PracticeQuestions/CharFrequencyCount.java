package PracticeQuestions;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class CharFrequencyCount {
    public static void main(String[] args) {
        String s = "banjaragaurav";

        Map<Character, Integer> count = new HashMap<>();
        for (char ch : s.toCharArray()) {
            count.put(ch, count.getOrDefault(ch, 0) + 1);
        }
//        for(int i = 0; i < s.length(); i++){
//            char ch = s.charAt(i);
//            if(count.containsKey(ch)){
//                count.put(ch,count.get(ch)+1);
//            }else {
//                count.put(ch,1);
//            }
//        }
        Iterator<Map.Entry<Character,Integer>> iterator = count.entrySet().iterator();
        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}
