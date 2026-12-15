// LeetCode 692 - Top K Frequent Words
// Approach: HashMap + PriorityQueue

import java.util.*;

class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String, Integer> map = new HashMap<>();

        PriorityQueue<String> ans = new PriorityQueue<>((a, b) -> {
            if (!map.get(a).equals(map.get(b))) {
                return Integer.compare(map.get(b), map.get(a));
            }
            return a.compareTo(b);
        });

        for (int i = 0; i < words.length; i++) {
            map.put(words[i], map.getOrDefault(words[i], 0) + 1);
        }

        for (String word : map.keySet()) {
            ans.add(word);
        }

        List<String> result = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            result.add(ans.poll());
        }

        return result;
    }
}

// Time Complexity: O(n + m log m + k log m)
// Space Complexity: O(m)
// n = number of words, m = number of distinct words
