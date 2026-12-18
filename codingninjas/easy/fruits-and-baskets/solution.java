import java.util.HashMap;

public class Solution {
    public static int findMaxFruits(int[] arr, int n) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int left = 0;
        int maxFruits = 0;

        for (int right = 0; right < n; right++) {
            map.put(arr[right], map.getOrDefault(arr[right], 0) + 1);

            while (map.size() > 2) {
                int count = map.get(arr[left]);
                if (count == 1) {
                    map.remove(arr[left]);
                } else {
                    map.put(arr[left], count - 1);
                }
                left++;
            }

            maxFruits = Math.max(maxFruits, right - left + 1);
        }

        return maxFruits;
    }
}