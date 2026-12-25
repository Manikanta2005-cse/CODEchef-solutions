import java.util.HashSet;

class Solution {
    public boolean subArrayExists(int arr[]) {
        HashSet<Integer> seen = new HashSet<>();
        int sum = 0;

        for (int num : arr) {
            sum += num;
            if (sum == 0 || seen.contains(sum)) {
                return true;
            }
            seen.add(sum);
        }

        return false;
    }
}