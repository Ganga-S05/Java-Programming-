// LeetCode 451 - Sort Characters By Frequency
// Approach: HashMap + PriorityQueue
// Time Complexity: O(n + m log m), where m is the number of distinct characters
// Space Complexity: O(m + n)

class Solution {
    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        PriorityQueue<Character> ans =
            new PriorityQueue<>((a, b) -> Integer.compare(map.get(b), map.get(a)));

        for (char ch : map.keySet()) {
            ans.add(ch);
        }

        StringBuilder result = new StringBuilder();

        while (!ans.isEmpty()) {
            char ch = ans.poll();
            int count = map.get(ch);

            for (int i = 0; i < count; i++) {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
