class Solution {
    public int findMaxSubstring(String s) {
        int[] f = new int[26];
        int l = 0, ans = 0;

        for (int r = 0; r < s.length(); r++) {
            int c = s.charAt(r) - 'a';
            f[c]++;

            while (f[c] > c + 1) {
                f[s.charAt(l) - 'a']--;
                l++;
            }

            ans = Math.max(ans, r - l + 1);
        }

        return ans;
    }
}