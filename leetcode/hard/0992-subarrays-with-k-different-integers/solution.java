import java.util.HashMap;

class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMostK(nums, k) - atMostK(nums, k - 1);
    }

    private int atMostK(int[] nums, int k) {
        if (k < 0) {
            return 0;
        }
        HashMap<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int count = 0;

        for (int right = 0; right < nums.length; right++) {
            int val = nums[right];
            freq.put(val, freq.getOrDefault(val, 0) + 1);

            while (freq.size() > k) {
                int leftVal = nums[left];
                int nextFreq = freq.get(leftVal) - 1;
                if (nextFreq == 0) {
                    freq.remove(leftVal);
                } else {
                    freq.put(leftVal, nextFreq);
                }
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}