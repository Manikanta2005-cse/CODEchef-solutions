# DSCPPAS275 - Rating 1350

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Subarray with 0, 1, 2

You are given an array $arr$ consisting of only the integers $0$, $1$, and $2$. Your task is to find the number of contiguous subarrays that contain at least one occurrence of each integer (0, 1, and 2).

### Input Format
- The first line contains one integer $n$, the size of the array. - Next line contains $n$ integers $arr[0],arr[1]...arr[n]$, representing the elements of the array.
### Output Format
- Print the count of all subarrays that contains at least one occurrence of each integer $(0, 1, 2)$.
### Constraints
- $1 \leq n \leq 10^5$
- $0 \leq arr[i] \leq 2$
### Sample 1:
Input
Output
```
4
0 1 2 0

```
```
3
```
### Explanation:

The subarrays are: [0, 1, 2], [0, 1, 2, 0], [1, 2, 0] Each subarray contains at least one 0, 1, 2.

### Sample 2:
Input
Output
```
4
1 2 1 2

```
```
0
```
### Explanation:

There is no subarray such that each contains all three elements. so the answer is 0.

## Solution

**Language:** Java  
**Runtime:** 0.41 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T15:54:47.754Z  

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static long countSubarrays(long[] arr) {
        int n = arr.length;
        Map<Long, Integer> freq = new HashMap<>();
        long ans = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {
            freq.put(arr[right], freq.getOrDefault(arr[right], 0) + 1);

            while (freq.size() == 3) {
                ans += n - right;
                int c = freq.get(arr[left]) - 1;
                if (c == 0) {
                    freq.remove(arr[left]);
                } else {
                    freq.put(arr[left], c);
                }
                left++;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        long[] arr = new long[(int) n];
        for (long i = 0; i < n; i++) {
            arr[(int) i] = scanner.nextLong();
        }
        System.out.println(countSubarrays(arr));
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DSCPPAS275)