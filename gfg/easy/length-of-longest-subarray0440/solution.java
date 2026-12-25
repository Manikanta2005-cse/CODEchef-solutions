class Solution {
    public int longestSubarray(int[] arr) {
        int curr = 0;
        int maxLen = 0;

        for (int num : arr) {
            if (num >= 0) {
                curr++;
                if (curr > maxLen) {
                    maxLen = curr;
                }
            } else {
                curr = 0;
            }
        }

        return maxLen;
    }
}