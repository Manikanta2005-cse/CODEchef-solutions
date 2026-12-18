# Smallest Window

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

# Smallest Window
Moderate
0/80
Average time to solve is 10m
Contributed by
Arindam
37 upvotes
Asked in companies
## Problem statement
Send feedback

You are given two strings S and X containing random characters. Your task is to find the smallest substring in S which contains all the characters present in X.

Example:

```
Let S = “abdd” and X = “bd”.

The windows in S which contain all the characters in X are: 'abdd', 'abd', 'bdd', 'bd'. 
Out of these, the smallest substring in S which contains all the characters present in X is 'bd'. 
All the other substring have a length larger than 'bd'.

```
Detailed explanation (Input/output format, Notes, Images)
 **Constraints:** ```
1 <= T <= 10 
1 <= |S|, |X| <= 10^5

Here, |S| denotes the length of string S and |X| denotes the length of string X.
Time Limit: 1 sec

```
 **Sample Input 1:** ```
2
cn
c
kmmdnj
mj

``` **Sample Output 1:** ```
c
mdnj

``` **Explanation 1:** ```
For the first test case when S = 'cn' and X = 'c'. 
The substrings in S which contain all the characters present in X are: 'cn' and 'n'. Out of these, the smallest substring is 'c'.

For the second test case when S = 'kmmdnj' and X = 'mj'. 
The substrings in S which contain all the characters present in X are: 'kmmdnj', 'mmdnj', 'mdnj'. Out of these, the smallest substring is 'mdnj'.

``` **Sample Input 2:** ```
3
ilovecodingninjas
oiln
aabaac
aba
AbbaBxA
BA

``` **Sample Output 2:** ```
lovecodin
aab
BxA

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-18T15:35:00.350Z  

```java
import java.util.*;

public class Solution {
    public static String smallestWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }

        Map<Character, Integer> targetCount = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            targetCount.put(c, targetCount.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> windowCount = new HashMap<>();
        int required = targetCount.size();
        int formed = 0;

        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int minStart = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            windowCount.put(c, windowCount.getOrDefault(c, 0) + 1);

            if (targetCount.containsKey(c) && windowCount.get(c).intValue() == targetCount.get(c).intValue()) {
                formed++;
            }

            while (left <= right && formed == required) {
                int currentLen = right - left + 1;
                if (currentLen < minLen) {
                    minLen = currentLen;
                    minStart = left;
                }

                char leftChar = s.charAt(left);
                windowCount.put(leftChar, windowCount.get(leftChar) - 1);
                if (targetCount.containsKey(leftChar) && windowCount.get(leftChar) < targetCount.get(leftChar)) {
                    formed--;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/smallest-window-in-string-containing-all-the-characters-of-another-string_981175?leftPanelTabValue=SUBMISSION)