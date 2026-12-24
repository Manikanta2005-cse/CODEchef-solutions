import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Codechef {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static String nextToken() throws Exception {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return null;
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    public static void main(String[] args) throws Exception {
        String first = nextToken();
        if (first == null) return;
        int t = Integer.parseInt(first);
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(nextToken());
            int[] c = new int[n];
            long[] w = new long[n];

            for (int i = 0; i < n; i++) {
                c[i] = Integer.parseInt(nextToken());
            }
            for (int i = 0; i < n; i++) {
                w[i] = Long.parseLong(nextToken());
            }

            Set<Integer> seen = new HashSet<>();
            int left = 0;
            long currentSum = 0;
            long maxSum = 0;

            for (int right = 0; right < n; right++) {
                while (seen.contains(c[right])) {
                    seen.remove(c[left]);
                    currentSum -= w[left];
                    left++;
                }
                seen.add(c[right]);
                currentSum += w[right];
                if (currentSum > maxSum) {
                    maxSum = currentSum;
                }
            }

            out.append(maxSum).append('\n');
        }

        System.out.print(out);
    }
}