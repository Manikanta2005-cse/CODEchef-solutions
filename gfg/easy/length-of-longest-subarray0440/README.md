# Longest Subarray of Non-Negative

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]**, return the length of the longest subarray of non-negative integers.

 **Examples:** 

```
Input: arr[] = [2, 3, 4, -1, -2, 1, 5, 6, 3]
Output: 4
Explanation: The subarray [ 1, 5, 6, 3] has longest length 4 and contains no negative integers.
``` ```
Input: arr[] = [1, 0, 0, 1, -1, -1, 0, 0, 1, 0]
Output: 4
Explanation: The subarrays [1, 0, 0, 1] and [0, 0, 1, 0] both have the maximum length 4 and contain no negative integers. Hence, the answer is 4.

```

## Solution

**Language:** Java  
**Runtime:** 0.2 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:38:35.540Z  

```java
class Solution {
    public int longestSubarray(int[] arr) {
        int curr = 0;
        int maxLen = 0;

        for (int num : arr) {
            if (num >= 0) {
                curr++;
                if (curr > maxLen) {
                    maxLen = curr;
                }
            } else {
                curr = 0;
            }
        }

        return maxLen;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/length-of-longest-subarray0440/1)