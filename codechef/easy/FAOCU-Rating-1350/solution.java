import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().trim();
        String p = sc.nextLine().trim();

        int n = s.length();
        int m = p.length();

        if (m > n) {
            System.out.println(-1);
            return;
        }

        int[] pCount = new int[26];
        int[] sCount = new int[26];

        for (int i = 0; i < m; i++) {
            pCount[p.charAt(i) - 'a']++;
            sCount[s.charAt(i) - 'a']++;
        }

        List<Integer> ans = new ArrayList<>();
        if (Arrays.equals(pCount, sCount)) {
            ans.add(0);
        }

        for (int i = m; i < n; i++) {
            sCount[s.charAt(i) - 'a']++;
            sCount[s.charAt(i - m) - 'a']--;

            if (Arrays.equals(pCount, sCount)) {
                ans.add(i - m + 1);
            }
        }

        if (ans.isEmpty()) {
            System.out.println(-1);
        } else {
            for (int i = 0; i < ans.size(); i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(ans.get(i));
            }
            System.out.println();
        }
    }
}