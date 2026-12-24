import java.util.*;

/*
 * CONTAINS DUPLICATE (LeetCode #217)
 *
 * Given an array nums, return true if any value appears at least twice,
 * and false if every element is different.
 *
 * Examples:
 *   [1, 2, 3, 1]                    -> true   (1 appears twice)
 *   [1, 2, 3, 4]                    -> false
 *   [1, 1, 1, 3, 3, 4, 3, 2, 4, 2]  -> true
 *
 * Goal: O(n) using a HashSet.
 *
 * Hint: walk through the array once. For each number, ask:
 * "Have I seen this before?" If yes -> ? If no -> ?
 * (Same shape as Two Sum: check first, then remember.)
 */
public class ContainsDuplicate {

    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> duplicates = new HashSet<>();
        for(int i: nums) {
            if(duplicates.add(i) == false) {
                return true; 
            }
        }

        return false;
    }

    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 1}));                    // true
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 4}));                    // false
        System.out.println(containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2}));  // true
        System.out.println(containsDuplicate(new int[]{}));                              // false
    }
}
