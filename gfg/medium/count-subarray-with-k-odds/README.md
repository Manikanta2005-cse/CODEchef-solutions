# Count Subarrays with k Odds

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an array **arr[]** of positive integers and an integer **k**. You have to **count** the number of subarrays that contain exactly k **odd numbers**.

 **Examples:** 

```
Input: arr[] = [2, 5, 6, 9], k = 2
Output: 2
Explanation: There are 2 subarrays with 2 odds: [2, 5, 6, 9] and [5, 6, 9].
``` ```
Input: arr[] = [2, 2, 5, 6, 9, 2, 11], k = 2
Output: 8
Explanation: There are 8 subarrays with 2 odds: [2, 2, 5, 6, 9], [2, 5, 6, 9], [5, 6, 9], [2, 2, 5, 6, 9, 2], [2, 5, 6, 9, 2], [5, 6, 9, 2], [6, 9, 2, 11] and [9, 2, 11].
```

## Solution

**Language:** Java  
**Runtime:** 0.66 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:28:40.636Z  

```java
class Solution {
    public int countSubarrays(int[] arr, int k) {
        return atMost(arr, k) - atMost(arr, k - 1);
    }

     int atMost(int[] arr, int k) {
        if (k < 0) {
            return 0;
        }
        int left = 0;
        int oddCount = 0;
        int total = 0;

        for (int right = 0; right < arr.length; right++) {
            if ((arr[right] & 1) == 1) {
                oddCount++;
            }
            while (oddCount > k) {
                if ((arr[left] & 1) == 1) {
                    oddCount--;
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

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-subarray-with-k-odds/1)