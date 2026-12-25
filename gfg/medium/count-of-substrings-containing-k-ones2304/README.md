# Count Substrings With K 1's

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a binary string **s** and an integer **k**, return the number of substrings of s that contain exactly **k ones**.

 **Examples:** 

```
Input: s = "10010", k = 1
Output: 9
Explanation: The 9 substrings containing one 1 are, "1", "10", "100", "001", "01", "1", "10", "0010" and "010".

``` ```
Input: s = 111, k = 2 
Output: 2 
Explanation: The 2 substrings containing two 1 are "11", "11".
```

## Solution

**Language:** Java  
**Runtime:** 0.21 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:15:30.408Z  

```java
class Solution {
    public long KOneSubstr(String s, int k) {
        if (k < 0) {
            return 0;
        }
        return atMost(s, k) - atMost(s, k - 1);
    }

    private long atMost(String s, int k) {
        if (k < 0) {
            return 0;
        }
        long count = 0;
        int left = 0;
        int ones = 0;

        for (int right = 0; right < s.length(); right++) {
            ones += s.charAt(right) - '0';
            while (ones > k) {
                ones -= s.charAt(left) - '0';
                left++;
            }
            count += right - left + 1;
        }
        return count;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-of-substrings-containing-k-ones2304/1)