class Solution {
    public int longestUniqueSubstring(String s) {
        int[] freq = new int[256];
        int l = 0, ans = 0;
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            while (freq[c] > 0) {
                freq[s.charAt(l)]--;
                l++;
            }
            freq[c] = 1;
            ans = Math.max(ans, r - l + 1);
        }
        return ans;
    }
}