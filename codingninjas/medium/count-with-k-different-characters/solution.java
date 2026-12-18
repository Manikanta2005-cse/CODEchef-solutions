import java.util.HashMap;

public class Solution {
    public static int countSubStrings(String str, int k) {
        return atMostK(str, k) - atMostK(str, k - 1);
    }

    private static int atMostK(String str, int k) {
        if (k < 0) {
            return 0;
        }
        HashMap<Character, Integer> freq = new HashMap<>();
        int left = 0;
        int count = 0;

        for (int right = 0; right < str.length(); right++) {
            char ch = str.charAt(right);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);

            while (freq.size() > k) {
                char leftChar = str.charAt(left);
                freq.put(leftChar, freq.get(leftChar) - 1);
                if (freq.get(leftChar) == 0) {
                    freq.remove(leftChar);
                }
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}