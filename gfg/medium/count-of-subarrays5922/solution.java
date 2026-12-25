class Solution {
    public int countSubarray(int[] arr, int k) {
        int n = arr.length;
        long mod = 1000000007L;
        long total = (long) n * (n + 1) / 2;
        long invalid = 0;
        long len = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] <= k) {
                len++;
            } else {
                invalid += len * (len + 1) / 2;
                len = 0;
            }
        }
        invalid += len * (len + 1) / 2;

        long ans = (total - invalid) % mod;
        if (ans < 0) {
            ans += mod;
        }
        return (int) ans;
    }
}