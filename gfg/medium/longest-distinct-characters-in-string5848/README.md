# Longest Substring with Distinct Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string  **s**, find the length of the longest substring with all distinct characters. 

 **Examples:** 

```
Input: s = "geeksforgeeks"
Output: 7
Explanation: "eksforg" is the longest substring with all distinct characters.

```

```
Input: s = "aaa"
Output: 1
Explanation: "a" is the longest substring with all distinct characters.

```

```
Input: s = "abcdefabcbb"
Output: 6
Explanation: The longest substring with all distinct characters is "abcdef", which has a length of 6.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T16:03:51.548Z  

```java
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestUniqueSubstr(String s) {
        Set<Character> seen = new HashSet<>();
        int l = 0;
        int bestLen = 0;

        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            while (seen.contains(ch)) {
                seen.remove(s.charAt(l));
                l++;
            }
            seen.add(ch);
            bestLen = Math.max(bestLen, r - l + 1);
        }

        return bestLen;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-distinct-characters-in-string5848/1)