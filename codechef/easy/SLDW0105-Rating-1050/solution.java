import java.util.Scanner;

public class Main {
    public static long findMinSumSubarray(int n, int k, int[] arr) {
        long windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }

        long minSum = windowSum;
        for (int i = k; i < n; i++) {
            windowSum += arr[i] - arr[i - k];
            if (windowSum < minSum) {
                minSum = windowSum;
            }
        }

        return minSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(findMinSumSubarray(n, k, arr));
        sc.close();
    }
}