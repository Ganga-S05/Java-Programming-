import java.util.HashMap;

/**
 * LeetCode 205 - Isomorphic Strings
 *
 * Two strings are isomorphic if each character in the first string
 * can be replaced to get the second string, while preserving the
 * character order and a one-to-one mapping.
 *
 * Approach:
 * - map1 stores source character -> target character.
 * - map2 stores target character -> source character.
 * - The second map prevents two different source characters from
 *   mapping to the same target character.
 *
 * Time Complexity: O(n) average
 * Space Complexity: O(k), where k is the number of distinct characters.
 */
class Solution {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            if (map1.containsKey(c1) && map1.get(c1) != c2) {
                return false;
            }

            if (map2.containsKey(c2) && map2.get(c2) != c1) {
                return false;
            }

            map1.put(c1, c2);
            map2.put(c2, c1);
        }

        return true;
    }
}
