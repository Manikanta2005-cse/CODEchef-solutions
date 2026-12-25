import java.util.ArrayList;
import java.util.HashMap;

public class Solution {
    public static int LongestSubsetWithZeroSum(ArrayList<Integer> arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.size(); i++) {
            sum += arr.get(i);

            if (sum == 0) {
                maxLen = i + 1;
            } else if (map.containsKey(sum)) {
                int len = i - map.get(sum);
                if (len > maxLen) {
                    maxLen = len;
                }
            } else {
                map.put(sum, i);
            }
        }

        return maxLen;
    }
}