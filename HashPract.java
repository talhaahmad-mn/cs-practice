import java.util.*;
public class HashPract {
    public static int mostFrequent(int[] nums) {
        HashMap<Integer, Integer> count = new HashMap<>(); 
        int bestCount = 0;
        int mostFreq = 0;
        for(int num: nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }
        for(int num : count.keySet()){
            if (count.get(num) > bestCount){
                bestCount = count.get(num); 
                mostFreq = num; 
            }
        }
        return mostFreq;
    }

    public static void main(String[] args){
        int[] blah = new int[]{1, 2, 2, 3, 2}; 
        System.out.print(mostFrequent(blah));
    }
}