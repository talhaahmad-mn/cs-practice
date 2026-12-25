import java.util.*;

public class TwoSum {

    // Return the indexes of the two numbers that add up to target. O(n) with a HashMap.
    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> sum = new HashMap<>(); 
        for(int x = 0; x < nums.length; x++){
            sum.put(nums[x], x);
        }
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (sum.containsKey(need) && sum.get(need) != i) {
                return new int[]{i, sum.get(need)};   
            }
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));  // [0, 1]
        System.out.println(Arrays.toString(twoSum(new int[]{3, 2, 4}, 6)));       // [1, 2]
        System.out.println(Arrays.toString(twoSum(new int[]{3, 3}, 6)));          // [0, 1]
    }
}