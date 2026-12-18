import java.util.HashMap;

class Solution {
    public int totalElements(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < arr.length; right++) {
            map.put(arr[right], map.getOrDefault(arr[right], 0) + 1);

            while (map.size() > 2) {
                int count = map.get(arr[left]) - 1;
                if (count == 0) {
                    map.remove(arr[left]);
                } else {
                    map.put(arr[left], count);
                }
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}