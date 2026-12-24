import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Codechef {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int nextInt() throws Exception {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return -1;
            st = new StringTokenizer(line);
        }
        return Integer.parseInt(st.nextToken());
    }

    public static void main(String[] args) throws Exception {
        int t = nextInt();
        if (t == -1) return;

        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            int n = nextInt();
            int[] c = new int[2 * n];
            for (int i = 0; i < 2 * n; i++) {
                c[i] = nextInt();
            }

            Arrays.sort(c);

            long ans = Long.MAX_VALUE;
            for (int i = 0; i <= n; i++) {
                long diff = (long) c[i + n - 1] - c[i];
                if (diff < ans) {
                    ans = diff;
                }
            }
            out.append(ans).append('\n');
        }
        System.out.print(out);
    }
}