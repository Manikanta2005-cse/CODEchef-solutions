import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int windowSum = 0;
            for (int i = 0; i < k; i++) {
                windowSum += a[i];
            }

            int maxSum = windowSum;
            for (int i = k; i < n; i++) {
                windowSum += a[i] - a[i - k];
                if (windowSum > maxSum) {
                    maxSum = windowSum;
                }
            }

            System.out.println(maxSum);
        }
        sc.close();
    }
}