# Substrings with K Distinct

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string **s** consisting of lowercase characters and an integer **k**, You have to count all possible **substrings** that have **exactly k distinct** characters.

 **Examples :** 

```
Input: s = "abc", k = 2
Output: 2
Explanation: Possible substrings are ["ab", "bc"]

``` ```
Input: s = "aba", k = 2
Output: 3
Explanation: Possible substrings are ["ab", "ba", "aba"]
``` ```
Input: s = "aa", k = 1
Output: 3
Explanation: Possible substrings are ["a", "a", "aa"]
```

## Solution

**Language:** Java  
**Runtime:** 0.73 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T15:24:20.789Z  

```java
class Solution {
    public int countSubstr(String s, int k) {
        return atMost(s, k) - atMost(s, k - 1);
    }

    private int atMost(String s, int k) {
        if (k < 0) {
            return 0;
        }
        int[] freq = new int[26];
        int left = 0;
        int distinct = 0;
        int total = 0;

        for (int right = 0; right < s.length(); right++) {
            int rIdx = s.charAt(right) - 'a';
            if (freq[rIdx] == 0) {
                distinct++;
            }
            freq[rIdx]++;

            while (distinct > k) {
                int lIdx = s.charAt(left) - 'a';
                freq[lIdx]--;
                if (freq[lIdx] == 0) {
                    distinct--;
                }
                left++;
            }

            total += right - left + 1;
        }

        return total;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-number-of-substrings4528/1)