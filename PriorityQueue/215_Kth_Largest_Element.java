// LeetCode 215 - Kth Largest Element in an Array
// Approach: Max Heap using PriorityQueue

class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> num =
            new PriorityQueue<>((a, b) -> Integer.compare(b, a));

        for (int i = 0; i < nums.length; i++) {
            num.add(nums[i]);
        }

        int ans = 0;
        for (int i = 0; i < k; i++) {
            ans = num.poll();
        }

        return ans;
    }
}

// Time Complexity: O(n + k log n)
// Space Complexity: O(n)
