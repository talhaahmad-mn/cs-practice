import java.util.*;

/*
 * VALID ANAGRAM (LeetCode #242)
 *
 * Given two strings s and t, return true if t is an anagram of s,
 * and false otherwise.
 * An anagram uses exactly the same letters, the same number of times,
 * in any order.
 *
 * Examples:
 *   s = "anagram", t = "nagaram"  -> true
 *   s = "rat",     t = "car"      -> false
 *   s = "aab",     t = "abb"      -> false   (same letters, different counts)
 *
 * Only lowercase letters a-z.
 * Goal: O(n) using a HashMap.
 *
 * Think first:
 *   - Quick check: if the lengths are different, can they be anagrams?
 *   - Count the letters of s (like your word counter).
 *   - Then how do you use t to check the counts match?
 *     (Idea: subtract for each letter in t. What should every count be at the end?)
 */
public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        if(s.length() == t.length()){
            HashMap<Character, Integer> Anas = new HashMap<>();
            HashMap<Character, Integer> Anat = new HashMap<>();
            for(char c:s.toCharArray()){
                Anas.put(c, Anas.getOrDefault(c, 0) + 1);
            }
            for(char c:t.toCharArray()) {
                Anat.put(c, Anat.getOrDefault(c, 0) + 1);
            }
            if(Anas.equals(Anat)){
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("anagram", "nagaram"));  // true
        System.out.println(isAnagram("rat", "car"));          // false
        System.out.println(isAnagram("aab", "abb"));          // false
        System.out.println(isAnagram("listen", "silent"));    // true
        System.out.println(isAnagram("a", "ab"));             // false
    }
}
