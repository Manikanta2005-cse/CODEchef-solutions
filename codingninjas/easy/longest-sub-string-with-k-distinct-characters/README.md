# Longest Sub

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Learn Programming and crack interviews with Naukri Code 360.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-18T15:19:46.881Z  

```java
import java.util.HashMap;

public class Solution {
    public static int getLengthofLongestSubstring(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0) + 1);

            while (map.size() > k) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/longest-sub-string-with-k-distinct-characters_920521?leftPanelTabValue=SUBMISSION)