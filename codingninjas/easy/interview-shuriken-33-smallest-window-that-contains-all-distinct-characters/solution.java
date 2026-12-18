import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static String smallestWindow(String s) {
        HashSet<Character> distinct = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            distinct.add(s.charAt(i));
        }
        int required = distinct.size();

        HashMap<Character, Integer> freq = new HashMap<>();
        int left = 0;
        int formed = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            freq.put(c, freq.getOrDefault(c, 0) + 1);
            if (freq.get(c) == 1) {
                formed++;
            }

            while (formed == required) {
                int len = right - left + 1;
                if (len < minLen) {
                    minLen = len;
                    start = left;
                }

                char leftChar = s.charAt(left);
                freq.put(leftChar, freq.get(leftChar) - 1);
                if (freq.get(leftChar) == 0) {
                    formed--;
                }
                left++;
            }
        }

        return s.substring(start, start + minLen);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLine()) {
            String s = sc.nextLine().trim();
            System.out.println(smallestWindow(s));
        }
    }
}