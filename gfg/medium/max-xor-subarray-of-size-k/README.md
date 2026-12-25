# Max XOR Subarray of Size K

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers **arr[]**  and a number **k**. Return the maximum XOR of a subarray of size k.

 **Note:**  A subarray is a contiguous part of any given array.

 **Examples:** 

```
Input: arr[] = [2, 5, 8, 1, 1, 3], k = 3
Output: 15
Explanation: arr[0] ^ arr[1] ^ arr[2] = 15, which is maximum.
``` ```
Input: arr[] = [1, 2, 4, 5, 6], k = 2
Output: 6
Explanation: arr[1] ^ arr[2] = 6, which is maximum.
```

## Solution

**Language:** Java  
**Runtime:** 0.45 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:39:07.719Z  

```java
class Solution {
    public int maxSubarrayXOR(int[] arr, int k) {
        int n = arr.length;
        int currXor = 0;

        for (int i = 0; i < k; i++) {
            currXor ^= arr[i];
        }

        int maxXor = currXor;

        for (int i = k; i < n; i++) {
            currXor ^= arr[i - k];
            currXor ^= arr[i];
            if (currXor > maxXor) {
                maxXor = currXor;
            }
        }

        return maxXor;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/max-xor-subarray-of-size-k/1)