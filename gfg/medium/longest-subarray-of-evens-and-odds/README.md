# Longest Subarray of Evens and Odds

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[],** return the **maximum possible length** of a subarray such that its elements are arranged alternately either as even and odd or odd and even.

 **Examples:** 

```
Input: arr[] = [10, 12, 14, 7, 8]
Output: 3
Explanation: The max length of subarray is 3 and the subarray is [14, 7, 8]. Here the array starts as an even element and has odd and even elements alternately.

``` ```
Input: arr[] = [4, 6]
Output: 1
Explanation: The array contains [4, 6]. So, we can only choose 1 element as that will be the max length subarray.
```

## Solution

**Language:** Java  
**Runtime:** 1.87 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:30:56.141Z  

```java
class Solution {
    public int maxEvenOdd(int[] arr) {
        int currentLen = 1;
        int maxLen = 1;

        for (int i = 1; i < arr.length; i++) {
            boolean prevEven = (arr[i - 1] % 2 == 0);
            boolean currEven = (arr[i] % 2 == 0);

            if (prevEven != currEven) {
                currentLen++;
                if (currentLen > maxLen) {
                    maxLen = currentLen;
                }
            } else {
                currentLen = 1;
            }
        }

        return maxLen;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-subarray-of-evens-and-odds/1)