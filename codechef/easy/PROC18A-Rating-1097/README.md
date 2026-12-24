# PROC18A - Rating 1097

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### The Great Run

Vishal loves running. He often visits his favourite Nehru Park and runs for very long distances. On one such visit he found that the number of girls in the park was unusually high. Now he wants to use this as an opportunity to impress a large number of girls with his awesome speed.

The track on which he runs is an $\text{N}$ kilometres long straight path. There are $\mathbf{a_i}$ girls standing within the $\text{ith}$ kilometre of this path. A girl will be impressed only if Vishal is running at his maximum speed when he passes by her. But he can run at his best speed only for a single continuous stretch of $\text{K}$ kilometres. Now Vishal wants to know what is the maximum number of girls that he can impress.

### Input

First line of the input contains the number of testcases $\text{T}$.

For each test case,

First line contains two space-separated integers $\text{N}$ and $\text{K}$, the length of the track and the maximum distance he can run at his best speed.

Second line contains N space-separated integers, the number of girls within each kilometre of the track.

### Output

For each test case print one line containing an integer, denoting the maximum number of girls Vishal can impress.

### Constraints

$1 \leq \text{T} \leq 10$

$1 \leq \text{K} \leq \text{N} \leq 100$

$1 \leq \mathbf{a_i} \leq 100$

### Sample 1:
Input
Output
```
1
7 2
2 4 8 1 2 1 8
```
```
12
```
### Explanation:

He can impress 4+8=12 girls if he runs at his best speed between the 2nd and the 3rd kilometre, inclusive.

## Solution

**Language:** Java  
**Runtime:** 0.10 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T05:21:53.267Z  

```java
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int windowSum = 0;
            for (int i = 0; i < k; i++) {
                windowSum += a[i];
            }

            int maxSum = windowSum;
            for (int i = k; i < n; i++) {
                windowSum += a[i] - a[i - k];
                if (windowSum > maxSum) {
                    maxSum = windowSum;
                }
            }

            System.out.println(maxSum);
        }
        sc.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/PROC18A)