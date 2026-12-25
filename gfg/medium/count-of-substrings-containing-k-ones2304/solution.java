class Solution {
    public long KOneSubstr(String s, int k) {
        if (k < 0) {
            return 0;
        }
        return atMost(s, k) - atMost(s, k - 1);
    }

    private long atMost(String s, int k) {
        if (k < 0) {
            return 0;
        }
        long count = 0;
        int left = 0;
        int ones = 0;

        for (int right = 0; right < s.length(); right++) {
            ones += s.charAt(right) - '0';
            while (ones > k) {
                ones -= s.charAt(left) - '0';
                left++;
            }
            count += right - left + 1;
        }
        return count;
    }
}