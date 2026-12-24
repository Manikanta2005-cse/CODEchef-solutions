import java.util.Scanner;

public class Main {
    public static long maxsum(long[] a, int k) {
        int n = a.length;
        long total = 0;
        for (long x : a) {
            total += x;
        }
        if (k == n) {
            return total;
        }

        int w = n - k;
        long sum = 0;
        for (int i = 0; i < w; i++) {
            sum += a[i];
        }

        long minsum = sum;
        for (int i = w; i < n; i++) {
            sum += a[i] - a[i - w];
            if (sum < minsum) {
                minsum = sum;
            }
        }

        return total - minsum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
        System.out.println(maxsum(a, k));
    }
}