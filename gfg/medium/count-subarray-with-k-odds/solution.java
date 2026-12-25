class Solution {
    public int countSubarrays(int[] arr, int k) {
        return atMost(arr, k) - atMost(arr, k - 1);
    }

     int atMost(int[] arr, int k) {
        if (k < 0) {
            return 0;
        }
        int left = 0;
        int oddCount = 0;
        int total = 0;

        for (int right = 0; right < arr.length; right++) {
            if ((arr[right] & 1) == 1) {
                oddCount++;
            }
            while (oddCount > k) {
                if ((arr[left] & 1) == 1) {
                    oddCount--;
                }
                left++;
            }
            total += right - left + 1;
        }
        return total;
    }
}