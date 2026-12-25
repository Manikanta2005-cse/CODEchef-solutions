# Longest Subarray Zero Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

# Longest Subarray Zero Sum
Easy
0/40
Average time to solve is 15m
182 upvotes
Asked in companies
## Problem statement
Send feedback

Ninja loves playing with numbers. So his friend gives him an array on his birthday. The array consists of positive and negative integers. Now Ninja is interested in finding the length of the longest subarray whose sum is zero.

Detailed explanation (Input/output format, Notes, Images)
 **Constraints:** ```
1 <= T <= 10
1 <= N <= 10^4
-10^5 <= arr[i] <= 10^5

Time Limit: 1 sec

```
 **Sample Input 1:** ```
2 
5
1 3 -1 4 -4
4
1 -1 2 -2 

``` **Sample Output 1:** ```
2
4 

``` **Explanation for Sample Output 1:** ```
In the first test case, the given array is (1, 3, -1, 4, -4). The sub-arrays we can create are (1), (3), (-1), (4), (-4), (1, 3), (3, -1), (-1, 4), (4, -4), (1, 3, -1), (3, -1, 4), (-1, 4, -4), (1, 3, -1, 4), (3, -1, 4, -4), (1, 3, -1, 4, -4). Out of them only (4, -4) is the sub array whose sum is zero.Length of this sub array is 2 and hence we return 2 as the final answer.

In the second test case, the given array is (1, -1, 2, -2). The sub-arrays we can create are (1), (-1), (2), (-2), (1, -1), (-1, 2), (2, -2), (1, -1, 2), (-1, 2, -2), (1, -1, 2, -2). Out of them sub arrays with zer sum are (1, -1), (2, -2), (1, -1, 2, -2). Out of them only (1, -1, 2, -2) has the longest length of 4. Hence we return 4 as the final answer.

``` **Sample Input 2:** ```
2 
3
4 -5 1
4
1 2 1 -2

``` **Sample Output 2 :** ```
3
0

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-25T16:23:50.247Z  

```java
import java.util.ArrayList;
import java.util.HashMap;

public class Solution {
    public static int LongestSubsetWithZeroSum(ArrayList<Integer> arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.size(); i++) {
            sum += arr.get(i);

            if (sum == 0) {
                maxLen = i + 1;
            } else if (map.containsKey(sum)) {
                int len = i - map.get(sum);
                if (len > maxLen) {
                    maxLen = len;
                }
            } else {
                map.put(sum, i);
            }
        }

        return maxLen;
    }
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/longest-subset-zero-sum_920321?leftPanelTabValue=SUBMISSION)