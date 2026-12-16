// LeetCode 1004 - Max Consecutive Ones III
// Approach: Sliding Window
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int longestOnes(int[] nums, int k) {
        int l = 0;
        int h = 0;
        int maxsum = 0;
        int count2 = 0;

        while (h < nums.length) {
            if (nums[h] == 0) {
                count2++;
            }

            while (count2 > k) {
                if (nums[l] == 0) {
                    count2--;
                }
                l++;
            }

            maxsum = Math.max(h - l + 1, maxsum);
            h++;
        }

        return maxsum;
    }
}
