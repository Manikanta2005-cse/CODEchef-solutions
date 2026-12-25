class Solution {
    public int countSubarray(int[] arr, int l, int r) {
        return atMost(arr, r) - atMost(arr, l - 1);
    }

    private int atMost(int[] arr, int k) {
        if (k < 0) return 0;
        int left = 0;
        long sum = 0;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];
            while (sum > k) {
                sum -= arr[left];
                left++;
            }
            count += right - left + 1;
        }
        return count;
    }
}