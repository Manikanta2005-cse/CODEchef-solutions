import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestUniqueSubstr(String s) {
        Set<Character> seen = new HashSet<>();
        int l = 0;
        int bestLen = 0;

        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            while (seen.contains(ch)) {
                seen.remove(s.charAt(l));
                l++;
            }
            seen.add(ch);
            bestLen = Math.max(bestLen, r - l + 1);
        }

        return bestLen;
    }
}