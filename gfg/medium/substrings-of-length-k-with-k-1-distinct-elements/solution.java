import java.util.HashMap;

class Solution {
    public int substrCount(String s, int k) {
        int n = s.length();
        if (k > n) {
            return 0;
        }

        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0;
        int count = 0;

        for (int right = 0; right < n; right++) {
            char ch = s.charAt(right);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            if (right - left + 1 == k) {
                if (map.size() == k - 1) {
                    count++;
                }

                char out = s.charAt(left);
                int freq = map.get(out) - 1;
                if (freq == 0) {
                    map.remove(out);
                } else {
                    map.put(out, freq);
                }
                left++;
            }
        }

        return count;
    }
}