# Subarrays with K Distinct Integers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** of positive integers and an integer **k**, find the number of subarrays in **arr[]** where the count of distinct integers is exactly **k.** 

 **Examples:** 

```
Input: arr[] = [1, 2, 2, 3], k = 2
Output: 4
Explanation: Subarrays formed with exactly 2 different integers are: arr[0..1], arr[0..2], arr[1..3] and arr[2..3].
``` ```
Input: arr[] = [3, 1, 2, 2, 3], k = 3
Output: 4
Explanation: Subarrays formed with exactly 3 distinct integers are: arr[0..2], arr[0..3], arr[0..4], arr[1..4].
``` ```
Input: arr[] = [1, 1, 1, 1], k = 2
Output: 0
Explanation: There is no subarray having exactly 2 distinct integers.
```

## Solution

**Language:** Java  
**Runtime:** 1.53 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:19:59.444Z  

```java
import java.util.HashMap;

class Solution {
    public int exactlyK(int arr[], int k) {
        return atMostK(arr, k) - atMostK(arr, k - 1);
    }

    int atMostK(int[] arr, int k) {
        if (k < 0) {
            return 0;
        }
        HashMap<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int count = 0;

        for (int right = 0; right < arr.length; right++) {
            freq.put(arr[right], freq.getOrDefault(arr[right], 0) + 1);

            while (freq.size() > k) {
                int leftVal = arr[left];
                freq.put(leftVal, freq.get(leftVal) - 1);
                if (freq.get(leftVal) == 0) {
                    freq.remove(leftVal);
                }
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/subarrays-with-k-different-integers/1)