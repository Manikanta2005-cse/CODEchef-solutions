import java.util.HashMap;

class Solution {
    int maxLength(int arr[]) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum == 0) {
                maxLen = i + 1;
            }

            if (map.containsKey(sum)) {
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