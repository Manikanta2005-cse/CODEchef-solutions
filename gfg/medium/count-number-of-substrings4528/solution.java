class Solution {
    public int countSubstr(String s, int k) {
        return atMost(s, k) - atMost(s, k - 1);
    }

    private int atMost(String s, int k) {
        if (k < 0) {
            return 0;
        }
        int[] freq = new int[26];
        int left = 0;
        int distinct = 0;
        int total = 0;

        for (int right = 0; right < s.length(); right++) {
            int rIdx = s.charAt(right) - 'a';
            if (freq[rIdx] == 0) {
                distinct++;
            }
            freq[rIdx]++;

            while (distinct > k) {
                int lIdx = s.charAt(left) - 'a';
                freq[lIdx]--;
                if (freq[lIdx] == 0) {
                    distinct--;
                }
                left++;
            }

            total += right - left + 1;
        }

        return total;
    }
}