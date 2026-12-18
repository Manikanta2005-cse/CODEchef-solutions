import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {
    public static List<Integer> findAnagrams(String str, String ptr) {
        List<Integer> result = new ArrayList<>();
        int n = str.length();
        int m = ptr.length();
        if (n < m) {
            return result;
        }

        int[] ptrCount = new int[26];
        int[] winCount = new int[26];

        for (int i = 0; i < m; i++) {
            ptrCount[ptr.charAt(i) - 'A']++;
            winCount[str.charAt(i) - 'A']++;
        }

        if (Arrays.equals(ptrCount, winCount)) {
            result.add(0);
        }

        for (int i = m; i < n; i++) {
            winCount[str.charAt(i) - 'A']++;
            winCount[str.charAt(i - m) - 'A']--;
            if (Arrays.equals(ptrCount, winCount)) {
                result.add(i - m + 1);
            }
        }

        return result;
    }
}