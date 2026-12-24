import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static long countSubarrays(long[] arr) {
        int n = arr.length;
        Map<Long, Integer> freq = new HashMap<>();
        long ans = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {
            freq.put(arr[right], freq.getOrDefault(arr[right], 0) + 1);

            while (freq.size() == 3) {
                ans += n - right;
                int c = freq.get(arr[left]) - 1;
                if (c == 0) {
                    freq.remove(arr[left]);
                } else {
                    freq.put(arr[left], c);
                }
                left++;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        long[] arr = new long[(int) n];
        for (long i = 0; i < n; i++) {
            arr[(int) i] = scanner.nextLong();
        }
        System.out.println(countSubarrays(arr));
    }
}