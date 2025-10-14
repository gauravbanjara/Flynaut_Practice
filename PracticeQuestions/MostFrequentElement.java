package PracticeQuestions;
import java.util.HashMap;
import java.util.Map;

public class MostFrequentElement {
    public static void main(String[] args) {

        int[] arr = {2, 5, 2, 1, 1};

        for (int i = 0; i < arr.length - 1; i++) {
            int count = 1; // count the element itself
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j])
                    count++;
            }
            System.out.println(arr[i] + " repeated " + count + " times");
        }
    }

//        int [] arr = {2, 3, 5, 3, 2, 3, 4, 2, 2};
//
//        // Create a HashMap to store frequency of each element
//        Map<Integer, Integer> frequencyMap = new HashMap<>();
//
//        for (int num : arr) {
//            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
//        }
//
//        int mostFrequent = arr[0];
//        int maxCount = 0;
//
//        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
//            if (entry.getValue() > maxCount) {
//                maxCount = entry.getValue();
//                mostFrequent = entry.getKey();
//            }
//        }
//
//        System.out.println("Element repeating the most: " + mostFrequent);
//        System.out.println("Frequency: " + maxCount);
//    }
}
