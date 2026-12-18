import java.util.HashMap;

public class Solution {

    public static int kDistinctChars(int k, String str) {
        int n = str.length();
        int left = 0;
        int maxLen = 0;
        HashMap<Character, Integer> freq = new HashMap<>();

        for (int right = 0; right < n; right++) {
            char c = str.charAt(right);
            freq.put(c, freq.getOrDefault(c, 0) + 1);

            while (freq.size() > k) {
                char leftChar = str.charAt(left);
                freq.put(leftChar, freq.get(leftChar) - 1);
                if (freq.get(leftChar) == 0) {
                    freq.remove(leftChar);
                }
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}