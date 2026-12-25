class Solution {
    public int maxEvenOdd(int[] arr) {
        int currentLen = 1;
        int maxLen = 1;

        for (int i = 1; i < arr.length; i++) {
            boolean prevEven = (arr[i - 1] % 2 == 0);
            boolean currEven = (arr[i] % 2 == 0);

            if (prevEven != currEven) {
                currentLen++;
                if (currentLen > maxLen) {
                    maxLen = currentLen;
                }
            } else {
                currentLen = 1;
            }
        }

        return maxLen;
    }
}