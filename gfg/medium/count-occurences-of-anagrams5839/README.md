# Count Occurences of Anagrams

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a word **pat**  and a text **txt**. Return the count of the occurrences of anagrams of the word in the text.

 **Example 1:** 

```
Input: txt = "forxxorfxdofr", pat = "for"
Output: 3
Explanation: for, orf and ofr appears in the txt, hence answer is 3.

``` ```
Input: txt = "aabaabaa", pat = "aaba"
Output: 4
Explanation: aaba is present 4 times in txt.

```

## Solution

**Language:** Java  
**Runtime:** 0.06 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T15:13:38.655Z  

```java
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
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-occurences-of-anagrams5839/1)