# Count of Subarrays

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** of positive integers and an integer **k**. The special value of each contiguous subarray of given array is the maximum element present in that subarray.

Return the number of subarrays having special value strictly greater than k.

 **Note :**  Since the answer can be very large, return it modulo 109+7.

 **Examples:** 

```
Input: k = 2, arr[] = [3, 2, 1]
Output: 3
Explanation: The subarrays having value strictly greater than K are: [3], [3, 2] and [3, 2, 1]. Thus there are 3 such subarrays.

``` ```
Input: k = 1, arr[] = [1, 2, 3, 4]
Output: 9
Explanation: There are 9 subarrays having value strictly greater than K.
```

## Solution

**Language:** Java  
**Runtime:** 0.16 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:37:49.850Z  

```java
class Solution {
    public int countSubarray(int[] arr, int k) {
        int n = arr.length;
        long mod = 1000000007L;
        long total = (long) n * (n + 1) / 2;
        long invalid = 0;
        long len = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] <= k) {
                len++;
            } else {
                invalid += len * (len + 1) / 2;
                len = 0;
            }
        }
        invalid += len * (len + 1) / 2;

        long ans = (total - invalid) % mod;
        if (ans < 0) {
            ans += mod;
        }
        return (int) ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-of-subarrays5922/1)