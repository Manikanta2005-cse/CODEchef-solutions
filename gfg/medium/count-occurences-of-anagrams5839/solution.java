class Solution {
    int search(String pat, String txt) {
        int n = txt.length();
        int k = pat.length();
        if (k > n) return 0;

        int[] patFreq = new int[26];
        int[] winFreq = new int[26];

        for (int i = 0; i < k; i++) {
            patFreq[pat.charAt(i) - 'a']++;
            winFreq[txt.charAt(i) - 'a']++;
        }

        int count = 0;
        if (matches(patFreq, winFreq)) count++;

        for (int i = k; i < n; i++) {
            winFreq[txt.charAt(i) - 'a']++;
            winFreq[txt.charAt(i - k) - 'a']--;
            if (matches(patFreq, winFreq)) count++;
        }

        return count;
    }

    private boolean matches(int[] a, int[] b) {
        for (int i = 0; i < 26; i++) {
            if (a[i] != b[i]) return false;
        }
        return true;
    }
}